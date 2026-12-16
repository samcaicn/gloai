package com.luxin.yichuang.view.imgvideobanner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.six.nicevideoplayer.NiceTextureView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyVideoView1 extends FrameLayout implements TextureView.SurfaceTextureListener {
    public LinearLayout a;
    public ImageView b;
    public MediaPlayer c;
    public String d;
    public NiceTextureView e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f232f;
    public Surface g;
    public g h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MyVideoView1.this.h != null) {
                MyVideoView1.this.h.onClick();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        @SuppressLint({"WrongConstant"})
        public void onClick(View view) {
            if (!MyVideoView1.this.c.isPlaying()) {
                MyVideoView1.this.c.start();
                MyVideoView1.this.b.setBackgroundResource(2131232039);
                MyVideoView1.this.b.setVisibility(8);
            } else {
                MyVideoView1.this.c.pause();
                MyVideoView1.this.b.setBackgroundResource(R.drawable.icon_video_pause);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements MediaPlayer.OnPreparedListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            MyVideoView1.this.c.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MediaPlayer.OnCompletionListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            f.w.a.m.a.a("onCompletion");
            MyVideoView1.this.b.setBackgroundResource(2131232039);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MediaPlayer.OnErrorListener {
        public e(MyVideoView1 myVideoView1) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MediaPlayer.OnVideoSizeChangedListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            MyVideoView1.this.e.b(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void onClick();
    }

    public MyVideoView1(@NonNull Context context) {
        this(context, null);
    }

    public void e(String str) {
        f.w.a.m.a.a("play_path:" + str);
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.setDataSource(str);
            this.c.prepareAsync();
            this.c.setOnPreparedListener(new c());
            this.c.setOnCompletionListener(new d());
            this.c.setOnErrorListener(new e(this));
            this.c.setOnVideoSizeChangedListener(new f());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void f() {
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.c.release();
            this.c = null;
        }
        Surface surface = this.g;
        if (surface != null) {
            surface.release();
            this.g = null;
        }
        SurfaceTexture surfaceTexture = this.f232f;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f232f = null;
        }
        this.a.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f.w.a.m.a.a("onAttachedToWindow");
        this.c = new MediaPlayer();
        NiceTextureView niceTextureView = new NiceTextureView(getContext());
        this.e = niceTextureView;
        niceTextureView.setSurfaceTextureListener(this);
        this.a.addView(this.e, new LinearLayout.LayoutParams(-1, -1));
        e(this.d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f.w.a.m.a.a("onDetachedFromWindow:");
        f();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        f.w.a.m.a.a("onSurfaceTextureAvailable");
        if (this.f232f == null) {
            this.f232f = surfaceTexture;
            if (this.g == null) {
                this.g = new Surface(this.f232f);
            }
            this.c.setSurface(this.g);
            return;
        }
        if (this.e.getSurfaceTexture() == null) {
            this.e.setSurfaceTexture(this.f232f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        return this.f232f == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    public void setListener(g gVar) {
        this.h = gVar;
    }

    public void setPath(String str) {
        this.d = str;
    }

    public MyVideoView1(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyVideoView1(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_my_vide_view1, this);
        this.a = (LinearLayout) inflate.findViewById(R.id.fl_root_view);
        this.b = (ImageView) inflate.findViewById(R.id.iv_video_switch);
        this.a.setOnClickListener(new a());
        this.b.setOnClickListener(new b());
    }
}
