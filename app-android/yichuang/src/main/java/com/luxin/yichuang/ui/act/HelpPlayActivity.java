package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.load.DecodeFormat;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.common.view.MyScrollView;
import com.six.nicevideoplayer.NiceTextureView;
import glide.w_.a.m.j;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HelpPlayActivity extends BaseActivity {

    @BindView(2131361984)
    public TextView clarity;

    @BindView(2131362315)
    public ImageView fullScreen;
    public IMediaPlayer g;
    public boolean h;
    public long i;

    @BindView(R.id.iv_help_img)
    public ImageView ivHelpImg;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public Timer j;
    public boolean k;
    public boolean l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;
    public String m;
    public Runnable n;
    public String o;
    public boolean p;
    public NiceTextureView q;
    public SurfaceTexture r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.rl_video)
    public RelativeLayout rlVideo;
    public Surface s;

    @BindView(R.id.myScrollView_help_img)
    public MyScrollView scrollView;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public String t;

    @BindView(R.id.tv_btn_second_level_share_award_detail)
    public TextView tvBtnSecondLevelShareAwardDetail;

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
            if (HelpPlayActivity.this.r != null) {
                if (HelpPlayActivity.this.q.getSurfaceTexture() == null) {
                    HelpPlayActivity.this.q.setSurfaceTexture(HelpPlayActivity.this.r);
                }
            } else {
                HelpPlayActivity.this.r = surfaceTexture;
                if (HelpPlayActivity.this.s == null) {
                    HelpPlayActivity.this.s = new Surface(HelpPlayActivity.this.r);
                }
                HelpPlayActivity.this.g.setSurface(HelpPlayActivity.this.s);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return HelpPlayActivity.this.r == null;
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
            HelpPlayActivity helpPlayActivity = HelpPlayActivity.this;
            helpPlayActivity.i = helpPlayActivity.g.getDuration();
            HelpPlayActivity helpPlayActivity2 = HelpPlayActivity.this;
            helpPlayActivity2.tvEndTime.setText(j.j(helpPlayActivity2.i));
            HelpPlayActivity helpPlayActivity3 = HelpPlayActivity.this;
            helpPlayActivity3.seekBarTime.setMax((int) helpPlayActivity3.i);
            HelpPlayActivity.this.h = true;
            HelpPlayActivity.this.X();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnCompletionListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                HelpPlayActivity.this.setResult(-1, new Intent());
                HelpPlayActivity.this.finish();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                HelpPlayActivity.this.X();
            }
        }

        public c() {
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HelpPlayActivity] */
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (HelpPlayActivity.this.j != null) {
                HelpPlayActivity.this.j.cancel();
                HelpPlayActivity.this.j = null;
            }
            HelpPlayActivity.this.l = true;
            HelpPlayActivity.this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
            HelpPlayActivity.this.Z();
            HelpPlayActivity.this.seekBarTime.setProgress(0);
            HelpPlayActivity.this.g.seekTo(0L);
            if (HelpPlayActivity.this.p) {
                var r0 = HelpPlayActivity.this;
                r0.l();
                TipPop tipPop = new TipPop(r0);
                tipPop.q0("温馨提示");
                tipPop.l0("学习完毕！这节课的知识点您都学会了吗？");
                tipPop.i0("完全学会了！");
                tipPop.j0("再学一次");
                tipPop.p0(new a());
                tipPop.a0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnErrorListener {
        public d(HelpPlayActivity helpPlayActivity) {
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
            HelpPlayActivity.this.k = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnVideoSizeChangedListener {
        public f() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            HelpPlayActivity.this.q.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements SeekBar.OnSeekBarChangeListener {
        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                HelpPlayActivity.this.tvInitTime.setText("00:00");
            } else {
                HelpPlayActivity.this.tvInitTime.setText(j.j((int) HelpPlayActivity.this.g.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            HelpPlayActivity.this.k = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            HelpPlayActivity.this.k = false;
            HelpPlayActivity.this.g.seekTo(seekBar.getProgress());
            HelpPlayActivity helpPlayActivity = HelpPlayActivity.this;
            helpPlayActivity.tvInitTime.setText(j.j(helpPlayActivity.g.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TimerTask {
        public h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (HelpPlayActivity.this.k) {
                return;
            }
            if (HelpPlayActivity.this.l) {
                HelpPlayActivity.this.seekBarTime.setProgress(0);
                HelpPlayActivity.this.l = false;
            } else {
                HelpPlayActivity helpPlayActivity = HelpPlayActivity.this;
                helpPlayActivity.seekBarTime.setProgress((int) helpPlayActivity.g.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HelpPlayActivity.this.g.isPlaying()) {
                HelpPlayActivity.this.llBtn.setVisibility(8);
                HelpPlayActivity.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    public static void a0(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) HelpPlayActivity.class);
        intent.putExtra("videoPath", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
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
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
    }

    public void X() {
        V();
        if (this.g.isPlaying()) {
            W();
            return;
        }
        if (this.h) {
            this.g.start();
            if (this.j == null) {
                this.j = new Timer();
            }
            this.j.schedule(new h(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
        }
    }

    public void Y() {
        m().removeCallbacks(this.n);
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.g.release();
            this.g = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        SurfaceTexture surfaceTexture = this.r;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.r = null;
        }
        this.rlSurface.removeAllViews();
    }

    public void Z() {
        if (!this.g.isPlaying() && this.n != null) {
            m().removeCallbacks(this.n);
        }
        this.llBtn.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_help_play;
    }

    @OnClick({R.id.rl_surface, R.id.iv_play_or_stop, R.id.tv_btn_second_level_share_award_detail})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362650) {
            X();
            return;
        }
        if (id != 2131363891) {
            return;
        }
        if (this.llBtn.getVisibility() == 8) {
            this.llBtn.setVisibility(0);
            this.ivPlayOrStop.setVisibility(0);
        } else {
            this.llBtn.setVisibility(8);
            this.ivPlayOrStop.setVisibility(8);
        }
        V();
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
            Z();
            W();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle(this.o);
        glide.w_.a.m.a.a("videoPath:" + this.m);
        z();
        if (!TextUtils.isEmpty(this.t)) {
            if (this.t.equals("点击查看分成详情")) {
                this.tvBtnSecondLevelShareAwardDetail.setVisibility(0);
            } else {
                this.tvBtnSecondLevelShareAwardDetail.setVisibility(8);
            }
        }
        if (!glide.w_.a.m.e.v(this.m)) {
            this.rlVideo.setVisibility(8);
            this.scrollView.setVisibility(0);
            l();
            glide.g_.a.b.w(this).t(this.m).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).A0(this.ivHelpImg);
            return;
        }
        this.rlVideo.setVisibility(0);
        this.scrollView.setVisibility(8);
        this.g = new AndroidMediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.q = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new a());
        this.rlSurface.addView(this.q, new LinearLayout.LayoutParams(-1, -1));
        try {
            String str = this.m;
            if (!glide.w_.a.m.e.q(str)) {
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
        this.o = intent.getStringExtra("title");
        this.t = intent.getStringExtra("rightTitleText");
        this.p = intent.getBooleanExtra("isTraining", false);
    }
}
