package com.luxin.yichuang.ui.act;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.BounceInterpolator;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.XnZbDmAdapter;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.bean.XnZbInfoBean;
import com.luxin.yichuang.bean.XnZbUserBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.pop.InputMsgDialog;
import com.luxin.yichuang.pop.JbPop;
import com.luxin.yichuang.view.MyRecyclerView2;
import com.luxin.yichuang.view.MyVideoView;
import com.luxin.yichuang.view.ShoppingView;
import com.sgl.library.view.LollipopFixedWebView;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.p.c0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoPlayActivity2 extends BaseActivity {
    public XnZbInfoBean A;
    public String B;
    public Runnable C;
    public Runnable D;
    public Runnable E;
    public boolean F;
    public String G;
    public XnZbDmAdapter J;
    public XnZbInfoBean L;
    public boolean M;
    public VipProductBean2 N;
    public String O;
    public String P;
    public int Q;
    public int R;
    public int S;
    public int U;
    public int V;

    @BindView(R.id.fl_top_tip_info)
    public FrameLayout flTopTipInfo;

    @BindView(R.id.fl_vip_buy)
    public FrameLayout flVipBuy;

    @BindView(R.id.fl_zj_msg_skip)
    public FrameLayout flZjMsgSkip;
    public String g;
    public String h;
    public int i;

    @BindView(R.id.iv_goods_img)
    public ImageView ivGoodsImg;

    @BindView(R.id.iv_have_new_info)
    public ImageView ivHaveNewInfo;

    @BindView(R.id.iv_kf_btn)
    public ImageView ivKfBtn;

    @BindView(R.id.iv_logo)
    public ImageView ivLogo;

    @BindView(R.id.iv_lx_ls_btn)
    public ImageView ivLxLsBtn;

    @BindView(R.id.iv_open_gwc)
    public ImageView ivOpenGwc;

    @BindView(R.id.iv_play)
    public ImageView ivPlay;

    @BindView(R.id.iv_vip_type2)
    public ImageView ivVipType2;

    @BindView(R.id.iv_zb_end_img)
    public ImageView ivZbEndImg;

    @BindView(R.id.iv_zj_img_info)
    public ImageView ivZjImgInfo;

    @BindView(R.id.iv_zj_msg_cover)
    public ImageView ivZjMsgCover;
    public String j;
    public String k;

    @BindView(R.id.ll_lx_ls_view)
    public LinearLayout llLxLsView;

    @BindView(R.id.ll_top_title)
    public LinearLayout llTopTitle;

    @BindView(R.id.ll_zj_info)
    public LinearLayout llZjInfo;

    @BindView(R.id.ll_zj_msg_close)
    public LinearLayout llZjMsgClose;

    @BindView(R.id.ll_zj_msg_open)
    public LinearLayout llZjMsgOpen;
    public String m;

    @BindView(R.id.myVideoView)
    public MyVideoView myVideoView;

    @BindView(R.id.myVideoView2)
    public MyVideoView myVideoView2;
    public String n;
    public String o;
    public Vector<XnZbInfoBean> p;
    public CountDownTimer q;

    @BindView(R.id.rv_dm)
    public MyRecyclerView2 rvDm;

    @BindView(R.id.rv_root_view)
    public RelativeLayout rvRootView;
    public int s;

    @BindView(R.id.shoppingView)
    public ShoppingView shoppingView;

    @BindView(R.id.sv_zj_img_info)
    public NestedScrollView svZjImgInfo;
    public InputMsgDialog t;

    @BindView(R.id.tv_goods_rob)
    public TextView tvGoodsRob;

    @BindView(R.id.tv_goods_title)
    public TextView tvGoodsTitle;

    @BindView(R.id.tv_look_num)
    public TextView tvLookNum;

    @BindView(R.id.tv_new_zj_msg)
    public TextView tvNewZjMsg;

    @BindView(R.id.tv_send_msg)
    public TextView tvSendMsg;

    @BindView(2131365531)
    public TextView tvTitle;

    @BindView(R.id.tv_top_tip_msg)
    public TextView tvTopTipMsg;

    @BindView(R.id.tv_top_tip_msg_zj)
    public TextView tvTopTipMsgZj;

    @BindView(R.id.tv_top_tip_name)
    public TextView tvTopTipName;

    @BindView(R.id.tv_tw_content)
    public TextView tvTwContent;

    @BindView(R.id.tv_xd_num)
    public TextView tvXdNum;

    @BindView(R.id.tv_zj_info_text)
    public TextView tvZjInfoText;

    @BindView(R.id.tv_zj_info_type)
    public TextView tvZjInfoType;

    @BindView(R.id.tv_zj_msg_content)
    public TextView tvZjMsgContent;

    @BindView(2131365824)
    public LollipopFixedWebView webView;
    public final Map<String, Long> l = new HashMap();
    public boolean r = true;
    public final Map<String, XnZbInfoBean> u = new LinkedHashMap();
    public final List<XnZbUserBean.UserDTO> v = new ArrayList();
    public final List<String> w = new ArrayList();
    public int x = 200;
    public int y = 2000;
    public int z = 3;
    public final List<String> H = new ArrayList();
    public final List<String> I = new ArrayList();
    public final List<String> K = new ArrayList();
    public final Map<String, Integer> T = new LinkedHashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            HomeVideoPlayActivity2.this.rvRootView.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
            int i = homeVideoPlayActivity2.s;
            if (i == 0) {
                homeVideoPlayActivity2.s = height;
                return;
            }
            if (i == height) {
                return;
            }
            if (i - height > 200) {
                homeVideoPlayActivity2.s = height;
                glide.w_.a.m.a.b("aaat", "软键盘显示");
            } else if (height - i > 200) {
                homeVideoPlayActivity2.s = height;
                glide.w_.a.m.a.b("aaat", "软键盘隐藏");
                if (HomeVideoPlayActivity2.this.t != null) {
                    HomeVideoPlayActivity2.this.t.dismiss();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            glide.r_.a.p.g.b(HomeVideoPlayActivity2.this.tvXdNum);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<Map<String, Long>> {
        public c(HomeVideoPlayActivity2 homeVideoPlayActivity2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public d(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomeVideoPlayActivity2.this.S0();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity2, com.six.common.base.BaseActivity, android.app.Activity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (HomeVideoPlayActivity2.this.tvTitle == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "弹幕txt_内容：" + value123);
            StringBuilder sb = new StringBuilder();
            var r0 = HomeVideoPlayActivity2.this;
            r0.l();
            sb.append(r0.getExternalFilesDir("zbhs").getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append("dm");
            String sb2 = sb.toString();
            HomeVideoPlayActivity2.this.O = sb2 + str2 + glide.w_.a.m.c.q(value123);
            if (glide.w_.a.m.e.r(HomeVideoPlayActivity2.this.O)) {
                HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                homeVideoPlayActivity2.P0(homeVideoPlayActivity2.O, 1);
                glide.w_.a.m.a.b("aaat", "弹幕txt_存在：");
            } else {
                glide.w_.a.m.e.e(sb2);
                HomeVideoPlayActivity2.this.T.put(value123, 1);
                glide.w_.a.m.a.b("aaat", "弹幕txt_不存在：");
            }
            HomeVideoPlayActivity2.this.S0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            HomeVideoPlayActivity2.this.S0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<XnZbUserBean>> {
        public e(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomeVideoPlayActivity2.this.S0();
        }

        /* JADX WARN: Type inference failed for: r2v6, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity2, com.six.common.base.BaseActivity, android.app.Activity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<XnZbUserBean> baseObjectResponse) {
            if (HomeVideoPlayActivity2.this.tvTitle == null) {
                return;
            }
            XnZbUserBean data = baseObjectResponse.getData();
            HomeVideoPlayActivity2.this.v.addAll(data.getUser());
            HomeVideoPlayActivity2.this.w.addAll(data.getName());
            var r2 = HomeVideoPlayActivity2.this;
            r2.l();
            String absolutePath = r2.getExternalFilesDir("zbhs").getAbsolutePath();
            if (!TextUtils.isEmpty(HomeVideoPlayActivity2.this.j)) {
                HomeVideoPlayActivity2.this.P = absolutePath + File.separator + glide.w_.a.m.c.q(HomeVideoPlayActivity2.this.j);
                if (glide.w_.a.m.e.r(HomeVideoPlayActivity2.this.P)) {
                    HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                    homeVideoPlayActivity2.P0(homeVideoPlayActivity2.P, 2);
                } else {
                    HomeVideoPlayActivity2.this.T.put(HomeVideoPlayActivity2.this.j, 2);
                }
            }
            HomeVideoPlayActivity2.this.S0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            HomeVideoPlayActivity2.this.S0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public f(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }

        public void onComplete() {
            if (HomeVideoPlayActivity2.this.tvTitle == null) {
                return;
            }
            glide.w_.a.m.a.b("aaay", "下载txt完成_savePath：" + this.a);
            long length = new File(this.a).length();
            glide.w_.a.m.a.b("aaay", "下载txt完成_savePath_fileLength：" + length);
            if (length != 0) {
                HomeVideoPlayActivity2.this.P0(this.a, this.b);
                HomeVideoPlayActivity2.this.S0();
                return;
            }
            HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
            if (homeVideoPlayActivity2.V <= 5) {
                homeVideoPlayActivity2.I0(this.a, this.c, this.b);
            }
            HomeVideoPlayActivity2.this.V++;
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.a.b("aaat", "下载txt文件失败");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (HomeVideoPlayActivity2.this.tvTitle == null || eVar.c() <= 0) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<XnZbInfoBean>> {
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, String str) {
            super(z);
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<XnZbInfoBean> baseObjectResponse) {
            boolean z;
            if (HomeVideoPlayActivity2.this.tvTitle == null) {
                return;
            }
            XnZbInfoBean data = baseObjectResponse.getData();
            if (HomeVideoPlayActivity2.this.A == null) {
                HomeVideoPlayActivity2.this.A = new XnZbInfoBean();
                z = true;
            } else {
                z = false;
            }
            HomeVideoPlayActivity2.this.B = data.getVideo();
            String text = data.getText();
            HomeVideoPlayActivity2.this.A.setInfoType(5);
            HomeVideoPlayActivity2.this.A.setMsgInfo(text);
            HomeVideoPlayActivity2.this.A.setImg(data.getImg());
            HomeVideoPlayActivity2.this.A.setVideo(HomeVideoPlayActivity2.this.B);
            HomeVideoPlayActivity2.this.p.add(HomeVideoPlayActivity2.this.A);
            HomeVideoPlayActivity2.this.tvTwContent.setText("我的提问：" + this.d);
            HomeVideoPlayActivity2.this.tvZjMsgContent.setText(text);
            if (TextUtils.isEmpty(text)) {
                HomeVideoPlayActivity2.this.tvZjInfoText.setVisibility(8);
            } else {
                HomeVideoPlayActivity2.this.tvZjInfoText.setText(text);
                HomeVideoPlayActivity2.this.tvZjInfoText.setVisibility(0);
            }
            if (TextUtils.isEmpty(HomeVideoPlayActivity2.this.B)) {
                HomeVideoPlayActivity2.this.flZjMsgSkip.setVisibility(8);
            } else {
                HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                homeVideoPlayActivity2.l();
                glide.g_.a.b.w(homeVideoPlayActivity2).t(HomeVideoPlayActivity2.this.B).i(2131232369).Z(2131232369).A0(HomeVideoPlayActivity2.this.ivZjMsgCover);
                HomeVideoPlayActivity2.this.ivPlay.setVisibility(8);
                if (glide.w_.a.m.e.v(HomeVideoPlayActivity2.this.B)) {
                    HomeVideoPlayActivity2.this.ivPlay.setVisibility(0);
                }
            }
            if (z) {
                HomeVideoPlayActivity2.this.llZjMsgOpen.setVisibility(0);
            } else {
                HomeVideoPlayActivity2.this.tvNewZjMsg.setVisibility(0);
            }
            HomeVideoPlayActivity2.this.m().removeCallbacks(HomeVideoPlayActivity2.this.C);
            HomeVideoPlayActivity2.this.m().postDelayed(HomeVideoPlayActivity2.this.C, 8000L);
            if (HomeVideoPlayActivity2.this.r) {
                HomeVideoPlayActivity2 homeVideoPlayActivity22 = HomeVideoPlayActivity2.this;
                homeVideoPlayActivity22.rvDm.scrollToPosition(homeVideoPlayActivity22.p.size() - 1);
            } else {
                HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(0);
            }
            HomeVideoPlayActivity2.this.F = true;
            HomeVideoPlayActivity2.this.m().removeCallbacks(HomeVideoPlayActivity2.this.D);
            HomeVideoPlayActivity2.this.m().postDelayed(HomeVideoPlayActivity2.this.D, 2000L);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends WebViewClient {
            public a() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                HomeVideoPlayActivity2.this.o = str;
                glide.w_.a.m.a.b("aaat", "onPageStarted_startUrl:" + HomeVideoPlayActivity2.this.o);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                glide.w_.a.m.a.b("aaat", "shouldOverrideUrlLoading_url:" + str);
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                try {
                    if (TextUtils.isEmpty(HomeVideoPlayActivity2.this.o) || !HomeVideoPlayActivity2.this.o.equals(str)) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    if (!str.startsWith("http:") && !str.startsWith("https:")) {
                        HomeVideoPlayActivity2.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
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

            /* JADX WARN: Type inference failed for: r0v1, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity2, android.content.Context, com.six.common.base.BaseActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<InvitationInfoBean> baseObjectResponse) {
                if (HomeVideoPlayActivity2.this.tvTitle == null) {
                    return;
                }
                InvitationInfoBean data = baseObjectResponse.getData();
                if (data == null) {
                    glide.w_.a.m.b.f("查看失败");
                    return;
                }
                var r0 = HomeVideoPlayActivity2.this;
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

        public h(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        @Override // com.six.common.net.base.BaseObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void d(java.lang.String r7, com.six.common.net.base.BaseObjectResponse<com.luxin.yichuang.bean.PtVipBean> r8) {
            /*
                r6 = this;
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r7 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                android.widget.TextView r7 = r7.tvTitle
                if (r7 != 0) goto L7
                return
            L7:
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
                if (r8 != 0) goto Lc6
                java.lang.String r8 = ","
                java.lang.String[] r7 = r7.split(r8)
                r8 = r7[r0]
                java.lang.String r2 = "1"
                boolean r8 = android.text.TextUtils.equals(r2, r8)
                if (r8 == 0) goto Lc6
                int r8 = r7.length
                r2 = 2
                if (r8 < r2) goto Lc6
                r7 = r7[r1]
                boolean r8 = android.text.TextUtils.isEmpty(r7)
                if (r8 != 0) goto Lc6
                java.lang.String r8 = "htt"
                boolean r8 = r7.startsWith(r8)
                if (r8 == 0) goto Lc6
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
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
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                com.sgl.library.view.LollipopFixedWebView r3 = r2.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$v r4 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$v
                r5 = 0
                r4.<init>(r2, r5)
                java.lang.String r2 = "android"
                r3.addJavascriptInterface(r4, r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                com.sgl.library.view.LollipopFixedWebView r3 = r2.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$v r4 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$v
                r4.<init>(r2, r5)
                java.lang.String r2 = "Android"
                r3.addJavascriptInterface(r4, r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r2 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                com.sgl.library.view.LollipopFixedWebView r2 = r2.webView
                android.webkit.WebSettings r2 = r2.getSettings()
                r2.setJavaScriptCanOpenWindowsAutomatically(r1)
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 21
                if (r2 < r3) goto Lab
                r8.setMixedContentMode(r0)
            Lab:
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                com.sgl.library.view.LollipopFixedWebView r8 = r8.webView
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$h$a r2 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$h$a
                r2.<init>()
                r8.setWebViewClient(r2)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.w0(r8, r7)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r7 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                java.lang.String r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.v0(r7)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.x0(r7, r8)
                goto Lc7
            Lc6:
                r1 = 0
            Lc7:
                if (r1 != 0) goto Leb
                glide.w_.a.f.e r7 = glide.w_.a.f.e_.a()
                java.lang.Class<glide.r_.a.h.d.a> r8 = glide.r_.a.h.d.a_.class
                java.lang.Object r7 = r7.b(r8)
                glide.r_.a.h.d.a r7 = (glide.r_.a.h.d.a) r7
                k.a.g r7 = r7.k1()
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2 r8 = com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.this
                glide.z_.a.b r8 = r8.k()
                k.a.g r7 = r7.f(r8)
                com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$h$b r8 = new com.luxin.yichuang.ui.act.HomeVideoPlayActivity2$h$b
                r8.<init>(r0)
                glide.w_.a.f.f_.a(r7, r8)
            Leb:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.h.d(java.lang.String, com.six.common.net.base.BaseObjectResponse):void");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<ServiceQRBean>> {
        public i(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ServiceQRBean> baseObjectResponse) {
            if (HomeVideoPlayActivity2.this.tvTitle == null || baseObjectResponse.getData() == null) {
                return;
            }
            HomeVideoPlayActivity2.this.k = baseObjectResponse.getData().getKfUrl();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements DialogInterface.OnDismissListener {
        public j() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            String a = HomeVideoPlayActivity2.this.t.a();
            if (TextUtils.isEmpty(a)) {
                return;
            }
            XnZbInfoBean xnZbInfoBean = new XnZbInfoBean();
            xnZbInfoBean.setMe(true);
            xnZbInfoBean.setInfoType(4);
            xnZbInfoBean.setMsgInfo(a);
            xnZbInfoBean.setUserName("我");
            HomeVideoPlayActivity2.this.p.add(xnZbInfoBean);
            if (HomeVideoPlayActivity2.this.r) {
                HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                homeVideoPlayActivity2.rvDm.scrollToPosition(homeVideoPlayActivity2.p.size() - 1);
            } else {
                HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(0);
            }
            HomeVideoPlayActivity2.this.F = true;
            HomeVideoPlayActivity2.this.m().removeCallbacks(HomeVideoPlayActivity2.this.D);
            HomeVideoPlayActivity2.this.m().postDelayed(HomeVideoPlayActivity2.this.D, 2000L);
            HomeVideoPlayActivity2.this.O0(a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements ShoppingView.u {
        public k() {
        }

        @Override // com.luxin.yichuang.view.ShoppingView.u
        public void a() {
            HomeVideoPlayActivity2.this.llTopTitle.setVisibility(0);
        }

        @Override // com.luxin.yichuang.view.ShoppingView.u
        public void b(VipProductBean2 vipProductBean2) {
            HomeVideoPlayActivity2.this.N = vipProductBean2;
            HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
            homeVideoPlayActivity2.l();
            glide.g_.a.b.w(homeVideoPlayActivity2).t(vipProductBean2.getIcon()).i(2131232369).Z(2131232369).A0(HomeVideoPlayActivity2.this.ivGoodsImg);
            HomeVideoPlayActivity2.this.tvGoodsTitle.setText(vipProductBean2.getName());
            HomeVideoPlayActivity2.this.tvGoodsRob.setText("￥ " + (vipProductBean2.getPrice() - vipProductBean2.getReduction()));
            HomeVideoPlayActivity2.this.flVipBuy.setVisibility(0);
        }

        @Override // com.luxin.yichuang.view.ShoppingView.u
        public void c() {
            HomeVideoPlayActivity2.this.Q0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.w_.a.i.b.a {
        public l() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            HomeVideoPlayActivity2.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.w_.a.i.b.a {
        public m() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            HomeVideoPlayActivity2.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayout linearLayout = HomeVideoPlayActivity2.this.llZjMsgClose;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(0);
            HomeVideoPlayActivity2.this.llZjMsgOpen.setVisibility(8);
            HomeVideoPlayActivity2.this.tvNewZjMsg.setVisibility(4);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeVideoPlayActivity2.this.F = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FrameLayout frameLayout = HomeVideoPlayActivity2.this.flTopTipInfo;
            if (frameLayout == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements MyVideoView.j {
        public q() {
        }

        @Override // com.luxin.yichuang.view.MyVideoView.j
        public void a() {
            HomeVideoPlayActivity2.this.myVideoView.B();
            HomeVideoPlayActivity2.this.myVideoView.setVisibility(8);
            HomeVideoPlayActivity2.this.ivZbEndImg.setVisibility(0);
            if (HomeVideoPlayActivity2.this.q != null) {
                HomeVideoPlayActivity2.this.q.cancel();
                HomeVideoPlayActivity2.this.q = null;
            }
        }

        @Override // com.luxin.yichuang.view.MyVideoView.j
        public void b(String str) {
            XnZbInfoBean xnZbInfoBean = (XnZbInfoBean) HomeVideoPlayActivity2.this.u.get(str);
            if (xnZbInfoBean != null) {
                glide.w_.a.m.a.b("aaat", "时间：" + str + "匹配到了一条消息:" + xnZbInfoBean.toString());
                HomeVideoPlayActivity2.this.u.remove(str);
                if (xnZbInfoBean.getInfoType() == 0) {
                    return;
                }
                if (xnZbInfoBean.getInfoType() == 7 || xnZbInfoBean.getInfoType() == 8) {
                    HomeVideoPlayActivity2.this.U0(xnZbInfoBean);
                    return;
                }
                HomeVideoPlayActivity2.this.p.add(xnZbInfoBean);
                if (!TextUtils.isEmpty(xnZbInfoBean.getZjReply())) {
                    XnZbInfoBean xnZbInfoBean2 = new XnZbInfoBean();
                    xnZbInfoBean2.setInfoType(5);
                    xnZbInfoBean2.setUserName(HomeVideoPlayActivity2.this.J0());
                    xnZbInfoBean2.setMsgInfo(xnZbInfoBean.getZjReply());
                    HomeVideoPlayActivity2.this.p.add(xnZbInfoBean2);
                    HomeVideoPlayActivity2.this.tvTopTipName.setText("助教问答");
                    HomeVideoPlayActivity2.this.tvTopTipMsg.setText(xnZbInfoBean.getUserName2() + " 问：" + xnZbInfoBean.getMsgInfo());
                    StringBuilder sb = new StringBuilder();
                    sb.append("x 解答：");
                    sb.append(xnZbInfoBean.getZjReply());
                    SpannableString spannableString = new SpannableString(sb.toString());
                    HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                    homeVideoPlayActivity2.l();
                    Drawable drawable = homeVideoPlayActivity2.getResources().getDrawable(R.drawable.icon_xn_zb_zj_tag);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    spannableString.setSpan(new glide.r_.a.q.s(drawable), 0, 1, 33);
                    HomeVideoPlayActivity2.this.tvTopTipMsgZj.setText(spannableString);
                    HomeVideoPlayActivity2.this.tvTopTipMsgZj.setVisibility(0);
                    HomeVideoPlayActivity2.this.flTopTipInfo.setVisibility(0);
                    HomeVideoPlayActivity2.this.m().removeCallbacks(HomeVideoPlayActivity2.this.E);
                    HomeVideoPlayActivity2.this.m().postDelayed(HomeVideoPlayActivity2.this.E, 8000L);
                }
                if (HomeVideoPlayActivity2.this.r) {
                    HomeVideoPlayActivity2 homeVideoPlayActivity22 = HomeVideoPlayActivity2.this;
                    homeVideoPlayActivity22.rvDm.scrollToPosition(homeVideoPlayActivity22.p.size() - 1);
                } else {
                    HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(0);
                }
                if (xnZbInfoBean.isStopLoopDanMu()) {
                    HomeVideoPlayActivity2.this.F = true;
                    HomeVideoPlayActivity2.this.m().removeCallbacks(HomeVideoPlayActivity2.this.D);
                    HomeVideoPlayActivity2.this.m().postDelayed(HomeVideoPlayActivity2.this.D, 2000L);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements MyRecyclerView2.a {
        public r() {
        }

        @Override // com.luxin.yichuang.view.MyRecyclerView2.a
        public void a(boolean z) {
            if (z) {
                HomeVideoPlayActivity2.this.r = false;
            } else {
                if (HomeVideoPlayActivity2.this.rvDm.canScrollVertically(1)) {
                    return;
                }
                HomeVideoPlayActivity2.this.r = true;
                HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends RecyclerView.OnScrollListener {
        public s() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                glide.w_.a.m.a.b("aaat", "静止没有滚动");
                if (HomeVideoPlayActivity2.this.rvDm.canScrollVertically(1)) {
                    glide.w_.a.m.a.b("aaat", "没到最底部");
                    HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(0);
                } else {
                    glide.w_.a.m.a.b("aaat", "到最底部了");
                    HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(8);
                    HomeVideoPlayActivity2.this.r = true;
                }
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements glide.i_.a.a.a.g.b {
        public t() {
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.luxin.yichuang.ui.act.HomeVideoPlayActivity2, android.content.Context, com.six.common.base.BaseActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362884) {
                return;
            }
            String str = "老师正在讲课\n请复制此消息  打开[易创相机APP] \n现在参与学习#YiChuang#" + HomeVideoPlayActivity2.this.i;
            glide.w_.a.b.a.d = str;
            var r2 = HomeVideoPlayActivity2.this;
            r2.l();
            c0.f(r2, str, "com.tencent.mm");
            glide.w_.a.m.c.b(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends CountDownTimer {
        public final /* synthetic */ Random a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(long j, long j2, Random random) {
            super(j, j2);
            this.a = random;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (HomeVideoPlayActivity2.this.tvLookNum == null) {
                return;
            }
            int nextInt = this.a.nextInt(6);
            if (this.a.nextInt(HomeVideoPlayActivity2.this.z) == 0) {
                HomeVideoPlayActivity2.this.x -= nextInt;
            } else {
                HomeVideoPlayActivity2.this.x += nextInt;
            }
            if (HomeVideoPlayActivity2.this.x >= HomeVideoPlayActivity2.this.y) {
                HomeVideoPlayActivity2.this.z = 2;
            }
            HomeVideoPlayActivity2.this.tvLookNum.setText(HomeVideoPlayActivity2.this.x + "人观看");
            if (HomeVideoPlayActivity2.this.F) {
                return;
            }
            XnZbInfoBean xnZbInfoBean = new XnZbInfoBean();
            xnZbInfoBean.setUserName(HomeVideoPlayActivity2.this.J0());
            int nextInt2 = this.a.nextInt(3);
            if (nextInt2 == 0) {
                HomeVideoPlayActivity2.P(HomeVideoPlayActivity2.this);
                HomeVideoPlayActivity2.this.Q = 0;
                HomeVideoPlayActivity2.this.R = 0;
                if (HomeVideoPlayActivity2.this.S == 4) {
                    nextInt2 = 1;
                }
            } else if (nextInt2 == 1) {
                HomeVideoPlayActivity2.this.S = 0;
                HomeVideoPlayActivity2.S(HomeVideoPlayActivity2.this);
                HomeVideoPlayActivity2.this.R = 0;
                if (HomeVideoPlayActivity2.this.Q == 4) {
                    nextInt2 = 2;
                }
            } else {
                HomeVideoPlayActivity2.this.S = 0;
                HomeVideoPlayActivity2.this.Q = 0;
                HomeVideoPlayActivity2.V(HomeVideoPlayActivity2.this);
                if (HomeVideoPlayActivity2.this.R == 4) {
                    nextInt2 = 0;
                }
            }
            if (nextInt2 == 0) {
                if (HomeVideoPlayActivity2.this.H.size() == 0) {
                    HomeVideoPlayActivity2.this.H.addAll(HomeVideoPlayActivity2.this.I);
                }
                if (HomeVideoPlayActivity2.this.H.size() > 0) {
                    int nextInt3 = this.a.nextInt(HomeVideoPlayActivity2.this.H.size());
                    xnZbInfoBean.setInfoType(4);
                    String str = (String) HomeVideoPlayActivity2.this.H.get(nextInt3);
                    xnZbInfoBean.setMsgInfo(str);
                    HomeVideoPlayActivity2.this.H.remove(str);
                }
            } else if (nextInt2 == 1) {
                xnZbInfoBean.setInfoType(2);
            } else {
                xnZbInfoBean.setInfoType(1);
            }
            if (HomeVideoPlayActivity2.this.p.size() > 500) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < 60; i++) {
                    arrayList.add(HomeVideoPlayActivity2.this.p.get(i));
                }
                HomeVideoPlayActivity2.this.p.removeAll(arrayList);
                HomeVideoPlayActivity2.this.J.notifyDataSetChanged();
                glide.w_.a.m.a.b("aaat", "xnZbInfoBeanList.size():" + HomeVideoPlayActivity2.this.p.size());
            }
            HomeVideoPlayActivity2.this.p.add(xnZbInfoBean);
            if (!HomeVideoPlayActivity2.this.r) {
                HomeVideoPlayActivity2.this.ivHaveNewInfo.setVisibility(0);
            } else {
                HomeVideoPlayActivity2 homeVideoPlayActivity2 = HomeVideoPlayActivity2.this;
                homeVideoPlayActivity2.rvDm.scrollToPosition(homeVideoPlayActivity2.p.size() - 1);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a(v vVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public v() {
        }

        public /* synthetic */ v(HomeVideoPlayActivity2 homeVideoPlayActivity2, k kVar) {
            this();
        }

        @JavascriptInterface
        public void setTitleName(String str) {
            glide.w_.a.m.a.b("aaat", "titleName:" + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HomeVideoPlayActivity2.this.m().post(new a(this));
        }
    }

    public static /* synthetic */ int P(HomeVideoPlayActivity2 homeVideoPlayActivity2) {
        int i2 = homeVideoPlayActivity2.S;
        homeVideoPlayActivity2.S = i2 + 1;
        return i2;
    }

    public static void R0(Context context, String str, String str2, int i2, String str3) {
        Intent intent = new Intent(context, (Class<?>) HomeVideoPlayActivity2.class);
        intent.putExtra("title", str);
        intent.putExtra("mp4Url", str2);
        intent.putExtra("id", i2);
        intent.putExtra("txtUrl", str3);
        context.startActivity(intent);
    }

    public static /* synthetic */ int S(HomeVideoPlayActivity2 homeVideoPlayActivity2) {
        int i2 = homeVideoPlayActivity2.Q;
        homeVideoPlayActivity2.Q = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int V(HomeVideoPlayActivity2 homeVideoPlayActivity2) {
        int i2 = homeVideoPlayActivity2.R;
        homeVideoPlayActivity2.R = i2 + 1;
        return i2;
    }

    public final void I0(String str, String str2, int i2) {
        if (i2 == 1) {
            glide.w_.a.m.a.b("aaay", "开始下载氛围弹幕：");
        } else {
            glide.w_.a.m.a.b("aaay", "开始下载时间匹配弹幕：");
        }
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new f(str, i2, str2));
    }

    public String J0() {
        Random random = new Random();
        if (this.w.size() == 0) {
            return "尽管中了巨唐先生在惊讶之余更多的是感慨这么多年的坚持终于有了回报并表示不会把中奖的是告诉孩子希望他能继续努力靠自己拼搏而不是依赖这笔奖金有网友说这是彩票又卖不出去了".charAt(random.nextInt(82)) + "***";
        }
        String str = this.w.get(random.nextInt(this.w.size()));
        int length = str.length();
        if (length <= 2) {
            return str.charAt(0) + "***";
        }
        return str.charAt(0) + "***" + str.charAt(length - 1);
    }

    public String[] K0() {
        String str;
        Random random = new Random();
        if (this.v.size() == 0) {
            return new String[]{"尽管中了巨唐先生在惊讶之余更多的是感慨这么多年的坚持终于有了回报并表示不会把中奖的是告诉孩子希望他能继续努力靠自己拼搏而不是依赖这笔奖金有网友说这是彩票又卖不出去了".charAt(random.nextInt(82)) + "***", "金牌合伙人"};
        }
        XnZbUserBean.UserDTO userDTO = this.v.get(random.nextInt(this.v.size()));
        String name = userDTO.getName();
        int length = name.length();
        if (length > 2) {
            str = name.charAt(0) + "***" + name.charAt(length - 1);
        } else {
            str = name.charAt(0) + "***";
        }
        String str2 = userDTO.getVipType2().intValue() == 2 ? "SVIP永久会员" : "金牌合伙人";
        if (this.v.size() > 0) {
            this.v.remove(userDTO);
        }
        return new String[]{str, str2};
    }

    public final void L0(List<String> list) {
        this.K.clear();
        Iterator<String> it = list.iterator();
        XnZbInfoBean xnZbInfoBean = null;
        while (it.hasNext()) {
            String[] split = it.next().split("#");
            if (split.length >= 2) {
                String str = split[0];
                String str2 = split[1];
                XnZbInfoBean xnZbInfoBean2 = new XnZbInfoBean();
                if (TextUtils.equals("氛围弹幕", str2) || TextUtils.equals("引导弹幕", str2)) {
                    xnZbInfoBean2.setInfoType(4);
                    if (TextUtils.equals("引导弹幕", str2)) {
                        xnZbInfoBean2.setStopLoopDanMu(true);
                    }
                    xnZbInfoBean2.setUserName(J0());
                    if (split.length >= 3) {
                        xnZbInfoBean2.setMsgInfo(split[2]);
                    }
                } else if (TextUtils.equals("助教问答", str2)) {
                    xnZbInfoBean2.setUserName(J0());
                    xnZbInfoBean2.setInfoType(4);
                    xnZbInfoBean2.setStopLoopDanMu(true);
                    if (split.length >= 3) {
                        xnZbInfoBean2.setMsgInfo(split[2]);
                        if (split.length >= 4) {
                            xnZbInfoBean2.setZjReply(split[3]);
                        }
                    }
                } else if (TextUtils.equals("下单弹幕", str2)) {
                    String[] K0 = K0();
                    xnZbInfoBean2.setInfoType(6);
                    xnZbInfoBean2.setStopLoopDanMu(true);
                    if (split.length >= 3) {
                        xnZbInfoBean2.setUserName(K0[0]);
                        xnZbInfoBean2.setVipInfo(split[2].replace("下单", ""));
                    }
                } else if (TextUtils.equals("商品讲解", str2) || TextUtils.equals("商品上车", str2)) {
                    try {
                        xnZbInfoBean2.setInfoType(7);
                        if (TextUtils.equals("商品上车", str2)) {
                            xnZbInfoBean2.setInfoType(8);
                        }
                        if (split.length >= 4) {
                            String[] split2 = split[3].replace("购买人数", "").replace("人", "").split("-");
                            if (split2.length == 2) {
                                xnZbInfoBean2.setMinBuyNum(Integer.parseInt(split2[0]));
                                xnZbInfoBean2.setMaxBuyNum(Integer.parseInt(split2[1]));
                            }
                            glide.w_.a.m.a.b("aaat", "MinBuy:" + xnZbInfoBean2.getMinBuyNum());
                            glide.w_.a.m.a.b("aaat", "MaxBuy:" + xnZbInfoBean2.getMaxBuyNum());
                        }
                        if (split.length >= 3) {
                            xnZbInfoBean2.setPiPeiName(split[2].replace("讲解", "").replace("上车", ""));
                            if (this.myVideoView.getPlayTime() != 0 && glide.w_.a.m.j.k(this.myVideoView.getPlayTime()).compareTo(str) > 0) {
                                if (xnZbInfoBean2.getInfoType() == 8) {
                                    try {
                                        if (!this.K.contains(xnZbInfoBean2.getPiPeiName())) {
                                            this.K.add(xnZbInfoBean2.getPiPeiName());
                                        }
                                        xnZbInfoBean = xnZbInfoBean2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        xnZbInfoBean = xnZbInfoBean2;
                                        e.printStackTrace();
                                        this.u.put(str, xnZbInfoBean2);
                                    }
                                } else if (xnZbInfoBean2.getInfoType() == 7) {
                                    this.L = xnZbInfoBean2;
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                this.u.put(str, xnZbInfoBean2);
            }
        }
        glide.w_.a.m.a.b("aaat", "hsDataHandle");
        if (xnZbInfoBean != null) {
            U0(xnZbInfoBean);
        }
        XnZbInfoBean xnZbInfoBean3 = this.L;
        if (xnZbInfoBean3 != null) {
            U0(xnZbInfoBean3);
        }
    }

    public final void M0(String str) {
        if (TextUtils.isEmpty(this.o)) {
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

    public final void N0() {
        if (!TextUtils.isEmpty(this.n)) {
            M0(this.n);
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("wdtdz_tz_kg_yc");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new h(false));
    }

    public final void O0(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 5) {
            LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
            linkPromotionRequest.setProblem(str);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).c(linkPromotionRequest).f(k()), new g(false, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0088 A[Catch: IOException -> 0x0084, TRY_LEAVE, TryCatch #2 {IOException -> 0x0084, blocks: (B:47:0x0080, B:40:0x0088), top: B:46:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P0(java.lang.String r7, int r8) {
        /*
            r6 = this;
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r0.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
        L15:
            java.lang.String r2 = r7.readLine()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            if (r2 == 0) goto L3f
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            if (r3 != 0) goto L15
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r0.add(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = "aaat"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r4.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r5 = "line:"
            r4.append(r5)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r4.append(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            glide.w_.a.m.a.b(r3, r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            goto L15
        L3f:
            r2 = 1
            if (r8 != r2) goto L4d
            java.util.List<java.lang.String> r8 = r6.I     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r8.clear()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.util.List<java.lang.String> r8 = r6.I     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r8.addAll(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            goto L50
        L4d:
            r6.L0(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
        L50:
            r1.close()     // Catch: java.io.IOException -> L71
            r7.close()     // Catch: java.io.IOException -> L71
            goto L7c
        L57:
            r8 = move-exception
            goto L5d
        L59:
            r8 = move-exception
            goto L61
        L5b:
            r8 = move-exception
            r7 = r0
        L5d:
            r0 = r1
            goto L7e
        L5f:
            r8 = move-exception
            r7 = r0
        L61:
            r0 = r1
            goto L68
        L63:
            r8 = move-exception
            r7 = r0
            goto L7e
        L66:
            r8 = move-exception
            r7 = r0
        L68:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L73
            r0.close()     // Catch: java.io.IOException -> L71
            goto L73
        L71:
            r7 = move-exception
            goto L79
        L73:
            if (r7 == 0) goto L7c
            r7.close()     // Catch: java.io.IOException -> L71
            goto L7c
        L79:
            r7.printStackTrace()
        L7c:
            return
        L7d:
            r8 = move-exception
        L7e:
            if (r0 == 0) goto L86
            r0.close()     // Catch: java.io.IOException -> L84
            goto L86
        L84:
            r7 = move-exception
            goto L8c
        L86:
            if (r7 == 0) goto L8f
            r7.close()     // Catch: java.io.IOException -> L84
            goto L8f
        L8c:
            r7.printStackTrace()
        L8f:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.P0(java.lang.String, int):void");
    }

    public final void Q0() {
        UserBean j2 = glide.w_.a.b.b.j();
        if (!TextUtils.isEmpty(j2.getUpUserId())) {
            this.ivLxLsBtn.setVisibility(0);
        }
        this.ivVipType2.setImageResource(R.drawable.icon_vip_no);
        boolean z = true;
        if (j2.getVipStatus() != 1) {
            if (j2.getVipType2() == 1) {
                this.ivVipType2.setImageResource(R.drawable.icon_vip_th);
            }
            if (j2.getVipType2() == 3) {
                this.ivVipType2.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j2.getVipType2() == 5) {
                this.ivVipType2.setImageResource(R.drawable.icon_vip_tg);
            } else {
                z = false;
            }
            if (j2.getVipType2() == 6) {
                this.ivVipType2.setImageResource(R.drawable.icon_vip_pt);
            }
        } else if (j2.getVipType2() == 4) {
            this.ivVipType2.setImageResource(R.drawable.icon_jp_hur);
        } else if (j2.getVipId() == 138 || j2.getVipId() == 141) {
            this.ivVipType2.setImageResource(R.drawable.icon_vip_yj);
        } else {
            this.ivVipType2.setImageResource(R.drawable.icon_vip_yd);
            if (j2.getVipId() == 1000) {
                this.ivVipType2.setImageResource(R.drawable.icon_ti_yan_vip);
            }
            if (j2.getVipId() == 139 || j2.getVipId() == 142) {
                this.ivVipType2.setImageResource(R.drawable.icon_vip_nd);
            }
        }
        if (z) {
            this.ivKfBtn.setVisibility(0);
        }
        if (z && TextUtils.isEmpty(this.k)) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P2(), new i(false));
        }
    }

    public final synchronized void S0() {
        int i2 = this.U + 1;
        this.U = i2;
        if (i2 >= 2 && !this.T.isEmpty()) {
            Map.Entry<String, Integer> next = this.T.entrySet().iterator().next();
            String key = next.getKey();
            int intValue = next.getValue().intValue();
            if (intValue == 1) {
                I0(this.O, key, 1);
            } else if (intValue == 2) {
                I0(this.P, key, 2);
            }
            this.T.remove(key);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0034 -> B:8:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T0(java.lang.String r4, java.lang.String r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.HomeVideoPlayActivity2.T0(java.lang.String, java.lang.String):void");
    }

    public final void U0(XnZbInfoBean xnZbInfoBean) {
        if (xnZbInfoBean.getInfoType() == 8) {
            this.ivOpenGwc.setVisibility(0);
            if (!this.K.contains(xnZbInfoBean.getPiPeiName())) {
                this.K.add(xnZbInfoBean.getPiPeiName());
            }
            this.shoppingView.setShangJiaList(this.K);
            return;
        }
        if (xnZbInfoBean.getInfoType() == 7) {
            this.shoppingView.setGoodsJiangJieName(xnZbInfoBean.getPiPeiName());
            this.ivOpenGwc.setVisibility(0);
            Random random = new Random();
            int minBuyNum = xnZbInfoBean.getMinBuyNum();
            int maxBuyNum = (xnZbInfoBean.getMaxBuyNum() - minBuyNum) + 1;
            if (maxBuyNum <= 0) {
                maxBuyNum = 2;
            }
            int nextInt = minBuyNum + random.nextInt(maxBuyNum);
            this.tvXdNum.setText(nextInt + "人已下单");
            this.tvXdNum.setVisibility(0);
            if (this.M) {
                return;
            }
            this.M = true;
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.tvXdNum, PropertyValuesHolder.ofFloat("translationY", -600.0f, 0.0f), PropertyValuesHolder.ofFloat("translationX", 300.0f, 0.0f));
            ofPropertyValuesHolder.setInterpolator(new BounceInterpolator());
            ofPropertyValuesHolder.setDuration(800L).start();
            ofPropertyValuesHolder.addListener(new b());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        this.l.put(this.h, Long.valueOf(this.myVideoView.getSavePlayTime()));
        T0(this.m, glide.w_.a.m.f.a(this.l));
        super.finish();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_home_video_play2;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.shoppingView.R(i2, i3, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (this.llTopTitle.getVisibility() != 0) {
            this.llTopTitle.setVisibility(0);
            this.llLxLsView.setVisibility(8);
            this.llZjInfo.setVisibility(8);
            return;
        }
        if (this.myVideoView.getVisibility() == 8) {
            finish();
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0(this.myVideoView.getPlayTimeEnd() <= 300000 ? "学习还没有完成，确认是否退出？" : "老师马上会讲到 你关心的重要内容，确认是否退出？");
        tipPop.i0("继续听课");
        tipPop.j0("退出");
        tipPop.p0(new m());
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_share, R.id.iv_jb, R.id.iv_close_vip_buy, R.id.fl_vip_buy, R.id.iv_kf_btn, R.id.iv_lx_ls_btn, R.id.tv_lx_ls_close, 2131362404, R.id.iv_skip_zj_open, R.id.tv_zj_open_view_close, R.id.fl_zj_msg_skip, R.id.fl_dz, R.id.iv_open_gwc, R.id.tv_send_msg, R.id.iv_have_new_info, R.id.tv_zj_info_close})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_dz /* 2131362178 */:
                XnZbInfoBean xnZbInfoBean = new XnZbInfoBean();
                xnZbInfoBean.setMe(true);
                xnZbInfoBean.setInfoType(2);
                xnZbInfoBean.setUserName("我");
                this.p.add(xnZbInfoBean);
                if (this.r) {
                    this.rvDm.scrollToPosition(this.p.size() - 1);
                    return;
                } else {
                    this.ivHaveNewInfo.setVisibility(0);
                    return;
                }
            case R.id.fl_vip_buy /* 2131362293 */:
                if (this.N != null) {
                    this.shoppingView.setVisibility(0);
                    this.shoppingView.d0(this.N, true);
                    this.llTopTitle.setVisibility(4);
                    return;
                }
                return;
            case R.id.fl_zj_msg_skip /* 2131362305 */:
                if (glide.w_.a.m.e.v(this.B)) {
                    this.tvZjInfoType.setText("播放视频");
                    if (!TextUtils.equals(this.myVideoView2.getVideoPath(), this.B)) {
                        this.myVideoView2.setVideoPath(this.B);
                        this.myVideoView2.B();
                        this.myVideoView2.v();
                    } else if (this.myVideoView2.u()) {
                        this.myVideoView2.A();
                    } else {
                        this.myVideoView2.B();
                        this.myVideoView2.v();
                    }
                    this.myVideoView.setVoiceNum(0.0f);
                    this.myVideoView2.setVisibility(0);
                    this.svZjImgInfo.setVisibility(8);
                    this.llZjInfo.setVisibility(0);
                } else {
                    this.tvZjInfoType.setText("查看图片");
                    if (!TextUtils.equals(this.G, this.B)) {
                        l();
                        glide.g_.a.b.w(this).t(this.B).Z(2131232369).i(2131232369).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.ivZjImgInfo);
                        this.G = this.B;
                    }
                    this.myVideoView2.setVisibility(8);
                    this.svZjImgInfo.setVisibility(0);
                    this.llZjInfo.setVisibility(0);
                }
                this.llTopTitle.setVisibility(4);
                return;
            case 2131362404:
                if (this.llTopTitle.getVisibility() != 0) {
                    this.llTopTitle.setVisibility(0);
                    this.llLxLsView.setVisibility(8);
                    this.llZjInfo.setVisibility(8);
                    return;
                }
                if (this.myVideoView.getVisibility() == 8) {
                    finish();
                    return;
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0(this.myVideoView.getPlayTimeEnd() <= 300000 ? "学习还没有完成，确认是否退出？" : "老师马上会讲到 你关心的重要内容，确认是否退出？");
                tipPop.i0("继续听课");
                tipPop.j0("退出");
                tipPop.p0(new l());
                tipPop.a0();
                return;
            case R.id.iv_close_vip_buy /* 2131362410 */:
                this.flVipBuy.setVisibility(8);
                return;
            case R.id.iv_have_new_info /* 2131362523 */:
                this.r = true;
                this.ivHaveNewInfo.setVisibility(8);
                return;
            case R.id.iv_jb /* 2131362557 */:
                l();
                new JbPop(this).show();
                return;
            case R.id.iv_kf_btn /* 2131362562 */:
                if (TextUtils.isEmpty(this.k)) {
                    return;
                }
                this.shoppingView.setVisibility(0);
                this.shoppingView.e0(this.k, false);
                this.llTopTitle.setVisibility(4);
                return;
            case R.id.iv_lx_ls_btn /* 2131362592 */:
                N0();
                this.llLxLsView.setVisibility(0);
                this.llTopTitle.setVisibility(4);
                return;
            case R.id.iv_open_gwc /* 2131362613 */:
                this.shoppingView.setVisibility(0);
                this.shoppingView.g0();
                this.llTopTitle.setVisibility(4);
                return;
            case R.id.iv_share /* 2131362737 */:
                String str = "老师正在讲课\n请复制此消息  打开[易创相机APP] \n现在参与学习#YiChuang#" + this.i;
                glide.w_.a.b.a.d = str;
                l();
                c0.f(this, str, "com.tencent.mm");
                glide.w_.a.m.c.b(str);
                return;
            case R.id.iv_skip_zj_open /* 2131362751 */:
                this.tvNewZjMsg.setVisibility(4);
                this.llZjMsgOpen.setVisibility(0);
                this.llZjMsgClose.setVisibility(8);
                m().removeCallbacks(this.C);
                m().postDelayed(this.C, 8000L);
                return;
            case R.id.tv_lx_ls_close /* 2131365029 */:
                this.llLxLsView.setVisibility(8);
                this.llTopTitle.setVisibility(0);
                return;
            case R.id.tv_send_msg /* 2131365336 */:
                if (this.t == null) {
                    l();
                    InputMsgDialog inputMsgDialog = new InputMsgDialog(this);
                    this.t = inputMsgDialog;
                    inputMsgDialog.setOnDismissListener(new j());
                }
                if (this.t.isShowing()) {
                    return;
                }
                this.t.show();
                return;
            case R.id.tv_zj_info_close /* 2131365709 */:
                this.llZjInfo.setVisibility(8);
                this.llTopTitle.setVisibility(0);
                this.myVideoView2.y();
                this.myVideoView2.C();
                this.myVideoView.setVoiceNum(1.0f);
                return;
            case R.id.tv_zj_open_view_close /* 2131365713 */:
                this.llZjMsgOpen.setVisibility(8);
                this.llZjMsgClose.setVisibility(0);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.q;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.q = null;
        }
        m().removeCallbacks(this.C);
        m().removeCallbacks(this.D);
        m().removeCallbacks(this.E);
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        Q0();
        this.shoppingView.K();
        this.myVideoView.z();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        super.onStop();
        this.myVideoView.x();
        this.myVideoView2.x();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        Long l2;
        String z = glide.w_.a.m.e.z(this.m);
        if (!TextUtils.isEmpty(z)) {
            this.l.putAll((Map) glide.w_.a.m.f.c().fromJson(z, new c(this).getType()));
            glide.w_.a.m.a.b("aaat", "playInfoMap.size():" + this.l.size());
        }
        this.myVideoView.setLooping(false);
        C("正在加载，请稍后...");
        if (this.l.size() > 0 && (l2 = this.l.get(this.h)) != null) {
            this.myVideoView.setPlayTime(l2.longValue());
            l2.longValue();
        }
        this.myVideoView.setVideoPath(this.h);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("chanpinbaozhuanhuashu");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(j()), new d(false));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).g0().f(k()), new e(false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        getWindow().addFlags(128);
        this.tvTitle.setText(this.g);
        this.ivZbEndImg.setVisibility(8);
        this.ivLxLsBtn.setVisibility(8);
        this.ivKfBtn.setVisibility(8);
        this.llLxLsView.setVisibility(8);
        this.flVipBuy.setVisibility(8);
        this.tvXdNum.setVisibility(8);
        this.ivOpenGwc.setVisibility(8);
        this.shoppingView.setVisibility(8);
        this.ivHaveNewInfo.setVisibility(8);
        this.llZjMsgClose.setVisibility(8);
        this.llZjMsgOpen.setVisibility(8);
        this.llZjInfo.setVisibility(8);
        this.flTopTipInfo.setVisibility(8);
        this.I.add("11");
        this.I.add("111");
        this.I.add("666");
        if (TextUtils.isEmpty(MainActivity.X)) {
            this.ivLogo.setImageResource(R.drawable.icon_app_log);
        } else {
            l();
            glide.g_.a.e i2 = glide.g_.a.b.w(this).i().Z(R.drawable.icon_app_log).i(R.drawable.icon_app_log);
            i2.G0(MainActivity.X);
            i2.A0(this.ivLogo);
        }
        this.shoppingView.setVisibility(8);
        this.shoppingView.setOnGoneCallback(new k());
        this.C = new n();
        this.D = new o();
        this.E = new p();
        this.m = getExternalFilesDir("data_info") + File.separator + "video_play.txt";
        this.myVideoView.w();
        this.myVideoView.setOnPlayTimeCallback(new q());
        this.rvDm.setOnTouchEventCallback(new r());
        this.rvDm.addOnScrollListener(new s());
        MyRecyclerView2 myRecyclerView2 = this.rvDm;
        l();
        myRecyclerView2.setLayoutManager(new LinearLayoutManager(this));
        this.p = new Vector<>();
        XnZbInfoBean xnZbInfoBean = new XnZbInfoBean();
        xnZbInfoBean.setInfoType(0);
        xnZbInfoBean.setMsgInfo("欢迎加入易创相机  轻创业学习！");
        this.p.add(xnZbInfoBean);
        XnZbDmAdapter xnZbDmAdapter = new XnZbDmAdapter(this.p);
        this.J = xnZbDmAdapter;
        xnZbDmAdapter.addChildClickViewIds(new int[]{R.id.iv_wx_share});
        this.J.setOnItemChildClickListener(new t());
        this.rvDm.setAdapter(this.J);
        Random random = new Random();
        this.y = random.nextInt(2000) + 1500;
        glide.w_.a.m.a.b("aaat", "maxLookNum:" + this.y);
        u uVar = new u(86400000L, 1000L, random);
        this.q = uVar;
        uVar.start();
        this.rvRootView.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("title");
        this.h = intent.getStringExtra("mp4Url");
        this.i = intent.getIntExtra("id", 0);
        this.j = intent.getStringExtra("txtUrl");
        glide.w_.a.m.a.b("aatt", "mp4Url：" + this.h);
        glide.w_.a.m.a.b("aatt", "txtUrl：" + this.j);
    }
}
