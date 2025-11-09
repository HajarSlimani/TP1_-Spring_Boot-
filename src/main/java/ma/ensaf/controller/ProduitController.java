package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.repository.ProduitRepository;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    
    @GetMapping
    public String listProduits(Model model) {
        model.addAttribute("produits", produitRepository.findAll());
        return "produits.html"; 
    }
    


}
