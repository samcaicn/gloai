package com.lynx.tasm;

import com.lynx.tasm.base.LLog;

/* compiled from: LynxGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    static int a = 0;
    public static String b = "-1";
    private String c;
    private String d;
    private boolean e;
    private String[] f;
    private boolean g;
    private boolean h;
    private boolean i;

    public static l a(String str, String[] strArr) {
        return new l(str, a(), strArr, false, false, false, false);
    }

    public static l a(String str, String[] strArr, boolean z, boolean z2) {
        return new l(str, a(), strArr, z, z2, false, false);
    }

    static String a() {
        String format = String.format("%d", Integer.valueOf(a));
        a++;
        return format;
    }

    l(String str, String str2, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4) {
        this.c = str;
        this.f = strArr;
        this.g = z2;
        this.d = str2;
        this.e = z;
        this.i = z3;
        this.h = z4;
        LLog.c("LynxGroup", "LynxGroup init with name " + str + ", id: " + str2 + ", enableCanvas: " + z2 + ", enableDynamicV8: " + z3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.g;
    }

    public boolean e() {
        return this.h;
    }

    public String[] f() {
        return this.f;
    }

    public boolean g() {
        return this.i;
    }
}
