package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoStreamInfo {
    public static final int COLOR_TRANSFER_HLG = 2;
    public static final int COLOR_TRANSFER_SDR_VIDEO = 0;
    public static final int COLOR_TRANSFER_ST2084 = 1;
    public static final int HDR_TYPE_DOLBYVISION = 4;
    public static final int HDR_TYPE_HDR10 = 1;
    public static final int HDR_TYPE_HDR10PLUS = 3;
    public static final int HDR_TYPE_HLG = 2;
    public static final int HDR_TYPE_NONE = 0;
    public static final int HDR_TYPE_VIVID = 5;
    public static final int VIDEO_CODEC_TYPE_AV1 = 10;
    public static final int VIDEO_CODEC_TYPE_H264 = 1;
    public static final int VIDEO_CODEC_TYPE_H265 = 2;
    public static final int VIDEO_CODEC_TYPE_MJPEG = 9;
    public static final int VIDEO_CODEC_TYPE_MPEG1 = 7;
    public static final int VIDEO_CODEC_TYPE_MPEG2 = 8;
    public static final int VIDEO_CODEC_TYPE_MPEG4 = 3;
    public static final int VIDEO_CODEC_TYPE_PRORES = 11;
    public static final int VIDEO_CODEC_TYPE_UNKNOWN = 0;
    public static final int VIDEO_CODEC_TYPE_VP8 = 4;
    public static final int VIDEO_CODEC_TYPE_VP9 = 5;
    public static final int VIDEO_CODEC_TYPE_WMV = 6;
    public static final int VIDEO_ROTATION_0 = 0;
    public static final int VIDEO_ROTATION_180 = 2;
    public static final int VIDEO_ROTATION_270 = 3;
    public static final int VIDEO_ROTATION_90 = 1;
    public int colorTransfer;
    public int componentBitCount;
    public int displayRotation;
    public long duration;
    public NvsRational frameRate;
    public int hdrType;
    public int imageHeight;
    public int imageWidth;
    public int level;
    public NvsRational pixelAspectRatio;
    public int profile;
    public int videoCodecType;
}
