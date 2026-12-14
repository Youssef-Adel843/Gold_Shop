package org.example.shop_job2;


import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;

import java.nio.file.Path;
import java.nio.file.Paths;

public class SimpleBarcode {
    
public  void simpleBarcode(String code) throws Exception {
         int width = 300;
        int height = 100;

        Code128Writer writer = new Code128Writer();
        BitMatrix matrix = writer.encode(code, BarcodeFormat.CODE_128, width, height);

        Path file = Paths.get("barcode"+code+".png");
        MatrixToImageWriter.writeToPath(matrix, "PNG", file);

        System.out.println("Build Successfuly:" + file.toAbsolutePath());
    }
}
