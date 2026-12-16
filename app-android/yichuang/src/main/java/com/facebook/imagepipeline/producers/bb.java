package com.facebook.imagepipeline.producers;

/* compiled from: ThumbnailSizeChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class bb {
    public static int a(int i) {
        return (int) (i * 1.3333334f);
    }

    public static boolean a(int i, int i2, com.facebook.imagepipeline.common.d dVar) {
        return dVar == null ? ((float) a(i)) >= 2048.0f && a(i2) >= 2048 : a(i) >= dVar.a && a(i2) >= dVar.b;
    }

    public static boolean a(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.common.d dVar) {
        if (eVar == null) {
            return false;
        }
        int l = eVar.l();
        if (l == 90 || l == 270) {
            return a(eVar.o(), eVar.n(), dVar);
        }
        return a(eVar.n(), eVar.o(), dVar);
    }
}
