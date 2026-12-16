package com.meicam.sdk;

import android.media.Image;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoFrameInfo {
    public static final int VIDEO_FRAME_COLOR_PRIMARIES_BT2020 = 2;
    public static final int VIDEO_FRAME_COLOR_PRIMARIES_BT709 = 1;
    public static final int VIDEO_FRAME_COLOR_PRIMARIES_DISPLAY_P3 = 3;
    public static final int VIDEO_FRAME_COLOR_TRANSFER_ARIB_STD_B67 = 3;
    public static final int VIDEO_FRAME_COLOR_TRANSFER_SMPTE2084 = 2;
    public static final int VIDEO_FRAME_COLOR_TRANSFER_sRGB = 1;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_GRAY8 = 5;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_JPG_DATA = 3;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_NV12 = 4;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_NV21 = 0;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_P010 = 6;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_RGBA = 2;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_YUV420 = 1;
    public static final int VIDEO_FRAME_PIXEL_FROMAT_YUV420P10 = 7;
    public static final int VIDEO_FRAME_YUV_COLOR_MATRIX_BT2020 = 3;
    public static final int VIDEO_FRAME_YUV_COLOR_MATRIX_BT601 = 1;
    public static final int VIDEO_FRAME_YUV_COLOR_MATRIX_BT709 = 2;
    public Image buddyImage;
    public int displayRotation;
    public boolean flipHorizontally;
    public int frameHeight;
    public long frameTimestamp;
    public int frameWidth;
    public boolean isFullRangeYuv;

    @Deprecated
    public boolean isRec601;
    public int pixelFormat;
    public int[] planeDataOffset;
    public int rowPitchY = 0;
    public int rowPitchUV = 0;
    public int yuvColorMatrix = 0;
    public int colorPrimaries = 1;
    public int colorTransfer = 1;
}
