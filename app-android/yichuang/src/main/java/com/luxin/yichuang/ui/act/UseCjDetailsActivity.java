package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FlowLayoutAdapter;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.UseCjAlAdapter;
import com.luxin.yichuang.adapter.UseCjJcAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.UseCjDetailBean;
import com.luxin.yichuang.listener.AppBarStateChangeListener;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.UseCjHsPop;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.view.VideoView4;
import com.luxin.yichuang.view.jgg.FlowLayoutManager;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import glide.r_.a.d.s0;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjDetailsActivity extends BaseActivity {

    @BindView(R.id.app_bar_layout)
    public AppBarLayout appBarLayout;

    @BindView(R.id.fl_top_video_root)
    public FrameLayout fl_top_video_root;
    public int g;
    public UseCjDetailBean h;

    @BindView(R.id.iv_play_or_stop)
    public ImageView iv_play_or_stop;

    @BindView(R.id.iv_qp)
    public ImageView iv_qp;

    @BindView(R.id.iv_sj_gn)
    public ImageView iv_sj_gn;

    @BindView(R.id.iv_top_cover)
    public ImageView iv_top_cover;
    public UseCjAlAdapter j;
    public UseCjJcAdapter k;
    public FlowLayoutAdapter l;

    @BindView(R.id.ll_al)
    public LinearLayout ll_al;

    @BindView(R.id.ll_cj_js)
    public LinearLayout ll_cj_js;

    @BindView(R.id.ll_pt_zt)
    public LinearLayout ll_pt_zt;

    @BindView(R.id.ll_rh_dj)
    public LinearLayout ll_rh_dj;

    @BindView(R.id.ll_sh_rq)
    public LinearLayout ll_sh_rq;

    @BindView(R.id.ll_sj_gn)
    public LinearLayout ll_sj_gn;

    @BindView(R.id.ll_xg_jc)
    public LinearLayout ll_xg_jc;

    @BindView(R.id.ll_zb_hs)
    public LinearLayout ll_zb_hs;
    public LiveThemeAdapter m;
    public VideoView4 n;
    public int o;

    @BindView(R.id.rv_al)
    public RecyclerView rv_al;

    @BindView(R.id.rv_pt_zt)
    public RecyclerView rv_pt_zt;

    @BindView(R.id.rv_tag)
    public RecyclerView rv_tag;

    @BindView(R.id.rv_xg_jc)
    public RecyclerView rv_xg_jc;

    @BindView(R.id.tv_al)
    public TextView tv_al;

    @BindView(R.id.tv_cj_js)
    public TextView tv_cj_js;

    @BindView(R.id.tv_cj_js_content)
    public TextView tv_cj_js_content;

    @BindView(R.id.tv_pt_zt)
    public TextView tv_pt_zt;

    @BindView(R.id.tv_rh_dj)
    public TextView tv_rh_dj;

    @BindView(R.id.tv_sh_rq)
    public TextView tv_sh_rq;

    @BindView(R.id.tv_sh_rq_content)
    public TextView tv_sh_rq_content;

    @BindView(R.id.tv_sj_gn)
    public TextView tv_sj_gn;

    @BindView(R.id.tv_skip_vip)
    public TextView tv_skip_vip;

    @BindView(2131365531)
    public TextView tv_title;

    @BindView(R.id.tv_vip_skip)
    public TextView tv_vip_skip;

    @BindView(R.id.tv_vip_wa)
    public TextView tv_vip_wa;

    @BindView(R.id.tv_xg_jc)
    public TextView tv_xg_jc;

    @BindView(R.id.tv_zb_hs)
    public TextView tv_zb_hs;

    @BindView(R.id.tv_zb_hs_content)
    public TextView tv_zb_hs_content;
    public Runnable u;
    public final List<String> i = new ArrayList();
    public Map<View, String> p = new LinkedHashMap();
    public Map<Integer, String> q = new LinkedHashMap();
    public String r = "";
    public String s = "";
    public int t = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* renamed from: com.luxin.yichuang.ui.act.UseCjDetailsActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0086a implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public C0086a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                s.i().H(this.a);
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                var r2 = UseCjDetailsActivity.this;
                r2.l();
                MaterialThemeActivity.U0(r2, a.this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                q.a.a.c.c().l(new s0());
                var r0 = UseCjDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, a.this.a);
            }
        }

        public a(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (!z && !glide.w_.a.b.b.o()) {
                UseCjDetailsActivity.this.m().post(new b());
                return;
            }
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
            z.i(f2, new C0086a(f2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ LiveThemeBean b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                var r0 = UseCjDetailsActivity.this;
                r0.l();
                MaterialThemeActivity.U0(r0, b.this.b);
            }
        }

        public b(TemplateEntity templateEntity, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            s.i().H(this.a);
            glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            UseCjDetailsActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "会员权益对比_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            var r4 = UseCjDetailsActivity.this;
            r4.l();
            WebViewActivity.d0(r4, "会员权益对比", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            UseCjDetailsActivity.this.iv_play_or_stop.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements AppBarLayout.OnOffsetChangedListener {
        public e() {
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            UseCjDetailsActivity.this.o = i;
            String str = "";
            for (Map.Entry entry : UseCjDetailsActivity.this.q.entrySet()) {
                if (Math.abs(UseCjDetailsActivity.this.o) > ((Integer) entry.getKey()).intValue()) {
                    str = (String) entry.getValue();
                }
            }
            if (Math.abs(UseCjDetailsActivity.this.o) >= UseCjDetailsActivity.this.t) {
                str = UseCjDetailsActivity.this.s;
            }
            if (TextUtils.isEmpty(str) || TextUtils.equals(UseCjDetailsActivity.this.r, str)) {
                return;
            }
            UseCjDetailsActivity.this.r = str;
            UseCjDetailsActivity.this.l.c(UseCjDetailsActivity.this.r);
            glide.w_.a.m.a.b("aaat", "curTitle:" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends AppBarStateChangeListener {
        public f(UseCjDetailsActivity useCjDetailsActivity) {
        }

        @Override // com.luxin.yichuang.listener.AppBarStateChangeListener
        public void a(AppBarLayout appBarLayout, AppBarStateChangeListener.State state) {
            if (state == AppBarStateChangeListener.State.EXPANDED) {
                glide.w_.a.m.a.b("aaat", "展开状态");
            } else if (state == AppBarStateChangeListener.State.COLLAPSED) {
                glide.w_.a.m.a.b("aaat", "折叠状态");
            } else {
                glide.w_.a.m.a.b("aaat", "中间状态");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.d {
        public g() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            var r1 = UseCjDetailsActivity.this;
            r1.l();
            PreviewActivity2.O(r1, i, UseCjDetailsActivity.this.h.getTitle());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.b {
        public h() {
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362415) {
                return;
            }
            var r1 = UseCjDetailsActivity.this;
            r1.l();
            VideoPlayActivity.b0(r1, ((UseCjDetailBean.Course) UseCjDetailsActivity.this.k.getItem(i)).getCourseUrl());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.i_.a.a.a.g.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.g.d
            public void c() {
                LiveThemeBean liveThemeBean = (LiveThemeBean) UseCjDetailsActivity.this.m.getData().get(this.a);
                int vip = liveThemeBean.getVip();
                boolean z = true;
                if (vip != 1 ? !(vip != 2 ? vip != 3 ? vip != 4 ? vip != 5 ? vip != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A()) : !glide.w_.a.b.b.s()) {
                    z = false;
                }
                if (z) {
                    UseCjDetailsActivity.this.d0(liveThemeBean);
                } else {
                    glide.r_.a.g.e.j(vip);
                }
            }
        }

        public i() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (glide.w_.a.b.b.n()) {
                UseCjDetailsActivity useCjDetailsActivity = UseCjDetailsActivity.this;
                useCjDetailsActivity.l();
                new glide.w_.a.g.c(useCjDetailsActivity).b(new a(i), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            } else {
                var r2 = UseCjDetailsActivity.this;
                r2.l();
                LoginActivity.i0(r2, 3);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.i_.a.a.a.g.d {
        public j() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            UseCjDetailsActivity useCjDetailsActivity = UseCjDetailsActivity.this;
            useCjDetailsActivity.r = (String) useCjDetailsActivity.l.getItem(i);
            if (TextUtils.equals(UseCjDetailsActivity.this.r, UseCjDetailsActivity.this.l.b())) {
                return;
            }
            UseCjDetailsActivity.this.l.c(UseCjDetailsActivity.this.r);
            AppBarLayout.Behavior behavior = UseCjDetailsActivity.this.appBarLayout.getLayoutParams().getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                AppBarLayout.Behavior behavior2 = behavior;
                if (TextUtils.equals(UseCjDetailsActivity.this.r, UseCjDetailsActivity.this.s)) {
                    behavior2.setTopAndBottomOffset(-UseCjDetailsActivity.this.t);
                    return;
                }
                for (Map.Entry entry : UseCjDetailsActivity.this.q.entrySet()) {
                    int intValue = ((Integer) entry.getKey()).intValue();
                    if (TextUtils.equals(UseCjDetailsActivity.this.r, (String) entry.getValue())) {
                        behavior2.setTopAndBottomOffset(-intValue);
                        return;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<UseCjDetailBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.g_.a.n.d<Drawable> {

            /* renamed from: com.luxin.yichuang.ui.act.UseCjDetailsActivity$k$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0087a implements Runnable {
                public RunnableC0087a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    UseCjDetailsActivity useCjDetailsActivity = UseCjDetailsActivity.this;
                    if (useCjDetailsActivity.iv_sj_gn == null) {
                        return;
                    }
                    int i = 0;
                    int i2 = 0;
                    for (Map.Entry entry : useCjDetailsActivity.p.entrySet()) {
                        View view = (View) entry.getKey();
                        String str = (String) entry.getValue();
                        if (i == UseCjDetailsActivity.this.p.size() - 1) {
                            UseCjDetailsActivity.this.s = str;
                            UseCjDetailsActivity.this.t = i2;
                            glide.w_.a.m.a.b("aaat", "endTitle:" + UseCjDetailsActivity.this.s);
                            glide.w_.a.m.a.b("aaat", "endHeight:" + UseCjDetailsActivity.this.t);
                        } else {
                            glide.w_.a.m.a.b("aaat", "put_height:" + i2);
                            UseCjDetailsActivity.this.q.put(Integer.valueOf(i2), str);
                            if (view != null) {
                                i2 += view.getHeight();
                            }
                        }
                        i++;
                    }
                }
            }

            public a() {
            }

            public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<Drawable> jVar, boolean z) {
                return false;
            }

            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean b(Drawable drawable, Object obj, glide.g_.a.n.h.j<Drawable> jVar, DataSource dataSource, boolean z) {
                UseCjDetailsActivity.this.m().postDelayed(new RunnableC0087a(), 1000L);
                return false;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements VideoView4.g {
                public a() {
                }

                @Override // com.luxin.yichuang.view.VideoView4.g
                public void a() {
                }

                @Override // com.luxin.yichuang.view.VideoView4.g
                public void onPause() {
                    UseCjDetailsActivity.this.iv_play_or_stop.setVisibility(0);
                    UseCjDetailsActivity.this.iv_qp.setVisibility(0);
                    UseCjDetailsActivity.this.iv_play_or_stop.setImageResource(R.drawable.icon_video_pause);
                }

                @Override // com.luxin.yichuang.view.VideoView4.g
                public void onPlay() {
                    UseCjDetailsActivity.this.iv_play_or_stop.setVisibility(0);
                    UseCjDetailsActivity.this.iv_qp.setVisibility(0);
                    UseCjDetailsActivity.this.iv_play_or_stop.setImageResource(2131232039);
                }
            }

            public b() {
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                UseCjDetailsActivity.this.fl_top_video_root.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity = UseCjDetailsActivity.this;
                var r2 = UseCjDetailsActivity.this;
                r2.l();
                useCjDetailsActivity.n = new VideoView4(r2);
                UseCjDetailsActivity.this.n.setOnPlayCallback(new a());
                UseCjDetailsActivity.this.n.setSp(true);
                UseCjDetailsActivity.this.n.setVoiceNum(1.0f);
                UseCjDetailsActivity.this.n.setVideoPath(UseCjDetailsActivity.this.h.getVideo());
                UseCjDetailsActivity useCjDetailsActivity2 = UseCjDetailsActivity.this;
                useCjDetailsActivity2.fl_top_video_root.addView(useCjDetailsActivity2.n);
                UseCjDetailsActivity.this.b0();
            }
        }

        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UseCjDetailBean> baseObjectResponse) {
            UseCjDetailsActivity.this.h = baseObjectResponse.getData();
            UseCjDetailsActivity useCjDetailsActivity = UseCjDetailsActivity.this;
            useCjDetailsActivity.tv_title.setText(useCjDetailsActivity.h.getTitleDetail());
            UseCjDetailsActivity.this.e.setTitle(UseCjDetailsActivity.this.h.getTitleDetail());
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getChangjingJieshaoTitle())) {
                UseCjDetailsActivity.this.ll_cj_js.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity2 = UseCjDetailsActivity.this;
                useCjDetailsActivity2.tv_cj_js.setText(useCjDetailsActivity2.h.getChangjingJieshaoTitle());
                UseCjDetailsActivity useCjDetailsActivity3 = UseCjDetailsActivity.this;
                useCjDetailsActivity3.tv_cj_js_content.setText(useCjDetailsActivity3.h.getChangjingJieshao());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getChangjingJieshaoTitle());
                Map map = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity4 = UseCjDetailsActivity.this;
                map.put(useCjDetailsActivity4.ll_cj_js, useCjDetailsActivity4.h.getChangjingJieshaoTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getShiheRenqunTitle())) {
                UseCjDetailsActivity.this.ll_sh_rq.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity5 = UseCjDetailsActivity.this;
                useCjDetailsActivity5.tv_sh_rq.setText(useCjDetailsActivity5.h.getShiheRenqunTitle());
                UseCjDetailsActivity useCjDetailsActivity6 = UseCjDetailsActivity.this;
                useCjDetailsActivity6.tv_sh_rq_content.setText(useCjDetailsActivity6.h.getShiheRenqun());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getShiheRenqunTitle());
                Map map2 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity7 = UseCjDetailsActivity.this;
                map2.put(useCjDetailsActivity7.ll_sh_rq, useCjDetailsActivity7.h.getShiheRenqunTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getZuixinanliTitle())) {
                UseCjDetailsActivity.this.ll_al.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity8 = UseCjDetailsActivity.this;
                useCjDetailsActivity8.tv_al.setText(useCjDetailsActivity8.h.getZuixinanliTitle());
                UseCjDetailsActivity.this.j.setList(UseCjDetailsActivity.this.h.getFileList());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getZuixinanliTitle());
                ArrayList arrayList = new ArrayList();
                Iterator<UseCjDetailBean.HomePageFile> it = UseCjDetailsActivity.this.h.getFileList().iterator();
                while (it.hasNext()) {
                    arrayList.add(new PhotoBean(it.next().getUrl()));
                }
                glide.w_.a.h.b.e(arrayList);
                Map map3 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity9 = UseCjDetailsActivity.this;
                map3.put(useCjDetailsActivity9.ll_al, useCjDetailsActivity9.h.getZuixinanliTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getShejiGongnengTitle())) {
                UseCjDetailsActivity.this.ll_sj_gn.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity10 = UseCjDetailsActivity.this;
                useCjDetailsActivity10.tv_sj_gn.setText(useCjDetailsActivity10.h.getShejiGongnengTitle());
                UseCjDetailsActivity useCjDetailsActivity11 = UseCjDetailsActivity.this;
                useCjDetailsActivity11.l();
                glide.g_.a.e t = glide.g_.a.b.w(useCjDetailsActivity11).t(UseCjDetailsActivity.this.h.getShejiGongneng());
                t.C0(new a());
                t.i(2131232369).A0(UseCjDetailsActivity.this.iv_sj_gn);
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getShejiGongnengTitle());
                Map map4 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity12 = UseCjDetailsActivity.this;
                map4.put(useCjDetailsActivity12.ll_sj_gn, useCjDetailsActivity12.h.getShejiGongnengTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getRuheDajianTitle())) {
                UseCjDetailsActivity.this.ll_rh_dj.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity13 = UseCjDetailsActivity.this;
                useCjDetailsActivity13.tv_rh_dj.setText(useCjDetailsActivity13.h.getRuheDajianTitle());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getRuheDajianTitle());
                Map map5 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity14 = UseCjDetailsActivity.this;
                map5.put(useCjDetailsActivity14.ll_rh_dj, useCjDetailsActivity14.h.getRuheDajianTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getXianguanJiaocheng())) {
                UseCjDetailsActivity.this.ll_xg_jc.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity15 = UseCjDetailsActivity.this;
                useCjDetailsActivity15.tv_xg_jc.setText(useCjDetailsActivity15.h.getXianguanJiaocheng());
                UseCjDetailsActivity.this.k.setList(UseCjDetailsActivity.this.h.getCourseList());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getXianguanJiaocheng());
                Map map6 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity16 = UseCjDetailsActivity.this;
                map6.put(useCjDetailsActivity16.ll_xg_jc, useCjDetailsActivity16.h.getXianguanJiaocheng());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getZhiboHuashuTitle())) {
                UseCjDetailsActivity.this.ll_zb_hs.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity17 = UseCjDetailsActivity.this;
                useCjDetailsActivity17.tv_zb_hs.setText(useCjDetailsActivity17.h.getZhiboHuashuTitle());
                UseCjDetailsActivity useCjDetailsActivity18 = UseCjDetailsActivity.this;
                useCjDetailsActivity18.tv_zb_hs_content.setText(useCjDetailsActivity18.h.getZhiboHuashu());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getZhiboHuashuTitle());
                Map map7 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity19 = UseCjDetailsActivity.this;
                map7.put(useCjDetailsActivity19.ll_zb_hs, useCjDetailsActivity19.h.getZhiboHuashuTitle());
            }
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getPeitaoSutaiTitle())) {
                UseCjDetailsActivity.this.ll_pt_zt.setVisibility(0);
                UseCjDetailsActivity useCjDetailsActivity20 = UseCjDetailsActivity.this;
                useCjDetailsActivity20.tv_pt_zt.setText(useCjDetailsActivity20.h.getPeitaoSutaiTitle());
                UseCjDetailsActivity.this.m.setList(UseCjDetailsActivity.this.h.getTopics());
                UseCjDetailsActivity.this.i.add(UseCjDetailsActivity.this.h.getPeitaoSutaiTitle());
                Map map8 = UseCjDetailsActivity.this.p;
                UseCjDetailsActivity useCjDetailsActivity21 = UseCjDetailsActivity.this;
                map8.put(useCjDetailsActivity21.ll_pt_zt, useCjDetailsActivity21.h.getPeitaoSutaiTitle());
            }
            UseCjDetailsActivity.this.l.setList(UseCjDetailsActivity.this.i);
            if (!TextUtils.isEmpty(UseCjDetailsActivity.this.h.getVideo())) {
                if (glide.w_.a.m.e.v(UseCjDetailsActivity.this.h.getVideo())) {
                    UseCjDetailsActivity.this.m().post(new b());
                } else {
                    UseCjDetailsActivity.this.iv_top_cover.setVisibility(0);
                    UseCjDetailsActivity useCjDetailsActivity22 = UseCjDetailsActivity.this;
                    useCjDetailsActivity22.l();
                    glide.g_.a.b.w(useCjDetailsActivity22).t(UseCjDetailsActivity.this.h.getVideo()).i(2131232369).A0(UseCjDetailsActivity.this.iv_top_cover);
                }
            }
            Iterator it2 = UseCjDetailsActivity.this.p.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                UseCjDetailsActivity.this.r = (String) entry.getValue();
                UseCjDetailsActivity.this.l.c(UseCjDetailsActivity.this.r);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.UseCjDetailsActivity$l$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0088a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0088a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    l lVar = l.this;
                    UseCjDetailsActivity.this.f0(this.a, this.b, lVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0088a(str, str2)).start();
            }
        }

        public l(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.luxin.yichuang.ui.act.UseCjDetailsActivity, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = UseCjDetailsActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public m(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            UseCjDetailsActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    public static void e0(Context context, int i2) {
        Intent intent = new Intent(context, (Class<?>) UseCjDetailsActivity.class);
        intent.putExtra("id", i2);
        context.startActivity(intent);
    }

    public void b0() {
        if (this.u == null) {
            this.u = new d();
        }
        m().removeCallbacks(this.u);
        m().postDelayed(this.u, 4000L);
    }

    public void c0() {
        if (this.iv_play_or_stop.getVisibility() == 8) {
            this.iv_play_or_stop.setVisibility(0);
            m().removeCallbacks(this.u);
            m().postDelayed(this.u, 4000L);
        } else if (this.iv_play_or_stop.getVisibility() == 0) {
            this.iv_play_or_stop.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            MaterialThemeActivity.U0(this, liveThemeBean);
        } else {
            l();
            new glide.w_.a.g.c(this).b(new l(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    public final void f0(String str, String str2, LiveThemeBean liveThemeBean) {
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
                timer.schedule(new m(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.tv_pt_zt == null) {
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
                    glide.r_.a.h.c.b(new a(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                TemplateEntity f2 = new glide.r_.a.n.a().f(liveThemeBean, false);
                z.i(f2, new b(f2, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.tv_pt_zt == null) {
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
        return R.layout.activity_use_cj_details;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_play_or_stop, R.id.fl_top_video_root, 2131362368, R.id.tv_skip_vip, R.id.ll_rh_dj_jc, R.id.tv_zb_hs_skip, R.id.iv_qp, R.id.tv_vip_skip})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_top_video_root /* 2131362281 */:
                c0();
                return;
            case 2131362368:
                finish();
                return;
            case R.id.iv_play_or_stop /* 2131362650 */:
                VideoView4 videoView4 = this.n;
                if (videoView4 != null) {
                    videoView4.o();
                    return;
                }
                return;
            case R.id.iv_qp /* 2131362678 */:
                if (this.n != null) {
                    l();
                    VideoPlayActivity.c0(this, this.h.getVideo(), this.n.getCurrentPosition());
                    return;
                }
                return;
            case R.id.ll_rh_dj_jc /* 2131363375 */:
                l();
                VideoPlayActivity.b0(this, this.h.getRuheDajianVideo());
                return;
            case R.id.tv_skip_vip /* 2131365399 */:
            case R.id.tv_vip_skip /* 2131365616 */:
                if (!glide.w_.a.b.b.t()) {
                    l();
                    VipActivity.W0(this);
                    return;
                } else {
                    PtVipBean ptVipBean = new PtVipBean();
                    ptVipBean.setKey123("quanyiduibi_yc");
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new c());
                    return;
                }
            case R.id.tv_zb_hs_skip /* 2131365696 */:
                l();
                UseCjHsPop useCjHsPop = new UseCjHsPop(this);
                useCjHsPop.e0(this.h.getZhiboHuashuDetail());
                useCjHsPop.a0();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        if (this.u != null) {
            m().removeCallbacks(this.u);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        VideoView4 videoView4 = this.n;
        if (videoView4 != null) {
            videoView4.l();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        String str;
        super.onResume();
        UserBean j2 = glide.w_.a.b.b.j();
        this.tv_vip_skip.setText("点此去升级");
        this.tv_skip_vip.setText("点此去升级会员");
        if (j2.getVipStatus() != 1) {
            String str2 = j2.getVipType2() == 3 ? "您是特邀会员，此项目超级SVIP会员可参加" : "您还不是会员，此项目超级SVIP会员可参加";
            if (j2.getVipType2() == 1) {
                str2 = "您是特惠会员，此项目超级SVIP会员可参加";
            }
            if (j2.getVipType2() == 5) {
                str2 = "您是特供会员，此项目超级SVIP会员可参加";
            }
            str = j2.getVipType2() == 6 ? "您是普通VIP会员，此项目超级SVIP会员可参加" : str2;
        } else if (j2.getVipType2() == 4) {
            this.tv_vip_skip.setText("查看权益");
            this.tv_skip_vip.setText("查看会员权益");
            str = "您是金牌会员，此项目金牌会员可参加";
        } else {
            str = (j2.getVipId() == 138 || j2.getVipId() == 141) ? "您是超级SVIP终身会员,可参加此项目\n升金牌后推广综合收益由50%升级到75%" : (j2.getVipId() == 139 || j2.getVipId() == 142) ? "您是超级SVIP365天会员,可参加此项目\n但推广收益低，升级SVIP终身会员有50%\n金牌会员有综合推广收益有75%" : "您是超级SVIP30天会员,可参加此项目\n但推广收益低，升级SVIP终身会员有50%\n金牌会员有综合推广收益有75%";
        }
        this.tv_vip_wa.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.appBarLayout.addOnOffsetChangedListener(new e());
        this.appBarLayout.addOnOffsetChangedListener(new f(this));
        this.ll_cj_js.setVisibility(8);
        this.ll_sh_rq.setVisibility(8);
        this.ll_al.setVisibility(8);
        RecyclerView recyclerView = this.rv_al;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        UseCjAlAdapter useCjAlAdapter = new UseCjAlAdapter(new ArrayList());
        this.j = useCjAlAdapter;
        useCjAlAdapter.setOnItemClickListener(new g());
        this.rv_al.setAdapter(this.j);
        this.ll_sj_gn.setVisibility(8);
        this.ll_rh_dj.setVisibility(8);
        this.ll_xg_jc.setVisibility(8);
        RecyclerView recyclerView2 = this.rv_xg_jc;
        l();
        recyclerView2.setLayoutManager(new LinearLayoutManager(this, 0, false));
        UseCjJcAdapter useCjJcAdapter = new UseCjJcAdapter(new ArrayList());
        this.k = useCjJcAdapter;
        useCjJcAdapter.addChildClickViewIds(new int[]{R.id.iv_cover});
        this.k.setOnItemChildClickListener(new h());
        this.rv_xg_jc.setAdapter(this.k);
        this.ll_zb_hs.setVisibility(8);
        this.ll_pt_zt.setVisibility(8);
        RecyclerView recyclerView3 = this.rv_pt_zt;
        l();
        recyclerView3.setLayoutManager(new GridLayoutManager(this, 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_centre, new ArrayList());
        this.m = liveThemeAdapter;
        liveThemeAdapter.setOnItemClickListener(new i());
        this.rv_pt_zt.setAdapter(this.m);
        this.rv_tag.setLayoutManager(new FlowLayoutManager());
        FlowLayoutAdapter flowLayoutAdapter = new FlowLayoutAdapter(new ArrayList());
        this.l = flowLayoutAdapter;
        flowLayoutAdapter.setOnItemClickListener(new j());
        this.rv_tag.setAdapter(this.l);
        this.iv_top_cover.setVisibility(8);
        this.fl_top_video_root.setVisibility(8);
        this.iv_play_or_stop.setVisibility(8);
        this.iv_qp.setVisibility(8);
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setId(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).G(linkPromotionRequest).f(k()), new k());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099969);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("id", 0);
    }
}
