package com.motion.core.olive.decoder.watermark;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Log;
import android.util.Size;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WatermarkUtil {
    public static final float DEG_0F = 0.0f;
    public static final int DEG_0I = 0;
    public static final float DEG_180F = 180.0f;
    public static final int DEG_180I = 180;
    public static final float DEG_270F = 270.0f;
    public static final int DEG_270I = 270;
    public static final int DEG_360I = 360;
    public static final float DEG_90F = 90.0f;
    public static final int DEG_90I = 90;
    private static final String TAG = "WatermarkUtil";

    public static boolean isFrameTypeWatermark(WatermarkPattern pattern) {
        switch (pattern) {
            case PATTERN_FRAME:
            case PATTERN_LONELY_PLANET:
            case PATTERN_STREET:
            case PATTERN_COLOR:
            case PATTERN_SPRING_FESTIVAL:
                return true;
            default:
                return false;
        }
    }

    public static Bitmap removeFrameWatermark(Bitmap srcBitmap, String path) {
        WatermarkParams watermarkParams = WatermarkFileOperator.getWatermarkParams(path);
        return removeFrameWatermark(srcBitmap, watermarkParams);
    }

    public static Bitmap removeFrameWatermark(Bitmap srcBitmap, WatermarkParams watermarkParams) {
        return removeFrameWatermark(srcBitmap, watermarkParams, 0, 0);
    }

    public static Bitmap removeFrameWatermark(Bitmap srcBitmap, WatermarkParams watermarkParams, int videoWidth, int videoHeight) {
        if (watermarkParams != null && watermarkParams.isFrameTypeWatermark() && watermarkParams.getDisplayRect() != null) {
            int orientation = watermarkParams.getRotation();
            RectF displayRect = WatermarkFileOperator.packDisplayRect(watermarkParams.getDisplayRect(), new Size(srcBitmap.getWidth(), srcBitmap.getHeight()));
            if (!displayRect.isEmpty() && videoWidth != 0 && videoHeight != 0) {
                Size videoSize = new Size(videoWidth, videoHeight);
                return generateNewBmpByOrientation(orientation, displayRect, videoSize, srcBitmap);
            }
        }
        return srcBitmap;
    }

    private static Bitmap generateNewBmpByOrientation(int orientation, RectF displayRect, Size videoSize, Bitmap srcBitmap) {
        int videoWidth;
        int videoHeight;
        float watermarkWidth = displayRect.width();
        float watermarkHeight = displayRect.height();
        int bitmapWidth = srcBitmap.getWidth();
        int bitmapHeight = srcBitmap.getHeight();
        int videoWidth2 = videoSize.getWidth();
        int videoHeight2 = videoSize.getHeight();
        if ((bitmapWidth > bitmapHeight && videoWidth2 < videoHeight2) || (bitmapWidth < bitmapHeight && videoWidth2 > videoHeight2)) {
            videoWidth = videoHeight2;
            videoHeight = videoWidth2;
        } else {
            videoWidth = videoWidth2;
            videoHeight = videoHeight2;
        }
        int realWatermarkWidth = (int) Math.ceil((bitmapHeight * watermarkHeight) / watermarkWidth);
        int realWatermarkHeight = (int) Math.ceil((bitmapWidth * watermarkHeight) / watermarkWidth);
        int realWidth = bitmapWidth - realWatermarkWidth;
        int realHeight = bitmapHeight - realWatermarkHeight;
        switch (orientation) {
            case 0:
                int num = bitmapWidth * videoHeight;
                int mod = num % videoWidth;
                if (mod == 0) {
                    realHeight = num / videoWidth;
                }
                return Bitmap.createBitmap(srcBitmap, 0, 0, bitmapWidth, realHeight, (Matrix) null, false);
            case 90:
                int num2 = bitmapHeight * videoWidth;
                int mod2 = num2 % videoHeight;
                if (mod2 == 0) {
                    realWidth = num2 / videoHeight;
                    realWatermarkWidth = bitmapWidth - realWidth;
                }
                return Bitmap.createBitmap(srcBitmap, realWatermarkWidth, 0, realWidth, bitmapHeight, (Matrix) null, false);
            case 180:
                int num3 = bitmapWidth * videoHeight;
                int mod3 = num3 % videoWidth;
                if (mod3 == 0) {
                    realHeight = num3 / videoWidth;
                    realWatermarkHeight = bitmapHeight - realHeight;
                }
                return Bitmap.createBitmap(srcBitmap, 0, realWatermarkHeight, bitmapWidth, realHeight, (Matrix) null, false);
            case 270:
                int num4 = bitmapHeight * videoWidth;
                int mod4 = num4 % videoHeight;
                if (mod4 == 0) {
                    realWidth = num4 / videoHeight;
                }
                return Bitmap.createBitmap(srcBitmap, 0, 0, realWidth, bitmapHeight, (Matrix) null, false);
            default:
                Log.e(TAG, "[generateNewBmpByOrientation] unknown orientation: " + orientation);
                return srcBitmap;
        }
    }
}
