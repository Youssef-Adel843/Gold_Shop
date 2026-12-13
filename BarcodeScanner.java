///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package oop;
//
//import com.github.sarxos.webcam.Webcam;
//import com.google.zxing.BinaryBitmap;
//import com.google.zxing.LuminanceSource;
//import com.google.zxing.MultiFormatReader;
//import com.google.zxing.NotFoundException;
//import com.google.zxing.Result;
//import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
//import com.google.zxing.common.HybridBinarizer;
//import java.awt.image.BufferedImage;
//
public class BarcodeScanner {}
//
//    public static String scanFromCamera() {
//        Webcam webcam = Webcam.getDefault();
//        if (webcam == null) {
//            System.out.println("No camera detected.");
//            return null;
//        }
//
//        webcam.open();
//        try {
//            System.out.println("Point the barcode at the laptop camera...");
//            while (true) {
//                BufferedImage image = webcam.getImage();
//                if (image != null) {
//                    try {
//                        LuminanceSource source = new BufferedImageLuminanceSource(image);
//                        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
//                        Result result = new MultiFormatReader().decode(bitmap);
//                        if (result != null && result.getText() != null) {
//                            return result.getText();
//                        }
//                    } catch (NotFoundException ignored) {
//                        // مفيش باركود واضح في الفريم الحالي، كمل قراءة
//                    }
//                }
//                Thread.sleep(100);
//            }
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        } finally {
//            if (webcam.isOpen()) {
//                webcam.close();
//            }
//        }
//        return null;
//    }
//
//    
//}
