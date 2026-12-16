package f.a.c;

import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t4 extends f.a.c.f6.b implements SurfaceTexture.OnFrameAvailableListener {
    public MediaPlayer a;

    /* renamed from: d, reason: collision with root package name */
    public SurfaceTexture f571d;
    public i2 g;
    public boolean h;
    public boolean i;
    public String j;
    public o m;
    public long n;
    public o0 q;
    public float r;
    public final Object b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public AtomicBoolean f570c = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public long f572e = 0;

    /* renamed from: f, reason: collision with root package name */
    public AtomicBoolean f573f = new AtomicBoolean(false);
    public long k = 0;
    public boolean l = true;
    public boolean o = false;
    public boolean p = false;
    public AtomicBoolean s = new AtomicBoolean(false);

    public t4(o oVar, String str, AudioAttributes audioAttributes, i2 i2Var, float f2) {
        this.r = 0.0f;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        this.r = f2;
        this.m = oVar;
        if (audioAttributes != null) {
            mediaPlayer.setAudioAttributes(audioAttributes);
        }
        this.g = i2Var;
        this.j = str;
    }

    public static /* synthetic */ boolean j(t4 t4Var) {
        t4Var.o = true;
        return true;
    }

    @Override // f.a.c.f6.b
    public final void c() {
        synchronized (this.b) {
            try {
                MediaPlayer mediaPlayer = this.a;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    this.a.release();
                    this.a = null;
                }
            } catch (Exception e2) {
                s.d("MediaPlayer release error. ".concat(String.valueOf(e2)));
            }
        }
    }

    public final void f(float[] fArr) {
        SurfaceTexture surfaceTexture = this.f571d;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
            this.f571d.getTransformMatrix(fArr);
        }
    }

    public final boolean g() {
        if (this.i) {
            return true;
        }
        this.i = true;
        try {
            this.n = System.currentTimeMillis();
            this.a.setDataSource(this.j);
            this.a.setOnErrorListener(new u4(this));
            this.a.setOnPreparedListener(new v4(this));
            this.a.setOnCompletionListener(new w4(this));
            MediaPlayer mediaPlayer = this.a;
            float f2 = this.r;
            mediaPlayer.setVolume(f2, f2);
            this.a.prepareAsync();
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            this.a = null;
            s.d(" media player set data source error. path is :" + this.j);
            return false;
        }
    }

    public final void i() {
        synchronized (this.b) {
            if (this.a != null) {
                this.f572e = r1.getCurrentPosition() * 1000;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f570c.set(true);
        this.s.set(true);
        if (!this.h && this.g != null) {
            this.h = true;
            s.f("MediaPlayer got first.time: " + (System.currentTimeMillis() - this.n) + " path:" + this.j);
            this.g.b();
        }
        try {
            o0 o0Var = this.q;
            if (o0Var != null) {
                long j = this.k;
                if (j != 0) {
                    o oVar = this.m;
                    long j2 = this.f572e;
                    o0Var.a(oVar, j2, (int) ((((float) j2) * 100.0f) / ((float) j)));
                }
            }
        } catch (Exception e2) {
            s.e("get MediaPlayer current time error.", e2);
        }
    }

    public final void pause() {
        synchronized (this.b) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
                this.f573f.set(false);
            }
        }
    }

    public final void setLooping(boolean z) {
        synchronized (this.b) {
            this.l = z;
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(z);
                if (this.p && z) {
                    this.a.seekTo(0);
                    MediaPlayer mediaPlayer2 = this.a;
                    float f2 = this.r;
                    mediaPlayer2.setVolume(f2, f2);
                    this.a.start();
                }
            }
        }
    }

    public final void start() {
        MediaPlayer mediaPlayer;
        synchronized (this.b) {
            if (!this.f573f.get() && (mediaPlayer = this.a) != null) {
                float f2 = this.r;
                mediaPlayer.setVolume(f2, f2);
                this.a.start();
                this.f573f.set(true);
            }
        }
    }
}
