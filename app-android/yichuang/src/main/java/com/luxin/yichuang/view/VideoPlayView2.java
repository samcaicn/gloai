package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;
import com.six.nicevideoplayer.NiceTextureView2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayView2 extends RelativeLayout implements TextureView.SurfaceTextureListener {
    public IMediaPlayer a;
    public boolean b;

    @BindView(R.id.banner_preview)
    public MyImgVideoBannerView bannerPreview;
    public long c;
    public Timer d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f200f;
    public String g;
    public Runnable h;
    public m i;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;

    @BindView(R.id.iv_preview)
    public ImageView ivPreview;

    @BindView(R.id.iv_video_foreground)
    public ImageView ivVideoForeground;
    public NiceTextureView2 j;
    public SurfaceTexture k;
    public Surface l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;
    public l m;
    public n n;
    public boolean o;
    public o p;
    public boolean q;
    public boolean r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            VideoPlayView2 videoPlayView2 = VideoPlayView2.this;
            if (videoPlayView2.seekBarTime == null || videoPlayView2.e) {
                return;
            }
            if (VideoPlayView2.this.f200f) {
                VideoPlayView2.this.seekBarTime.setProgress(0);
                VideoPlayView2.this.f200f = false;
            } else if (VideoPlayView2.this.a != null) {
                VideoPlayView2 videoPlayView22 = VideoPlayView2.this;
                videoPlayView22.seekBarTime.setProgress((int) videoPlayView22.a.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlayView2.this.llBtn.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoPlayView2.this.B();
            VideoPlayView2.this.q();
            if (VideoPlayView2.this.p != null) {
                VideoPlayView2.this.p.onClick();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                VideoPlayView2.this.tvInitTime.setText("00:00");
            } else if (VideoPlayView2.this.a != null) {
                VideoPlayView2.this.tvInitTime.setText(glide.w_.a.m.j.j(VideoPlayView2.this.a.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoPlayView2.this.e = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            VideoPlayView2.this.e = false;
            glide.t_.a.f.b("seekBar.getProgress():" + seekBar.getProgress());
            if (VideoPlayView2.this.a != null) {
                VideoPlayView2.this.a.seekTo(seekBar.getProgress());
                VideoPlayView2 videoPlayView2 = VideoPlayView2.this;
                videoPlayView2.tvInitTime.setText(glide.w_.a.m.j.j(videoPlayView2.a.getCurrentPosition()));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnCompletionListener {
        public e() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.t_.a.f.d("onCompletion", new Object[0]);
            VideoPlayView2.this.y();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnErrorListener {
        public f(VideoPlayView2 videoPlayView2) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == -38 || i == Integer.MIN_VALUE || i2 == -38 || i2 == Integer.MIN_VALUE) {
                return true;
            }
            glide.w_.c.d.a("onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements IMediaPlayer.OnBufferingUpdateListener {
        public g(VideoPlayView2 videoPlayView2) {
        }

        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements IMediaPlayer.OnVideoSizeChangedListener {
        public h() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            glide.t_.a.f.b("onVideoSizeChanged:,width:" + i + ",height:" + i2);
            if (VideoPlayView2.this.o) {
                int height = VideoPlayView2.this.getHeight();
                float f2 = i / (i2 * 1.0f);
                if (f2 < 1.0f) {
                    VideoPlayView2.this.j.a((int) (height * f2), height);
                    return;
                } else {
                    int width = VideoPlayView2.this.getWidth();
                    VideoPlayView2.this.j.a(width, (int) (width / f2));
                    return;
                }
            }
            int x = glide.w_.a.m.c.x();
            int i5 = (int) (x * (i / (i2 * 1.0f)));
            glide.t_.a.f.b("onVideoSizeChanged:,videoWidth:" + i5 + ",screenHeight:" + x);
            VideoPlayView2.this.j.a(i5, x);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements IMediaPlayer.OnInfoListener {
        public i(VideoPlayView2 videoPlayView2) {
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.t_.a.f.b("onInfo_what:" + i);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends glide.g_.a.n.h.h<Drawable> {
        public j() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Drawable drawable, @Nullable glide.g_.a.n.i.b<? super Drawable> bVar) {
            VideoPlayView2.this.ivPreview.setImageDrawable(drawable);
            if (VideoPlayView2.this.m != null) {
                VideoPlayView2.this.m.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements IMediaPlayer.OnPreparedListener {
        public k() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            glide.t_.a.f.b("onPrepared_videoPath:" + VideoPlayView2.this.g);
            if (VideoPlayView2.this.q) {
                VideoPlayView2.this.B();
                VideoPlayView2.this.q();
            }
            VideoPlayView2.this.b = true;
            if (VideoPlayView2.this.a.isPlaying()) {
                VideoPlayView2.this.v();
            }
            VideoPlayView2 videoPlayView2 = VideoPlayView2.this;
            videoPlayView2.c = videoPlayView2.a.getDuration();
            VideoPlayView2 videoPlayView22 = VideoPlayView2.this;
            videoPlayView22.tvEndTime.setText(glide.w_.a.m.j.j(videoPlayView22.c));
            VideoPlayView2 videoPlayView23 = VideoPlayView2.this;
            videoPlayView23.seekBarTime.setMax((int) videoPlayView23.c);
            VideoPlayView2.this.w();
            if (VideoPlayView2.this.m != null) {
                VideoPlayView2.this.m.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface l {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface m {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface n {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface o {
        void onClick();
    }

    public VideoPlayView2(Context context) {
        this(context, null);
    }

    public VideoPlayView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoPlayView2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.q = true;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_video_play_layout2, (ViewGroup) this, true));
    }

    public final void A() {
        this.a.setAudioStreamType(3);
        this.a.setOnCompletionListener(new e());
        this.a.setLooping(true);
        this.a.setOnErrorListener(new f(this));
        this.a.setOnBufferingUpdateListener(new g(this));
        this.a.setOnVideoSizeChangedListener(new h());
        this.a.setOnInfoListener(new i(this));
    }

    public void B() {
        if (this.r || TextUtils.isEmpty(this.g)) {
            return;
        }
        if (!this.a.isPlaying()) {
            if (this.h != null) {
                getHandler().removeCallbacks(this.h);
            }
            this.llBtn.setVisibility(0);
        } else if (this.llBtn.getVisibility() == 8) {
            this.llBtn.setVisibility(0);
        } else if (this.llBtn.getVisibility() == 0 && this.p == null) {
            this.llBtn.setVisibility(8);
        }
    }

    public void C(boolean z) {
        this.bannerPreview.setVisibility(z ? 0 : 8);
    }

    public void D(String str) {
        if (!TextUtils.isEmpty(this.g) && !str.equals(this.g)) {
            y();
        }
        if (!this.b) {
            u(str);
            return;
        }
        w();
        l lVar = this.m;
        if (lVar != null) {
            lVar.a();
        }
    }

    public void E(MaterialHotListBean.HotListBean hotListBean, String str) {
        if (hotListBean.getForeList().size() <= 0) {
            this.bannerPreview.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (MaterialHotListBean.HotListBean.Foreground foreground : hotListBean.getForeList()) {
            String str2 = str + foreground.getForeUrl().substring(foreground.getForeUrl().lastIndexOf("/"));
            if (glide.w_.a.m.e.q(str2)) {
                arrayList.add(new glide.r_.a.q.u.a(str2, foreground.getName(), glide.w_.a.m.e.v(str2) ? 2 : 1, 3000L, System.currentTimeMillis(), -1L));
            }
            this.bannerPreview.getLayoutParams().height = (int) (glide.w_.a.m.c.y() * 0.625f);
            this.bannerPreview.k(false);
            this.bannerPreview.j();
            this.bannerPreview.setData(arrayList);
            this.bannerPreview.setVisibility(0);
        }
    }

    public ImageView getIvVideoForeground() {
        return this.ivVideoForeground;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        glide.t_.a.f.b("onAttachedToWindow");
        s();
        NiceTextureView2 niceTextureView2 = new NiceTextureView2(getContext());
        this.j = niceTextureView2;
        niceTextureView2.setSurfaceTextureListener(this);
        this.rlSurface.addView(this.j, new RelativeLayout.LayoutParams(-1, -1));
        this.seekBarTime.setOnSeekBarChangeListener(new d());
        n nVar = this.n;
        if (nVar != null) {
            nVar.a();
        }
    }

    @OnClick({R.id.iv_play_or_stop})
    public void onClick(View view) {
        if (view.getId() != 2131362650) {
            return;
        }
        w();
        m mVar = this.i;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        glide.t_.a.f.b("onDetachedFromWindow");
        x();
        if (this.h != null) {
            getHandler().removeCallbacks(this.h);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
        glide.t_.a.f.b("onSurfaceTextureAvailable");
        if (this.k != null) {
            if (this.j.getSurfaceTexture() == null) {
                this.j.setSurfaceTexture(this.k);
            }
        } else {
            this.k = surfaceTexture;
            if (this.l == null) {
                this.l = new Surface(this.k);
            }
            this.a.setSurface(this.l);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        return this.k == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    public void p(String str, String str2) {
        this.bannerPreview.getLayoutParams().height = (int) (glide.w_.a.m.c.y() * 0.625f);
        this.bannerPreview.k(false);
        this.bannerPreview.j();
        int i2 = glide.w_.a.m.e.v(str) ? 2 : 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new glide.r_.a.q.u.a(str, str2, i2, 3000L, System.currentTimeMillis(), -1L));
        this.bannerPreview.setData(arrayList);
        this.bannerPreview.setVisibility(0);
        B();
        q();
    }

    public void q() {
        if (this.r || TextUtils.isEmpty(this.g)) {
            return;
        }
        if (this.h == null) {
            this.h = new b();
        }
        getHandler().removeCallbacks(this.h);
        getHandler().postDelayed(this.h, 6000L);
    }

    public void r() {
        this.llBtn.setVisibility(8);
    }

    public final void s() {
        this.a = new AndroidMediaPlayer();
        A();
    }

    public void setAddBg(boolean z) {
        this.o = z;
        if (z) {
            ((RelativeLayout.LayoutParams) this.llBtn.getLayoutParams()).bottomMargin = 0;
            z();
        }
    }

    public void setCoverPath(String str) {
        glide.g_.a.b.u(getContext()).t(str).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).x0(new j());
    }

    public void setILoadCompleteCallback(l lVar) {
        this.m = lVar;
    }

    public void setIPlayOrStopCallBack(m mVar) {
        this.i = mVar;
    }

    public void setLlBtnBottomMargin(int i2) {
        ((RelativeLayout.LayoutParams) this.llBtn.getLayoutParams()).bottomMargin = i2;
    }

    public void setLlBtnHideOrShow(int i2) {
        LinearLayout linearLayout = this.llBtn;
        if (linearLayout != null) {
            linearLayout.setVisibility(i2);
        }
    }

    public void setNoAutoHide(boolean z) {
        this.r = z;
    }

    public void setOnMediaPlayerInitCallBack(n nVar) {
        this.n = nVar;
    }

    public void setOnRootViewClickListener(o oVar) {
        this.p = oVar;
    }

    public void setShowBottomView(boolean z) {
        this.q = z;
    }

    public void setVideoForegroundPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        glide.g_.a.b.u(getContext()).t(str).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.ivVideoForeground);
    }

    public boolean t() {
        return this.b;
    }

    public final void u(String str) {
        glide.t_.a.f.b("load:" + str);
        if (TextUtils.isEmpty(str) || this.a == null) {
            return;
        }
        setKeepScreenOn(true);
        if (new File(str).exists()) {
            this.g = str;
        } else {
            this.g = MyApp.r().j(str);
        }
        try {
            this.a.setDataSource(getContext(), Uri.parse(this.g));
            if (this.k != null) {
                if (this.l == null) {
                    this.l = new Surface(this.k);
                }
                this.a.setSurface(this.l);
            }
            this.a.prepareAsync();
            glide.w_.c.d.a("STATE_PREPARING");
        } catch (IOException e2) {
            e2.printStackTrace();
            glide.w_.c.d.b("打开播放器发生错误", e2);
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
            glide.w_.c.d.b("打开播放器发生错误", e3);
        }
        this.a.setOnPreparedListener(new k());
    }

    public void v() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.a.pause();
        }
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
    }

    public void w() {
        if (this.a.isPlaying()) {
            v();
            return;
        }
        if (this.b) {
            this.a.start();
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
            }
            Timer timer2 = new Timer();
            this.d = timer2;
            timer2.schedule(new a(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
            if (this.ivPreview.getVisibility() == 0) {
                this.ivPreview.setVisibility(8);
            }
        }
    }

    public void x() {
        this.b = false;
        SeekBar seekBar = this.seekBarTime;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.a.release();
            this.a = null;
        }
        Surface surface = this.l;
        if (surface != null) {
            surface.release();
            this.l = null;
        }
        SurfaceTexture surfaceTexture = this.k;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.k = null;
        }
    }

    public final void y() {
        setKeepScreenOn(false);
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        this.f200f = true;
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
        this.seekBarTime.setProgress(0);
        this.a.seekTo(0L);
        this.b = false;
        this.a.reset();
        A();
    }

    public final void z() {
        this.rlSurface.setOnClickListener(new c());
    }
}
