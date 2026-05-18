 package com.Booking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.Booking.Service.PatientService;
import com.Booking.domine.Patient;

@Controller
public class PatientController {

    @Autowired
    private PatientService service;

  
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("patient", new Patient()); // VERY IMPORTANT
        return "index";
    }


    @PostMapping("/book")
    public String book(@ModelAttribute Patient patient) {
        service.savePatient(patient);
        return "redirect:/update"; 
    }

   
    @GetMapping("/update")
    public String view(Model model) {
        model.addAttribute("patients", service.getAllPatients());
        return "update";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePatient(id);
        return "redirect:/update"; 
    }
}