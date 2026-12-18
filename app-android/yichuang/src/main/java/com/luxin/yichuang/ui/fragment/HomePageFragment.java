package com.luxin.yichuang.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.zxing.activity.CaptureActivity;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HomeHelpVideoAdapter;
import com.luxin.yichuang.adapter.HomeRvHelpAdapter;
import com.luxin.yichuang.adapter.HomeTgAdapter;
import com.luxin.yichuang.adapter.HomeVideoAdapter;
import com.luxin.yichuang.adapter.TgScMainAdapter;
import com.luxin.yichuang.adapter.UseCjAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.BannerBean;
import com.luxin.yichuang.bean.DaiLiShanInfo;
import com.luxin.yichuang.bean.FloatWindowBean;
import com.luxin.yichuang.bean.HomeRvHelpBean;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.KefuMsgEventBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.TgHomeBean;
import com.luxin.yichuang.bean.TgScAllBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.bean.ThemeBgNumBean;
import com.luxin.yichuang.bean.UseCjBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.pop.ControllerConnectPop;
import com.luxin.yichuang.pop.InvitationCodeFillPop;
import com.luxin.yichuang.pop.PmBjHelpTipPop;
import com.luxin.yichuang.pop.YqPtVipTipPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.CameraActivity;
import com.luxin.yichuang.ui.act.HbCjActivity;
import com.luxin.yichuang.ui.act.HomeVideoAllActivity;
import com.luxin.yichuang.ui.act.HomeVideoPlayActivity;
import com.luxin.yichuang.ui.act.HomeVideoPlayActivity2;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.MyFragmentActivity;
import com.luxin.yichuang.ui.act.QsyActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.luxin.yichuang.ui.act.ScTgShenHeActivity;
import com.luxin.yichuang.ui.act.ScTgUserActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.luxin.yichuang.ui.act.TaibenLibraryActivity;
import com.luxin.yichuang.ui.act.UseCjDetailsActivity;
import com.luxin.yichuang.ui.act.VipActivity;
import com.luxin.yichuang.view.MyAppBarLayout;
import com.luxin.yichuang.view.MyHorizontalScrollView;
import com.luxin.yichuang.view.MyRecyclerView;
import com.luxin.yichuang.view.MyTabView;
import com.luxin.yichuang.view.NoMoreDataView;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseFragment;
import com.six.common.bean.VersionBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.n0;
import glide.r_.a.d.y0;
import glide.r_.a.p.f0;
import glide.w_.a.m.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomePageFragment extends BaseFragment {

    @BindView(R.id.banner)
    public MyImgVideoBannerView banner;

    @BindView(R.id.card_view)
    public CardView cardView;

    @BindView(R.id.coordinatorLayout)
    public CoordinatorLayout coordinatorLayout;

    @BindView(R.id.fl_tg_title)
    public FrameLayout flTgTitle;

    @BindView(R.id.fl_video_title)
    public FrameLayout flVideoTitle;
    public glide.w_.a.g.c g;
    public String h;

    @BindView(R.id.iv_open_guide)
    public ImageView ivOpenGuide;
    public UseCjAdapter l;

    @BindView(R.id.ll_btn_qr_scan)
    public LinearLayout llBtnQrScan;

    @BindView(R.id.ll_gn)
    public LinearLayout llGn;

    @BindView(R.id.ll_gn2)
    public LinearLayout llGn2;

    @BindView(R.id.ll_home_page)
    public LinearLayout llHomePage;

    @BindView(R.id.ll_notice)
    public LinearLayout llNotice;

    @BindView(R.id.ll_psp_zb)
    public LinearLayout llPspZb;

    @BindView(R.id.ll_tg)
    public LinearLayout llTg;

    @BindView(R.id.ll_use_cj)
    public LinearLayout llUseCj;

    @BindView(R.id.ll_video_and_help)
    public LinearLayout llVideoAndHelp;

    @BindView(R.id.ll_zb_px)
    public LinearLayout llZbPx;

    @BindView(R.id.ll_zb_px2)
    public LinearLayout llZbPx2;

    @BindView(R.id.ll_zd_top)
    public LinearLayout llZdTop;
    public HomeHelpVideoAdapter m;

    @BindView(R.id.app_bar_layout)
    public MyAppBarLayout mAppBarLayout;

    @BindView(R.id.my_horizontalScrollView)
    public MyHorizontalScrollView myHorizontalScrollView;
    public TgScMainAdapter n;
    public boolean r;

    @BindView(R.id.rl_btn_start_sb)
    public RelativeLayout rlBtnStartSb;

    @BindView(R.id.rl_btn_video_shooting)
    public RelativeLayout rlBtnVideoShooting;

    @BindView(R.id.rv_cj)
    public RecyclerView rvCj;

    @BindView(R.id.rv_help)
    public RecyclerView rvHelp;

    @BindView(R.id.rv_tg)
    public RecyclerView rvTg;

    @BindView(R.id.rv_tg_home)
    public RecyclerView rvTgHome;

    @BindView(R.id.rv_video)
    public MyRecyclerView rvVideo;
    public HomeVideoAdapter s;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public boolean t;

    @BindView(R.id.tab_cj)
    public MyTabView tabCj;

    @BindView(R.id.tab_home_page)
    public MyTabView tabHomePage;

    @BindView(R.id.tab_sc)
    public MyTabView tabSc;

    @BindView(R.id.tab_td_sc)
    public MyTabView tabTdSc;

    @BindView(R.id.tab_tg)
    public MyTabView tabTg;

    @BindView(R.id.tv_all_video)
    public TextView tvAllVideo;

    @BindView(R.id.tv_notice_text)
    public TextView tvNoticeText;

    @BindView(R.id.tv_psp)
    public TextView tvPsp;

    @BindView(R.id.tv_px_btn_txt)
    public TextView tvPxBtnTxt;

    @BindView(R.id.tv_px_btn_txt2)
    public TextView tvPxBtnTxt2;

    @BindView(R.id.tv_video_title)
    public TextView tvVideoTitle;

    @BindView(R.id.tv_zb_yy_red)
    public TextView tvZbYyRed;

    @BindView(R.id.tv_zb_yy_red2)
    public TextView tvZbYyRed2;

    @BindView(R.id.tv_zbpx_title)
    public TextView tvZbpxTitle;

    @BindView(R.id.view_notice_red)
    public View viewNoticeRed;

    @BindView(2131365807)
    public View viewStateBarBg;

    @BindView(R.id.view_tg_title_bg)
    public View viewTgTitleBg;

    @BindView(R.id.vp_video)
    public ViewPager2 vpVideo;
    public HomeTgAdapter w;
    public boolean x;
    public int y;
    public int z;
    public final List<BannerBean> i = new ArrayList();
    public final List<glide.r_.a.q.u.a> j = new ArrayList();
    public int k = -1;
    public int o = 1;
    public int p = 20;
    public boolean q = true;
    public List<TgHomeBean> u = new ArrayList();
    public List<TgScMainBean> v = new ArrayList();
    public int A = 200;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.u_.a.a.b.c.e {
        public a() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (HomePageFragment.this.q) {
                HomePageFragment.this.T0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 implements k.g {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                ((MainActivity) HomePageFragment.this.e()).z1();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                HomePageFragment.this.S0();
            }
        }

        public a0() {
        }

        @Override // glide.w_.a.m.k.g
        public void a(VersionBean versionBean) {
            if (versionBean == null) {
                HomePageFragment.this.S0();
                return;
            }
            TipPop tipPop = new TipPop(HomePageFragment.this.e());
            tipPop.l0("检测到有新版本，为了确保软件稳定性，建议您升级到最新版本再使用哦。");
            tipPop.j0("暂不升级");
            tipPop.i0("马上升级");
            tipPop.p0(new a());
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.u_.a.a.b.c.g {
        public b() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            HomePageFragment.this.o = 1;
            HomePageFragment.this.n.removeAllFooterView();
            HomePageFragment.this.smartRefreshLayout.z(true);
            HomePageFragment.this.T0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 implements ControllerConnectPop.d {
        public final /* synthetic */ ControllerService a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                if (HomePageFragment.this.e() != null) {
                    Intent intent = new Intent((Context) HomePageFragment.this.e(), (Class<?>) CaptureActivity.class);
                    HomePageFragment homePageFragment = HomePageFragment.this;
                    homePageFragment.startActivityForResult(intent, homePageFragment.A);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends glide.w_.a.g.e {
            public b() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                TemplateEntity w = glide.r_.a.n.g.s.i().w();
                if (w != null) {
                    boolean z = w.getIsShootScene() && TextUtils.equals("魔拍专用主题", w.getTemplateName());
                    if (w.getIsShootScene() && TextUtils.equals("魔拍专用场景组", w.getTemplateName())) {
                        z = true;
                    }
                    if (z) {
                        w.setTemplateIsSel(false);
                        glide.r_.a.n.g.s.i().H(w);
                        List<TemplateEntity> m = glide.r_.a.n.g.s.i().m();
                        if (m.size() > 0) {
                            TemplateEntity templateEntity = m.get(0);
                            templateEntity.setTemplateIsSel(true);
                            glide.r_.a.n.g.s.i().H(templateEntity);
                        }
                    }
                }
                LmZbActivity.r6(HomePageFragment.this.e());
            }
        }

        public b0(ControllerService controllerService) {
            this.a = controllerService;
        }

        @Override // com.luxin.yichuang.pop.ControllerConnectPop.d
        public void a() {
            if (glide.w_.a.m.c.F().booleanValue()) {
                return;
            }
            if (glide.w_.a.b.b.n()) {
                HomePageFragment.this.g.b(new b(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            } else {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
            }
        }

        @Override // com.luxin.yichuang.pop.ControllerConnectPop.d
        public void b(String str, int i) {
            if (i != 0) {
                if (glide.w_.a.b.c.i().b(CameraActivity.class)) {
                    CameraActivity.y1(HomePageFragment.this.e());
                    return;
                }
                glide.w_.a.m.i.m("live_ip", str);
                CameraActivity cameraActivity = (CameraActivity) glide.w_.a.b.c.i().h(CameraActivity.class);
                if (cameraActivity == null) {
                    CameraActivity.z1(glide.w_.a.b.c.i().j(), str);
                    return;
                } else {
                    cameraActivity.s1();
                    return;
                }
            }
            ControllerService controllerService = this.a;
            if (controllerService != null && controllerService.v() == 2 && this.a.x() == 3) {
                glide.r_.a.p.n.W().O0();
                return;
            }
            glide.r_.a.m.d.e().p(2);
            glide.w_.a.m.i.m("live_ip", str);
            glide.r_.a.m.d.e().m(HomePageFragment.this.e());
            MyApp.q().n();
        }

        @Override // com.luxin.yichuang.pop.ControllerConnectPop.d
        public void c(int i) {
            ControllerService s = ((MyApp) HomePageFragment.this.e().getApplication()).s();
            if (s != null && s.v() == 1) {
                if (s.x() == 1) {
                    s.t();
                } else if (s.x() == 3) {
                    glide.w_.a.m.b.f("您已连接遥控器，请断开连接后再试。");
                    return;
                }
            }
            HomePageFragment.this.g.b(new a(), "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) HomePageFragment.this.n.getItem(i);
            int id = view.getId();
            if (id == 2131363517) {
                ScTgUserActivity.H(HomePageFragment.this.e(), tgScMainBean.getUserId());
            } else {
                if (id != 2131363886) {
                    return;
                }
                ScTgBuyActivity.B0(HomePageFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public c0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            HomePageFragment.this.X0(this.a, this.b);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {
        public d() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() == 2131365493 && (HomePageFragment.this.e() instanceof MainActivity)) {
                ((MainActivity) HomePageFragment.this.e()).y1(((TgHomeBean) HomePageFragment.this.w.getItem(i)).getTgType());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 implements glide.o_.a.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public d0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            glide.w_.a.m.a.c("never:" + z);
            glide.w_.a.m.b.f("请先开启悬浮窗权限");
            if (z) {
                glide.o_.a.e.e(HomePageFragment.this.e(), list);
            }
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            if (z) {
                glide.r_.a.p.r.s().P();
                glide.r_.a.p.p.m().v(Integer.parseInt(this.a), Integer.parseInt(this.b));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomePageFragment.this.smartRefreshLayout.o();
            HomePageFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            HomePageFragment.this.smartRefreshLayout.o();
            HomePageFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                HomePageFragment.this.v.clear();
                HomePageFragment.this.v.addAll(data.getList());
                HomePageFragment.this.n.setList(data.getList());
                if (data.getList().size() == 0) {
                    HomePageFragment.this.n.getData().clear();
                    HomePageFragment.this.n.notifyDataSetChanged();
                }
            } else {
                HomePageFragment.this.n.addData(data.getList());
            }
            HomePageFragment.this.q = data.isHasNextPage();
            if (HomePageFragment.this.q) {
                HomePageFragment.this.o = data.getNextPage();
            } else {
                HomePageFragment.this.smartRefreshLayout.z(false);
                HomePageFragment.this.E0();
            }
            if (HomePageFragment.this.n.getEmptyLayout() == null) {
                NoDataView noDataView = new NoDataView(HomePageFragment.this.e());
                noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
                noDataView.setHint("暂无数据");
                noDataView.setMarginTop(40);
                HomePageFragment.this.n.setEmptyView(noDataView);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends ViewPager2.OnPageChangeCallback {
        public e0() {
        }

        public void onPageScrollStateChanged(int i) {
            if (i == 1) {
                HomePageFragment.this.coordinatorLayout.requestDisallowInterceptTouchEvent(true);
            } else if (i == 0) {
                HomePageFragment.this.coordinatorLayout.requestDisallowInterceptTouchEvent(false);
            }
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public final /* synthetic */ boolean d;

        public f(boolean z) {
            this.d = z;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            TgHomeBean tgHomeBean;
            TgHomeBean tgHomeBean2;
            Iterator it = HomePageFragment.this.u.iterator();
            while (true) {
                tgHomeBean = null;
                if (!it.hasNext()) {
                    tgHomeBean2 = null;
                    break;
                } else {
                    tgHomeBean2 = (TgHomeBean) it.next();
                    if (tgHomeBean2.getTgType() == 0) {
                        break;
                    }
                }
            }
            if (this.d) {
                if (tgHomeBean2 == null) {
                    tgHomeBean = new TgHomeBean("金牌会员投稿的素材推荐", 0);
                    HomePageFragment.this.u.add(tgHomeBean);
                } else {
                    tgHomeBean = tgHomeBean2;
                }
            } else if (tgHomeBean2 != null) {
                HomePageFragment.this.u.remove(tgHomeBean2);
            }
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                HomePageFragment.this.v.clear();
                HomePageFragment.this.v.addAll(data.getList());
                if (tgHomeBean != null) {
                    tgHomeBean.setTgScMainBeanList(HomePageFragment.this.v);
                }
            }
            HomePageFragment.this.H0();
            HomePageFragment.this.F0();
            HomePageFragment.this.G0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 implements glide.i_.a.a.a.g.d {
        public f0() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
            } else if (i == 0) {
                MyFragmentActivity.H(HomePageFragment.this.e(), 7);
            } else {
                if (i != 1) {
                    return;
                }
                MyFragmentActivity.H(HomePageFragment.this.e(), 8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            TgScAllBean data = baseObjectResponse.getData();
            if (!data.isIsFirstPage() || HomePageFragment.this.v.size() < 3) {
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) HomePageFragment.this.v.get(0);
            TgScMainBean tgScMainBean2 = (TgScMainBean) HomePageFragment.this.v.get(1);
            TgScMainBean tgScMainBean3 = (TgScMainBean) HomePageFragment.this.v.get(2);
            List<TgScMainBean> arrayList = new ArrayList<>(data.getList());
            for (int i = 0; i < 3; i++) {
                if (i < arrayList.size()) {
                    TgScMainBean tgScMainBean4 = arrayList.get(i);
                    if (tgScMainBean4.getId() == tgScMainBean.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean2.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean3.getId()) {
                        arrayList.remove(tgScMainBean4);
                    }
                }
            }
            Iterator it = HomePageFragment.this.u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TgHomeBean tgHomeBean = (TgHomeBean) it.next();
                if (tgHomeBean.getTgType() == 2) {
                    tgHomeBean.setTgScMainBeanList(arrayList);
                    break;
                }
            }
            HomePageFragment.this.I0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 implements glide.i_.a.a.a.g.d {
        public g0() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (glide.w_.a.b.b.n()) {
                UseCjDetailsActivity.e0(HomePageFragment.this.e(), ((UseCjBean) HomePageFragment.this.l.getItem(i)).getId());
            } else {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            TgScAllBean data = baseObjectResponse.getData();
            if (!data.isIsFirstPage() || HomePageFragment.this.v.size() < 3) {
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) HomePageFragment.this.v.get(0);
            TgScMainBean tgScMainBean2 = (TgScMainBean) HomePageFragment.this.v.get(1);
            TgScMainBean tgScMainBean3 = (TgScMainBean) HomePageFragment.this.v.get(2);
            List<TgScMainBean> arrayList = new ArrayList<>(data.getList());
            for (int i = 0; i < 3; i++) {
                if (i < arrayList.size()) {
                    TgScMainBean tgScMainBean4 = arrayList.get(i);
                    if (tgScMainBean4.getId() == tgScMainBean.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean2.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean3.getId()) {
                        arrayList.remove(tgScMainBean4);
                    }
                }
            }
            Iterator it = HomePageFragment.this.u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TgHomeBean tgHomeBean = (TgHomeBean) it.next();
                if (tgHomeBean.getTgType() == 1) {
                    tgHomeBean.setTgScMainBeanList(arrayList);
                    break;
                }
            }
            HomePageFragment.this.I0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 implements MyImgVideoBannerView.d {
        public final /* synthetic */ MainActivity a;

        public h0(MainActivity mainActivity) {
            this.a = mainActivity;
        }

        @Override // com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView.d
        public void a(int i) {
            BannerBean bannerBean;
            if (glide.w_.a.b.b.m()) {
                return;
            }
            glide.w_.a.m.a.c("position" + i);
            if (HomePageFragment.this.i.size() > 0 && (bannerBean = (BannerBean) HomePageFragment.this.i.get(i)) != null) {
                switch (bannerBean.getTo_type()) {
                    case 1:
                        MainActivity mainActivity = this.a;
                        if (mainActivity != null) {
                            mainActivity.v1();
                            return;
                        }
                        return;
                    case 2:
                        if (glide.w_.a.b.b.n()) {
                            VipActivity.W0(HomePageFragment.this.e());
                            return;
                        } else {
                            LoginActivity.i0(HomePageFragment.this.e(), 3);
                            return;
                        }
                    case 3:
                    default:
                        return;
                    case 4:
                        if (glide.w_.a.b.b.n()) {
                            WebViewActivity.d0(HomePageFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                            return;
                        } else {
                            LoginActivity.i0(HomePageFragment.this.e(), 3);
                            return;
                        }
                    case 5:
                        HomePageFragment.this.rlBtnStartSb.performClick();
                        return;
                    case 6:
                        MainActivity mainActivity2 = this.a;
                        if (mainActivity2 != null) {
                            mainActivity2.B1();
                            return;
                        }
                        return;
                    case 7:
                        if (TextUtils.isEmpty(bannerBean.getTo_where())) {
                            return;
                        }
                        HomePageFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(bannerBean.getTo_where())));
                        return;
                    case 8:
                        if (TextUtils.isEmpty(bannerBean.getTo_where())) {
                            return;
                        }
                        WebViewActivity.e0(HomePageFragment.this.e(), "返回", bannerBean.getTo_where(), false, true);
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            TgScAllBean data = baseObjectResponse.getData();
            if (!data.isIsFirstPage() || HomePageFragment.this.v.size() < 3) {
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) HomePageFragment.this.v.get(0);
            TgScMainBean tgScMainBean2 = (TgScMainBean) HomePageFragment.this.v.get(1);
            TgScMainBean tgScMainBean3 = (TgScMainBean) HomePageFragment.this.v.get(2);
            List<TgScMainBean> arrayList = new ArrayList<>(data.getList());
            for (int i = 0; i < 3; i++) {
                if (i < arrayList.size()) {
                    TgScMainBean tgScMainBean4 = arrayList.get(i);
                    if (tgScMainBean4.getId() == tgScMainBean.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean2.getId()) {
                        arrayList.remove(tgScMainBean4);
                    } else if (tgScMainBean4.getId() == tgScMainBean3.getId()) {
                        arrayList.remove(tgScMainBean4);
                    }
                }
            }
            Iterator it = HomePageFragment.this.u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TgHomeBean tgHomeBean = (TgHomeBean) it.next();
                if (tgHomeBean.getTgType() == 3) {
                    tgHomeBean.setTgScMainBeanList(arrayList);
                    break;
                }
            }
            HomePageFragment.this.I0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i0 implements AppBarLayout.OnOffsetChangedListener {
        public i0() {
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(i);
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            float f2 = (abs * 1.0f) / totalScrollRange;
            HomePageFragment.this.mAppBarLayout.setScrBl(f2);
            HomePageFragment.this.mAppBarLayout.setVerticalOffset(abs);
            HomePageFragment.this.mAppBarLayout.setAllVerticalOffset(totalScrollRange);
            glide.w_.a.m.a.b("aaat", "bl:" + f2);
            glide.w_.a.m.a.b("aaat", "Offset:" + abs);
            glide.w_.a.m.a.b("aaat", "allOffset:" + totalScrollRange);
            double d = (double) f2;
            if (d == 1.0d) {
                HomePageFragment.this.viewTgTitleBg.setVisibility(0);
            } else {
                HomePageFragment.this.viewTgTitleBg.setVisibility(8);
            }
            if (d > 0.5d) {
                HomePageFragment.this.llGn2.setVisibility(0);
                HomePageFragment.this.flTgTitle.setBackgroundResource(R.drawable.shape_top_fff_r20);
            } else {
                HomePageFragment.this.llGn2.setVisibility(8);
                HomePageFragment.this.flTgTitle.setBackgroundResource(0);
            }
            HomePageFragment.this.llGn2.setAlpha(f2);
            HomePageFragment.this.llZdTop.setAlpha(f2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<List<HomeVideoBean>>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                if (HomePageFragment.this.tvAllVideo == null || TextUtils.isEmpty(baseObjectResponse.getData())) {
                    return;
                }
                HomePageFragment.this.tvVideoTitle.setText(baseObjectResponse.getData());
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomePageFragment.this.K0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeVideoBean>> baseObjectResponse) {
            if (baseObjectResponse.getData().size() > 0) {
                HomePageFragment homePageFragment = HomePageFragment.this;
                if (homePageFragment.tvAllVideo == null) {
                    return;
                }
                homePageFragment.m.setList(baseObjectResponse.getData());
                ArrayList arrayList = new ArrayList();
                if (baseObjectResponse.getData().size() > 0) {
                    arrayList.add(baseObjectResponse.getData().get(0));
                }
                HomePageFragment.this.s.e(arrayList);
                HomePageFragment.this.tvAllVideo.setText("查看全部(" + HomePageFragment.this.m.getItemCount() + ")");
                StringBuilder sb = new StringBuilder();
                sb.append("response.getData().size():");
                sb.append(baseObjectResponse.getData().size());
                glide.w_.a.m.a.b("aaat", sb.toString());
                HomePageFragment.this.r = true;
                HomePageFragment.this.Q0();
            }
            HomePageFragment.this.K0();
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).E().f(HomePageFragment.this.b()), new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j0 implements MyAppBarLayout.a {
        public j0() {
        }

        @Override // com.luxin.yichuang.view.MyAppBarLayout.a
        public void a(boolean z) {
            glide.w_.a.m.a.b("aaau", "isOpen:" + z);
            if (HomePageFragment.this.rvVideo.getVisibility() == 0) {
                if (HomePageFragment.this.llZdTop.getHeight() != HomePageFragment.this.llHomePage.getHeight() - glide.w_.a.m.c.i(12.0f)) {
                    HomePageFragment.this.llZdTop.getLayoutParams().height = HomePageFragment.this.llHomePage.getHeight() - glide.w_.a.m.c.i(12.0f);
                    glide.w_.a.m.a.b("aaat", "lHomePage.getHeight():" + HomePageFragment.this.llHomePage.getHeight());
                    HomePageFragment.this.llZdTop.requestLayout();
                }
            } else {
                if (HomePageFragment.this.llZdTop.getHeight() != HomePageFragment.this.llHomePage.getHeight()) {
                    HomePageFragment.this.llZdTop.getLayoutParams().height = HomePageFragment.this.llHomePage.getHeight();
                    HomePageFragment.this.llZdTop.requestLayout();
                }
            }
            if (z) {
                HomePageFragment.this.rvTgHome.scrollToPosition(0);
            }
            float scrBl = HomePageFragment.this.mAppBarLayout.getScrBl();
            double d = scrBl;
            if (d == 1.0d) {
                HomePageFragment.this.viewTgTitleBg.setVisibility(0);
            } else {
                HomePageFragment.this.viewTgTitleBg.setVisibility(8);
            }
            if (d > 0.5d) {
                HomePageFragment.this.llGn2.setVisibility(0);
                HomePageFragment.this.flTgTitle.setBackgroundResource(R.drawable.shape_top_fff_r20);
            } else {
                HomePageFragment.this.llGn2.setVisibility(8);
                HomePageFragment.this.flTgTitle.setBackgroundResource(0);
            }
            HomePageFragment.this.llGn2.setAlpha(scrBl);
            HomePageFragment.this.llZdTop.setAlpha(scrBl);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.d {
        public k() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
                return;
            }
            HomeVideoBean homeVideoBean = (HomeVideoBean) HomePageFragment.this.m.getItem(i);
            String title = homeVideoBean.getTitle();
            String video = homeVideoBean.getVideo();
            if (TextUtils.isEmpty(homeVideoBean.getTxt())) {
                HomeVideoPlayActivity.j0(HomePageFragment.this.e(), title, video, homeVideoBean.getId());
            } else {
                HomeVideoPlayActivity2.R0(HomePageFragment.this.e(), title, video, homeVideoBean.getId(), homeVideoBean.getTxt());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k0 extends BaseObserver<BaseObjectResponse<DaiLiShanInfo>> {
        public final /* synthetic */ long d;

        public k0(long j) {
            this.d = j;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomePageFragment homePageFragment = HomePageFragment.this;
            if (homePageFragment.tvAllVideo == null) {
                return;
            }
            homePageFragment.tvPxBtnTxt.setText("参加培训");
            HomePageFragment.this.tvPxBtnTxt2.setText("参加培训");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<DaiLiShanInfo> baseObjectResponse) {
            glide.w_.a.m.a.b("aaac", "请求完成_时间：" + (System.currentTimeMillis() - this.d));
            glide.r_.a.n.d.t = baseObjectResponse.getData().getId() == 2;
            HomePageFragment homePageFragment = HomePageFragment.this;
            if (homePageFragment.tvAllVideo == null) {
                return;
            }
            homePageFragment.tvPxBtnTxt.setText("参加培训");
            HomePageFragment.this.tvPxBtnTxt2.setText("参加培训");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            HomePageFragment homePageFragment = HomePageFragment.this;
            if (homePageFragment.tvAllVideo == null) {
                return;
            }
            homePageFragment.tvPxBtnTxt.setText("参加培训");
            HomePageFragment.this.tvPxBtnTxt2.setText("参加培训");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = HomePageFragment.this.rvVideo;
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.getVisibility() == 0) {
                HomePageFragment.this.llZdTop.getLayoutParams().height = HomePageFragment.this.llHomePage.getHeight() - glide.w_.a.m.c.i(12.0f);
            } else {
                HomePageFragment.this.llZdTop.getLayoutParams().height = HomePageFragment.this.llHomePage.getHeight();
            }
            glide.w_.a.m.a.b("aaat", "lHomePage.getHeight():" + HomePageFragment.this.llHomePage.getHeight());
            HomePageFragment.this.llTg.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<Integer>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (HomePageFragment.this.tvPxBtnTxt != null && baseObjectResponse.getData().intValue() <= 0) {
                HomeVideoBean homeVideoBean = null;
                Iterator it = HomePageFragment.this.m.getData().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HomeVideoBean homeVideoBean2 = (HomeVideoBean) it.next();
                    if (!TextUtils.isEmpty(homeVideoBean2.getTxt()) && !TextUtils.isEmpty(homeVideoBean2.getCoverTan())) {
                        homeVideoBean = homeVideoBean2;
                        break;
                    }
                }
                if (homeVideoBean != null) {
                    TextView textView = HomePageFragment.this.tvZbYyRed;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = HomePageFragment.this.tvZbYyRed2;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    if (HomePageFragment.this.e() instanceof MainActivity) {
                        ((MainActivity) HomePageFragment.this.e()).s1(homeVideoBean, true);
                        MainActivity.U = true;
                    }
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends BaseObserver<BaseObjectResponse<List<UseCjBean>>> {
        public n() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<UseCjBean>> baseObjectResponse) {
            if (baseObjectResponse.getData().size() > 0) {
                HomePageFragment.this.l.setList(baseObjectResponse.getData());
                HomePageFragment.this.llUseCj.setVisibility(0);
                HomePageFragment.this.rvCj.setVisibility(0);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public o(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomePageFragment.this.tvAllVideo == null) {
                return;
            }
            if (!TextUtils.equals("0", baseObjectResponse.getData().getValue123())) {
                HomePageFragment.this.llVideoAndHelp.setVisibility(0);
            } else {
                HomePageFragment.this.flVideoTitle.setVisibility(0);
                HomePageFragment.this.rvVideo.setVisibility(0);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<List<BannerBean>>> {
        public p() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("getBannerData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<BannerBean>> baseObjectResponse) {
            if (HomePageFragment.this.banner == null || baseObjectResponse.getData() == null) {
                return;
            }
            HomePageFragment.this.i.clear();
            HomePageFragment.this.i.addAll(baseObjectResponse.getData());
            if (HomePageFragment.this.i.size() > 0) {
                HomePageFragment.this.j.clear();
                for (BannerBean bannerBean : HomePageFragment.this.i) {
                    HomePageFragment.this.j.add(new glide.r_.a.q.u.a(bannerBean.getUrl(), "", bannerBean.getType(), bannerBean.getTime(), System.currentTimeMillis(), -1L));
                }
                HomePageFragment homePageFragment = HomePageFragment.this;
                homePageFragment.banner.setData(homePageFragment.j);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public q(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomePageFragment.this.U0(true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomePageFragment.this.tvPsp == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "是否开启_投稿推荐：" + value123);
            HomePageFragment.this.U0(TextUtils.equals("1", value123));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            HomePageFragment.this.U0(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public r(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomePageFragment.this.tvAllVideo == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "审核账号_内容：" + value123);
            if (glide.w_.a.b.b.n() && !TextUtils.isEmpty(value123) && value123.contains(glide.w_.a.b.b.g())) {
                MainActivity.S = true;
                HomePageFragment.this.tvPsp.setText("投稿审核");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                if (!HomePageFragment.this.t) {
                    HomePageFragment.this.llNotice.setVisibility(8);
                }
                HomePageFragment.this.K0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                String data = baseObjectResponse.getData();
                glide.w_.a.m.a.b("aaae", "消息文案：" + data);
                View view = HomePageFragment.this.viewNoticeRed;
                if (view == null) {
                    return;
                }
                view.setVisibility(4);
                HomePageFragment.this.tvNoticeText.setVisibility(4);
                if (!TextUtils.isEmpty(data)) {
                    data.contains("没有通知");
                }
                if (!TextUtils.isEmpty(data) && data.contains("未读")) {
                    HomePageFragment.this.t = true;
                    HomePageFragment.this.llNotice.setVisibility(0);
                    HomePageFragment.this.viewNoticeRed.setVisibility(0);
                    HomePageFragment.this.tvNoticeText.setVisibility(0);
                    HomePageFragment.this.tvNoticeText.setText(data);
                }
                if (!TextUtils.isEmpty(data) && data.contains("历史")) {
                    HomePageFragment.this.t = true;
                    HomePageFragment.this.llNotice.setVisibility(0);
                    HomePageFragment.this.tvNoticeText.setVisibility(0);
                    HomePageFragment.this.tvNoticeText.setText(data);
                }
                if (!HomePageFragment.this.t) {
                    HomePageFragment.this.llNotice.setVisibility(8);
                }
                HomePageFragment.this.K0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (!HomePageFragment.this.t) {
                    HomePageFragment.this.llNotice.setVisibility(8);
                }
                HomePageFragment.this.K0();
            }
        }

        public s() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomePageFragment.this.K0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "消息是否打开_内容：" + value123);
            if (TextUtils.isEmpty(value123)) {
                HomePageFragment.this.K0();
                return;
            }
            String[] split = value123.split(",");
            if (!TextUtils.equals("1", split[0])) {
                HomePageFragment.this.K0();
                return;
            }
            if (split.length >= 2) {
                HomePageFragment.this.h = split[1];
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b2().f(HomePageFragment.this.b()), new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends BaseObserver<BaseObjectResponse<ThemeBgNumBean>> {
        public t(HomePageFragment homePageFragment) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ThemeBgNumBean> baseObjectResponse) {
            try {
                glide.w_.a.b.b.j = Integer.parseInt(baseObjectResponse.getData().getTopic());
                glide.w_.a.b.b.k = Integer.parseInt(baseObjectResponse.getData().getBeijing());
                glide.w_.a.m.a.b("aaae", "场景组限制：" + glide.w_.a.b.b.j);
                glide.w_.a.m.a.b("aaae", "背景限制：" + glide.w_.a.b.b.k);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends BaseObserver<BaseObjectResponse<FloatWindowBean>> {
        public u(HomePageFragment homePageFragment) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError：" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<FloatWindowBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            baseObjectResponse.getData().getStatus();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements HomeVideoAdapter.a {
        public v() {
        }

        @Override // com.luxin.yichuang.adapter.HomeVideoAdapter.a
        public void a() {
            if (glide.w_.a.b.b.n()) {
                HomeVideoAllActivity.L(HomePageFragment.this.e(), HomePageFragment.this.tvVideoTitle.getText().toString());
            } else {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
            }
        }

        @Override // com.luxin.yichuang.adapter.HomeVideoAdapter.a
        public void onItemClick(int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomePageFragment.this.e(), 3);
                return;
            }
            HomeVideoBean homeVideoBean = HomePageFragment.this.s.getData().get(i);
            String title = homeVideoBean.getTitle();
            String video = homeVideoBean.getVideo();
            if (TextUtils.isEmpty(homeVideoBean.getTxt())) {
                HomeVideoPlayActivity.j0(HomePageFragment.this.e(), title, video, homeVideoBean.getId());
            } else {
                HomeVideoPlayActivity2.R0(HomePageFragment.this.e(), title, video, homeVideoBean.getId(), homeVideoBean.getTxt());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements f0.d {
            public a(w wVar) {
            }

            @Override // glide.r_.a.p.f0.d
            public void a() {
                glide.r_.a.p.o.s().I();
            }
        }

        public w() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            if (glide.r_.a.p.o.s().x()) {
                return;
            }
            glide.r_.a.p.f0 c = glide.r_.a.p.f0.c();
            c.e(new a(this));
            c.h(HomePageFragment.this.e());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements glide.w_.a.i.b.a {
        public x() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            HomePageFragment.this.ivOpenGuide.setVisibility(8);
            glide.r_.a.r.a.a().g();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<InvitationInfoBean>> {

            /* renamed from: com.luxin.yichuang.ui.fragment.HomePageFragment$y$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0099a implements glide.w_.a.i.b.a {
                public C0099a(a aVar) {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<InvitationInfoBean> baseObjectResponse) {
                InvitationInfoBean data = baseObjectResponse.getData();
                if (data == null) {
                    glide.w_.a.m.b.f("查看失败");
                    return;
                }
                TipPop tipPop = new TipPop(HomePageFragment.this.e());
                tipPop.q0("我的老师");
                tipPop.l0(data.getStr());
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new C0099a(this));
                tipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public y() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "我的团队长是否跳转H5_内容：" + value123);
            boolean z = false;
            if (!TextUtils.isEmpty(value123)) {
                String[] split = value123.split(",");
                if (TextUtils.equals("1", split[0]) && split.length >= 2) {
                    String str2 = split[1];
                    if (!TextUtils.isEmpty(str2) && str2.startsWith("htt")) {
                        WebViewActivity.d0(HomePageFragment.this.e(), "我的老师信息", str2, true);
                        z = true;
                    }
                }
            }
            if (z) {
                return;
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).k1().f(HomePageFragment.this.b()), new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements InvitationCodeFillPop.c {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a(z zVar) {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                q.a.a.c.c().l(new glide.w_.a.d.e(1));
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public z() {
        }

        @Override // com.luxin.yichuang.pop.InvitationCodeFillPop.c
        public void a(InvitationInfoBean invitationInfoBean) {
            if (TextUtils.isEmpty(invitationInfoBean.getStr())) {
                new YqPtVipTipPop(HomePageFragment.this.e()).a0();
                q.a.a.c.c().l(new glide.w_.a.d.e(1));
                return;
            }
            TipPop tipPop = new TipPop(HomePageFragment.this.e());
            tipPop.q0("操作成功");
            tipPop.l0(invitationInfoBean.getStr());
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("知道了");
            tipPop.p0(new a(this));
            tipPop.a0();
        }
    }

    public static HomePageFragment R0() {
        return new HomePageFragment();
    }

    public final void E0() {
        if (this.n.getData().size() <= 0 || this.n.getItemCount() > this.n.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("投稿素材每日更新，敬请期待更多数据~");
        this.n.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void F0() {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.o);
        tgScRequest.setPageSize(this.p);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).k0(tgScRequest).f(b()), new h());
    }

    public final void G0() {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.o);
        tgScRequest.setPageSize(this.p);
        tgScRequest.setType(1);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C1(tgScRequest).f(b()), new i());
    }

    public final void H0() {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.o);
        tgScRequest.setPageSize(this.p);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).v0(tgScRequest).f(b()), new g());
    }

    public void I0() {
        boolean z2;
        Iterator<TgHomeBean> it = this.u.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = true;
                break;
            }
            TgHomeBean next = it.next();
            if (next.getTgScMainBeanList() == null) {
                z2 = false;
                glide.w_.a.m.a.b("aatt", "gHomeBean.getTgScMainBeanList() == null_getTgTypeName:" + next.getTgTypeName());
                glide.w_.a.m.a.b("aatt", "gHomeBean.getTgScMainBeanList() == null_getTgType:" + next.getTgType());
                break;
            }
        }
        if (z2) {
            this.x = true;
            this.w.setList(this.u);
        }
    }

    public final void J0() {
        if (glide.w_.a.m.i.a("close_sy_tc_banner")) {
            return;
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).I2().f(b()), new p());
    }

    public final synchronized void K0() {
        int i2 = this.y + 1;
        this.y = i2;
        if (i2 >= 2) {
            LinearLayout linearLayout = this.llHomePage;
            if (linearLayout == null) {
            } else {
                linearLayout.postDelayed(new l(), 60L);
            }
        }
    }

    public final void L0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H1().f(b()), new j());
    }

    public final void M0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).W1(), new u(this));
    }

    public final void N0() {
        this.llUseCj.setVisibility(8);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).S1().f(b()), new n());
    }

    public void O0(String str, String str2) {
        if (P0()) {
            X0(str, str2);
            return;
        }
        TipPop tipPop = new TipPop(e());
        tipPop.q0("温馨提示");
        tipPop.l0("遥控器功能需要开启悬浮窗权限\n步骤如下：");
        tipPop.i0("去开启");
        tipPop.j0("取消");
        tipPop.p0(new c0(str, str2));
        tipPop.k0(Build.MANUFACTURER);
        tipPop.a0();
    }

    public final boolean P0() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(e());
        }
        return true;
    }

    public synchronized void Q0() {
        if (glide.w_.a.b.b.n()) {
            if (this.r) {
                if (MainActivity.V) {
                    if (MainActivity.W) {
                        if (!MainActivity.U) {
                            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l2().f(a()), new m());
                        }
                    }
                }
            }
        }
    }

    public final void S0() {
        if (!glide.w_.a.m.c.L(e())) {
            glide.w_.a.m.b.g("请先连接WIFI");
            return;
        }
        ControllerService g2 = glide.r_.a.m.d.e().g();
        ControllerConnectPop controllerConnectPop = new ControllerConnectPop(e());
        controllerConnectPop.j0(new b0(g2));
        controllerConnectPop.a0();
    }

    public final void T0() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.o);
        tgScRequest.setPageSize(this.p);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h0(tgScRequest).f(b()), new e());
    }

    public final void U0(boolean z2) {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.o);
        tgScRequest.setPageSize(this.p);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h0(tgScRequest).f(b()), new f(z2));
    }

    public void V0() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setVipType2(glide.w_.a.b.b.j().getVipType2());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).a0(commonRequest), new t(this));
    }

    public final void W0(int i2) {
        if (this.k == i2) {
            return;
        }
        this.k = i2;
        this.tabHomePage.setSel(false);
        this.tabTdSc.setSel(false);
        this.tabSc.setSel(false);
        this.llHomePage.setVisibility(8);
        int i3 = this.k;
        if (i3 == 0) {
            this.tabHomePage.setSel(true);
            this.llHomePage.setVisibility(0);
        } else if (i3 == 1) {
            this.tabTdSc.setSel(true);
        }
    }

    public final void X0(String str, String str2) {
        glide.o_.a.e g2 = glide.o_.a.e.g(e());
        e();
        g2.c("android.permission.SYSTEM_ALERT_WINDOW");
        g2.d(new d0(str, str2));
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_home_page;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        M0();
        J0();
        N0();
        this.flVideoTitle.setVisibility(8);
        this.rvVideo.setVisibility(8);
        this.llVideoAndHelp.setVisibility(8);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("shouye_jiaocheng");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(a()), new o(false));
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.llGn.getLayoutParams().width = glide.w_.a.m.c.y() + glide.w_.a.m.c.i(30.0f);
        W0(0);
        this.llNotice.setVisibility(8);
        this.myHorizontalScrollView.setCoordinatorLayout(this.coordinatorLayout);
        this.rvVideo.setLayoutManager(new LinearLayoutManager(e(), 0, false));
        HomeHelpVideoAdapter homeHelpVideoAdapter = new HomeHelpVideoAdapter(R.layout.item_home_help_video, new ArrayList());
        this.m = homeHelpVideoAdapter;
        homeHelpVideoAdapter.setOnItemClickListener(new k());
        this.rvVideo.setAdapter(this.m);
        HomeVideoAdapter homeVideoAdapter = new HomeVideoAdapter(new ArrayList());
        this.s = homeVideoAdapter;
        this.vpVideo.setAdapter(homeVideoAdapter);
        this.s.d(new v());
        this.vpVideo.registerOnPageChangeCallback(new e0());
        this.vpVideo.getChildAt(0).setOverScrollMode(2);
        this.rvHelp.setLayoutManager(new LinearLayoutManager(e()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HomeRvHelpBean(R.drawable.icon_home_help_zb, "各行各业 场景搭建"));
        arrayList.add(new HomeRvHelpBean(R.drawable.icon_home_help_cy, "如何推广赚钱"));
        HomeRvHelpAdapter homeRvHelpAdapter = new HomeRvHelpAdapter(arrayList);
        this.rvHelp.setAdapter(homeRvHelpAdapter);
        homeRvHelpAdapter.setOnItemClickListener(new f0());
        this.rvCj.setLayoutManager(new GridLayoutManager(e(), 2));
        UseCjAdapter useCjAdapter = new UseCjAdapter(new ArrayList());
        this.l = useCjAdapter;
        useCjAdapter.setOnItemClickListener(new g0());
        this.rvCj.setAdapter(this.l);
        MainActivity mainActivity = (MainActivity) e();
        this.g = mainActivity.S0();
        this.tvZbYyRed.setVisibility(8);
        this.tvZbYyRed2.setVisibility(8);
        this.j.add(new glide.r_.a.q.u.a(Integer.valueOf(R.drawable.img_home_page_top), "", 1, 3000L));
        this.banner.setShowPlaceholder(true);
        this.banner.setBannerItemClickListener(new h0(mainActivity));
        this.banner.setData(this.j);
        this.viewTgTitleBg.setVisibility(8);
        this.llGn2.setVisibility(8);
        this.llTg.setVisibility(8);
        this.llZdTop.setAlpha(0.0f);
        this.mAppBarLayout.setLinearLayout(this.llHomePage);
        this.mAppBarLayout.addOnOffsetChangedListener(new i0());
        this.mAppBarLayout.setOnOpenOrCloseCallback(new j0());
        if (glide.w_.a.b.b.m()) {
            glide.w_.a.b.b.C();
        }
        this.llZbPx.setVisibility(0);
        this.llZbPx2.setVisibility(0);
        long currentTimeMillis = System.currentTimeMillis();
        glide.w_.a.m.a.b("aaac", "开始请求：");
        glide.r_.a.n.d.t = false;
        this.tvPxBtnTxt.setText("培训预约");
        this.tvPxBtnTxt2.setText("培训预约");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f(), new k0(currentTimeMillis));
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new a());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new b());
        this.smartRefreshLayout.A(false);
        this.rvTg.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScMainAdapter tgScMainAdapter = new TgScMainAdapter(new ArrayList());
        this.n = tgScMainAdapter;
        tgScMainAdapter.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.ll_user_head_name});
        this.n.setOnItemChildClickListener(new c());
        this.rvTg.setAdapter(this.n);
        TgHomeBean tgHomeBean = new TgHomeBean("金牌会员投稿-最新场景组素材", 2);
        TgHomeBean tgHomeBean2 = new TgHomeBean("金牌会员投稿-最新场景素材", 1);
        TgHomeBean tgHomeBean3 = new TgHomeBean("金牌会员投稿-最新挂件素材", 3);
        this.u.add(tgHomeBean);
        this.u.add(tgHomeBean2);
        this.u.add(tgHomeBean3);
        this.rvTgHome.setLayoutManager(new LinearLayoutManager(e()));
        HomeTgAdapter homeTgAdapter = new HomeTgAdapter(new ArrayList());
        this.w = homeTgAdapter;
        homeTgAdapter.addChildClickViewIds(new int[]{R.id.tv_tg_type_look});
        this.w.setOnItemChildClickListener(new d());
        this.rvTgHome.setAdapter(this.w);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void kefuMsg(KefuMsgEventBean kefuMsgEventBean) {
        if (kefuMsgEventBean.type != 0 || TextUtils.isEmpty(kefuMsgEventBean.msg)) {
            return;
        }
        try {
            new JSONObject(kefuMsgEventBean.msg).optInt("unreadTotalNum");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        glide.w_.a.m.a.c("onActivityResult0");
        if (i2 != this.A || intent == null) {
            return;
        }
        String string = intent.getExtras().getString("qr_scan_result");
        if (string.contains("易创相机遥控器")) {
            glide.r_.a.i.a.g = 2;
        } else if (string.contains("易创相机控制器")) {
            glide.r_.a.i.a.g = 1;
        }
        if (string.contains("djw")) {
            String[] split = string.split(";");
            if (split[1].contains("Ip")) {
                String substring = split[1].substring(split[1].indexOf(":") + 1, split[1].length());
                glide.w_.a.m.i.m("live_ip", substring);
                CameraActivity.z1(e(), substring);
                return;
            }
            return;
        }
        if (!string.contains("Ip")) {
            ControllerService g2 = glide.r_.a.m.d.e().g();
            if (g2 != null && g2.v() == 2 && g2.x() == 3) {
                glide.w_.a.m.b.f("您已连接遥控器");
                return;
            }
            String[] split2 = string.split(";");
            if (split2[0].contains("UID") && split2[1].contains("Type") && split2[2].contains("TaibenId")) {
                String substring2 = split2[0].substring(split2[0].indexOf(":") + 1, split2[0].length());
                String substring3 = split2[1].substring(split2[1].indexOf(":") + 1, split2[1].length());
                String substring4 = split2[2].substring(split2[2].indexOf(":") + 1, split2[2].length());
                glide.w_.a.b.b.J(substring2);
                O0(substring3, substring4);
                return;
            }
            return;
        }
        if (glide.r_.a.p.r.s().C()) {
            glide.r_.a.p.r.s().I();
        }
        ControllerService g3 = glide.r_.a.m.d.e().g();
        if (g3 != null && g3.v() == 2 && g3.x() == 3) {
            glide.w_.a.m.b.f("您已连接遥控器提词");
            return;
        }
        String[] split3 = string.split(";");
        if (split3[0].contains("UID") && split3[2].contains("Type") && split3[3].contains("TaibenId")) {
            String substring5 = split3[0].substring(split3[0].indexOf(":") + 1, split3[0].length());
            String substring6 = split3[2].substring(split3[2].indexOf(":") + 1, split3[2].length());
            String substring7 = split3[3].substring(split3[3].indexOf(":") + 1, split3[3].length());
            glide.w_.a.b.b.J(substring5);
            glide.r_.a.p.p.m().v(Integer.parseInt(substring6), Integer.parseInt(substring7));
        }
        if (split3[1].contains("Ip")) {
            glide.w_.a.m.i.m("live_ip", split3[1].substring(split3[1].indexOf(":") + 1, split3[1].length()));
            glide.r_.a.m.d e2 = glide.r_.a.m.d.e();
            e2.m((MyActivity) e());
            e2.p(2);
            e2.o(false);
            if (string.contains("djw")) {
                e2.o(true);
            }
            ((MyActivity) e()).G();
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.b("aaat", "HomePageFragment2_onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        L0();
        if (!this.x) {
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("tougao_tuijian_show");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(a()), new q(false));
        }
        if (!TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId())) {
            this.tvZbpxTitle.setText("我的老师");
        }
        this.ivOpenGuide.setVisibility(8);
        if (glide.r_.a.r.a.a().b()) {
            this.ivOpenGuide.setVisibility(0);
        }
        int i2 = this.z + 1;
        this.z = i2;
        if (i2 > 1) {
            glide.w_.a.m.a.b("aaat", "首页onResumeCunt:" + this.z);
            MainActivity mainActivity = (MainActivity) e();
            if (mainActivity != null) {
                mainActivity.Z0();
            }
        }
        this.tvPsp.setText("拍视频");
        MainActivity.S = false;
        PtVipBean ptVipBean2 = new PtVipBean();
        ptVipBean2.setKey123("shenhe_account");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean2).f(a()), new r(false));
        this.t = false;
        if (glide.w_.a.b.b.m()) {
            K0();
        } else {
            PtVipBean ptVipBean3 = new PtVipBean();
            ptVipBean3.setKey123("xx_kg");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean3), new s());
        }
        if (glide.w_.a.b.b.n()) {
            V0();
        }
        q.a.a.c.c().l(new y0());
    }

    @OnClick({R.id.rl_btn_start_sb, R.id.tab_home_page, R.id.tab_td_sc, R.id.tab_sc, R.id.tab_sc_qsy, R.id.rl_btn_video_shooting, R.id.ll_zb_px, R.id.ll_btn_qr_scan, R.id.ll_notice, R.id.fl_ai_tc, R.id.ll_yqm, R.id.iv_open_guide, R.id.iv_hb_cj, R.id.tv_all_video, R.id.tv_sq_tg, R.id.ll_top_psp, R.id.ll_top_kzb, R.id.ll_btn_qr_scan2, R.id.ll_zb_px2, R.id.fl_tg_title, R.id.ll_pm_bj})
    public void onViewClicked(View view) {
        if (glide.w_.a.m.c.F().booleanValue()) {
            return;
        }
        switch (view.getId()) {
            case R.id.fl_ai_tc /* 2131362141 */:
            case R.id.iv_hb_cj /* 2131362524 */:
            case R.id.ll_notice /* 2131363266 */:
            case R.id.ll_pm_bj /* 2131363315 */:
            case R.id.ll_top_kzb /* 2131363504 */:
            case R.id.ll_top_psp /* 2131363505 */:
            case R.id.ll_yqm /* 2131363539 */:
            case R.id.ll_zb_px /* 2131363549 */:
            case R.id.ll_zb_px2 /* 2131363550 */:
            case R.id.rl_btn_start_sb /* 2131363850 */:
            case R.id.rl_btn_video_shooting /* 2131363851 */:
            case R.id.tab_sc_qsy /* 2131364221 */:
                if (!glide.w_.a.b.b.n()) {
                    LoginActivity.i0(e(), 3);
                    return;
                }
                break;
        }
        switch (view.getId()) {
            case R.id.fl_ai_tc /* 2131362141 */:
                TaibenLibraryActivity.F(e());
                return;
            case R.id.fl_tg_title /* 2131362271 */:
                if (e() instanceof MainActivity) {
                    ((MainActivity) e()).x1();
                    return;
                }
                return;
            case R.id.iv_hb_cj /* 2131362524 */:
                HbCjActivity.H(e());
                return;
            case R.id.iv_open_guide /* 2131362612 */:
                TipPop tipPop = new TipPop(e());
                tipPop.l0("是否需要重新开启新手指引，如果开启，进直播间会重新显示新手指引相关界面");
                tipPop.i0("开启");
                tipPop.p0(new x());
                tipPop.a0();
                return;
            case R.id.ll_btn_qr_scan /* 2131363034 */:
            case R.id.ll_btn_qr_scan2 /* 2131363035 */:
                new glide.w_.a.m.k(e()).g(new a0(), false);
                return;
            case R.id.ll_notice /* 2131363266 */:
                if (TextUtils.isEmpty(this.h) || !this.h.startsWith("htt")) {
                    return;
                }
                WebViewActivity.d0(e(), "我接收的通知", this.h, true);
                return;
            case R.id.ll_pm_bj /* 2131363315 */:
                if (!glide.w_.a.b.b.t()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.U);
                    return;
                }
                PmBjHelpTipPop pmBjHelpTipPop = new PmBjHelpTipPop(e());
                pmBjHelpTipPop.e0(new w());
                pmBjHelpTipPop.a0();
                return;
            case R.id.ll_top_kzb /* 2131363504 */:
            case R.id.rl_btn_start_sb /* 2131363850 */:
                ShootSelSceneActivity.M(e(), 1);
                return;
            case R.id.ll_top_psp /* 2131363505 */:
                ShootSelSceneActivity.M(e(), 2);
                return;
            case R.id.ll_yqm /* 2131363539 */:
                if (TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId())) {
                    InvitationCodeFillPop invitationCodeFillPop = new InvitationCodeFillPop(e());
                    invitationCodeFillPop.g0(new z());
                    invitationCodeFillPop.a0();
                    return;
                } else {
                    PtVipBean ptVipBean = new PtVipBean();
                    ptVipBean.setKey123("wdtdz_tz_kg_yc");
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new y());
                    return;
                }
            case R.id.ll_zb_px /* 2131363549 */:
            case R.id.ll_zb_px2 /* 2131363550 */:
                HomeVideoBean homeVideoBean = null;
                Iterator it = this.m.getData().iterator();
                while (true) {
                    if (it.hasNext()) {
                        HomeVideoBean homeVideoBean2 = (HomeVideoBean) it.next();
                        if (!TextUtils.isEmpty(homeVideoBean2.getTxt()) && !TextUtils.isEmpty(homeVideoBean2.getCoverTan())) {
                            homeVideoBean = homeVideoBean2;
                        }
                    }
                }
                if (homeVideoBean == null) {
                    glide.w_.a.m.b.f("暂无培训~");
                    return;
                } else {
                    if (e() instanceof MainActivity) {
                        ((MainActivity) e()).s1(homeVideoBean, false);
                        return;
                    }
                    return;
                }
            case R.id.rl_btn_video_shooting /* 2131363851 */:
                if (MainActivity.S) {
                    ScTgShenHeActivity.J(e());
                    return;
                } else {
                    ShootSelSceneActivity.M(e(), 2);
                    return;
                }
            case R.id.tab_home_page /* 2131364211 */:
                W0(0);
                return;
            case R.id.tab_sc /* 2131364220 */:
                if (e() instanceof MainActivity) {
                    ((MainActivity) e()).A1();
                    return;
                }
                return;
            case R.id.tab_sc_qsy /* 2131364221 */:
                QsyActivity.K(e());
                return;
            case R.id.tab_td_sc /* 2131364227 */:
                if (e() instanceof MainActivity) {
                    ((MainActivity) e()).w1();
                    return;
                }
                return;
            case R.id.tv_all_video /* 2131364313 */:
                if (glide.w_.a.b.b.n()) {
                    HomeVideoAllActivity.K(e(), this.tvVideoTitle.getText().toString());
                    return;
                } else {
                    LoginActivity.i0(e(), 3);
                    return;
                }
            case R.id.tv_sq_tg /* 2131365408 */:
                this.mAppBarLayout.a();
                return;
            default:
                return;
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void syTcBannerEvent(n0 n0Var) {
        if (!glide.w_.a.m.i.a("close_sy_tc_banner")) {
            J0();
            return;
        }
        glide.r_.a.q.u.a aVar = new glide.r_.a.q.u.a(Integer.valueOf(R.drawable.img_home_page_top), "", 1, 3000L);
        this.j.clear();
        this.j.add(aVar);
        this.banner.setData(this.j);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tabChange(glide.r_.a.d.p pVar) {
        pVar.a().equals("tab_change");
    }
}
