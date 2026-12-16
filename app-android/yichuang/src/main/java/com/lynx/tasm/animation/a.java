package com.lynx.tasm.animation;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnimationInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements Cloneable {
    private String a;
    private long b;
    private long c;
    private int d;
    private int e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;

    public a() {
        this.l = -1;
        this.n = -1;
    }

    public a(a aVar) {
        this.l = -1;
        this.n = -1;
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.n;
        this.o = aVar.o;
    }

    public void a(int i) {
        this.d = i;
    }

    public String a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public float f() {
        return this.f;
    }

    public float g() {
        return this.g;
    }

    public float h() {
        return this.h;
    }

    public float i() {
        return this.i;
    }

    public int j() {
        return this.j;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public int m() {
        return this.m;
    }

    public int n() {
        return this.n;
    }

    public int o() {
        return (int) this.f;
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(long j) {
        this.b = j;
    }

    public void b(long j) {
        this.c = j;
    }

    public void b(int i) {
        this.e = i;
    }

    public void a(float f) {
        this.f = f;
    }

    public void b(float f) {
        this.g = f;
    }

    public void c(float f) {
        this.h = f;
    }

    public void d(float f) {
        this.i = f;
    }

    public void c(int i) {
        this.j = i;
    }

    public void d(int i) {
        this.k = i;
    }

    public void e(int i) {
        this.l = i;
    }

    public void f(int i) {
        this.m = i;
    }

    public void g(int i) {
        this.n = i;
    }

    public int a(ReadableArray readableArray, int i) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null || readableArray2.size() < 6) {
            b(0);
            c(0);
            a(0.0f);
            b(0.0f);
            c(0.0f);
            d(0.0f);
            return i;
        }
        b(readableArray2.getInt(i));
        c(readableArray2.getInt(i + 1));
        a((float) readableArray2.getDouble(i + 2));
        b((float) readableArray2.getDouble(i + 3));
        c((float) readableArray2.getDouble(i + 4));
        d((float) readableArray2.getDouble(i + 5));
        return i + 6;
    }

    public void a(int i, float f, float f2, float f3, float f4, int i2) {
        b(i);
        c(i2);
        a(f);
        b(f2);
        c(f3);
        d(f4);
    }

    public static a a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null) {
            return null;
        }
        if (readableArray2.size() != 13) {
            LLog.c();
        }
        a aVar = new a();
        aVar.a(readableArray2.getString(0));
        aVar.a(readableArray2.getLong(1));
        int a = aVar.a(readableArray2, 2);
        int i = a + 1;
        aVar.b(readableArray2.getLong(a));
        int i2 = i + 1;
        aVar.d(readableArray2.getInt(i) - 1);
        int i3 = i2 + 1;
        aVar.f(readableArray2.getInt(i2));
        aVar.e(readableArray2.getInt(i3));
        aVar.g(readableArray2.getInt(i3 + 1));
        return aVar;
    }

    public boolean a(a aVar) {
        return aVar != null && g(aVar) && this.n == aVar.n;
    }

    public boolean b(a aVar) {
        return g(aVar) && this.n != aVar.n;
    }

    public static boolean c(a aVar) {
        return aVar.m() == 1 || aVar.m() == 3;
    }

    public static boolean d(a aVar) {
        return aVar.m() == 2 || aVar.m() == 3;
    }

    public static boolean e(a aVar) {
        return aVar.l() == 1 || aVar.l() == 3;
    }

    public static boolean f(a aVar) {
        return aVar.l() == 2 || aVar.l() == 3;
    }

    private boolean g(a aVar) {
        return aVar != null && this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.m == aVar.m && this.o == aVar.o;
    }
}
