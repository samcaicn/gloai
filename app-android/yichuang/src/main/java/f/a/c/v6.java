package f.a.c;

import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v6 extends f.a.c.f6.b implements SurfaceTexture.OnFrameAvailableListener, k {
    public MediaPlayer a;

    /* renamed from: c, reason: collision with root package name */
    public SurfaceTexture f587c;

    /* renamed from: f, reason: collision with root package name */
    public long f590f;
    public final String i;
    public final m1 j;
    public long k;
    public int l;
    public int m;
    public MediaPlayer.OnErrorListener n;
    public c1 q;
    public boolean t;
    public AtomicBoolean b = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public boolean f588d = false;

    /* renamed from: e, reason: collision with root package name */
    public long f589e = 0;
    public boolean g = true;
    public boolean h = false;
    public boolean o = false;
    public float p = 1.0f;
    public final Object r = new Object();
    public AtomicBoolean s = new AtomicBoolean(false);
    public long u = 0;

    public v6(m1 m1Var, String str, AudioAttributes audioAttributes) {
        this.i = str;
        this.j = m1Var;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        if (audioAttributes != null) {
            mediaPlayer.setAudioAttributes(audioAttributes);
        }
        this.a.setDataSource(str);
        s.f("green video player use media player....");
    }

    public static /* synthetic */ boolean l(v6 v6Var) {
        v6Var.h = true;
        return true;
    }

    public static /* synthetic */ boolean m(v6 v6Var) {
        v6Var.o = true;
        return true;
    }

    public static /* synthetic */ MediaPlayer p(v6 v6Var) {
        v6Var.a = null;
        return null;
    }

    @Override // f.a.c.k
    public final void a(c1 c1Var) {
        this.q = c1Var;
    }

    @Override // f.a.c.k
    public final void b(float f2) {
        this.p = f2;
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f2, f2);
        }
    }

    @Override // f.a.c.f6.b
    public final void c() {
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            }
        }
        e2.a().b(new z6(this));
    }

    @Override // f.a.c.k
    public final boolean isLooping() {
        boolean z;
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            z = mediaPlayer != null && mediaPlayer.isLooping();
        }
        return z;
    }

    @Override // f.a.c.k
    public final boolean isPlaying() {
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer == null) {
                return false;
            }
            return mediaPlayer.isPlaying();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.b.set(true);
        this.s.set(true);
        if (this.u != 0) {
            s.c("MediaPlayer got one frame.videoPath is :" + this.i + " interval time:" + (System.currentTimeMillis() - this.u));
        }
        this.u = System.currentTimeMillis();
        if (!this.t) {
            this.t = true;
            s.f("ZSLayer MediaPlayer got first onFrameAvailable time: " + (System.currentTimeMillis() - this.k));
        }
        c1 c1Var = this.q;
        if (c1Var != null) {
            long j = this.f590f;
            if (j != 0) {
                long j2 = this.f589e;
                int i = (int) ((((float) j2) * 100.0f) / ((float) j));
                if (i > 100) {
                    i = 100;
                }
                c1Var.b(this.j, j2, i);
            }
        }
    }

    @Override // f.a.c.k
    public final void pause() {
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        }
    }

    @Override // f.a.c.k
    public final void setLooping(boolean z) {
        this.g = z;
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(z);
                if (this.h && z) {
                    this.a.pause();
                    this.a.seekTo(0);
                    MediaPlayer mediaPlayer2 = this.a;
                    float f2 = this.p;
                    mediaPlayer2.setVolume(f2, f2);
                    this.a.start();
                }
            }
        }
    }

    @Override // f.a.c.k
    public final void start() {
        synchronized (this.r) {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                float f2 = this.p;
                mediaPlayer.setVolume(f2, f2);
                this.a.start();
                this.h = false;
                this.f588d = true;
            }
        }
    }
}
