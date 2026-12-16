package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import f.b.a.f;
import f.b.a.q.b.c;
import f.b.a.q.b.n;
import f.b.a.s.i.m;
import f.b.a.s.j.b;
import f.b.a.s.k.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class PolystarShape implements b {
    public final String a;
    public final Type b;
    public final f.b.a.s.i.b c;
    public final m<PointF, PointF> d;
    public final f.b.a.s.i.b e;
    public final f.b.a.s.i.b f;
    public final f.b.a.s.i.b g;
    public final f.b.a.s.i.b h;
    public final f.b.a.s.i.b i;
    public final boolean j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, f.b.a.s.i.b bVar, m<PointF, PointF> mVar, f.b.a.s.i.b bVar2, f.b.a.s.i.b bVar3, f.b.a.s.i.b bVar4, f.b.a.s.i.b bVar5, f.b.a.s.i.b bVar6, boolean z) {
        this.a = str;
        this.b = type;
        this.c = bVar;
        this.d = mVar;
        this.e = bVar2;
        this.f = bVar3;
        this.g = bVar4;
        this.h = bVar5;
        this.i = bVar6;
        this.j = z;
    }

    public c a(f fVar, a aVar) {
        return new n(fVar, aVar, this);
    }

    public f.b.a.s.i.b b() {
        return this.f;
    }

    public f.b.a.s.i.b c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public f.b.a.s.i.b e() {
        return this.g;
    }

    public f.b.a.s.i.b f() {
        return this.i;
    }

    public f.b.a.s.i.b g() {
        return this.c;
    }

    public m<PointF, PointF> h() {
        return this.d;
    }

    public f.b.a.s.i.b i() {
        return this.e;
    }

    public Type j() {
        return this.b;
    }

    public boolean k() {
        return this.j;
    }
}
