package com.six.nicevideoplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NiceVideoPlayer extends FrameLayout implements f.w.c.c, TextureView.SurfaceTextureListener {
    public int a;
    public int b;
    public int c;
    public Context d;
    public AudioManager e;

    /* renamed from: f, reason: collision with root package name */
    public IMediaPlayer f314f;
    public FrameLayout g;
    public NiceTextureView h;
    public NiceVideoPlayerController i;
    public SurfaceTexture j;
    public Surface k;
    public String l;
    public Map<String, String> m;
    public int n;
    public boolean o;
    public long p;
    public IMediaPlayer.OnPreparedListener q;
    public IMediaPlayer.OnVideoSizeChangedListener r;
    public IMediaPlayer.OnCompletionListener s;
    public IMediaPlayer.OnErrorListener t;
    public IMediaPlayer.OnInfoListener u;
    public IMediaPlayer.OnBufferingUpdateListener v;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements IMediaPlayer.OnPreparedListener {
        public a() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            NiceVideoPlayer.this.b = 2;
            NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
            f.w.c.d.a("onPrepared ——> STATE_PREPARED");
            iMediaPlayer.start();
            if (NiceVideoPlayer.this.o) {
                iMediaPlayer.seekTo(f.w.c.e.d(NiceVideoPlayer.this.d, NiceVideoPlayer.this.l));
            }
            if (NiceVideoPlayer.this.p != 0) {
                iMediaPlayer.seekTo(NiceVideoPlayer.this.p);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnVideoSizeChangedListener {
        public b() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            NiceVideoPlayer.this.h.a(i, i2);
            f.w.c.d.a("onVideoSizeChanged ——> width：" + i + "， height：" + i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnCompletionListener {
        public c() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            NiceVideoPlayer.this.b = 7;
            NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
            f.w.c.d.a("onCompletion ——> STATE_COMPLETED");
            NiceVideoPlayer.this.g.setKeepScreenOn(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnErrorListener {
        public d() {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == -38 || i == Integer.MIN_VALUE || i2 == -38 || i2 == Integer.MIN_VALUE) {
                return true;
            }
            NiceVideoPlayer.this.b = -1;
            NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
            f.w.c.d.a("onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnInfoListener {
        public e() {
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == 3) {
                NiceVideoPlayer.this.b = 3;
                NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
                f.w.c.d.a("onInfo ——> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING");
                return true;
            }
            if (i == 701) {
                if (NiceVideoPlayer.this.b == 4 || NiceVideoPlayer.this.b == 6) {
                    NiceVideoPlayer.this.b = 6;
                    f.w.c.d.a("onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                } else {
                    NiceVideoPlayer.this.b = 5;
                    f.w.c.d.a("onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                }
                NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
                return true;
            }
            if (i == 702) {
                if (NiceVideoPlayer.this.b == 5) {
                    NiceVideoPlayer.this.b = 3;
                    NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
                    f.w.c.d.a("onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                }
                if (NiceVideoPlayer.this.b != 6) {
                    return true;
                }
                NiceVideoPlayer.this.b = 4;
                NiceVideoPlayer.this.i.h(NiceVideoPlayer.this.b);
                f.w.c.d.a("onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                return true;
            }
            if (i == 10001) {
                if (NiceVideoPlayer.this.h == null) {
                    return true;
                }
                NiceVideoPlayer.this.h.setRotation(i2);
                f.w.c.d.a("视频旋转角度：" + i2);
                return true;
            }
            if (i == 801) {
                f.w.c.d.a("视频不能seekTo，为直播视频");
                return true;
            }
            f.w.c.d.a("onInfo ——> what：" + i);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnBufferingUpdateListener {
        public f() {
        }

        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
            NiceVideoPlayer.this.n = i;
        }
    }

    public NiceVideoPlayer(Context context) {
        this(context, null);
    }

    public final void B() {
        this.g.removeView(this.h);
        this.g.addView(this.h, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public final void C() {
        this.g = new FrameLayout(this.d);
        addView(this.g, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void D() {
        if (this.e == null) {
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            this.e = audioManager;
            audioManager.requestAudioFocus(null, 3, 1);
        }
    }

    public final void E() {
        if (this.f314f == null) {
            if (this.a != 222) {
                this.f314f = new IjkMediaPlayer();
            } else {
                this.f314f = new AndroidMediaPlayer();
            }
            this.f314f.setAudioStreamType(3);
        }
    }

    public final void F() {
        if (this.h == null) {
            NiceTextureView niceTextureView = new NiceTextureView(this.d);
            this.h = niceTextureView;
            niceTextureView.setSurfaceTextureListener(this);
        }
    }

    public final void G() {
        this.g.setKeepScreenOn(true);
        this.f314f.setOnPreparedListener(this.q);
        this.f314f.setOnVideoSizeChangedListener(this.r);
        this.f314f.setOnCompletionListener(this.s);
        this.f314f.setOnErrorListener(this.t);
        this.f314f.setOnInfoListener(this.u);
        this.f314f.setLooping(true);
        this.f314f.setOnBufferingUpdateListener(this.v);
        try {
            String str = this.l;
            if (str == null) {
                return;
            }
            if ("http".startsWith(str)) {
                this.f314f.setDataSource(this.d.getApplicationContext(), Uri.parse(this.l), this.m);
            } else {
                this.f314f.setDataSource(this.l);
            }
            if (this.k == null) {
                this.k = new Surface(this.j);
            }
            this.f314f.setSurface(this.k);
            this.f314f.prepareAsync();
            this.b = 1;
            this.i.h(1);
            f.w.c.d.a("STATE_PREPARING");
        } catch (IOException e2) {
            e2.printStackTrace();
            f.w.c.d.b("打开播放器发生错误", e2);
        }
    }

    public void H() {
        if (!isPlaying() && !p() && !g() && !k()) {
            if (isCompleted()) {
                f.w.c.e.h(this.d, this.l, 0L);
            }
        } else {
            f.w.c.e.h(this.d, this.l, getCurrentPosition());
        }
        if (h()) {
            b();
        }
        if (i()) {
            m();
        }
        this.c = 10;
        a();
        NiceVideoPlayerController niceVideoPlayerController = this.i;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.i();
        }
        Runtime.getRuntime().gc();
    }

    @Override // f.w.c.c
    public void a() {
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.e = null;
        }
        IMediaPlayer iMediaPlayer = this.f314f;
        if (iMediaPlayer != null) {
            iMediaPlayer.release();
            this.f314f = null;
        }
        this.g.removeView(this.h);
        Surface surface = this.k;
        if (surface != null) {
            surface.release();
            this.k = null;
        }
        SurfaceTexture surfaceTexture = this.j;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.j = null;
        }
        this.b = 0;
    }

    @Override // f.w.c.c
    public boolean b() {
        int i = this.c;
        if (i != 11 && i != 12) {
            return false;
        }
        f.w.c.e.j(this.d);
        f.w.c.e.i(this.d).setRequestedOrientation(1);
        ((ViewGroup) f.w.c.e.i(this.d).findViewById(android.R.id.content)).removeView(this.g);
        addView(this.g, new FrameLayout.LayoutParams(-1, -1));
        this.c = 10;
        this.i.g(10);
        f.w.c.d.a("MODE_NORMAL");
        return true;
    }

    @Override // f.w.c.c
    public void c(long j) {
        this.p = j;
        start();
    }

    @Override // f.w.c.c
    public boolean d() {
        return this.b == 2;
    }

    @Override // f.w.c.c
    public void e() {
        int i = this.b;
        if (i == 4) {
            this.f314f.start();
            this.b = 3;
            this.i.h(3);
            f.w.c.d.a("STATE_PLAYING");
            return;
        }
        if (i == 6) {
            this.f314f.start();
            this.b = 5;
            this.i.h(5);
            f.w.c.d.a("STATE_BUFFERING_PLAYING");
            return;
        }
        if (i != 7 && i != -1) {
            f.w.c.d.a("NiceVideoPlayer在mCurrentState == " + this.b + "时不能调用restart()方法.");
            return;
        }
        this.f314f.reset();
        G();
    }

    @Override // f.w.c.c
    public void f() {
        if (this.c == 12) {
            return;
        }
        removeView(this.g);
        ((ViewGroup) f.w.c.e.i(this.d).findViewById(android.R.id.content)).addView(this.g, new FrameLayout.LayoutParams(-1, -1));
        this.c = 12;
        this.i.g(12);
        f.w.c.d.a("MODE_PORTRAI_FULL_SCREEN");
    }

    @Override // f.w.c.c
    public boolean g() {
        return this.b == 6;
    }

    @Override // f.w.c.c
    public int getBufferPercentage() {
        return this.n;
    }

    @Override // f.w.c.c
    public long getCurrentPosition() {
        IMediaPlayer iMediaPlayer = this.f314f;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // f.w.c.c
    public long getDuration() {
        IMediaPlayer iMediaPlayer = this.f314f;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // f.w.c.c
    public int getMaxVolume() {
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    public long getTcpSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f314f;
        if (ijkMediaPlayer instanceof IjkMediaPlayer) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // f.w.c.c
    public int getVolume() {
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // f.w.c.c
    public boolean h() {
        int i = this.c;
        return i == 11 || i == 12;
    }

    @Override // f.w.c.c
    public boolean i() {
        return this.c == 13;
    }

    @Override // f.w.c.c
    public boolean isCompleted() {
        return this.b == 7;
    }

    @Override // f.w.c.c
    public boolean isPlaying() {
        return this.b == 3;
    }

    @Override // f.w.c.c
    public boolean j() {
        return this.b == 0;
    }

    @Override // f.w.c.c
    public boolean k() {
        return this.b == 4;
    }

    @Override // f.w.c.c
    public boolean l() {
        return this.b == -1;
    }

    @Override // f.w.c.c
    public boolean m() {
        if (this.c != 13) {
            return false;
        }
        ((ViewGroup) f.w.c.e.i(this.d).findViewById(android.R.id.content)).removeView(this.g);
        addView(this.g, new FrameLayout.LayoutParams(-1, -1));
        this.c = 10;
        this.i.g(10);
        f.w.c.d.a("MODE_NORMAL");
        return true;
    }

    @Override // f.w.c.c
    public boolean n() {
        return this.b == 1;
    }

    @Override // f.w.c.c
    public void o() {
        if (this.c == 11) {
            return;
        }
        f.w.c.e.g(this.d);
        f.w.c.e.i(this.d).setRequestedOrientation(0);
        ViewGroup viewGroup = (ViewGroup) f.w.c.e.i(this.d).findViewById(android.R.id.content);
        if (this.c == 13) {
            viewGroup.removeView(this.g);
        } else {
            removeView(this.g);
        }
        viewGroup.addView(this.g, new FrameLayout.LayoutParams(-1, -1));
        this.c = 11;
        this.i.g(11);
        f.w.c.d.a("MODE_FULL_SCREEN");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture2 == null) {
            this.j = surfaceTexture;
            G();
        } else {
            this.h.setSurfaceTexture(surfaceTexture2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return this.j == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // f.w.c.c
    public boolean p() {
        return this.b == 5;
    }

    @Override // f.w.c.c
    public void pause() {
        if (this.b == 3) {
            this.f314f.pause();
            this.b = 4;
            this.i.h(4);
            f.w.c.d.a("STATE_PAUSED");
        }
        if (this.b == 5) {
            this.f314f.pause();
            this.b = 6;
            this.i.h(6);
            f.w.c.d.a("STATE_BUFFERING_PAUSED");
        }
    }

    @Override // f.w.c.c
    public boolean q() {
        return this.c == 10;
    }

    @Override // f.w.c.c
    public void seekTo(long j) {
        IMediaPlayer iMediaPlayer = this.f314f;
        if (iMediaPlayer != null) {
            iMediaPlayer.seekTo(j);
        }
    }

    public void setController(NiceVideoPlayerController niceVideoPlayerController) {
        this.g.removeView(this.i);
        this.i = niceVideoPlayerController;
        niceVideoPlayerController.i();
        this.i.setNiceVideoPlayer(this);
        this.g.addView(this.i, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setPlayerType(int i) {
        this.a = i;
    }

    public void setSpeed(float f2) {
        IjkMediaPlayer ijkMediaPlayer = this.f314f;
        if (ijkMediaPlayer instanceof IjkMediaPlayer) {
            ijkMediaPlayer.setSpeed(f2);
        } else {
            f.w.c.d.a("只有IjkPlayer才能设置播放速度");
        }
    }

    @Override // f.w.c.c
    public void setUp(String str, Map<String, String> map) {
        this.l = str;
        this.m = map;
    }

    public void setVideoSize(int i, int i2) {
        this.h.a(i, i2);
    }

    @Override // f.w.c.c
    public void setVolume(int i) {
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }

    @Override // f.w.c.c
    public void start() {
        if (this.b == 0) {
            f.w.c.f.a().c(this);
            D();
            E();
            F();
            B();
            return;
        }
        f.w.c.d.a("NiceVideoPlayer只有在mCurrentState == STATE_IDLE时才能调用start方法.");
    }

    public NiceVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 111;
        this.b = 0;
        this.c = 10;
        this.o = true;
        this.q = new a();
        this.r = new b();
        this.s = new c();
        this.t = new d();
        this.u = new e();
        this.v = new f();
        this.d = context;
        C();
    }
}
