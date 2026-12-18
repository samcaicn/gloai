package glide.g_.a.j.l;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.l.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataUrlLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e<Model, Data> implements n<Model, Data> {
    public final a<Data> a;

    /* compiled from: DataUrlLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a<Data> {
        Class<Data> a();

        Data b(String str);

        void close(Data data);
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b<Data> implements glide.g_.a.j.j.d<Data> {
        public final String a;
        public final a<Data> b;

        /* renamed from: c, reason: collision with root package name */
        public Data f1193c;

        public b(String str, a<Data> aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // glide.g_.a.j.j.d
        public void b() {
            try {
                this.b.close(this.f1193c);
            } catch (IOException unused) {
            }
        }

        @Override // glide.g_.a.j.j.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Data] */
        @Override // glide.g_.a.j.j.d
        public void d(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            try {
                Data b = this.b.b(this.a);
                this.f1193c = b;
                aVar.e(b);
            } catch (IllegalArgumentException e2) {
                aVar.c(e2);
            }
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class c<Model> implements o<Model, InputStream> {
        public final a<InputStream> a = new a(this);

        /* compiled from: DataUrlLoader.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            @Override // glide.g_.a.j.l.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // glide.g_.a.j.l.e.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) {
                inputStream.close();
            }

            @Override // glide.g_.a.j.l.e.a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream b(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf != -1) {
                        if (str.substring(0, indexOf).endsWith(";base64")) {
                            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                        }
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<Model, InputStream> b(@NonNull r rVar) {
            return new e(this.a);
        }
    }

    public e(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // glide.g_.a.j.l.n
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // glide.g_.a.j.l.n
    public n.a<Data> b(@NonNull Model model, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return new n.a<>(new glide.g_.a.o.d(model), new b(model.toString(), this.a));
    }
}
