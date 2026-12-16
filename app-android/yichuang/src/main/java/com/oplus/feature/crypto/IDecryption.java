package com.oplus.feature.crypto;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IDecryption {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Dummy implements IDecryption {
    }

    default String decrypt(String data, String version) {
        return data;
    }

    default int decrypt(int data, String version) {
        return data;
    }
}
