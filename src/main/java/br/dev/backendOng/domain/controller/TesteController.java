/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.dev.backendOng.domain.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 *
 * @author 3DI-A
 */
@RestController
@RequestMapping("/api")
public class TesteController {

    @GetMapping("/status")
    public String status() {
        return "Backend da ONG a funcionar com sucesso!";
    }
}
