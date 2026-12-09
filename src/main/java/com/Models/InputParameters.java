package com.Models;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Dictionary;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class InputParameters {

  private Map<String, List<String>> companyBrandMap;

  private Double minPrice;

  private Double maxPrice;

  private Integer minStorageSpace;

  private Integer maxStorageSpace;

  private List<String> Colors;

  private List<String> Companies;

  private List<String> Brands;

  public InputParameters(CellPhoneInventory inventory) {
    List<CellPhone> cellPhones = inventory.getCellPhones();
    setColor(cellPhones);
    setCompanies(cellPhones);
    setBrands(cellPhones);
    setCompanyBrandMap(cellPhones);
    setMaxPricing(cellPhones);
    setMinPricing(cellPhones);
    setMinStorage(cellPhones);
    setMaxStorage(cellPhones);
  }

  public InputParameters(InputParametersDTO dto) {
    this.Colors = dto.getColors();
    this.Companies = dto.getCompanies();
    this.Brands = dto.getModels();
    this.maxPrice = dto.getMaxPrice();
    this.minStorageSpace = dto.getMinStorageSpace();

  }

  // #region getters/setters
  public List<String> getCompanies() {

    return this.Companies;

  }

  public List<String> getColors() {
    return this.Colors;
  }

  public List<String> getBrands() {
    return this.Brands;
  }

  public ArrayList<String> getSelectedCompanyBrands(ArrayList<String> companies) {
    ArrayList<String> associatedBrands = new ArrayList<>();
    for (String key : companies) {
      for (String brand : companyBrandMap.get(key))
        associatedBrands.add(brand);
    }
    return associatedBrands;
  }

  public Map<String, List<String>> getCompanyBrandMap() {
    return this.companyBrandMap;
  }

  public Integer getMaxStorageSpace() {
    return this.maxStorageSpace;
  }

  public Integer getMinStorageSpace() {
    return this.minStorageSpace;
  }

  public Double getMinPrice() {
    return this.minPrice;
  }

  public Double getMaxPrice() {
    return this.maxPrice;
  }

  public void setColor(List<CellPhone> cellPhones) {
    this.Colors = new ArrayList<>(cellPhones.stream()
        .map(CellPhone::getColor)
        .distinct()
        .collect(Collectors.toList()));

  }

  public void setCompanies(List<CellPhone> cellPhones) {
    this.Companies = new ArrayList<>(cellPhones.stream()
        .map(CellPhone::getCompany)
        .distinct()
        .collect(Collectors.toList()));
  }

  public void setBrands(List<CellPhone> cellPhones) {
    this.Brands = new ArrayList<>(cellPhones.stream()
        .map(CellPhone::getModel)
        .distinct()
        .collect(Collectors.toList()));

  }

  public void setCompanyBrandMap(List<CellPhone> cellPhones) {

    this.companyBrandMap = cellPhones.stream()
        .collect(Collectors.groupingBy(
            CellPhone::getCompany,
            Collectors.mapping(CellPhone::getModel,
                Collectors.collectingAndThen(Collectors.toList(), list -> list.stream().distinct().toList()))));

  }

  public void setMaxPricing(List<CellPhone> cellPhones) {
    this.maxPrice = cellPhones.stream()
        .mapToDouble(CellPhone::getPrice).max().orElseThrow(NoSuchElementException::new);

  }

  public void setMinPricing(List<CellPhone> cellPhones) {
    this.minPrice = cellPhones.stream()
        .mapToDouble(CellPhone::getPrice).min().orElseThrow(NoSuchElementException::new);

  }

  public void setMinStorage(List<CellPhone> cellPhones) {
    this.minStorageSpace = cellPhones.stream().mapToInt(CellPhone::TryParseIntStorage).min()
        .orElseThrow(NoSuchElementException::new);
  }

  public void setMaxStorage(List<CellPhone> cellPhones) {
    this.maxStorageSpace = cellPhones.stream().mapToInt(CellPhone::TryParseIntStorage).max()
        .orElseThrow(NoSuchElementException::new);
  }

  //// #endregion getters/setters
  ///
  public List<CellPhone> filterInventory() {
    CellPhoneInventory fullInventory = DataLoader._cellPhoneInventory;
    List<CellPhone> cellPhones = fullInventory.getCellPhones();
    List<CellPhone> filteredCellPhones = cellPhones.stream()
        .filter(cellphone -> this.Companies.size() != 0 ? this.Companies.contains(cellphone.getCompany()) : true)
        .filter(cellphone -> this.Brands.size() != 0 ? this.Brands.contains(cellphone.getModel()) : true)
        .filter(cellphone -> this.Colors.size() != 0 ? this.Colors.contains(cellphone.getColor()) : true)
        .filter(cellphone -> this.maxPrice != null ? cellphone.getPrice() <= this.maxPrice : true)
        .filter(
            cellPhone -> this.minStorageSpace != null ? cellPhone.TryParseIntStorage() >= this.minStorageSpace : true)
        .toList();

    return filteredCellPhones;

  }

}
