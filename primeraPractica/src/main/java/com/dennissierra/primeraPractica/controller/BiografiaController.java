package com.dennissierra.primeraPractica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BiografiaController {

    @GetMapping("/biografia")
    public String showBiografia(Model model) {
        String biografiaText = "Me llamo Dennis Yared Sierra Pérez. Soy alguien que vive la vida a su modo. Me gusta la calle, la moto, las mujeres y andar en lo mío sin que nadie me diga qué hacer. Soy sociable, me llevo bien con la gente y me gusta el ambiente, pero si alguien me cae mal, se me nota y ni lo disimulo. A veces puedo ser intenso, a veces relajado, depende del momento. No siempre pienso todo dos veces, me gusta vivir el momento, aunque eso a veces me meta en problemas. Pero así soy: real, directo, y con una forma de ser que no todos entienden, pero los que sí, se quedan.";
        model.addAttribute("biografia", biografiaText);

        return "biografia";
    }
}