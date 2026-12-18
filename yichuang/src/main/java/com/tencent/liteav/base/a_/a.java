package com.tencent.liteav.base.a_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class a {
    public static a a;
    private int b = 60;
    private int c = 70;
    private int d = 80;
    private int e = 50;
    private int f = 10;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public final long a(String str, String str2) {
        int i;
        if (!"Video".equals(str)) {
            return 0L;
        }
        if ("SWToHWThreshold_CheckCount".equals(str2)) {
            i = this.f;
        } else if ("SWToHWThreshold_CPU".equals(str2)) {
            i = this.b;
        } else if ("SWToHWThreshold_CPU_MAX".equals(str2)) {
            i = this.d;
        } else if ("SWToHWThreshold_FPS".equals(str2)) {
            i = this.c;
        } else {
            if (!"SWToHWThreshold_FPS_MIN".equals(str2)) {
                return 0L;
            }
            i = this.e;
        }
        return i;
    }
}
