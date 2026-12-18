package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.RotationOptions;

/* compiled from: DownsampleUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    static int b(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            int i2 = i * 2;
            double d = 1.0d / i2;
            if (d + (0.3333333432674408d * d) <= f) {
                return i;
            }
            i = i2;
        }
    }

    public static int a(RotationOptions rotationOptions, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.g.e eVar, int i) {
        int a;
        if (!com.facebook.imagepipeline.g.e.c(eVar)) {
            return 1;
        }
        float a2 = a(rotationOptions, dVar, eVar);
        if (eVar.k() == com.facebook.d.b.a) {
            a = b(a2);
        } else {
            a = a(a2);
        }
        int max = Math.max(eVar.o(), eVar.n());
        float f = dVar != null ? dVar.c : i;
        while (max / a > f) {
            a = eVar.k() == com.facebook.d.b.a ? a * 2 : a + 1;
        }
        return a;
    }

    static float a(RotationOptions rotationOptions, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.g.e eVar) {
        com.facebook.common.internal.h.a(com.facebook.imagepipeline.g.e.c(eVar));
        if (dVar == null || dVar.b <= 0 || dVar.a <= 0 || eVar.n() == 0 || eVar.o() == 0) {
            return 1.0f;
        }
        int a = a(rotationOptions, eVar);
        boolean z = a == 90 || a == 270;
        int o = z ? eVar.o() : eVar.n();
        int n = z ? eVar.n() : eVar.o();
        float f = dVar.a / o;
        float f2 = dVar.b / n;
        float max = Math.max(f, f2);
        com.facebook.common.d.a_.a("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(dVar.a), Integer.valueOf(dVar.b), Integer.valueOf(o), Integer.valueOf(n), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(max));
        return max;
    }

    static int a(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            double d = i;
            if ((1.0d / d) + ((1.0d / (Math.pow(d, 2.0d) - d)) * 0.3333333432674408d) <= f) {
                return i - 1;
            }
            i++;
        }
    }

    private static int a(RotationOptions rotationOptions, com.facebook.imagepipeline.g.e eVar) {
        if (!rotationOptions.d()) {
            return 0;
        }
        int l = eVar.l();
        com.facebook.common.internal.h.a(l == 0 || l == 90 || l == 180 || l == 270);
        return l;
    }
}
