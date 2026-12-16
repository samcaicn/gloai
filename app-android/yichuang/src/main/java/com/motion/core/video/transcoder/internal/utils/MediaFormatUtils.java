package com.motion.core.video.transcoder.internal.utils;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaFormatUtils {
    public static final int COLOR_STANDARD_DCI_P3 = 10;
    public static final int COLOR_TRANSFER_SRGB = 2;
    public static final int FPS_30 = 30;
    public static final String KEY_DISABLE_TONEMAP_FILTER = "disable-tonemap-filter";
    public static final int ROTATE_270 = 270;
    public static final int ROTATE_90 = 90;
    private static final String TAG = "MediaFormatUtils";

    public static boolean isVideo(MediaFormat format) {
        return (format == null || format.getString("mime") == null || !format.getString("mime").startsWith("video/")) ? false : true;
    }

    public static boolean isAudio(MediaFormat format) {
        return (format == null || format.getString("mime") == null || !format.getString("mime").startsWith("audio/")) ? false : true;
    }

    public static String getMineType(MediaFormat format) {
        return format.getString("mime");
    }

    public static int getWidth(MediaFormat format) {
        return getInteger(format, "width", 0);
    }

    public static int getInteger(MediaFormat format, String key, int defaultValue) {
        return format.getInteger(key, defaultValue);
    }

    public static int getHeight(MediaFormat format) {
        return getInteger(format, "height", 0);
    }

    public static boolean isHLG(MediaFormat format) {
        return getInteger(format, "color-transfer", -1) == 7;
    }

    public static boolean isSDR(MediaFormat format) {
        return getInteger(format, "color-transfer", -1) == 3;
    }

    public static int getColorStandard(MediaFormat format) {
        return getInteger(format, "color-standard", -1);
    }

    public static int getColorTransfer(MediaFormat format) {
        return getInteger(format, "color-transfer", -1);
    }

    public static int getColorRange(MediaFormat format) {
        return getInteger(format, "color-range", -1);
    }

    public static int getCodecLevel(MediaFormat format) {
        return getInteger(format, "level", -1);
    }

    public static int getCodecProfile(MediaFormat format) {
        return getInteger(format, "profile", -1);
    }

    public static boolean isSupportHEVC1010102Encoder() {
        try {
            MediaCodecList mediaCodecList = new MediaCodecList(1);
            for (MediaCodecInfo codecInfo : mediaCodecList.getCodecInfos()) {
                if (codecInfo.isEncoder()) {
                    String codecName = codecInfo.getName().toLowerCase();
                    if ("c2.qti.hevc.encoder".equals(codecName) || "c2.mtk.hevc.encoder".equals(codecName)) {
                        MediaCodecInfo.CodecCapabilities caps = codecInfo.getCapabilitiesForType("video/hevc");
                        for (int colorFormat : caps.colorFormats) {
                            if (colorFormat == 2130750114) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "isSupportHEVCRGBA1010102Encoder error: " + e.getMessage());
        }
        Log.e(TAG, "Encoder do not support HEVC RGBA1010102");
        return false;
    }
}
