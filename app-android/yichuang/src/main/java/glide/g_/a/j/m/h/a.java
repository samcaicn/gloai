package glide.g_.a.j.m.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import glide.g_.a.i.a;
import glide.g_.a.p.j;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements glide.g_.a.j.g<ByteBuffer, GifDrawable> {

    /* renamed from: f, reason: collision with root package name */
    public static final C0061a f1243f = new C0061a();
    public static final b g = new b();
    public final Context a;
    public final List<ImageHeaderParser> b;

    /* renamed from: c, reason: collision with root package name */
    public final b f1244c;

    /* renamed from: d, reason: collision with root package name */
    public final C0061a f1245d;

    /* renamed from: e, reason: collision with root package name */
    public final glide.g_.a.j.m.h.b f1246e;

    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: glide.g_.a.j.m.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0061a {
        public glide.g_.a.i.a a(a.InterfaceC0044a interfaceC0044a, glide.g_.a.i.c cVar, ByteBuffer byteBuffer, int i) {
            return new glide.g_.a.i.e(interfaceC0044a, cVar, byteBuffer, i);
        }
    }

    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public final Queue<glide.g_.a.i.d> a = j.e(0);

        public synchronized glide.g_.a.i.d a(ByteBuffer byteBuffer) {
            glide.g_.a.i.d poll;
            poll = this.a.poll();
            if (poll == null) {
                poll = new glide.g_.a.i.d();
            }
            poll.p(byteBuffer);
            return poll;
        }

        public synchronized void b(glide.g_.a.i.d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, glide.g_.a.j.k.x.e eVar, glide.g_.a.j.k.x.b bVar) {
        this(context, list, eVar, bVar, g, f1243f);
    }

    public static int e(glide.g_.a.i.c cVar, int i, int i2) {
        int min = Math.min(cVar.a() / i2, cVar.d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return max;
    }

    @Nullable
    public final d c(ByteBuffer byteBuffer, int i, int i2, glide.g_.a.i.d dVar, glide.g_.a.j.f fVar) {
        Bitmap.Config config;
        long b2 = glide.g_.a.p.e.b();
        try {
            glide.g_.a.i.c c2 = dVar.c();
            if (c2.b() > 0 && c2.c() == 0) {
                if (fVar.c(h.a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                glide.g_.a.i.a a = this.f1245d.a(this.f1246e, c2, byteBuffer, e(c2, i, i2));
                a.e(config);
                a.b();
                Bitmap a2 = a.a();
                if (a2 == null) {
                    return null;
                }
                d dVar2 = new d(new GifDrawable(this.a, a, glide.g_.a.j.m.c.c(), i, i2, a2));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + glide.g_.a.p.e.a(b2));
                }
                return dVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + glide.g_.a.p.e.a(b2));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + glide.g_.a.p.e.a(b2));
            }
        }
    }

    @Override // glide.g_.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public d b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        glide.g_.a.i.d a = this.f1244c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, a, fVar);
        } finally {
            this.f1244c.b(a);
        }
    }

    @Override // glide.g_.a.j.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull glide.g_.a.j.f fVar) {
        return !((Boolean) fVar.c(h.b)).booleanValue() && glide.g_.a.j.b.f(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @VisibleForTesting
    public a(Context context, List<ImageHeaderParser> list, glide.g_.a.j.k.x.e eVar, glide.g_.a.j.k.x.b bVar, b bVar2, C0061a c0061a) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.f1245d = c0061a;
        this.f1246e = new glide.g_.a.j.m.h.b(eVar, bVar);
        this.f1244c = bVar2;
    }
}
