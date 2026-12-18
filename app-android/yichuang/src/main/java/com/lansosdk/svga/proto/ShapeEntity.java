package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import glide.x_.a.f;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class ShapeEntity extends Message<ShapeEntity, a> {
    public static final ProtoAdapter<ShapeEntity> ADAPTER = new b();
    public static final ShapeType DEFAULT_TYPE = ShapeType.SHAPE;
    private static final long serialVersionUID = 0;
    public final EllipseArgs ellipse;
    public final RectArgs rect;
    public final ShapeArgs shape;
    public final ShapeStyle styles;
    public final Transform transform;
    public final ShapeType type;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class EllipseArgs extends Message<EllipseArgs, a> {
        public static final ProtoAdapter<EllipseArgs> ADAPTER = new b();
        public static final Float DEFAULT_RADIUSX;
        public static final Float DEFAULT_RADIUSY;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        public final Float radiusX;
        public final Float radiusY;
        public final Float x;
        public final Float y;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class a extends Message.a<EllipseArgs, a> {
            public Float d;
            public Float e;

            /* renamed from: f, reason: collision with root package name */
            public Float f9f;
            public Float g;

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public EllipseArgs c() {
                return new EllipseArgs(this.d, this.e, this.f9f, this.g, super.d());
            }

            public a h(Float f2) {
                this.f9f = f2;
                return this;
            }

            public a i(Float f2) {
                this.g = f2;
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
        public static final class b extends ProtoAdapter<EllipseArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, EllipseArgs.class);
            }

            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public EllipseArgs c(c cVar) {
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
                        aVar.h((Float) ProtoAdapter.h.c(cVar));
                    } else if (f2 != 4) {
                        FieldEncoding g = cVar.g();
                        aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                    } else {
                        aVar.i((Float) ProtoAdapter.h.c(cVar));
                    }
                }
            }

            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public void g(d dVar, EllipseArgs ellipseArgs) {
                Float f2 = ellipseArgs.x;
                if (f2 != null) {
                    ProtoAdapter.h.k(dVar, 1, f2);
                }
                Float f3 = ellipseArgs.y;
                if (f3 != null) {
                    ProtoAdapter.h.k(dVar, 2, f3);
                }
                Float f4 = ellipseArgs.radiusX;
                if (f4 != null) {
                    ProtoAdapter.h.k(dVar, 3, f4);
                }
                Float f5 = ellipseArgs.radiusY;
                if (f5 != null) {
                    ProtoAdapter.h.k(dVar, 4, f5);
                }
                dVar.g(ellipseArgs.unknownFields());
            }

            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public int l(EllipseArgs ellipseArgs) {
                Float f2 = ellipseArgs.x;
                int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
                Float f3 = ellipseArgs.y;
                int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
                Float f4 = ellipseArgs.radiusX;
                int m3 = m2 + (f4 != null ? ProtoAdapter.h.m(3, f4) : 0);
                Float f5 = ellipseArgs.radiusY;
                return m3 + (f5 != null ? ProtoAdapter.h.m(4, f5) : 0) + ellipseArgs.unknownFields().size();
            }
        }

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_X = valueOf;
            DEFAULT_Y = valueOf;
            DEFAULT_RADIUSX = valueOf;
            DEFAULT_RADIUSY = valueOf;
        }

        public EllipseArgs(Float f2, Float f3, Float f4, Float f5) {
            this(f2, f3, f4, f5, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EllipseArgs)) {
                return false;
            }
            EllipseArgs ellipseArgs = (EllipseArgs) obj;
            return unknownFields().equals(ellipseArgs.unknownFields()) && glide.x_.a.g.a.d(this.x, ellipseArgs.x) && glide.x_.a.g.a.d(this.y, ellipseArgs.y) && glide.x_.a.g.a.d(this.radiusX, ellipseArgs.radiusX) && glide.x_.a.g.a.d(this.radiusY, ellipseArgs.radiusY);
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
            Float f4 = this.radiusX;
            int hashCode4 = (hashCode3 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.radiusY;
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
            if (this.radiusX != null) {
                sb.append(", radiusX=");
                sb.append(this.radiusX);
            }
            if (this.radiusY != null) {
                sb.append(", radiusY=");
                sb.append(this.radiusY);
            }
            StringBuilder replace = sb.replace(0, 2, "EllipseArgs{");
            replace.append('}');
            return replace.toString();
        }

        public EllipseArgs(Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f2;
            this.y = f3;
            this.radiusX = f4;
            this.radiusY = f5;
        }

        /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
        public a m8newBuilder() {
            a aVar = new a();
            aVar.d = this.x;
            aVar.e = this.y;
            aVar.f9f = this.radiusX;
            aVar.g = this.radiusY;
            aVar.b(unknownFields());
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class RectArgs extends Message<RectArgs, a> {
        public static final ProtoAdapter<RectArgs> ADAPTER = new b();
        public static final Float DEFAULT_CORNERRADIUS;
        public static final Float DEFAULT_HEIGHT;
        public static final Float DEFAULT_WIDTH;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        public final Float cornerRadius;
        public final Float height;
        public final Float width;
        public final Float x;
        public final Float y;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class a extends Message.a<RectArgs, a> {
            public Float d;
            public Float e;

            /* renamed from: f, reason: collision with root package name */
            public Float f10f;
            public Float g;
            public Float h;

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public RectArgs c() {
                return new RectArgs(this.d, this.e, this.f10f, this.g, this.h, super.d());
            }

            public a h(Float f2) {
                this.h = f2;
                return this;
            }

            public a i(Float f2) {
                this.g = f2;
                return this;
            }

            public a j(Float f2) {
                this.f10f = f2;
                return this;
            }

            public a k(Float f2) {
                this.d = f2;
                return this;
            }

            public a l(Float f2) {
                this.e = f2;
                return this;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class b extends ProtoAdapter<RectArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, RectArgs.class);
            }

            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public RectArgs c(c cVar) {
                a aVar = new a();
                long c = cVar.c();
                while (true) {
                    int f2 = cVar.f();
                    if (f2 == -1) {
                        cVar.d(c);
                        return aVar.c();
                    }
                    if (f2 == 1) {
                        aVar.k((Float) ProtoAdapter.h.c(cVar));
                    } else if (f2 == 2) {
                        aVar.l((Float) ProtoAdapter.h.c(cVar));
                    } else if (f2 == 3) {
                        aVar.j((Float) ProtoAdapter.h.c(cVar));
                    } else if (f2 == 4) {
                        aVar.i((Float) ProtoAdapter.h.c(cVar));
                    } else if (f2 != 5) {
                        FieldEncoding g = cVar.g();
                        aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                    } else {
                        aVar.h((Float) ProtoAdapter.h.c(cVar));
                    }
                }
            }

            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public void g(d dVar, RectArgs rectArgs) {
                Float f2 = rectArgs.x;
                if (f2 != null) {
                    ProtoAdapter.h.k(dVar, 1, f2);
                }
                Float f3 = rectArgs.y;
                if (f3 != null) {
                    ProtoAdapter.h.k(dVar, 2, f3);
                }
                Float f4 = rectArgs.width;
                if (f4 != null) {
                    ProtoAdapter.h.k(dVar, 3, f4);
                }
                Float f5 = rectArgs.height;
                if (f5 != null) {
                    ProtoAdapter.h.k(dVar, 4, f5);
                }
                Float f6 = rectArgs.cornerRadius;
                if (f6 != null) {
                    ProtoAdapter.h.k(dVar, 5, f6);
                }
                dVar.g(rectArgs.unknownFields());
            }

            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public int l(RectArgs rectArgs) {
                Float f2 = rectArgs.x;
                int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
                Float f3 = rectArgs.y;
                int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
                Float f4 = rectArgs.width;
                int m3 = m2 + (f4 != null ? ProtoAdapter.h.m(3, f4) : 0);
                Float f5 = rectArgs.height;
                int m4 = m3 + (f5 != null ? ProtoAdapter.h.m(4, f5) : 0);
                Float f6 = rectArgs.cornerRadius;
                return m4 + (f6 != null ? ProtoAdapter.h.m(5, f6) : 0) + rectArgs.unknownFields().size();
            }
        }

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_X = valueOf;
            DEFAULT_Y = valueOf;
            DEFAULT_WIDTH = valueOf;
            DEFAULT_HEIGHT = valueOf;
            DEFAULT_CORNERRADIUS = valueOf;
        }

        public RectArgs(Float f2, Float f3, Float f4, Float f5, Float f6) {
            this(f2, f3, f4, f5, f6, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RectArgs)) {
                return false;
            }
            RectArgs rectArgs = (RectArgs) obj;
            return unknownFields().equals(rectArgs.unknownFields()) && glide.x_.a.g.a.d(this.x, rectArgs.x) && glide.x_.a.g.a.d(this.y, rectArgs.y) && glide.x_.a.g.a.d(this.width, rectArgs.width) && glide.x_.a.g.a.d(this.height, rectArgs.height) && glide.x_.a.g.a.d(this.cornerRadius, rectArgs.cornerRadius);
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
            int hashCode5 = (hashCode4 + (f5 != null ? f5.hashCode() : 0)) * 37;
            Float f6 = this.cornerRadius;
            int hashCode6 = hashCode5 + (f6 != null ? f6.hashCode() : 0);
            ((Message) this).hashCode = hashCode6;
            return hashCode6;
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
            if (this.cornerRadius != null) {
                sb.append(", cornerRadius=");
                sb.append(this.cornerRadius);
            }
            StringBuilder replace = sb.replace(0, 2, "RectArgs{");
            replace.append('}');
            return replace.toString();
        }

        public RectArgs(Float f2, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f2;
            this.y = f3;
            this.width = f4;
            this.height = f5;
            this.cornerRadius = f6;
        }

        /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
        public a m9newBuilder() {
            a aVar = new a();
            aVar.d = this.x;
            aVar.e = this.y;
            aVar.f10f = this.width;
            aVar.g = this.height;
            aVar.h = this.cornerRadius;
            aVar.b(unknownFields());
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class ShapeArgs extends Message<ShapeArgs, a> {
        public static final ProtoAdapter<ShapeArgs> ADAPTER = new b();
        public static final String DEFAULT_D = "";
        private static final long serialVersionUID = 0;
        public final String d;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class a extends Message.a<ShapeArgs, a> {
            public String d;

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public ShapeArgs c() {
                return new ShapeArgs(this.d, super.d());
            }

            public a h(String str) {
                this.d = str;
                return this;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class b extends ProtoAdapter<ShapeArgs> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, ShapeArgs.class);
            }

            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public ShapeArgs c(c cVar) {
                a aVar = new a();
                long c = cVar.c();
                while (true) {
                    int f2 = cVar.f();
                    if (f2 == -1) {
                        cVar.d(c);
                        return aVar.c();
                    }
                    if (f2 != 1) {
                        FieldEncoding g = cVar.g();
                        aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                    } else {
                        aVar.h((String) ProtoAdapter.i.c(cVar));
                    }
                }
            }

            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public void g(d dVar, ShapeArgs shapeArgs) {
                String str = shapeArgs.d;
                if (str != null) {
                    ProtoAdapter.i.k(dVar, 1, str);
                }
                dVar.g(shapeArgs.unknownFields());
            }

            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public int l(ShapeArgs shapeArgs) {
                String str = shapeArgs.d;
                return (str != null ? ProtoAdapter.i.m(1, str) : 0) + shapeArgs.unknownFields().size();
            }
        }

        public ShapeArgs(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeArgs)) {
                return false;
            }
            ShapeArgs shapeArgs = (ShapeArgs) obj;
            return unknownFields().equals(shapeArgs.unknownFields()) && glide.x_.a.g.a.d(this.d, shapeArgs.d);
        }

        public int hashCode() {
            int i = ((Message) this).hashCode;
            if (i != 0) {
                return i;
            }
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.d;
            int hashCode2 = hashCode + (str != null ? str.hashCode() : 0);
            ((Message) this).hashCode = hashCode2;
            return hashCode2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.d != null) {
                sb.append(", d=");
                sb.append(this.d);
            }
            StringBuilder replace = sb.replace(0, 2, "ShapeArgs{");
            replace.append('}');
            return replace.toString();
        }

        public ShapeArgs(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.d = str;
        }

        /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
        public a m10newBuilder() {
            a aVar = new a();
            aVar.d = this.d;
            aVar.b(unknownFields());
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class ShapeStyle extends Message<ShapeStyle, a> {
        public static final ProtoAdapter<ShapeStyle> ADAPTER = new b();
        public static final LineCap DEFAULT_LINECAP;
        public static final Float DEFAULT_LINEDASHI;
        public static final Float DEFAULT_LINEDASHII;
        public static final Float DEFAULT_LINEDASHIII;
        public static final LineJoin DEFAULT_LINEJOIN;
        public static final Float DEFAULT_MITERLIMIT;
        public static final Float DEFAULT_STROKEWIDTH;
        private static final long serialVersionUID = 0;
        public final RGBAColor fill;
        public final LineCap lineCap;
        public final Float lineDashI;
        public final Float lineDashII;
        public final Float lineDashIII;
        public final LineJoin lineJoin;
        public final Float miterLimit;
        public final RGBAColor stroke;
        public final Float strokeWidth;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public enum LineCap implements f {
            LineCap_BUTT(0),
            LineCap_ROUND(1),
            LineCap_SQUARE(2);

            public static final ProtoAdapter<LineCap> ADAPTER = ProtoAdapter.o(LineCap.class);
            private final int value;

            LineCap(int i) {
                this.value = i;
            }

            public static LineCap fromValue(int i) {
                if (i == 0) {
                    return LineCap_BUTT;
                }
                if (i == 1) {
                    return LineCap_ROUND;
                }
                if (i != 2) {
                    return null;
                }
                return LineCap_SQUARE;
            }

            @Override // glide.x_.a.f
            public int getValue() {
                return this.value;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public enum LineJoin implements f {
            LineJoin_MITER(0),
            LineJoin_ROUND(1),
            LineJoin_BEVEL(2);

            public static final ProtoAdapter<LineJoin> ADAPTER = ProtoAdapter.o(LineJoin.class);
            private final int value;

            LineJoin(int i) {
                this.value = i;
            }

            public static LineJoin fromValue(int i) {
                if (i == 0) {
                    return LineJoin_MITER;
                }
                if (i == 1) {
                    return LineJoin_ROUND;
                }
                if (i != 2) {
                    return null;
                }
                return LineJoin_BEVEL;
            }

            @Override // glide.x_.a.f
            public int getValue() {
                return this.value;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class RGBAColor extends Message<RGBAColor, a> {
            public static final ProtoAdapter<RGBAColor> ADAPTER = new b();
            public static final Float DEFAULT_A;
            public static final Float DEFAULT_B;
            public static final Float DEFAULT_G;
            public static final Float DEFAULT_R;
            private static final long serialVersionUID = 0;
            public final Float a;
            public final Float b;
            public final Float g;
            public final Float r;

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public static final class a extends Message.a<RGBAColor, a> {
                public Float d;
                public Float e;

                /* renamed from: f, reason: collision with root package name */
                public Float f11f;
                public Float g;

                public a g(Float f2) {
                    this.g = f2;
                    return this;
                }

                public a h(Float f2) {
                    this.f11f = f2;
                    return this;
                }

                /* renamed from: i, reason: merged with bridge method [inline-methods] */
                public RGBAColor c() {
                    return new RGBAColor(this.d, this.e, this.f11f, this.g, super.d());
                }

                public a j(Float f2) {
                    this.e = f2;
                    return this;
                }

                public a k(Float f2) {
                    this.d = f2;
                    return this;
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public static final class b extends ProtoAdapter<RGBAColor> {
                public b() {
                    super(FieldEncoding.LENGTH_DELIMITED, RGBAColor.class);
                }

                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public RGBAColor c(c cVar) {
                    a aVar = new a();
                    long c = cVar.c();
                    while (true) {
                        int f2 = cVar.f();
                        if (f2 == -1) {
                            cVar.d(c);
                            return aVar.c();
                        }
                        if (f2 == 1) {
                            aVar.k((Float) ProtoAdapter.h.c(cVar));
                        } else if (f2 == 2) {
                            aVar.j((Float) ProtoAdapter.h.c(cVar));
                        } else if (f2 == 3) {
                            aVar.h((Float) ProtoAdapter.h.c(cVar));
                        } else if (f2 != 4) {
                            FieldEncoding g = cVar.g();
                            aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                        } else {
                            aVar.g((Float) ProtoAdapter.h.c(cVar));
                        }
                    }
                }

                /* renamed from: s, reason: merged with bridge method [inline-methods] */
                public void g(d dVar, RGBAColor rGBAColor) {
                    Float f2 = rGBAColor.r;
                    if (f2 != null) {
                        ProtoAdapter.h.k(dVar, 1, f2);
                    }
                    Float f3 = rGBAColor.g;
                    if (f3 != null) {
                        ProtoAdapter.h.k(dVar, 2, f3);
                    }
                    Float f4 = rGBAColor.b;
                    if (f4 != null) {
                        ProtoAdapter.h.k(dVar, 3, f4);
                    }
                    Float f5 = rGBAColor.a;
                    if (f5 != null) {
                        ProtoAdapter.h.k(dVar, 4, f5);
                    }
                    dVar.g(rGBAColor.unknownFields());
                }

                /* renamed from: t, reason: merged with bridge method [inline-methods] */
                public int l(RGBAColor rGBAColor) {
                    Float f2 = rGBAColor.r;
                    int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
                    Float f3 = rGBAColor.g;
                    int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
                    Float f4 = rGBAColor.b;
                    int m3 = m2 + (f4 != null ? ProtoAdapter.h.m(3, f4) : 0);
                    Float f5 = rGBAColor.a;
                    return m3 + (f5 != null ? ProtoAdapter.h.m(4, f5) : 0) + rGBAColor.unknownFields().size();
                }
            }

            static {
                Float valueOf = Float.valueOf(0.0f);
                DEFAULT_R = valueOf;
                DEFAULT_G = valueOf;
                DEFAULT_B = valueOf;
                DEFAULT_A = valueOf;
            }

            public RGBAColor(Float f2, Float f3, Float f4, Float f5) {
                this(f2, f3, f4, f5, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RGBAColor)) {
                    return false;
                }
                RGBAColor rGBAColor = (RGBAColor) obj;
                return unknownFields().equals(rGBAColor.unknownFields()) && glide.x_.a.g.a.d(this.r, rGBAColor.r) && glide.x_.a.g.a.d(this.g, rGBAColor.g) && glide.x_.a.g.a.d(this.b, rGBAColor.b) && glide.x_.a.g.a.d(this.a, rGBAColor.a);
            }

            public int hashCode() {
                int i = ((Message) this).hashCode;
                if (i != 0) {
                    return i;
                }
                int hashCode = unknownFields().hashCode() * 37;
                Float f2 = this.r;
                int hashCode2 = (hashCode + (f2 != null ? f2.hashCode() : 0)) * 37;
                Float f3 = this.g;
                int hashCode3 = (hashCode2 + (f3 != null ? f3.hashCode() : 0)) * 37;
                Float f4 = this.b;
                int hashCode4 = (hashCode3 + (f4 != null ? f4.hashCode() : 0)) * 37;
                Float f5 = this.a;
                int hashCode5 = hashCode4 + (f5 != null ? f5.hashCode() : 0);
                ((Message) this).hashCode = hashCode5;
                return hashCode5;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                if (this.r != null) {
                    sb.append(", r=");
                    sb.append(this.r);
                }
                if (this.g != null) {
                    sb.append(", g=");
                    sb.append(this.g);
                }
                if (this.b != null) {
                    sb.append(", b=");
                    sb.append(this.b);
                }
                if (this.a != null) {
                    sb.append(", a=");
                    sb.append(this.a);
                }
                StringBuilder replace = sb.replace(0, 2, "RGBAColor{");
                replace.append('}');
                return replace.toString();
            }

            public RGBAColor(Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
                super(ADAPTER, byteString);
                this.r = f2;
                this.g = f3;
                this.b = f4;
                this.a = f5;
            }

            /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
            public a m12newBuilder() {
                a aVar = new a();
                aVar.d = this.r;
                aVar.e = this.g;
                aVar.f11f = this.b;
                aVar.g = this.a;
                aVar.b(unknownFields());
                return aVar;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class a extends Message.a<ShapeStyle, a> {
            public RGBAColor d;
            public RGBAColor e;

            /* renamed from: f, reason: collision with root package name */
            public Float f12f;
            public LineCap g;
            public LineJoin h;
            public Float i;
            public Float j;
            public Float k;
            public Float l;

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public ShapeStyle c() {
                return new ShapeStyle(this.d, this.e, this.f12f, this.g, this.h, this.i, this.j, this.k, this.l, super.d());
            }

            public a h(RGBAColor rGBAColor) {
                this.d = rGBAColor;
                return this;
            }

            public a i(LineCap lineCap) {
                this.g = lineCap;
                return this;
            }

            public a j(Float f2) {
                this.j = f2;
                return this;
            }

            public a k(Float f2) {
                this.k = f2;
                return this;
            }

            public a l(Float f2) {
                this.l = f2;
                return this;
            }

            public a m(LineJoin lineJoin) {
                this.h = lineJoin;
                return this;
            }

            public a n(Float f2) {
                this.i = f2;
                return this;
            }

            public a o(RGBAColor rGBAColor) {
                this.e = rGBAColor;
                return this;
            }

            public a p(Float f2) {
                this.f12f = f2;
                return this;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static final class b extends ProtoAdapter<ShapeStyle> {
            public b() {
                super(FieldEncoding.LENGTH_DELIMITED, ShapeStyle.class);
            }

            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public ShapeStyle c(c cVar) {
                a aVar = new a();
                long c = cVar.c();
                while (true) {
                    int f2 = cVar.f();
                    if (f2 != -1) {
                        switch (f2) {
                            case 1:
                                aVar.h((RGBAColor) RGBAColor.ADAPTER.c(cVar));
                                break;
                            case 2:
                                aVar.o((RGBAColor) RGBAColor.ADAPTER.c(cVar));
                                break;
                            case 3:
                                aVar.p((Float) ProtoAdapter.h.c(cVar));
                                break;
                            case 4:
                                try {
                                    aVar.i((LineCap) LineCap.ADAPTER.c(cVar));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    aVar.a(f2, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    break;
                                }
                            case 5:
                                try {
                                    aVar.m((LineJoin) LineJoin.ADAPTER.c(cVar));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                    aVar.a(f2, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                    break;
                                }
                            case 6:
                                aVar.n((Float) ProtoAdapter.h.c(cVar));
                                break;
                            case 7:
                                aVar.j((Float) ProtoAdapter.h.c(cVar));
                                break;
                            case 8:
                                aVar.k((Float) ProtoAdapter.h.c(cVar));
                                break;
                            case 9:
                                aVar.l((Float) ProtoAdapter.h.c(cVar));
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
            public void g(d dVar, ShapeStyle shapeStyle) {
                RGBAColor rGBAColor = shapeStyle.fill;
                if (rGBAColor != null) {
                    RGBAColor.ADAPTER.k(dVar, 1, rGBAColor);
                }
                RGBAColor rGBAColor2 = shapeStyle.stroke;
                if (rGBAColor2 != null) {
                    RGBAColor.ADAPTER.k(dVar, 2, rGBAColor2);
                }
                Float f2 = shapeStyle.strokeWidth;
                if (f2 != null) {
                    ProtoAdapter.h.k(dVar, 3, f2);
                }
                LineCap lineCap = shapeStyle.lineCap;
                if (lineCap != null) {
                    LineCap.ADAPTER.k(dVar, 4, lineCap);
                }
                LineJoin lineJoin = shapeStyle.lineJoin;
                if (lineJoin != null) {
                    LineJoin.ADAPTER.k(dVar, 5, lineJoin);
                }
                Float f3 = shapeStyle.miterLimit;
                if (f3 != null) {
                    ProtoAdapter.h.k(dVar, 6, f3);
                }
                Float f4 = shapeStyle.lineDashI;
                if (f4 != null) {
                    ProtoAdapter.h.k(dVar, 7, f4);
                }
                Float f5 = shapeStyle.lineDashII;
                if (f5 != null) {
                    ProtoAdapter.h.k(dVar, 8, f5);
                }
                Float f6 = shapeStyle.lineDashIII;
                if (f6 != null) {
                    ProtoAdapter.h.k(dVar, 9, f6);
                }
                dVar.g(shapeStyle.unknownFields());
            }

            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public int l(ShapeStyle shapeStyle) {
                RGBAColor rGBAColor = shapeStyle.fill;
                int m = rGBAColor != null ? RGBAColor.ADAPTER.m(1, rGBAColor) : 0;
                RGBAColor rGBAColor2 = shapeStyle.stroke;
                int m2 = m + (rGBAColor2 != null ? RGBAColor.ADAPTER.m(2, rGBAColor2) : 0);
                Float f2 = shapeStyle.strokeWidth;
                int m3 = m2 + (f2 != null ? ProtoAdapter.h.m(3, f2) : 0);
                LineCap lineCap = shapeStyle.lineCap;
                int m4 = m3 + (lineCap != null ? LineCap.ADAPTER.m(4, lineCap) : 0);
                LineJoin lineJoin = shapeStyle.lineJoin;
                int m5 = m4 + (lineJoin != null ? LineJoin.ADAPTER.m(5, lineJoin) : 0);
                Float f3 = shapeStyle.miterLimit;
                int m6 = m5 + (f3 != null ? ProtoAdapter.h.m(6, f3) : 0);
                Float f4 = shapeStyle.lineDashI;
                int m7 = m6 + (f4 != null ? ProtoAdapter.h.m(7, f4) : 0);
                Float f5 = shapeStyle.lineDashII;
                int m8 = m7 + (f5 != null ? ProtoAdapter.h.m(8, f5) : 0);
                Float f6 = shapeStyle.lineDashIII;
                return m8 + (f6 != null ? ProtoAdapter.h.m(9, f6) : 0) + shapeStyle.unknownFields().size();
            }
        }

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_STROKEWIDTH = valueOf;
            DEFAULT_LINECAP = LineCap.LineCap_BUTT;
            DEFAULT_LINEJOIN = LineJoin.LineJoin_MITER;
            DEFAULT_MITERLIMIT = valueOf;
            DEFAULT_LINEDASHI = valueOf;
            DEFAULT_LINEDASHII = valueOf;
            DEFAULT_LINEDASHIII = valueOf;
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f2, LineCap lineCap, LineJoin lineJoin, Float f3, Float f4, Float f5, Float f6) {
            this(rGBAColor, rGBAColor2, f2, lineCap, lineJoin, f3, f4, f5, f6, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeStyle)) {
                return false;
            }
            ShapeStyle shapeStyle = (ShapeStyle) obj;
            return unknownFields().equals(shapeStyle.unknownFields()) && glide.x_.a.g.a.d(this.fill, shapeStyle.fill) && glide.x_.a.g.a.d(this.stroke, shapeStyle.stroke) && glide.x_.a.g.a.d(this.strokeWidth, shapeStyle.strokeWidth) && glide.x_.a.g.a.d(this.lineCap, shapeStyle.lineCap) && glide.x_.a.g.a.d(this.lineJoin, shapeStyle.lineJoin) && glide.x_.a.g.a.d(this.miterLimit, shapeStyle.miterLimit) && glide.x_.a.g.a.d(this.lineDashI, shapeStyle.lineDashI) && glide.x_.a.g.a.d(this.lineDashII, shapeStyle.lineDashII) && glide.x_.a.g.a.d(this.lineDashIII, shapeStyle.lineDashIII);
        }

        public int hashCode() {
            int i = ((Message) this).hashCode;
            if (i != 0) {
                return i;
            }
            int hashCode = unknownFields().hashCode() * 37;
            RGBAColor rGBAColor = this.fill;
            int hashCode2 = (hashCode + (rGBAColor != null ? rGBAColor.hashCode() : 0)) * 37;
            RGBAColor rGBAColor2 = this.stroke;
            int hashCode3 = (hashCode2 + (rGBAColor2 != null ? rGBAColor2.hashCode() : 0)) * 37;
            Float f2 = this.strokeWidth;
            int hashCode4 = (hashCode3 + (f2 != null ? f2.hashCode() : 0)) * 37;
            LineCap lineCap = this.lineCap;
            int hashCode5 = (hashCode4 + (lineCap != null ? lineCap.hashCode() : 0)) * 37;
            LineJoin lineJoin = this.lineJoin;
            int hashCode6 = (hashCode5 + (lineJoin != null ? lineJoin.hashCode() : 0)) * 37;
            Float f3 = this.miterLimit;
            int hashCode7 = (hashCode6 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.lineDashI;
            int hashCode8 = (hashCode7 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.lineDashII;
            int hashCode9 = (hashCode8 + (f5 != null ? f5.hashCode() : 0)) * 37;
            Float f6 = this.lineDashIII;
            int hashCode10 = hashCode9 + (f6 != null ? f6.hashCode() : 0);
            ((Message) this).hashCode = hashCode10;
            return hashCode10;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.fill != null) {
                sb.append(", fill=");
                sb.append(this.fill);
            }
            if (this.stroke != null) {
                sb.append(", stroke=");
                sb.append(this.stroke);
            }
            if (this.strokeWidth != null) {
                sb.append(", strokeWidth=");
                sb.append(this.strokeWidth);
            }
            if (this.lineCap != null) {
                sb.append(", lineCap=");
                sb.append(this.lineCap);
            }
            if (this.lineJoin != null) {
                sb.append(", lineJoin=");
                sb.append(this.lineJoin);
            }
            if (this.miterLimit != null) {
                sb.append(", miterLimit=");
                sb.append(this.miterLimit);
            }
            if (this.lineDashI != null) {
                sb.append(", lineDashI=");
                sb.append(this.lineDashI);
            }
            if (this.lineDashII != null) {
                sb.append(", lineDashII=");
                sb.append(this.lineDashII);
            }
            if (this.lineDashIII != null) {
                sb.append(", lineDashIII=");
                sb.append(this.lineDashIII);
            }
            StringBuilder replace = sb.replace(0, 2, "ShapeStyle{");
            replace.append('}');
            return replace.toString();
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f2, LineCap lineCap, LineJoin lineJoin, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
            super(ADAPTER, byteString);
            this.fill = rGBAColor;
            this.stroke = rGBAColor2;
            this.strokeWidth = f2;
            this.lineCap = lineCap;
            this.lineJoin = lineJoin;
            this.miterLimit = f3;
            this.lineDashI = f4;
            this.lineDashII = f5;
            this.lineDashIII = f6;
        }

        /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
        public a m11newBuilder() {
            a aVar = new a();
            aVar.d = this.fill;
            aVar.e = this.stroke;
            aVar.f12f = this.strokeWidth;
            aVar.g = this.lineCap;
            aVar.h = this.lineJoin;
            aVar.i = this.miterLimit;
            aVar.j = this.lineDashI;
            aVar.k = this.lineDashII;
            aVar.l = this.lineDashIII;
            aVar.b(unknownFields());
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum ShapeType implements f {
        SHAPE(0),
        RECT(1),
        ELLIPSE(2),
        KEEP(3);

        public static final ProtoAdapter<ShapeType> ADAPTER = ProtoAdapter.o(ShapeType.class);
        private final int value;

        ShapeType(int i) {
            this.value = i;
        }

        public static ShapeType fromValue(int i) {
            if (i == 0) {
                return SHAPE;
            }
            if (i == 1) {
                return RECT;
            }
            if (i == 2) {
                return ELLIPSE;
            }
            if (i != 3) {
                return null;
            }
            return KEEP;
        }

        @Override // glide.x_.a.f
        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<ShapeEntity, a> {
        public ShapeType d;
        public ShapeStyle e;

        /* renamed from: f, reason: collision with root package name */
        public Transform f13f;
        public ShapeArgs g;
        public RectArgs h;
        public EllipseArgs i;

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public ShapeEntity c() {
            return new ShapeEntity(this.d, this.e, this.f13f, this.g, this.h, this.i, super.d());
        }

        public a h(EllipseArgs ellipseArgs) {
            this.i = ellipseArgs;
            this.g = null;
            this.h = null;
            return this;
        }

        public a i(RectArgs rectArgs) {
            this.h = rectArgs;
            this.g = null;
            this.i = null;
            return this;
        }

        public a j(ShapeArgs shapeArgs) {
            this.g = shapeArgs;
            this.h = null;
            this.i = null;
            return this;
        }

        public a k(ShapeStyle shapeStyle) {
            this.e = shapeStyle;
            return this;
        }

        public a l(Transform transform) {
            this.f13f = transform;
            return this;
        }

        public a m(ShapeType shapeType) {
            this.d = shapeType;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<ShapeEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
        }

        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public ShapeEntity c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    try {
                        aVar.m((ShapeType) ShapeType.ADAPTER.c(cVar));
                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                        aVar.a(f2, FieldEncoding.VARINT, Long.valueOf(e.value));
                    }
                } else if (f2 == 2) {
                    aVar.j((ShapeArgs) ShapeArgs.ADAPTER.c(cVar));
                } else if (f2 == 3) {
                    aVar.i((RectArgs) RectArgs.ADAPTER.c(cVar));
                } else if (f2 == 4) {
                    aVar.h((EllipseArgs) EllipseArgs.ADAPTER.c(cVar));
                } else if (f2 == 10) {
                    aVar.k((ShapeStyle) ShapeStyle.ADAPTER.c(cVar));
                } else if (f2 != 11) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.l((Transform) Transform.ADAPTER.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, ShapeEntity shapeEntity) {
            ShapeType shapeType = shapeEntity.type;
            if (shapeType != null) {
                ShapeType.ADAPTER.k(dVar, 1, shapeType);
            }
            ShapeStyle shapeStyle = shapeEntity.styles;
            if (shapeStyle != null) {
                ShapeStyle.ADAPTER.k(dVar, 10, shapeStyle);
            }
            Transform transform = shapeEntity.transform;
            if (transform != null) {
                Transform.ADAPTER.k(dVar, 11, transform);
            }
            ShapeArgs shapeArgs = shapeEntity.shape;
            if (shapeArgs != null) {
                ShapeArgs.ADAPTER.k(dVar, 2, shapeArgs);
            }
            RectArgs rectArgs = shapeEntity.rect;
            if (rectArgs != null) {
                RectArgs.ADAPTER.k(dVar, 3, rectArgs);
            }
            EllipseArgs ellipseArgs = shapeEntity.ellipse;
            if (ellipseArgs != null) {
                EllipseArgs.ADAPTER.k(dVar, 4, ellipseArgs);
            }
            dVar.g(shapeEntity.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(ShapeEntity shapeEntity) {
            ShapeType shapeType = shapeEntity.type;
            int m = shapeType != null ? ShapeType.ADAPTER.m(1, shapeType) : 0;
            ShapeStyle shapeStyle = shapeEntity.styles;
            int m2 = m + (shapeStyle != null ? ShapeStyle.ADAPTER.m(10, shapeStyle) : 0);
            Transform transform = shapeEntity.transform;
            int m3 = m2 + (transform != null ? Transform.ADAPTER.m(11, transform) : 0);
            ShapeArgs shapeArgs = shapeEntity.shape;
            int m4 = m3 + (shapeArgs != null ? ShapeArgs.ADAPTER.m(2, shapeArgs) : 0);
            RectArgs rectArgs = shapeEntity.rect;
            int m5 = m4 + (rectArgs != null ? RectArgs.ADAPTER.m(3, rectArgs) : 0);
            EllipseArgs ellipseArgs = shapeEntity.ellipse;
            return m5 + (ellipseArgs != null ? EllipseArgs.ADAPTER.m(4, ellipseArgs) : 0) + shapeEntity.unknownFields().size();
        }
    }

    public ShapeEntity(ShapeType shapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs) {
        this(shapeType, shapeStyle, transform, shapeArgs, rectArgs, ellipseArgs, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShapeEntity)) {
            return false;
        }
        ShapeEntity shapeEntity = (ShapeEntity) obj;
        return unknownFields().equals(shapeEntity.unknownFields()) && glide.x_.a.g.a.d(this.type, shapeEntity.type) && glide.x_.a.g.a.d(this.styles, shapeEntity.styles) && glide.x_.a.g.a.d(this.transform, shapeEntity.transform) && glide.x_.a.g.a.d(this.shape, shapeEntity.shape) && glide.x_.a.g.a.d(this.rect, shapeEntity.rect) && glide.x_.a.g.a.d(this.ellipse, shapeEntity.ellipse);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        ShapeType shapeType = this.type;
        int hashCode2 = (hashCode + (shapeType != null ? shapeType.hashCode() : 0)) * 37;
        ShapeStyle shapeStyle = this.styles;
        int hashCode3 = (hashCode2 + (shapeStyle != null ? shapeStyle.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        int hashCode4 = (hashCode3 + (transform != null ? transform.hashCode() : 0)) * 37;
        ShapeArgs shapeArgs = this.shape;
        int hashCode5 = (hashCode4 + (shapeArgs != null ? shapeArgs.hashCode() : 0)) * 37;
        RectArgs rectArgs = this.rect;
        int hashCode6 = (hashCode5 + (rectArgs != null ? rectArgs.hashCode() : 0)) * 37;
        EllipseArgs ellipseArgs = this.ellipse;
        int hashCode7 = hashCode6 + (ellipseArgs != null ? ellipseArgs.hashCode() : 0);
        ((Message) this).hashCode = hashCode7;
        return hashCode7;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.styles != null) {
            sb.append(", styles=");
            sb.append(this.styles);
        }
        if (this.transform != null) {
            sb.append(", transform=");
            sb.append(this.transform);
        }
        if (this.shape != null) {
            sb.append(", shape=");
            sb.append(this.shape);
        }
        if (this.rect != null) {
            sb.append(", rect=");
            sb.append(this.rect);
        }
        if (this.ellipse != null) {
            sb.append(", ellipse=");
            sb.append(this.ellipse);
        }
        StringBuilder replace = sb.replace(0, 2, "ShapeEntity{");
        replace.append('}');
        return replace.toString();
    }

    public ShapeEntity(ShapeType shapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs, ByteString byteString) {
        super(ADAPTER, byteString);
        if (glide.x_.a.g.a.c(shapeArgs, rectArgs, ellipseArgs) <= 1) {
            this.type = shapeType;
            this.styles = shapeStyle;
            this.transform = transform;
            this.shape = shapeArgs;
            this.rect = rectArgs;
            this.ellipse = ellipseArgs;
            return;
        }
        throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m7newBuilder() {
        a aVar = new a();
        aVar.d = this.type;
        aVar.e = this.styles;
        aVar.f13f = this.transform;
        aVar.g = this.shape;
        aVar.h = this.rect;
        aVar.i = this.ellipse;
        aVar.b(unknownFields());
        return aVar;
    }
}
