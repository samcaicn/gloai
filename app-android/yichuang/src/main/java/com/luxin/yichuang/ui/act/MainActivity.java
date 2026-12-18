package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.DaiLiShanInfo;
import com.luxin.yichuang.bean.EwmBean;
import com.luxin.yichuang.bean.GameFileBean;
import com.luxin.yichuang.bean.GameInfoBean;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.KeFuConfigInfoBean;
import com.luxin.yichuang.bean.LiveDrainageBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.bean.PathAndThumbnail;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.VipFunctionBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.pop.EwmPop;
import com.luxin.yichuang.pop.GoodsShowSharePop;
import com.luxin.yichuang.pop.HomeVideoShareInfoPop;
import com.luxin.yichuang.pop.InvitationCodeFillPop;
import com.luxin.yichuang.pop.LiveDrainagePop;
import com.luxin.yichuang.pop.SharePop;
import com.luxin.yichuang.pop.YqPtVipTipPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.fragment.HomePageFragment;
import com.luxin.yichuang.ui.fragment.MaterialCenterFragment1;
import com.luxin.yichuang.ui.fragment.MaterialTgFragment;
import com.luxin.yichuang.ui.fragment.MeFragment;
import com.luxin.yichuang.ui.fragment.UseHelpFragment;
import com.luxin.yichuang.view.MainMenuTab;
import com.six.common.adapter.MainFragmentAdapter;
import com.six.common.app.CommonApp;
import com.six.common.bean.ShareInfoBean;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoScrollViewPager;
import com.tencent.mm.opensdk.modelbiz.WXOpenCustomerServiceChat;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import glide.r_.a.d.s0;
import glide.r_.a.p.z;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MainActivity extends MyActivity {
    public static boolean S;
    public static long T;
    public static boolean U;
    public static boolean V;
    public static boolean W;
    public static String X;
    public static String Y;
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public GameFileBean E;
    public HomeVideoShareInfoPop F;
    public GoodsShowSharePop G;
    public MaterialTgFragment H;
    public int I;
    public long J;
    public long K;
    public long M;
    public boolean N;
    public int O;
    public int P;
    public long R;
    public String[] i;
    public int[] j;
    public glide.w_.a.m.k k;
    public glide.w_.a.g.c l;
    public MeFragment m;
    public glide.r_.a.p.f n;
    public TipPop o;
    public List<Fragment> p;
    public UseHelpFragment q;
    public TipPop r;
    public MaterialCenterFragment1 s;
    public FragmentManager t;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;
    public MainFragmentAdapter u;
    public int v;

    @BindView(R.id.view_pager)
    public NoScrollViewPager viewPager;
    public HomePageFragment w;
    public boolean x;
    public boolean y;
    public int z;
    public final List<String> L = new ArrayList();
    public final Runnable Q = new b0();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MainActivity.this.n != null && MainActivity.this.n.g()) {
                MainActivity.this.n.h();
            }
            MainActivity.this.L0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends glide.w_.a.g.e {
        public final /* synthetic */ boolean a;

        public a0(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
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
            if (this.a) {
                var r0 = MainActivity.this;
                r0.l();
                LmZbActivity.n6(r0);
            } else {
                var r02 = MainActivity.this;
                r02.l();
                LmZbActivity.m6(r02);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ Activity a;

        public b(Activity activity) {
            this.a = activity;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        @Override // java.lang.Runnable
        public void run() {
            Activity activity = this.a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            var r0 = MainActivity.this;
            r0.l();
            String b = glide.w_.a.m.g.b(r0);
            glide.w_.a.m.a.b("aaat", "onResume_strMsg:" + b);
            if (TextUtils.isEmpty(b) || TextUtils.equals(glide.w_.a.b.a.d, b)) {
                return;
            }
            if (b.contains("#yichuang_shop#")) {
                if (MainActivity.this.G == null) {
                    MainActivity.this.G = new GoodsShowSharePop(this.a);
                }
                MainActivity.this.G.g0(b);
            }
            if (b.contains("#YiChuang#")) {
                if (MainActivity.this.F == null) {
                    MainActivity.this.F = new HomeVideoShareInfoPop(this.a);
                }
                MainActivity.this.F.i0(b);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 implements Runnable {
        public b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MainActivity.this.O > 1) {
                int unused = MainActivity.this.P;
                int unused2 = MainActivity.this.P;
            } else {
                if (MainActivity.this.P == 24) {
                    MainActivity.this.n1(108);
                }
                if (MainActivity.this.P == 25) {
                    MainActivity.this.n1(109);
                }
            }
            MainActivity.this.O = 0;
            MainActivity.this.N = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<KeFuConfigInfoBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<KeFuConfigInfoBean> baseObjectResponse) {
            KeFuConfigInfoBean data = baseObjectResponse.getData();
            var r5 = MainActivity.this;
            r5.l();
            IWXAPI createWXAPI = WXAPIFactory.createWXAPI((Context) r5, glide.w_.a.b.a.k);
            if (!createWXAPI.isWXAppInstalled()) {
                glide.w_.a.m.b.f("请先安装微信!");
                return;
            }
            if (createWXAPI.getWXAppSupportAPI() < 671090490) {
                glide.w_.a.m.b.f("您的微信版本过低,请更新微信版本");
                return;
            }
            WXOpenCustomerServiceChat.Req req = new WXOpenCustomerServiceChat.Req();
            req.corpId = glide.w_.a.b.a.t;
            glide.w_.a.m.a.b("aaae", " keFuConfigInfoBean.getUrl():" + data.getUrl());
            req.url = data.getUrl();
            createWXAPI.sendReq(req);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 extends BaseObserver<BaseObjectResponse<List<GameInfoBean>>> {
        public c0(MainActivity mainActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<GameInfoBean>> baseObjectResponse) {
            glide.r_.a.g.b.b(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<EwmBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BasePopupWindow.d {
            public a() {
            }

            public void onDismiss() {
                MainActivity.W = true;
                if (MainActivity.this.w != null) {
                    MainActivity.this.w.Q0();
                }
            }
        }

        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MainActivity.W = true;
            if (MainActivity.this.w != null) {
                MainActivity.this.w.Q0();
            }
            MainActivity.this.t1();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<EwmBean> baseObjectResponse) {
            if (MainActivity.this.tabLayout == null) {
                return;
            }
            EwmBean data = baseObjectResponse.getData();
            boolean z = (TextUtils.isEmpty(data.getLuqunErweima()) || TextUtils.isEmpty(data.getLuqunWenan()) || TextUtils.isEmpty(data.getLuqunWenan1())) ? false : true;
            if (data.getErweimaKaiguan() != 0) {
                z = false;
            }
            if (data.getErweimaKaiguanFront() != 0) {
                z = false;
            }
            if (!z) {
                MainActivity.W = true;
                if (MainActivity.this.w != null) {
                    MainActivity.this.w.Q0();
                    return;
                }
                return;
            }
            var r0 = MainActivity.this;
            r0.l();
            EwmPop ewmPop = new EwmPop(r0);
            ewmPop.f0(data, false);
            ewmPop.S(new a());
            ewmPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MainActivity.W = true;
            if (MainActivity.this.w != null) {
                MainActivity.this.w.Q0();
            }
            MainActivity.this.t1();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public d0() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            try {
                for (PtVipBean ptVipBean : baseObjectResponse.getData()) {
                    if (TextUtils.equals("tanchuang_jiange", ptVipBean.getKey123())) {
                        MainActivity.this.z = Integer.parseInt(ptVipBean.getValue123());
                    }
                    if (TextUtils.equals("tanchuang_jiange_fisrt", ptVipBean.getKey123())) {
                        MainActivity.this.A = Integer.parseInt(ptVipBean.getValue123());
                    }
                }
                glide.w_.a.m.a.b("getConfigNew", "弹窗间隔：" + MainActivity.this.z);
                glide.w_.a.m.a.b("getConfigNew", "注册间隔：" + MainActivity.this.A);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ glide.w_.a.d.e a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<UserOneBean>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                e eVar = e.this;
                MainActivity.this.a0(eVar.a);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
                MainActivity mainActivity = MainActivity.this;
                if (mainActivity.tabLayout == null) {
                    return;
                }
                mainActivity.x = false;
                UserBean data = baseObjectResponse.getData().getData();
                glide.w_.a.m.a.c("user:" + data.toString());
                glide.w_.a.m.a.c("update:" + (glide.w_.a.b.b.j().equals(data) ^ true));
                glide.w_.a.b.b.N(data);
                e eVar = e.this;
                MainActivity.this.a0(eVar.a);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                e eVar = e.this;
                MainActivity.this.a0(eVar.a);
            }
        }

        public e(glide.w_.a.d.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MainActivity.this.tabLayout == null) {
                return;
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(MainActivity.this.j()), new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends BaseObserver<BaseObjectResponse<Integer>> {
        public e0(MainActivity mainActivity, boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (baseObjectResponse.getData().intValue() == 1) {
                glide.w_.a.b.b.l = true;
            } else {
                glide.w_.a.b.b.l = false;
            }
            glide.w_.a.m.a.b("aatt", "当前是否使用相芯_AppConfigManager.isUseXx：" + glide.w_.a.b.b.l);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<Boolean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements InvitationCodeFillPop.c {

            /* renamed from: com.luxin.yichuang.ui.act.MainActivity$f$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0051a implements glide.w_.a.i.b.a {
                public C0051a(a aVar) {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    glide.w_.a.m.a.b("aaat", "会弹邀请码填写成功的弹窗，关闭弹窗的时候请求是否弹名数家弹窗：");
                    q.a.a.c.c().l(new glide.w_.a.d.e(1));
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
            /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
            @Override // com.luxin.yichuang.pop.InvitationCodeFillPop.c
            public void a(InvitationInfoBean invitationInfoBean) {
                if (invitationInfoBean == null) {
                    glide.w_.a.m.b.f("操作成功");
                    q.a.a.c.c().l(new glide.w_.a.d.e(1));
                    return;
                }
                if (TextUtils.isEmpty(invitationInfoBean.getStr())) {
                    q.a.a.c.c().l(new glide.w_.a.d.e(1));
                    var r0 = MainActivity.this;
                    r0.l();
                    new YqPtVipTipPop(r0).a0();
                    return;
                }
                var r2 = MainActivity.this;
                r2.l();
                TipPop tipPop = new TipPop(r2);
                tipPop.q0("操作成功");
                tipPop.l0(invitationInfoBean.getStr());
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new C0051a(this));
                tipPop.a0();
            }
        }

        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MainActivity.this.u1();
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Boolean> baseObjectResponse) {
            boolean booleanValue = baseObjectResponse.getData().booleanValue();
            glide.w_.a.m.a.b("aaat", "是需要弹邀请码的窗口：" + baseObjectResponse.getData());
            boolean z = true;
            if (booleanValue && TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId()) && !glide.w_.a.m.i.b("is_show_invitation_code_fill_pop", false)) {
                var r2 = MainActivity.this;
                r2.l();
                InvitationCodeFillPop invitationCodeFillPop = new InvitationCodeFillPop(r2);
                invitationCodeFillPop.g0(new a());
                invitationCodeFillPop.a0();
                glide.w_.a.m.i.j("is_show_invitation_code_fill_pop", true);
            } else {
                z = false;
            }
            if (z) {
                return;
            }
            glide.w_.a.m.a.b("aaat", "不显示邀请码弹窗，直接请求名数家弹窗");
            MainActivity.this.u1();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 extends BaseObserver<BaseObjectResponse<DaiLiShanInfo>> {
        public f0(MainActivity mainActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<DaiLiShanInfo> baseObjectResponse) {
            MainActivity.X = baseObjectResponse.getData().getLogo();
            MainActivity.Y = baseObjectResponse.getData().getName();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<UserOneBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a(g gVar) {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                glide.w_.a.b.b.L(0);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public g(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        /* JADX WARN: Type inference failed for: r8v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            if (data == null) {
                return;
            }
            String phone = data.getPhone();
            String U0 = MainActivity.this.U0(data);
            if (!TextUtils.isEmpty(U0) && TextUtils.equals(U0, "普通VIP")) {
                var r8 = MainActivity.this;
                r8.l();
                new YqPtVipTipPop(r8).a0();
                glide.w_.a.b.b.L(0);
                return;
            }
            String str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n会员有效期：" + U0 + "\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
            if (!TextUtils.isEmpty(U0) && TextUtils.equals(U0, "金牌会员")) {
                str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为金牌会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
            }
            if (!TextUtils.isEmpty(U0) && TextUtils.equals(U0, "特惠会员")) {
                str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为特惠会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
            }
            if (!TextUtils.isEmpty(U0) && TextUtils.equals(U0, "特供会员")) {
                str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为特供会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
            }
            if (TextUtils.isEmpty(phone) || TextUtils.isEmpty(U0)) {
                return;
            }
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), str2.indexOf(phone), str2.indexOf(phone) + phone.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), str2.indexOf(U0), str2.indexOf(U0) + U0.length(), 18);
            if (MainActivity.this.r == null) {
                MainActivity mainActivity = MainActivity.this;
                var r0 = MainActivity.this;
                r0.l();
                mainActivity.r = new TipPop(r0);
                TipPop tipPop = MainActivity.this.r;
                tipPop.g0();
                tipPop.r0();
                tipPop.q0("会员激活成功");
                tipPop.l0(spannableString);
                tipPop.h0("我知道了");
                tipPop.p0(new a(this));
            }
            MainActivity.this.r.l0(spannableString);
            if (MainActivity.this.r.o()) {
                return;
            }
            MainActivity.this.r.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public g0(MainActivity mainActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            boolean z = baseObjectResponse.getData().getVip() == 1;
            boolean z2 = baseObjectResponse.getData().getVipType2() == 1;
            boolean z3 = baseObjectResponse.getData().getVipType2() == 3;
            boolean z4 = baseObjectResponse.getData().getVipType2() == 5;
            boolean z5 = baseObjectResponse.getData().getVipType2() == 6;
            boolean z6 = baseObjectResponse.getData().getIsTimeOut() == 0;
            boolean z7 = baseObjectResponse.getData().getTiYanOut() == 0;
            glide.w_.a.b.b.a = z;
            glide.w_.a.b.b.b = z2;
            glide.w_.a.b.b.c = z4;
            glide.w_.a.b.b.d = z5;
            glide.w_.a.b.b.e = z3;
            glide.w_.a.b.b.f416f = z6;
            glide.w_.a.b.b.g = z7;
            glide.w_.a.b.b.h = baseObjectResponse.getData().getDaoruTimeOutTy();
            glide.w_.a.b.b.i = baseObjectResponse.getData().getDaoruTimeOutPt();
            glide.w_.a.m.a.b("aaat", "直播端请求，是否超级会员：" + z + "，是否特供会员：" + z4 + "，是否特惠会员：" + z2 + "，是否特邀会员：" + z3 + "，是否在体验期：" + z6);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.w_.a.i.b.a {
        public h() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            MainActivity.this.E1(true);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            ControllerService s = MyApp.q().s();
            if (s != null) {
                s.C(505);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 extends BaseObserver<BaseObjectResponse<List<VipFunctionBean>>> {
        public h0(MainActivity mainActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipFunctionBean>> baseObjectResponse) {
            glide.r_.a.g.e.a(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<BgBean>> {
        public i(MainActivity mainActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i0 {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<GameFileBean>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<GameFileBean> baseObjectResponse) {
            glide.r_.a.g.b.a(baseObjectResponse.getData());
            MainActivity.this.E = baseObjectResponse.getData();
            if (glide.w_.a.m.i.d("game_file_ver", 0) < MainActivity.this.E.getVersion()) {
                glide.w_.a.m.a.b("aaat", "游戏文件版本比服务器的低，开始清理原有数据，加载新的数据：");
                glide.r_.a.n.g.h.b().a();
                glide.r_.a.n.g.j.b().a();
            }
            MainActivity.this.I = 0;
            MainActivity.this.g1();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ TemplateEntity d;
        public final /* synthetic */ List e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {
            public final /* synthetic */ List a;
            public final /* synthetic */ int[] b;

            /* renamed from: com.luxin.yichuang.ui.act.MainActivity$k$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0052a implements z.g {
                public final /* synthetic */ BgBean a;

                public C0052a(BgBean bgBean) {
                    this.a = bgBean;
                }

                @Override // glide.r_.a.p.z.g
                public void a(String str) {
                    glide.w_.a.m.a.f("aaat", "当前背景处理剩余" + a.this.b[0]);
                    int[] iArr = a.this.b;
                    iArr[0] = iArr[0] + (-1);
                    if (iArr[0] == 0) {
                        glide.w_.a.m.a.f("aaat", "背景全部处理完成");
                    }
                }

                @Override // glide.r_.a.p.z.g
                public void onSuccess(String str) {
                    glide.w_.a.m.a.f("aaat", "当前背景处理剩余" + a.this.b[0]);
                    this.a.setBgThumbnailUrl(str);
                    a aVar = a.this;
                    int[] iArr = aVar.b;
                    iArr[0] = iArr[0] - 1;
                    if (iArr[0] == 0) {
                        k kVar = k.this;
                        kVar.d.setBgBeanJson(glide.w_.a.m.f.a(kVar.e));
                        if (TextUtils.isEmpty(k.this.d.getTemplateThumbnailUrl())) {
                            k kVar2 = k.this;
                            kVar2.d.setTemplateThumbnailUrl(((BgBean) kVar2.e.get(0)).getBgThumbnailUrl());
                        }
                        glide.w_.a.m.a.f("aaat", "背景数据库更新了");
                        glide.r_.a.n.g.s.i().H(k.this.d);
                        glide.w_.a.m.a.f("aaat", "背景全部处理完成");
                        ControllerService s = MyApp.q().s();
                        if (s != null && s.v() == 1 && s.x() == 3) {
                            s.D("Z05" + glide.w_.a.m.f.a(k.this.d));
                        }
                    }
                }
            }

            public a(List list, int[] iArr) {
                this.a = list;
                this.b = iArr;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MainActivity] */
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                glide.w_.a.m.a.b("aaat", "Thread_run:");
                for (BgBean bgBean : this.a) {
                    var r2 = MainActivity.this;
                    r2.l();
                    glide.r_.a.p.z.b(r2, bgBean.getBgPath(), new C0052a(bgBean));
                }
            }
        }

        public k(TemplateEntity templateEntity, List list) {
            this.d = templateEntity;
            this.e = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.b("aaat", "checkFile——onError:");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            glide.w_.a.m.a.b("aaat", "不存在的缩略图数量:" + data.size());
            if (data.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : data) {
                    if (TextUtils.equals(str2, this.d.getTemplateThumbnailUrl())) {
                        this.d.setTemplateThumbnailUrl("");
                    }
                    for (BgBean bgBean : this.e) {
                        if (TextUtils.isEmpty(bgBean.getBgThumbnailUrl()) || TextUtils.equals(str2, bgBean.getBgThumbnailUrl())) {
                            bgBean.setBgThumbnailUrl("");
                            if (!arrayList.contains(bgBean)) {
                                arrayList.add(bgBean);
                            }
                        }
                    }
                }
                glide.w_.a.m.a.b("aaat", "needRefreshBgList.size():" + arrayList.size());
                int[] iArr = {0};
                iArr[0] = arrayList.size();
                new a(arrayList, iArr).start();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.b("aaat", "checkFile——onSuccessNoData:");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(l lVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements i0 {
            public final /* synthetic */ List a;
            public final /* synthetic */ Map b;

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a extends Thread {

                /* renamed from: com.luxin.yichuang.ui.act.MainActivity$l$b$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0053a implements z.g {
                    public final /* synthetic */ int[] a;
                    public final /* synthetic */ Map b;
                    public final /* synthetic */ String c;
                    public final /* synthetic */ String d;

                    public C0053a(int[] iArr, Map map, String str, String str2) {
                        this.a = iArr;
                        this.b = map;
                        this.c = str;
                        this.d = str2;
                    }

                    @Override // glide.r_.a.p.z.g
                    public void a(String str) {
                        glide.w_.a.m.a.b("aaau", "msg:" + str);
                        int[] iArr = this.a;
                        iArr[0] = iArr[0] + (-1);
                        glide.w_.a.m.a.f("testhehe", "当前挂件处理剩余" + this.a[0]);
                        this.b.put(this.c, this.d);
                        if (this.a[0] == 0) {
                            glide.w_.a.m.a.f("aaau", "挂件全部处理完成");
                            MainActivity.this.X0(this.b);
                        }
                    }

                    @Override // glide.r_.a.p.z.g
                    public void onSuccess(String str) {
                        this.a[0] = r0[0] - 1;
                        glide.w_.a.m.a.f("testhehe", "当前挂件处理剩余" + this.a[0]);
                        this.b.put(this.c, str);
                        if (this.a[0] == 0) {
                            glide.w_.a.m.a.f("aaau", "挂件全部处理完成");
                            MainActivity.this.X0(this.b);
                        }
                    }
                }

                public a() {
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    glide.w_.a.m.a.b("aaau", "gjNoThumbnailUrlList.size():" + MainActivity.this.L.size());
                    for (String str : MainActivity.this.L) {
                        for (PathAndThumbnail pathAndThumbnail : b.this.a) {
                            String path = pathAndThumbnail.getPath();
                            String thumbnail = pathAndThumbnail.getThumbnail();
                            if (TextUtils.equals(str, thumbnail)) {
                                b.this.b.put(path, thumbnail);
                            }
                        }
                    }
                    glide.w_.a.m.a.b("aaau", "needUploadPathAndSltMap.size():" + b.this.b.size());
                    int[] iArr = {0};
                    iArr[0] = b.this.b.size();
                    if (b.this.b.size() == 0) {
                        glide.r_.a.p.z.a = false;
                        MainActivity.this.q1("刷新成功");
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : b.this.b.entrySet()) {
                        String str2 = (String) entry.getKey();
                        glide.r_.a.p.z.b(MainActivity.this, str2, new C0053a(iArr, linkedHashMap, str2, (String) entry.getValue()));
                    }
                }
            }

            public b(List list, Map map) {
                this.a = list;
                this.b = map;
            }

            @Override // com.luxin.yichuang.ui.act.MainActivity.i0
            public void a() {
                new a().start();
            }
        }

        public l() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (glide.r_.a.p.z.a) {
                return;
            }
            glide.r_.a.p.z.a = true;
            glide.w_.a.m.a.b("aaau", "gj:");
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator<TemplateEntity> it = glide.r_.a.n.g.s.i().m().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) glide.w_.a.m.f.c().fromJson(it.next().getBgBeanJson(), new a(this).getType())).iterator();
                while (it2.hasNext()) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : ((BgBean) it2.next()).getRelevancePendantBeanList()) {
                        String pendantBgPath = relevancePendantBean.getPendantBgPath();
                        String thumbnailUrl = relevancePendantBean.getThumbnailUrl();
                        if (TextUtils.isEmpty(thumbnailUrl)) {
                            linkedHashMap.put(pendantBgPath, "");
                        } else if (!thumbnailUrl.startsWith("http://vw.ws1221") && !thumbnailUrl.startsWith("http://mohevideo")) {
                            if (!arrayList.contains(thumbnailUrl)) {
                                arrayList.add(thumbnailUrl);
                            }
                            arrayList2.add(new PathAndThumbnail(pendantBgPath, thumbnailUrl));
                        }
                    }
                }
            }
            for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.g.n.c().f()) {
                String pendantBgPath2 = pendantCustomEntity.getPendantBgPath();
                String thumbnailUrl2 = pendantCustomEntity.getThumbnailUrl();
                if (!TextUtils.isEmpty(thumbnailUrl2)) {
                    if (thumbnailUrl2.startsWith("http://vw.ws1221") || thumbnailUrl2.startsWith("http://mohevideo")) {
                        linkedHashMap.put(pendantBgPath2, "");
                    } else {
                        if (!arrayList.contains(thumbnailUrl2)) {
                            arrayList.add(thumbnailUrl2);
                        }
                        arrayList2.add(new PathAndThumbnail(pendantBgPath2, thumbnailUrl2));
                    }
                }
            }
            int size = arrayList.size();
            glide.w_.a.m.a.b("aaau", "sltSize:" + size);
            glide.w_.a.m.a.b("aaau", "pathAndThumbnails.size():" + arrayList2.size());
            ArrayList arrayList3 = new ArrayList();
            if (size > 100) {
                int i = size / 100;
                int i2 = size % 100;
                glide.w_.a.m.a.b("aaau", "multiple:" + i);
                glide.w_.a.m.a.b("aaau", "remainder:" + i2);
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = i3 * 100;
                    arrayList3.add(new ArrayList(arrayList.subList(i4, i4 + 100)));
                }
                if (i2 > 0) {
                    arrayList3.add(new ArrayList(arrayList.subList(i * 100, size)));
                }
            } else {
                arrayList3.add(arrayList);
            }
            MainActivity.this.L.clear();
            MainActivity.this.M0(arrayList3, new b(arrayList2, linkedHashMap));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TypeToken<List<BgBean>> {
        public m(MainActivity mainActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ List d;
        public final /* synthetic */ i0 e;

        public n(List list, i0 i0Var) {
            this.d = list;
            this.e = i0Var;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.b("aaau", "checkFile——onError:");
            this.d.remove(0);
            MainActivity.this.M0(this.d, this.e);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            glide.w_.a.m.a.b("aaau", "不存在的缩略图数量:" + data.size());
            glide.w_.a.m.a.b("aaau", "sltUrlListAll.size():" + this.d.size());
            if (data.size() > 0) {
                MainActivity.this.L.addAll(data);
            }
            glide.w_.a.m.a.b("aaau", "onSuccessHaveData_gjNoThumbnailUrlList.size():" + MainActivity.this.L.size());
            this.d.remove(0);
            MainActivity.this.M0(this.d, this.e);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.b("aaau", "checkFile——onSuccessNoData:");
            this.d.remove(0);
            MainActivity.this.M0(this.d, this.e);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(o oVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(o oVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements z.g {
            public final /* synthetic */ BgBean a;
            public final /* synthetic */ int[] b;
            public final /* synthetic */ TemplateEntity c;
            public final /* synthetic */ List d;
            public final /* synthetic */ List e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int[] f112f;
            public final /* synthetic */ int[] g;

            public c(BgBean bgBean, int[] iArr, TemplateEntity templateEntity, List list, List list2, int[] iArr2, int[] iArr3) {
                this.a = bgBean;
                this.b = iArr;
                this.c = templateEntity;
                this.d = list;
                this.e = list2;
                this.f112f = iArr2;
                this.g = iArr3;
            }

            @Override // glide.r_.a.p.z.g
            public void a(String str) {
                glide.w_.a.m.a.b("aaat", this.a.getBgName() + "上传失败：" + str);
                StringBuilder sb = new StringBuilder();
                sb.append("当前背景处理剩余");
                sb.append(this.b[0]);
                glide.w_.a.m.a.f("testhehe", sb.toString());
                int[] iArr = this.b;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "背景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f112f[0], this.b[0], this.g[0]);
            }

            @Override // glide.r_.a.p.z.g
            public void onSuccess(String str) {
                glide.w_.a.m.a.b("aaat", this.a.getBgName() + "上传成功：" + str);
                StringBuilder sb = new StringBuilder();
                sb.append("当前背景处理剩余");
                sb.append(this.b[0]);
                glide.w_.a.m.a.f("testhehe", sb.toString());
                this.a.setBgThumbnailUrl(str);
                this.c.setBgBeanJson(glide.w_.a.m.f.a(this.d));
                glide.w_.a.m.a.f("testhehe", "背景数据库更新了");
                glide.r_.a.n.g.s.i().H(this.c);
                int[] iArr = this.b;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "背景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f112f[0], this.b[0], this.g[0]);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d implements z.g {
            public final /* synthetic */ BgBean.ProductBean a;
            public final /* synthetic */ TemplateEntity b;
            public final /* synthetic */ List c;
            public final /* synthetic */ int[] d;
            public final /* synthetic */ List e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int[] f113f;
            public final /* synthetic */ int[] g;

            public d(BgBean.ProductBean productBean, TemplateEntity templateEntity, List list, int[] iArr, List list2, int[] iArr2, int[] iArr3) {
                this.a = productBean;
                this.b = templateEntity;
                this.c = list;
                this.d = iArr;
                this.e = list2;
                this.f113f = iArr2;
                this.g = iArr3;
            }

            @Override // glide.r_.a.p.z.g
            public void a(String str) {
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "前景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f113f[0], this.g[0], this.d[0]);
            }

            @Override // glide.r_.a.p.z.g
            public void onSuccess(String str) {
                this.a.setForegroundThumbnailUrl(str);
                this.b.setBgBeanJson(glide.w_.a.m.f.a(this.c));
                glide.w_.a.m.a.f("testhehe", "前景数据库更新了");
                glide.r_.a.n.g.s.i().H(this.b);
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "前景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f113f[0], this.g[0], this.d[0]);
            }
        }

        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            List<TemplateEntity> list;
            int[] iArr;
            Iterator<BgBean.ProductBean> it;
            List<TemplateEntity> list2;
            o oVar = this;
            int i = 1;
            glide.r_.a.p.z.a = true;
            glide.w_.a.m.a.f("testhaha", "压缩上传开始");
            char c2 = 0;
            int[] iArr2 = {0};
            int[] iArr3 = {0};
            int[] iArr4 = {0};
            List<TemplateEntity> m = glide.r_.a.n.g.s.i().m();
            iArr2[0] = m.size();
            Iterator<TemplateEntity> it2 = m.iterator();
            while (it2.hasNext()) {
                List list3 = (List) glide.w_.a.m.f.c().fromJson(it2.next().getBgBeanJson(), new a(oVar).getType());
                iArr3[0] = iArr3[0] + list3.size();
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    List<BgBean.ProductBean> productBeanList = ((BgBean) it3.next()).getProductBeanList();
                    if (productBeanList != null && productBeanList.size() > 0) {
                        iArr4[0] = iArr4[0] + productBeanList.size();
                    }
                }
            }
            String str3 = "testhehe";
            glide.w_.a.m.a.f("testhehe", "开始压缩上传缩略图,共有" + iArr2[0] + "个场景组," + iArr3[0] + "个背景," + iArr4[0] + "个前景需要处理");
            for (TemplateEntity templateEntity : m) {
                iArr2[c2] = iArr2[c2] - i;
                if (iArr2[c2] == 0) {
                    glide.w_.a.m.a.f(str3, "场景组全部处理完成");
                }
                MainActivity mainActivity = MainActivity.this;
                int[] iArr5 = new int[3];
                iArr5[c2] = iArr2[c2];
                iArr5[i] = iArr3[c2];
                iArr5[2] = iArr4[c2];
                mainActivity.I1(m, iArr5);
                List<BgBean> list4 = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new b(oVar).getType());
                String str4 = "aaat";
                glide.w_.a.m.a.b("aaat", "当前处理的主题：" + templateEntity.getTemplateName());
                for (BgBean bgBean : list4) {
                    if (TextUtils.isEmpty(bgBean.getBgThumbnailUrl())) {
                        glide.w_.a.m.a.b(str4, bgBean.getBgName() + "开始压缩：");
                        str = str4;
                        List<TemplateEntity> list5 = m;
                        str2 = str3;
                        glide.r_.a.p.z.b(MainActivity.this, bgBean.getBgPath(), new c(bgBean, iArr3, templateEntity, list4, m, iArr2, iArr4));
                        oVar = this;
                        list = list5;
                    } else {
                        str = str4;
                        List<TemplateEntity> list6 = m;
                        str2 = str3;
                        glide.w_.a.m.a.f(str2, "当前背景处理剩余" + iArr3[0]);
                        iArr3[0] = iArr3[0] - 1;
                        if (iArr3[0] == 0) {
                            glide.w_.a.m.a.f(str2, "背景全部处理完成");
                        }
                        oVar = this;
                        list = list6;
                        MainActivity.this.I1(list, iArr2[0], iArr3[0], iArr4[0]);
                    }
                    List<BgBean.ProductBean> productBeanList2 = bgBean.getProductBeanList();
                    if (productBeanList2 != null && productBeanList2.size() > 0) {
                        Iterator<BgBean.ProductBean> it4 = productBeanList2.iterator();
                        while (it4.hasNext()) {
                            BgBean.ProductBean next = it4.next();
                            if (TextUtils.isEmpty(next.getForegroundThumbnailUrl())) {
                                it = it4;
                                iArr = iArr2;
                                glide.r_.a.p.z.b(MainActivity.this, next.getProductPath(), new d(next, templateEntity, list4, iArr4, list, iArr2, iArr3));
                                list2 = list;
                            } else {
                                List<TemplateEntity> list7 = list;
                                iArr = iArr2;
                                it = it4;
                                iArr4[0] = iArr4[0] - 1;
                                if (iArr4[0] == 0) {
                                    glide.w_.a.m.a.f(str2, "前景全部处理完成");
                                }
                                list2 = list7;
                                MainActivity.this.I1(list2, iArr[0], iArr3[0], iArr4[0]);
                            }
                            list = list2;
                            it4 = it;
                            iArr2 = iArr;
                        }
                    }
                    List<TemplateEntity> list8 = list;
                    str3 = str2;
                    str4 = str;
                    iArr2 = iArr2;
                    i = 1;
                    c2 = 0;
                    m = list8;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.i1();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(q qVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(q qVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends TypeToken<List<BgBean>> {
            public c(q qVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d extends TypeToken<List<BgBean>> {
            public d(q qVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class e implements z.g {
            public final /* synthetic */ BgBean a;
            public final /* synthetic */ TemplateEntity b;
            public final /* synthetic */ List c;
            public final /* synthetic */ int[] d;
            public final /* synthetic */ List e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int[] f114f;
            public final /* synthetic */ int[] g;

            public e(BgBean bgBean, TemplateEntity templateEntity, List list, int[] iArr, List list2, int[] iArr2, int[] iArr3) {
                this.a = bgBean;
                this.b = templateEntity;
                this.c = list;
                this.d = iArr;
                this.e = list2;
                this.f114f = iArr2;
                this.g = iArr3;
            }

            @Override // glide.r_.a.p.z.g
            public void a(String str) {
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "背景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f114f[0], this.d[0], this.g[0]);
            }

            @Override // glide.r_.a.p.z.g
            public void onSuccess(String str) {
                this.a.setBgThumbnailUrl(str);
                this.b.setBgBeanJson(glide.w_.a.m.f.a(this.c));
                glide.r_.a.n.g.s.i().H(this.b);
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "背景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f114f[0], this.d[0], this.g[0]);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class f implements z.g {
            public final /* synthetic */ BgBean.ProductBean a;
            public final /* synthetic */ TemplateEntity b;
            public final /* synthetic */ List c;
            public final /* synthetic */ int[] d;
            public final /* synthetic */ List e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int[] f115f;
            public final /* synthetic */ int[] g;

            public f(BgBean.ProductBean productBean, TemplateEntity templateEntity, List list, int[] iArr, List list2, int[] iArr2, int[] iArr3) {
                this.a = productBean;
                this.b = templateEntity;
                this.c = list;
                this.d = iArr;
                this.e = list2;
                this.f115f = iArr2;
                this.g = iArr3;
            }

            @Override // glide.r_.a.p.z.g
            public void a(String str) {
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "前景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f115f[0], this.g[0], this.d[0]);
            }

            @Override // glide.r_.a.p.z.g
            public void onSuccess(String str) {
                this.a.setForegroundThumbnailUrl(str);
                this.b.setBgBeanJson(glide.w_.a.m.f.a(this.c));
                glide.r_.a.n.g.s.i().H(this.b);
                int[] iArr = this.d;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "前景全部处理完成");
                }
                MainActivity.this.I1(this.e, this.f115f[0], this.g[0], this.d[0]);
            }
        }

        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            char c2;
            List<TemplateEntity> list;
            int[] iArr;
            List<TemplateEntity> list2;
            q qVar = this;
            glide.w_.a.m.a.b("aaat", "syncDbData:");
            MainActivity.this.G1();
            MainActivity.this.H1();
            List<TemplateEntity> m = glide.r_.a.n.g.s.i().m();
            if (m == null) {
                return;
            }
            Iterator<TemplateEntity> it = m.iterator();
            while (true) {
                i = 1;
                c2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                TemplateEntity next = it.next();
                List<BgBean> list3 = (List) new Gson().fromJson(next.getBgBeanJson(), new a(qVar).getType());
                boolean z = false;
                for (BgBean bgBean : list3) {
                    long j = -1;
                    if (bgBean.getThemeId() == -1 || bgBean.getThemeId() == 0) {
                        bgBean.setThemeId(next.getId().longValue());
                        z = true;
                    }
                    if (TextUtils.isEmpty(bgBean.getThemeName())) {
                        bgBean.setThemeName(next.getTemplateName());
                        z = true;
                    }
                    List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                    if (productBeanList != null && productBeanList.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        int i2 = 0;
                        boolean z2 = false;
                        while (i2 < productBeanList.size()) {
                            if (TextUtils.isEmpty(productBeanList.get(i2).getName())) {
                                arrayList.add(productBeanList.get(i2));
                                z = true;
                            }
                            if (productBeanList.get(i2).isSel()) {
                                z2 = true;
                            }
                            if (productBeanList.get(i2).getThemeId() == j) {
                                productBeanList.get(i2).setThemeId(next.getId().longValue());
                                z = true;
                            }
                            i2++;
                            j = -1;
                        }
                        int size = productBeanList.size() - arrayList.size();
                        int i3 = 0;
                        while (i3 < arrayList.size()) {
                            BgBean.ProductBean productBean = (BgBean.ProductBean) arrayList.get(i3);
                            StringBuilder sb = new StringBuilder();
                            sb.append("前景");
                            i3++;
                            sb.append(i3 + size);
                            productBean.setName(sb.toString());
                            z = true;
                        }
                        if (!z2) {
                            productBeanList.get(0).setSel(true);
                            z = true;
                        }
                    }
                }
                if (z) {
                    next.setBgBeanJson(glide.w_.a.m.f.a(list3));
                    glide.r_.a.n.g.s.i().H(next);
                    glide.w_.a.m.a.f("testhehe", "TemplateManager.getInstance().update(templateEntity);");
                }
            }
            TemplateEntity r = glide.r_.a.n.g.s.i().r();
            if (r != null) {
                ArrayList arrayList2 = new ArrayList();
                List<BgBean> list4 = (List) new Gson().fromJson(r.getBgBeanJson(), new b(qVar).getType());
                if (list4 != null && list4.size() > 0) {
                    for (BgBean bgBean2 : list4) {
                        if (TextUtils.isEmpty(bgBean2.getBgName())) {
                            arrayList2.add(bgBean2);
                        }
                    }
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (TextUtils.isEmpty(((BgBean) arrayList2.get(i4)).getBgName())) {
                            ((BgBean) arrayList2.get(i4)).setBgName("背景" + i4);
                            glide.r_.a.n.g.s.i().F((BgBean) arrayList2.get(i4));
                        }
                    }
                }
            }
            int[] iArr2 = {0};
            int[] iArr3 = {0};
            int[] iArr4 = {0};
            List<TemplateEntity> m2 = glide.r_.a.n.g.s.i().m();
            iArr2[0] = m2.size();
            Iterator<TemplateEntity> it2 = m2.iterator();
            while (it2.hasNext()) {
                List list5 = (List) glide.w_.a.m.f.c().fromJson(it2.next().getBgBeanJson(), new c(qVar).getType());
                iArr3[0] = iArr3[0] + list5.size();
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    List<BgBean.ProductBean> productBeanList2 = ((BgBean) it3.next()).getProductBeanList();
                    if (productBeanList2 != null && productBeanList2.size() > 0) {
                        iArr4[0] = iArr4[0] + productBeanList2.size();
                    }
                }
            }
            glide.w_.a.m.a.f("testhehe", "开始压缩上传缩略图,共有" + iArr2[0] + "个场景组," + iArr3[0] + "个背景," + iArr4[0] + "个前景需要处理");
            for (TemplateEntity templateEntity : m2) {
                iArr2[c2] = iArr2[c2] - i;
                if (iArr2[c2] == 0) {
                    glide.w_.a.m.a.f("testhehe", "场景组全部处理完成");
                }
                MainActivity mainActivity = MainActivity.this;
                int[] iArr5 = new int[3];
                iArr5[c2] = iArr2[c2];
                iArr5[i] = iArr3[c2];
                iArr5[2] = iArr4[c2];
                mainActivity.I1(m2, iArr5);
                List<BgBean> list6 = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new d(qVar).getType());
                for (BgBean bgBean3 : list6) {
                    if (TextUtils.isEmpty(bgBean3.getBgThumbnailUrl())) {
                        glide.r_.a.p.z.b(MainActivity.this, bgBean3.getBgPath(), new e(bgBean3, templateEntity, list6, iArr3, m2, iArr2, iArr4));
                        qVar = this;
                        list = m2;
                    } else {
                        List<TemplateEntity> list7 = m2;
                        iArr3[0] = iArr3[0] - 1;
                        if (iArr3[0] == 0) {
                            glide.w_.a.m.a.f("testhehe", "背景全部处理完成");
                        }
                        qVar = this;
                        list = list7;
                        MainActivity.this.I1(list, iArr2[0], iArr3[0], iArr4[0]);
                    }
                    List<BgBean.ProductBean> productBeanList3 = bgBean3.getProductBeanList();
                    if (productBeanList3 != null && productBeanList3.size() > 0) {
                        for (BgBean.ProductBean productBean2 : productBeanList3) {
                            if (TextUtils.isEmpty(productBean2.getForegroundThumbnailUrl())) {
                                iArr = iArr2;
                                glide.r_.a.p.z.b(MainActivity.this, productBean2.getProductPath(), new f(productBean2, templateEntity, list6, iArr4, list, iArr2, iArr3));
                                list2 = list;
                            } else {
                                List<TemplateEntity> list8 = list;
                                iArr = iArr2;
                                iArr4[0] = iArr4[0] - 1;
                                if (iArr4[0] == 0) {
                                    glide.w_.a.m.a.f("testhehe", "前景全部处理完成");
                                }
                                list2 = list8;
                                MainActivity.this.I1(list2, iArr[0], iArr3[0], iArr4[0]);
                            }
                            list = list2;
                            iArr2 = iArr;
                        }
                    }
                    m2 = list;
                    iArr2 = iArr2;
                    i = 1;
                    c2 = 0;
                }
            }
            MainActivity.this.i1();
            glide.w_.a.m.a.b("aaae", "数据同步完成");
            MainActivity.this.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Comparator<String> {
        public r(MainActivity mainActivity) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            String[] split = str.split("_");
            String[] split2 = str2.split("_");
            if (Integer.parseInt(split[0]) > Integer.parseInt(split2[0])) {
                return 1;
            }
            return Integer.parseInt(split[0]) < Integer.parseInt(split2[0]) ? -1 : 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends TypeToken<List<BgBean>> {
        public s(MainActivity mainActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements z.g {
        public final /* synthetic */ int[] a;
        public final /* synthetic */ PendantCustomEntity b;

        public t(int[] iArr, PendantCustomEntity pendantCustomEntity) {
            this.a = iArr;
            this.b = pendantCustomEntity;
        }

        @Override // glide.r_.a.p.z.g
        public void a(String str) {
            glide.w_.a.m.a.f("testhehe", "挂件上传失败");
            int[] iArr = this.a;
            iArr[0] = iArr[0] - 1;
            if (iArr[0] == 0) {
                glide.w_.a.m.a.f("testhehe", "所有挂件处理完成,发送挂件数据给控制器");
                MainActivity.this.o1();
            }
        }

        @Override // glide.r_.a.p.z.g
        public void onSuccess(String str) {
            glide.w_.a.m.a.f("testhehe", "挂件缩略图上传成功,剩余" + this.a[0] + "个挂件需处理");
            this.b.setThumbnailUrl(str);
            glide.w_.a.m.a.f("testhehe", "挂件更新了数据库");
            glide.r_.a.n.g.n.c().l(this.b);
            int[] iArr = this.a;
            iArr[0] = iArr[0] - 1;
            if (iArr[0] == 0) {
                glide.w_.a.m.a.f("testhehe", "所有挂件处理完成,发送挂件数据给控制器");
                MainActivity.this.o1();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public u(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }

        public void onComplete() {
            if (MainActivity.this.tabLayout == null) {
                return;
            }
            glide.w_.a.m.a.b("aaay", "下载游戏文件完成_savePath：" + this.a);
            glide.w_.a.m.a.b("aaay", "下载游戏文件完成_savePath：" + new File(this.a).length());
            int i = this.b;
            if (i == 0 || i == 1) {
                MainActivity.this.k1(this.a, i);
            } else if (i == 2) {
                MainActivity.this.j1(this.a);
            } else if (i == 3) {
                MainActivity.this.h1();
            }
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            if (MainActivity.this.tabLayout == null) {
                return;
            }
            glide.w_.a.m.a.b("aaat", "下载游戏文件失败:" + this.c);
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (MainActivity.this.tabLayout == null || eVar.c() <= 0) {
                return;
            }
            glide.w_.a.m.a.b("aaat", "下载游戏文件进度：" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements ViewPager.OnPageChangeListener {
        public v() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            MainActivity.this.v = i;
            MainActivity.this.tabLayout.getTabAt(i).select();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements Runnable {
        public w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.s.q();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements Runnable {
        public final /* synthetic */ int a;

        public x(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.s.r(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements Runnable {
        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.s.p();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements TabLayout.OnTabSelectedListener {
        public z() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            MainActivity.this.viewPager.setCurrentItem(tab.getPosition());
            q.a.a.c.c().l(new glide.r_.a.d.p("tab_change"));
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    public static void C1(Context context) {
        context.startActivity(new Intent(context, (Class<?>) MainActivity.class));
    }

    public static void D1(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setData(uri);
        context.startActivity(intent);
    }

    public void A1() {
        int indexOf = this.p.indexOf(this.s);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
        }
    }

    public void B1() {
        int indexOf = this.p.indexOf(this.q);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E1(boolean z2) {
        if (glide.w_.a.b.b.n()) {
            this.l.b(new a0(z2), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA");
        } else {
            l();
            LoginActivity.i0(this, 3);
        }
    }

    public void F1() {
        new Thread(new q()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void G1() {
        File[] listFiles = new File(glide.w_.a.b.a.g + File.separator + "template_material").listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                if (glide.w_.a.m.e.r(file.getAbsolutePath()) && !file.getAbsolutePath().endsWith(".mp3")) {
                    glide.w_.a.m.e.A(file.getAbsolutePath(), file.getAbsolutePath() + ".mp3");
                }
            }
        }
        List<SoundEffectEntity> e2 = glide.r_.a.n.g.q.b().e();
        if (e2 != null && e2.size() > 0) {
            for (SoundEffectEntity soundEffectEntity : e2) {
                if (!glide.w_.a.m.e.r(soundEffectEntity.getSoundEffectPath())) {
                    glide.r_.a.n.g.q.b().a(soundEffectEntity);
                }
            }
            if (e2.get(0).getSoundEffectPath().endsWith("示例语音.mp3") && e2.get(0).getSoundEffectName().equals("示例音效")) {
                glide.r_.a.n.g.q.b().a(e2.get(0));
                e2.remove(e2.get(0));
            }
        }
        l();
        String absolutePath = getExternalFilesDir("gc").getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append("slgq.mp3");
        String sb2 = sb.toString();
        String str2 = absolutePath + str + "slgc.lrc";
        if (!glide.w_.a.m.e.q(sb2) || !glide.w_.a.m.e.q(str2)) {
            glide.w_.a.m.a.b("aaae", "添加示例音乐");
            l();
            glide.w_.a.m.e.b(this, sb2, "sl.mp3");
            l();
            glide.w_.a.m.e.b(this, str2, "slgc.lrc");
            SoundEffectEntity soundEffectEntity2 = new SoundEffectEntity();
            soundEffectEntity2.setSoundEffectPath(sb2);
            soundEffectEntity2.setSoundEffectLyricPath(str2);
            soundEffectEntity2.setSoundEffectName("网友翻唱-演示歌曲.mp3");
            soundEffectEntity2.setCreateTime(System.currentTimeMillis());
            soundEffectEntity2.setOrderTime(System.currentTimeMillis());
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(soundEffectEntity2.getSoundEffectPath());
                mediaPlayer.prepare();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            long duration = mediaPlayer.getDuration();
            mediaPlayer.release();
            soundEffectEntity2.setSoundEffectDuration(duration);
            soundEffectEntity2.setSoundEffectType(1);
            glide.r_.a.n.g.q.b().c(soundEffectEntity2);
        }
        if (e2 != null) {
            e2.size();
        }
        if ((e2 == null || glide.r_.a.n.g.q.b().f() == null) ? false : true) {
            return;
        }
        try {
            List asList = Arrays.asList(MyApp.q().getAssets().list("default_sound_effect"));
            Collections.sort(asList, new r(this));
            for (int size = asList.size() - 1; size >= 0; size += -1) {
                SoundEffectEntity soundEffectEntity3 = new SoundEffectEntity();
                soundEffectEntity3.setSoundEffectName(((String) asList.get(size)).split("_")[1].split("\\.")[0]);
                soundEffectEntity3.setCreateTime(System.currentTimeMillis());
                soundEffectEntity3.setSoundEffectPath(glide.w_.a.m.e.c("default_sound_effect/" + ((String) asList.get(size))));
                soundEffectEntity3.setOrderTime(System.currentTimeMillis());
                glide.r_.a.n.g.q.b().c(soundEffectEntity3);
            }
            SoundEffectEntity soundEffectEntity4 = new SoundEffectEntity();
            soundEffectEntity4.setOrderTime(-100L);
            glide.r_.a.n.g.q.b().c(soundEffectEntity4);
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public final void H1() {
        List<PendantClassifyEntity> e2 = glide.r_.a.n.g.m.b().e();
        if (e2 == null || e2.size() <= 0) {
            return;
        }
        boolean a2 = glide.w_.a.m.i.a("is_update_fen_lei");
        for (int size = e2.size() - 1; size >= 0; size--) {
            PendantClassifyEntity pendantClassifyEntity = e2.get(size);
            if (pendantClassifyEntity.getPendantClassifyName().equals("未分类")) {
                glide.r_.a.n.g.m.b().a(pendantClassifyEntity);
            } else if (!a2 && pendantClassifyEntity.getType() == 0) {
                pendantClassifyEntity.setType(0);
                glide.r_.a.n.g.m.b().i(pendantClassifyEntity);
            }
        }
        glide.w_.a.m.i.b("is_update_fen_lei", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void H5SkipEvent(glide.w_.a.d.b bVar) {
        glide.w_.a.m.a.b("aaat", "H5SkipEvent:" + bVar.b());
        int b2 = bVar.b();
        if (b2 == 1) {
            l();
            BindWxValidateActivity.b0(this);
            return;
        }
        if (b2 == 2) {
            l();
            VipActivity.W0(this);
            return;
        }
        if (b2 != 3) {
            if (b2 == 4) {
                l();
                QrCodeSaveActivity.G(this, bVar.c(), bVar.d());
                return;
            } else {
                if (b2 != 5) {
                    return;
                }
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).m2(), new c());
                return;
            }
        }
        SharePop sharePop = new SharePop(glide.w_.a.b.c.i().j());
        sharePop.g0(1);
        ShareInfoBean shareInfoBean = new ShareInfoBean();
        shareInfoBean.setTitle(bVar.c());
        shareInfoBean.setRemark(bVar.a());
        shareInfoBean.setUrl(bVar.d());
        shareInfoBean.setImageUrl("http://yuyinmana.ws1221.com/appimage/1501/livebox/livebox/zbmh_fx.png");
        sharePop.f0(shareInfoBean);
        sharePop.a0();
    }

    public void I1(List<TemplateEntity> list, int... iArr) {
        boolean z2 = true;
        for (int i2 : iArr) {
            if (i2 != 0) {
                z2 = false;
            }
        }
        if (z2) {
            for (TemplateEntity templateEntity : list) {
                List list2 = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new s(this).getType());
                if (list2.size() > 0 && !TextUtils.equals(templateEntity.getTemplateThumbnailUrl(), ((BgBean) list2.get(0)).getBgThumbnailUrl())) {
                    templateEntity.setTemplateThumbnailUrl(((BgBean) list2.get(0)).getBgThumbnailUrl());
                    glide.r_.a.n.g.s.i().H(templateEntity);
                }
            }
            glide.w_.a.m.a.f("testhehe", "压缩上传全部处理完成,开始发送数据");
            p1(list);
            q.a.a.c.c().l(new glide.r_.a.d.p("theme_thumbnail_and_update_compelete"));
            glide.r_.a.p.z.a = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void J1() {
        moveTaskToBack(true);
    }

    public final void L0() {
        glide.w_.a.m.a.b("bbbb", "addDefaultTemplate_开始");
        if (glide.w_.a.b.b.n()) {
            List<TemplateEntity> m2 = glide.r_.a.n.g.s.i().m();
            boolean z2 = false;
            if (m2 != null && m2.size() == 0) {
                z2 = true;
            }
            if (z2) {
                new glide.r_.a.n.a().a(true);
            }
        }
        glide.w_.a.m.a.b("bbbb", "addDefaultTemplate_结束");
    }

    public void M0(List<List<String>> list, i0 i0Var) {
        if (list == null) {
            return;
        }
        if (list.size() == 0) {
            i0Var.a();
            return;
        }
        List<String> list2 = list.get(0);
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(list2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new n(list, i0Var));
    }

    public void N0(boolean z2) {
        if (z2) {
            this.k.g(null, z2);
        } else {
            this.k.o(null, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity
    public void O(LiveDrainageBean liveDrainageBean) {
        super.O(liveDrainageBean);
        l();
        LiveDrainagePop liveDrainagePop = new LiveDrainagePop(this);
        liveDrainagePop.e0(liveDrainageBean);
        liveDrainagePop.a0();
    }

    public final void O0(String str, String str2, int i2) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new u(str, i2, str2));
    }

    public final void P0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).g1().f(k()), new d());
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void Q(boolean z2) {
        super.Q(z2);
        MeFragment meFragment = this.m;
        if (meFragment != null) {
            meFragment.o();
        }
        glide.w_.a.m.a.c("getUserInfoSuccess:" + z2);
    }

    public final void Q0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H0().f(k()), new h0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View R0(int i2) {
        l();
        MainMenuTab mainMenuTab = new MainMenuTab(this);
        mainMenuTab.setIcon(this.j[i2]);
        mainMenuTab.setTitle(this.i[i2]);
        return mainMenuTab;
    }

    public glide.w_.a.g.c S0() {
        return this.l;
    }

    public final void T0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q2().f(k()), new e0(this, false));
    }

    public final String U0(UserBean userBean) {
        String str;
        str = "";
        if (userBean.getVipStatus() == 1) {
            if (userBean.getVipType2() == 4) {
                str = "金牌会员";
            } else if (userBean.getVipId() == 138 || userBean.getVipId() == 141) {
                str = "终身会员";
            } else {
                String vipTimeout = userBean.getVipTimeout();
                str = TextUtils.isEmpty(vipTimeout) ? "" : vipTimeout.substring(0, vipTimeout.indexOf(" "));
                if (userBean.getVipId() == 139 || userBean.getVipId() == 142) {
                    str = "年度会员";
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (userBean.getVipType2() == 1) {
            str = "特惠会员";
        }
        if (userBean.getVipType2() == 5) {
            str = "特供会员";
        }
        return userBean.getVipType2() == 6 ? "普通VIP" : str;
    }

    public final void V0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).E0().f(k()), new c0(this));
    }

    public final void W0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).N0().f(k()), new j());
    }

    public final void X0(Map<String, String> map) {
        glide.w_.a.m.a.b("aaau", "yetUploadPathAndSltMap.size():" + map.size());
        List<TemplateEntity> m2 = glide.r_.a.n.g.s.i().m();
        boolean z2 = false;
        for (TemplateEntity templateEntity : m2) {
            List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new m(this).getType());
            Iterator it = list.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                for (BgBean.RelevancePendantBean relevancePendantBean : ((BgBean) it.next()).getRelevancePendantBeanList()) {
                    String str = map.get(relevancePendantBean.getPendantBgPath());
                    if (!TextUtils.isEmpty(str)) {
                        relevancePendantBean.setThumbnailUrl(str);
                        z2 = true;
                        z3 = true;
                    }
                }
            }
            if (z3) {
                templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
                glide.r_.a.n.g.s.i().H(templateEntity);
            }
        }
        for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.g.n.c().f()) {
            String str2 = map.get(pendantCustomEntity.getPendantBgPath());
            if (!TextUtils.isEmpty(str2)) {
                pendantCustomEntity.setThumbnailUrl(str2);
                glide.r_.a.n.g.n.c().l(pendantCustomEntity);
            }
        }
        if (z2) {
            p1(m2);
        }
        o1();
        glide.r_.a.p.z.a = false;
        q1("刷新成功");
    }

    public void Y0() {
        new l().start();
    }

    public void Z0() {
    }

    public final void a0(glide.w_.a.d.e eVar) {
        l1();
        if (eVar.a() == 1) {
            u1();
        } else if (eVar.a() == 2) {
            if (glide.w_.a.b.b.n()) {
                T0();
            }
            f1();
            d1();
            glide.w_.a.m.a.b("aaat", "loginSuccess");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Q2().f(k()), new f());
        }
        this.m.o();
        L0();
        q.a.a.c.c().l(new s0());
        if (glide.w_.a.b.b.h() == 1) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(j()), new g(false));
        }
    }

    public final void a1() {
        this.tabLayout.addOnTabSelectedListener(new z());
    }

    public final void b1() {
        glide.w_.a.m.a.b("aaat", "initVpAndTab");
        ArrayList arrayList = new ArrayList();
        this.p = arrayList;
        arrayList.clear();
        HomePageFragment R0 = HomePageFragment.R0();
        this.w = R0;
        this.p.add(R0);
        MaterialCenterFragment1 s2 = MaterialCenterFragment1.s();
        this.s = s2;
        this.p.add(s2);
        MaterialTgFragment D = MaterialTgFragment.D();
        this.H = D;
        this.p.add(D);
        if (glide.w_.a.b.b.m()) {
            this.i = getResources().getStringArray(R.array.main_tab_audit);
            this.j = new int[]{R.drawable.sel_main_tab_1, R.drawable.sel_main_tab_2, R.drawable.sel_main_tab_5, R.drawable.sel_main_tab_3, R.drawable.sel_main_tab_4};
            UseHelpFragment E = UseHelpFragment.E();
            this.q = E;
            this.p.add(E);
        } else {
            UseHelpFragment E2 = UseHelpFragment.E();
            this.q = E2;
            this.p.add(E2);
            this.i = getResources().getStringArray(R.array.main_tab);
            this.j = new int[]{R.drawable.sel_main_tab_1, R.drawable.sel_main_tab_2, R.drawable.sel_main_tab_5, R.drawable.sel_main_tab_3, R.drawable.sel_main_tab_4};
        }
        MeFragment Q = MeFragment.Q();
        this.m = Q;
        this.p.add(Q);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.t = supportFragmentManager;
        this.u = new MainFragmentAdapter(supportFragmentManager, this.p);
        this.viewPager.setOffscreenPageLimit(this.p.size());
        this.viewPager.setAdapter(this.u);
        this.tabLayout.removeAllTabs();
        for (int i2 = 0; i2 < this.j.length; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setCustomView(R0(i2));
            }
        }
        this.viewPager.addOnPageChangeListener(new v());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void bindSuccess(glide.w_.a.d.e eVar) {
        glide.w_.a.m.a.b("aaat", "RefrashDataEvent");
        m().postDelayed(new e(eVar), 220L);
    }

    public final boolean c1() {
        if (System.currentTimeMillis() - this.R < 300) {
            return true;
        }
        this.R = System.currentTimeMillis();
        return false;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void controllerCmdEvent(glide.r_.a.d.k kVar) {
        ControllerService s2;
        int a2 = kVar.a();
        if (a2 == 923) {
            Y0();
        }
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
            glide.t_.a.f.b("cmd:" + a2);
            if (a2 == 503) {
                TipPop tipPop = this.o;
                if (tipPop != null) {
                    tipPop.f();
                    this.o = null;
                }
                TipPop tipPop2 = new TipPop(MyApp.q());
                this.o = tipPop2;
                tipPop2.q0("温馨提示");
                tipPop2.l0("确定要打开直播间，开启多机位吗？");
                tipPop2.i0("确定");
                tipPop2.j0("取消");
                tipPop2.p0(new h());
                this.o.a0();
            }
        }
        if (kVar.c() == 35 && !TextUtils.isEmpty(kVar.b())) {
            int parseInt = Integer.parseInt(kVar.b());
            TaibenTcActivity taibenTcActivity = (TaibenTcActivity) glide.w_.a.b.c.i().h(TaibenTcActivity.class);
            boolean z2 = false;
            if (taibenTcActivity != null) {
                taibenTcActivity.k0(parseInt, true);
                z2 = true;
            }
            if (glide.r_.a.p.r.s().C()) {
                glide.r_.a.p.r.s().v(parseInt, true);
                z2 = true;
            }
            if (z2 || (s2 = MyApp.q().s()) == null || s2.v() != 1 || s2.x() != 3) {
                return;
            }
            s2.G("请先打开提词界面，或者打开提词悬浮窗");
            return;
        }
        if (kVar.c() != 27 || TextUtils.isEmpty(kVar.b())) {
            return;
        }
        glide.w_.a.m.a.b("aaat", "event.getPendantOperationType() == 27");
        BgBean bgBean = (BgBean) glide.w_.a.m.f.c().fromJson(kVar.b(), BgBean.class);
        if (this.K == bgBean.getThemeId()) {
            return;
        }
        this.K = bgBean.getThemeId();
        glide.w_.a.m.a.b("aaat", "ykqBgBean.getThemeId():" + bgBean.getThemeId());
        TemplateEntity B = glide.r_.a.n.g.s.i().B(Long.valueOf(bgBean.getThemeId()));
        if (B != null) {
            List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new i(this).getType());
            ArrayList arrayList = new ArrayList();
            arrayList.add(B.getTemplateThumbnailUrl());
            for (BgBean bgBean2 : list) {
                if (!arrayList.contains(bgBean2.getBgThumbnailUrl())) {
                    arrayList.add(bgBean2.getBgThumbnailUrl());
                }
            }
            TdScRequest tdScRequest = new TdScRequest();
            tdScRequest.setFiles(arrayList);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new k(B, list));
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void courseSearchEvent(glide.r_.a.d.m mVar) {
        if (mVar.a == 1) {
            this.q.F(true);
        }
        B1();
    }

    public final void d1() {
        X = "";
        Y = "";
        if (glide.w_.a.b.b.n()) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).a().f(k()), new f0(this));
        }
    }

    public boolean e1() {
        return this.y;
    }

    public final void f1() {
        if (glide.w_.a.b.b.n()) {
            ControllerService g2 = glide.r_.a.m.d.e().g();
            int i2 = 0;
            if (g2 != null && g2.v() == 2 && g2.x() == 3) {
                return;
            }
            try {
                i2 = Integer.parseInt(glide.w_.a.b.b.i());
            } catch (Exception unused) {
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(i2), new g0(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        int i2 = this.I + 1;
        this.I = i2;
        if (i2 >= 50) {
            glide.w_.a.m.a.b("aaat", "游戏加载次数过多——停止：");
            glide.w_.a.f.h_.m.j().f();
            return;
        }
        this.B = glide.r_.a.n.g.h.b().d(0).size() > 0;
        this.C = glide.r_.a.n.g.h.b().d(1).size() > 0;
        boolean z2 = glide.r_.a.n.g.j.b().d("0000") != null;
        this.D = z2;
        if (!this.B) {
            glide.w_.a.f.h_.m.j().f();
            O0(getExternalFilesDir("game").getAbsolutePath() + "/pt.txt", this.E.getPutong(), 0);
        } else if (!this.C) {
            glide.w_.a.f.h_.m.j().f();
            O0(getExternalFilesDir("game").getAbsolutePath() + "/wh.txt", this.E.getWanghou(), 1);
        } else if (!z2) {
            glide.w_.a.f.h_.m.j().f();
            O0(getExternalFilesDir("game").getAbsolutePath() + "/phone.xls", this.E.getPhone_anzhuo(), 2);
        }
        if (this.B && this.C && this.D) {
            glide.w_.a.m.a.b("aaat", "所以游戏配置加载完成：");
            glide.w_.a.m.i.k("game_file_ver", this.E.getVersion());
            h1();
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void greedaoUpdate(glide.r_.a.d.t tVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1() {
        int i2 = this.I + 1;
        this.I = i2;
        if (i2 >= 50) {
            glide.w_.a.m.a.b("aaat", "游戏加载次数过多——停止：");
            glide.w_.a.f.h_.m.j().f();
            return;
        }
        String str = getExternalFilesDir("game").getAbsolutePath() + "/game_jp.mp3";
        if (!glide.w_.a.m.e.r(str)) {
            l();
            glide.w_.a.m.e.b(this, str, "game_jp.mp3");
        }
        String str2 = getExternalFilesDir("game").getAbsolutePath() + "/game_ding.mp3";
        if (!glide.w_.a.m.e.r(str2)) {
            l();
            glide.w_.a.m.e.b(this, str2, "game_ding.mp3");
        }
        String chuangyueshipin_putong = this.E.getChuangyueshipin_putong();
        if (TextUtils.isEmpty(chuangyueshipin_putong)) {
            return;
        }
        String str3 = chuangyueshipin_putong.split("/")[r0.length - 1];
        glide.w_.a.m.a.b("aaat", "普通穿越视频名称：" + str3);
        String str4 = getExternalFilesDir("game").getAbsolutePath() + "/ptcytag_" + str3;
        int i3 = 0;
        if (!glide.w_.a.m.e.r(str4)) {
            File[] listFiles = getExternalFilesDir("game").listFiles();
            if (listFiles != null) {
                int length = listFiles.length;
                while (i3 < length) {
                    File file = listFiles[i3];
                    if (file.getAbsolutePath().contains("ptcytag_")) {
                        glide.w_.a.m.a.b("aaat", "普通穿越的旧视频删除：" + file.getAbsolutePath());
                        glide.w_.a.m.e.e(file.getAbsolutePath());
                    }
                    i3++;
                }
            }
            glide.w_.a.f.h_.m.j().f();
            O0(str4, this.E.getChuangyueshipin_putong(), 3);
            return;
        }
        String chuangyueshipin_wanghou = this.E.getChuangyueshipin_wanghou();
        if (TextUtils.isEmpty(chuangyueshipin_wanghou)) {
            return;
        }
        String str5 = chuangyueshipin_wanghou.split("/")[r0.length - 1];
        glide.w_.a.m.a.b("aaat", "王侯穿越视频名称：" + str5);
        String str6 = getExternalFilesDir("game").getAbsolutePath() + "/whcytag_" + str5;
        if (glide.w_.a.m.e.r(str6)) {
            return;
        }
        File[] listFiles2 = getExternalFilesDir("game").listFiles();
        if (listFiles2 != null) {
            int length2 = listFiles2.length;
            while (i3 < length2) {
                File file2 = listFiles2[i3];
                if (file2.getAbsolutePath().contains("whcytag_")) {
                    glide.w_.a.m.a.b("aaat", "王侯穿越的旧视频删除：" + file2.getAbsolutePath());
                    glide.w_.a.m.e.e(file2.getAbsolutePath());
                }
                i3++;
            }
        }
        glide.w_.a.f.h_.m.j().f();
        O0(str6, this.E.getChuangyueshipin_wanghou(), 3);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void homeVideoEvent(glide.w_.a.d.c cVar) {
        if (glide.r_.a.n.d.t || !glide.w_.a.b.b.n() || glide.w_.a.b.c.i().b(LmZbActivity.class)) {
            return;
        }
        m().postDelayed(new b(glide.w_.a.b.c.i().j()), 120L);
    }

    public void i1() {
        glide.w_.a.m.a.b("ddd", "pendantCompressThumbnailAndUpload");
        List<PendantCustomEntity> f2 = glide.r_.a.n.g.n.c().f();
        if (f2 == null || f2.size() == 0) {
            return;
        }
        glide.w_.a.m.a.f("testhehe", "开始挂件压缩上传" + glide.w_.a.m.f.a(f2));
        int[] iArr = {f2.size()};
        glide.w_.a.m.a.f("testhehe", "挂件压缩上传开始,需要处理" + iArr[0] + "个挂件");
        for (PendantCustomEntity pendantCustomEntity : f2) {
            if (TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
                glide.r_.a.p.z.b(MyApp.q(), pendantCustomEntity.getPendantBgPath(), new t(iArr, pendantCustomEntity));
            } else {
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("testhehe", "所有挂件处理完成,发送挂件数据给控制器");
                    o1();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00da A[Catch: IOException -> 0x00d6, TRY_LEAVE, TryCatch #1 {IOException -> 0x00d6, blocks: (B:42:0x00d2, B:35:0x00da), top: B:41:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j1(java.lang.String r14) {
        /*
            r13 = this;
            boolean r0 = r13.D
            if (r0 == 0) goto Lc
            java.lang.String r14 = "aaat"
            java.lang.String r0 = "已经保存过手机号数据了"
            glide.w_.a.m.a.b(r14, r0)
            return
        Lc:
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb8
            r1.<init>(r14)     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb8
            jxl.Workbook r0 = jxl.Workbook.getWorkbook(r1)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r0.getNumberOfSheets()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r2 = 0
            jxl.Sheet r3 = r0.getSheet(r2)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            int r4 = r3.getRows()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r5 = "aaau"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r6.<init>()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r7 = "Rows:"
            r6.append(r7)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r6.append(r4)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            glide.w_.a.m.a.b(r5, r6)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r5.<init>()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r6 = 0
        L3e:
            if (r6 >= r4) goto L7a
            jxl.Cell r7 = r3.getCell(r2, r6)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r7 = r7.getContents()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r8 = 1
            jxl.Cell r8 = r3.getCell(r8, r6)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r8 = r8.getContents()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r9 = 2
            jxl.Cell r9 = r3.getCell(r9, r6)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r9 = r9.getContents()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r10 = 3
            jxl.Cell r10 = r3.getCell(r10, r6)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r10 = r10.getContents()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            com.luxin.yichuang.template.db.entity.GamePhoneEntity r11 = new com.luxin.yichuang.template.db.entity.GamePhoneEntity     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r11.<init>()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r11.setPhoneNum(r7)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r11.setPhonePrice(r8)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r11.setPhoneLevel(r9)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r11.setPhoneProposal(r10)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r5.add(r11)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            int r6 = r6 + 1
            goto L3e
        L7a:
            glide.r_.a.n.g.j r2 = glide.r_.a.n.g.j.b()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r2.c(r5)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r2 = "aaay"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r3.<init>()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r4 = "手机号_gameEntityList.size():"
            r3.append(r4)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            int r4 = r5.size()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r3.append(r4)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            glide.w_.a.m.a.b(r2, r3)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r13.g1()     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            glide.w_.a.m.e.e(r14)     // Catch: java.lang.Throwable -> Lab java.lang.Exception -> Lb0
            r1.close()     // Catch: java.io.IOException -> Lc3
            if (r0 == 0) goto Lce
            r0.close()     // Catch: java.io.IOException -> Lc3
            goto Lce
        Lab:
            r14 = move-exception
            r12 = r1
            r1 = r0
            r0 = r12
            goto Ld0
        Lb0:
            r14 = move-exception
            r12 = r1
            r1 = r0
            r0 = r12
            goto Lba
        Lb5:
            r14 = move-exception
            r1 = r0
            goto Ld0
        Lb8:
            r14 = move-exception
            r1 = r0
        Lba:
            r14.printStackTrace()     // Catch: java.lang.Throwable -> Lcf
            if (r0 == 0) goto Lc5
            r0.close()     // Catch: java.io.IOException -> Lc3
            goto Lc5
        Lc3:
            r14 = move-exception
            goto Lcb
        Lc5:
            if (r1 == 0) goto Lce
            r1.close()     // Catch: java.io.IOException -> Lc3
            goto Lce
        Lcb:
            r14.printStackTrace()
        Lce:
            return
        Lcf:
            r14 = move-exception
        Ld0:
            if (r0 == 0) goto Ld8
            r0.close()     // Catch: java.io.IOException -> Ld6
            goto Ld8
        Ld6:
            r0 = move-exception
            goto Lde
        Ld8:
            if (r1 == 0) goto Le1
            r1.close()     // Catch: java.io.IOException -> Ld6
            goto Le1
        Lde:
            r0.printStackTrace()
        Le1:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.MainActivity.j1(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0200, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientFamilyHeirloom()) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0202, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越传家之宝:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0223, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientOrigin()) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0225, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越后正在做的事情:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0139, code lost:
    
        if (r11.size() <= 0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013b, code lost:
    
        r0 = (com.luxin.yichuang.template.db.entity.GameAncientEntity) r11.get(r11.size() - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0147, code lost:
    
        if (r0 == null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0151, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientMethod()) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0153, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越方法:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0174, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientYears()) == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0176, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越到的朝代:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0197, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientSex()) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0199, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越性别:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ba, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientId()) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01bc, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越身份:" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01dd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getAncientOrigin()) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01df, code lost:
    
        glide.w_.a.m.a.b("aaay", "普通穿越少了穿越身世说明:" + r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ba A[Catch: IOException -> 0x02be, TRY_ENTER, TryCatch #12 {IOException -> 0x02be, blocks: (B:116:0x02ba, B:118:0x02c2, B:151:0x0284), top: B:15:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c2 A[Catch: IOException -> 0x02be, TRY_LEAVE, TryCatch #12 {IOException -> 0x02be, blocks: (B:116:0x02ba, B:118:0x02c2, B:151:0x0284), top: B:15:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d6 A[Catch: IOException -> 0x02d2, TRY_LEAVE, TryCatch #1 {IOException -> 0x02d2, blocks: (B:135:0x02ce, B:126:0x02d6), top: B:134:0x02ce }] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k1(java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.MainActivity.k1(java.lang.String, int):void");
    }

    public final void l1() {
        if (System.currentTimeMillis() - this.J <= 1500 || this.t == null || this.p.size() <= 0) {
            return;
        }
        FragmentTransaction beginTransaction = this.t.beginTransaction();
        Iterator<Fragment> it = this.p.iterator();
        while (it.hasNext()) {
            beginTransaction.remove(it.next());
        }
        beginTransaction.commitAllowingStateLoss();
        this.t.executePendingTransactions();
        this.p.clear();
        MainFragmentAdapter mainFragmentAdapter = this.u;
        if (mainFragmentAdapter != null) {
            mainFragmentAdapter.notifyDataSetChanged();
        }
        b1();
        int size = this.p.size();
        int i2 = this.v;
        if (size > i2) {
            this.tabLayout.getTabAt(i2).select();
        }
        this.J = System.currentTimeMillis();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void logOutEvent(glide.w_.a.d.d dVar) {
        glide.w_.a.m.a.b("aaat", "LoginOutEvent");
        l1();
        this.m.O();
        this.m.o();
        X = "";
        Y = "";
    }

    public void m1() {
        if (this.w != null) {
            glide.w_.a.m.a.b("aaae", "会员身份变化刷新配置");
            this.w.V0();
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_main;
    }

    public final void n1(int i2) {
        ControllerService g2;
        if (c1() || (g2 = glide.r_.a.m.d.e().g()) == null || g2.v() != 2 || g2.x() != 3) {
            return;
        }
        glide.r_.a.m.d.e().l(i2);
    }

    public void o1() {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            Gson gson = new Gson();
            List<PendantCustomEntity> f2 = glide.r_.a.n.g.n.c().f();
            f2.add(0, new PendantCustomEntity());
            for (PendantCustomEntity pendantCustomEntity : f2) {
                pendantCustomEntity.setSel(false);
                Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (it.hasNext()) {
                        PendantCustomEntity next = it.next();
                        if (pendantCustomEntity.equals(next)) {
                            pendantCustomEntity.setSel(true);
                            pendantCustomEntity.setPlay(next.isPlay());
                            break;
                        }
                    }
                }
            }
            s2.D(3 + gson.toJson(f2));
            List<PendantCustomEntity> k2 = glide.r_.a.n.g.n.c().k();
            for (PendantCustomEntity pendantCustomEntity2 : k2) {
                pendantCustomEntity2.setSel(false);
                Iterator<PendantCustomEntity> it2 = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        PendantCustomEntity next2 = it2.next();
                        if (pendantCustomEntity2.equals(next2)) {
                            pendantCustomEntity2.setSel(true);
                            pendantCustomEntity2.setPlay(next2.isPlay());
                            break;
                        }
                    }
                }
            }
            s2.D(4 + gson.toJson(k2));
            s2.D('v' + glide.w_.a.m.f.a(glide.r_.a.n.g.m.b().e()));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        MaterialTgFragment materialTgFragment;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1001) {
            glide.w_.a.m.a.c("onActivityResult");
            this.k.j();
        }
        if (i2 == ScTgActivity.C && (materialTgFragment = this.H) != null) {
            materialTgFragment.E();
        }
        this.s.onActivityResult(i2, i3, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        UseHelpFragment useHelpFragment = this.q;
        if (useHelpFragment == null || !useHelpFragment.B()) {
            if (System.currentTimeMillis() - this.M > 2000) {
                this.M = System.currentTimeMillis();
                glide.w_.a.m.b.f("再按一次退出应用");
            } else {
                l();
                glide.w_.a.l.a.b(this);
                super/*androidx.activity.ComponentActivity*/.onBackPressed();
            }
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        glide.w_.b.a.c().a();
        m().removeCallbacks(this.Q);
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 24 || i2 == 25) {
            this.P = i2;
            if (!this.N) {
                this.N = true;
                m().removeCallbacks(this.Q);
                m().postDelayed(this.Q, 20L);
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        m().post(new a());
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        this.k = new glide.w_.a.m.k(this);
        N0(false);
        l();
        this.l = new glide.w_.a.g.c(this);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("tanchuang_jiange");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q(ptVipBean), new d0());
        f1();
        d1();
        if (glide.w_.a.b.b.n()) {
            T0();
        }
    }

    public void p1(List<TemplateEntity> list) {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            glide.w_.a.m.a.f("testhehe", "数据有更新,发送了数据给遥控器");
            glide.w_.a.m.f.c();
            s2.D('c' + glide.w_.a.m.f.a(list));
            s2.D('d' + glide.w_.a.m.f.a(glide.r_.a.n.g.s.i().v()));
            s2.D('e' + glide.w_.a.m.f.a(glide.r_.a.n.g.s.i().t()));
            s2.D('n' + glide.w_.a.m.f.a(glide.r_.a.n.g.s.i().u()));
        }
        glide.w_.a.m.a.f("testhaha", "压缩完成,开始发送数据");
        glide.w_.a.m.a.f("testhaha", "------------------------------------");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        P();
        b1();
        a1();
        B();
        Q0();
        F1();
        glide.w_.b.a c2 = glide.w_.b.a.c();
        l();
        c2.g(this);
        W0();
        V0();
        l();
        String absolutePath = getExternalFilesDir("rxTs").getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append("ts1.png");
        String sb2 = sb.toString();
        l();
        glide.w_.a.m.e.b(this, sb2, "rx_ts/ts1.png");
        l();
        glide.w_.a.m.e.b(this, absolutePath + str + "ts2.png", "rx_ts/ts2.png");
        l();
        glide.w_.a.m.e.b(this, absolutePath + str + "ts3.png", "rx_ts/ts3.png");
    }

    public synchronized void q1(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.G(str);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    public void r1(boolean z2) {
        this.y = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s1(HomeVideoBean homeVideoBean, boolean z2) {
        if (this.F == null) {
            l();
            this.F = new HomeVideoShareInfoPop(this);
        }
        GoodsShowSharePop goodsShowSharePop = this.G;
        if (goodsShowSharePop == null || !goodsShowSharePop.o()) {
            if (z2 && glide.w_.a.m.i.a("close_sy_tc_banner")) {
                return;
            }
            this.F.h0(homeVideoBean);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void showActivityNotifyPop(glide.w_.a.d.a aVar) {
        glide.w_.a.m.a.c("ActivityNotify:" + aVar.a());
        if (aVar.a()) {
            V = true;
            if (!glide.w_.a.b.b.n()) {
                t1();
            } else {
                if (aVar.b()) {
                    return;
                }
                u1();
            }
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void showLiveDrainage(glide.r_.a.d.x xVar) {
        N();
    }

    public final void t1() {
        if (this.n == null) {
            l();
            this.n = new glide.r_.a.p.f(this);
        }
        this.n.f();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void themeDbRefresh(glide.r_.a.d.p pVar) {
        if (!pVar.a().equals("theme_data_db_refresh")) {
            if (pVar.a().equals("pendant_data_db_refresh")) {
                new Thread(new p()).start();
                return;
            }
            return;
        }
        glide.w_.a.m.a.b("aaat", "EventString.THEME_DATA_DB_REFRESH：" + glide.r_.a.p.z.a);
        if (glide.r_.a.p.z.a) {
            return;
        }
        new Thread(new o()).start();
    }

    @Override // com.six.common.base.BaseActivity
    public void u() {
        super.u();
        glide.w_.a.b.c.i().f(MainActivity.class);
    }

    public final void u1() {
        P0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        Uri data = intent.getData();
        StringBuilder sb = new StringBuilder();
        sb.append("uri != null:");
        sb.append(data != null);
        glide.w_.a.m.a.b("aaat", sb.toString());
        if (data != null) {
            l();
            ShareZtDaoRuActivity.P(this, data);
        }
    }

    public void v1() {
        int indexOf = this.p.indexOf(this.s);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
        }
    }

    public void w1() {
        int indexOf = this.p.indexOf(this.s);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
            m().postDelayed(new y(), 100L);
        }
    }

    public void x1() {
        int indexOf = this.p.indexOf(this.s);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
            m().postDelayed(new w(), 100L);
        }
    }

    public void y1(int i2) {
        int indexOf = this.p.indexOf(this.s);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
            m().postDelayed(new x(i2), 100L);
        }
    }

    public void z1() {
        int indexOf = this.p.indexOf(this.m);
        if (indexOf >= 0) {
            this.tabLayout.getTabAt(indexOf).select();
        }
        MeFragment meFragment = this.m;
        if (meFragment != null) {
            meFragment.V();
        }
    }
}
