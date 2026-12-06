package com.example.controls;

import java.util.ArrayList;
import java.util.List;

import com.Models.CellPhoneInventory;
import com.Models.DataLoader;
import com.Models.InputParameters;
import com.Models.DataLoader.*;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

  @GetMapping("/template2")
  public String template(Model model) {

    CellPhoneInventory fullresults = DataLoader._cellPhoneInventory;
    InputParameters inputParameters = new InputParameters(fullresults);
    String message = "Cell Phone Inventory : Results";
    // creating a collection

    model.addAttribute("cellPhoneInventory", fullresults.getCellPhones());
    model.addAttribute("inputParameters", inputParameters);

    model.addAttribute("message", message);
    // adding the collection attribute

    return "main";
  }

  @GetMapping("/")
  public String index() {
    return "layout";
  }

}
