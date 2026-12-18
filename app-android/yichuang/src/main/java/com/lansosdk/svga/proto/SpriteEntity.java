package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import java.util.List;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpriteEntity extends Message<SpriteEntity, a> {
    public static final ProtoAdapter<SpriteEntity> ADAPTER = new b();
    public static final String DEFAULT_IMAGEKEY = "";
    public static final String DEFAULT_MATTEKEY = "";
    private static final long serialVersionUID = 0;
    public final List<FrameEntity> frames;
    public final String imageKey;
    public final String matteKey;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<SpriteEntity, a> {
        public String d;
        public List<FrameEntity> e = glide.x_.a.g.a.g();

        /* renamed from: f, reason: collision with root package name */
        public String f14f;

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public SpriteEntity c() {
            return new SpriteEntity(this.d, this.e, this.f14f, super.d());
        }

        public a h(String str) {
            this.d = str;
            return this;
        }

        public a i(String str) {
            this.f14f = str;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<SpriteEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public SpriteEntity c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    aVar.h((String) ProtoAdapter.i.c(cVar));
                } else if (f2 == 2) {
                    aVar.e.add(FrameEntity.ADAPTER.c(cVar));
                } else if (f2 != 3) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.i((String) ProtoAdapter.i.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, SpriteEntity spriteEntity) {
            String str = spriteEntity.imageKey;
            if (str != null) {
                ProtoAdapter.i.k(dVar, 1, str);
            }
            FrameEntity.ADAPTER.a().k(dVar, 2, spriteEntity.frames);
            String str2 = spriteEntity.matteKey;
            if (str2 != null) {
                ProtoAdapter.i.k(dVar, 3, str2);
            }
            dVar.g(spriteEntity.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(SpriteEntity spriteEntity) {
            String str = spriteEntity.imageKey;
            int m = (str != null ? ProtoAdapter.i.m(1, str) : 0) + FrameEntity.ADAPTER.a().m(2, spriteEntity.frames);
            String str2 = spriteEntity.matteKey;
            return m + (str2 != null ? ProtoAdapter.i.m(3, str2) : 0) + spriteEntity.unknownFields().size();
        }
    }

    public SpriteEntity(String str, List<FrameEntity> list, String str2) {
        this(str, list, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpriteEntity)) {
            return false;
        }
        SpriteEntity spriteEntity = (SpriteEntity) obj;
        return unknownFields().equals(spriteEntity.unknownFields()) && glide.x_.a.g.a.d(this.imageKey, spriteEntity.imageKey) && this.frames.equals(spriteEntity.frames) && glide.x_.a.g.a.d(this.matteKey, spriteEntity.matteKey);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        String str = this.imageKey;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 37) + this.frames.hashCode()) * 37;
        String str2 = this.matteKey;
        int hashCode3 = hashCode2 + (str2 != null ? str2.hashCode() : 0);
        ((Message) this).hashCode = hashCode3;
        return hashCode3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.imageKey != null) {
            sb.append(", imageKey=");
            sb.append(this.imageKey);
        }
        if (!this.frames.isEmpty()) {
            sb.append(", frames=");
            sb.append(this.frames);
        }
        if (this.matteKey != null) {
            sb.append(", matteKey=");
            sb.append(this.matteKey);
        }
        StringBuilder replace = sb.replace(0, 2, "SpriteEntity{");
        replace.append('}');
        return replace.toString();
    }

    public SpriteEntity(String str, List<FrameEntity> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imageKey = str;
        this.frames = glide.x_.a.g.a.e("frames", list);
        this.matteKey = str2;
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m13newBuilder() {
        a aVar = new a();
        aVar.d = this.imageKey;
        aVar.e = glide.x_.a.g.a.a("frames", this.frames);
        aVar.f14f = this.matteKey;
        aVar.b(unknownFields());
        return aVar;
    }
}
