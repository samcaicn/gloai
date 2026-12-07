package com.yunke.material.video;
public class MyVideoView extends android.view.TextureView implements android.view.TextureView$SurfaceTextureListener {
    private static final int A = 5;
    private static final int B = 5;
    private static final int C = 0;
    private static final int D = 1;
    private static final int t = 255;
    private static final int u = 0;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 3;
    private static final int y = 4;
    private static final int z = 5;
    private android.media.MediaPlayer$OnCompletionListener a;
    private android.media.MediaPlayer$OnPreparedListener b;
    private android.media.MediaPlayer$OnErrorListener c;
    private android.media.MediaPlayer$OnSeekCompleteListener d;
    private com.yunke.material.video.MyVideoView$f e;
    private android.media.MediaPlayer f;
    private android.graphics.SurfaceTexture g;
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private int m;
    private android.net.Uri n;
    private android.media.MediaPlayer$OnCompletionListener o;
    android.media.MediaPlayer$OnPreparedListener p;
    private android.media.MediaPlayer$OnSeekCompleteListener q;
    private android.media.MediaPlayer$OnErrorListener r;
    private android.os.Handler s;

    public MyVideoView(android.content.Context p1)
    {
        super(p1);
        super.f = 0;
        super.g = 0;
        super.h = 0;
        super.i = 0;
        super.l = -1082130432;
        super.o = new com.yunke.material.video.MyVideoView$a(super);
        super.p = new com.yunke.material.video.MyVideoView$b(super);
        super.q = new com.yunke.material.video.MyVideoView$c(super);
        super.r = new com.yunke.material.video.MyVideoView$d(super);
        super.s = new com.yunke.material.video.MyVideoView$e(super);
        super.m();
        return;
    }

