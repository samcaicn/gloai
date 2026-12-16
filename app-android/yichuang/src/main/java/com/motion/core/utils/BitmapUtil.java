package com.motion.core.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;
import java.io.FileOutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BitmapUtil {
    public static final int JPEG_QUALITY_DEFAULT = 100;
    public static final int JPEG_QUALITY_HIGH = 100;
    public static final int JPEG_QUALITY_LOW = 90;
    public static final int JPEG_QUALITY_MAX = 100;
    public static final int JPEG_QUALITY_MIN = 0;
    private static final String TAG = "BitmapUtil";

    public static Bitmap rotateBitmap(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    public static void saveBitmapToPic(Bitmap inputBitmap, String outputFileName, Bitmap.CompressFormat format, int quality) {
        try {
            FileOutputStream out = new FileOutputStream(outputFileName);
            try {
                if (inputBitmap.compress(format, quality, out)) {
                    out.flush();
                }
                out.close();
            } finally {
            }
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
        }
    }
}
