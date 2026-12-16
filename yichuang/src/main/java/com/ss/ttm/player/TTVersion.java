package com.ss.ttm.player;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTVersion {
    public static final boolean ENABLE_AUDIO_EFFECT = false;
    public static final boolean ENABLE_BORINGSSL = true;
    public static final boolean ENABLE_EXT_LIBYUV = false;
    public static final boolean ENABLE_EXT_SSL = false;
    public static final boolean ENABLE_SHARED_FFMPEG = true;
    public static final int VERSION = 210782090;
    public static final String VERSION_INFO = "2022-04-14 06:46:43";
    public static final String VERSION_NAME = "2.10.78.20";

    public static void saveVersionInfo() {
        TTPlayerConfiger.setValue(15, "2022-04-14 06:46:43");
        TTPlayerConfiger.setValue(13, 210782090);
        TTPlayerConfiger.setValue(14, "2.10.78.20");
    }
}
