package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.bytedance.android.openlive.broadcast.DouyinBroadcastApi;
import com.bytedance.android.openlive.broadcast.api.AccountAuthCallback;
import com.bytedance.android.openlive.broadcast.api.model.AccountInfoResp;
import com.bytedance.android.openlive.broadcast.api.model.BaseResponse;
import com.bytedance.android.openlive.broadcast.api.model.CamType;
import com.bytedance.android.openlive.broadcast.api.model.EndLiveResp;
import com.bytedance.android.openlive.broadcast.api.model.LiveAngle;
import com.bytedance.android.openlive.broadcast.api.model.StartLiveResp;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ZbPlatformAdapter;
import com.luxin.yichuang.bean.DyZbBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.PushConfigBean2;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.view.VideoPlayView;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OpenZbPop extends BasePopupWindow {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;

    @BindView(R.id.fl_lp_skip_video_help)
    public FrameLayout FlLpSkipVideoHelp;
    public String G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public t S;
    public String T;
    public String U;

    @BindView(R.id.fl_add_dn_help_video)
    public FrameLayout flAddDnHelpVideo;

    @BindView(R.id.fl_dn_help)
    public FrameLayout flDnHelp;

    @BindView(R.id.iv_dy_tl_login_head)
    public ImageView ivDyTlLoginHead;

    @BindView(R.id.iv_lp_help_dy)
    public ImageView ivLpHelpDy;

    @BindView(R.id.iv_lp_help_ks)
    public ImageView ivLpHelpKs;

    @BindView(R.id.iv_lp_help_qt)
    public ImageView ivLpHelpQt;

    @BindView(R.id.iv_lp_help_sph)
    public ImageView ivLpHelpSph;

    @BindView(R.id.iv_lp_help_tb)
    public ImageView ivLpHelpTb;

    @BindView(R.id.iv_lp_help_xhs)
    public ImageView ivLpHelpXhs;
    public final DyZbBean k;
    public ZbPlatformAdapter l;

    @BindView(R.id.ll_dy_tl)
    public LinearLayout llDyTl;

    @BindView(R.id.ll_lp_help)
    public LinearLayout llLpHelp;

    @BindView(R.id.ll_other_more)
    public LinearLayout llOtherMore;
    public int m;
    public String n;
    public String o;
    public String p;
    public int q;
    public int r;

    @BindView(R.id.rv_sel_platform_tab)
    public RecyclerView rvSelPlatformTab;
    public boolean s;

    @BindView(R.id.switch_dy_zb_mic)
    public Switch switchDyZbMic;

    @BindView(R.id.switch_other_zb_mic)
    public Switch switchOtherZbMic;
    public String t;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_dy_tl_login_name)
    public TextView tvDyTlLoginName;

    @BindView(R.id.tv_dy_tl_login_tip)
    public TextView tvDyTlLoginTip;

    @BindView(R.id.tv_dy_zb_dip_hd)
    public TextView tvDyZbDipHd;

    @BindView(R.id.tv_dy_zb_dip_hhd)
    public TextView tvDyZbDipHhd;

    @BindView(R.id.tv_dy_zb_dip_sd)
    public TextView tvDyZbDipSd;

    @BindView(R.id.tv_dy_zb_fps_24)
    public TextView tvDyZbFps24;

    @BindView(R.id.tv_dy_zb_fps_30)
    public TextView tvDyZbFps30;

    @BindView(R.id.tv_dy_zb_fps_60)
    public TextView tvDyZbFps60;

    @BindView(R.id.tv_dy_zb_start)
    public TextView tvDyZbStart;

    @BindView(R.id.tv_other_tl_address)
    public TextView tvOtherTlAddress;

    @BindView(R.id.tv_other_tl_key)
    public TextView tvOtherTlKey;

    @BindView(R.id.tv_other_zb_dip_hd)
    public TextView tvOtherZbDipHd;

    @BindView(R.id.tv_other_zb_dip_hhd)
    public TextView tvOtherZbDipHhd;

    @BindView(R.id.tv_other_zb_dip_sd)
    public TextView tvOtherZbDipSd;

    @BindView(R.id.tv_other_zb_fps_24)
    public TextView tvOtherZbFps24;

    @BindView(R.id.tv_other_zb_fps_30)
    public TextView tvOtherZbFps30;

    @BindView(R.id.tv_other_zb_fps_60)
    public TextView tvOtherZbFps60;

    @BindView(R.id.tv_other_zb_start)
    public TextView tvOtherZbStart;

    @BindView(R.id.tv_skip_dy_login)
    public TextView tvSkipDyLogin;

    @BindView(R.id.tv_skip_dy_login_end)
    public TextView tvSkipDyLoginEnd;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Thread {

        /* renamed from: com.luxin.yichuang.pop.OpenZbPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0004a implements AccountAuthCallback {

            /* renamed from: com.luxin.yichuang.pop.OpenZbPop$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0005a extends Thread {
                public C0005a() {
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    AccountInfoResp accountInfo = DouyinBroadcastApi.getAccountInfo();
                    if (accountInfo != null && ((BaseResponse) accountInfo).statusCode == 0) {
                        glide.w_.a.m.a.b("aaat", "获取头像昵称成功: " + accountInfo.nickName + accountInfo.avatarThumb);
                        OpenZbPop.this.k.setDyName(accountInfo.nickName);
                        OpenZbPop.this.k.setDyHead(accountInfo.avatarThumb);
                        glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
                        glide.w_.a.m.b.f("授权成功~");
                        OpenZbPop.this.C1();
                        return;
                    }
                    glide.w_.a.m.b.f("授权失败~");
                    if (accountInfo == null) {
                        glide.w_.a.m.a.b("aaat", "获取头像昵称失败_请求失败: ");
                        return;
                    }
                    if (((BaseResponse) accountInfo).statusCode == 4019002) {
                        glide.w_.a.m.a.b("aaat", "获取头像昵称失败_当前为未授权状态，调用 DouyinBroadcastApi.login 进行授权: ");
                        return;
                    }
                    glide.w_.a.m.a.b("aaat", "获取头像昵称失败_accountInfo.getStatusCode():: " + ((BaseResponse) accountInfo).statusCode + ",accountInfo.getPrompts():" + ((BaseResponse) accountInfo).prompts);
                }
            }

            public C0004a() {
            }

            public void onFailed(int i, String str) {
                glide.w_.a.m.a.b("aaat", "授权失败：" + i + " " + str);
            }

            public void onSuccess() {
                glide.w_.a.m.a.b("aaat", "授权成功");
                new C0005a().start();
            }
        }

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            DouyinBroadcastApi.login(OpenZbPop.this.i(), new C0004a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                DouyinBroadcastApi.quitLogin();
                OpenZbPop.this.k.setDyHead("");
                OpenZbPop.this.k.setDyName("");
                OpenZbPop.this.k.setTlUrl("");
                OpenZbPop.this.k.setTlRoomId("");
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
                OpenZbPop.this.C1();
            }
        }

        public b() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            new a().start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {

            /* renamed from: com.luxin.yichuang.pop.OpenZbPop$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0006a implements Runnable {
                public RunnableC0006a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    OpenZbPop.this.S.b();
                }
            }

            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EndLiveResp turnOffBroadcast = DouyinBroadcastApi.turnOffBroadcast(OpenZbPop.this.u);
                if (turnOffBroadcast != null && ((BaseResponse) turnOffBroadcast).statusCode == 0) {
                    glide.w_.a.m.a.b("aaat", "关闭直播成功");
                    OpenZbPop openZbPop = OpenZbPop.this;
                    openZbPop.F1(openZbPop.u, "");
                    glide.w_.a.m.i.m("DY_TL_ROOM_ID", "");
                    OpenZbPop.this.tvDyZbStart.post(new RunnableC0006a());
                    return;
                }
                if (turnOffBroadcast == null) {
                    OpenZbPop openZbPop2 = OpenZbPop.this;
                    openZbPop2.F1(openZbPop2.u, "关播异常_下播的提示liveResp类为空");
                    return;
                }
                String str = "关播异常_错误码:" + ((BaseResponse) turnOffBroadcast).statusCode + "，错误信息:" + ((BaseResponse) turnOffBroadcast).prompts;
                OpenZbPop openZbPop3 = OpenZbPop.this;
                openZbPop3.F1(openZbPop3.u, str);
                glide.w_.a.m.a.b("aaay", "关播异常_错误码:" + ((BaseResponse) turnOffBroadcast).statusCode);
                glide.w_.a.m.a.b("aaay", "关播异常_错误信息:" + ((BaseResponse) turnOffBroadcast).prompts);
            }
        }

        public c() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            new a().start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {

            /* renamed from: com.luxin.yichuang.pop.OpenZbPop$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0007a implements Runnable {
                public final /* synthetic */ StartLiveResp a;

                public RunnableC0007a(StartLiveResp startLiveResp) {
                    this.a = startLiveResp;
                }

                @Override // java.lang.Runnable
                public void run() {
                    OpenZbPop.this.t = this.a.rtmpPushUrl;
                    OpenZbPop.this.u = this.a.openRoomId;
                    glide.w_.a.m.i.m("DY_TL_ROOM_ID", OpenZbPop.this.u);
                    OpenZbPop openZbPop = OpenZbPop.this;
                    openZbPop.B1(openZbPop.u, OpenZbPop.this.k.getDyName(), "");
                    glide.w_.a.m.a.b("aaat", "开播正常_推流地址：" + OpenZbPop.this.t);
                    glide.w_.a.m.a.b("aaat", "开播正常_房间号：" + OpenZbPop.this.u);
                    OpenZbPop.this.k.setTlUrl(OpenZbPop.this.t);
                    OpenZbPop.this.k.setTlRoomId(OpenZbPop.this.u);
                    glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
                    PushConfigBean2 pushConfigBean2 = new PushConfigBean2();
                    pushConfigBean2.pushUrl = OpenZbPop.this.t;
                    pushConfigBean2.fps = OpenZbPop.this.r;
                    pushConfigBean2.dpi = OpenZbPop.this.q;
                    if (OpenZbPop.this.s) {
                        pushConfigBean2.micVolume = 100;
                    } else {
                        pushConfigBean2.micVolume = 0;
                    }
                    OpenZbPop openZbPop2 = OpenZbPop.this;
                    openZbPop2.T = openZbPop2.o;
                    OpenZbPop.this.S.a(pushConfigBean2);
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements Runnable {
                public final /* synthetic */ StartLiveResp a;

                public b(StartLiveResp startLiveResp) {
                    this.a = startLiveResp;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    StartLiveResp startLiveResp = this.a;
                    if (startLiveResp == null) {
                        str = "抖音获取推流地址失败";
                    } else if (((BaseResponse) startLiveResp).statusCode == 4019002) {
                        str = "抖音获取推流地址失败，当前为未授权状态";
                    } else {
                        str = "抖音获取推流地址失败\n错误码:" + ((BaseResponse) this.a).statusCode + "\n错误信息:" + ((BaseResponse) this.a).prompts;
                    }
                    OpenZbPop openZbPop = OpenZbPop.this;
                    openZbPop.B1("", openZbPop.k.getDyName(), str);
                    TipPop tipPop = new TipPop(OpenZbPop.this.i());
                    tipPop.l0(str);
                    tipPop.a0();
                }
            }

            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                StartLiveResp startBroadcast = DouyinBroadcastApi.startBroadcast(LiveAngle.STANDARD, CamType.APP);
                if (startBroadcast == null || TextUtils.isEmpty(startBroadcast.rtmpPushUrl)) {
                    OpenZbPop.this.tvSkipDyLogin.post(new b(startBroadcast));
                } else {
                    OpenZbPop.this.tvSkipDyLogin.post(new RunnableC0007a(startBroadcast));
                }
            }
        }

        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            new a().start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public e(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("内容不能为空");
                return;
            }
            this.a.dismiss();
            String str = OpenZbPop.this.o;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 666656:
                    if (str.equals("其他")) {
                        c = 0;
                        break;
                    }
                    break;
                case 786368:
                    if (str.equals("快手")) {
                        c = 1;
                        break;
                    }
                    break;
                case 23672915:
                    if (str.equals("小红书")) {
                        c = 2;
                        break;
                    }
                    break;
                case 35126732:
                    if (str.equals("视频号")) {
                        c = 3;
                        break;
                    }
                    break;
                case 861231038:
                    if (str.equals("淘宝直播")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    OpenZbPop.this.D = a;
                    break;
                case 1:
                    OpenZbPop.this.v = a;
                    break;
                case 2:
                    OpenZbPop.this.z = a;
                    break;
                case 3:
                    OpenZbPop.this.x = a;
                    break;
                case 4:
                    OpenZbPop.this.B = a;
                    break;
            }
            OpenZbPop.this.tvOtherTlAddress.setText(a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public f(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("内容不能为空");
                return;
            }
            this.a.dismiss();
            String str = OpenZbPop.this.o;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 666656:
                    if (str.equals("其他")) {
                        c = 0;
                        break;
                    }
                    break;
                case 786368:
                    if (str.equals("快手")) {
                        c = 1;
                        break;
                    }
                    break;
                case 23672915:
                    if (str.equals("小红书")) {
                        c = 2;
                        break;
                    }
                    break;
                case 35126732:
                    if (str.equals("视频号")) {
                        c = 3;
                        break;
                    }
                    break;
                case 861231038:
                    if (str.equals("淘宝直播")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    OpenZbPop.this.E = a;
                    break;
                case 1:
                    OpenZbPop.this.w = a;
                    break;
                case 2:
                    OpenZbPop.this.A = a;
                    break;
                case 3:
                    OpenZbPop.this.y = a;
                    break;
                case 4:
                    OpenZbPop.this.C = a;
                    break;
            }
            OpenZbPop.this.tvOtherTlKey.setText(a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public g() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            OpenZbPop.this.S.b();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.w_.a.i.b.a {
        public final /* synthetic */ PushConfigBean2 a;

        public h(PushConfigBean2 pushConfigBean2) {
            this.a = pushConfigBean2;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PushConfigBean2 pushConfigBean2 = this.a;
            pushConfigBean2.pushUrl = pushConfigBean2.pushUrl.replaceAll("\r|\n", "");
            PushConfigBean2 pushConfigBean22 = this.a;
            pushConfigBean22.pushUrl = pushConfigBean22.pushUrl.trim();
            OpenZbPop openZbPop = OpenZbPop.this;
            openZbPop.T = openZbPop.o;
            OpenZbPop.this.S.a(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.i_.a.a.a.g.d {
        public i() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x0502, code lost:
        
            if (r7.equals("其他") == false) goto L134;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onItemClick(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter<?, ?> r18, @androidx.annotation.NonNull android.view.View r19, int r20) {
            /*
                Method dump skipped, instructions count: 1594
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.OpenZbPop.i.onItemClick(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements TabLayout.OnTabSelectedListener {
        public final /* synthetic */ String[] a;

        public j(String[] strArr) {
            this.a = strArr;
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void onTabSelected(TabLayout.Tab tab) {
            char c;
            char c2;
            char c3;
            char c4;
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            int position = tab.getPosition();
            OpenZbPop.this.m = position;
            OpenZbPop.this.U = this.a[position];
            OpenZbPop.this.llLpHelp.setVisibility(8);
            OpenZbPop.this.llDyTl.setVisibility(8);
            OpenZbPop.this.llOtherMore.setVisibility(8);
            OpenZbPop.this.flDnHelp.setVisibility(8);
            OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
            String str = OpenZbPop.this.U;
            str.hashCode();
            switch (str.hashCode()) {
                case 750728531:
                    if (str.equals("录屏直播")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 787875986:
                    if (str.equals("推流直播")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 926411049:
                    if (str.equals("电脑开播")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    OpenZbPop.this.ivLpHelpDy.setVisibility(8);
                    OpenZbPop.this.ivLpHelpKs.setVisibility(8);
                    OpenZbPop.this.ivLpHelpSph.setVisibility(8);
                    OpenZbPop.this.ivLpHelpXhs.setVisibility(8);
                    OpenZbPop.this.ivLpHelpTb.setVisibility(8);
                    OpenZbPop.this.ivLpHelpQt.setVisibility(8);
                    OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(8);
                    OpenZbPop.this.llLpHelp.setVisibility(0);
                    String str2 = OpenZbPop.this.n;
                    str2.hashCode();
                    switch (str2.hashCode()) {
                        case 666656:
                            if (str2.equals("其他")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 786368:
                            if (str2.equals("快手")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 821277:
                            if (str2.equals("抖音")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 23672915:
                            if (str2.equals("小红书")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 35126732:
                            if (str2.equals("视频号")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 861231038:
                            if (str2.equals("淘宝直播")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            OpenZbPop.this.ivLpHelpQt.setVisibility(0);
                            break;
                        case 1:
                            OpenZbPop.this.ivLpHelpKs.setVisibility(0);
                            if (!TextUtils.isEmpty(OpenZbPop.this.G)) {
                                OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(0);
                                OpenZbPop openZbPop = OpenZbPop.this;
                                openZbPop.K = openZbPop.G;
                                OpenZbPop.this.L = "快手录屏开播教程";
                                break;
                            }
                            break;
                        case 2:
                            OpenZbPop.this.ivLpHelpDy.setVisibility(0);
                            if (!TextUtils.isEmpty(OpenZbPop.this.F)) {
                                OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(0);
                                OpenZbPop openZbPop2 = OpenZbPop.this;
                                openZbPop2.K = openZbPop2.F;
                                OpenZbPop.this.L = "抖音录屏开播教程";
                            }
                            glide.w_.a.m.a.b("aaat", "ivLpHelpDy.setVisibility(View.VISIBLE)");
                            glide.w_.a.m.a.b("aaat", "skipVideo:" + OpenZbPop.this.K);
                            break;
                        case 3:
                            OpenZbPop.this.ivLpHelpXhs.setVisibility(0);
                            if (!TextUtils.isEmpty(OpenZbPop.this.I)) {
                                OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(0);
                                OpenZbPop openZbPop3 = OpenZbPop.this;
                                openZbPop3.K = openZbPop3.I;
                                OpenZbPop.this.L = "小红书录屏开播教程";
                                break;
                            }
                            break;
                        case 4:
                            OpenZbPop.this.ivLpHelpSph.setVisibility(0);
                            if (!TextUtils.isEmpty(OpenZbPop.this.H)) {
                                OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(0);
                                OpenZbPop openZbPop4 = OpenZbPop.this;
                                openZbPop4.K = openZbPop4.H;
                                OpenZbPop.this.L = "视频号录屏开播教程";
                                break;
                            }
                            break;
                        case 5:
                            OpenZbPop.this.ivLpHelpTb.setVisibility(0);
                            if (!TextUtils.isEmpty(OpenZbPop.this.J)) {
                                OpenZbPop.this.FlLpSkipVideoHelp.setVisibility(0);
                                OpenZbPop openZbPop5 = OpenZbPop.this;
                                openZbPop5.K = openZbPop5.J;
                                OpenZbPop.this.L = "淘宝直播录屏开播教程";
                                break;
                            }
                            break;
                    }
                    OpenZbPop.this.l.b(OpenZbPop.this.n);
                    OpenZbPop.this.l.setList(OpenZbPop.this.z1(false, false));
                    break;
                case 1:
                    if (TextUtils.equals(OpenZbPop.this.o, OpenZbPop.this.T)) {
                        OpenZbPop.this.tvOtherZbStart.setText("结束直播");
                        OpenZbPop.this.tvOtherZbStart.setBackgroundResource(2131232614);
                    } else {
                        OpenZbPop.this.tvOtherZbStart.setText("开始直播");
                        OpenZbPop.this.tvOtherZbStart.setBackgroundResource(2131232576);
                    }
                    String str3 = OpenZbPop.this.o;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case 666656:
                            if (str3.equals("其他")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 786368:
                            if (str3.equals("快手")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 821277:
                            if (str3.equals("抖音")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 23672915:
                            if (str3.equals("小红书")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 35126732:
                            if (str3.equals("视频号")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 861231038:
                            if (str3.equals("淘宝直播")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                            OpenZbPop.this.llOtherMore.setVisibility(0);
                            break;
                        case 2:
                            OpenZbPop.this.llDyTl.setVisibility(0);
                            if (TextUtils.equals(OpenZbPop.this.o, OpenZbPop.this.T)) {
                                OpenZbPop.this.tvDyZbStart.setText("结束直播");
                                OpenZbPop.this.tvDyZbStart.setBackgroundResource(2131232614);
                            } else {
                                OpenZbPop.this.tvDyZbStart.setText("开始直播");
                                OpenZbPop.this.tvDyZbStart.setBackgroundResource(2131232576);
                            }
                            OpenZbPop.this.tvDyZbDipSd.setBackgroundResource(R.drawable.shape_white_r4);
                            OpenZbPop.this.tvDyZbDipHd.setBackgroundResource(R.drawable.shape_white_r4);
                            OpenZbPop.this.tvDyZbDipHhd.setBackgroundResource(R.drawable.shape_white_r4);
                            if (OpenZbPop.this.q == 540) {
                                OpenZbPop.this.tvDyZbDipSd.setBackgroundResource(R.drawable.shape_349efd_r4);
                            } else if (OpenZbPop.this.q == 720) {
                                OpenZbPop.this.tvDyZbDipHd.setBackgroundResource(R.drawable.shape_349efd_r4);
                            } else if (OpenZbPop.this.q == 1080) {
                                OpenZbPop.this.tvDyZbDipHhd.setBackgroundResource(R.drawable.shape_349efd_r4);
                            }
                            OpenZbPop.this.tvDyZbFps24.setBackgroundResource(R.drawable.shape_white_r4);
                            OpenZbPop.this.tvDyZbFps30.setBackgroundResource(R.drawable.shape_white_r4);
                            OpenZbPop.this.tvDyZbFps60.setBackgroundResource(R.drawable.shape_white_r4);
                            if (OpenZbPop.this.r == 15) {
                                OpenZbPop.this.tvDyZbFps24.setBackgroundResource(R.drawable.shape_349efd_r4);
                            } else if (OpenZbPop.this.r == 25) {
                                OpenZbPop.this.tvDyZbFps30.setBackgroundResource(R.drawable.shape_349efd_r4);
                            } else if (OpenZbPop.this.r == 30) {
                                OpenZbPop.this.tvDyZbFps60.setBackgroundResource(R.drawable.shape_349efd_r4);
                            }
                            OpenZbPop openZbPop6 = OpenZbPop.this;
                            openZbPop6.switchDyZbMic.setChecked(openZbPop6.s);
                            break;
                    }
                    OpenZbPop.this.l.b(OpenZbPop.this.o);
                    OpenZbPop.this.l.setList(OpenZbPop.this.z1(true, true));
                    break;
                case 2:
                    OpenZbPop.this.flDnHelp.setVisibility(0);
                    VideoPlayView videoPlayView = new VideoPlayView(OpenZbPop.this.i());
                    OpenZbPop.this.flAddDnHelpVideo.addView(videoPlayView);
                    String str4 = OpenZbPop.this.p;
                    str4.hashCode();
                    switch (str4.hashCode()) {
                        case 666656:
                            if (str4.equals("其他")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 786368:
                            if (str4.equals("快手")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 821277:
                            if (str4.equals("抖音")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 23672915:
                            if (str4.equals("小红书")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 35126732:
                            if (str4.equals("视频号")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 861231038:
                            if (str4.equals("淘宝直播")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                            break;
                        case 1:
                            if (!TextUtils.isEmpty(OpenZbPop.this.N)) {
                                videoPlayView.t(OpenZbPop.this.N);
                                break;
                            } else {
                                OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                                break;
                            }
                        case 2:
                            if (!TextUtils.isEmpty(OpenZbPop.this.M)) {
                                videoPlayView.t(OpenZbPop.this.M);
                                break;
                            } else {
                                OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                                break;
                            }
                        case 3:
                            if (!TextUtils.isEmpty(OpenZbPop.this.P)) {
                                videoPlayView.t(OpenZbPop.this.P);
                                break;
                            } else {
                                OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                                break;
                            }
                        case 4:
                            if (!TextUtils.isEmpty(OpenZbPop.this.O)) {
                                videoPlayView.t(OpenZbPop.this.O);
                                break;
                            } else {
                                OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                                break;
                            }
                        case 5:
                            if (!TextUtils.isEmpty(OpenZbPop.this.Q)) {
                                videoPlayView.t(OpenZbPop.this.Q);
                                break;
                            } else {
                                OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                                break;
                            }
                    }
                    OpenZbPop.this.l.b(OpenZbPop.this.p);
                    OpenZbPop.this.l.setList(OpenZbPop.this.z1(false, false));
                    break;
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(OpenZbPop.this.i(), R.style.TabSel3);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(OpenZbPop.this.i(), R.style.TabSelUn3);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends Thread {
        public k() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            EndLiveResp turnOffBroadcast = DouyinBroadcastApi.turnOffBroadcast(OpenZbPop.this.u);
            if (turnOffBroadcast != null && ((BaseResponse) turnOffBroadcast).statusCode == 0) {
                OpenZbPop openZbPop = OpenZbPop.this;
                openZbPop.F1(openZbPop.u, "");
                glide.w_.a.m.i.m("DY_TL_ROOM_ID", "");
                glide.w_.a.m.a.b("aaat", "关闭直播成功");
                return;
            }
            if (turnOffBroadcast == null) {
                OpenZbPop openZbPop2 = OpenZbPop.this;
                openZbPop2.F1(openZbPop2.u, "关播异常_下播的提示liveResp类为空");
                return;
            }
            String str = "关播异常_错误码:" + ((BaseResponse) turnOffBroadcast).statusCode + "，错误信息:" + ((BaseResponse) turnOffBroadcast).prompts;
            OpenZbPop openZbPop3 = OpenZbPop.this;
            openZbPop3.F1(openZbPop3.u, str);
            glide.w_.a.m.a.b("aaay", "关播异常_错误码:" + ((BaseResponse) turnOffBroadcast).statusCode);
            glide.w_.a.m.a.b("aaay", "关播异常_错误信息:" + ((BaseResponse) turnOffBroadcast).prompts);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<Object>> {
        public l(OpenZbPop openZbPop) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<Object>> {
        public m(OpenZbPop openZbPop) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements CompoundButton.OnCheckedChangeListener {
        public n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                OpenZbPop.this.s = z;
                OpenZbPop.this.k.setOpenMic(OpenZbPop.this.s);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements CompoundButton.OnCheckedChangeListener {
        public o() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                OpenZbPop.this.s = z;
                OpenZbPop.this.k.setOpenMic(OpenZbPop.this.s);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public p(OpenZbPop openZbPop) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "抖音推流是否开启：" + value123);
            glide.r_.a.n.d.u = TextUtils.equals("1", value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlayView videoPlayView = new VideoPlayView(OpenZbPop.this.i());
            OpenZbPop.this.flAddDnHelpVideo.addView(videoPlayView);
            String str = OpenZbPop.this.p;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 666656:
                    if (str.equals("其他")) {
                        c = 0;
                        break;
                    }
                    break;
                case 786368:
                    if (str.equals("快手")) {
                        c = 1;
                        break;
                    }
                    break;
                case 821277:
                    if (str.equals("抖音")) {
                        c = 2;
                        break;
                    }
                    break;
                case 23672915:
                    if (str.equals("小红书")) {
                        c = 3;
                        break;
                    }
                    break;
                case 35126732:
                    if (str.equals("视频号")) {
                        c = 4;
                        break;
                    }
                    break;
                case 861231038:
                    if (str.equals("淘宝直播")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                    return;
                case 1:
                    if (TextUtils.isEmpty(OpenZbPop.this.N)) {
                        OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                        return;
                    } else {
                        videoPlayView.t(OpenZbPop.this.N);
                        return;
                    }
                case 2:
                    if (TextUtils.isEmpty(OpenZbPop.this.M)) {
                        OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                        return;
                    } else {
                        videoPlayView.t(OpenZbPop.this.M);
                        return;
                    }
                case 3:
                    if (TextUtils.isEmpty(OpenZbPop.this.P)) {
                        OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                        return;
                    } else {
                        videoPlayView.t(OpenZbPop.this.P);
                        return;
                    }
                case 4:
                    if (TextUtils.isEmpty(OpenZbPop.this.O)) {
                        OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                        return;
                    } else {
                        videoPlayView.t(OpenZbPop.this.O);
                        return;
                    }
                case 5:
                    if (TextUtils.isEmpty(OpenZbPop.this.Q)) {
                        OpenZbPop.this.flAddDnHelpVideo.removeAllViews();
                        return;
                    } else {
                        videoPlayView.t(OpenZbPop.this.Q);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean isBroadcastInited = DouyinBroadcastApi.isBroadcastInited();
            glide.w_.a.m.a.b("aaat", "isBroadcastInited:" + isBroadcastInited);
            if (isBroadcastInited) {
                glide.w_.a.m.a.b("aaat", "DouyinBroadcastApi.isAuthorized():" + DouyinBroadcastApi.isAuthorized());
                if (!DouyinBroadcastApi.isAuthorized()) {
                    OpenZbPop.this.k.setDyHead("");
                    OpenZbPop.this.k.setDyName("");
                    glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(OpenZbPop.this.k));
                    OpenZbPop.this.tvDyTlLoginName.setText("抖音授权");
                    OpenZbPop.this.ivDyTlLoginHead.setImageResource(R.drawable.icon_zb_dy);
                    OpenZbPop.this.tvSkipDyLogin.setVisibility(0);
                    OpenZbPop.this.tvSkipDyLoginEnd.setVisibility(8);
                    return;
                }
                if (TextUtils.isEmpty(OpenZbPop.this.k.getDyHead()) || TextUtils.isEmpty(OpenZbPop.this.k.getDyName())) {
                    OpenZbPop.this.tvSkipDyLogin.setVisibility(0);
                    OpenZbPop.this.tvSkipDyLoginEnd.setVisibility(8);
                    return;
                }
                OpenZbPop openZbPop = OpenZbPop.this;
                openZbPop.tvDyTlLoginName.setText(openZbPop.k.getDyName());
                glide.g_.a.b.t(OpenZbPop.this.i()).t(OpenZbPop.this.k.getDyHead()).A0(OpenZbPop.this.ivDyTlLoginHead);
                OpenZbPop openZbPop2 = OpenZbPop.this;
                openZbPop2.t = openZbPop2.k.getTlUrl();
                OpenZbPop openZbPop3 = OpenZbPop.this;
                openZbPop3.u = openZbPop3.k.getTlRoomId();
                OpenZbPop.this.tvSkipDyLogin.setVisibility(8);
                OpenZbPop.this.tvSkipDyLoginEnd.setVisibility(0);
                OpenZbPop.this.tvDyTlLoginTip.setText("当前抖音已实名认证");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public s() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            glide.g_.a.n.e Y = new glide.g_.a.n.e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
            try {
                for (PtVipBean ptVipBean : baseObjectResponse.getData()) {
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_douyin_pic")) {
                        glide.g_.a.b.t(OpenZbPop.this.i()).t(ptVipBean.getValue123()).q0(Y).A0(OpenZbPop.this.ivLpHelpDy);
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_douyin_video")) {
                        OpenZbPop.this.F = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_kuaishou_pic")) {
                        glide.g_.a.b.t(OpenZbPop.this.i()).t(ptVipBean.getValue123()).q0(Y).A0(OpenZbPop.this.ivLpHelpKs);
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_kuaishou_video")) {
                        OpenZbPop.this.G = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_shipinhao_pic")) {
                        glide.g_.a.b.t(OpenZbPop.this.i()).t(ptVipBean.getValue123()).q0(Y).A0(OpenZbPop.this.ivLpHelpSph);
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_shipinhao_video")) {
                        OpenZbPop.this.H = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_xiaohongshu_pic")) {
                        glide.g_.a.b.t(OpenZbPop.this.i()).t(ptVipBean.getValue123()).q0(Y).A0(OpenZbPop.this.ivLpHelpXhs);
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_xiaohongshu_video")) {
                        OpenZbPop.this.I = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_taobao_pic")) {
                        glide.g_.a.b.t(OpenZbPop.this.i()).t(ptVipBean.getValue123()).q0(Y).A0(OpenZbPop.this.ivLpHelpTb);
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_taobao_video")) {
                        OpenZbPop.this.J = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_douyin_toupin")) {
                        OpenZbPop.this.M = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_kuaishou_toupin")) {
                        OpenZbPop.this.N = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_shipinhao_toupin")) {
                        OpenZbPop.this.O = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_xiaohongshu_toupin")) {
                        OpenZbPop.this.P = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals(ptVipBean.getKey123(), "tuiliu_taobao_toupin")) {
                        OpenZbPop.this.Q = ptVipBean.getValue123();
                    }
                }
                OpenZbPop.this.A1();
                OpenZbPop.this.R = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface t {
        void a(PushConfigBean2 pushConfigBean2);

        void b();
    }

    public OpenZbPop(Context context) {
        super(context);
        this.m = 1;
        this.n = "快手";
        this.o = "快手";
        this.p = "抖音";
        this.q = 720;
        this.r = 25;
        this.s = true;
        this.t = "";
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(true);
        if (!glide.r_.a.n.d.u) {
            this.o = "快手";
        }
        this.ivLpHelpDy.setVisibility(8);
        this.ivLpHelpKs.setVisibility(8);
        this.ivLpHelpSph.setVisibility(8);
        this.ivLpHelpXhs.setVisibility(8);
        this.ivLpHelpTb.setVisibility(8);
        this.ivLpHelpQt.setVisibility(8);
        this.llLpHelp.setVisibility(0);
        this.llDyTl.setVisibility(8);
        this.llOtherMore.setVisibility(8);
        this.flDnHelp.setVisibility(8);
        this.llLpHelp.setClipToOutline(true);
        this.switchDyZbMic.setOnCheckedChangeListener(new n());
        this.switchOtherZbMic.setOnCheckedChangeListener(new o());
        String h2 = glide.w_.a.m.i.h("dy_zb_bean");
        if (TextUtils.isEmpty(h2)) {
            this.k = new DyZbBean();
        } else {
            this.k = (DyZbBean) glide.w_.a.m.f.c().fromJson(h2, DyZbBean.class);
        }
        this.r = this.k.getZbFps();
        this.q = this.k.getZbDip();
        this.s = this.k.isOpenMic();
    }

    public final void A1() {
        this.rvSelPlatformTab.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        ZbPlatformAdapter zbPlatformAdapter = new ZbPlatformAdapter(z1(false, false));
        this.l = zbPlatformAdapter;
        zbPlatformAdapter.b(this.n);
        this.l.setOnItemClickListener(new i());
        this.rvSelPlatformTab.setAdapter(this.l);
        String[] strArr = {"推流直播", "录屏直播", "电脑开播"};
        for (int i2 = 0; i2 < 3; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setText(strArr[i2]);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new j(strArr));
        this.tabLayout.getTabAt(1).select();
        this.tabLayout.getTabAt(0).select();
    }

    public final void B1(String str, String str2, String str3) {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setRoomId(str);
        tgScRequest.setName(str2);
        tgScRequest.setContent(str3);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).L1(tgScRequest), new m(this));
    }

    public final void C1() {
        this.tvDyTlLoginName.post(new r());
    }

    public void D1(t tVar) {
        this.S = tVar;
    }

    public void E1(boolean z) {
        if (!z) {
            if (TextUtils.equals(this.o, "抖音")) {
                new k().start();
            }
            this.T = "";
            this.tvDyZbStart.setText("开始直播");
            this.tvDyZbStart.setBackgroundResource(2131232576);
            this.tvOtherZbStart.setText("开始直播");
            this.tvOtherZbStart.setBackgroundResource(2131232576);
            return;
        }
        if (TextUtils.equals(this.o, "抖音")) {
            if (!TextUtils.equals(this.o, this.T)) {
                this.tvDyZbStart.setText("开始直播");
                this.tvDyZbStart.setBackgroundResource(2131232576);
                return;
            } else {
                glide.w_.a.m.b.f("已开始推流直播");
                f();
                this.tvDyZbStart.setText("结束直播");
                this.tvDyZbStart.setBackgroundResource(2131232614);
                return;
            }
        }
        if (!TextUtils.equals(this.o, this.T)) {
            this.tvOtherZbStart.setText("开始直播");
            this.tvOtherZbStart.setBackgroundResource(2131232576);
        } else {
            glide.w_.a.m.b.f("已开始推流直播");
            f();
            this.tvOtherZbStart.setText("结束直播");
            this.tvOtherZbStart.setBackgroundResource(2131232614);
        }
    }

    public final void F1(String str, String str2) {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setType(1);
        tgScRequest.setRoomId(str);
        tgScRequest.setRemark(str2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B(tgScRequest), new l(this));
    }

    public void a0() {
        super.a0();
        if (!this.R) {
            y1();
        }
        if (!glide.r_.a.n.d.u) {
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("douyin_tuiliu");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new p(this));
        }
        C1();
        if (this.m == 2) {
            this.flAddDnHelpVideo.postDelayed(new q(), 200L);
        }
    }

    public View b() {
        View e2 = e(R.layout.pop_open_zb);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
        this.flAddDnHelpVideo.removeAllViews();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @OnClick({R.id.tv_fold, R.id.fl_lp_skip_video_help, R.id.tv_skip_dy_login, R.id.tv_skip_dy_login_end, R.id.tv_dy_zb_dip_help, R.id.tv_dy_zb_dip_sd, R.id.tv_dy_zb_dip_hd, R.id.tv_dy_zb_dip_hhd, R.id.tv_dy_zb_fps_help, R.id.tv_dy_zb_fps_24, R.id.tv_dy_zb_fps_30, R.id.tv_dy_zb_fps_60, R.id.tv_dy_zb_start, R.id.tv_other_tl_address, R.id.tv_paste_other_tl_address, R.id.tv_other_tl_key, R.id.tv_paste_other_tl_key, R.id.tv_other_zb_dip_help, R.id.tv_other_zb_dip_sd, R.id.tv_other_zb_dip_hd, R.id.tv_other_zb_dip_hhd, R.id.tv_other_zb_fps_help, R.id.tv_other_zb_fps_24, R.id.tv_other_zb_fps_30, R.id.tv_other_zb_fps_60, R.id.tv_other_zb_start})
    public void onClick(View view) {
        char c2;
        char c3;
        char c4;
        switch (view.getId()) {
            case R.id.fl_lp_skip_video_help /* 2131362209 */:
                if (TextUtils.isEmpty(this.K)) {
                    return;
                }
                HelpPlayActivity.a0(i(), this.K, this.L);
                return;
            case R.id.tv_dy_zb_dip_hd /* 2131364750 */:
                this.q = 720;
                this.tvDyZbDipSd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbDipHd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvDyZbDipHhd.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_dip_hhd /* 2131364752 */:
                this.q = 1080;
                this.tvDyZbDipSd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbDipHd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbDipHhd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_dip_sd /* 2131364753 */:
                this.q = 540;
                this.tvDyZbDipSd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvDyZbDipHd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbDipHhd.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_fps_24 /* 2131364754 */:
                this.r = 15;
                this.tvDyZbFps24.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvDyZbFps30.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbFps60.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_fps_30 /* 2131364755 */:
                this.r = 25;
                this.tvDyZbFps24.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbFps30.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvDyZbFps60.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                glide.w_.a.m.a.b("aaat", "GsonUtil.GsonString(dyZbBean):" + glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_fps_60 /* 2131364756 */:
                this.r = 30;
                this.tvDyZbFps24.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbFps30.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvDyZbFps60.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_dy_zb_start /* 2131364758 */:
                if (this.S != null) {
                    if (TextUtils.equals(this.T, this.o)) {
                        TipPop tipPop = new TipPop(i());
                        tipPop.l0("是否退出当前平台的推流直播");
                        tipPop.i0("退出");
                        tipPop.p0(new c());
                        tipPop.a0();
                        return;
                    }
                    if (!TextUtils.isEmpty(this.T)) {
                        glide.w_.a.m.b.f("当前" + this.T + "正在直播，请先退出");
                        return;
                    }
                    if (TextUtils.isEmpty(this.k.getDyName())) {
                        glide.w_.a.m.b.f("抖音号未授权，请先点击去授权");
                        return;
                    }
                    SpannableString spannableString = new SpannableString("直播内容 严禁包含涉政、涉教、涉黄赌毒、涉迷信等违反法律的内容，请勿利用本工具进行无人直播、录播等违反直播平台的内容，一经发现进行账号封禁处理。");
                    spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099829)), 5, 59, 17);
                    StartZbTipPop startZbTipPop = new StartZbTipPop(i());
                    startZbTipPop.f0(spannableString);
                    startZbTipPop.e0(new d());
                    startZbTipPop.a0();
                    return;
                }
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_other_tl_address /* 2131365108 */:
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                inputMarqueeDialog.h(new e(inputMarqueeDialog));
                inputMarqueeDialog.show();
                String charSequence = this.tvOtherTlAddress.getText().toString();
                if (!TextUtils.isEmpty(charSequence)) {
                    inputMarqueeDialog.m(charSequence);
                }
                inputMarqueeDialog.n("输入推流地址");
                inputMarqueeDialog.s("输入推流地址");
                return;
            case R.id.tv_other_tl_key /* 2131365109 */:
                InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(i());
                inputMarqueeDialog2.h(new f(inputMarqueeDialog2));
                inputMarqueeDialog2.show();
                String charSequence2 = this.tvOtherTlKey.getText().toString();
                if (!TextUtils.isEmpty(charSequence2)) {
                    inputMarqueeDialog2.m(charSequence2);
                }
                inputMarqueeDialog2.n("输入推流密钥");
                inputMarqueeDialog2.s("输入推流密钥");
                return;
            case R.id.tv_other_zb_dip_hd /* 2131365110 */:
                this.q = 720;
                this.tvOtherZbDipSd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbDipHd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvOtherZbDipHhd.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_dip_hhd /* 2131365112 */:
                this.q = 1080;
                this.tvOtherZbDipSd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbDipHd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbDipHhd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_dip_sd /* 2131365113 */:
                this.q = 540;
                this.tvOtherZbDipSd.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvOtherZbDipHd.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbDipHhd.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbDip(this.q);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_fps_24 /* 2131365114 */:
                this.r = 15;
                this.tvOtherZbFps24.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvOtherZbFps30.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbFps60.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_fps_30 /* 2131365115 */:
                this.r = 25;
                this.tvOtherZbFps24.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbFps30.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.tvOtherZbFps60.setBackgroundResource(R.drawable.shape_white_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_fps_60 /* 2131365116 */:
                this.r = 30;
                this.tvOtherZbFps24.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbFps30.setBackgroundResource(R.drawable.shape_white_r4);
                this.tvOtherZbFps60.setBackgroundResource(R.drawable.shape_349efd_r4);
                this.k.setZbFps(this.r);
                glide.w_.a.m.i.m("dy_zb_bean", glide.w_.a.m.f.a(this.k));
                return;
            case R.id.tv_other_zb_start /* 2131365118 */:
                if (this.S != null) {
                    if (TextUtils.equals(this.T, this.o)) {
                        TipPop tipPop2 = new TipPop(i());
                        tipPop2.l0("是否退出当前平台的推流直播");
                        tipPop2.i0("退出");
                        tipPop2.p0(new g());
                        tipPop2.a0();
                        return;
                    }
                    if (!TextUtils.isEmpty(this.T)) {
                        glide.w_.a.m.b.f("当前" + this.T + "正在直播，请先退出");
                        return;
                    }
                    PushConfigBean2 pushConfigBean2 = new PushConfigBean2();
                    pushConfigBean2.fps = this.r;
                    pushConfigBean2.dpi = this.q;
                    if (this.s) {
                        pushConfigBean2.micVolume = 100;
                    } else {
                        pushConfigBean2.micVolume = 0;
                    }
                    String str = this.o;
                    str.hashCode();
                    switch (str.hashCode()) {
                        case 666656:
                            if (str.equals("其他")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 786368:
                            if (str.equals("快手")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 23672915:
                            if (str.equals("小红书")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 35126732:
                            if (str.equals("视频号")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 861231038:
                            if (str.equals("淘宝直播")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            if (!TextUtils.isEmpty(this.D)) {
                                pushConfigBean2.pushUrl = this.D + this.E;
                                break;
                            } else {
                                glide.w_.a.m.b.f("请先输入其他直播推流直播地址");
                                return;
                            }
                        case 1:
                            if (!TextUtils.isEmpty(this.v)) {
                                pushConfigBean2.pushUrl = this.v + this.w;
                                break;
                            } else {
                                glide.w_.a.m.b.f("请先输入快手推流直播地址");
                                return;
                            }
                        case 2:
                            if (!TextUtils.isEmpty(this.z)) {
                                pushConfigBean2.pushUrl = this.z + this.A;
                                break;
                            } else {
                                glide.w_.a.m.b.f("请先输入小红书推流直播地址");
                                return;
                            }
                        case 3:
                            if (!TextUtils.isEmpty(this.x)) {
                                pushConfigBean2.pushUrl = this.x + this.y;
                                break;
                            } else {
                                glide.w_.a.m.b.f("请先输入视频号推流直播地址");
                                return;
                            }
                        case 4:
                            if (!TextUtils.isEmpty(this.B)) {
                                pushConfigBean2.pushUrl = this.B + this.C;
                                break;
                            } else {
                                glide.w_.a.m.b.f("请先输入淘宝直播推流直播地址");
                                return;
                            }
                    }
                    SpannableString spannableString2 = new SpannableString("直播内容 严禁包含涉政、涉教、涉黄赌毒、涉迷信等违反法律的内容，请勿利用本工具进行无人直播、录播等违反直播平台的内容，一经发现进行账号封禁处理。");
                    spannableString2.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099829)), 5, 59, 17);
                    StartZbTipPop startZbTipPop2 = new StartZbTipPop(i());
                    startZbTipPop2.f0(spannableString2);
                    startZbTipPop2.e0(new h(pushConfigBean2));
                    startZbTipPop2.a0();
                    return;
                }
                return;
            case R.id.tv_paste_other_tl_address /* 2131365127 */:
                String o2 = glide.w_.a.m.c.o(i());
                if (TextUtils.isEmpty(o2)) {
                    glide.w_.a.m.b.f("未获取到粘贴板内容");
                    return;
                }
                this.tvOtherTlAddress.setText(o2);
                String str2 = this.o;
                str2.hashCode();
                switch (str2.hashCode()) {
                    case 666656:
                        if (str2.equals("其他")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 786368:
                        if (str2.equals("快手")) {
                            c3 = 1;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 23672915:
                        if (str2.equals("小红书")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 35126732:
                        if (str2.equals("视频号")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 861231038:
                        if (str2.equals("淘宝直播")) {
                            c3 = 4;
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                switch (c3) {
                    case 0:
                        this.D = o2;
                        return;
                    case 1:
                        this.v = o2;
                        return;
                    case 2:
                        this.z = o2;
                        return;
                    case 3:
                        this.x = o2;
                        return;
                    case 4:
                        this.B = o2;
                        return;
                    default:
                        return;
                }
            case R.id.tv_paste_other_tl_key /* 2131365128 */:
                String o3 = glide.w_.a.m.c.o(i());
                if (TextUtils.isEmpty(o3)) {
                    glide.w_.a.m.b.f("未获取到粘贴板内容");
                    return;
                }
                this.tvOtherTlKey.setText(o3);
                String str3 = this.o;
                str3.hashCode();
                switch (str3.hashCode()) {
                    case 666656:
                        if (str3.equals("其他")) {
                            c4 = 0;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 786368:
                        if (str3.equals("快手")) {
                            c4 = 1;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 23672915:
                        if (str3.equals("小红书")) {
                            c4 = 2;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 35126732:
                        if (str3.equals("视频号")) {
                            c4 = 3;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 861231038:
                        if (str3.equals("淘宝直播")) {
                            c4 = 4;
                            break;
                        }
                        c4 = 65535;
                        break;
                    default:
                        c4 = 65535;
                        break;
                }
                switch (c4) {
                    case 0:
                        this.E = o3;
                        return;
                    case 1:
                        this.w = o3;
                        return;
                    case 2:
                        this.A = o3;
                        return;
                    case 3:
                        this.y = o3;
                        return;
                    case 4:
                        this.C = o3;
                        return;
                    default:
                        return;
                }
            case R.id.tv_skip_dy_login /* 2131365389 */:
                new a().start();
                return;
            case R.id.tv_skip_dy_login_end /* 2131365390 */:
                TipPop tipPop3 = new TipPop(i());
                tipPop3.l0("是否要退出当前授权的抖音账号？");
                tipPop3.i0("退出账号");
                tipPop3.p0(new b());
                tipPop3.a0();
                return;
            default:
                return;
        }
    }

    public final void y1() {
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("tuiliu");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q(ptVipBean), new s());
    }

    public final List<String> z1(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (!z2) {
            arrayList.add("抖音");
        }
        if (TextUtils.equals("录屏直播", this.U)) {
            arrayList.add(0, "快手");
        } else {
            arrayList.add("快手");
        }
        arrayList.add("视频号");
        if (z2 && glide.r_.a.n.d.u) {
            arrayList.add("抖音");
        }
        arrayList.add("小红书");
        arrayList.add("淘宝直播");
        if (z) {
            arrayList.add("其他");
        }
        return arrayList;
    }
}
