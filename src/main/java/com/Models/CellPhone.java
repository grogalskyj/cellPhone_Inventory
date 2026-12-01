package com.Models;

import lombok.Data;

@Data
public class CellPhone {
  private String Company;

  private String Model;

  private String StorageSpace;

  private String Color;

  private double Price;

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

  public void setPrice(float price) {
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

  public String getColor(String color) {
    return this.Color;
  }

  public double getPrice() {
    return this.Price;
  }
  // #endregion

}
