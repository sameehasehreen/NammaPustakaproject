package com.nammapustaka.utils;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class QrUtils {

    private static final int QR_SIZE = 512;

    /**
     * Generate a QR code Bitmap for a given book ID.
     * QR payload format: "BOOK_<id>"
     */
    public static Bitmap generateQrBitmap(int bookId) throws WriterException {
        String qrContent = "BOOK_" + bookId;
        QRCodeWriter writer = new QRCodeWriter();
        BitMatrix matrix = writer.encode(qrContent, BarcodeFormat.QR_CODE, QR_SIZE, QR_SIZE);

        int width = matrix.getWidth();
        int height = matrix.getHeight();
        Bitmap bmp = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                bmp.setPixel(x, y, matrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
            }
        }
        return bmp;
    }

    /**
     * Parse the book ID from a scanned QR payload.
     * Returns -1 if invalid.
     */
    public static int parseBookId(String qrPayload) {
        if (qrPayload != null && qrPayload.startsWith("BOOK_")) {
            try {
                return Integer.parseInt(qrPayload.substring(5));
            } catch (NumberFormatException ignored) {}
        }
        return -1;
    }
}
