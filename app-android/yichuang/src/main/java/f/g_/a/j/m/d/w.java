package f.g.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import f.g.a.j.m.d.k;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamBitmapDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class w implements f.g.a.j.g<InputStream, Bitmap> {
    public final k a;
    public final f.g.a.j.k.x.b b;

    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements k.b {
        public final RecyclableBufferedInputStream a;
        public final f.g.a.p.c b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, f.g.a.p.c cVar) {
            this.a = recyclableBufferedInputStream;
            this.b = cVar;
        }

        @Override // f.g.a.j.m.d.k.b
        public void a(f.g.a.j.k.x.e eVar, Bitmap bitmap) {
            IOException a = this.b.a();
            if (a != null) {
                if (bitmap != null) {
                    eVar.c(bitmap);
                    throw a;
                }
                throw a;
            }
        }

        @Override // f.g.a.j.m.d.k.b
        public void b() {
            this.a.c();
        }
    }

    public w(k kVar, f.g.a.j.k.x.b bVar) {
        this.a = kVar;
        this.b = bVar;
    }

    @Override // f.g.a.j.g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f.g.a.j.k.s<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull f.g.a.j.f fVar) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.b);
            z = true;
        }
        f.g.a.p.c c2 = f.g.a.p.c.c(recyclableBufferedInputStream);
        try {
            return this.a.g(new f.g.a.p.g(c2), i, i2, fVar, new a(recyclableBufferedInputStream, c2));
        } finally {
            c2.d();
            if (z) {
                recyclableBufferedInputStream.d();
            }
        }
    }

    @Override // f.g.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull f.g.a.j.f fVar) {
        return this.a.p(inputStream);
    }
}
