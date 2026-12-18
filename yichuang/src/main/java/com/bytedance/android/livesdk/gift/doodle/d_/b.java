package com.bytedance.android.livesdk.gift.doodle.d_;

import java.util.ArrayList;
import java.util.List;

/* compiled from: NativeDoodleMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.livesdk.gift.platform.business.normal.e.a {
    private float a;
    private float b;
    private List<a> c;
    private float d;
    private float e;
    private float f;
    private float g;
    private int h;

    public b(long j) {
        super(j);
        this.c = new ArrayList();
    }

    public void a(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public void a(int i, int i2, String str) {
        if (str != null) {
            this.c.add(new a(i, i2, str));
        }
    }

    public float a() {
        return this.a;
    }

    public List<a> b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }

    public void a(float f) {
        this.d = f;
    }

    public float d() {
        return this.e;
    }

    public void b(float f) {
        this.e = f;
    }

    public void b(float f, float f2) {
        this.f = f;
        this.g = f2;
    }

    public float e() {
        return this.f;
    }

    public float f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    public void a(int i) {
        this.h = i;
    }
}
