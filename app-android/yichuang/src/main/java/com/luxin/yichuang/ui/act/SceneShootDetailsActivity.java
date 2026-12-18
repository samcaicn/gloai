package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.PtkListBean;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.pop.CopyLinkPop;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.nicevideoplayer.NiceTextureView;
import glide.r_.a.d.k0;
import glide.r_.a.d.s0;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneShootDetailsActivity extends BaseActivity implements TextureView.SurfaceTextureListener {

    @BindView(R.id.card_view)
    public CardView cardView;
    public PtkListBean g;
    public IMediaPlayer h;
    public boolean i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_cover2)
    public ImageView ivCover2;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;

    @BindView(R.id.iv_vip_mark)
    public ImageView ivVipMark;
    public Timer j;
    public boolean k;
    public boolean l;
    public NiceTextureView m;
    public SurfaceTexture n;
    public Surface o;
    public Runnable p;
    public String q;
    public int r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;
    public long s;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public MaterialHotListBean.HotListBean t;

    @BindView(R.id.tv_content)
    public TextView tvContent;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(2131365518)
    public TextView tvTime;

    @BindView(R.id.tv_zb)
    public TextView tvZb;
    public LiveThemeBean u;
    public int v = 0;
    public int w = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            if (sceneShootDetailsActivity.seekBarTime == null || sceneShootDetailsActivity.k) {
                return;
            }
            if (SceneShootDetailsActivity.this.l) {
                SceneShootDetailsActivity.this.seekBarTime.setProgress(0);
                SceneShootDetailsActivity.this.l = false;
            } else if (SceneShootDetailsActivity.this.h != null) {
                SceneShootDetailsActivity sceneShootDetailsActivity2 = SceneShootDetailsActivity.this;
                sceneShootDetailsActivity2.seekBarTime.setProgress((int) sceneShootDetailsActivity2.h.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<String>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("请求分享链接异常");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            SceneShootDetailsActivity.this.d0(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public c() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            SceneShootDetailsActivity.this.r = 1;
            glide.r_.a.g.f.a = true;
            if (SceneShootDetailsActivity.this.g != null) {
                if (SceneShootDetailsActivity.this.g.getType() == 1) {
                    SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
                    sceneShootDetailsActivity.f0(sceneShootDetailsActivity.u);
                } else if (SceneShootDetailsActivity.this.g.getType() == 2) {
                    SceneShootDetailsActivity sceneShootDetailsActivity2 = SceneShootDetailsActivity.this;
                    sceneShootDetailsActivity2.u0(sceneShootDetailsActivity2.t);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.g.e {
        public d() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            SceneShootDetailsActivity.this.r = 2;
            glide.r_.a.g.f.a = false;
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity.u0(sceneShootDetailsActivity.t);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            SceneShootDetailsActivity.this.u = baseObjectResponse.getData();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<MaterialHotListBean.HotListBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean.HotListBean> baseObjectResponse) {
            SceneShootDetailsActivity.this.t = baseObjectResponse.getData();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<Integer>> {
        public g(SceneShootDetailsActivity sceneShootDetailsActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public h(SceneShootDetailsActivity sceneShootDetailsActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public i(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        public void onComplete() {
            if (SceneShootDetailsActivity.this.ivCover == null) {
                return;
            }
            glide.w_.a.m.e.A(this.a, this.b);
            var r0 = SceneShootDetailsActivity.this;
            r0.l();
            glide.w_.a.m.e.B(r0, this.b);
            SceneShootDetailsActivity.this.o();
            if (TextUtils.isEmpty(SceneShootDetailsActivity.this.g.getDescribe())) {
                var r1 = SceneShootDetailsActivity.this;
                r1.l();
                new CopyLinkPop(r1, this.c).a0();
            } else {
                var r12 = SceneShootDetailsActivity.this;
                r12.l();
                new CopyLinkPop(r12, SceneShootDetailsActivity.this.g.getDescribe() + "\n\n" + this.c).a0();
            }
            glide.w_.a.m.b.f("素材视频已保存到相册");
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.b);
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            if (sceneShootDetailsActivity.ivCover == null) {
                return;
            }
            sceneShootDetailsActivity.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = SceneShootDetailsActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (SceneShootDetailsActivity.this.ivCover == null || eVar.c() <= 0) {
                return;
            }
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity.C("正在下载素材\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.SceneShootDetailsActivity$j$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0071a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0071a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    j jVar = j.this;
                    SceneShootDetailsActivity.this.y0(this.a, this.b, jVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0071a(str, str2)).start();
            }
        }

        public j(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = SceneShootDetailsActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements SeekBar.OnSeekBarChangeListener {
        public k() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SceneShootDetailsActivity.this.k = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SceneShootDetailsActivity.this.k = false;
            if (SceneShootDetailsActivity.this.h != null) {
                SceneShootDetailsActivity.this.h.seekTo(seekBar.getProgress());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public l(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            SceneShootDetailsActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements Runnable {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {

            /* renamed from: com.luxin.yichuang.ui.act.SceneShootDetailsActivity$m$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0072a implements z.f {
                public final /* synthetic */ TemplateEntity a;

                public C0072a(TemplateEntity templateEntity) {
                    this.a = templateEntity;
                }

                /* JADX WARN: Type inference failed for: r3v11, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
                @Override // glide.r_.a.p.z.f
                public void a(HashMap<Object, String> hashMap) {
                    for (TemplateEntity templateEntity : glide.r_.a.n.g.s.i().x()) {
                        templateEntity.setTemplateIsSel(false);
                        glide.r_.a.n.g.s.i().H(templateEntity);
                    }
                    this.a.setTemplateIsSel(true);
                    glide.r_.a.n.g.s.i().H(this.a);
                    SceneShootDetailsActivity.this.o0();
                    var r3 = SceneShootDetailsActivity.this;
                    r3.l();
                    LmZbActivity.o6(r3);
                }
            }

            public a() {
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (z || glide.w_.a.b.b.o()) {
                    TemplateEntity f2 = new glide.r_.a.n.a().f(m.this.a, false);
                    z.i(f2, new C0072a(f2));
                } else {
                    glide.r_.a.g.e.m();
                    q.a.a.c.c().l(new s0());
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public b(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                for (TemplateEntity templateEntity : glide.r_.a.n.g.s.i().x()) {
                    templateEntity.setTemplateIsSel(false);
                    glide.r_.a.n.g.s.i().H(templateEntity);
                }
                this.a.setTemplateIsSel(true);
                glide.r_.a.n.g.s.i().H(this.a);
                SceneShootDetailsActivity.this.o0();
                var r3 = SceneShootDetailsActivity.this;
                r3.l();
                LmZbActivity.o6(r3);
            }
        }

        public m(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (glide.r_.a.n.g.t.a().d(this.a.getId()) == null) {
                ThemeEntity themeEntity = new ThemeEntity();
                themeEntity.setThemeId(this.a.getId());
                themeEntity.setThemeName(this.a.getName());
                themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(this.a));
                glide.r_.a.n.g.t.a().b(themeEntity);
            }
            if (glide.r_.a.n.g.s.i().e() >= glide.w_.a.b.b.j) {
                glide.r_.a.h.c.b(new a());
            } else {
                TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
                z.i(f2, new b(f2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends glide.w_.a.f.h_.l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ MaterialHotListBean.HotListBean c;
        public final /* synthetic */ String e;

        public n(HashMap hashMap, String str, MaterialHotListBean.HotListBean hotListBean, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = hotListBean;
            this.e = str2;
        }

        public void onComplete() {
            SceneShootDetailsActivity.this.v++;
            String str = "（" + SceneShootDetailsActivity.this.v + "/" + SceneShootDetailsActivity.this.w + "）";
            SceneShootDetailsActivity.this.C("正在加载\n100%" + str);
            this.a.remove(this.b);
            if (this.a.size() > 0) {
                SceneShootDetailsActivity.this.e0(this.c, this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue());
                return;
            }
            SceneShootDetailsActivity.this.o();
            MaterialHotListBean.HotListBean hotListBean = this.c;
            if (hotListBean != null) {
                SceneShootDetailsActivity.this.r0(hotListBean);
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
            SceneShootDetailsActivity.this.o0();
            SceneShootDetailsActivity.this.c0();
            glide.w_.a.m.b.f("场景下载成功!");
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.e);
            SceneShootDetailsActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = SceneShootDetailsActivity.this;
            r3.l();
            if (a0.a(r3)) {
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
            String str = "（" + (SceneShootDetailsActivity.this.v + 1) + "/" + SceneShootDetailsActivity.this.w + "）";
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends TypeToken<List<BgBean>> {
        public o(SceneShootDetailsActivity sceneShootDetailsActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends glide.w_.a.g.e {
        public p() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r0 = SceneShootDetailsActivity.this;
            r0.l();
            LmZbActivity.o6(r0);
            SceneShootDetailsActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends glide.w_.a.g.e {
        public q() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SceneShootDetailsActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r0 = SceneShootDetailsActivity.this;
            r0.l();
            LmZbActivity.m6(r0);
            SceneShootDetailsActivity.this.finish();
            glide.w_.a.b.c.i().g(ShootSelSceneActivity.class);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity.j0(sceneShootDetailsActivity.q, glide.w_.a.f.k_.e.c());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements IMediaPlayer.OnCompletionListener {
        public s() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.b("aaat", "onCompletion");
            SceneShootDetailsActivity.this.q0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements IMediaPlayer.OnErrorListener {
        public t(SceneShootDetailsActivity sceneShootDetailsActivity) {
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
    public class u implements IMediaPlayer.OnBufferingUpdateListener {
        public u(SceneShootDetailsActivity sceneShootDetailsActivity) {
        }

        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements IMediaPlayer.OnVideoSizeChangedListener {
        public v() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            glide.w_.a.m.a.a("aaat:width:" + i + ",height:" + i2);
            glide.w_.a.m.a.a("aaat:AppTools.getScreenWidth():" + glide.w_.a.m.c.y() + ",cardView.getHeight():" + SceneShootDetailsActivity.this.cardView.getHeight());
            float f2 = (((float) i) * 1.0f) / ((float) i2);
            float y = (((float) glide.w_.a.m.c.y()) * 1.0f) / ((float) SceneShootDetailsActivity.this.cardView.getHeight());
            glide.w_.a.m.a.a("aaat: videoWhBl:" + f2 + ",cardWhBl:" + y);
            if (f2 >= y) {
                SceneShootDetailsActivity.this.cardView.getLayoutParams().width = (int) (SceneShootDetailsActivity.this.cardView.getHeight() * f2);
                SceneShootDetailsActivity.this.rlSurface.getLayoutParams().width = (int) (f2 * SceneShootDetailsActivity.this.cardView.getHeight());
            } else {
                int width = (int) (SceneShootDetailsActivity.this.cardView.getWidth() / f2);
                glide.w_.a.m.a.a("aaat:changeHeight:" + width);
                SceneShootDetailsActivity.this.cardView.getLayoutParams().height = width;
                SceneShootDetailsActivity.this.rlSurface.getLayoutParams().height = width;
            }
            SceneShootDetailsActivity.this.cardView.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements IMediaPlayer.OnInfoListener {
        public w(SceneShootDetailsActivity sceneShootDetailsActivity) {
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.t_.a.f.b("onInfo_what:" + i);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements IMediaPlayer.OnPreparedListener {
        public final /* synthetic */ boolean a;

        public x(boolean z) {
            this.a = z;
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            SceneShootDetailsActivity.this.i = true;
            SceneShootDetailsActivity sceneShootDetailsActivity = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity.s = sceneShootDetailsActivity.h.getDuration();
            SceneShootDetailsActivity sceneShootDetailsActivity2 = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity2.seekBarTime.setMax((int) sceneShootDetailsActivity2.s);
            SceneShootDetailsActivity sceneShootDetailsActivity3 = SceneShootDetailsActivity.this;
            sceneShootDetailsActivity3.tvTime.setText(glide.w_.a.m.j.m(sceneShootDetailsActivity3.s));
            if (this.a) {
                SceneShootDetailsActivity.this.l0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements Runnable {
        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SceneShootDetailsActivity.this.ivPlayOrStop.setVisibility(8);
        }
    }

    public static void x0(Context context, PtkListBean ptkListBean) {
        Intent intent = new Intent(context, (Class<?>) SceneShootDetailsActivity.class);
        intent.putExtra("ptkListBean", ptkListBean);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        super.E();
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
            glide.r_.a.g.f.a = false;
            glide.w_.a.m.a.b("aaae", "拍同款_顶部返回");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TemplateEntity c0() {
        BgBean bgBean;
        BgBean bgBean2 = null;
        if (this.r == 1) {
            TemplateEntity y2 = glide.r_.a.n.g.s.i().y();
            glide.r_.a.n.g.s.i().E();
            for (TemplateEntity templateEntity : glide.r_.a.n.g.s.i().m()) {
                if (templateEntity.getTemplateIsSel()) {
                    templateEntity.setTemplateIsSel(false);
                    glide.r_.a.n.g.s.i().H(templateEntity);
                }
            }
            List list = (List) new Gson().fromJson(y2.getBgBeanJson(), new o(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            if (TextUtils.isEmpty(this.t.getBgBeanJson())) {
                bgBean = null;
            } else {
                bgBean = (BgBean) glide.w_.a.m.f.b(this.t.getBgBeanJson(), BgBean.class);
                glide.r_.a.n.a.h(bgBean, this.t.getBgBeanJson());
                bgBean.setThemeId(y2.getId().longValue());
                bgBean.setThemeName(y2.getTemplateName());
                if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                    Iterator<BgBean.ProductBean> it = bgBean.getProductBeanList().iterator();
                    while (it.hasNext()) {
                        it.next().setThemeId(y2.getId().longValue());
                    }
                }
                if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                        StringBuilder sb = new StringBuilder();
                        l();
                        sb.append(getExternalFilesDir("pendant").getAbsolutePath());
                        sb.append(File.separator);
                        relevancePendantBean.setPendantBgPath(sb.toString() + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                        relevancePendantBean.setPendantId((int) relevancePendantBean.getServiceId());
                        glide.w_.a.m.a.b("aaae", "上传的编排挂件服务器id：" + relevancePendantBean.getServiceId());
                        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
                        pendantCustomEntity.setRelevance(true);
                        pendantCustomEntity.setId(null);
                        relevancePendantBean.setId(glide.r_.a.n.a.c(pendantCustomEntity, false).getId().longValue());
                    }
                }
            }
            if (bgBean == null) {
                return null;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BgBean bgBean3 = (BgBean) it2.next();
                if (TextUtils.equals(bgBean3.getBgPath(), bgBean.getBgPath())) {
                    bgBean2 = bgBean3;
                    break;
                }
            }
            if (bgBean2 != null) {
                list.remove(bgBean2);
                list.add(0, bgBean2);
            } else {
                list.add(0, bgBean);
            }
            String a2 = glide.w_.a.m.f.a(list);
            y2.setTemplateCoverPath(bgBean.getBgPath());
            y2.setBgBeanJson(a2);
            y2.setTemplateIsSel(true);
            y2.setShineeTime(this.s);
            glide.r_.a.n.g.s.i().H(y2);
            w0(y2);
            return y2;
        }
        glide.r_.a.n.g.s.i().d();
        TemplateEntity D = glide.r_.a.n.g.s.i().D(Long.valueOf(this.t.getId()));
        List<TemplateEntity> m2 = glide.r_.a.n.g.s.i().m();
        for (TemplateEntity templateEntity2 : m2) {
            if (templateEntity2.getTemplateIsSel()) {
                templateEntity2.setTemplateIsSel(false);
                glide.r_.a.n.g.s.i().H(templateEntity2);
            }
        }
        if (D != null) {
            D.setTemplateIsSel(true);
            D.setShineeTime(this.s);
            glide.r_.a.n.g.s.i().H(D);
            w0(D);
            return D;
        }
        TemplateEntity templateEntity3 = new TemplateEntity();
        templateEntity3.setTemplateIsSel(true);
        templateEntity3.setServiceId(this.t.getId());
        templateEntity3.setCreateTime(System.currentTimeMillis());
        templateEntity3.setUserId(glide.w_.a.b.b.i());
        templateEntity3.setTemplateName(glide.r_.a.n.g.s.i().c(m2.size()));
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.t.getBgBeanJson())) {
            BgBean bgBean4 = (BgBean) glide.w_.a.m.f.b(this.t.getBgBeanJson(), BgBean.class);
            glide.r_.a.n.a.h(bgBean4, this.t.getBgBeanJson());
            bgBean4.setThemeId(-1L);
            if (bgBean4.getProductBeanList() != null && bgBean4.getProductBeanList().size() > 0) {
                Iterator<BgBean.ProductBean> it3 = bgBean4.getProductBeanList().iterator();
                while (it3.hasNext()) {
                    it3.next().setThemeId(-1L);
                }
            }
            if (bgBean4.getRelevancePendantBeanList() != null && bgBean4.getRelevancePendantBeanList().size() > 0) {
                for (BgBean.RelevancePendantBean relevancePendantBean2 : bgBean4.getRelevancePendantBeanList()) {
                    StringBuilder sb2 = new StringBuilder();
                    l();
                    sb2.append(getExternalFilesDir("pendant").getAbsolutePath());
                    sb2.append(File.separator);
                    relevancePendantBean2.setPendantBgPath(sb2.toString() + glide.w_.a.m.c.q(relevancePendantBean2.getDownloadUrl()));
                    relevancePendantBean2.setPendantId((int) relevancePendantBean2.getServiceId());
                    glide.w_.a.m.a.b("aaae", "上传的编排挂件服务器id：" + relevancePendantBean2.getServiceId());
                    PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean2), PendantCustomEntity.class);
                    pendantCustomEntity2.setRelevance(true);
                    pendantCustomEntity2.setId(null);
                    relevancePendantBean2.setId(glide.r_.a.n.a.c(pendantCustomEntity2, false).getId().longValue());
                }
            }
            bgBean2 = bgBean4;
        }
        if (bgBean2 == null) {
            bgBean2 = new BgBean();
        }
        bgBean2.setCreteTime(System.currentTimeMillis());
        bgBean2.setBgOrder(1);
        arrayList.add(bgBean2);
        String a3 = glide.w_.a.m.f.a(arrayList);
        templateEntity3.setTemplateCoverPath(bgBean2.getBgPath());
        templateEntity3.setBgBeanJson(a3);
        glide.r_.a.n.g.s.i().k(templateEntity3);
        z.h(templateEntity3);
        m2.add(0, templateEntity3);
        int i2 = 0;
        while (i2 < m2.size()) {
            int i3 = i2 + 1;
            m2.get(i2).setTemplateOrder(i3);
            m2.get(i2).setTemplateIsSel(false);
            i2 = i3;
        }
        templateEntity3.setTemplateIsSel(true);
        glide.r_.a.n.g.s.i().l(m2);
        w0(templateEntity3);
        return templateEntity3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void d0(String str) {
        y(200);
        String fengmianVoide = this.g.getFengmianVoide();
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str2).exists()) {
            str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        String[] split = fengmianVoide.split("\\.");
        if (split.length >= 2) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(glide.w_.a.m.c.m());
            sb.append(str3);
            sb.append("易创拍同款");
            sb.append(str3);
            sb.append(this.g.getName());
            sb.append(".");
            sb.append(split[split.length - 1]);
            String sb2 = sb.toString();
            if (glide.w_.a.m.e.q(sb2)) {
                o();
                if (TextUtils.isEmpty(this.g.getDescribe())) {
                    l();
                    new CopyLinkPop(this, str).a0();
                } else {
                    l();
                    new CopyLinkPop(this, this.g.getDescribe() + "\n\n" + str).a0();
                }
                glide.w_.a.m.b.f("素材视频已保存到相册");
                return;
            }
            String str4 = str2 + str3 + glide.w_.a.m.c.m() + str3 + "易创拍同款" + str3 + this.g.getName() + ".tif";
            glide.w_.a.m.c.e(str4);
            glide.w_.a.f.h_.m.j().s(new File(str4));
            glide.w_.a.f.h_.m.j().r(fengmianVoide, new i(str4, sb2, str));
        }
    }

    public void e0(MaterialHotListBean.HotListBean hotListBean, HashMap<String, String> hashMap, String str, String str2) {
        File file = new File(str2);
        if (!file.exists() || file.length() <= 0) {
            glide.w_.a.m.c.e(str2);
            glide.w_.a.f.h_.m.j().s(file);
            glide.w_.a.f.h_.m.j().r(str, new n(hashMap, str, hotListBean, str2));
            return;
        }
        hashMap.remove(str);
        if (hashMap.size() > 0) {
            e0(hotListBean, hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue());
            return;
        }
        this.v++;
        C("正在加载\n100%" + ("（" + this.v + "/" + this.w + "）"));
        o();
        if (hotListBean != null) {
            r0(hotListBean);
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
        o0();
        c0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
    
        if (glide.w_.a.b.b.s() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0022, code lost:
    
        if (glide.w_.a.b.b.t() != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f0(com.luxin.yichuang.bean.LiveThemeBean r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            com.luxin.yichuang.bean.PtkListBean r0 = r4.g
            int r0 = r0.getVip()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L10
        Ld:
            r0 = 0
        Le:
            r1 = 1
            goto L26
        L10:
            r3 = 2
            if (r0 != r3) goto L1a
            boolean r0 = glide.w_.a.b.b.s()
            if (r0 == 0) goto L25
            goto Ld
        L1a:
            r3 = 3
            if (r0 != r3) goto L25
            r0 = 5
            boolean r3 = glide.w_.a.b.b.t()
            if (r3 == 0) goto L26
            goto Le
        L25:
            r0 = 0
        L26:
            if (r1 != 0) goto L2c
            glide.r_.a.g.e.j(r0)
            return
        L2c:
            r4.v0(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.SceneShootDetailsActivity.f0(com.luxin.yichuang.bean.LiveThemeBean):void");
    }

    public final void g0() {
        glide.w_.a.m.a.a("getPtkDetail");
        if (this.g == null) {
            return;
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setReourceId(this.g.getReourceId());
        if (this.g.getType() == 1) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X0(materialListRequest).f(k()), new e());
        } else if (this.g.getType() == 2) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).k2(materialListRequest).f(k()), new f());
        }
    }

    public void h0() {
        if (this.p == null) {
            this.p = new y();
        }
        m().removeCallbacks(this.p);
        m().postDelayed(this.p, 2000L);
    }

    public final void i0() {
        this.h = new AndroidMediaPlayer();
        s0();
    }

    public final void j0(String str, boolean z) {
        if (TextUtils.isEmpty(str) || this.h == null) {
            return;
        }
        this.rlSurface.setKeepScreenOn(true);
        try {
            String j2 = MyApp.r().j(str);
            this.h.setDataSource(j2);
            glide.w_.a.m.a.b("aaae", "videoPath:" + j2);
            glide.w_.a.m.a.b("aaae", "proxyUrl:" + j2);
            if (this.n != null) {
                if (this.o == null) {
                    this.o = new Surface(this.n);
                }
                this.h.setSurface(this.o);
            }
            this.h.prepareAsync();
            glide.w_.c.d.a("STATE_PREPARING");
        } catch (IOException | IllegalStateException e2) {
            e2.printStackTrace();
            glide.w_.c.d.b("打开播放器发生错误", e2);
        }
        this.h.setOnPreparedListener(new x(z));
    }

    public void k0() {
        IMediaPlayer iMediaPlayer = this.h;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.h.pause();
        }
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        t0();
    }

    public void l0() {
        IMediaPlayer iMediaPlayer = this.h;
        if (iMediaPlayer == null) {
            return;
        }
        if (!this.i) {
            j0(this.q, true);
            return;
        }
        iMediaPlayer.start();
        this.ivCover2.setVisibility(8);
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_stop);
        h0();
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        Timer timer2 = new Timer();
        this.j = timer2;
        timer2.schedule(new a(), 0L, 60L);
    }

    public void m0() {
        IMediaPlayer iMediaPlayer = this.h;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            k0();
        } else {
            l0();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_scene_shoot_details;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n0(MaterialHotListBean.HotListBean hotListBean) {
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
        this.v = 0;
        this.w = hashMap.size();
        hotListBean.setBgBeanJson(glide.w_.a.m.f.a(bgBean));
        y(200);
        if (hashMap.size() > 0) {
            e0(hotListBean, hashMap, (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getValue());
        }
    }

    public final void o0() {
        String h2 = glide.w_.a.m.i.h("ptk_zui_jin_sy");
        if (TextUtils.isEmpty(h2)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.g.getId()));
            glide.w_.a.m.i.m("ptk_zui_jin_sy", glide.w_.a.m.f.a(arrayList));
        } else {
            List list = (List) glide.w_.a.m.f.c().fromJson(h2, new g(this).getType());
            if (!list.contains(Integer.valueOf(this.g.getId()))) {
                list.add(Integer.valueOf(this.g.getId()));
                glide.w_.a.m.i.m("ptk_zui_jin_sy", glide.w_.a.m.f.a(list));
            }
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setId(this.g.getId());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).K1(materialListRequest).f(k()), new h(this));
    }

    public void onBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
            glide.r_.a.g.f.a = false;
            glide.w_.a.m.a.b("aaae", "拍同款_手势返回");
        }
    }

    @OnClick({R.id.rl_surface, R.id.tv_share, R.id.iv_play_or_stop, R.id.ll_shoot, R.id.tv_zb})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_play_or_stop /* 2131362650 */:
                m0();
                return;
            case R.id.ll_shoot /* 2131363444 */:
                l();
                new glide.w_.a.g.c(this).b(new c(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                return;
            case R.id.rl_surface /* 2131363891 */:
                m0();
                t0();
                return;
            case R.id.tv_share /* 2131365359 */:
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).v().f(k()), new b());
                return;
            case R.id.tv_zb /* 2131365692 */:
                l();
                new glide.w_.a.g.c(this).b(new d(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        p0();
        if (this.p != null) {
            m().removeCallbacks(this.p);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        k0();
        super.onStop();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
        if (this.n != null) {
            if (this.m.getSurfaceTexture() == null) {
                this.m.setSurfaceTexture(this.n);
            }
        } else {
            this.n = surfaceTexture;
            if (this.o == null) {
                this.o = new Surface(this.n);
            }
            this.h.setSurface(this.o);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        return this.n == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.q = this.g.getFengmianVoide();
        glide.g_.a.b.u(CommonApp.e()).t(this.g.getFengmianPic()).Z(2131232369).i(2131232369).A0(this.ivCover2);
        this.tvName.setText(this.g.getName());
        this.tvContent.setText(this.g.getDescribe());
        i0();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.m = niceTextureView;
        niceTextureView.setSurfaceTextureListener(this);
        this.rlSurface.addView(this.m, new RelativeLayout.LayoutParams(-1, -1));
        this.seekBarTime.setOnSeekBarChangeListener(new k());
        m().post(new r());
        g0();
    }

    public void p0() {
        this.i = false;
        SeekBar seekBar = this.seekBarTime;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        IMediaPlayer iMediaPlayer = this.h;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.h.release();
            this.h = null;
        }
        Surface surface = this.o;
        if (surface != null) {
            surface.release();
            this.o = null;
        }
        SurfaceTexture surfaceTexture = this.n;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.n = null;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle(this.g.getName(), 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        A();
        if (glide.r_.a.g.f.a()) {
            this.tvZb.setVisibility(8);
        }
        this.ivVipMark.setVisibility(8);
        if (this.g.getVip() == 1) {
            this.ivVipMark.setVisibility(0);
            this.ivVipMark.setImageResource(R.drawable.icon_no_vip_mark);
        } else if (this.g.getVip() == 2) {
            if (!glide.w_.a.b.b.s()) {
                this.ivVipMark.setVisibility(0);
                this.ivVipMark.setImageResource(R.drawable.icon_vip_mark);
            }
        } else if (this.g.getVip() == 3 && !glide.w_.a.b.b.t()) {
            this.ivVipMark.setVisibility(0);
            this.ivVipMark.setImageResource(R.drawable.icon_yp_jp);
        }
        this.ivVipMark.setVisibility(0);
    }

    public final void q0() {
        this.rlSurface.setKeepScreenOn(false);
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        this.seekBarTime.setProgress(0);
        this.h.seekTo(0L);
        this.i = false;
        this.h.reset();
        s0();
    }

    public final void r0(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    public final void s0() {
        this.h.setAudioStreamType(3);
        this.h.setOnCompletionListener(new s());
        this.h.setLooping(true);
        this.h.setOnErrorListener(new t(this));
        this.h.setOnBufferingUpdateListener(new u(this));
        this.h.setOnVideoSizeChangedListener(new v());
        this.h.setOnInfoListener(new w(this));
    }

    public void t0() {
        IMediaPlayer iMediaPlayer = this.h;
        if (iMediaPlayer == null) {
            return;
        }
        if (!iMediaPlayer.isPlaying()) {
            if (this.p != null) {
                m().removeCallbacks(this.p);
            }
            this.ivPlayOrStop.setVisibility(0);
        } else if (this.ivPlayOrStop.getVisibility() == 8) {
            this.ivPlayOrStop.setVisibility(0);
            h0();
        } else if (this.ivPlayOrStop.getVisibility() == 0) {
            this.ivPlayOrStop.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0017, code lost:
    
        if (glide.w_.a.b.b.s() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0022, code lost:
    
        if (glide.w_.a.b.b.t() != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(com.luxin.yichuang.bean.MaterialHotListBean.HotListBean r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            com.luxin.yichuang.bean.PtkListBean r0 = r4.g
            int r0 = r0.getVip()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L10
        Ld:
            r0 = 0
        Le:
            r1 = 1
            goto L26
        L10:
            r3 = 2
            if (r0 != r3) goto L1a
            boolean r0 = glide.w_.a.b.b.s()
            if (r0 == 0) goto L25
            goto Ld
        L1a:
            r3 = 3
            if (r0 != r3) goto L25
            r0 = 5
            boolean r3 = glide.w_.a.b.b.t()
            if (r3 == 0) goto L26
            goto Le
        L25:
            r0 = 0
        L26:
            if (r1 != 0) goto L2c
            glide.r_.a.g.e.j(r0)
            return
        L2c:
            glide.r_.a.n.g.f r0 = glide.r_.a.n.g.f.b()
            boolean r0 = r0.d(r5)
            if (r0 == 0) goto L3a
            r4.c0()
            goto L47
        L3a:
            java.lang.String r0 = r5.getBgBeanJson()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L47
            r4.n0(r5)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.SceneShootDetailsActivity.u0(com.luxin.yichuang.bean.MaterialHotListBean$HotListBean):void");
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = (PtkListBean) intent.getParcelableExtra("ptkListBean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(LiveThemeBean liveThemeBean) {
        if (!glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            new glide.w_.a.g.c(this).b(new j(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        for (TemplateEntity templateEntity : glide.r_.a.n.g.s.i().x()) {
            templateEntity.setTemplateIsSel(false);
            glide.r_.a.n.g.s.i().H(templateEntity);
        }
        TemplateEntity f2 = new glide.r_.a.n.a().f(this.u, false);
        f2.setTemplateIsSel(true);
        glide.r_.a.n.g.s.i().H(f2);
        l();
        LmZbActivity.o6(this);
        finish();
    }

    public final void w0(TemplateEntity templateEntity) {
        if (this.r != 1) {
            l();
            new glide.w_.a.g.c(this).b(new q(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            return;
        }
        glide.w_.a.m.i.k("template_quit_sel_bg_index", 0);
        glide.w_.a.m.i.l("template_quit_sel_id", templateEntity.getId().longValue());
        if (glide.r_.a.g.f.a()) {
            q.a.a.c.c().l(new k0(templateEntity, 0));
            glide.w_.a.b.c.i().g(ShootSelSceneActivity.class);
        } else {
            l();
            new glide.w_.a.g.c(this).b(new p(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    public final void y0(String str, String str2, LiveThemeBean liveThemeBean) {
        if (!glide.w_.a.m.e.q(str)) {
            return;
        }
        y(200);
        C("场景组解压中，当前进度：0%");
        Timer timer = null;
        try {
            n.a.a.a.c cVar = new n.a.a.a.c(str);
            cVar.j("UTF-8");
            Timer timer2 = new Timer();
            try {
                timer2.schedule(new l(cVar), 0L, 500L);
                cVar.f(str2);
                timer2.cancel();
                if (this.ivCover == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                m().post(new m(liveThemeBean));
            } catch (Exception e2) {
                e = e2;
                timer = timer2;
                e.printStackTrace();
                if (this.ivCover == null) {
                    return;
                }
                if (timer != null) {
                    timer.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                o();
                glide.w_.a.m.e.e(str2);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
