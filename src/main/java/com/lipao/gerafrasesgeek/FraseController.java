package com.lipao.gerafrasesgeek;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://127.0.0.1:5500")
public class FraseController {

    @Autowired
    FraseService fraseService;

    @GetMapping("/series/frases")
    public FraseDTO obterFrase() {
        return fraseService.obterFraseAleatoria();
    }
}