    public MyVideoView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.f = 0;
        super.g = 0;
        super.h = 0;
        super.i = 0;
        super.l = -1082130432;
        super.o = new com.yunke.material.video.MyVideoView$a(super);
        super.p = new com.yunke.material.video.MyVideoView$b(super);
        super.q = new com.yunke.material.video.MyVideoView$c(super);
        super.r = new com.yunke.material.video.MyVideoView$d(super);
        super.s = new com.yunke.material.video.MyVideoView$e(super);
        super.m();
        return;
    }

    public MyVideoView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.f = 0;
        super.g = 0;
        super.h = 0;
        super.i = 0;
        super.l = -1082130432;
        super.o = new com.yunke.material.video.MyVideoView$a(super);
        super.p = new com.yunke.material.video.MyVideoView$b(super);
        super.q = new com.yunke.material.video.MyVideoView$c(super);
        super.r = new com.yunke.material.video.MyVideoView$d(super);
        super.s = new com.yunke.material.video.MyVideoView$e(super);
        super.m();
        return;
    }

    static bridge synthetic int a(com.yunke.material.video.MyVideoView p0)
    {
        return p0.h;
    }

    static bridge synthetic android.media.MediaPlayer b(com.yunke.material.video.MyVideoView p0)
    {
        return p0.f;
    }

    static bridge synthetic android.media.MediaPlayer$OnCompletionListener c(com.yunke.material.video.MyVideoView p0)
    {
        return p0.a;
    }

    static bridge synthetic android.media.MediaPlayer$OnErrorListener d(com.yunke.material.video.MyVideoView p0)
    {
        return p0.c;
    }

    static bridge synthetic android.media.MediaPlayer$OnPreparedListener e(com.yunke.material.video.MyVideoView p0)
    {
        return p0.b;
    }

    static bridge synthetic android.media.MediaPlayer$OnSeekCompleteListener f(com.yunke.material.video.MyVideoView p0)
    {
        return p0.d;
    }

    static bridge synthetic int g(com.yunke.material.video.MyVideoView p0)
    {
        return p0.i;
    }

    static bridge synthetic android.os.Handler h(com.yunke.material.video.MyVideoView p0)
    {
        return p0.s;
    }

    static bridge synthetic void i(com.yunke.material.video.MyVideoView p0, int p1)
    {
        p0.h = p1;
        return;
    }

    static bridge synthetic void j(com.yunke.material.video.MyVideoView p0, int p1)
    {
        p0.m = p1;
        return;
    }

    static bridge synthetic void k(com.yunke.material.video.MyVideoView p0, int p1)
    {
        p0.k = p1;
        return;
    }

    static bridge synthetic void l(com.yunke.material.video.MyVideoView p0, int p1)
    {
        p0.j = p1;
        return;
    }

    private void z(Exception p1)
    {
        p1.getClass();
        this.h = -1;
        this.q(this.n);
        return;
    }

    public int getCurrentPosition()
    {
        int v0_0 = this.f;
        try {
            if (v0_0 != 0) {
                int v1 = this.h;
                if ((v1 == 3) || (v1 == 4)) {
                    return v0_0.getCurrentPosition();
                } else {
                    if (v1 == 5) {
                        return this.getDuration();
                    }
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    public int getDuration()
    {
        return this.m;
    }

    public android.media.MediaPlayer getMediaPlayer()
    {
        return this.f;
    }

    public int getVideoHeight()
    {
        return this.k;
    }

    public int getVideoWidth()
    {
        return this.j;
    }

    protected void m()
    {
        try {
            this.l = ((float) ((android.media.AudioManager) this.getContext().getSystemService("audio")).getStreamVolume(3));
        } catch (UnsupportedOperationException) {
        }
        this.j = 0;
        this.k = 0;
        this.setSurfaceTextureListener(this);
        this.h = 0;
        this.i = 0;
        return;
    }

    public boolean n()
    {
        boolean v0_0 = this.f;
        try {
            if ((!v0_0) || (this.h != 3)) {
                return 0;
            } else {
                return v0_0.isPlaying();
            }
        } catch (Exception) {
            return 0;
        }
    }

    public boolean o()
    {
        if ((this.f == null) || (this.h != 2)) {
            return 0;
        } else {
            return 1;
        }
    }

    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture p1, int p2, int p3)
    {
        int v2_1;
        if (this.g != null) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        this.g = p1;
        if (v2_1 != 0) {
            this.u();
        }
        return;
    }

    public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture p1)
    {
        this.g = 0;
        this.v();
        return 1;
    }

    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture p1, int p2, int p3)
    {
        return;
    }

    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture p1)
    {
        return;
    }

    public void p(int p4, int p5)
    {
        int v5_1 = (p5 - p4);
        this.w(p4);
        if (!this.n()) {
            this.x();
        }
        if (this.s.hasMessages(1)) {
            this.s.removeMessages(1);
        }
        android.os.Handler v4_2 = this.s;
        v4_2.sendMessageDelayed(v4_2.obtainMessage(1, this.getCurrentPosition(), v5_1), ((long) v5_1));
        return;
    }

    public void q(android.net.Uri p6)
    {
        if ((p6 != null) && ((this.g != null) && (this.getContext() != null))) {
            this.n = p6;
            this.m = 0;
            android.media.MediaPlayer v2_0 = this.f;
            if (v2_0 != null) {
                v2_0.reset();
            } else {
                android.media.MediaPlayer v2_2 = new android.media.MediaPlayer();
                this.f = v2_2;
                v2_2.setOnPreparedListener(this.p);
                this.f.setOnCompletionListener(this.o);
                this.f.setOnErrorListener(this.r);
                this.f.setAudioStreamType(3);
                this.f.setOnSeekCompleteListener(this.q);
                this.f.setVolume(this.l, this.l);
                this.f.setSurface(new android.view.Surface(this.g));
            }
            this.f.setDataSource(this.getContext(), p6);
            this.f.prepareAsync();
            this.h = 1;
            android.media.MediaPlayer$OnErrorListener v6_1 = 0;
            if (v6_1 != null) {
                this.h = -1;
                android.media.MediaPlayer$OnErrorListener v6_4 = this.r;
                if (v6_4 != null) {
                    v6_4.onError(this.f, 1, 0);
                }
            }
        } else {
            if ((this.g == null) && (p6 != null)) {
                this.n = p6;
            }
        }
        return;
    }

    public void r()
    {
        this.i = 4;
        int v1_1 = this.f;
        if (v1_1 != 0) {
            int v2 = this.h;
            if ((v2 == 3) || (v2 == 4)) {
                try {
                    v1_1.pause();
                    this.h = 4;
                    Exception v0_1 = this.e;
                } catch (Exception v0_3) {
                    this.z(v0_3);
                } catch (Exception v0_2) {
                    this.z(v0_2);
                }
                if (v0_1 != null) {
                    v0_1.a(0);
                    return;
                }
            }
        }
        return;
    }

    public void s()
    {
        this.r();
        if (this.s.hasMessages(0)) {
            this.s.removeMessages(0);
        }
        if (this.s.hasMessages(1)) {
            this.s.removeMessages(1);
        }
        return;
    }

    public void setLooping(boolean p4)
    {
        android.media.MediaPlayer v0 = this.f;
        try {
            if (v0 != null) {
                int v1 = this.h;
                if ((v1 == 2) || ((v1 == 3) || ((v1 == 4) || (v1 == 5)))) {
                    v0.setLooping(p4);
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void setOnCompletionListener(android.media.MediaPlayer$OnCompletionListener p1)
    {
        this.a = p1;
        return;
    }

    public void setOnErrorListener(android.media.MediaPlayer$OnErrorListener p1)
    {
        this.c = p1;
        return;
    }

    public void setOnPlayStateListener(com.yunke.material.video.MyVideoView$f p1)
    {
        this.e = p1;
        return;
    }

    public void setOnPreparedListener(android.media.MediaPlayer$OnPreparedListener p1)
    {
        this.b = p1;
        return;
    }

    public void setOnSeekCompleteListener(android.media.MediaPlayer$OnSeekCompleteListener p1)
    {
        this.d = p1;
        return;
    }

    public void setVideoPath(String p2)
    {
        this.i = 2;
        this.q(android.net.Uri.parse(p2));
        return;
    }

    public void setVolume(float p4)
    {
        android.media.MediaPlayer v0 = this.f;
        try {
            if (v0 != null) {
                int v1 = this.h;
                if ((v1 == 2) || ((v1 == 3) || ((v1 == 4) || (v1 == 5)))) {
                    v0.setVolume(p4, p4);
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void t(int p5)
    {
        if (this.s.hasMessages(0)) {
            this.s.removeMessages(0);
        }
        this.s.sendEmptyMessageDelayed(0, ((long) p5));
        return;
    }

    public void u()
    {
        this.i = 2;
        this.q(this.n);
        return;
    }

    public void v()
    {
        this.i = 5;
        this.h = 5;
        int v0_1 = this.f;
        if (v0_1 != 0) {
            try {
                v0_1.release();
            } catch (Exception) {
            }
            this.f = 0;
        }
        return;
    }

    public void w(int p4)
    {
        android.media.MediaPlayer v0 = this.f;
        try {
            if (v0 != null) {
                int v1 = this.h;
                if ((v1 == 2) || ((v1 == 3) || ((v1 == 4) || (v1 == 5)))) {
                    if (p4 < 0) {
                        p4 = 0;
                    }
                    v0.seekTo(p4);
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void x()
    {
        this.i = 3;
        if (this.f != null) {
            int v1_4 = this.h;
            if ((v1_4 == 2) || ((v1_4 == 4) || ((v1_4 == 3) || (v1_4 == 5)))) {
                if (!this.n()) {
                    this.f.start();
                }
                this.h = 3;
                com.yunke.material.video.MyVideoView$f v0_1 = this.e;
                if (v0_1 != null) {
                    v0_1.a(1);
                    return;
                }
            }
        }
        return;
    }

    public void y()
    {
        this.i = 5;
        int v1_1 = this.f;
        if (v1_1 != 0) {
            int v2 = this.h;
            if ((v2 == 3) || (v2 == 4)) {
                try {
                    v1_1.stop();
                    this.h = 5;
                    Exception v0_1 = this.e;
                } catch (Exception v0_3) {
                    this.z(v0_3);
                } catch (Exception v0_2) {
                    this.z(v0_2);
                }
                if (v0_1 != null) {
                    v0_1.a(0);
                    return;
                }
            }
        }
        return;
    }
}
