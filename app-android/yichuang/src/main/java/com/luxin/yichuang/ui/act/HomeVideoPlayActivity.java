package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.pop.PlayPop;
import com.luxin.yichuang.view.MyVideoView;
import com.sgl.library.view.LollipopFixedWebView;
import com.six.common.base.BaseActivity;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import com.six.common.pop.TipPop;
import glide.r_.a.p.c0;
import glide.r_.a.p.m;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoPlayActivity extends BaseActivity {

    @BindView(R.id.fl_by_pt_vip)
    public FrameLayout flByPtVip;

    @BindView(R.id.fl_vip_buy)
    public FrameLayout flVipBuy;
    public String g;
    public String h;
    public int i;

    @BindView(R.id.iv_kf_btn)
    public ImageView ivKfBtn;

    @BindView(R.id.iv_lx_ls_btn)
    public ImageView ivLxLsBtn;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_qy)
    public ImageView ivQy;

    @BindView(R.id.iv_qy_pt)
    public ImageView ivQyPt;

    @BindView(R.id.iv_share)
    public ImageView ivShare;
    public String j;
    public VipProductBean2 k;
    public VipProductBean2 l;

    @BindView(R.id.ll_buy_vip)
    public LinearLayout llBuyVip;

    @BindView(R.id.ll_kf_view)
    public LinearLayout llKfView;

    @BindView(R.id.ll_lx_ls_view)
    public LinearLayout llLxLsView;
    public VipProductBean2 m;

    @BindView(R.id.myVideoView)
    public MyVideoView myVideoView;
    public boolean n;
    public boolean o;
    public boolean p;
    public PlayPop q;
    public final Map<String, Long> r = new HashMap();

    @BindView(R.id.rl_top)
    public RelativeLayout rlTop;
    public String s;
    public String t;

    @BindView(R.id.tv_buy_jp)
    public TextView tvBuyJp;

    @BindView(R.id.tv_buy_pt_vip)
    public TextView tvBuyPtVip;

    @BindView(R.id.tv_buy_vip_tip)
    public TextView tvBuyVipTip;

    @BindView(R.id.tv_buy_yj)
    public TextView tvBuyYj;

    @BindView(R.id.tv_vip_buy)
    public TextView tvVipBuy;
    public String u;

    @BindView(2131365824)
    public LollipopFixedWebView webView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PayVipBean>> {
        public final /* synthetic */ int d;

        /* renamed from: com.luxin.yichuang.ui.act.HomeVideoPlayActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0038a implements PlayPop.h {
            public C0038a() {
            }

            @Override // com.luxin.yichuang.pop.PlayPop.h
            public void a() {
                HomeVideoPlayActivity.this.C("正在刷新会员信息，请稍后...");
                HomeVideoPlayActivity.this.c0();
                HomeVideoPlayActivity.this.q.f();
            }
        }

        public a(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            if (HomeVideoPlayActivity.this.q == null) {
                HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
                var r1 = HomeVideoPlayActivity.this;
                r1.l();
                homeVideoPlayActivity.q = new PlayPop(r1);
                HomeVideoPlayActivity.this.q.I0(new C0038a());
            }
            PayVipBean data = baseObjectResponse.getData();
            HomeVideoPlayActivity.this.q.L0(data);
            HomeVideoPlayActivity.this.q.J0(data.getSumPrice());
            HomeVideoPlayActivity.this.q.z0();
            int i = this.d;
            if (i == 2000 || i == 2002) {
                HomeVideoPlayActivity.this.q.M0("购买会员-金牌会员");
                HomeVideoPlayActivity.this.q.w0();
            } else if (i == 138) {
                HomeVideoPlayActivity.this.q.M0("购买会员-SVIP终身会员");
                HomeVideoPlayActivity.this.q.w0();
            } else if (i == 139) {
                HomeVideoPlayActivity.this.q.M0("购买会员-SVIP年度会员");
                HomeVideoPlayActivity.this.q.w0();
            } else if (i == 140) {
                HomeVideoPlayActivity.this.q.M0("购买会员-SVIP月度会员");
            } else {
                HomeVideoPlayActivity.this.q.M0("购买会员-普通会员");
            }
            HomeVideoPlayActivity.this.q.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.v_.a.f.c_.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != 1) {
                    glide.w_.a.m.b.f(this.b);
                    return;
                }
                glide.w_.a.m.b.f("支付成功");
                HomeVideoPlayActivity.this.C("正在刷新会员信息，请稍后...");
                HomeVideoPlayActivity.this.c0();
            }
        }

        public b() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            HomeVideoPlayActivity.this.runOnUiThread(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            glide.w_.a.m.a.c("user:" + data.toString());
            glide.w_.a.m.a.c("update:" + (glide.w_.a.b.b.j().equals(data) ^ true));
            if (glide.w_.a.b.b.j().equals(data)) {
                return;
            }
            glide.w_.a.b.b.N(data);
            HomeVideoPlayActivity.this.i0();
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            homeVideoPlayActivity.h0(homeVideoPlayActivity.l);
            HomeVideoPlayActivity homeVideoPlayActivity2 = HomeVideoPlayActivity.this;
            homeVideoPlayActivity2.h0(homeVideoPlayActivity2.m);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<Map<String, Long>> {
        public d(HomeVideoPlayActivity homeVideoPlayActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public e(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomeVideoPlayActivity.this.flVipBuy == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "权益图片_内容：" + value123);
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            homeVideoPlayActivity.l();
            glide.g_.a.b.w(homeVideoPlayActivity).t(value123).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(HomeVideoPlayActivity.this.ivQy);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public f(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomeVideoPlayActivity.this.flVipBuy == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            glide.w_.a.m.a.b("getConfigNew", "普通会员权益图片_内容：" + value123);
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            homeVideoPlayActivity.l();
            glide.g_.a.b.w(homeVideoPlayActivity).t(value123).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(HomeVideoPlayActivity.this.ivQyPt);
            HomeVideoPlayActivity.this.ivQyPt.setVisibility(0);
            HomeVideoPlayActivity.this.flByPtVip.setVisibility(0);
            HomeVideoPlayActivity.this.b0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public g(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomeVideoPlayActivity.this.flVipBuy == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "文案_内容：" + value123);
            HomeVideoPlayActivity.this.tvBuyVipTip.setText(value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<VipProductBean2>> {
        public h(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomeVideoPlayActivity.this.d0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VipProductBean2> baseObjectResponse) {
            String str2;
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            if (homeVideoPlayActivity.tvBuyPtVip == null) {
                return;
            }
            homeVideoPlayActivity.k = baseObjectResponse.getData();
            if (HomeVideoPlayActivity.this.k.getReduction() == 0) {
                str2 = "购买普通VIP " + HomeVideoPlayActivity.this.k.getPrice() + "元/终身";
            } else {
                str2 = "购买普通VIP " + (HomeVideoPlayActivity.this.k.getPrice() - HomeVideoPlayActivity.this.k.getReduction()) + "元/终身";
            }
            HomeVideoPlayActivity.this.tvBuyPtVip.setText(str2);
            if (HomeVideoPlayActivity.this.n) {
                HomeVideoPlayActivity.this.tvBuyPtVip.setText("您已经是普通VIP");
            }
            if (HomeVideoPlayActivity.this.o) {
                HomeVideoPlayActivity.this.tvBuyPtVip.setText("您已经是终身会员");
            }
            if (HomeVideoPlayActivity.this.p) {
                HomeVideoPlayActivity.this.tvBuyPtVip.setText("您已经是金牌会员");
            }
            HomeVideoPlayActivity.this.d0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends WebViewClient {
            public a() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                HomeVideoPlayActivity.this.u = str;
                glide.w_.a.m.a.b("aaat", "onPageStarted_startUrl:" + HomeVideoPlayActivity.this.u);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                glide.w_.a.m.a.b("aaat", "shouldOverrideUrlLoading_url:" + str);
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                try {
                    if (TextUtils.isEmpty(HomeVideoPlayActivity.this.u) || !HomeVideoPlayActivity.this.u.equals(str)) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    if (!str.startsWith("http:") && !str.startsWith("https:")) {
                        HomeVideoPlayActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends BaseObserver<BaseObjectResponse<InvitationInfoBean>> {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements glide.w_.a.i.b.a {
                public a(b bVar) {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public b(boolean z) {
                super(z);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity, android.content.Context, com.six.common.base.BaseActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<InvitationInfoBean> baseObjectResponse) {
                InvitationInfoBean data = baseObjectResponse.getData();
                if (data == null) {
                    glide.w_.a.m.b.f("查看失败");
                    return;
                }
                var r0 = HomeVideoPlayActivity.this;
                r0.l();
                TipPop tipPop = new TipPop(r0);
                tipPop.q0("我的老师");
                tipPop.l0(data.getStr());
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new a(this));
                tipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public i(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
        @Override // com.six.common.net.base.BaseObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void d(java.lang.String r7, com.six.common.net.base.BaseObjectResponse<com.luxin.yichuang.bean.PtVipBean> r8) {
            /*
                r6 = this;
                java.lang.Object r7 = r8.getData()
                com.luxin.yichuang.bean.PtVipBean r7 = (com.luxin.yichuang.bean.PtVipBean) r7
                java.lang.String r7 = r7.getValue123()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "我的团队长是否跳转H5_内容："
                r8.append(r0)
                r8.append(r7)
                java.lang.String r8 = r8.toString()
                java.lang.String r0 = "getConfigNew"
                glide.w_.a.m.a.b(r0, r8)
                boolean r8 = android.text.TextUtils.isEmpty(r7)
                r0 = 0
                r1 = 1
                if (r8 != 0) goto Lbf
                java.lang.String r8 = ","
                java.lang.String[] r7 = r7.split(r8)
                r8 = r7[r0]
                java.lang.String r2 = "1"
                boolean r8 = android.text.TextUtils.equals(r2, r8)
                if (r8 == 0) goto Lbf
                int r8 = r7.length
                r2 = 2
                if (r8 < r2) goto Lbf
                r7 = r7[r1]
                boolean r8 = android.text.TextUtils.isEmpty(r7)
                if (r8 != 0) goto Lbf
                java.lang.String r8 = "htt"
                boolean r8 = r7.startsWith(r8)
                if (r8 == 0) goto Lbf
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.sgl.library.view.LollipopFixedWebView r8 = r8.webView
                android.webkit.WebSettings r8 = r8.getSettings()
                r8.setJavaScriptEnabled(r1)
                r8.setDomStorageEnabled(r1)
                r8.setUseWideViewPort(r1)
                r8.setLoadWithOverviewMode(r1)
                r8.setCacheMode(r2)
                android.webkit.WebSettings$LayoutAlgorithm r2 = android.webkit.WebSettings.LayoutAlgorithm.NARROW_COLUMNS
                r8.setLayoutAlgorithm(r2)
                java.lang.String r2 = "UTF-8"
                r8.setDefaultTextEncodingName(r2)
                android.webkit.WebSettings$PluginState r2 = android.webkit.WebSettings.PluginState.ON
                r8.setPluginState(r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.sgl.library.view.LollipopFixedWebView r3 = r2.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity$m r4 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity$m
                r5 = 0
                r4.<init>(r2, r5)
                java.lang.String r2 = "android"
                r3.addJavascriptInterface(r4, r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.sgl.library.view.LollipopFixedWebView r3 = r2.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity$m r4 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity$m
                r4.<init>(r2, r5)
                java.lang.String r2 = "Android"
                r3.addJavascriptInterface(r4, r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.sgl.library.view.LollipopFixedWebView r2 = r2.webView
                android.webkit.WebSettings r2 = r2.getSettings()
                r2.setJavaScriptCanOpenWindowsAutomatically(r1)
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 21
                if (r2 < r3) goto La4
                r8.setMixedContentMode(r0)
            La4:
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.sgl.library.view.LollipopFixedWebView r8 = r8.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity$i$a r2 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity$i$a
                r2.<init>()
                r8.setWebViewClient(r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity.Z(r8, r7)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r7 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                java.lang.String r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.Y(r7)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity.a0(r7, r8)
                goto Lc0
            Lbf:
                r1 = 0
            Lc0:
                if (r1 != 0) goto Le4
                glide.w_.a.f.e r7 = glide.w_.a.f.e_.a()
                java.lang.Class<glide.r_.a.h.d.a> r8 = glide.r_.a.h.d.a_.class
                java.lang.Object r7 = r7.b(r8)
                glide.r_.a.h.d.a r7 = (glide.r_.a.h.d.a) r7
                k.a.g r7 = r7.k1()
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity.this
                glide.z_.a.b r8 = r8.k()
                k.a.g r7 = r7.f(r8)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity$i$b r8 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity$i$b
                r8.<init>(r0)
                glide.w_.a.f.f_.a(r7, r8)
            Le4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HomeVideoPlayActivity.i.d(java.lang.String, com.six.common.net.base.BaseObjectResponse):void");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<ServiceQRBean>> {
        public j(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ServiceQRBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            HomeVideoPlayActivity.this.j = baseObjectResponse.getData().getKfUrl();
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            homeVideoPlayActivity.l();
            glide.g_.a.b.w(homeVideoPlayActivity).t(HomeVideoPlayActivity.this.j).A0(HomeVideoPlayActivity.this.ivQrCode);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends glide.w_.a.g.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a(k kVar) {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    glide.w_.a.m.b.f("二维码保存成功！");
                } else {
                    glide.w_.a.m.b.f("二维码保存失败！");
                }
            }
        }

        public k() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r0 = HomeVideoPlayActivity.this;
            r0.l();
            glide.r_.a.p.m.c(r0, HomeVideoPlayActivity.this.j, glide.r_.a.p.m.a() + "客服二维码.png", new a(this));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<List<VipProductBean2>>> {
        public l(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipProductBean2>> baseObjectResponse) {
            List<VipProductBean2> data = baseObjectResponse.getData();
            if (data.size() == 0) {
                return;
            }
            for (int i = 0; i < data.size(); i++) {
                VipProductBean2 vipProductBean2 = data.get(i);
                if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002) {
                    HomeVideoPlayActivity.this.l = vipProductBean2;
                }
                if (vipProductBean2.getId() == 138) {
                    HomeVideoPlayActivity.this.m = vipProductBean2;
                }
            }
            HomeVideoPlayActivity homeVideoPlayActivity = HomeVideoPlayActivity.this;
            homeVideoPlayActivity.h0(homeVideoPlayActivity.l);
            HomeVideoPlayActivity homeVideoPlayActivity2 = HomeVideoPlayActivity.this;
            homeVideoPlayActivity2.h0(homeVideoPlayActivity2.m);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a(m mVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public m() {
        }

        public /* synthetic */ m(HomeVideoPlayActivity homeVideoPlayActivity, d dVar) {
            this();
        }

        @JavascriptInterface
        public void setTitleName(String str) {
            glide.w_.a.m.a.b("aaat", "titleName:" + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HomeVideoPlayActivity.this.m().post(new a(this));
        }
    }

    public static void j0(Context context, String str, String str2, int i2) {
        Intent intent = new Intent(context, (Class<?>) HomeVideoPlayActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("mp4Url", str2);
        intent.putExtra("id", i2);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        if (this.rlTop.getVisibility() != 8) {
            super.E();
            return;
        }
        this.rlTop.setVisibility(0);
        this.llBuyVip.setVisibility(8);
        this.llLxLsView.setVisibility(8);
        this.llKfView.setVisibility(8);
    }

    public final void b0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).Z1().f(j()), new h(false));
    }

    public void c0() {
        this.llBuyVip.setVisibility(8);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(j()), new c(false));
    }

    public final void d0() {
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).j().f(k()), new l(false));
    }

    public final void e0(String str) {
        if (TextUtils.isEmpty(this.u)) {
            HashMap hashMap = new HashMap();
            String c2 = glide.w_.a.b.b.c();
            if (TextUtils.isEmpty(c2)) {
                this.webView.loadUrl(str);
                return;
            }
            hashMap.put("equipmentToken", c2);
            hashMap.put("userToken", glide.w_.a.b.b.k());
            String str2 = str + "?userToken=" + glide.w_.a.b.b.k() + "&equipmentToken=" + c2;
            this.webView.loadUrl(str2, hashMap);
            glide.t_.a.f.b("url:" + str2);
        }
    }

    public final void f0() {
        if (!TextUtils.isEmpty(this.t)) {
            e0(this.t);
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("wdtdz_tz_kg_yc");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new i(false));
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        this.r.put(this.h, Long.valueOf(this.myVideoView.getSavePlayTime()));
        k0(this.s, glide.w_.a.m.f.a(this.r));
        super.finish();
    }

    public final void g0(int i2) {
        B();
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setVipItemId(i2);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(k()), new a(i2));
    }

    public final void h0(VipProductBean2 vipProductBean2) {
        if (vipProductBean2 == null) {
            d0();
            return;
        }
        if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002) {
            String str = vipProductBean2.getId() == 2000 ? "补差价升金牌会员\n" : "购买金牌会员\n";
            if (vipProductBean2.getReduction() == 0) {
                this.tvBuyJp.setText(str + vipProductBean2.getPrice() + "元");
            } else {
                this.tvBuyJp.setText(str + (vipProductBean2.getPrice() - vipProductBean2.getReduction()) + "元（已减免" + vipProductBean2.getReduction() + "元）");
            }
        }
        if (vipProductBean2.getId() == 138) {
            if (vipProductBean2.getReduction() == 0) {
                this.tvBuyYj.setText("购买超级SVIP会员\n" + vipProductBean2.getPrice() + "元");
            } else {
                this.tvBuyYj.setText("购买超级SVIP会员\n" + (vipProductBean2.getPrice() - vipProductBean2.getReduction()) + "元（已减免" + vipProductBean2.getReduction() + "元）");
            }
        }
        if (this.o) {
            this.tvBuyYj.setText("您已经是终身会员");
        }
        if (this.p) {
            this.tvBuyYj.setVisibility(8);
            this.tvBuyJp.setText("您已经是金牌会员");
        }
    }

    public final void i0() {
        UserBean j2 = glide.w_.a.b.b.j();
        if (!TextUtils.isEmpty(j2.getUpUserId())) {
            this.ivLxLsBtn.setVisibility(0);
        }
        boolean z = true;
        if (j2.getVipStatus() != 1) {
            boolean z2 = j2.getVipType2() == 5;
            if (j2.getVipType2() == 6) {
                this.n = true;
            }
            z = z2;
        } else if (j2.getVipType2() == 4) {
            this.p = true;
            this.flVipBuy.setVisibility(8);
            this.tvVipBuy.setVisibility(8);
        } else if (j2.getVipId() == 138 || j2.getVipId() == 141) {
            this.o = true;
        }
        if (glide.r_.a.n.d.t) {
            this.flVipBuy.setVisibility(8);
            this.tvVipBuy.setVisibility(8);
            this.ivShare.setVisibility(8);
        }
        if (z) {
            this.ivKfBtn.setVisibility(0);
        }
        if (z && TextUtils.isEmpty(this.j)) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P2(), new j(false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0034 -> B:8:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k0(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            glide.w_.a.m.c.e(r4)
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            r4 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L27
            r2 = 0
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L27
            byte[] r4 = r5.getBytes()     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            r1.write(r4)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            java.lang.String r4 = "aaat"
            java.lang.String r5 = "写入txt成功"
            glide.w_.a.m.a.b(r4, r5)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            r1.close()     // Catch: java.lang.Exception -> L33
            goto L37
        L21:
            r4 = move-exception
            goto L2a
        L23:
            r5 = move-exception
            r1 = r4
            r4 = r5
            goto L39
        L27:
            r5 = move-exception
            r1 = r4
            r4 = r5
        L2a:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L37
            r1.close()     // Catch: java.lang.Exception -> L33
            goto L37
        L33:
            r4 = move-exception
            r4.printStackTrace()
        L37:
            return
        L38:
            r4 = move-exception
        L39:
            if (r1 == 0) goto L43
            r1.close()     // Catch: java.lang.Exception -> L3f
            goto L43
        L3f:
            r5 = move-exception
            r5.printStackTrace()
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HomeVideoPlayActivity.k0(java.lang.String, java.lang.String):void");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_home_video_play;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == glide.v_.a.e.a.q && i3 == glide.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付成功");
                C("正在刷新会员信息，请稍后...");
                c0();
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new b());
            }
        }
    }

    public void onBackPressed() {
        if (this.rlTop.getVisibility() != 8) {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
            return;
        }
        this.rlTop.setVisibility(0);
        this.llBuyVip.setVisibility(8);
        this.llLxLsView.setVisibility(8);
        this.llKfView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_share, R.id.iv_close_vip_buy, R.id.fl_vip_buy, R.id.tv_vip_buy, R.id.iv_kf_btn, R.id.tv_kf_close, R.id.tv_save_qr_code, R.id.tv_buy_pt_vip, R.id.tv_buy_jp, R.id.tv_buy_yj, R.id.tv_buy_close, R.id.iv_lx_ls_btn, R.id.tv_lx_ls_close})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_vip_buy /* 2131362293 */:
            case R.id.tv_vip_buy /* 2131365602 */:
                this.llBuyVip.setVisibility(0);
                this.rlTop.setVisibility(8);
                return;
            case R.id.iv_close_vip_buy /* 2131362410 */:
                this.flVipBuy.setVisibility(8);
                this.tvVipBuy.setVisibility(0);
                return;
            case R.id.iv_kf_btn /* 2131362562 */:
                this.llKfView.setVisibility(0);
                this.rlTop.setVisibility(8);
                return;
            case R.id.iv_lx_ls_btn /* 2131362592 */:
                f0();
                this.llLxLsView.setVisibility(0);
                this.rlTop.setVisibility(8);
                return;
            case R.id.iv_share /* 2131362737 */:
                String str = "老师正在讲课\n请复制此消息  打开[易创相机APP] \n现在参与学习#YiChuang#" + this.i;
                glide.w_.a.b.a.d = str;
                l();
                c0.f(this, str, "com.tencent.mm");
                glide.w_.a.m.c.b(str);
                return;
            case R.id.tv_buy_close /* 2131364560 */:
                this.llBuyVip.setVisibility(8);
                this.rlTop.setVisibility(0);
                return;
            case R.id.tv_buy_jp /* 2131364565 */:
                if (this.p) {
                    glide.w_.a.m.b.f("您当前已经是金牌会员了，请勿重复购买");
                    return;
                }
                if (this.l == null) {
                    d0();
                    glide.w_.a.m.b.f("获取VIP信息失败，正在重新获取");
                    return;
                }
                glide.w_.a.m.a.c("jpItemsBean.getId(): " + this.l.getId());
                g0(this.l.getId());
                return;
            case R.id.tv_buy_pt_vip /* 2131364568 */:
                if (this.p) {
                    glide.w_.a.m.b.f("您当前已经是金牌会员了，不需要再购买超级SVIP");
                    return;
                }
                if (this.o) {
                    glide.w_.a.m.b.f("您当前已经是终身会员了，请勿重复购买");
                    return;
                }
                if (this.n) {
                    glide.w_.a.m.b.f("您当前已经是普通VIP了，请勿重复购买");
                    return;
                }
                if (this.k == null) {
                    b0();
                    glide.w_.a.m.b.f("获取VIP信息失败，正在重新获取");
                    return;
                }
                glide.w_.a.m.a.c("ptItemsBean.getId(): " + this.k.getId());
                g0(this.k.getId());
                return;
            case R.id.tv_buy_yj /* 2131364573 */:
                if (this.p) {
                    glide.w_.a.m.b.f("您当前已经是金牌会员了，不需要再购买超级SVIP");
                    return;
                }
                if (this.o) {
                    glide.w_.a.m.b.f("您当前已经是终身会员了，请勿重复购买");
                    return;
                }
                if (this.m == null) {
                    d0();
                    glide.w_.a.m.b.f("获取VIP信息失败，正在重新获取");
                    return;
                }
                glide.w_.a.m.a.c("yjItemsBean.getId(): " + this.m.getId());
                g0(this.m.getId());
                return;
            case R.id.tv_kf_close /* 2131364939 */:
                this.llKfView.setVisibility(8);
                this.rlTop.setVisibility(0);
                return;
            case R.id.tv_lx_ls_close /* 2131365029 */:
                this.llLxLsView.setVisibility(8);
                this.rlTop.setVisibility(0);
                return;
            case R.id.tv_save_qr_code /* 2131365289 */:
                l();
                new glide.w_.a.g.c(this).b(new k(), "android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        i0();
        PlayPop playPop = this.q;
        if (playPop != null) {
            playPop.y0();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        super.onStop();
        this.myVideoView.x();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        Long l2;
        String z = glide.w_.a.m.e.z(this.s);
        if (!TextUtils.isEmpty(z)) {
            this.r.putAll((Map) glide.w_.a.m.f.c().fromJson(z, new d(this).getType()));
            glide.w_.a.m.a.b("aaat", "playInfoMap.size():" + this.r.size());
        }
        this.myVideoView.setLooping(true);
        C("正在加载，请稍后...");
        this.myVideoView.setVideoPath(this.h);
        if (this.r.size() > 0 && (l2 = this.r.get(this.h)) != null) {
            this.myVideoView.setPlayTime(l2.longValue());
            if (l2.longValue() > 0) {
                glide.w_.a.m.b.f("继续上次未完成的学习");
            }
        }
        d0();
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("vipquanyi");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(j()), new e(false));
        PtVipBean ptVipBean2 = new PtVipBean();
        ptVipBean2.setKey123("putongquanyi");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean2).f(j()), new f(false));
        PtVipBean ptVipBean3 = new PtVipBean();
        ptVipBean3.setKey123("title_abc");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean3).f(j()), new g(false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        getWindow().addFlags(128);
        this.e.setTitle(this.g, 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.ivKfBtn.setVisibility(8);
        this.llKfView.setVisibility(8);
        this.ivLxLsBtn.setVisibility(8);
        this.llLxLsView.setVisibility(8);
        this.llBuyVip.setVisibility(8);
        this.flVipBuy.setVisibility(0);
        this.tvVipBuy.setVisibility(8);
        this.ivQyPt.setVisibility(8);
        this.flByPtVip.setVisibility(8);
        this.s = getExternalFilesDir("data_info") + File.separator + "video_play.txt";
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("title");
        this.h = intent.getStringExtra("mp4Url");
        this.i = intent.getIntExtra("id", 0);
    }
}
