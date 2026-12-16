package com.bytedance.lighten.loader;

import com.facebook.drawee.d.q;

/* compiled from: ScaleTypeUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class v {
    private static final q.b a = q.b.g;

    /* compiled from: ScaleTypeUtils.java */
    /* renamed from: com.bytedance.lighten.loader.v$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.bytedance.lighten.a.t.values().length];
            a = iArr;
            try {
                iArr[com.bytedance.lighten.a.t.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.bytedance.lighten.a.t.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.bytedance.lighten.a.t.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.bytedance.lighten.a.t.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.bytedance.lighten.a.t.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.bytedance.lighten.a.t.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.bytedance.lighten.a.t.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.bytedance.lighten.a.t.FOCUS_CROP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static q.b a(com.bytedance.lighten.a.t tVar) {
        q.b bVar = a;
        switch (AnonymousClass1.a[tVar.ordinal()]) {
            case 1:
                return q.b.a;
            case 2:
                return q.b.b;
            case 3:
                return q.b.d;
            case 4:
                return q.b.c;
            case 5:
                return q.b.e;
            case 6:
                return q.b.g;
            case 7:
                return q.b.f;
            case 8:
                return q.b.h;
            default:
                return bVar;
        }
    }
}
