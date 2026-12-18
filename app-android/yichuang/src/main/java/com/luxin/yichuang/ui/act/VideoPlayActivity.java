package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.six.common.base.BaseActivity;
import com.six.nicevideoplayer.NiceTextureView;
import glide.w_.a.m.j;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoPlayActivity extends BaseActivity {
    public MediaPlayer g;
    public boolean h;
    public long i;
    public Timer j;
    public boolean k;
    public boolean l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;
    public String m;
    public Runnable n;
    public NiceTextureView o;
    public SurfaceTexture p;
    public Surface q;
    public long r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    @BindView(R.id.tv_play_or_stop)
    public TextView tvPlayOrStop;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (VideoPlayActivity.this.p == null) {
                VideoPlayActivity.this.p = surfaceTexture;
                if (VideoPlayActivity.this.q == null) {
                    VideoPlayActivity.this.q = new Surface(VideoPlayActivity.this.p);
                }
                VideoPlayActivity.this.g.setSurface(VideoPlayActivity.this.q);
                return;
            }
            if (VideoPlayActivity.this.o.getSurfaceTexture() == null) {
                VideoPlayActivity.this.o.setSurfaceTexture(VideoPlayActivity.this.p);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return VideoPlayActivity.this.p == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements MediaPlayer.OnPreparedListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            VideoPlayActivity.this.i = r4.g.getDuration();
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            videoPlayActivity.tvEndTime.setText(j.j(videoPlayActivity.i));
            VideoPlayActivity videoPlayActivity2 = VideoPlayActivity.this;
            videoPlayActivity2.seekBarTime.setMax((int) videoPlayActivity2.i);
            VideoPlayActivity.this.h = true;
            VideoPlayActivity.this.X();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (VideoPlayActivity.this.j != null) {
                VideoPlayActivity.this.j.cancel();
                VideoPlayActivity.this.j = null;
            }
            VideoPlayActivity.this.l = true;
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            videoPlayActivity.Z(R.drawable.icon_record_stop, videoPlayActivity.tvPlayOrStop);
            VideoPlayActivity.this.a0();
            VideoPlayActivity.this.seekBarTime.setProgress(0);
            VideoPlayActivity.this.g.seekTo(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnErrorListener {
        public d(VideoPlayActivity videoPlayActivity) {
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
            VideoPlayActivity.this.k = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MediaPlayer.OnVideoSizeChangedListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            VideoPlayActivity.this.o.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements SeekBar.OnSeekBarChangeListener {
        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                VideoPlayActivity.this.tvInitTime.setText("00:00");
            } else {
                VideoPlayActivity.this.tvInitTime.setText(j.j(VideoPlayActivity.this.g.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoPlayActivity.this.k = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            VideoPlayActivity.this.k = false;
            VideoPlayActivity.this.g.seekTo(seekBar.getProgress());
            VideoPlayActivity.this.tvInitTime.setText(j.j(r4.g.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TimerTask {
        public h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (VideoPlayActivity.this.k) {
                return;
            }
            if (VideoPlayActivity.this.l) {
                VideoPlayActivity.this.seekBarTime.setProgress(0);
                VideoPlayActivity.this.l = false;
            } else {
                VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                videoPlayActivity.seekBarTime.setProgress(videoPlayActivity.g.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoPlayActivity.this.g.isPlaying()) {
                VideoPlayActivity.this.llBtn.setVisibility(8);
                VideoPlayActivity.this.tvPlayOrStop.setVisibility(8);
            }
        }
    }

    public static void b0(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
        intent.putExtra("videoPath", str);
        activity.startActivityForResult(intent, 3);
    }

    public static void c0(Activity activity, String str, long j) {
        Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
        intent.putExtra("videoPath", str);
        intent.putExtra("currentPosition", j);
        activity.startActivityForResult(intent, 3);
    }

    public void V() {
        if (this.n == null) {
            this.n = new i();
        }
        m().removeCallbacks(this.n);
        m().postDelayed(this.n, 4000L);
    }

    public void W() {
        if (this.g.isPlaying()) {
            this.g.pause();
        }
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        Z(R.drawable.icon_record_stop, this.tvPlayOrStop);
    }

    public void X() {
        V();
        if (this.g.isPlaying()) {
            W();
            return;
        }
        if (this.h) {
            if (this.r != 0 && this.g != null) {
                glide.w_.a.m.a.d("aaat", "currentPosition:" + this.r);
                this.g.seekTo((int) this.r);
                glide.w_.a.m.a.d("aaat", "mediaPlayer.seekTo((int) currentPosition):");
                this.r = 0L;
            }
            this.g.start();
            if (this.j == null) {
                this.j = new Timer();
            }
            this.j.schedule(new h(), 0L, 60L);
            Z(R.drawable.icon_record_play, this.tvPlayOrStop);
        }
    }

    public void Y() {
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.g.release();
            this.g = null;
        }
        Surface surface = this.q;
        if (surface != null) {
            surface.release();
            this.q = null;
        }
        SurfaceTexture surfaceTexture = this.p;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.p = null;
        }
        this.rlSurface.removeAllViews();
    }

    public final void Z(int i2, TextView textView) {
        Drawable drawable = textView.getContext().getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public void a0() {
        if (!this.g.isPlaying() && this.n != null) {
            m().removeCallbacks(this.n);
        }
        this.llBtn.setVisibility(0);
        this.tvPlayOrStop.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_video_play;
    }

    @OnClick({R.id.rl_surface, R.id.tv_back_5s, R.id.tv_play_or_stop, R.id.tv_speed_5s, R.id.iv_finish})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_finish /* 2131362479 */:
                finish();
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.llBtn.getVisibility() == 8) {
                    this.llBtn.setVisibility(0);
                    this.tvPlayOrStop.setVisibility(0);
                } else {
                    this.llBtn.setVisibility(8);
                    this.tvPlayOrStop.setVisibility(8);
                }
                V();
                return;
            case R.id.tv_back_5s /* 2131364351 */:
                V();
                this.k = true;
                this.g.seekTo(r6.getCurrentPosition() - 5000);
                this.seekBarTime.setProgress(this.g.getCurrentPosition() - 5000);
                return;
            case R.id.tv_play_or_stop /* 2131365184 */:
                V();
                X();
                return;
            case R.id.tv_speed_5s /* 2131365407 */:
                long currentTimeMillis = System.currentTimeMillis();
                V();
                this.k = true;
                long currentPosition = this.g.getCurrentPosition() + 5000;
                glide.w_.a.m.a.c("seekToTime:" + currentPosition);
                int i2 = (int) currentPosition;
                this.g.seekTo(i2);
                this.seekBarTime.setProgress(i2);
                glide.t_.a.f.b("time:" + (System.currentTimeMillis() - currentTimeMillis));
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        Y();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        if (this.g != null) {
            a0();
            W();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.g = new MediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.o = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new a());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.rlSurface.addView(this.o, layoutParams);
        if (TextUtils.isEmpty(this.m)) {
            return;
        }
        try {
            String str = this.m;
            if (!new File(this.m).exists()) {
                str = MyApp.r().j(this.m);
            }
            this.g.setDataSource(str);
            this.g.prepareAsync();
            this.g.setOnPreparedListener(new b());
            this.g.setOnCompletionListener(new c());
            this.g.setOnErrorListener(new d(this));
            this.g.setOnSeekCompleteListener(new e());
            this.g.setOnVideoSizeChangedListener(new f());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new g());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.m = intent.getStringExtra("videoPath");
        this.r = intent.getLongExtra("currentPosition", 0L);
        glide.w_.a.m.a.a("videoPath:" + this.m);
        glide.w_.a.m.a.a("currentPosition:" + this.r);
    }
}
