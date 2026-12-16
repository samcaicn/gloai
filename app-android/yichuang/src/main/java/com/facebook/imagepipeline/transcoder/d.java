package com.facebook.imagepipeline.transcoder;

import android.graphics.Matrix;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.RotationOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: JpegTranscoderUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static final com.facebook.common.internal.d<Integer> a = com.facebook.common.internal.d.a(2, 7, 4, 5);

    public static int a(float f, float f2) {
        return (int) (f2 + (f * 8.0f));
    }

    public static boolean b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static boolean a(int i) {
        return i >= 0 && i <= 270 && i % 90 == 0;
    }

    public static int a(RotationOptions rotationOptions, @Nullable com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.g.e eVar, boolean z) {
        if (!z || dVar == null) {
            return 8;
        }
        int a2 = a(rotationOptions, eVar);
        int b = a.contains(Integer.valueOf(eVar.m())) ? b(rotationOptions, eVar) : 0;
        boolean z2 = a2 == 90 || a2 == 270 || b == 5 || b == 7;
        int a3 = a(a(dVar, z2 ? eVar.o() : eVar.n(), z2 ? eVar.n() : eVar.o()), dVar.d);
        if (a3 > 8) {
            return 8;
        }
        if (a3 < 1) {
            return 1;
        }
        return a3;
    }

    public static int a(RotationOptions rotationOptions, com.facebook.imagepipeline.g.e eVar) {
        if (!rotationOptions.e()) {
            return 0;
        }
        int a2 = a(eVar);
        return rotationOptions.d() ? a2 : (a2 + rotationOptions.f()) % 360;
    }

    public static int b(RotationOptions rotationOptions, com.facebook.imagepipeline.g.e eVar) {
        int m = eVar.m();
        com.facebook.common.internal.d<Integer> dVar = a;
        int indexOf = dVar.indexOf(Integer.valueOf(m));
        if (indexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(dVar.get((indexOf + ((rotationOptions.d() ? 0 : rotationOptions.f()) / 90)) % dVar.size()), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public static float a(com.facebook.imagepipeline.common.d dVar, int i, int i2) {
        if (dVar == null) {
            return 1.0f;
        }
        float f = i;
        float f2 = i2;
        float max = Math.max(dVar.a / f, dVar.b / f2);
        if (f * max > dVar.c) {
            max = dVar.c / f;
        }
        return f2 * max > dVar.c ? dVar.c / f2 : max;
    }

    public static int c(int i) {
        return Math.max(1, 8 / i);
    }

    @Nullable
    public static Matrix a(com.facebook.imagepipeline.g.e eVar, RotationOptions rotationOptions) {
        if (a.contains(Integer.valueOf(eVar.m()))) {
            return d(b(rotationOptions, eVar));
        }
        int a2 = a(rotationOptions, eVar);
        if (a2 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(a2);
        return matrix;
    }

    @Nullable
    private static Matrix d(int i) {
        Matrix matrix = new Matrix();
        if (i == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else if (i == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else {
            if (i != 5) {
                return null;
            }
            matrix.setRotate(90.0f);
            matrix.postScale(-1.0f, 1.0f);
        }
        return matrix;
    }

    private static int a(com.facebook.imagepipeline.g.e eVar) {
        int l = eVar.l();
        if (l == 90 || l == 180 || l == 270) {
            return eVar.l();
        }
        return 0;
    }
}
