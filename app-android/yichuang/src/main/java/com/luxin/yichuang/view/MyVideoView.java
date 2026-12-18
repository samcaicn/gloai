package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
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
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.six.common.base.BaseActivity;
import com.six.nicevideoplayer.NiceTextureView;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyVideoView extends RelativeLayout {
    public IMediaPlayer a;
    public boolean b;
    public long c;
    public Timer d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f190f;
    public String g;
    public Runnable h;
    public NiceTextureView i;

    @BindView(R.id.iv_init_play)
    public ImageView ivInitPlay;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public SurfaceTexture j;
    public Surface k;
    public long l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;
    public boolean m;
    public j n;
    public boolean o;
    public boolean p;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.rl_video)
    public RelativeLayout rlVideo;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (MyVideoView.this.j != null) {
                if (MyVideoView.this.i.getSurfaceTexture() == null) {
                    MyVideoView.this.i.setSurfaceTexture(MyVideoView.this.j);
                }
            } else {
                MyVideoView.this.j = surfaceTexture;
                if (MyVideoView.this.k == null) {
                    MyVideoView.this.k = new Surface(MyVideoView.this.j);
                }
                MyVideoView.this.a.setSurface(MyVideoView.this.k);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return MyVideoView.this.j == null;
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
            MyVideoView myVideoView = MyVideoView.this;
            myVideoView.c = myVideoView.a.getDuration();
            if ((MyVideoView.this.c - MyVideoView.this.l) / 1000 < 30) {
                MyVideoView.this.l = 0L;
            }
            MyVideoView myVideoView2 = MyVideoView.this;
            myVideoView2.tvEndTime.setText(glide.w_.a.m.j.j(myVideoView2.c));
            MyVideoView myVideoView3 = MyVideoView.this;
            myVideoView3.seekBarTime.setMax((int) myVideoView3.c);
            MyVideoView.this.b = true;
            glide.w_.a.m.a.b("aaat", "onPrepared");
            BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
            if (baseActivity != null) {
                baseActivity.o();
            }
            MyVideoView.this.A();
            if (MyVideoView.this.l != 0) {
                MyVideoView.this.a.seekTo(MyVideoView.this.l);
                MyVideoView myVideoView4 = MyVideoView.this;
                myVideoView4.tvInitTime.setText(glide.w_.a.m.j.j(myVideoView4.l));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnCompletionListener {
        public c() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            MyVideoView.this.l = 0L;
            if (MyVideoView.this.d != null) {
                MyVideoView.this.d.cancel();
                MyVideoView.this.d = null;
            }
            MyVideoView.this.f190f = true;
            MyVideoView.this.ivPlayOrStop.setImageResource(R.drawable.icon_home_video_stop);
            MyVideoView.this.C();
            MyVideoView.this.seekBarTime.setProgress(0);
            MyVideoView.this.a.seekTo(0L);
            if (MyVideoView.this.n != null) {
                MyVideoView.this.n.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnErrorListener {
        public d(MyVideoView myVideoView) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnSeekCompleteListener {
        public e() {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            MyVideoView.this.e = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnVideoSizeChangedListener {
        public f() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            if (MyVideoView.this.p) {
                MyVideoView.this.i.d(i, i2);
            } else {
                MyVideoView.this.i.a(i, i2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements SeekBar.OnSeekBarChangeListener {
        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                MyVideoView.this.tvInitTime.setText("00:00");
                return;
            }
            if (MyVideoView.this.a == null) {
                return;
            }
            long currentPosition = (int) MyVideoView.this.a.getCurrentPosition();
            MyVideoView.this.tvInitTime.setText(glide.w_.a.m.j.j(currentPosition));
            if (MyVideoView.this.n != null) {
                MyVideoView.this.n.b(glide.w_.a.m.j.k(currentPosition));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            MyVideoView.this.e = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            MyVideoView.this.e = false;
            MyVideoView.this.a.seekTo(seekBar.getProgress());
            MyVideoView myVideoView = MyVideoView.this;
            myVideoView.tvInitTime.setText(glide.w_.a.m.j.j(myVideoView.a.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TimerTask {
        public h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MyVideoView.this.e) {
                return;
            }
            if (MyVideoView.this.f190f) {
                MyVideoView.this.seekBarTime.setProgress(0);
                MyVideoView.this.f190f = false;
            } else {
                MyVideoView myVideoView = MyVideoView.this;
                myVideoView.seekBarTime.setProgress((int) myVideoView.a.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MyVideoView.this.a.isPlaying()) {
                MyVideoView.this.llBtn.setVisibility(8);
                MyVideoView.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j {
        void a();

        void b(String str);
    }

    public MyVideoView(Context context) {
        this(context, null);
    }

    public MyVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyVideoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_my_video, (ViewGroup) this, true));
    }

    public void A() {
        if (this.a == null) {
            return;
        }
        t();
        if (this.a.isPlaying()) {
            y();
            return;
        }
        if (this.b) {
            this.a.start();
            if (this.d == null) {
                this.d = new Timer();
            }
            this.d.schedule(new h(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_home_video_play);
        }
    }

    public void B() {
        this.l = 0L;
        this.b = false;
        getHandler().removeCallbacks(this.h);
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
        this.rlSurface.removeAllViews();
    }

    public void C() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null && !iMediaPlayer.isPlaying() && this.h != null) {
            getHandler().removeCallbacks(this.h);
        }
        if (this.m) {
            return;
        }
        this.llBtn.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    public long getPlayTime() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            return this.c == 0 ? this.l : iMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public long getPlayTimeEnd() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer == null) {
            return 0L;
        }
        long currentPosition = this.c - iMediaPlayer.getCurrentPosition();
        if (currentPosition < 0) {
            return 0L;
        }
        return currentPosition;
    }

    public long getSavePlayTime() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            long j2 = this.c;
            if (j2 != 0 && (j2 - iMediaPlayer.getCurrentPosition()) / 1000 >= 30) {
                return this.a.getCurrentPosition();
            }
        }
        return 0L;
    }

    public String getVideoPath() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        glide.w_.a.m.a.b("aaxx", "onAttachedToWindow");
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        v();
    }

    @OnClick({R.id.rl_surface, R.id.iv_play_or_stop, R.id.iv_init_play})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362549) {
            if (TextUtils.isEmpty(this.g)) {
                return;
            }
            this.l = 0L;
            B();
            v();
            return;
        }
        if (id == 2131362650) {
            A();
            return;
        }
        if (id == 2131363891 && !this.m) {
            if (this.llBtn.getVisibility() == 8) {
                this.llBtn.setVisibility(0);
                this.ivPlayOrStop.setVisibility(0);
            } else {
                this.llBtn.setVisibility(8);
                this.ivPlayOrStop.setVisibility(8);
            }
            t();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        glide.w_.a.m.a.b("aaxx", "onDetachedFromWindow");
        B();
    }

    public void setLooping(boolean z) {
        this.o = z;
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer == null || !this.b) {
            return;
        }
        iMediaPlayer.setLooping(z);
    }

    public void setOnPlayTimeCallback(j jVar) {
        this.n = jVar;
    }

    public void setPlayTime(long j2) {
        this.l = j2;
    }

    public void setQp(boolean z) {
        this.p = z;
    }

    public void setVideoPath(String str) {
        this.g = str;
    }

    public void setVoiceNum(float f2) {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null) {
            iMediaPlayer.setVolume(f2, f2);
        }
    }

    public void t() {
        glide.w_.a.m.a.b("aaat", "hideBtn");
        if (this.h == null) {
            this.h = new i();
        }
        getHandler().removeCallbacks(this.h);
        getHandler().postDelayed(this.h, 4000L);
    }

    public boolean u() {
        return this.b;
    }

    public void v() {
        AndroidMediaPlayer androidMediaPlayer = new AndroidMediaPlayer();
        this.a = androidMediaPlayer;
        androidMediaPlayer.setVolume(1.0f, 1.0f);
        NiceTextureView niceTextureView = new NiceTextureView(getContext());
        this.i = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new a());
        this.rlSurface.addView(this.i, new LinearLayout.LayoutParams(-1, -1));
        try {
            String str = this.g;
            if (!glide.w_.a.m.e.q(str)) {
                str = MyApp.r().j(this.g);
            }
            this.a.setDataSource(str);
            this.a.prepareAsync();
            this.a.setOnPreparedListener(new b());
            this.a.setOnCompletionListener(new c());
            this.a.setLooping(this.o);
            this.a.setOnErrorListener(new d(this));
            this.a.setOnSeekCompleteListener(new e());
            this.a.setOnVideoSizeChangedListener(new f());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new g());
    }

    public void w() {
        this.m = true;
        this.llBtn.setVisibility(8);
        this.ivPlayOrStop.setVisibility(8);
    }

    public void x() {
        if (this.a != null) {
            C();
            y();
        }
    }

    public void y() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
            this.a.pause();
        }
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_home_video_stop);
        if (this.m) {
            return;
        }
        this.llBtn.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    public void z() {
        IMediaPlayer iMediaPlayer = this.a;
        if (iMediaPlayer == null || !this.b || iMediaPlayer.isPlaying()) {
            return;
        }
        this.a.start();
    }
}
