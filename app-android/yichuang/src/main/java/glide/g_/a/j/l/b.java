package glide.g_.a.j.l;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.l.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteArrayLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b<Data> implements n<byte[], Data> {
    public final InterfaceC0055b<Data> a;

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements o<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: glide.g_.a.j.l.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class C0054a implements InterfaceC0055b<ByteBuffer> {
            public C0054a(a aVar) {
            }

            @Override // glide.g_.a.j.l.b.InterfaceC0055b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // glide.g_.a.j.l.b.InterfaceC0055b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<byte[], ByteBuffer> b(@NonNull r rVar) {
            return new b(new C0054a(this));
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: glide.g_.a.j.l.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface InterfaceC0055b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c<Data> implements glide.g_.a.j.j.d<Data> {
        public final byte[] a;
        public final InterfaceC0055b<Data> b;

        public c(byte[] bArr, InterfaceC0055b<Data> interfaceC0055b) {
            this.a = bArr;
            this.b = interfaceC0055b;
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // glide.g_.a.j.j.d
        public void b() {
        }

        @Override // glide.g_.a.j.j.d
        public void cancel() {
        }

        @Override // glide.g_.a.j.j.d
        public void d(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            aVar.e(this.b.b(this.a));
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class d implements o<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class a implements InterfaceC0055b<InputStream> {
            public a(d dVar) {
            }

            @Override // glide.g_.a.j.l.b.InterfaceC0055b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // glide.g_.a.j.l.b.InterfaceC0055b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<byte[], InputStream> b(@NonNull r rVar) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC0055b<Data> interfaceC0055b) {
        this.a = interfaceC0055b;
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(@NonNull byte[] bArr, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return new n.a<>(new glide.g_.a.o.d(bArr), new c(bArr, this.a));
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }
}
