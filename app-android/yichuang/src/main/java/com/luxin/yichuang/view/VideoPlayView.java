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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.j;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayView extends RelativeLayout implements SurfaceHolder.Callback {
    public MediaPlayer a;
    public boolean b;
    public long c;
    public Timer d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f199f;
    public String g;
    public int h;
    public int i;

    @BindView(R.id.iv_chong_bo)
    public ImageView ivChongBo;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public int j;
    public Runnable k;
    public boolean l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;
    public i m;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.surface_view)
    public SurfaceView surfaceView;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                VideoPlayView.this.tvInitTime.setText("00:00");
            } else {
                VideoPlayView.this.tvInitTime.setText(j.j(VideoPlayView.this.a.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoPlayView.this.e = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            VideoPlayView.this.e = false;
            VideoPlayView.this.a.seekTo(seekBar.getProgress());
            VideoPlayView.this.tvInitTime.setText(j.j(r4.a.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (VideoPlayView.this.d != null) {
                VideoPlayView.this.d.cancel();
                VideoPlayView.this.d = null;
            }
            VideoPlayView.this.f199f = true;
            VideoPlayView.this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
            VideoPlayView.this.s();
            VideoPlayView.this.seekBarTime.setProgress(0);
            VideoPlayView.this.a.seekTo(0);
            VideoPlayView.this.b = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnVideoSizeChangedListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            VideoPlayView.this.l();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnErrorListener {
        public d(VideoPlayView videoPlayView) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MediaPlayer.OnSeekCompleteListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            VideoPlayView.this.e = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MediaPlayer.OnPreparedListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            VideoPlayView.this.b = true;
            VideoPlayView.this.c = r4.a.getDuration();
            VideoPlayView videoPlayView = VideoPlayView.this;
            videoPlayView.tvEndTime.setText(j.j(videoPlayView.c));
            VideoPlayView videoPlayView2 = VideoPlayView.this;
            videoPlayView2.seekBarTime.setMax((int) videoPlayView2.c);
            if (VideoPlayView.this.l) {
                VideoPlayView.this.q();
            }
            VideoPlayView.this.llBtn.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (VideoPlayView.this.e) {
                return;
            }
            if (VideoPlayView.this.f199f) {
                VideoPlayView.this.seekBarTime.setProgress(0);
                VideoPlayView.this.f199f = false;
            } else {
                VideoPlayView videoPlayView = VideoPlayView.this;
                videoPlayView.seekBarTime.setProgress(videoPlayView.a.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlayView.this.ivPlayOrStop.setVisibility(8);
            VideoPlayView.this.llBtn.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i {
        void a();
    }

    public VideoPlayView(Context context) {
        this(context, null);
    }

    public VideoPlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoPlayView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.l = true;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_video_play_layout, (ViewGroup) this, true));
    }

    public void l() {
        int videoWidth = this.a.getVideoWidth();
        int videoHeight = this.a.getVideoHeight();
        float max = getResources().getConfiguration().orientation == 1 ? Math.max(videoWidth / this.h, videoHeight / this.i) : Math.max(videoWidth / this.i, videoHeight / this.h);
        int ceil = (int) Math.ceil(videoWidth / max);
        int ceil2 = (int) Math.ceil(videoHeight / max);
        this.rlSurface.getLayoutParams().width = ceil;
        this.rlSurface.getLayoutParams().height = ceil2;
        this.rlSurface.requestLayout();
    }

    public void m() {
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        if (this.k == null) {
            this.k = new h();
        }
        getHandler().removeCallbacks(this.k);
        getHandler().postDelayed(this.k, 3000L);
    }

    public final void n() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new b());
        this.a.setLooping(true);
        this.a.setOnVideoSizeChangedListener(new c());
        this.a.setOnErrorListener(new d(this));
        this.a.setOnSeekCompleteListener(new e());
    }

    public final void o(String str) {
        MediaPlayer mediaPlayer;
        if (TextUtils.isEmpty(str) || (mediaPlayer = this.a) == null) {
            return;
        }
        this.g = str;
        try {
            mediaPlayer.reset();
            this.a.setDataSource(this.g);
            this.a.prepareAsync();
            this.a.setOnPreparedListener(new f());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        this.seekBarTime.setOnSeekBarChangeListener(new a());
        this.surfaceView.getHolder().addCallback(this);
    }

    @OnClick({R.id.rl_root_view, R.id.iv_play_or_stop, R.id.iv_chong_bo})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362399) {
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
            }
            this.b = false;
            r();
            n();
            o(this.g);
            return;
        }
        if (id != 2131362650) {
            if (id != 2131363886) {
                return;
            }
            s();
            m();
            return;
        }
        q();
        i iVar = this.m;
        if (iVar != null) {
            iVar.a();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r();
        if (this.k != null) {
            getHandler().removeCallbacks(this.k);
        }
    }

    public void p() {
        if (this.a.isPlaying()) {
            this.a.pause();
        }
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
    }

    public void q() {
        m();
        if (this.a.isPlaying()) {
            p();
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
            timer2.schedule(new g(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
        }
    }

    public void r() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.a.release();
            this.a = null;
        }
    }

    public void s() {
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        if (!this.a.isPlaying()) {
            if (this.k != null) {
                getHandler().removeCallbacks(this.k);
            }
            this.llBtn.setVisibility(0);
            this.ivPlayOrStop.setVisibility(0);
            return;
        }
        if (this.llBtn.getVisibility() == 8) {
            this.ivPlayOrStop.setVisibility(0);
            this.llBtn.setVisibility(0);
        } else if (this.llBtn.getVisibility() == 0) {
            this.ivPlayOrStop.setVisibility(8);
            this.llBtn.setVisibility(8);
        }
    }

    public void setAutoPlay(boolean z) {
        this.l = z;
    }

    public void setIPlayOrStopCallBack(i iVar) {
        this.m = iVar;
    }

    public void setUiSize() {
        this.ivChongBo.setVisibility(8);
        this.ivPlayOrStop.getLayoutParams().width = glide.w_.a.m.c.i(33.0f);
        this.ivPlayOrStop.getLayoutParams().height = glide.w_.a.m.c.i(33.0f);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        if (this.a != null) {
            s();
            if (Build.VERSION.SDK_INT >= 26) {
                this.a.seekTo(this.j, 3);
            } else {
                this.a.seekTo(this.j);
            }
            this.a.setDisplay(surfaceHolder);
            if (this.h == 0 || this.i == 0) {
                if (getResources().getConfiguration().orientation == 1) {
                    this.h = this.surfaceView.getWidth();
                    this.i = this.surfaceView.getHeight();
                } else {
                    this.h = this.surfaceView.getHeight();
                    this.i = this.surfaceView.getWidth();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        this.j = this.a.getCurrentPosition();
        glide.t_.a.f.b("currentPosition:" + this.j);
        p();
    }

    public void t(String str) {
        if (this.b) {
            q();
        } else {
            o(str);
        }
    }
}
