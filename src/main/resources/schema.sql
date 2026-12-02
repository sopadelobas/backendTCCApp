/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  3DI-A
 * Created: 27 de nov. de 2026
 */
CREATE TABLE IF NOT EXISTS projeto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255),
    prazo DATE,
    data_abertura DATE,
    doacao_recebida DOUBLE,
    categoria_id BIGINT
);
