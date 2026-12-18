package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class Transform extends Message<Transform, a> {
    public static final ProtoAdapter<Transform> ADAPTER = new b();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID = 0;
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final Float tx;
    public final Float ty;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<Transform, a> {
        public Float d;
        public Float e;

        /* renamed from: f, reason: collision with root package name */
        public Float f15f;
        public Float g;
        public Float h;
        public Float i;

        public a g(Float f2) {
            this.d = f2;
            return this;
        }

        public a h(Float f2) {
            this.e = f2;
            return this;
        }

        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Transform c() {
            return new Transform(this.d, this.e, this.f15f, this.g, this.h, this.i, super.d());
        }

        public a j(Float f2) {
            this.f15f = f2;
            return this;
        }

        public a k(Float f2) {
            this.g = f2;
            return this;
        }

        public a l(Float f2) {
            this.h = f2;
            return this;
        }

        public a m(Float f2) {
            this.i = f2;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<Transform> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Transform c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 != -1) {
                    switch (f2) {
                        case 1:
                            aVar.g((Float) ProtoAdapter.h.c(cVar));
                            break;
                        case 2:
                            aVar.h((Float) ProtoAdapter.h.c(cVar));
                            break;
                        case 3:
                            aVar.j((Float) ProtoAdapter.h.c(cVar));
                            break;
                        case 4:
                            aVar.k((Float) ProtoAdapter.h.c(cVar));
                            break;
                        case 5:
                            aVar.l((Float) ProtoAdapter.h.c(cVar));
                            break;
                        case 6:
                            aVar.m((Float) ProtoAdapter.h.c(cVar));
                            break;
                        default:
                            FieldEncoding g = cVar.g();
                            aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                            break;
                    }
                } else {
                    cVar.d(c);
                    return aVar.c();
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, Transform transform) {
            Float f2 = transform.a;
            if (f2 != null) {
                ProtoAdapter.h.k(dVar, 1, f2);
            }
            Float f3 = transform.b;
            if (f3 != null) {
                ProtoAdapter.h.k(dVar, 2, f3);
            }
            Float f4 = transform.c;
            if (f4 != null) {
                ProtoAdapter.h.k(dVar, 3, f4);
            }
            Float f5 = transform.d;
            if (f5 != null) {
                ProtoAdapter.h.k(dVar, 4, f5);
            }
            Float f6 = transform.tx;
            if (f6 != null) {
                ProtoAdapter.h.k(dVar, 5, f6);
            }
            Float f7 = transform.ty;
            if (f7 != null) {
                ProtoAdapter.h.k(dVar, 6, f7);
            }
            dVar.g(transform.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Transform transform) {
            Float f2 = transform.a;
            int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
            Float f3 = transform.b;
            int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
            Float f4 = transform.c;
            int m3 = m2 + (f4 != null ? ProtoAdapter.h.m(3, f4) : 0);
            Float f5 = transform.d;
            int m4 = m3 + (f5 != null ? ProtoAdapter.h.m(4, f5) : 0);
            Float f6 = transform.tx;
            int m5 = m4 + (f6 != null ? ProtoAdapter.h.m(5, f6) : 0);
            Float f7 = transform.ty;
            return m5 + (f7 != null ? ProtoAdapter.h.m(6, f7) : 0) + transform.unknownFields().size();
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_A = valueOf;
        DEFAULT_B = valueOf;
        DEFAULT_C = valueOf;
        DEFAULT_D = valueOf;
        DEFAULT_TX = valueOf;
        DEFAULT_TY = valueOf;
    }

    public Transform(Float f2, Float f3, Float f4, Float f5, Float f6, Float f7) {
        this(f2, f3, f4, f5, f6, f7, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        return unknownFields().equals(transform.unknownFields()) && glide.x_.a.g.a.d(this.a, transform.a) && glide.x_.a.g.a.d(this.b, transform.b) && glide.x_.a.g.a.d(this.c, transform.c) && glide.x_.a.g.a.d(this.d, transform.d) && glide.x_.a.g.a.d(this.tx, transform.tx) && glide.x_.a.g.a.d(this.ty, transform.ty);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f2 = this.a;
        int hashCode2 = (hashCode + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.b;
        int hashCode3 = (hashCode2 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.c;
        int hashCode4 = (hashCode3 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.d;
        int hashCode5 = (hashCode4 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.tx;
        int hashCode6 = (hashCode5 + (f6 != null ? f6.hashCode() : 0)) * 37;
        Float f7 = this.ty;
        int hashCode7 = hashCode6 + (f7 != null ? f7.hashCode() : 0);
        ((Message) this).hashCode = hashCode7;
        return hashCode7;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a != null) {
            sb.append(", a=");
            sb.append(this.a);
        }
        if (this.b != null) {
            sb.append(", b=");
            sb.append(this.b);
        }
        if (this.c != null) {
            sb.append(", c=");
            sb.append(this.c);
        }
        if (this.d != null) {
            sb.append(", d=");
            sb.append(this.d);
        }
        if (this.tx != null) {
            sb.append(", tx=");
            sb.append(this.tx);
        }
        if (this.ty != null) {
            sb.append(", ty=");
            sb.append(this.ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    public Transform(Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        this.tx = f6;
        this.ty = f7;
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m14newBuilder() {
        a aVar = new a();
        aVar.d = this.a;
        aVar.e = this.b;
        aVar.f15f = this.c;
        aVar.g = this.d;
        aVar.h = this.tx;
        aVar.i = this.ty;
        aVar.b(unknownFields());
        return aVar;
    }
}
