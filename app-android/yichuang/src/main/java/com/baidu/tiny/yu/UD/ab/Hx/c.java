package com.baidu.tiny.yu.UD.ab.Hx;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public abstract class c {
    protected final int a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    private static class a extends c {
        private final short b;

        private a(int i, short s) {
            super(i);
            this.b = s;
        }
    }

    protected c(int i) {
        this.a = i;
    }

    public static c a(int i, short s) {
        return new a(i, s);
    }
}
