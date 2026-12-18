package com.lynx.tasm.e_.a;

import android.graphics.Canvas;
import android.os.Build;

/* compiled from: RenderNodeCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a {
    private static boolean a;

    public abstract Canvas a(int i, int i2);

    public abstract void a(int i, int i2, int i3, int i4);

    public abstract void a(Canvas canvas);

    public abstract void b(Canvas canvas);

    abstract void c();

    public abstract boolean d();

    public static boolean a() {
        return a;
    }

    public static a b() {
        a bVar;
        if (Build.VERSION.SDK_INT >= 29) {
            bVar = new g();
        } else if (Build.VERSION.SDK_INT >= 23) {
            bVar = new f();
        } else if (Build.VERSION.SDK_INT >= 21) {
            bVar = new e();
        } else if (Build.VERSION.SDK_INT >= 18) {
            bVar = new d();
        } else if (Build.VERSION.SDK_INT >= 16) {
            bVar = new c();
        } else if (Build.VERSION.SDK_INT >= 14) {
            bVar = new b();
        } else {
            throw new RuntimeException("unsupport version" + Build.VERSION.SDK_INT);
        }
        bVar.c();
        return bVar;
    }
}
