package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import java.util.List;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class FrameEntity extends Message<FrameEntity, a> {
    public static final ProtoAdapter<FrameEntity> ADAPTER = new b();
    public static final Float DEFAULT_ALPHA = Float.valueOf(0.0f);
    public static final String DEFAULT_CLIPPATH = "";
    private static final long serialVersionUID = 0;
    public final Float alpha;
    public final String clipPath;
    public final Layout layout;
    public final List<ShapeEntity> shapes;
    public final Transform transform;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<FrameEntity, a> {
        public Float d;
        public Layout e;

        /* renamed from: f, reason: collision with root package name */
        public Transform f5f;
        public String g;
        public List<ShapeEntity> h = glide.x_.a.g.a.g();

        public a g(Float f2) {
            this.d = f2;
            return this;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public FrameEntity c() {
            return new FrameEntity(this.d, this.e, this.f5f, this.g, this.h, super.d());
        }

        public a i(String str) {
            this.g = str;
            return this;
        }

        public a j(Layout layout) {
            this.e = layout;
            return this;
        }

        public a k(Transform transform) {
            this.f5f = transform;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<FrameEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public FrameEntity c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    aVar.g((Float) ProtoAdapter.h.c(cVar));
                } else if (f2 == 2) {
                    aVar.j((Layout) Layout.ADAPTER.c(cVar));
                } else if (f2 == 3) {
                    aVar.k((Transform) Transform.ADAPTER.c(cVar));
                } else if (f2 == 4) {
                    aVar.i((String) ProtoAdapter.i.c(cVar));
                } else if (f2 != 5) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.h.add(ShapeEntity.ADAPTER.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, FrameEntity frameEntity) {
            Float f2 = frameEntity.alpha;
            if (f2 != null) {
                ProtoAdapter.h.k(dVar, 1, f2);
            }
            Layout layout = frameEntity.layout;
            if (layout != null) {
                Layout.ADAPTER.k(dVar, 2, layout);
            }
            Transform transform = frameEntity.transform;
            if (transform != null) {
                Transform.ADAPTER.k(dVar, 3, transform);
            }
            String str = frameEntity.clipPath;
            if (str != null) {
                ProtoAdapter.i.k(dVar, 4, str);
            }
            ShapeEntity.ADAPTER.a().k(dVar, 5, frameEntity.shapes);
            dVar.g(frameEntity.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(FrameEntity frameEntity) {
            Float f2 = frameEntity.alpha;
            int m = f2 != null ? ProtoAdapter.h.m(1, f2) : 0;
            Layout layout = frameEntity.layout;
            int m2 = m + (layout != null ? Layout.ADAPTER.m(2, layout) : 0);
            Transform transform = frameEntity.transform;
            int m3 = m2 + (transform != null ? Transform.ADAPTER.m(3, transform) : 0);
            String str = frameEntity.clipPath;
            return m3 + (str != null ? ProtoAdapter.i.m(4, str) : 0) + ShapeEntity.ADAPTER.a().m(5, frameEntity.shapes) + frameEntity.unknownFields().size();
        }
    }

    public FrameEntity(Float f2, Layout layout, Transform transform, String str, List<ShapeEntity> list) {
        this(f2, layout, transform, str, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FrameEntity)) {
            return false;
        }
        FrameEntity frameEntity = (FrameEntity) obj;
        return unknownFields().equals(frameEntity.unknownFields()) && glide.x_.a.g.a.d(this.alpha, frameEntity.alpha) && glide.x_.a.g.a.d(this.layout, frameEntity.layout) && glide.x_.a.g.a.d(this.transform, frameEntity.transform) && glide.x_.a.g.a.d(this.clipPath, frameEntity.clipPath) && this.shapes.equals(frameEntity.shapes);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f2 = this.alpha;
        int hashCode2 = (hashCode + (f2 != null ? f2.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int hashCode3 = (hashCode2 + (layout != null ? layout.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        int hashCode4 = (hashCode3 + (transform != null ? transform.hashCode() : 0)) * 37;
        String str = this.clipPath;
        int hashCode5 = ((hashCode4 + (str != null ? str.hashCode() : 0)) * 37) + this.shapes.hashCode();
        ((Message) this).hashCode = hashCode5;
        return hashCode5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.alpha != null) {
            sb.append(", alpha=");
            sb.append(this.alpha);
        }
        if (this.layout != null) {
            sb.append(", layout=");
            sb.append(this.layout);
        }
        if (this.transform != null) {
            sb.append(", transform=");
            sb.append(this.transform);
        }
        if (this.clipPath != null) {
            sb.append(", clipPath=");
            sb.append(this.clipPath);
        }
        if (!this.shapes.isEmpty()) {
            sb.append(", shapes=");
            sb.append(this.shapes);
        }
        StringBuilder replace = sb.replace(0, 2, "FrameEntity{");
        replace.append('}');
        return replace.toString();
    }

    public FrameEntity(Float f2, Layout layout, Transform transform, String str, List<ShapeEntity> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.alpha = f2;
        this.layout = layout;
        this.transform = transform;
        this.clipPath = str;
        this.shapes = glide.x_.a.g.a.e("shapes", list);
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m3newBuilder() {
        a aVar = new a();
        aVar.d = this.alpha;
        aVar.e = this.layout;
        aVar.f5f = this.transform;
        aVar.g = this.clipPath;
        aVar.h = glide.x_.a.g.a.a("shapes", this.shapes);
        aVar.b(unknownFields());
        return aVar;
    }
}
