package org.example;


import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;


public class Main {




        public static void geradorDeQRCode(String url, String caminho, int largura, int altura) throws WriterException, IOException{

            Map<EncodeHintType, Object> configurações = new HashMap<>();
            configurações.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            configurações.put(EncodeHintType.CHARACTER_SET, "UTF-8");

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(url, BarcodeFormat.QR_CODE,largura,altura, configurações);

            Path filePath = FileSystems.getDefault().getPath(caminho);
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", filePath);

            System.out.println("Gerei seu QR code la amigão 😉");

        }

        public static void main(String [] args){

            String filePath = "QR_code_aqui.png";
            int qrCodeWidth = 300;
            int qrCodeHeight = 300;

            try(Scanner read = new Scanner(System.in)){

                System.out.println("===========================================");
                System.out.println(" QR CODE generator aqui mesmo");
                System.out.println("===========================================");

                System.out.println(" Digite o texto ou URL para gerar: ");
                String  urlParaCodificacao = read.nextLine();

                if(urlParaCodificacao == null || urlParaCodificacao.trim().isEmpty()){

                    System.out.println("Erro não foi possível gerar o QR code");
                    return;
                }
                geradorDeQRCode(urlParaCodificacao, filePath, qrCodeWidth, qrCodeHeight);

            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (WriterException e) {
                throw new RuntimeException(e);
            }

        }



    }
