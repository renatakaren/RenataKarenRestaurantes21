const express = require('express');
const router = express.Router();
const url = require('url');
const queryString = require('querystring');
const mysql = require('./mysql').pool; // Reutiliza a conexão do XAMPP

/*
    POST: http://localhost:3000/api.concessionaria/carro-dao/create
    Body: { "modelo": "Civic", "fabricante": "Honda", "ano": 2024 }
*/
router.post('/create', (req, res, next) => {
    const { modelo, fabricante, ano } = req.body;
    const carro = { modelo, fabricante, ano };

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query(
            'INSERT INTO carro (modelo, fabricante, ano) VALUES (?,?,?)',
            [carro.modelo, carro.fabricante, carro.ano],
            (error, resultado, field) => {
                conn.release();
                if (error) return res.status(500).send({ error: error, response: null });

                res.status(201).send({
                    response: 'Carro cadastrado com sucesso!',
                    id_carro: resultado.insertId
                });
            }
        );
    });
});

/*
    GET: http://localhost:3000/api.concessionaria/carro-dao/getAll
*/
router.get('/getAll', (req, res, next) => {
    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('SELECT * FROM carro;', (error, resultado, fields) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            return res.status(200).send({ response: resultado });
        });
    });
});

/*
    GET: http://localhost:3000/api.concessionaria/carro-dao/getId?id=1
*/
router.get('/getId', (req, res, next) => {
    const reqUrl = url.parse(req.url);
    const queryParams = queryString.parse(reqUrl.query);
    const paramId = queryParams.id;

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('SELECT * FROM carro WHERE id = ?;', [paramId], (error, resultado, fields) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            return res.status(200).send({ response: resultado });
        });
    });
});

/*
    POST: http://localhost:3000/api.concessionaria/carro-dao/update
    Body: { "id_carro": 1, "modelo": "Civic Novo", "fabricante": "Honda", "ano": 2025 }
*/
router.post('/update', (req, res, next) => {
    const { id, modelo, fabricante, ano } = req.body;
    const carro = { id, modelo, fabricante, ano };

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query(
            'UPDATE carro SET modelo = ?, fabricante = ?, ano = ? WHERE id = ?;',
            [carro.modelo, carro.fabricante, carro.ano, carro.id],
            (error, resultado, field) => {
                conn.release();
                if (error) return res.status(500).send({ error: error, response: null });

                res.status(200).send({
                    response: 'Carro atualizado com sucesso!',
                    dados: carro
                });
            }
        );
    });
});

/*
    POST: http://localhost:3000/api.concessionaria/carro-dao/delete
    Body: { "id_carro": 1 }
*/
router.post('/delete', (req, res, next) => {
    const { id } = req.body;

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('DELETE FROM carro WHERE id = ?;', [id], (error, resultado, field) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            res.status(200).send({ response: 'Carro excluído com sucesso!' });
        });
    });
});

module.exports = router;