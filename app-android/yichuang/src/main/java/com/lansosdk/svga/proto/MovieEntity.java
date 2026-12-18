package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class MovieEntity extends Message<MovieEntity, a> {
    public static final ProtoAdapter<MovieEntity> ADAPTER = new b();
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    public final List<AudioEntity> audios;
    public final Map<String, ByteString> images;
    public final MovieParams params;
    public final List<SpriteEntity> sprites;
    public final String version;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<MovieEntity, a> {
        public String d;
        public MovieParams e;

        /* renamed from: f, reason: collision with root package name */
        public Map<String, ByteString> f7f = glide.x_.a.g.a.h();
        public List<SpriteEntity> g = glide.x_.a.g.a.g();
        public List<AudioEntity> h = glide.x_.a.g.a.g();

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public MovieEntity c() {
            return new MovieEntity(this.d, this.e, this.f7f, this.g, this.h, super.d());
        }

        public a h(MovieParams movieParams) {
            this.e = movieParams;
            return this;
        }

        public a i(String str) {
            this.d = str;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<MovieEntity> {
        public final ProtoAdapter<Map<String, ByteString>> k;

        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
            this.k = ProtoAdapter.p(ProtoAdapter.i, ProtoAdapter.j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public MovieEntity c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    aVar.i((String) ProtoAdapter.i.c(cVar));
                } else if (f2 == 2) {
                    aVar.h((MovieParams) MovieParams.ADAPTER.c(cVar));
                } else if (f2 == 3) {
                    aVar.f7f.putAll((Map) this.k.c(cVar));
                } else if (f2 == 4) {
                    aVar.g.add(SpriteEntity.ADAPTER.c(cVar));
                } else if (f2 != 5) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.h.add(AudioEntity.ADAPTER.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, MovieEntity movieEntity) {
            String str = movieEntity.version;
            if (str != null) {
                ProtoAdapter.i.k(dVar, 1, str);
            }
            MovieParams movieParams = movieEntity.params;
            if (movieParams != null) {
                MovieParams.ADAPTER.k(dVar, 2, movieParams);
            }
            this.k.k(dVar, 3, movieEntity.images);
            SpriteEntity.ADAPTER.a().k(dVar, 4, movieEntity.sprites);
            AudioEntity.ADAPTER.a().k(dVar, 5, movieEntity.audios);
            dVar.g(movieEntity.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(MovieEntity movieEntity) {
            String str = movieEntity.version;
            int m = str != null ? ProtoAdapter.i.m(1, str) : 0;
            MovieParams movieParams = movieEntity.params;
            return m + (movieParams != null ? MovieParams.ADAPTER.m(2, movieParams) : 0) + this.k.m(3, movieEntity.images) + SpriteEntity.ADAPTER.a().m(4, movieEntity.sprites) + AudioEntity.ADAPTER.a().m(5, movieEntity.audios) + movieEntity.unknownFields().size();
        }
    }

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2) {
        this(str, movieParams, map, list, list2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieEntity)) {
            return false;
        }
        MovieEntity movieEntity = (MovieEntity) obj;
        return unknownFields().equals(movieEntity.unknownFields()) && glide.x_.a.g.a.d(this.version, movieEntity.version) && glide.x_.a.g.a.d(this.params, movieEntity.params) && this.images.equals(movieEntity.images) && this.sprites.equals(movieEntity.sprites) && this.audios.equals(movieEntity.audios);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        String str = this.version;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 37;
        MovieParams movieParams = this.params;
        int hashCode3 = ((((((hashCode2 + (movieParams != null ? movieParams.hashCode() : 0)) * 37) + this.images.hashCode()) * 37) + this.sprites.hashCode()) * 37) + this.audios.hashCode();
        ((Message) this).hashCode = hashCode3;
        return hashCode3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.params != null) {
            sb.append(", params=");
            sb.append(this.params);
        }
        if (!this.images.isEmpty()) {
            sb.append(", images=");
            sb.append(this.images);
        }
        if (!this.sprites.isEmpty()) {
            sb.append(", sprites=");
            sb.append(this.sprites);
        }
        if (!this.audios.isEmpty()) {
            sb.append(", audios=");
            sb.append(this.audios);
        }
        StringBuilder replace = sb.replace(0, 2, "MovieEntity{");
        replace.append('}');
        return replace.toString();
    }

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = str;
        this.params = movieParams;
        this.images = glide.x_.a.g.a.f("images", map);
        this.sprites = glide.x_.a.g.a.e("sprites", list);
        this.audios = glide.x_.a.g.a.e("audios", list2);
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m5newBuilder() {
        a aVar = new a();
        aVar.d = this.version;
        aVar.e = this.params;
        aVar.f7f = glide.x_.a.g.a.b("images", this.images);
        aVar.g = glide.x_.a.g.a.a("sprites", this.sprites);
        aVar.h = glide.x_.a.g.a.a("audios", this.audios);
        aVar.b(unknownFields());
        return aVar;
    }
}
