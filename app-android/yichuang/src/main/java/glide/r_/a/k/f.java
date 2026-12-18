package glide.r_.a.k;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import glide.r_.a.k.g;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: BaseEncoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public String f80307a;

    /* renamed from: b, reason: collision with root package name */
    public MediaCodec f80308b;

    /* renamed from: c, reason: collision with root package name */
    public b f80309c;

    /* renamed from: d, reason: collision with root package name */
    public MediaCodec.Callback f80310d = new a();

    /* compiled from: BaseEncoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends MediaCodec.Callback {
        public a() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            glide.this.f80309c.a(glide.this, codecException);
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
            glide.this.f80309c.b(glide.this, i2);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
            glide.this.f80309c.c(glide.this, i2, bufferInfo);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            glide.this.f80309c.d(glide.this, mediaFormat);
        }
    }

    /* compiled from: BaseEncoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static abstract class b implements g.a {
        public void b(f fVar, int i2) {
        }

        public abstract void c(f fVar, int i2, MediaCodec.BufferInfo bufferInfo);

        public abstract void d(f fVar, MediaFormat mediaFormat);
    }

    public f(String str) {
        this.f80307a = str;
    }

    public final MediaCodec b(String str) {
        try {
            String str2 = this.f80307a;
            if (str2 != null) {
                return MediaCodec.createByCodecName(str2);
            }
        } catch (IOException e2) {
            Log.w("@@", "Create MediaCodec by name '" + this.f80307a + "' failure!", e2);
        }
        return MediaCodec.createEncoderByType(str);
    }

    public abstract MediaFormat c();

    public final MediaCodec d() {
        MediaCodec mediaCodec = this.f80308b;
        Objects.requireNonNull(mediaCodec, "doesn't prepare()");
        return mediaCodec;
    }

    public final ByteBuffer e(int i2) {
        return d().getInputBuffer(i2);
    }

    public final ByteBuffer f(int i2) {
        return d().getOutputBuffer(i2);
    }

    public void g(MediaCodec mediaCodec) {
    }

    public void h() {
        if (Looper.myLooper() == null || Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("should run in a HandlerThread");
        }
        if (this.f80308b != null) {
            throw new IllegalStateException("prepared!");
        }
        MediaFormat c2 = c();
        Log.d("Encoder", "Create media format: " + ((Object) c2));
        MediaCodec b2 = b(c2.getString("mime"));
        try {
            if (this.f80309c != null) {
                b2.setCallback(this.f80310d);
            }
            b2.configure(c2, (Surface) null, (MediaCrypto) null, 1);
            g(b2);
            b2.start();
            this.f80308b = b2;
        } catch (MediaCodec.CodecException e2) {
            Log.e("Encoder", "Configure codec failure!\n  with format" + ((Object) c2), e2);
            throw e2;
        }
    }

    public final void i(int i2, int i3, int i4, long j2, int i5) {
        d().queueInputBuffer(i2, i3, i4, j2, i5);
    }

    public void j() {
        MediaCodec mediaCodec = this.f80308b;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.f80308b = null;
        }
    }

    public final void k(int i2) {
        d().releaseOutputBuffer(i2, false);
    }

    public void l(b bVar) {
        if (this.f80308b != null) {
            throw new IllegalStateException("mEncoder is not null");
        }
        this.f80309c = bVar;
    }

    public void m() {
        MediaCodec mediaCodec = this.f80308b;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
    }
}
