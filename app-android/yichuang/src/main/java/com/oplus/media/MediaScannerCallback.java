package com.oplus.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface MediaScannerCallback {
    void processFileBegin(String str);

    void processFileEnd(String str);

    void scanMtpFile(String str, String str2, int i, int i2);

    void setLocale(String str);
}
