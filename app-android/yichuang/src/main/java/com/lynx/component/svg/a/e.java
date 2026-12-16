package com.lynx.component.svg.a;

import com.lynx.component.svg.a.f;

/* compiled from: RenderOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    d a;
    f.a b;
    private float c;
    private float d;

    public e(float f, float f2) {
        this.a = null;
        this.b = null;
        this.c = 14.0f;
        this.d = 14.0f;
        this.c = f;
        this.d = f2;
    }

    public e(e eVar) {
        this.a = null;
        this.b = null;
        this.c = 14.0f;
        this.d = 14.0f;
        if (eVar == null) {
            return;
        }
        this.a = eVar.a;
        this.b = eVar.b;
        this.c = eVar.c;
        this.d = eVar.d;
    }

    public e a(float f, float f2, float f3, float f4) {
        this.b = new f.a(f, f2, f3, f4);
        return this;
    }

    public boolean a() {
        return this.b != null;
    }

    public float b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }
}
