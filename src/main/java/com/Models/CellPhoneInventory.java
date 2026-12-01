package com.Models;

import lombok.Data;
import java.util.ArrayList;

@Data
public class CellPhoneInventory {

  private ArrayList<CellPhone> CellPhones;

  public CellPhoneInventory() {

    this.CellPhones = new ArrayList<CellPhone>();

  }

  public ArrayList<CellPhone> getCellPhones() {

    return this.CellPhones;
  }

  public void setCellPhones(ArrayList<CellPhone> cellPhones) {
    this.CellPhones = cellPhones;

  }

  public void addCellPhone(CellPhone cellPhone) {
    this.CellPhones.add(cellPhone);
  }

}
