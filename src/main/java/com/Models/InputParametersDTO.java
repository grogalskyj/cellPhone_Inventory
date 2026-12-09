package com.Models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InputParametersDTO {

  @JsonProperty("Colors")
  private List<String> Colors;

  @JsonProperty("Companies")
  private List<String> Companies;

  @JsonProperty("Models")
  private List<String> Models;

  @JsonProperty("MaxPrice")
  private Double maxPrice;

  @JsonProperty("MaxStorageSpace")
  private Integer maxStorageSpace;

  @JsonProperty("MinStorageSpace")
  private Integer minStorageSpace;

  public InputParametersDTO(List<String> colors, List<String> companies, List<String> models, Double maxPrice,
      Integer minStorageSpace) {
    this.Colors = colors;
    this.Companies = companies;
    this.Models = models;
    this.maxPrice = maxPrice;
    this.minStorageSpace = minStorageSpace;

  }

  public Integer getMinStorageSpace() {
    return minStorageSpace;
  }

  public void setMinStorageSpace(Integer minStorageSpace) {
    this.minStorageSpace = minStorageSpace;
  }

  public InputParametersDTO() {
  }

  public List<String> getColors() {
    return this.Colors;
  }

  public void setColors(List<String> colors) {
    Colors = colors;
  }

  public List<String> getCompanies() {
    return this.Companies;
  }

  public void setCompanies(List<String> companies) {
    Companies = companies;
  }

  public List<String> getModels() {
    return this.Models;
  }

  public void setModels(List<String> models) {
    Models = models;
  }

  public Double getMaxPrice() {
    return this.maxPrice;
  }

  public void setMaxPrice(Double maxPrice) {
    this.maxPrice = maxPrice;
  }

  public Integer getMaxStorageSpace() {
    return this.maxStorageSpace;
  }

  public void setMaxStorageSpace(Integer maxStorageSpace) {
    this.maxStorageSpace = maxStorageSpace;
  }

}
