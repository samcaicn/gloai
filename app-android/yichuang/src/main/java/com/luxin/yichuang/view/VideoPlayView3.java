package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayView3 extends RelativeLayout implements SurfaceHolder.Callback {
    public MediaPlayer a;
    public boolean b;
    public String c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f201f;
    public Runnable g;
    public boolean h;
    public int i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public boolean j;
    public h k;
    public boolean l;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.surface_view)
    public SurfaceView surfaceView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements MediaPlayer.OnCompletionListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            f.w.a.m.a.c("onCompletion");
            VideoPlayView3.this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
            VideoPlayView3.this.r();
            VideoPlayView3.this.a.seekTo(0);
            VideoPlayView3.this.j = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements MediaPlayer.OnVideoSizeChangedListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            f.w.a.m.a.b("aaat", "changeVideoSize:width:" + i + ",height:" + i2);
            if (VideoPlayView3.this.k != null) {
                VideoPlayView3.this.k.b(i, i2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnErrorListener {
        public c(VideoPlayView3 videoPlayView3) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            f.w.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnSeekCompleteListener {
        public d(VideoPlayView3 videoPlayView3) {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MediaPlayer.OnPreparedListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            VideoPlayView3.this.b = true;
            if (VideoPlayView3.this.h) {
                VideoPlayView3.this.p();
            }
            if (!VideoPlayView3.this.l || VideoPlayView3.this.k == null) {
                return;
            }
            VideoPlayView3.this.k.a(VideoPlayView3.this.i, VideoPlayView3.this.j);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.w.a.m.a.b("aaac", "index:" + VideoPlayView3.this.i + ",ivCover.setVisibility(GONE)");
            ImageView imageView = VideoPlayView3.this.ivCover;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlayView3.this.ivPlayOrStop.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void a(int i, boolean z);

        void b(int i, int i2);
    }

    public VideoPlayView3(Context context) {
        this(context, null);
    }

    public void i() {
        float max;
        int videoWidth = this.a.getVideoWidth();
        int videoHeight = this.a.getVideoHeight();
        if (getResources().getConfiguration().orientation == 1) {
            max = Math.max(videoWidth / this.d, videoHeight / this.e);
        } else {
            max = Math.max(videoWidth / this.e, videoHeight / this.d);
        }
        int ceil = (int) Math.ceil(videoWidth / max);
        int ceil2 = (int) Math.ceil(videoHeight / max);
        this.surfaceView.getLayoutParams().width = ceil;
        this.surfaceView.getLayoutParams().height = ceil2;
        this.surfaceView.requestLayout();
    }

    public final void j() {
        getHandler().postDelayed(new f(), 200L);
    }

    public void k() {
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        if (this.g == null) {
            this.g = new g();
        }
        getHandler().removeCallbacks(this.g);
        getHandler().postDelayed(this.g, 2000L);
    }

    public final void l() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new a());
        this.a.setLooping(true);
        this.a.setOnVideoSizeChangedListener(new b());
        this.a.setOnErrorListener(new c(this));
        this.a.setOnSeekCompleteListener(new d(this));
    }

    public final void m(String str) {
        this.c = str;
        try {
            this.a.reset();
            this.a.setDataSource(MyApp.r().j(this.c));
            this.a.prepareAsync();
            this.a.setOnPreparedListener(new e());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void n() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isPlaying()) {
            this.a.pause();
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        this.j = false;
        if (this.b && this.a.getCurrentPosition() > 0) {
            f.w.a.m.a.b("aaac", "pause:" + this.i);
            f.w.a.m.a.b("aaac", "mediaPlayer.getCurrentPosition():" + this.a.getCurrentPosition());
            j();
            return;
        }
        this.ivCover.setVisibility(0);
    }

    public void o() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer == null) {
            return;
        }
        if (this.b) {
            mediaPlayer.start();
            this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_stop);
            this.j = true;
            f.w.a.m.a.b("aaac", "play" + this.i);
            j();
            return;
        }
        this.h = true;
        s(this.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        l();
        this.surfaceView.getHolder().addCallback(this);
    }

    @OnClick({R.id.rl_surface, R.id.iv_play_or_stop})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362650) {
            if (id != 2131363891) {
                return;
            }
            r();
            k();
            return;
        }
        this.l = true;
        k();
        p();
        h hVar = this.k;
        if (hVar != null) {
            hVar.a(this.i, this.j);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
        if (this.g != null) {
            getHandler().removeCallbacks(this.g);
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    public void p() {
        k();
        if (this.a.isPlaying()) {
            n();
            return;
        }
        if (this.b) {
            this.a.start();
            this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_stop);
            this.j = true;
            f.w.a.m.a.b("aaac", "playOrStop" + this.i);
            j();
            return;
        }
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        this.h = true;
        s(this.c);
    }

    public void q() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.a.release();
            this.a = null;
        }
    }

    public void r() {
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        if (this.a.isPlaying()) {
            if (this.ivPlayOrStop.getVisibility() == 8) {
                this.ivPlayOrStop.setVisibility(0);
                return;
            } else {
                if (this.ivPlayOrStop.getVisibility() == 0) {
                    this.ivPlayOrStop.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (this.g != null) {
            getHandler().removeCallbacks(this.g);
        }
        this.ivPlayOrStop.setVisibility(0);
    }

    public void s(String str) {
        if (this.b) {
            p();
        } else {
            m(str);
        }
    }

    public void setCoverPath(String str) {
        f.g.a.b.u(getContext()).t(str).Z(2131232369).A0(this.ivCover);
    }

    public void setIPlayOrStopCallBack(h hVar) {
        this.k = hVar;
    }

    public void setIndex(int i) {
        this.i = i;
    }

    public void setVideoPath(String str) {
        this.c = str;
        this.ivCover.setVisibility(0);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        if (this.a != null) {
            r();
            if (Build.VERSION.SDK_INT >= 26) {
                this.a.seekTo(this.f201f, 3);
            } else {
                this.a.seekTo(this.f201f);
            }
            this.a.setDisplay(surfaceHolder);
            if (this.d == 0 || this.e == 0) {
                if (getResources().getConfiguration().orientation == 1) {
                    this.d = this.surfaceView.getWidth();
                    this.e = this.surfaceView.getHeight();
                } else {
                    this.d = this.surfaceView.getHeight();
                    this.e = this.surfaceView.getWidth();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        this.f201f = this.a.getCurrentPosition();
        n();
    }

    public VideoPlayView3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoPlayView3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_video_play_layout3, (ViewGroup) this, true));
    }
}
