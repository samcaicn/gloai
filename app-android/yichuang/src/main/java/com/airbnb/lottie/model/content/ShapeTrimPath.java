package com.airbnb.lottie.model.content;

import glide.b_.a.f;
import glide.b_.a.q.b.c;
import glide.b_.a.q.b.s;
import glide.b_.a.s.j.b;
import glide.b_.a.s.k.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ShapeTrimPath implements b {
    public final String a;
    public final Type b;
    public final glide.b_.a.s.i.b c;
    public final glide.b_.a.s.i.b d;
    public final glide.b_.a.s.i.b e;
    public final boolean f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public ShapeTrimPath(String str, Type type, glide.b_.a.s.i.b bVar, glide.b_.a.s.i.b bVar2, glide.b_.a.s.i.b bVar3, boolean z) {
        this.a = str;
        this.b = type;
        this.c = bVar;
        this.d = bVar2;
        this.e = bVar3;
        this.f = z;
    }

    public c a(f fVar, a aVar) {
        return new s(aVar, this);
    }

    public glide.b_.a.s.i.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public glide.b_.a.s.i.b d() {
        return this.e;
    }

    public glide.b_.a.s.i.b e() {
        return this.c;
    }

    public Type f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}
