package com.squareup.wire;

import com.squareup.wire.Message;
import com.squareup.wire.Message.a;
import glide.x_.a.d;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Objects;
import okio.ByteString;
import p.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class Message<M extends Message<M, B>, B extends a<M, B>> implements Serializable {
    private static final long serialVersionUID = 0;
    public final transient ProtoAdapter<M> e;
    public final transient ByteString f;
    public transient int cachedSerializedSize = 0;
    public transient int hashCode = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static abstract class a<M extends Message<M, B>, B extends a<M, B>> {
        public transient ByteString a = ByteString.EMPTY;
        public transient c b;
        public transient d c;

        public final a<M, B> a(int i, FieldEncoding fieldEncoding, Object obj) {
            f();
            try {
                fieldEncoding.rawProtoAdapter().k(this.c, i, obj);
                return this;
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }

        public final a<M, B> b(ByteString byteString) {
            if (byteString.size() > 0) {
                f();
                try {
                    this.c.g(byteString);
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
            return this;
        }

        public abstract M c();

        public final ByteString d() {
            c cVar = this.b;
            if (cVar != null) {
                this.a = cVar.Y();
                this.b = null;
                this.c = null;
            }
            return this.a;
        }

        public final a<M, B> e() {
            this.a = ByteString.EMPTY;
            c cVar = this.b;
            if (cVar != null) {
                cVar.c();
                this.b = null;
            }
            this.c = null;
            return this;
        }

        public final void f() {
            if (this.b == null) {
                c cVar = new c();
                this.b = cVar;
                d dVar = new d(cVar);
                this.c = dVar;
                try {
                    dVar.g(this.a);
                    this.a = ByteString.EMPTY;
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
        }
    }

    public Message(ProtoAdapter<M> protoAdapter, ByteString byteString) {
        Objects.requireNonNull(protoAdapter, "adapter == null");
        Objects.requireNonNull(byteString, "unknownFields == null");
        this.e = protoAdapter;
        this.f = byteString;
    }

    public final ProtoAdapter<M> adapter() {
        return this.e;
    }

    public final void encode(p.d dVar) {
        this.e.i(dVar, this);
    }

    public abstract a<M, B> newBuilder();

    public String toString() {
        return this.e.q(this);
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.f;
        return byteString != null ? byteString : ByteString.EMPTY;
    }

    public final M withoutUnknownFields() {
        a<M, B> newBuilder = newBuilder();
        newBuilder.e();
        return newBuilder.c();
    }

    public final Object writeReplace() {
        return new MessageSerializedForm(encode(), getClass());
    }

    public final byte[] encode() {
        return this.e.j(this);
    }

    public final void encode(OutputStream outputStream) {
        this.e.h(outputStream, this);
    }
}
