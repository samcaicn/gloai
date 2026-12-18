package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.six.nicevideoplayer.NiceTextureView;
import java.io.IOException;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoView4 extends RelativeLayout {
    public IMediaPlayer a;
    public NiceTextureView b;
    public SurfaceTexture c;
    public Surface d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f202f;
    public g g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (VideoView4.this.c != null) {
                if (VideoView4.this.b.getSurfaceTexture() == null) {
                    VideoView4.this.b.setSurfaceTexture(VideoView4.this.c);
                }
            } else {
                VideoView4.this.c = surfaceTexture;
                if (VideoView4.this.d == null) {
                    VideoView4.this.d = new Surface(VideoView4.this.c);
                }
                VideoView4.this.a.setSurface(VideoView4.this.d);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return VideoView4.this.c == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnPreparedListener {
        public b() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            VideoView4.this.a.setVolume(VideoView4.this.e, VideoView4.this.e);
            VideoView4.this.a.start();
            VideoView4.this.f202f = true;
            if (VideoView4.this.g != null) {
                VideoView4.this.g.onPlay();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnCompletionListener {
        public c() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.c("onCompletion" + hashCode());
            VideoView4.this.a.seekTo(0L);
            if (VideoView4.this.g != null) {
                VideoView4.this.g.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnErrorListener {
        public d(VideoView4 videoView4) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnSeekCompleteListener {
        public e(VideoView4 videoView4) {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnVideoSizeChangedListener {
        public f() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            if (VideoView4.this.h) {
                VideoView4.this.b.a(i, i2);
            }
            if (VideoView4.this.i) {
                VideoView4.this.b.d(i, i2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a();

        void onPause();

        void onPlay();
    }

    public VideoView4(Context context) {
        this(context, null);
    }

    public VideoView4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoView4(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0.0f;
        this.j = true;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_video_layout4, (ViewGroup) this, true));
    }

    public long getCurrentPosition() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public String getVideoPath() {
        return this.k;
    }

    public void l() {
        IMediaPlayer iMediaPlayer;
        if (!this.f202f || (iMediaPlayer = this.a) == null) {
            return;
        }
        iMediaPlayer.pause();
        g gVar = this.g;
        if (gVar != null) {
            gVar.onPause();
        }
    }

    public void m() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.a.release();
            this.a = null;
        }
        Surface surface = this.d;
        if (surface != null) {
            surface.release();
            this.d = null;
        }
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.c = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public void n() {
        IMediaPlayer iMediaPlayer;
        if (!this.f202f || (iMediaPlayer = this.a) == null) {
            return;
        }
        iMediaPlayer.start();
        g gVar = this.g;
        if (gVar != null) {
            gVar.onPlay();
        }
    }

    public void o() {
        IMediaPlayer iMediaPlayer;
        if (!this.f202f || (iMediaPlayer = this.a) == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            l();
        } else {
            n();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    public void setLooping(boolean z) {
        this.j = z;
    }

    public void setOnPlayCallback(g gVar) {
        this.g = gVar;
    }

    public void setQp(boolean z) {
        this.i = z;
    }

    public void setSp(boolean z) {
        this.h = z;
    }

    public void setVideoPath(String str) {
        this.k = str;
        this.a = new AndroidMediaPlayer();
        NiceTextureView niceTextureView = new NiceTextureView(getContext());
        this.b = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new a());
        this.rlSurface.addView(this.b, new RelativeLayout.LayoutParams(-1, -1));
        try {
            if (!glide.w_.a.m.e.q(str)) {
                str = MyApp.r().j(str);
            }
            this.a.setDataSource(str);
            this.a.prepareAsync();
            this.a.setOnPreparedListener(new b());
            this.a.setOnCompletionListener(new c());
            this.a.setLooping(this.j);
            this.a.setOnErrorListener(new d(this));
            this.a.setOnSeekCompleteListener(new e(this));
            this.a.setOnVideoSizeChangedListener(new f());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void setVoiceNum(float f2) {
        this.e = f2;
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            iMediaPlayer.setVolume(f2, f2);
        }
    }
}
