package f.g_.a.j.m.d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;

/* compiled from: ImageReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface q {

    /* compiled from: ImageReader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements q {
        public final f.g_.a.j.j.k a;
        public final f.g_.a.j.k.x.b b;

        /* renamed from: c, reason: collision with root package name */
        public final List<ImageHeaderParser> f1234c;

        public a(InputStream inputStream, List<ImageHeaderParser> list, f.g_.a.j.k.x.b bVar) {
            f.g_.a.p.i.d(bVar);
            this.b = bVar;
            f.g_.a.p.i.d(list);
            this.f1234c = list;
            this.a = new f.g_.a.j.j.k(inputStream, bVar);
        }

        @Override // f.g_.a.j.m.d.q
        public int a() {
            return f.g_.a.j.b.b(this.f1234c, this.a.a(), this.b);
        }

        @Override // f.g_.a.j.m.d.q
        @Nullable
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.a(), null, options);
        }

        @Override // f.g_.a.j.m.d.q
        public void c() {
            this.a.c();
        }

        @Override // f.g_.a.j.m.d.q
        public ImageHeaderParser.ImageType d() {
            return f.g_.a.j.b.e(this.f1234c, this.a.a(), this.b);
        }
    }

    /* compiled from: ImageReader.java */
    @RequiresApi(21)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b implements q {
        public final f.g_.a.j.k.x.b a;
        public final List<ImageHeaderParser> b;

        /* renamed from: c, reason: collision with root package name */
        public final f.g_.a.j.j.m f1235c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, f.g_.a.j.k.x.b bVar) {
            f.g_.a.p.i.d(bVar);
            this.a = bVar;
            f.g_.a.p.i.d(list);
            this.b = list;
            this.f1235c = new f.g_.a.j.j.m(parcelFileDescriptor);
        }

        @Override // f.g_.a.j.m.d.q
        public int a() {
            return f.g_.a.j.b.a(this.b, this.f1235c, this.a);
        }

        @Override // f.g_.a.j.m.d.q
        @Nullable
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f1235c.a().getFileDescriptor(), null, options);
        }

        @Override // f.g_.a.j.m.d.q
        public void c() {
        }

        @Override // f.g_.a.j.m.d.q
        public ImageHeaderParser.ImageType d() {
            return f.g_.a.j.b.d(this.b, this.f1235c, this.a);
        }
    }

    int a();

    @Nullable
    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();
}
