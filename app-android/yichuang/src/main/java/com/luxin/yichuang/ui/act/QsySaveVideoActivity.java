package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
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
import com.luxin.yichuang.R;
import com.luxin.yichuang.pop.SaveTemplatePop;
import com.six.common.base.BaseActivity;
import com.six.nicevideoplayer.NiceTextureView;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QsySaveVideoActivity extends BaseActivity {
    public MediaPlayer g;
    public boolean h;
    public long i;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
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
    public k.a.q.b r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    @BindView(R.id.tv_save)
    public TextView tvSave;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (QsySaveVideoActivity.this.g.isPlaying()) {
                QsySaveVideoActivity.this.llBtn.setVisibility(8);
                QsySaveVideoActivity.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextureView.SurfaceTextureListener {
        public b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (QsySaveVideoActivity.this.p == null) {
                QsySaveVideoActivity.this.p = surfaceTexture;
                if (QsySaveVideoActivity.this.q == null) {
                    QsySaveVideoActivity.this.q = new Surface(QsySaveVideoActivity.this.p);
                }
                QsySaveVideoActivity.this.g.setSurface(QsySaveVideoActivity.this.q);
                return;
            }
            if (QsySaveVideoActivity.this.o.getSurfaceTexture() == null) {
                QsySaveVideoActivity.this.o.setSurfaceTexture(QsySaveVideoActivity.this.p);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return QsySaveVideoActivity.this.p == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnPreparedListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            QsySaveVideoActivity.this.o();
            QsySaveVideoActivity.this.i = r4.g.getDuration();
            QsySaveVideoActivity qsySaveVideoActivity = QsySaveVideoActivity.this;
            qsySaveVideoActivity.tvEndTime.setText(glide.w_.a.m.j.j(qsySaveVideoActivity.i));
            QsySaveVideoActivity qsySaveVideoActivity2 = QsySaveVideoActivity.this;
            qsySaveVideoActivity2.seekBarTime.setMax((int) qsySaveVideoActivity2.i);
            QsySaveVideoActivity.this.h = true;
            QsySaveVideoActivity.this.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnCompletionListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (QsySaveVideoActivity.this.j != null) {
                QsySaveVideoActivity.this.j.cancel();
                QsySaveVideoActivity.this.j = null;
            }
            QsySaveVideoActivity.this.l = true;
            QsySaveVideoActivity.this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
            QsySaveVideoActivity.this.c0();
            QsySaveVideoActivity.this.seekBarTime.setProgress(0);
            QsySaveVideoActivity.this.g.seekTo(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MediaPlayer.OnErrorListener {
        public e(QsySaveVideoActivity qsySaveVideoActivity) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MediaPlayer.OnSeekCompleteListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            QsySaveVideoActivity.this.k = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements MediaPlayer.OnVideoSizeChangedListener {
        public g() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            QsySaveVideoActivity.this.o.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements SeekBar.OnSeekBarChangeListener {
        public h() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                QsySaveVideoActivity.this.tvInitTime.setText("00:00");
            } else {
                QsySaveVideoActivity.this.tvInitTime.setText(glide.w_.a.m.j.j(QsySaveVideoActivity.this.g.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            QsySaveVideoActivity.this.k = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            QsySaveVideoActivity.this.k = false;
            QsySaveVideoActivity.this.g.seekTo(seekBar.getProgress());
            QsySaveVideoActivity.this.tvInitTime.setText(glide.w_.a.m.j.j(r4.g.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends glide.w_.a.g.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public final /* synthetic */ SaveTemplatePop a;

            /* renamed from: com.luxin.yichuang.ui.act.QsySaveVideoActivity$i$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0058a implements glide.w_.a.f.h_.g {
                public final /* synthetic */ String a;

                public C0058a(String str) {
                    this.a = str;
                }

                @Override // glide.w_.a.f.h_.g
                public void a() {
                }

                /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.QsySaveVideoActivity] */
                @Override // glide.w_.a.f.h_.g
                public void b() {
                    QsySaveVideoActivity.this.o();
                    glide.w_.a.m.b.f("保存成功");
                    var r0 = QsySaveVideoActivity.this;
                    r0.l();
                    glide.w_.a.m.e.B(r0, this.a);
                }

                @Override // glide.w_.a.f.h_.g
                public void onFail(String str) {
                    QsySaveVideoActivity.this.o();
                    glide.w_.a.m.b.f("保存失败");
                }

                @Override // glide.w_.a.f.h_.g
                public void onProgress(int i) {
                    QsySaveVideoActivity.this.C("正在保存，当前进度" + i + "%");
                }
            }

            public a(SaveTemplatePop saveTemplatePop) {
                this.a = saveTemplatePop;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                String f0 = this.a.f0();
                if (TextUtils.isEmpty(f0)) {
                    glide.w_.a.m.b.f("作品名不能为空");
                    return;
                }
                String str = glide.w_.a.m.e.m() + File.separator + f0 + ".mp4";
                File file = new File(str);
                if (QsySaveVideoActivity.this.X(file.getName())) {
                    this.a.f();
                    glide.w_.a.m.c.e(str);
                    QsySaveVideoActivity.this.y(200);
                    QsySaveVideoActivity.this.C("正在保存，当前进度0%");
                    C0058a c0058a = new C0058a(str);
                    glide.w_.a.f.h_.j.e().f(file);
                    glide.w_.a.f.h_.j.e().g(c0058a);
                    glide.w_.a.f.h_.d dVar = new glide.w_.a.f.h_.d(c0058a);
                    glide.w_.a.f.h_.j.e().d(QsySaveVideoActivity.this.m, dVar);
                    QsySaveVideoActivity.this.r = dVar.a();
                }
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public i() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.QsySaveVideoActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = QsySaveVideoActivity.this;
            r1.l();
            SaveTemplatePop saveTemplatePop = new SaveTemplatePop(r1);
            String f2 = glide.w_.a.m.j.f(System.currentTimeMillis());
            saveTemplatePop.g0(25);
            saveTemplatePop.j0("保存视频");
            saveTemplatePop.i0(f2);
            saveTemplatePop.h0(new a(saveTemplatePop));
            saveTemplatePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TimerTask {
        public j() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (QsySaveVideoActivity.this.k) {
                return;
            }
            if (QsySaveVideoActivity.this.l) {
                QsySaveVideoActivity.this.seekBarTime.setProgress(0);
                QsySaveVideoActivity.this.l = false;
            } else {
                QsySaveVideoActivity qsySaveVideoActivity = QsySaveVideoActivity.this;
                qsySaveVideoActivity.seekBarTime.setProgress(qsySaveVideoActivity.g.getCurrentPosition());
            }
        }
    }

    public static void d0(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) QsySaveVideoActivity.class);
        intent.putExtra("videoPath", str);
        context.startActivity(intent);
    }

    public final boolean X(String str) {
        File[] listFiles = new File(glide.w_.a.m.e.m()).listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file : listFiles) {
            if (file.getName().equals(str)) {
                glide.w_.a.m.b.f("该作品名已存在");
                return false;
            }
        }
        return true;
    }

    public void Y() {
        if (this.n == null) {
            this.n = new a();
        }
        m().removeCallbacks(this.n);
        m().postDelayed(this.n, 4000L);
    }

    public void Z() {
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

    public void a0() {
        Y();
        if (this.g.isPlaying()) {
            Z();
            return;
        }
        if (this.h) {
            this.g.start();
            if (this.j == null) {
                this.j = new Timer();
            }
            this.j.schedule(new j(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
        }
    }

    public void b0() {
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
        k.a.q.b bVar = this.r;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.r.dispose();
    }

    public void c0() {
        if (!this.g.isPlaying() && this.n != null) {
            m().removeCallbacks(this.n);
        }
        this.llBtn.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_qsy_save_video;
    }

    @OnClick({R.id.rl_surface, R.id.tv_back_5s, R.id.iv_play_or_stop, R.id.tv_speed_5s, R.id.tv_save, R.id.iv_finish})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_finish /* 2131362479 */:
                finish();
                return;
            case R.id.iv_play_or_stop /* 2131362650 */:
                Y();
                a0();
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.llBtn.getVisibility() == 8) {
                    this.llBtn.setVisibility(0);
                    this.ivPlayOrStop.setVisibility(0);
                } else {
                    this.llBtn.setVisibility(8);
                    this.ivPlayOrStop.setVisibility(8);
                }
                Y();
                return;
            case R.id.tv_back_5s /* 2131364351 */:
                Y();
                this.k = true;
                this.g.seekTo(r6.getCurrentPosition() - 5000);
                this.seekBarTime.setProgress(this.g.getCurrentPosition() - 5000);
                return;
            case R.id.tv_save /* 2131365280 */:
                l();
                new glide.w_.a.g.c(this).b(new i(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                return;
            case R.id.tv_speed_5s /* 2131365407 */:
                long currentTimeMillis = System.currentTimeMillis();
                Y();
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
        b0();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        if (this.g != null) {
            c0();
            Z();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        C("视频加载中");
        this.g = new MediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.o = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new b());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.rlSurface.addView(this.o, layoutParams);
        try {
            this.g.setDataSource(this.m);
            this.g.prepareAsync();
            this.g.setOnPreparedListener(new c());
            this.g.setOnCompletionListener(new d());
            this.g.setOnErrorListener(new e(this));
            this.g.setOnSeekCompleteListener(new f());
            this.g.setOnVideoSizeChangedListener(new g());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new h());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.m = intent.getStringExtra("videoPath");
        glide.w_.a.m.a.a("videoPath:" + this.m);
    }
}
