package glide.r_.a.i.d;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Surface;
import com.six.common.app.CommonApp;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: HardwareDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static int j = 4096000;
    public int b;
    public Surface c;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f360f;
    public b g;
    public byte[] h;
    public boolean i;
    public MediaCodec.BufferInfo a = new MediaCodec.BufferInfo();
    public MediaCodec d = null;

    /* compiled from: HardwareDecoder.java */
    /* renamed from: glide.r_.a.i.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class PixelCopyOnPixelCopyFinishedListenerC0185a implements PixelCopy.OnPixelCopyFinishedListener {
        public final /* synthetic */ Bitmap a;

        public PixelCopyOnPixelCopyFinishedListenerC0185a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                a.this.i = false;
                String str = CommonApp.e().getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "cut.jpg";
                e.e(str);
                c.M(this.a, str);
                if (a.this.g != null) {
                    glide.w_.a.m.a.b("aaat", "cutPath:" + str);
                    a.this.g.a();
                }
            }
        }
    }

    /* compiled from: HardwareDecoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a();
    }

    public a(Surface surface, int i, int i2, int i3, boolean z) {
        this.e = i2;
        this.f360f = i3;
        this.c = surface;
        this.b = i;
        if (z) {
            f();
        } else {
            e();
        }
    }

    public void c() {
        try {
            MediaCodec mediaCodec = this.d;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.d.release();
                this.d = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public byte[] d() {
        return this.h;
    }

    public void e() {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", this.e, this.f360f);
        if (Build.VERSION.SDK_INT >= 23) {
            createVideoFormat.setInteger("rotation-degrees", this.b);
        }
        createVideoFormat.setInteger("bitrate-mode", 2);
        j = 6144000;
        createVideoFormat.setInteger("bitrate", 6144000);
        createVideoFormat.setInteger("frame-rate", 24);
        createVideoFormat.setInteger("i-frame-interval", 1);
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType("video/avc");
            this.d = createDecoderByType;
            createDecoderByType.configure(createVideoFormat, this.c, (MediaCrypto) null, 0);
            this.d.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void f() {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", this.e, this.f360f);
        if (Build.VERSION.SDK_INT >= 23) {
            createVideoFormat.setInteger("rotation-degrees", this.b);
        }
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate-mode", 1);
        createVideoFormat.setInteger("bitrate", 3145728);
        createVideoFormat.setInteger("frame-rate", 20);
        createVideoFormat.setInteger("i-frame-interval", 1);
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType("video/avc");
            this.d = createDecoderByType;
            createDecoderByType.configure(createVideoFormat, this.c, (MediaCrypto) null, 0);
            this.d.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void g(byte[] bArr) {
        try {
            if (glide.r_.a.i.a.h == 1) {
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 4, bArr.length);
                ByteBuffer allocate = ByteBuffer.allocate(copyOfRange.length + 4);
                allocate.putInt(1);
                allocate.put(copyOfRange);
                bArr = allocate.array();
            }
            this.h = bArr;
            ByteBuffer[] inputBuffers = this.d.getInputBuffers();
            int dequeueInputBuffer = this.d.dequeueInputBuffer(0L);
            if (dequeueInputBuffer >= 0) {
                try {
                    inputBuffers[dequeueInputBuffer].put(bArr);
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
                this.d.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, System.nanoTime(), 0);
            }
            int dequeueOutputBuffer = this.d.dequeueOutputBuffer(this.a, 0L);
            if (dequeueOutputBuffer >= 0) {
                if (this.i && this.a.size != 0) {
                    this.i = false;
                    glide.w_.a.m.a.b("aaat", "info.size:" + this.a.size);
                    Bitmap createBitmap = Bitmap.createBitmap(Math.min(this.e, this.f360f), Math.max(this.e, this.f360f), Bitmap.Config.ARGB_8888);
                    if (Build.VERSION.SDK_INT >= 24) {
                        PixelCopy.request(this.c, createBitmap, new PixelCopyOnPixelCopyFinishedListenerC0185a(createBitmap), new Handler(Looper.getMainLooper()));
                    }
                }
                this.d.releaseOutputBuffer(dequeueOutputBuffer, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void h(b bVar) {
        this.g = bVar;
    }

    public void i() {
        this.i = true;
    }
}
