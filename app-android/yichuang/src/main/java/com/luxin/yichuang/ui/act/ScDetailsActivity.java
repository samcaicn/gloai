package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LsShowBgAdapter2;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.PendantIsAddPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.ui.act.ScDetailsActivity;
import com.luxin.yichuang.view.XLinearLayoutManager;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.nicevideoplayer.NiceTextureView;
import glide.q_.b.i.b;
import glide.r_.a.d.s0;
import glide.r_.a.p.z;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import o.e0;
import o.g0;
import o.i0;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScDetailsActivity extends BaseActivity {
    public Timer A;
    public volatile long B;
    public String C;
    public int D;

    @BindView(R.id.card_view)
    public CardView cardView;
    public IMediaPlayer g;
    public boolean h;
    public Timer i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;

    @BindView(R.id.iv_mark)
    public ImageView ivVipMark;
    public boolean j;
    public boolean k;
    public NiceTextureView l;

    @BindView(R.id.ll_sc_fen_lei)
    public LinearLayout llScFenLei;

    @BindView(R.id.ll_seekBar)
    public LinearLayout llSeekBar;
    public SurfaceTexture m;
    public Surface n;
    public Runnable o;
    public String p;

    @BindView(2131363684)
    public ProgressBar progressBar;
    public long q;
    public int r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.rv_bg)
    public RecyclerView rvBg;
    public boolean s;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public String t;

    @BindView(R.id.tv_buy)
    public TextView tvBuy;

    @BindView(R.id.tv_buy_end_tip)
    public TextView tvBuyEndTip;

    @BindView(R.id.tv_sc_fen_lei)
    public TextView tvScFenLei;

    @BindView(R.id.tv_sc_vip_type)
    public TextView tvScVipType;

    @BindView(R.id.tv_tg_sc_ms)
    public TextView tvTgScMs;

    @BindView(R.id.tv_tg_sc_ms_type)
    public TextView tvTgScMsType;

    @BindView(R.id.tv_tg_sc_name)
    public TextView tvTgScName;

    @BindView(R.id.tv_tg_sc_size)
    public TextView tvTgScSize;

    @BindView(R.id.tv_tg_sc_time_size)
    public TextView tvTgScTimeSize;

    @BindView(R.id.tv_tg_sc_type)
    public TextView tvTgScType;

    @BindView(R.id.tv_time_size_text)
    public TextView tvTimeSizeText;

    @BindView(R.id.tv_video_time)
    public TextView tvVideoTime;
    public String u;
    public PendantBean.ListDTO v;
    public String w;
    public MaterialHotListBean.HotListBean x;
    public LiveThemeBean y;
    public boolean z = true;
    public int E = 0;
    public int F = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements IMediaPlayer.OnCompletionListener {
        public a() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.b("aaat", "onCompletion");
            ScDetailsActivity.this.F0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements b.InterfaceC0171b {
            public final /* synthetic */ glide.q_.b.i.b a;

            /* renamed from: com.luxin.yichuang.ui.act.ScDetailsActivity$a0$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0059a extends TimerTask {

                /* renamed from: com.luxin.yichuang.ui.act.ScDetailsActivity$a0$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class RunnableC0060a implements Runnable {

                    /* renamed from: com.luxin.yichuang.ui.act.ScDetailsActivity$a0$a$a$a$a, reason: collision with other inner class name */
                    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                    public class C0061a extends glide.g_.a.n.h.c<Drawable> {
                        public final /* synthetic */ String d;

                        public C0061a(String str) {
                            this.d = str;
                        }

                        public void f(@Nullable Drawable drawable) {
                        }

                        /* renamed from: h, reason: merged with bridge method [inline-methods] */
                        public void b(@NonNull Drawable drawable, @Nullable glide.g_.a.n.i.b<? super Drawable> bVar) {
                            if (TextUtils.equals((String) ScDetailsActivity.this.ivCover.getTag(R.id.iv_cover), this.d)) {
                                ScDetailsActivity.this.ivCover.setImageDrawable(drawable);
                                ScDetailsActivity.this.ivCover.setScaleType(ImageView.ScaleType.CENTER);
                                ScDetailsActivity.this.ivCover.setVisibility(0);
                            }
                        }
                    }

                    public RunnableC0060a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String p;
                        if (ScDetailsActivity.this.B == 0) {
                            p = a.this.a.p(0L);
                        } else {
                            long currentTimeMillis = (System.currentTimeMillis() * 1000) - ScDetailsActivity.this.B;
                            glide.q_.b.i.b bVar = a.this.a;
                            p = bVar.p(bVar.q() + currentTimeMillis);
                        }
                        ScDetailsActivity.this.B = System.currentTimeMillis() * 1000;
                        if (TextUtils.isEmpty(p) || TextUtils.equals(ScDetailsActivity.this.C, p)) {
                            ScDetailsActivity.j0(ScDetailsActivity.this);
                            if (ScDetailsActivity.this.D >= 10) {
                                ScDetailsActivity.this.B = 0L;
                                return;
                            }
                            return;
                        }
                        ScDetailsActivity.this.D = 0;
                        ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
                        if (scDetailsActivity.ivCover == null) {
                            return;
                        }
                        scDetailsActivity.C = p;
                        ScDetailsActivity.this.ivCover.setTag(R.id.iv_cover, p);
                        ScDetailsActivity scDetailsActivity2 = ScDetailsActivity.this;
                        scDetailsActivity2.l();
                        glide.g_.a.b.w(scDetailsActivity2).t(p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).g(glide.g_.a.j.k.h.b).i0(false).x0(new C0061a(p));
                    }
                }

                public C0059a() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ScDetailsActivity.this.m().post(new RunnableC0060a());
                }
            }

            public a(glide.q_.b.i.b bVar) {
                this.a = bVar;
            }

            @Override // glide.q_.b.i.b.InterfaceC0171b
            public void a(long j) {
                if (ScDetailsActivity.this.A != null) {
                    ScDetailsActivity.this.A.cancel();
                    ScDetailsActivity.this.A = null;
                }
                ScDetailsActivity.this.A = new Timer();
                ScDetailsActivity.this.A.schedule(new C0059a(), 0L, 50L);
            }
        }

        public a0() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            var r1 = ScDetailsActivity.this;
            r1.l();
            glide.q_.b.i.b bVar = new glide.q_.b.i.b(r1, ScDetailsActivity.this.t);
            bVar.w(true);
            bVar.t(new a(bVar));
            bVar.r();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnErrorListener {
        public b(ScDetailsActivity scDetailsActivity) {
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
    public class b0 implements TextureView.SurfaceTextureListener {
        public b0() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (ScDetailsActivity.this.m != null) {
                if (ScDetailsActivity.this.l.getSurfaceTexture() == null) {
                    ScDetailsActivity.this.l.setSurfaceTexture(ScDetailsActivity.this.m);
                }
            } else {
                ScDetailsActivity.this.m = surfaceTexture;
                if (ScDetailsActivity.this.n == null) {
                    ScDetailsActivity.this.n = new Surface(ScDetailsActivity.this.m);
                }
                ScDetailsActivity.this.g.setSurface(ScDetailsActivity.this.n);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return ScDetailsActivity.this.m == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnBufferingUpdateListener {
        public c(ScDetailsActivity scDetailsActivity) {
        }

        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 implements SeekBar.OnSeekBarChangeListener {
        public c0() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            ScDetailsActivity.this.j = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ScDetailsActivity.this.j = false;
            if (ScDetailsActivity.this.g != null) {
                ScDetailsActivity.this.g.seekTo(seekBar.getProgress());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnVideoSizeChangedListener {
        public d() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            glide.w_.a.m.a.a("aaat:width:" + i + ",height:" + i2);
            if (ScDetailsActivity.this.z) {
                ScDetailsActivity.this.l.d(i, i2);
            } else {
                ScDetailsActivity.this.l.b(i, i2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnInfoListener {
        public e(ScDetailsActivity scDetailsActivity) {
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.t_.a.f.b("onInfo_what:" + i);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnPreparedListener {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            ScDetailsActivity.this.h = true;
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            scDetailsActivity.q = scDetailsActivity.g.getDuration();
            ScDetailsActivity scDetailsActivity2 = ScDetailsActivity.this;
            scDetailsActivity2.seekBarTime.setMax((int) scDetailsActivity2.q);
            ScDetailsActivity scDetailsActivity3 = ScDetailsActivity.this;
            scDetailsActivity3.tvVideoTime.setText(glide.w_.a.m.j.m(scDetailsActivity3.q));
            if (this.a) {
                ScDetailsActivity.this.A0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScDetailsActivity.this.ivPlayOrStop.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TimerTask {
        public h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            if (scDetailsActivity.seekBarTime == null || scDetailsActivity.j) {
                return;
            }
            if (ScDetailsActivity.this.k) {
                ScDetailsActivity.this.seekBarTime.setProgress(0);
                ScDetailsActivity.this.k = false;
            } else if (ScDetailsActivity.this.g != null) {
                ScDetailsActivity scDetailsActivity2 = ScDetailsActivity.this;
                scDetailsActivity2.seekBarTime.setProgress((int) scDetailsActivity2.g.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements DownloadThemeScenePop.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            @RequiresApi(api = 24)
            public void run() {
                ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
                scDetailsActivity.Q0(this.a, this.b, scDetailsActivity.y);
            }
        }

        public i() {
        }

        @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
        public void a() {
        }

        @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
        public void b(String str, String str2) {
            new Thread(new a(str, str2)).start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public j(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            ScDetailsActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ScDetailsActivity.this.o();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            ScDetailsActivity.this.K0(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScDetailsActivity.this.tvBuy.setText("使用");
            ScDetailsActivity.this.s = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                glide.r_.a.n.g.s.i().H(this.a);
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                var r2 = ScDetailsActivity.this;
                r2.l();
                MaterialThemeActivity.U0(r2, m.this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
            @Override // java.lang.Runnable
            public void run() {
                q.a.a.c.c().l(new s0());
                var r0 = ScDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, m.this.a);
            }
        }

        public m(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (!z && !glide.w_.a.b.b.o()) {
                ScDetailsActivity.this.m().post(new b());
                return;
            }
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
            glide.r_.a.p.z.i(f2, new a(f2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ LiveThemeBean b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
            @Override // java.lang.Runnable
            public void run() {
                var r0 = ScDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, n.this.b);
            }
        }

        public n(TemplateEntity templateEntity, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            glide.r_.a.n.g.s.i().H(this.a);
            glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            ScDetailsActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ MaterialHotListBean.HotListBean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScDetailsActivity.this.o();
                if (new File(o.this.b).exists()) {
                    q.a.a.c.c().l(new s0());
                    o oVar = o.this;
                    ScDetailsActivity.this.J0(oVar.c);
                    o oVar2 = o.this;
                    ScDetailsActivity.this.G0(oVar2.c);
                }
            }
        }

        public o(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
            this.a = str;
            this.b = str2;
            this.c = hotListBean;
        }

        public void onComplete() {
            if (ScDetailsActivity.this.tvBuy == null) {
                return;
            }
            glide.w_.a.m.e.A(this.a, this.b);
            ScDetailsActivity.this.m().post(new a());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.t_.a.f.b("onFail:" + th);
            var r3 = ScDetailsActivity.this;
            r3.l();
            if (glide.r_.a.p.a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (ScDetailsActivity.this.tvBuy == null || eVar.c() <= 0) {
                return;
            }
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            scDetailsActivity.C("当前加载" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
        public final /* synthetic */ MaterialHotListBean.HotListBean a;
        public final /* synthetic */ BgBean b;

        public p(MaterialHotListBean.HotListBean hotListBean, BgBean bgBean) {
            this.a = hotListBean;
            this.b = bgBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            q.a.a.c.c().l(new s0());
            ScDetailsActivity.this.G0(this.a);
            ScDetailsActivity.this.J0(this.a);
            if (TextUtils.isEmpty(this.a.getBgBeanJson()) || this.b.getProductBeanList() == null || this.b.getProductBeanList().size() <= 0) {
                return;
            }
            for (BgBean.ProductBean productBean : this.b.getProductBeanList()) {
                if (glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                    DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                    downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                    downloadForegroundEntity.setService_id(productBean.getServiceId());
                    downloadForegroundEntity.setName(productBean.getName());
                    downloadForegroundEntity.setProductPath(productBean.getProductPath());
                    glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends glide.w_.a.f.h_.l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ MaterialHotListBean.HotListBean c;
        public final /* synthetic */ String e;

        public q(HashMap hashMap, String str, MaterialHotListBean.HotListBean hotListBean, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = hotListBean;
            this.e = str2;
        }

        public void onComplete() {
            ScDetailsActivity.this.E++;
            String str = "（" + ScDetailsActivity.this.E + "/" + ScDetailsActivity.this.F + "）";
            ScDetailsActivity.this.C("正在加载\n100%" + str);
            this.a.remove(this.b);
            if (this.a.size() > 0) {
                ScDetailsActivity.this.s0(this.c, this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue());
                return;
            }
            ScDetailsActivity.this.o();
            MaterialHotListBean.HotListBean hotListBean = this.c;
            if (hotListBean != null) {
                ScDetailsActivity.this.G0(hotListBean);
                ScDetailsActivity.this.J0(this.c);
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(this.c.getBgBeanJson(), BgBean.class);
                if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        if (glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                            DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                            downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                            downloadForegroundEntity.setService_id(productBean.getServiceId());
                            downloadForegroundEntity.setName(productBean.getName());
                            downloadForegroundEntity.setProductPath(productBean.getProductPath());
                            glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                        }
                    }
                }
            }
            q.a.a.c.c().l(new s0());
            glide.w_.a.m.b.f("场景下载成功!");
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.e);
            ScDetailsActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = ScDetailsActivity.this;
            r3.l();
            if (glide.r_.a.p.a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (eVar.c() <= 0) {
                return;
            }
            String str = "（" + (ScDetailsActivity.this.E + 1) + "/" + ScDetailsActivity.this.F + "）";
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            scDetailsActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends glide.w_.a.f.h_.l {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ PendantBean.ListDTO b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScDetailsActivity.this.progressBar.setProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (new File(ScDetailsActivity.this.t).exists()) {
                    r rVar = r.this;
                    if (rVar.a) {
                        ScDetailsActivity.this.H0(rVar.b);
                    }
                    ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
                    scDetailsActivity.L0(scDetailsActivity.v);
                }
            }
        }

        public r(boolean z, PendantBean.ListDTO listDTO) {
            this.a = z;
            this.b = listDTO;
        }

        public void onComplete() {
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            if (scDetailsActivity.tvBuy == null) {
                return;
            }
            glide.w_.a.m.e.A(scDetailsActivity.u, ScDetailsActivity.this.t);
            ScDetailsActivity.this.m().post(new b());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.t_.a.f.b("onFail:" + th);
            var r3 = ScDetailsActivity.this;
            r3.l();
            if (glide.r_.a.p.a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (ScDetailsActivity.this.tvBuy == null || eVar.c() <= 0) {
                return;
            }
            ScDetailsActivity.this.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements Comparator<PendantCustomEntity> {
        public s(ScDetailsActivity scDetailsActivity) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
            int pendantOrder = pendantCustomEntity.getPendantOrder();
            int pendantOrder2 = pendantCustomEntity2.getPendantOrder();
            if (pendantOrder > pendantOrder2) {
                return 1;
            }
            return pendantOrder == pendantOrder2 ? 0 : -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements View.OnClickListener {
        public t(ScDetailsActivity scDetailsActivity) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements View.OnClickListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScDetailsActivity] */
            @Override // glide.w_.a.g.d
            public void c() {
                var r0 = ScDetailsActivity.this;
                r0.l();
                LmZbActivity.q6(r0);
            }
        }

        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScDetailsActivity scDetailsActivity = ScDetailsActivity.this;
            scDetailsActivity.l();
            new glide.w_.a.g.c(scDetailsActivity).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;

        public v(XLinearLayoutManager xLinearLayoutManager) {
            this.a = xLinearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (this.a.findFirstVisibleItemPosition() < 0) {
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            ScDetailsActivity.this.o0(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w extends Thread {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ long a;

            public a(long j) {
                this.a = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScDetailsActivity.this.tvTgScTimeSize.setText(glide.w_.a.m.j.m(this.a));
            }
        }

        public w(String str) {
            this.a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    if (glide.w_.a.m.e.q(this.a)) {
                        mediaMetadataRetriever.setDataSource(this.a);
                    } else {
                        mediaMetadataRetriever.setDataSource(this.a, new HashMap());
                    }
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (extractMetadata != null) {
                        ScDetailsActivity.this.m().post(new a(Long.parseLong(extractMetadata)));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x extends Thread {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ long a;

            public a(long j) {
                this.a = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScDetailsActivity.this.tvTgScTimeSize.setText(glide.w_.a.m.j.m(this.a));
            }
        }

        public x(String str) {
            this.a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    if (glide.w_.a.m.e.q(this.a)) {
                        mediaMetadataRetriever.setDataSource(this.a);
                    } else {
                        mediaMetadataRetriever.setDataSource(this.a, new HashMap());
                    }
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (extractMetadata != null) {
                        ScDetailsActivity.this.m().post(new a(Long.parseLong(extractMetadata)));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements o.k {
        public final /* synthetic */ String a;
        public final /* synthetic */ e0 b;

        public y(String str, e0 e0Var) {
            this.a = str;
            this.b = e0Var;
        }

        public void a(o.j jVar, i0 i0Var) {
            if (!i0Var.O()) {
                i0Var.close();
                ScDetailsActivity.this.P0(this.a, this.b);
                return;
            }
            long L = i0Var.a().L();
            if (L > 0) {
                ScDetailsActivity.this.R0(L);
            } else {
                i0Var.close();
                ScDetailsActivity.this.P0(this.a, this.b);
            }
        }

        public void b(o.j jVar, IOException iOException) {
            ScDetailsActivity.this.P0(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements o.k {
        public z() {
        }

        public void a(o.j jVar, i0 i0Var) {
            if (i0Var.O()) {
                ScDetailsActivity.this.R0(i0Var.a().L());
            } else {
                ScDetailsActivity.this.R0(-1L);
            }
            i0Var.close();
        }

        public void b(o.j jVar, IOException iOException) {
            ScDetailsActivity.this.R0(-1L);
        }
    }

    public static void O0(Context context, int i2, String str) {
        Intent intent = new Intent(context, (Class<?>) ScDetailsActivity.class);
        intent.putExtra("curScType", i2);
        intent.putExtra("dataJson", str);
        context.startActivity(intent);
    }

    public static /* synthetic */ int j0(ScDetailsActivity scDetailsActivity) {
        int i2 = scDetailsActivity.D;
        scDetailsActivity.D = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void x0(long j2) {
        if (j2 > 0) {
            this.tvTgScSize.setText(glide.w_.a.m.e.a(j2));
        } else {
            this.tvTgScSize.setText("大小未知");
        }
    }

    public void A0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (!this.h) {
            y0(this.p, true);
            return;
        }
        iMediaPlayer.start();
        this.ivCover.setVisibility(8);
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_stop);
        u0();
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        Timer timer2 = new Timer();
        this.i = timer2;
        timer2.schedule(new h(), 0L, 60L);
    }

    public void B0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            z0();
        } else {
            A0();
        }
    }

    public final void C0() {
        new a0().start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void D0(MaterialHotListBean.HotListBean hotListBean) {
        StringBuilder sb = new StringBuilder();
        String str = glide.w_.a.b.a.f415f;
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("template_material");
        sb.append(str2);
        String sb2 = sb.toString();
        String str3 = str + str2 + "foreground" + str2;
        StringBuilder sb3 = new StringBuilder();
        l();
        sb3.append(getExternalFilesDir("pendant").getAbsolutePath());
        sb3.append(str2);
        String sb4 = sb3.toString();
        BgBean bgBean = (BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class);
        HashMap hashMap = new HashMap();
        hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
            for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                hashMap.put(productBean.getDownloadUrl(), str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                productBean.setProductPath(str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
            }
        }
        if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                hashMap.put(relevancePendantBean.getDownloadUrl(), sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                relevancePendantBean.setPendantBgPath(sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
            }
        }
        this.E = 0;
        this.F = hashMap.size();
        hotListBean.setBgBeanJson(glide.w_.a.m.f.a(bgBean));
        l();
        y(200);
        if (hashMap.size() > 0) {
            s0(hotListBean, hashMap, (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getValue());
            return;
        }
        this.E++;
        C("正在加载\n100%" + ("（" + this.E + "/" + this.F + "）"));
        o();
        m().post(new p(hotListBean, bgBean));
    }

    public void E0() {
        this.h = false;
        SeekBar seekBar = this.seekBarTime;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.g.release();
            this.g = null;
        }
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
            this.n = null;
        }
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.m = null;
        }
        Timer timer2 = this.A;
        if (timer2 != null) {
            timer2.cancel();
            this.A = null;
        }
    }

    public final void F0() {
        this.rlSurface.setKeepScreenOn(false);
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        this.seekBarTime.setProgress(0);
        this.g.seekTo(0L);
        this.h = false;
        this.g.reset();
        I0();
    }

    public final void G0(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void H0(PendantBean.ListDTO listDTO) {
        PendantCustomEntity pendantCustomEntity;
        PendantCustomEntity j2 = glide.r_.a.n.g.n.c().j(listDTO.getId());
        int i2 = 0;
        int i3 = 1;
        if (j2 == null) {
            j2 = new PendantCustomEntity();
            if (TextUtils.isEmpty(listDTO.getPendantJson())) {
                j2.setUserId(glide.w_.a.b.b.i());
                j2.setCreateTime(System.currentTimeMillis());
                j2.setServiceId(listDTO.getId());
                j2.setPendantId(listDTO.getId());
                j2.setPendantName(listDTO.getPendantName());
                j2.setPendantBgPath(this.t);
                long j3 = 1;
                if (glide.w_.a.m.e.v(this.t)) {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    try {
                        mediaPlayer.setDataSource(this.t);
                        mediaPlayer.prepare();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    long duration = mediaPlayer.getDuration();
                    j2.setIsVideo(true);
                    if (duration > 0) {
                        j3 = duration;
                    }
                    j2.setVideoTime(j3);
                    j2.setIsOpenVoice(true);
                } else {
                    j2.setVideoTime(1L);
                    j2.setIsVideo(false);
                    j2.setIsOpenVoice(false);
                }
                j2.setIsAutoPlay(true);
                j2.setPlayType(1);
                j2.setIsCustom(false);
                if (listDTO.getQpType() == 1) {
                    j2.setIsFullScreen(false);
                } else if (listDTO.getQpType() == 2) {
                    j2.setIsFullScreen(true);
                }
                if (listDTO.getQlType() == 1) {
                    j2.setIsPickGreen(true);
                    if (listDTO.getKlType() == 1) {
                        j2.setKtColorType(1);
                    }
                } else if (listDTO.getQlType() == 2) {
                    j2.setIsPickGreen(false);
                }
                j2.setThumbnailUrl(listDTO.getCoverUrl());
                j2.setCoverUrl(listDTO.getCoverUrl());
                pendantCustomEntity = j2;
            } else {
                pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(listDTO.getPendantJson(), PendantCustomEntity.class);
                pendantCustomEntity.setUserId(glide.w_.a.b.b.i());
                pendantCustomEntity.setCreateTime(System.currentTimeMillis());
                pendantCustomEntity.setPendantId((int) pendantCustomEntity.getServiceId());
                pendantCustomEntity.setPendantBgPath(this.t);
            }
            List<PendantCustomEntity> f2 = glide.r_.a.n.g.n.c().f();
            s sVar = new s(this);
            if (f2 != null) {
                Collections.sort(f2, sVar);
                f2.add(0, pendantCustomEntity);
                Iterator<PendantCustomEntity> it = f2.iterator();
                while (it.hasNext()) {
                    i2++;
                    it.next().setPendantOrder(i2);
                }
                glide.r_.a.n.g.n.c().e(f2);
            }
            glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(1);
            b0Var.c(pendantCustomEntity);
            q.a.a.c.c().l(b0Var);
        } else {
            l();
            String str = getExternalFilesDir("pendant").getAbsolutePath() + "/" + glide.w_.a.m.c.q(listDTO.getUrl());
            String pendantBgPath = j2.getPendantBgPath();
            glide.w_.a.m.a.a("stickSavePath:" + str);
            glide.w_.a.m.a.a("pendantBgPath:" + pendantBgPath);
            if (!pendantBgPath.equals(str)) {
                j2.setPendantBgPath(str);
                i2 = 1;
            }
            if (TextUtils.isEmpty(j2.getCoverUrl())) {
                j2.setCoverUrl(listDTO.getCoverUrl());
            } else {
                i3 = i2;
            }
            if (i3 != 0) {
                glide.r_.a.n.g.n.c().l(j2);
            }
            glide.r_.a.d.b0 b0Var2 = new glide.r_.a.d.b0(6);
            b0Var2.c(j2);
            q.a.a.c.c().l(b0Var2);
        }
        l();
        PendantIsAddPop pendantIsAddPop = new PendantIsAddPop(this);
        pendantIsAddPop.e0(new t(this));
        pendantIsAddPop.f0(new u());
        this.tvBuy.setText("使用");
        pendantIsAddPop.h0("去【我的挂件】查看");
        pendantIsAddPop.g0(j2);
        pendantIsAddPop.a0();
    }

    public final void I0() {
        this.g.setAudioStreamType(3);
        this.g.setOnCompletionListener(new a());
        this.g.setLooping(true);
        this.g.setOnErrorListener(new b(this));
        this.g.setOnBufferingUpdateListener(new c(this));
        this.g.setOnVideoSizeChangedListener(new d());
        this.g.setOnInfoListener(new e(this));
    }

    public void J0(MaterialHotListBean.HotListBean hotListBean) {
        this.x = hotListBean;
        int vip = hotListBean.getVip();
        boolean z2 = true;
        if (vip == 1) {
            this.ivVipMark.setImageResource(R.drawable.icon_vip_mark);
            this.tvScVipType.setText("SVIP会员素材");
        } else if (vip == 2) {
            this.ivVipMark.setImageResource(R.drawable.icon_ty_vip_tag);
            this.tvScVipType.setText("特邀会员素材");
        } else if (vip == 3) {
            this.ivVipMark.setImageResource(R.drawable.icon_th_vip_tag);
            this.tvScVipType.setText("特惠会员素材");
        } else if (vip == 4) {
            this.ivVipMark.setImageResource(R.drawable.icon_tg_vip_tag);
            this.tvScVipType.setText("特供会员素材");
        } else if (vip == 5) {
            this.ivVipMark.setImageResource(R.drawable.icon_yp_jp);
            this.tvScVipType.setText("金牌会员素材");
        } else if (vip == 6) {
            this.ivVipMark.setImageResource(R.drawable.icon_pt_vip_tag);
            this.tvScVipType.setText("普通VIP素材");
        } else {
            this.ivVipMark.setImageResource(R.drawable.icon_no_vip_mark);
            this.tvScVipType.setText("免费素材");
        }
        if (TextUtils.isEmpty(hotListBean.getTypeName())) {
            this.llScFenLei.setVisibility(8);
        } else {
            this.llScFenLei.setVisibility(0);
            this.tvScFenLei.setText(hotListBean.getTypeName());
        }
        this.tvTgScName.setText(hotListBean.getName());
        this.e.setTitle(hotListBean.getName());
        this.tvTgScType.setText("场景素材");
        this.s = glide.r_.a.n.g.f.b().d(hotListBean);
        String[] split = hotListBean.getVideoUrl().split("\\.");
        String str = hotListBean.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("template_material");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(this.p)) {
            this.ivCover.setVisibility(8);
            this.rlSurface.setVisibility(8);
            this.ivPlayOrStop.setVisibility(8);
            this.progressBar.setVisibility(8);
        }
        if (!TextUtils.isEmpty(hotListBean.getFileSize())) {
            this.tvTgScSize.setText(hotListBean.getFileSize());
        }
        if (!TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
            String str4 = str2 + str3 + "template_material" + str3;
            sb2 = str4 + glide.w_.a.m.c.q(((BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class)).getDownloadUrl());
        }
        if (TextUtils.isEmpty(hotListBean.getYulanVideo())) {
            z2 = false;
        } else {
            if (TextUtils.isEmpty(this.p)) {
                String yulanVideo = hotListBean.getYulanVideo();
                this.p = yulanVideo;
                if (glide.w_.a.m.e.v(yulanVideo)) {
                    v0();
                    this.ivPlayOrStop.setVisibility(0);
                } else {
                    l();
                    glide.g_.a.b.w(this).t(this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(this.ivCover);
                    this.ivCover.setVisibility(0);
                }
            }
            this.tvBuyEndTip.setText("当前是素材的预览效果");
        }
        if (!z2) {
            if (glide.w_.a.m.e.v(hotListBean.getVideoUrl())) {
                this.ivPlayOrStop.setVisibility(0);
            }
            this.tvBuyEndTip.setVisibility(8);
        }
        String videoUrl = glide.w_.a.m.e.v(hotListBean.getVideoUrl()) ? hotListBean.getVideoUrl() : "";
        if (glide.w_.a.m.e.r(sb2)) {
            this.tvBuy.setText("使用");
            if (glide.w_.a.m.e.v(sb2)) {
                videoUrl = sb2;
            }
            if (!z2) {
                if (glide.w_.a.m.e.v(sb2)) {
                    this.p = sb2;
                    v0();
                } else {
                    l();
                    glide.g_.a.b.w(this).t(sb2).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(this.ivCover);
                    this.ivCover.setVisibility(0);
                }
            }
        } else {
            this.tvBuy.setText("下载");
            if (!z2) {
                l();
                glide.g_.a.b.w(this).t(hotListBean.getPicUrl()).Z(2131232369).i(2131232369).A0(this.ivCover);
                this.ivCover.setVisibility(0);
            }
        }
        if (!TextUtils.isEmpty(videoUrl)) {
            new w(videoUrl).start();
        } else {
            this.tvTimeSizeText.setVisibility(8);
            this.tvTgScTimeSize.setVisibility(8);
        }
    }

    public void K0(LiveThemeBean liveThemeBean) {
        this.y = liveThemeBean;
        this.tvTgScName.setText(liveThemeBean.getName());
        this.e.setTitle(liveThemeBean.getName());
        this.tvTgScType.setText("场景组素材   共" + liveThemeBean.getList().size() + "个场景  ");
        boolean t2 = glide.r_.a.n.c.t(liveThemeBean);
        this.s = t2;
        if (t2) {
            this.tvBuy.setText("使用");
        }
        if (TextUtils.isEmpty(liveThemeBean.getTypeName())) {
            this.llScFenLei.setVisibility(8);
        } else {
            this.llScFenLei.setVisibility(0);
            this.tvScFenLei.setText(liveThemeBean.getTypeName());
        }
        this.ivCover.setVisibility(8);
        this.rlSurface.setVisibility(8);
        this.progressBar.setVisibility(8);
        if (TextUtils.isEmpty(liveThemeBean.getYulanVideo())) {
            this.tvBuyEndTip.setText("没有预览视频时，可左右滑动查看预览图");
            this.rvBg.setVisibility(0);
            this.cardView.setVisibility(8);
            XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(CommonApp.e(), 0, false);
            this.rvBg.setLayoutManager(xLinearLayoutManager);
            if (!TextUtils.isEmpty(liveThemeBean.getFileSize())) {
                this.tvTgScSize.setText(liveThemeBean.getFileSize());
                this.tvTimeSizeText.setVisibility(8);
                this.tvTgScTimeSize.setVisibility(8);
            }
            new PagerSnapHelper().attachToRecyclerView(this.rvBg);
            this.rvBg.addOnScrollListener(new v(xLinearLayoutManager));
            ArrayList arrayList = new ArrayList();
            Iterator<MaterialHotListBean.HotListBean> it = liveThemeBean.getList().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getPicUrl());
            }
            LsShowBgAdapter2 lsShowBgAdapter2 = new LsShowBgAdapter2(arrayList);
            lsShowBgAdapter2.b(liveThemeBean.getVip());
            this.rvBg.setAdapter(lsShowBgAdapter2);
        } else {
            this.rvBg.setVisibility(8);
            this.cardView.setVisibility(0);
            String yulanVideo = liveThemeBean.getYulanVideo();
            this.p = yulanVideo;
            if (glide.w_.a.m.e.v(yulanVideo)) {
                v0();
            } else {
                l();
                glide.g_.a.b.w(this).t(this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(this.ivCover);
                this.ivCover.setVisibility(0);
            }
            this.tvBuyEndTip.setText("当前是素材的预览效果");
        }
        int vip = liveThemeBean.getVip();
        if (vip == 1) {
            this.ivVipMark.setImageResource(R.drawable.icon_vip_mark);
            this.tvScVipType.setText("SVIP会员素材");
            return;
        }
        if (vip == 2) {
            this.ivVipMark.setImageResource(R.drawable.icon_ty_vip_tag);
            this.tvScVipType.setText("特邀会员素材");
            return;
        }
        if (vip == 3) {
            this.ivVipMark.setImageResource(R.drawable.icon_th_vip_tag);
            this.tvScVipType.setText("特惠会员素材");
            return;
        }
        if (vip == 4) {
            this.ivVipMark.setImageResource(R.drawable.icon_tg_vip_tag);
            this.tvScVipType.setText("特供会员素材");
        } else if (vip == 5) {
            this.ivVipMark.setImageResource(R.drawable.icon_yp_jp);
            this.tvScVipType.setText("金牌会员素材");
        } else if (vip == 6) {
            this.ivVipMark.setImageResource(R.drawable.icon_pt_vip_tag);
            this.tvScVipType.setText("普通VIP素材");
        } else {
            this.ivVipMark.setImageResource(R.drawable.icon_no_vip_mark);
            this.tvScVipType.setText("免费素材");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L0(PendantBean.ListDTO listDTO) {
        boolean z2;
        String str;
        this.v = listDTO;
        this.ivVipMark.setImageResource(R.drawable.icon_no_vip_mark);
        this.tvScVipType.setText("免费素材");
        if (this.v.getVip() == 1) {
            this.ivVipMark.setImageResource(R.drawable.icon_vip_mark);
            this.tvScVipType.setText("SVIP素材");
        }
        if (this.v.getVip() == 5) {
            this.ivVipMark.setImageResource(R.drawable.icon_yp_jp);
            this.tvScVipType.setText("金牌会员素材");
        }
        this.tvTgScName.setText(this.v.getPendantName());
        this.e.setTitle(this.v.getPendantName());
        l();
        String absolutePath = getExternalFilesDir("pendant").getAbsolutePath();
        String q2 = glide.w_.a.m.c.q(this.v.getUrl());
        String str2 = absolutePath + "/" + q2;
        this.t = str2;
        if (!glide.w_.a.m.e.r(str2) && q2.endsWith(".svga")) {
            absolutePath = getFilesDir().getAbsolutePath() + File.separator + "pendant";
            this.t = absolutePath + "/" + q2;
        }
        this.u = absolutePath + "/" + q2.split("\\.")[0] + ".temp";
        if (TextUtils.isEmpty(this.p)) {
            this.ivCover.setVisibility(8);
            this.rlSurface.setVisibility(8);
            this.ivPlayOrStop.setVisibility(8);
        }
        this.progressBar.setVisibility(8);
        if (TextUtils.isEmpty(this.v.getTypeName())) {
            this.llScFenLei.setVisibility(8);
        } else {
            this.llScFenLei.setVisibility(0);
            this.tvScFenLei.setText(this.v.getTypeName());
        }
        if (TextUtils.isEmpty(this.v.getYulanVideo())) {
            z2 = false;
        } else {
            if (TextUtils.isEmpty(this.p)) {
                String yulanVideo = this.v.getYulanVideo();
                this.p = yulanVideo;
                if (glide.w_.a.m.e.v(yulanVideo)) {
                    v0();
                    this.ivPlayOrStop.setVisibility(0);
                } else {
                    l();
                    glide.g_.a.b.w(this).t(this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(this.ivCover);
                    this.ivCover.setVisibility(0);
                }
            }
            this.tvBuyEndTip.setText("当前是素材的预览效果");
            z2 = true;
        }
        if (!z2) {
            if (glide.w_.a.m.e.v(this.v.getUrl()) || this.v.isSvga()) {
                this.ivPlayOrStop.setVisibility(0);
            }
            this.tvBuyEndTip.setVisibility(8);
        }
        this.tvTgScType.setText("图片挂件");
        if (glide.w_.a.m.e.v(this.v.getUrl())) {
            str = this.v.getUrl();
            this.tvTgScType.setText("视频挂件");
        } else {
            str = "";
        }
        if (this.v.isSvga()) {
            this.tvTgScType.setText("SVGA挂件");
        }
        if (glide.w_.a.m.e.r(this.t)) {
            if (glide.w_.a.m.e.v(this.t)) {
                this.p = this.t;
            }
            this.tvTgScSize.setText(glide.w_.a.m.e.a(new File(this.t).length()));
            if (this.v.isSvga()) {
                this.ivPlayOrStop.setVisibility(8);
            }
            this.s = true;
            if (glide.r_.a.n.g.n.c().j(this.v.getId()) != null) {
                this.tvBuy.setText("使用");
            }
            if (!z2) {
                if (glide.w_.a.m.e.v(this.t)) {
                    this.z = false;
                    this.p = this.t;
                    v0();
                } else if (this.v.isSvga()) {
                    C0();
                } else {
                    this.ivCover.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    l();
                    glide.g_.a.b.w(this).t(this.t).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).i(2131232369).A0(this.ivCover);
                    this.ivCover.setVisibility(0);
                }
            }
        } else {
            t0(this.v.getUrl());
            this.tvBuy.setText("加入我的挂件素材库");
            if (!z2) {
                this.ivCover.setScaleType(ImageView.ScaleType.FIT_CENTER);
                l();
                glide.g_.a.b.w(this).t(this.v.getCoverUrl()).Z(2131232369).i(2131232369).A0(this.ivCover);
                this.ivCover.setVisibility(0);
                if (!glide.w_.a.m.e.v(this.v.getUrl()) && !this.v.isSvga()) {
                    r0(this.u, this.v.getUrl(), this.v, false);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            new x(str).start();
        } else {
            this.tvTimeSizeText.setVisibility(8);
            this.tvTgScTimeSize.setVisibility(8);
        }
    }

    public void M0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (!iMediaPlayer.isPlaying()) {
            if (this.o != null) {
                m().removeCallbacks(this.o);
            }
            this.ivPlayOrStop.setVisibility(0);
        } else if (this.ivPlayOrStop.getVisibility() == 8) {
            this.ivPlayOrStop.setVisibility(0);
            u0();
        } else if (this.ivPlayOrStop.getVisibility() == 0) {
            this.ivPlayOrStop.setVisibility(8);
        }
    }

    public final void N0(MaterialHotListBean.HotListBean hotListBean) {
        boolean d2 = glide.r_.a.n.g.f.b().d(hotListBean);
        String str = hotListBean.getName() + "." + hotListBean.getVideoUrl().split("\\.")[r1.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("template_material");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        String str4 = str2 + str3 + "template_material" + str3 + hotListBean.getName() + ".temp";
        if (d2) {
            J0(hotListBean);
        } else if (TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
            q0(str4, sb2, hotListBean);
        } else {
            D0(hotListBean);
        }
    }

    public final void P0(String str, e0 e0Var) {
        g0.a aVar = new g0.a();
        aVar.k(str);
        aVar.c();
        e0Var.b(aVar.b()).U(new z());
    }

    public final void Q0(String str, String str2, LiveThemeBean liveThemeBean) {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(str)) {
            y(200);
            C("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new j(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.tvBuy == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                m().post(new l());
                if (glide.r_.a.n.g.t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    glide.r_.a.n.g.t.a().b(themeEntity);
                }
                if (glide.r_.a.n.g.s.i().e() >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new m(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                TemplateEntity f2 = new glide.r_.a.n.a().f(liveThemeBean, false);
                glide.r_.a.p.z.i(f2, new n(f2, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.tvBuy == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                o();
                glide.w_.a.m.e.e(str2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(final long j2) {
        runOnUiThread(new Runnable() { // from class: glide.r_.a.o.a.b
            @Override // java.lang.Runnable
            public final void run() {
                ScDetailsActivity.this.x0(j2);
            }
        });
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_details;
    }

    public final void o0(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.13999999f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        E0();
        if (this.o != null) {
            m().removeCallbacks(this.o);
        }
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        A0();
        super.onResume();
        glide.w_.a.m.a.b("aaat", "onResume");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        z0();
        super.onStop();
        glide.w_.a.m.a.b("aaat", "onStop");
    }

    @OnClick({R.id.rl_surface, R.id.iv_play_or_stop, R.id.tv_buy})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id != 2131362650) {
            if (id != 2131363891) {
                if (id != 2131364558) {
                    return;
                }
                p0();
                return;
            } else {
                if (this.ivCover.getVisibility() == 0) {
                    return;
                }
                M0();
                return;
            }
        }
        if (!TextUtils.isEmpty(this.p)) {
            B0();
            return;
        }
        int i2 = this.r;
        if (i2 == 1) {
            r0(this.u, this.v.getUrl(), this.v, false);
        } else if (i2 == 2) {
            N0(this.x);
        } else {
            p0();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p0() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ScDetailsActivity.p0():void");
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.progressBar.setVisibility(8);
        this.rvBg.setVisibility(8);
        int i2 = this.r;
        if (i2 == 1) {
            L0((PendantBean.ListDTO) glide.w_.a.m.f.c().fromJson(this.w, PendantBean.ListDTO.class));
            return;
        }
        if (i2 == 2) {
            J0((MaterialHotListBean.HotListBean) glide.w_.a.m.f.c().fromJson(this.w, MaterialHotListBean.HotListBean.class));
            return;
        }
        if (i2 == 3) {
            this.ivPlayOrStop.setVisibility(8);
            B();
            LiveThemeBean liveThemeBean = (LiveThemeBean) glide.w_.a.m.f.c().fromJson(this.w, LiveThemeBean.class);
            TdzZtRequest tdzZtRequest = new TdzZtRequest();
            tdzZtRequest.setId(liveThemeBean.getId());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).n0(tdzZtRequest).f(k()), new k());
        }
    }

    public final void q0(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(hotListBean.getVideoUrl(), new o(str, str2, hotListBean));
    }

    public final void r0(String str, String str2, PendantBean.ListDTO listDTO, boolean z2) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        this.ivPlayOrStop.setVisibility(8);
        this.progressBar.setProgress(0);
        this.progressBar.setVisibility(0);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new r(z2, listDTO));
    }

    public void s0(MaterialHotListBean.HotListBean hotListBean, HashMap<String, String> hashMap, String str, String str2) {
        File file = new File(str2);
        if (!file.exists() || file.length() <= 0) {
            glide.w_.a.m.c.e(str2);
            glide.w_.a.f.h_.m.j().s(file);
            glide.w_.a.f.h_.m.j().r(str, new q(hashMap, str, hotListBean, str2));
            return;
        }
        hashMap.remove(str);
        if (hashMap.size() > 0) {
            s0(hotListBean, hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue());
            return;
        }
        this.E++;
        C("正在加载\n100%" + ("（" + this.E + "/" + this.F + "）"));
        o();
        if (hotListBean != null) {
            G0(hotListBean);
            J0(hotListBean);
            BgBean bgBean = (BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class);
            if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                    if (glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                        DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                        downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                        downloadForegroundEntity.setService_id(productBean.getServiceId());
                        downloadForegroundEntity.setName(productBean.getName());
                        downloadForegroundEntity.setProductPath(productBean.getProductPath());
                        glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                    }
                }
            }
        }
        q.a.a.c.c().l(new s0());
        glide.w_.a.m.b.f("场景下载成功!");
    }

    public final void t0(String str) {
        e0.b bVar = new e0.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.e(10L, timeUnit);
        bVar.l(10L, timeUnit);
        e0 c2 = bVar.c();
        g0.a aVar = new g0.a();
        aVar.k(str);
        aVar.d();
        c2.b(aVar.b()).U(new y(str, c2));
    }

    public void u0() {
        if (this.o == null) {
            this.o = new g();
        }
        m().removeCallbacks(this.o);
        m().postDelayed(this.o, 2000L);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.r = intent.getIntExtra("curScType", 0);
        this.w = intent.getStringExtra("dataJson");
        intent.getStringExtra("fenLei");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0() {
        this.rlSurface.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
        this.g = new AndroidMediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.l = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new b0());
        this.rlSurface.addView(this.l, new RelativeLayout.LayoutParams(-1, -1));
        this.seekBarTime.setOnSeekBarChangeListener(new c0());
        y0(this.p, glide.w_.a.f.k_.e.c());
        I0();
    }

    public final void y0(String str, boolean z2) {
        if (TextUtils.isEmpty(str) || this.g == null) {
            return;
        }
        this.rlSurface.setKeepScreenOn(true);
        try {
            if (!glide.w_.a.m.e.q(str)) {
                str = MyApp.r().j(str);
            }
            this.g.setDataSource(str);
            if (this.m != null) {
                if (this.n == null) {
                    this.n = new Surface(this.m);
                }
                this.g.setSurface(this.n);
            }
            this.g.prepareAsync();
            glide.w_.c.d.a("STATE_PREPARING");
        } catch (IOException | IllegalStateException e2) {
            e2.printStackTrace();
            glide.w_.c.d.b("打开播放器发生错误", e2);
        }
        this.g.setOnPreparedListener(new f(z2));
    }

    public void z0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.g.pause();
        }
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        this.ivPlayOrStop.setVisibility(0);
    }
}
