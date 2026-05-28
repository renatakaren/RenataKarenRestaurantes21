const mysql = require('mysql');
const nodemon = require('./nodemon.json');

const pool = mysql.createPool({
    "user": "root",
    "password": "",
    "database": "agenda",
    "host": "localhost",
    "port": 3306
});
exports.pool = pool;