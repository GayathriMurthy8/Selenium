package datadriven.Methods;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

public class Utilizer {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	UpdateDataIntoExcel u=new UpdateDataIntoExcel();
	u.updateDataMultiple("CustomerData", 1, 1, "Gayi");
}
}
