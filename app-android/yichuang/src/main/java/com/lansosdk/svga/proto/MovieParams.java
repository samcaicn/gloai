package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class MovieParams extends Message<MovieParams, a> {
    public static final ProtoAdapter<MovieParams> ADAPTER = new b();
    public static final Integer DEFAULT_FPS;
    public static final Integer DEFAULT_FRAMES;
    public static final Float DEFAULT_VIEWBOXHEIGHT;
    public static final Float DEFAULT_VIEWBOXWIDTH;
    private static final long serialVersionUID = 0;
    public final Integer fps;
    public final Integer frames;
    public final Float viewBoxHeight;
    public final Float viewBoxWidth;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<MovieParams, a> {
        public Float d;
        public Float e;

        /* renamed from: f, reason: collision with root package name */
        public Integer f8f;
        public Integer g;

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public MovieParams c() {
            return new MovieParams(this.d, this.e, this.f8f, this.g, super.d());
        }

        public a h(Integer num) {
            this.f8f = num;
            return this;
        }

        public a i(Integer num) {
            this.g = num;
            return this;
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
    public static final class b extends ProtoAdapter<MovieParams> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
        }

        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public MovieParams c(c cVar) {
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
                    aVar.h((Integer) ProtoAdapter.d.c(cVar));
                } else if (f2 != 4) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.i((Integer) ProtoAdapter.d.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, MovieParams movieParams) {
            Float f2 = movieParams.viewBoxWidth;
            if (f2 != null) {
                ProtoAdapter.h.k(dVar, 1, f2);
            }
            Float f3 = movieParams.viewBoxHeight;
            if (f3 != null) {
                ProtoAdapter.h.k(dVar, 2, f3);
            }
            Integer num = movieParams.fps;
            if (num != null) {
                ProtoAdapter.d.k(dVar, 3, num);
            }
            Integer num2 = movieParams.frames;
            if (num2 != null) {
                ProtoAdapter.d.k(dVar, 4, num2);
            }
            dVar.g(movieParams.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(MovieParams movieParams) {
            Float f2 = movieParams.viewBoxWidth;
            int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
            Float f3 = movieParams.viewBoxHeight;
            int m2 = m + (f3 != null ? ProtoAdapter.h.m(2, f3) : 0);
            Integer num = movieParams.fps;
            int m3 = m2 + (num != null ? ProtoAdapter.d.m(3, num) : 0);
            Integer num2 = movieParams.frames;
            return m3 + (num2 != null ? ProtoAdapter.d.m(4, num2) : 0) + movieParams.unknownFields().size();
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_VIEWBOXWIDTH = valueOf;
        DEFAULT_VIEWBOXHEIGHT = valueOf;
        DEFAULT_FPS = 0;
        DEFAULT_FRAMES = 0;
    }

    public MovieParams(Float f2, Float f3, Integer num, Integer num2) {
        this(f2, f3, num, num2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieParams)) {
            return false;
        }
        MovieParams movieParams = (MovieParams) obj;
        return unknownFields().equals(movieParams.unknownFields()) && glide.x_.a.g.a.d(this.viewBoxWidth, movieParams.viewBoxWidth) && glide.x_.a.g.a.d(this.viewBoxHeight, movieParams.viewBoxHeight) && glide.x_.a.g.a.d(this.fps, movieParams.fps) && glide.x_.a.g.a.d(this.frames, movieParams.frames);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f2 = this.viewBoxWidth;
        int hashCode2 = (hashCode + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.viewBoxHeight;
        int hashCode3 = (hashCode2 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Integer num = this.fps;
        int hashCode4 = (hashCode3 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.frames;
        int hashCode5 = hashCode4 + (num2 != null ? num2.hashCode() : 0);
        ((Message) this).hashCode = hashCode5;
        return hashCode5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.viewBoxWidth != null) {
            sb.append(", viewBoxWidth=");
            sb.append(this.viewBoxWidth);
        }
        if (this.viewBoxHeight != null) {
            sb.append(", viewBoxHeight=");
            sb.append(this.viewBoxHeight);
        }
        if (this.fps != null) {
            sb.append(", fps=");
            sb.append(this.fps);
        }
        if (this.frames != null) {
            sb.append(", frames=");
            sb.append(this.frames);
        }
        StringBuilder replace = sb.replace(0, 2, "MovieParams{");
        replace.append('}');
        return replace.toString();
    }

    public MovieParams(Float f2, Float f3, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.viewBoxWidth = f2;
        this.viewBoxHeight = f3;
        this.fps = num;
        this.frames = num2;
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m6newBuilder() {
        a aVar = new a();
        aVar.d = this.viewBoxWidth;
        aVar.e = this.viewBoxHeight;
        aVar.f8f = this.fps;
        aVar.g = this.frames;
        aVar.b(unknownFields());
        return aVar;
    }
}
