package com.luxin.yichuang.view.imgvideobanner;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.nicevideoplayer.NiceTextureView;
import glide.r_.a.d.f0;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyVideoView extends FrameLayout implements TextureView.SurfaceTextureListener {
    public LinearLayout a;
    public MediaPlayer b;
    public String c;
    public e d;
    public NiceTextureView e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f231f;
    public Surface g;
    public ZbSettingConfig h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            MyVideoView.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            glide.w_.a.m.a.a("onCompletion");
            if (MyVideoView.this.d != null) {
                MyVideoView.this.d.a();
            }
            if (MyVideoView.this.b == null || MyVideoView.this.b.isPlaying()) {
                return;
            }
            MyVideoView.this.b.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnErrorListener {
        public c(MyVideoView myVideoView) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnVideoSizeChangedListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            MyVideoView.this.e.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a();
    }

    public MyVideoView(@NonNull Context context, @Nullable ZbSettingConfig zbSettingConfig) {
        this(context, (AttributeSet) null);
        this.h = zbSettingConfig;
    }

    public void e(String str) {
        glide.w_.a.m.a.a("play_path:" + str);
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.setDataSource(str);
            this.b.prepareAsync();
            this.b.setOnPreparedListener(new a());
            this.b.setOnCompletionListener(new b());
            this.b.setOnErrorListener(new c(this));
            this.b.setOnVideoSizeChangedListener(new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void f() {
        ZbSettingConfig zbSettingConfig = this.h;
        if (zbSettingConfig == null) {
            this.b.setVolume(0.0f, 0.0f);
            this.b.start();
            return;
        }
        if (!zbSettingConfig.isOpenProduct()) {
            this.b.setVolume(0.0f, 0.0f);
            this.b.pause();
        } else if (!this.h.isOpenProductVolume()) {
            this.b.setVolume(0.0f, 0.0f);
            this.b.start();
        } else {
            float productVolume = this.h.getProductVolume() / 100.0f;
            this.b.setVolume(productVolume, productVolume);
            this.b.start();
        }
    }

    public void g() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.b.release();
            this.b = null;
        }
        Surface surface = this.g;
        if (surface != null) {
            surface.release();
            this.g = null;
        }
        SurfaceTexture surfaceTexture = this.f231f;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f231f = null;
        }
        this.a.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        glide.w_.a.m.a.c("onAttachedToWindow");
        this.b = new MediaPlayer();
        NiceTextureView niceTextureView = new NiceTextureView(getContext());
        this.e = niceTextureView;
        niceTextureView.setSurfaceTextureListener(this);
        this.a.addView(this.e, new LinearLayout.LayoutParams(-1, -1));
        e(this.c);
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        glide.w_.a.m.a.c("onDetachedFromWindow:");
        g();
        q.a.a.c.c().r(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        glide.w_.a.m.a.a("onSurfaceTextureAvailable");
        if (this.f231f == null) {
            this.f231f = surfaceTexture;
            if (this.g == null) {
                this.g = new Surface(this.f231f);
            }
            this.b.setSurface(this.g);
            return;
        }
        if (this.e.getSurfaceTexture() == null) {
            this.e.setSurfaceTexture(this.f231f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        return this.f231f == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    @l(threadMode = ThreadMode.MAIN)
    public void prospectPlayStateEvent(f0 f0Var) {
        if (f0Var.a() != null) {
            this.h = f0Var.a();
        }
        if (this.b != null) {
            if (f0Var.c() == 0) {
                if (f0Var.d()) {
                    ZbSettingConfig zbSettingConfig = this.h;
                    if (zbSettingConfig != null) {
                        if (!zbSettingConfig.isOpenProduct()) {
                            this.b.setVolume(0.0f, 0.0f);
                            this.b.pause();
                            return;
                        } else if (!this.h.isOpenProductVolume()) {
                            this.b.setVolume(0.0f, 0.0f);
                        } else {
                            float productVolume = this.h.getProductVolume() / 100.0f;
                            this.b.setVolume(productVolume, productVolume);
                        }
                    }
                    this.b.start();
                } else {
                    this.b.pause();
                }
            }
            String b2 = f0Var.b();
            if (TextUtils.isEmpty(b2) || !TextUtils.equals(b2, this.c)) {
                return;
            }
            this.b.pause();
        }
    }

    public void setPath(String str) {
        this.c = str;
    }

    public void setPlayCompleteCallBack(e eVar) {
        this.d = eVar;
    }

    public MyVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.layout_my_vide_view, this).findViewById(R.id.fl_root_view);
    }
}
