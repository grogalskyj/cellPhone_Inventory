package com.Models;

import java.util.List;

public class InputParametersDTO {

  private List<String> Colors;

  private List<String> Companies;

  private List<String> Models;

  private double maxPrice;

  private Integer maxStorageSpace;

  public InputParametersDTO(List<String> colors, List<String> companies, List<String> models, double maxPrice,
      Integer maxStorageSpace) {
    this.Colors = colors;
    this.Companies = companies;
    this.Models = models;
    this.maxPrice = maxPrice;
    this.maxStorageSpace = maxStorageSpace;
  }

  public InputParametersDTO() {
  }

  public List<String> getColors() {
    return Colors;
  }

  public void setColors(List<String> colors) {
    Colors = colors;
  }

  public List<String> getCompanies() {
    return Companies;
  }

  public void setCompanies(List<String> companies) {
    Companies = companies;
  }

  public List<String> getModels() {
    return Models;
  }

  public void setModels(List<String> models) {
    Models = models;
  }

  public double getMaxPrice() {
    return maxPrice;
  }

  public void setMaxPrice(double maxPrice) {
    this.maxPrice = maxPrice;
  }

  public Integer getMaxStorageSpace() {
    return maxStorageSpace;
  }

  public void setMaxStorageSpace(Integer maxStorageSpace) {
    this.maxStorageSpace = maxStorageSpace;
  }

}
