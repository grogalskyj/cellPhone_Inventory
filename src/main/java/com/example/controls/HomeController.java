package com.example.controls;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.Models.CellPhone;
import com.Models.CellPhoneInventory;
import com.Models.DataLoader;
import com.Models.InputParameters;
import com.Models.InputParametersDTO;
import com.Models.DataLoader.*;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
@Controller
@RequestMapping("/")
public class HomeController {
  CellPhoneInventory fullresults = DataLoader._cellPhoneInventory;

  @GetMapping("/")
  public String template(Model model) {

    InputParameters inputParameters = new InputParameters(fullresults);
    String message = "Cell Phone Inventory : Results";
    // creating a collection

    model.addAttribute("cellPhoneInventory", fullresults.getCellPhones());
    model.addAttribute("inputParameters", inputParameters);

    model.addAttribute("message", message);
    // adding the collection attribute

    return "main";
  }

  // @GetMapping("/")
  // public String template(Model model, CellPhoneInventory inventory) {

  // return "main";
  // }

  @PostMapping("/submit")
  public String applyFilter(@RequestBody InputParametersDTO filter, Model model) {
    InputParameters submittedFilter = new InputParameters(filter);
    List<CellPhone> filteredCellPhones = submittedFilter.filterInventory();

    model.addAttribute("cellPhoneInventory", filteredCellPhones);

    return "tstIndex :: results";

  }

}
