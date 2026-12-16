package com.ss.android.ugc.aweme.live.alphaplayer.f;

import com.ss.android.ugc.aweme.live.alphaplayer.c.a;

/* compiled from: CoordinateUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static void a(a.C0011a c0011a) {
        c0011a.b(-0.5f, -0.5f);
        c0011a.a(2.0f);
        c0011a.c();
    }

    public static void a(a.C0011a c0011a, com.ss.android.ugc.aweme.live.alphaplayer.c.c cVar) {
        if (cVar.a()) {
            return;
        }
        float f2 = 1.0f - (cVar.a + cVar.c);
        float f3 = 1.0f - (cVar.b + cVar.f262d);
        c0011a.b(f2);
        c0011a.c(f3);
        c0011a.b(cVar.a, cVar.b);
    }

    public static void a(float[] fArr, float f2, float f3, float f4, float f5) {
        if (fArr == null || fArr.length < 8) {
            throw new RuntimeException("data is invalid");
        }
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f2;
        fArr[5] = f3;
        fArr[6] = f4;
        fArr[7] = f3;
    }
}
