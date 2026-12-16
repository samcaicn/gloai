package com.oplus.olc;

import com.oplus.dft.Postman;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PostmanManager {
    private PostmanManager() {
    }

    public static void initHeap(int fieldId, long size) {
        Postman.initDftHeap(fieldId, size);
    }

    public static void freeHeap(int fieldId) {
        Postman.freeDftHeap(fieldId);
    }

    public static void flushHeap(int fieldId) {
        Postman.flushDftHeap(fieldId);
    }

    public static int println(int fieldId, int prio, String tag, String msg) {
        return Postman.nativedftPrintlnNative(fieldId, prio, tag, msg);
    }
}
