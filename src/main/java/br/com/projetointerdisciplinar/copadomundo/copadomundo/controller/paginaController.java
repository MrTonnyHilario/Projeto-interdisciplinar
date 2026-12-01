package br.com.projetointerdisciplinar.copadomundo.copadomundo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class paginaController {

    @GetMapping("/")
public String index() {
    return "index";
}

@GetMapping("/login")
public String login() {
    return "criar";
}

@GetMapping("/home")
public String home() {
    return "incial";
}
@GetMapping("/copamundo/bramun")
public String brasilCopa() {
    return "copamundo/bramun";
}

@GetMapping("/copamundo/alecopa")
public String alemanhaCopa() {
    return "copamundo/alecopa";
}

@GetMapping("/copamundo/itacopa")
public String italiaCopa() {
    return "copamundo/itacopa";
}

@GetMapping("/copamundo/argencopa")
public String argentinaCopa() {
    return "copamundo/argencopa";
}

@GetMapping("/eurocopa/espaeuro")
public String espanhaEuro() {
    return "eurocopa/espaeuro";
}

@GetMapping("/eurocopa/aleeuro")
public String alemanhaEuro() {
    return "eurocopa/aleeuro";
}

@GetMapping("/eurocopa/itaeuro")
public String italiaEuro() {
    return "eurocopa/itaeuro";
}

@GetMapping("/eurocopa/franeuro")
public String francaEuro() {
    return "eurocopa/franeuro";
}

@GetMapping("/copaamerica/braame")
public String brasilAmerica() {
    return "copaamerica/braame";
}

@GetMapping("/copaamerica/argename")
public String argentinaAmerica() {
    return "copaamerica/argename";
}

@GetMapping("/copaamerica/uruame")
public String uruguaiAmerica() {
    return "copaamerica/uruame";
}

@GetMapping("/copaamerica/chileame")
public String chileAmerica() {
    return "copaamerica/chileame";
}
}