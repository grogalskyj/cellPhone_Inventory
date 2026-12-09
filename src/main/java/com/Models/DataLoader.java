package com.Models;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataLoader {

  private static String dataPath = "Data\\cellphonedata.txt";

  public static CellPhoneInventory _cellPhoneInventory = loadCellPhoneInventoryData();

  public static InputParameters _InputParametersFullSet = new InputParameters(_cellPhoneInventory);

  private DataLoader() {

  }

  private static CellPhoneInventory loadCellPhoneInventoryData() {
    try {

      try (Scanner fileScan = new Scanner(new File(dataPath))) {

        /// this function assumes clean ordered data as was provided; for simplicity, I
        /// implemented based off this assumption
        ArrayList<CellPhone> cellPhoneInventory = new ArrayList<CellPhone>();
        while (fileScan.hasNextLine()) {
          String[] line = fileScan.nextLine().trim().split(",");
          CellPhone cellPhone = new CellPhone(line[0], line[1], line[2], line[3], Double.valueOf(line[4]));
          cellPhoneInventory.add(cellPhone);

        }
        CellPhoneInventory fullInventory = new CellPhoneInventory();
        fullInventory.setCellPhones(cellPhoneInventory);

        return fullInventory;
      } catch (NumberFormatException e) {
        // TODO Auto-generated catch block
        return new CellPhoneInventory();
      }
    } catch (FileNotFoundException exception) {
      return new CellPhoneInventory(); /// TODO : implement error page
    }
  }

  public static CellPhoneInventory getFullCellPhoneInventory() {
    return DataLoader._cellPhoneInventory;
  }

}