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
import com.luxin.yichuang.pop.SaveTemplatePop;
import com.luxin.yichuang.ui.fragment.RecordWorksFragment;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.nicevideoplayer.NiceTextureView;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordSaveVideoActivity extends BaseActivity {
    public MediaPlayer g;
    public boolean h;
    public long i;
    public Timer j;
    public boolean k;
    public boolean l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;

    @BindView(R.id.ll_save)
    public LinearLayout llSave;
    public String m;
    public Runnable n;
    public NiceTextureView o;
    public SurfaceTexture p;
    public Surface q;
    public boolean r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;

    @BindView(R.id.tv_anew)
    public TextView tvAnew;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    @BindView(R.id.tv_play_or_stop)
    public TextView tvPlayOrStop;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (RecordSaveVideoActivity.this.k) {
                return;
            }
            if (RecordSaveVideoActivity.this.l) {
                RecordSaveVideoActivity.this.seekBarTime.setProgress(0);
                RecordSaveVideoActivity.this.l = false;
            } else {
                RecordSaveVideoActivity recordSaveVideoActivity = RecordSaveVideoActivity.this;
                recordSaveVideoActivity.seekBarTime.setProgress(recordSaveVideoActivity.g.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RecordSaveVideoActivity.this.g.isPlaying()) {
                RecordSaveVideoActivity.this.llBtn.setVisibility(8);
                RecordSaveVideoActivity.this.tvPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (RecordSaveVideoActivity.this.p != null) {
                if (RecordSaveVideoActivity.this.o.getSurfaceTexture() == null) {
                    RecordSaveVideoActivity.this.o.setSurfaceTexture(RecordSaveVideoActivity.this.p);
                }
            } else {
                RecordSaveVideoActivity.this.p = surfaceTexture;
                if (RecordSaveVideoActivity.this.q == null) {
                    RecordSaveVideoActivity.this.q = new Surface(RecordSaveVideoActivity.this.p);
                }
                RecordSaveVideoActivity.this.g.setSurface(RecordSaveVideoActivity.this.q);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return RecordSaveVideoActivity.this.p == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnPreparedListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            RecordSaveVideoActivity.this.i = r4.g.getDuration();
            RecordSaveVideoActivity recordSaveVideoActivity = RecordSaveVideoActivity.this;
            recordSaveVideoActivity.tvEndTime.setText(glide.w_.a.m.j.j(recordSaveVideoActivity.i));
            RecordSaveVideoActivity recordSaveVideoActivity2 = RecordSaveVideoActivity.this;
            recordSaveVideoActivity2.seekBarTime.setMax((int) recordSaveVideoActivity2.i);
            RecordSaveVideoActivity.this.h = true;
            RecordSaveVideoActivity.this.b0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MediaPlayer.OnCompletionListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (RecordSaveVideoActivity.this.j != null) {
                RecordSaveVideoActivity.this.j.cancel();
                RecordSaveVideoActivity.this.j = null;
            }
            RecordSaveVideoActivity.this.l = true;
            RecordSaveVideoActivity recordSaveVideoActivity = RecordSaveVideoActivity.this;
            recordSaveVideoActivity.e0(R.drawable.icon_record_stop, recordSaveVideoActivity.tvPlayOrStop);
            RecordSaveVideoActivity.this.f0();
            RecordSaveVideoActivity.this.seekBarTime.setProgress(0);
            RecordSaveVideoActivity.this.g.seekTo(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MediaPlayer.OnErrorListener {
        public f(RecordSaveVideoActivity recordSaveVideoActivity) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements MediaPlayer.OnSeekCompleteListener {
        public g() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            RecordSaveVideoActivity.this.k = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements MediaPlayer.OnVideoSizeChangedListener {
        public h() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            RecordSaveVideoActivity.this.o.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements SeekBar.OnSeekBarChangeListener {
        public i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                RecordSaveVideoActivity.this.tvInitTime.setText("00:00");
            } else {
                RecordSaveVideoActivity.this.tvInitTime.setText(glide.w_.a.m.j.j(RecordSaveVideoActivity.this.g.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            RecordSaveVideoActivity.this.k = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            RecordSaveVideoActivity.this.k = false;
            RecordSaveVideoActivity.this.g.seekTo(seekBar.getProgress());
            RecordSaveVideoActivity.this.tvInitTime.setText(glide.w_.a.m.j.j(r4.g.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public j() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            RecordSaveVideoActivity.this.d0(false);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            RecordSaveVideoActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.w_.a.i.b.a {
        public final /* synthetic */ SaveTemplatePop a;
        public final /* synthetic */ boolean b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            /* JADX WARN: Type inference failed for: r0v12, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordSaveVideoActivity] */
            /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordSaveVideoActivity] */
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str = glide.w_.a.m.e.p() + File.separator + this.a + ".mp4";
                File file = new File(str);
                if (RecordSaveVideoActivity.this.Y(file.getName())) {
                    if (!(RecordSaveVideoActivity.this.m.contains("作品") ? glide.w_.a.m.e.A(RecordSaveVideoActivity.this.m, str) : glide.w_.a.m.e.x(new File(RecordSaveVideoActivity.this.m), file))) {
                        RecordSaveVideoActivity.this.o();
                        glide.w_.a.m.b.f("保存失败");
                        return;
                    }
                    var r1 = RecordSaveVideoActivity.this;
                    r1.l();
                    glide.w_.a.m.e.B(r1, str);
                    glide.w_.a.m.b.f("保存成功");
                    k kVar = k.this;
                    if (kVar.b) {
                        RecordWorksFragment.l = str;
                    }
                    kVar.a.f();
                    glide.w_.a.m.e.e(RecordSaveVideoActivity.this.m);
                    RecordSaveVideoActivity.this.o();
                    var r0 = RecordSaveVideoActivity.this;
                    r0.l();
                    RecordWorksActivity.G(r0);
                    glide.w_.a.b.c.i().e(LmZbActivity.class);
                    RecordSaveVideoActivity.this.finish();
                }
            }
        }

        public k(SaveTemplatePop saveTemplatePop, boolean z) {
            this.a = saveTemplatePop;
            this.b = z;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String f0 = this.a.f0();
            if (TextUtils.isEmpty(f0)) {
                glide.w_.a.m.b.f("作品名不能为空");
                return;
            }
            RecordSaveVideoActivity.this.y(200);
            RecordSaveVideoActivity.this.t();
            RecordSaveVideoActivity.this.C("正在保存，请稍后...");
            new a(f0).start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void g0(Activity activity, String str, boolean z) {
        Intent intent = new Intent(activity, (Class<?>) RecordSaveVideoActivity.class);
        intent.putExtra("videoPath", str);
        intent.putExtra("isSave", z);
        activity.startActivityForResult(intent, 3);
    }

    public final boolean Y(String str) {
        File[] listFiles = new File(glide.w_.a.m.e.p()).listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file : listFiles) {
            if (file.getName().equals(str)) {
                o();
                glide.w_.a.m.b.f("该作品名已存在");
                return false;
            }
        }
        return true;
    }

    public void Z() {
        if (this.n == null) {
            this.n = new b();
        }
        m().removeCallbacks(this.n);
        m().postDelayed(this.n, 4000L);
    }

    public void a0() {
        if (this.g.isPlaying()) {
            this.g.pause();
        }
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        e0(R.drawable.icon_record_stop, this.tvPlayOrStop);
    }

    public void b0() {
        Z();
        if (this.g.isPlaying()) {
            a0();
            return;
        }
        if (this.h) {
            this.g.start();
            if (this.j == null) {
                this.j = new Timer();
            }
            this.j.schedule(new a(), 0L, 60L);
            e0(R.drawable.icon_record_play, this.tvPlayOrStop);
        }
    }

    public void c0() {
        if (this.r) {
            glide.w_.a.m.e.e(this.m);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(boolean z) {
        l();
        SaveTemplatePop saveTemplatePop = new SaveTemplatePop(this);
        String f2 = glide.w_.a.m.j.f(System.currentTimeMillis());
        saveTemplatePop.g0(25);
        saveTemplatePop.j0("保存作品");
        saveTemplatePop.i0(f2);
        saveTemplatePop.h0(new k(saveTemplatePop, z));
        saveTemplatePop.a0();
    }

    public final void e0(int i2, TextView textView) {
        Drawable drawable = textView.getContext().getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public void f0() {
        if (!this.g.isPlaying() && this.n != null) {
            m().removeCallbacks(this.n);
        }
        this.llBtn.setVisibility(0);
        this.tvPlayOrStop.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_record_save_video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.rl_surface, R.id.tv_back_5s, R.id.tv_play_or_stop, R.id.tv_speed_5s, R.id.tv_save, R.id.iv_finish, R.id.tv_anew, R.id.tv_share})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_finish /* 2131362479 */:
                if (!this.r) {
                    finish();
                    return;
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("您拍摄的作品还没保存哦，是否要保存呢？");
                tipPop.j0("不要了");
                tipPop.i0("保存作品");
                tipPop.p0(new j());
                tipPop.a0();
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.llBtn.getVisibility() == 8) {
                    this.llBtn.setVisibility(0);
                    this.tvPlayOrStop.setVisibility(0);
                } else {
                    this.llBtn.setVisibility(8);
                    this.tvPlayOrStop.setVisibility(8);
                }
                Z();
                return;
            case R.id.tv_anew /* 2131364331 */:
                finish();
                return;
            case R.id.tv_back_5s /* 2131364351 */:
                Z();
                this.k = true;
                this.g.seekTo(r6.getCurrentPosition() - 5000);
                this.seekBarTime.setProgress(this.g.getCurrentPosition() - 5000);
                return;
            case R.id.tv_play_or_stop /* 2131365184 */:
                Z();
                b0();
                return;
            case R.id.tv_save /* 2131365280 */:
                d0(false);
                return;
            case R.id.tv_share /* 2131365359 */:
                d0(true);
                return;
            case R.id.tv_speed_5s /* 2131365407 */:
                long currentTimeMillis = System.currentTimeMillis();
                Z();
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
        c0();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        if (this.g != null) {
            f0();
            a0();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        RecordWorksFragment.l = "";
        if (!this.r) {
            this.llSave.setVisibility(8);
            this.tvAnew.setVisibility(8);
        }
        this.g = new MediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.o = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new c());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.rlSurface.addView(this.o, layoutParams);
        if (TextUtils.isEmpty(this.m)) {
            return;
        }
        try {
            this.g.setDataSource(this.m);
            this.g.prepareAsync();
            this.g.setOnPreparedListener(new d());
            this.g.setOnCompletionListener(new e());
            this.g.setOnErrorListener(new f(this));
            this.g.setOnSeekCompleteListener(new g());
            this.g.setOnVideoSizeChangedListener(new h());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new i());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.m = intent.getStringExtra("videoPath");
        glide.w_.a.m.a.a("videoPath:" + this.m);
        this.r = intent.getBooleanExtra("isSave", false);
    }
}
