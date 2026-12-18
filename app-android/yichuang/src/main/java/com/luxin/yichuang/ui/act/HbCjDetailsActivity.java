package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.ZbReservationVideoAdapter;
import com.luxin.yichuang.bean.HbCjDetailsBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjDetailsActivity extends BaseActivity {
    public int g;
    public String h;
    public ZbReservationVideoAdapter i;

    @BindView(2131362840)
    public ImageView ivTopBg;
    public HbCjDetailsBean j;
    public List<PhotoBean> k = new ArrayList();
    public LiveThemeAdapter l;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.rv_theme)
    public RecyclerView rvTheme;

    @BindView(R.id.tv_content)
    public TextView tvContent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity, android.app.Activity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            var r1 = HbCjDetailsActivity.this;
            r1.l();
            PreviewActivity.L(r1, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r3v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onItemClick(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter<?, ?> r3, @androidx.annotation.NonNull android.view.View r4, int r5) {
            /*
                r2 = this;
                boolean r3 = glide.w_.a.b.b.n()
                if (r3 != 0) goto L10
                com.luxin.yichuang.ui.act.HbCjDetailsActivity r3 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.this
                r3.l()
                r4 = 3
                com.luxin.yichuang.ui.act.LoginActivity.i0(r3, r4)
                return
            L10:
                com.luxin.yichuang.ui.act.HbCjDetailsActivity r3 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.this
                com.luxin.yichuang.adapter.LiveThemeAdapter r3 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.F(r3)
                java.util.List r3 = r3.getData()
                java.lang.Object r3 = r3.get(r5)
                com.luxin.yichuang.bean.LiveThemeBean r3 = (com.luxin.yichuang.bean.LiveThemeBean) r3
                r4 = 0
                com.luxin.yichuang.ui.act.HbCjDetailsActivity r5 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.this
                com.luxin.yichuang.bean.HbCjDetailsBean r5 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.G(r5)
                int r5 = r5.getVip()
                r0 = 1
                if (r5 != r0) goto L3c
                boolean r5 = glide.w_.a.b.b.t()
                if (r5 == 0) goto L36
            L34:
                r4 = 1
                goto L4b
            L36:
                java.lang.String r5 = glide.r_.a.g.e.g0
                glide.r_.a.g.e.k(r5)
                goto L4b
            L3c:
                r1 = 2
                if (r5 != r1) goto L4b
                boolean r5 = glide.w_.a.b.b.B()
                if (r5 == 0) goto L46
                goto L34
            L46:
                java.lang.String r5 = glide.r_.a.g.e.h0
                glide.r_.a.g.e.k(r5)
            L4b:
                if (r4 == 0) goto L52
                com.luxin.yichuang.ui.act.HbCjDetailsActivity r4 = com.luxin.yichuang.ui.act.HbCjDetailsActivity.this
                com.luxin.yichuang.ui.act.HbCjDetailsActivity.I(r4, r3)
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HbCjDetailsActivity.b.onItemClick(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<HbCjDetailsBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HbCjDetailsBean> baseObjectResponse) {
            HbCjDetailsActivity.this.j = baseObjectResponse.getData();
            HbCjDetailsActivity hbCjDetailsActivity = HbCjDetailsActivity.this;
            hbCjDetailsActivity.tvContent.setText(hbCjDetailsActivity.j.getContent());
            ArrayList arrayList = new ArrayList();
            arrayList.add("http://mohevideo.szweiyuchen.com/jiaocheng/beijingqiehuan.mp4");
            arrayList.add("http://sucai.ycxj.top/yc/riyuejiangshixiangqing.png");
            arrayList.add("http://mohevideo.szweiyuchen.com/jiaocheng/beijingqiehuan.mp4");
            HbCjDetailsActivity.this.k.clear();
            HbCjDetailsActivity.this.k.add(new PhotoBean("http://mohevideo.szweiyuchen.com/jiaocheng/beijingqiehuan.mp4"));
            HbCjDetailsActivity.this.k.add(new PhotoBean("http://sucai.ycxj.top/yc/riyuejiangshixiangqing.png"));
            HbCjDetailsActivity.this.k.add(new PhotoBean("http://mohevideo.szweiyuchen.com/jiaocheng/beijingqiehuan.mp4"));
            glide.w_.a.h.b.e(HbCjDetailsActivity.this.k);
            HbCjDetailsActivity.this.l.b(HbCjDetailsActivity.this.j.getVip());
            HbCjDetailsActivity.this.i.setList(arrayList);
            HbCjDetailsActivity.this.l.setList(HbCjDetailsActivity.this.j.getTopicList());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.HbCjDetailsActivity$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0037a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0037a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    d dVar = d.this;
                    HbCjDetailsActivity.this.O(this.a, this.b, dVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0037a(str, str2)).start();
            }
        }

        public d(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = HbCjDetailsActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public e(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            HbCjDetailsActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity] */
            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                s.i().H(this.a);
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                var r2 = HbCjDetailsActivity.this;
                r2.l();
                MaterialThemeActivity.U0(r2, glide.this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity] */
            @Override // java.lang.Runnable
            public void run() {
                q.a.a.c.c().l(new s0());
                var r0 = HbCjDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, glide.this.a);
            }
        }

        public f(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (!z && !glide.w_.a.b.b.o()) {
                HbCjDetailsActivity.this.m().post(new b());
                return;
            }
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
            z.i(f2, new a(f2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ LiveThemeBean b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.HbCjDetailsActivity] */
            @Override // java.lang.Runnable
            public void run() {
                var r0 = HbCjDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, g.this.b);
            }
        }

        public g(TemplateEntity templateEntity, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            s.i().H(this.a);
            glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            HbCjDetailsActivity.this.m().post(new a());
        }
    }

    public static void N(Context context, int i, String str) {
        Intent intent = new Intent(context, (Class<?>) HbCjDetailsActivity.class);
        intent.putExtra("id", i);
        intent.putExtra("title", str);
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            MaterialThemeActivity.U0(this, liveThemeBean);
        } else {
            l();
            new glide.w_.a.g.c(this).b(new d(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    public final void O(String str, String str2, LiveThemeBean liveThemeBean) {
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
                timer.schedule(new e(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.tvContent == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                if (t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    t.a().b(themeEntity);
                }
                if (s.i().e() >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new f(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                TemplateEntity f2 = new glide.r_.a.n.a().f(liveThemeBean, false);
                z.i(f2, new g(f2, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.tvContent == null) {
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

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_hb_cj_details;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setId(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U1(commonRequest).f(k()), new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle(this.h, 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        A();
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ZbReservationVideoAdapter zbReservationVideoAdapter = new ZbReservationVideoAdapter(R.layout.item_hb_cj, new ArrayList());
        this.i = zbReservationVideoAdapter;
        zbReservationVideoAdapter.setOnItemClickListener(new a());
        this.recyclerView.setAdapter(this.i);
        RecyclerView recyclerView2 = this.rvTheme;
        l();
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_centre, new ArrayList());
        this.l = liveThemeAdapter;
        liveThemeAdapter.setOnItemClickListener(new b());
        l();
        NoDataView noDataView = new NoDataView(this);
        noDataView.setMarginTop(50);
        this.l.setEmptyView(noDataView);
        this.rvTheme.setAdapter(this.l);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("id", 0);
        this.h = intent.getStringExtra("title");
    }
}
