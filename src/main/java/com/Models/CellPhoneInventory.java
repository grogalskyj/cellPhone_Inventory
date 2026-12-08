package com.Models;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

import groovyjarjarpicocli.CommandLine.Help.TextTable.Cell;

@Data
public class CellPhoneInventory {

  private List<CellPhone> CellPhones;

  public CellPhoneInventory() {

    this.CellPhones = new ArrayList<CellPhone>();

  }

  public CellPhoneInventory(List<CellPhone> cellPhones) {

    this.CellPhones = cellPhones;
  }

  public List<CellPhone> getCellPhones() {

    return this.CellPhones;
  }

  public void setCellPhones(ArrayList<CellPhone> cellPhones) {
    this.CellPhones = cellPhones;

  }

  public void addCellPhone(CellPhone cellPhone) {
    this.CellPhones.add(cellPhone);
  }

  // public CellPhoneInventory filterCellPhoneInventory(InputParameters filters) {

  // }

}
