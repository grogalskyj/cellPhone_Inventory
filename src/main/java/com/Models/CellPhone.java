package com.Models;

import lombok.Data;

@Data
public class CellPhone {
  private String Company;

  private String Model;

  private String StorageSpace;

  private String Color;

  private Double Price;

  // #region Constructors
  public CellPhone() {

  }

  public CellPhone(String company, String model, String storageSpace, String color, double price) {

    this.Company = company;
    this.Model = model;
    this.StorageSpace = storageSpace;
    this.Color = color;
    this.Price = price;

  }
  // #endregion

  // #region getters/setters
  public void setCompany(String company) {
    this.Company = company;
  }

  public void setModel(String model) {
    this.Model = model;
  }

  public void setStorageSpace(String storageSpace) {
    this.StorageSpace = storageSpace;
  }

  public void setColor(String color) {
    this.Color = color;
  }

  public void setPrice(Double price) {
    this.Price = price;
  }

  public String getCompany() {
    return this.Company;
  }

  public String getModel() {
    return this.Model;
  }

  public String getStorageSpace() {
    return this.StorageSpace;

  }

  public String getColor() {
    return this.Color;
  }

  public Double getPrice() {
    return this.Price;
  }
  // #endregion

  public Integer TryParseIntStorage() {
    /// Precondition:
    // assume format is as follows: 'xxx YB' where x's are digits and 'YB' is units
    /// return value is converted to GB units
    try {
      String[] parser = this.StorageSpace.trim().split(" ");
      Integer number = Integer.parseInt(parser[0]);
      String unit = parser[1];
      if (unit.equals("GB")) {
        return number;
      }
      if (unit.equals("TB")) {
        return number * 1000;
      }

      if (unit.equals("MB")) {
        return number / 1000;
      }
    } catch (NumberFormatException e) {
      System.out.println("Invalid number format");
      return 0;

    }
    return null;

  }
}
