const express = require('express');
const router = express.Router();
const url = require('url');
const queryString = require('querystring');
const mysql = require('./mysql').pool;


router.post('/create', (req, res, next) => {
    const { nome, endereco, culinaria } = req.body;
    const restaurante = { nome, endereco, culinaria };

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query(
            'INSERT INTO restaurante (nome, endereco, culinaria) VALUES (?,?,?)',
            [restaurante.nome, restaurante.endereco, restaurante.culinaria],
            (error, resultado, field) => {
                conn.release();
                if (error) return res.status(500).send({ error: error, response: null });

                res.status(201).send({
                    response: 'Restaurante cadastrado com sucesso!',
                    id_restaurante: resultado.insertId
                });
            }
        );
    });
});


router.get('/getAll', (req, res, next) => {
    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('SELECT * FROM restaurante;', (error, resultado, fields) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            return res.status(200).send({ response: resultado });
        });
    });
});


router.get('/getId', (req, res, next) => {
    const reqUrl = url.parse(req.url);
    const queryParams = queryString.parse(reqUrl.query);
    const paramId = queryParams.id;

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('SELECT * FROM restaurante WHERE id = ?;', [paramId], (error, resultado, fields) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            return res.status(200).send({ response: resultado });
        });
    });
});


router.post('/update', (req, res, next) => {
    const { id, nome, endereco, culinaria } = req.body;
    const restaurante = { id, nome, endereco, culinaria };

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query(
            'UPDATE restaurante SET nome = ?, endereco = ?, culinaria = ? WHERE id = ?;',
            [restaurante.nome, restaurante.endereco, restaurante.culinaria, restaurante.id],
            (error, resultado, field) => {
                conn.release();
                if (error) return res.status(500).send({ error: error, response: null });

                res.status(200).send({
                    response: 'Restaurante atualizado com sucesso!',
                    dados: restaurante
                });
            }
        );
    });
});

router.post('/delete', (req, res, next) => {
    const { id } = req.body;

    mysql.getConnection((error, conn) => {
        if (error) return res.status(500).send({ error: error, response: null });

        conn.query('DELETE FROM restaurante WHERE id = ?;', [id], (error, resultado, field) => {
            conn.release();
            if (error) return res.status(500).send({ error: error, response: null });

            res.status(200).send({ response: 'Restaurante excluído com sucesso!' });
        });
    });
});

module.exports = router;