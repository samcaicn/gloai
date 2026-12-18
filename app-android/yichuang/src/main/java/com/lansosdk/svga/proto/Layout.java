package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class Layout extends Message<Layout, a> {
    public static final ProtoAdapter<Layout> ADAPTER = new b();
    public static final Float DEFAULT_HEIGHT;
    public static final Float DEFAULT_WIDTH;
    public static final Float DEFAULT_X;
    public static final Float DEFAULT_Y;
    private static final long serialVersionUID = 0;
    public final Float height;
    public final Float width;
    public final Float x;
    public final Float y;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<Layout, a> {
        public Float d;
        public Float e;

        /* renamed from: f, reason: collision with root package name */
        public Float f6f;
        public Float g;

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Layout c() {
            return new Layout(this.d, this.e, this.f6f, this.g, super.d());
        }

        public a h(Float f2) {
            this.g = f2;
            return this;
        }

        public a i(Float f2) {
            this.f6f = f2;
            return this;
        }

        public a j(Float f2) {
            this.d = f2;
            return this;
        }

        public a k(Float f2) {
            this.e = f2;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<Layout> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
        }

        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Layout c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    aVar.j((Float) ProtoAdapter.h.c(cVar));
                } else if (f2 == 2) {
                    aVar.k((Float) ProtoAdapter.h.c(cVar));
                } else if (f2 == 3) {
                    aVar.i((Float) ProtoAdapter.h.c(cVar));
                } else if (f2 != 4) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.h((Float) ProtoAdapter.h.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, Layout layout) {
            Float f2 = layout.x;
            if (f2 != null) {
                ProtoAdapter.h.k(dVar, 1, f2);
            }
            Float f3 = layout.y;
            if (f3 != null) {
                ProtoAdapter.h.k(dVar, 2, f3);
            }
            Float f4 = layout.width;
            if (f4 != null) {
                ProtoAdapter.h.k(dVar, 3, f4);
            }
            Float f5 = layout.height;
            if (f5 != null) {
                ProtoAdapter.h.k(dVar, 4, f5);
            }
            dVar.g(layout.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Layout layout) {
            Float f2 = layout.x;
            int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
            Float f3 = layout.y;
            int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
            Float f4 = layout.width;
            int m3 = m2 + (f4 != null ? ProtoAdapter.h.m(3, f4) : 0);
            Float f5 = layout.height;
            return m3 + (f5 != null ? ProtoAdapter.h.m(4, f5) : 0) + layout.unknownFields().size();
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_X = valueOf;
        DEFAULT_Y = valueOf;
        DEFAULT_WIDTH = valueOf;
        DEFAULT_HEIGHT = valueOf;
    }

    public Layout(Float f2, Float f3, Float f4, Float f5) {
        this(f2, f3, f4, f5, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout layout = (Layout) obj;
        return unknownFields().equals(layout.unknownFields()) && glide.x_.a.g.a.d(this.x, layout.x) && glide.x_.a.g.a.d(this.y, layout.y) && glide.x_.a.g.a.d(this.width, layout.width) && glide.x_.a.g.a.d(this.height, layout.height);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f2 = this.x;
        int hashCode2 = (hashCode + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.y;
        int hashCode3 = (hashCode2 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.width;
        int hashCode4 = (hashCode3 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.height;
        int hashCode5 = hashCode4 + (f5 != null ? f5.hashCode() : 0);
        ((Message) this).hashCode = hashCode5;
        return hashCode5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.x != null) {
            sb.append(", x=");
            sb.append(this.x);
        }
        if (this.y != null) {
            sb.append(", y=");
            sb.append(this.y);
        }
        if (this.width != null) {
            sb.append(", width=");
            sb.append(this.width);
        }
        if (this.height != null) {
            sb.append(", height=");
            sb.append(this.height);
        }
        StringBuilder replace = sb.replace(0, 2, "Layout{");
        replace.append('}');
        return replace.toString();
    }

    public Layout(Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.x = f2;
        this.y = f3;
        this.width = f4;
        this.height = f5;
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m4newBuilder() {
        a aVar = new a();
        aVar.d = this.x;
        aVar.e = this.y;
        aVar.f6f = this.width;
        aVar.g = this.height;
        aVar.b(unknownFields());
        return aVar;
    }
}
