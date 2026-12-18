package com.luxin.yichuang.ui.fragment;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.KeFuConfigInfoBean;
import com.luxin.yichuang.bean.KefuMsgEventBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.TkmBean;
import com.luxin.yichuang.kefu.KefuWebviewActivity;
import com.luxin.yichuang.pop.BindWxTipPop;
import com.luxin.yichuang.pop.InvitationCodeFillPop;
import com.luxin.yichuang.pop.YqPtVipTipPop;
import com.luxin.yichuang.ui.act.ActivationActivity;
import com.luxin.yichuang.ui.act.CloudDiskActivity;
import com.luxin.yichuang.ui.act.ContactServiceActivity;
import com.luxin.yichuang.ui.act.DzYqmActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.MyFragmentActivity;
import com.luxin.yichuang.ui.act.OrderActivity;
import com.luxin.yichuang.ui.act.QrCodeSaveActivity;
import com.luxin.yichuang.ui.act.RecordWorksActivity;
import com.luxin.yichuang.ui.act.ScEwmActivity;
import com.luxin.yichuang.ui.act.ScPtVipActivity;
import com.luxin.yichuang.ui.act.ScTgMeTgActivity;
import com.luxin.yichuang.ui.act.SettingActivity;
import com.luxin.yichuang.ui.act.TaibenLibraryActivity;
import com.luxin.yichuang.ui.act.TkmActivity;
import com.luxin.yichuang.ui.act.VipActivity;
import com.luxin.yichuang.ui.act.YcMallActivity;
import com.luxin.yichuang.ui.act.YpOpenActivity;
import com.luxin.yichuang.ui.act.ZtBfMainActivity;
import com.luxin.yichuang.view.DragFloatActionRelativeLayout;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseFragment;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.VersionBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NiceImageView;
import com.tencent.mm.opensdk.modelbiz.WXOpenCustomerServiceChat;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeFragment extends BaseFragment {

    @BindView(R.id.drag_kefu)
    public DragFloatActionRelativeLayout dragKefu;

    @BindView(R.id.fl_invitation_code_write)
    public FrameLayout flInvitationCodeWrite;

    @BindView(R.id.fl_to_update)
    public FrameLayout flToUpdate;

    @BindView(R.id.fl_vip_info)
    public FrameLayout flVipInfo;
    public glide.w_.a.g.c g;
    public boolean h = false;
    public String i;

    @BindView(R.id.iv_dz_yqm)
    public ImageView ivDzYqm;

    @BindView(R.id.iv_get_vip_tag)
    public ImageView ivGetVipTag;

    @BindView(R.id.iv_hhr_type)
    public ImageView ivHhrType;

    @BindView(R.id.iv_invitation_code)
    public ImageView ivInvitationCode;

    @BindView(R.id.iv_user_head)
    public NiceImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public String j;
    public boolean k;
    public String l;

    @BindView(R.id.ll_activation_code)
    public LinearLayout llActivationCode;

    @BindView(R.id.ll_code)
    public LinearLayout llCode;

    @BindView(R.id.ll_code_referrer_info)
    public LinearLayout llCodeReferrerInfo;

    @BindView(R.id.ll_four_root)
    public LinearLayout llFourRoot;

    @BindView(R.id.ll_issuing)
    public LinearLayout llIssuing;

    @BindView(R.id.ll_my_team)
    public LinearLayout llMyTeam;

    @BindView(R.id.ll_qsy)
    public LinearLayout llQsy;

    @BindView(R.id.ll_record)
    public LinearLayout llRecord;

    @BindView(R.id.ll_sc_ewm)
    public LinearLayout llScEwm;

    @BindView(R.id.ll_svip_ls)
    public LinearLayout llSvipLs;

    @BindView(R.id.ll_wd_tkm)
    public LinearLayout llWdTkm;

    @BindView(R.id.ll_yc_mall)
    public LinearLayout llYcMall;

    @BindView(R.id.ll_zn_kf)
    public LinearLayout llZnKf;
    public String m;
    public boolean n;
    public UserBean o;

    @BindView(R.id.tv_app_info)
    public TextView tvAppInfo;

    @BindView(R.id.tv_business_cooperation)
    public TextView tvBusinessCooperation;

    @BindView(R.id.tv_cur)
    public TextView tvCur;

    @BindView(R.id.tv_go_login)
    public TextView tvGoLogin;

    @BindView(R.id.tv_invitation_code)
    public TextView tvInvitationCode;

    @BindView(R.id.tv_kefu_desc)
    public TextView tvKefuDesc;

    @BindView(R.id.tv_kefu_unread_msg_num)
    public TextView tvKefuUnreadMsgNum;

    @BindView(R.id.tv_phone_show)
    public TextView tvPhoneShow;

    @BindView(R.id.tv_qy_yp_text)
    public TextView tvQyYpText;

    @BindView(R.id.tv_red_message_num)
    public TextView tvRedMessageNum;

    @BindView(R.id.tv_special_code)
    public TextView tvSpecialCode;

    @BindView(R.id.tv_svpls)
    public TextView tvSvpls;

    @BindView(R.id.tv_tg_zq)
    public TextView tvTgZq;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    @BindView(R.id.tv_user_phone)
    public TextView tvUserPhone;

    @BindView(R.id.tv_vip_info)
    public TextView tvVipInfo;

    @BindView(R.id.tv_vip_time2)
    public TextView tvVipTime2;

    @BindView(R.id.tv_vip_update)
    public TextView tvVipUpdate;

    @BindView(R.id.tv_zn_kf)
    public TextView tvXnKf;

    @BindView(R.id.view_message_red)
    public View viewMessageRed;

    @BindView(R.id.view_my_order_red)
    public TextView viewMyOrderRed;

    @BindView(R.id.view_yp_tkm_zw)
    public View viewYpTkmZw;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends glide.w_.a.g.e {
        public a() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            RecordWorksActivity.G(MeFragment.this.e());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "53客服_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            WebViewActivity.d0(MeFragment.this.e(), MeFragment.this.tvXnKf.getText().toString(), value123, true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<InvitationInfoBean>> {

            /* renamed from: com.luxin.yichuang.ui.fragment.MeFragment$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0109a implements glide.w_.a.i.b.a {
                public C0109a(a aVar) {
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
                TipPop tipPop = new TipPop(MeFragment.this.e());
                tipPop.q0("我的老师");
                tipPop.l0(data.getStr());
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new C0109a(this));
                tipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public c() {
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
                        WebViewActivity.d0(MeFragment.this.e(), "我的老师信息", str2, true);
                        z = true;
                    }
                }
            }
            if (z) {
                return;
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).k1().f(MeFragment.this.b()), new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements InvitationCodeFillPop.c {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a(d dVar) {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                q.a.a.c.c().l(new glide.w_.a.d.e(1));
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public d() {
        }

        @Override // com.luxin.yichuang.pop.InvitationCodeFillPop.c
        public void a(InvitationInfoBean invitationInfoBean) {
            if (TextUtils.isEmpty(invitationInfoBean.getStr())) {
                q.a.a.c.c().l(new glide.w_.a.d.e(1));
                new YqPtVipTipPop(MeFragment.this.e()).a0();
                return;
            }
            TipPop tipPop = new TipPop(MeFragment.this.e());
            tipPop.q0("操作成功");
            tipPop.l0(invitationInfoBean.getStr());
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("知道了");
            tipPop.p0(new a(this));
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "商务合作跳转_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            WebViewActivity.d0(MeFragment.this.e(), MeFragment.this.tvBusinessCooperation.getText().toString(), value123, true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<KeFuConfigInfoBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<KeFuConfigInfoBean> baseObjectResponse) {
            KeFuConfigInfoBean data = baseObjectResponse.getData();
            IWXAPI createWXAPI = WXAPIFactory.createWXAPI(MeFragment.this.e(), glide.w_.a.b.a.k);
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
            req.url = data.getUrl();
            createWXAPI.sendReq(req);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<VersionBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VersionBean> baseObjectResponse) {
            VersionBean data;
            if (MeFragment.this.tvRedMessageNum == null || (data = baseObjectResponse.getData()) == null || glide.w_.a.m.c.B().compareTo(data.getVersion()) >= 0) {
                return;
            }
            MeFragment.this.tvRedMessageNum.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<String>> {
        public h(MeFragment meFragment) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            TextUtils.isEmpty(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<Integer>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (MeFragment.this.tvUserName == null) {
                return;
            }
            if (baseObjectResponse.getData().intValue() < 1) {
                MeFragment.this.n = false;
                MeFragment.this.tvQyYpText.setText("团队素材");
            } else {
                MeFragment.this.n = true;
                MeFragment.this.tvQyYpText.setText("团队素材管理");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<Integer>> {
        public final /* synthetic */ MainActivity d;

        public j(MainActivity mainActivity) {
            this.d = mainActivity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (MeFragment.this.tvUserName == null) {
                return;
            }
            this.d.r1(true);
            if (baseObjectResponse.getData().intValue() == 1) {
                new BindWxTipPop(MeFragment.this.e()).a0();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<List<TkmBean>>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TkmBean>> baseObjectResponse) {
            if (MeFragment.this.tvUserName == null) {
                return;
            }
            if (baseObjectResponse.getData().size() <= 0) {
                MeFragment.this.llWdTkm.setVisibility(4);
                return;
            }
            MeFragment.this.llWdTkm.setVisibility(0);
            MeFragment.this.l = glide.w_.a.m.f.a(baseObjectResponse.getData());
            for (TkmBean tkmBean : baseObjectResponse.getData()) {
                if (tkmBean.getType() == 3) {
                    MeFragment.this.m = tkmBean.getTingkeUrl();
                    return;
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<Integer>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<UserOneBean>> {

            /* renamed from: com.luxin.yichuang.ui.fragment.MeFragment$l$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0110a implements glide.w_.a.i.b.a {
                public final /* synthetic */ UserBean a;

                public C0110a(UserBean userBean) {
                    this.a = userBean;
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    MeFragment.this.T(this.a);
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a(boolean z) {
                super(z);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
                UserBean data;
                if (MeFragment.this.tvUserName == null || (data = baseObjectResponse.getData().getData()) == null) {
                    return;
                }
                glide.w_.a.m.a.c("user:" + baseObjectResponse.getData().toString());
                glide.w_.a.m.a.c("update:" + (glide.w_.a.b.b.j().equals(data) ^ true));
                glide.w_.a.b.b.N(data);
                MeFragment.this.T(glide.w_.a.b.b.j());
                String phone = data.getPhone();
                String N = MeFragment.this.N(data);
                if (!TextUtils.isEmpty(N) && TextUtils.equals(N, "普通VIP")) {
                    new YqPtVipTipPop(MeFragment.this.e()).a0();
                    MeFragment.this.T(data);
                    return;
                }
                String str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n会员有效期：" + N + "\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
                if (!TextUtils.isEmpty(N) && TextUtils.equals(N, "金牌会员")) {
                    str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为金牌会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
                }
                if (!TextUtils.isEmpty(N) && TextUtils.equals(N, "特惠会员")) {
                    str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为特惠会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
                }
                if (!TextUtils.isEmpty(N) && TextUtils.equals(N, "特供会员")) {
                    str2 = "您购买的易创相机会员已帮您激活成功了！\n您的登录手机号是：" + phone + "\n您当前为特供会员\n易创相机的账号不会与您的手机绑定，你可以在其他手机上登录使用易创相机。";
                }
                if (TextUtils.isEmpty(phone) || TextUtils.isEmpty(N)) {
                    return;
                }
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), str2.indexOf(phone), str2.indexOf(phone) + phone.length(), 18);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), str2.indexOf(N), str2.indexOf(N) + N.length(), 18);
                TipPop tipPop = new TipPop(MeFragment.this.e());
                tipPop.g0();
                tipPop.r0();
                tipPop.q0("会员激活成功");
                tipPop.l0(spannableString);
                tipPop.h0("我知道了");
                tipPop.p0(new C0110a(data));
                tipPop.l0(spannableString);
                if (tipPop.o()) {
                    return;
                }
                tipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                MeFragment.this.f();
            }
        }

        public l(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (MeFragment.this.tvUserName != null && baseObjectResponse.getData().intValue() == 1) {
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(MeFragment.this.a()), new a(false));
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<PtVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                String data = baseObjectResponse.getData();
                glide.w_.a.m.a.b("aaae", "消息文案：" + data);
                if (MeFragment.this.viewMessageRed == null) {
                    return;
                }
                if (!TextUtils.isEmpty(data)) {
                    data.contains("没有通知");
                }
                if (!TextUtils.isEmpty(data) && data.contains("未读")) {
                    MeFragment.this.viewMessageRed.setVisibility(0);
                }
                if (TextUtils.isEmpty(data)) {
                    return;
                }
                data.contains("历史");
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "消息是否打开_内容：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            String[] split = value123.split(",");
            if (TextUtils.equals("1", split[0])) {
                if (split.length >= 2) {
                    MeFragment.this.j = split[1];
                }
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b2().f(MeFragment.this.b()), new a());
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public n() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "商务合作文案显示_内容：" + value123);
            if (MeFragment.this.tvBusinessCooperation == null || TextUtils.isEmpty(value123)) {
                return;
            }
            MeFragment.this.tvBusinessCooperation.setText(value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public o() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "客服文案显示_内容：" + value123);
            if (MeFragment.this.tvXnKf == null || TextUtils.isEmpty(value123)) {
                return;
            }
            MeFragment.this.tvXnKf.setText(value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public p(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            if (MeFragment.this.tvUserName == null) {
                return;
            }
            UserBean data = baseObjectResponse.getData().getData();
            glide.w_.a.m.a.c("user:" + data.toString());
            glide.w_.a.m.a.c("update:" + (glide.w_.a.b.b.j().equals(data) ^ true));
            if (glide.w_.a.b.b.j().equals(data)) {
                return;
            }
            glide.w_.a.b.b.N(data);
            MeFragment.this.T(glide.w_.a.b.b.j());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MeFragment.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends glide.w_.a.g.e {
        public q() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            ZtBfMainActivity.F(MeFragment.this.e());
        }
    }

    public static MeFragment Q() {
        return new MeFragment();
    }

    public final void G() {
        if (glide.w_.a.b.b.t()) {
            return;
        }
        glide.w_.a.m.a.b("aaat", "autoUseCdk");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).V().f(a()), new l(false));
    }

    public final void H() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).J(), new i());
    }

    public final void I() {
        this.llScEwm.setVisibility(8);
        if (glide.w_.a.b.b.t()) {
            this.llScEwm.setVisibility(0);
        }
        W();
    }

    public String J(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void K() {
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).f().f(a()), new h(this));
    }

    public void L() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(a()), new p(false));
    }

    public final void M() {
        this.tvRedMessageNum.setVisibility(8);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).d().f(a()), new g());
    }

    public final String N(UserBean userBean) {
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

    public void O() {
    }

    public final void P() {
        this.llWdTkm.setVisibility(4);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).m().f(b()), new k());
    }

    public final void R() {
        this.tvGoLogin.setVisibility(0);
        this.tvUserName.setVisibility(8);
        this.tvCur.setVisibility(8);
        this.ivUserHead.setImageResource(R.drawable.icon_default_user_head);
        this.ivVipType.setVisibility(8);
        this.ivHhrType.setVisibility(8);
        this.flVipInfo.setVisibility(8);
        this.tvUserPhone.setVisibility(8);
        this.tvSpecialCode.setText("");
        this.llCodeReferrerInfo.setVisibility(8);
        this.ivDzYqm.setVisibility(8);
        if (glide.r_.a.n.d.q != 1) {
            this.dragKefu.setVisibility(8);
        }
        this.ivUserHead.setImageResource(R.drawable.icon_default_user_head);
    }

    public void S() {
        String phone = glide.w_.a.b.b.j().getPhone();
        if (this.h) {
            if (!TextUtils.isEmpty(phone)) {
                this.tvUserPhone.setText(phone);
            }
            this.tvPhoneShow.setText("隐藏");
            return;
        }
        this.tvPhoneShow.setText("显示");
        if (TextUtils.isEmpty(phone) || phone.length() < 11) {
            return;
        }
        this.tvUserPhone.setText(phone.substring(0, 3) + "****" + phone.substring(7, 11));
    }

    public void T(UserBean userBean) {
        MainActivity mainActivity;
        if (this.ivUserHead == null) {
            return;
        }
        this.ivHhrType.setVisibility(8);
        this.tvVipTime2.setVisibility(8);
        this.tvVipUpdate.setText("查看升级");
        this.k = false;
        this.tvTgZq.setText("推广收益");
        this.llSvipLs.setVisibility(0);
        if (glide.w_.a.b.b.n()) {
            K();
            if (this.o != null && ((userBean.getVipStatus() != this.o.getVipStatus() || userBean.getVipType2() != this.o.getVipType2()) && (mainActivity = (MainActivity) e()) != null)) {
                mainActivity.m1();
            }
            glide.g_.a.e i2 = glide.g_.a.b.w(e()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
            i2.G0(userBean.getHeadImage());
            i2.A0(this.ivUserHead);
            this.tvGoLogin.setVisibility(8);
            this.tvUserName.setVisibility(0);
            if (TextUtils.isEmpty(userBean.getName())) {
                this.tvUserName.setText("尾号：" + J(userBean.getPhone()));
            } else {
                this.tvUserName.setText(userBean.getName());
            }
            if (!TextUtils.isEmpty(userBean.getPhone())) {
                this.tvUserPhone.setVisibility(0);
                S();
            }
            this.llCodeReferrerInfo.setVisibility(0);
            this.ivVipType.setImageResource(R.drawable.icon_vip_no);
            if (userBean.getVipStatus() != 1) {
                if (TextUtils.isEmpty(userBean.getVipTimeout())) {
                    this.tvVipInfo.setText("暂未开通会员");
                } else {
                    this.tvVipInfo.setText("会员已过期");
                }
                if (userBean.getVipType2() == 1) {
                    this.tvVipInfo.setText("特惠会员");
                    this.ivVipType.setImageResource(R.drawable.icon_vip_th);
                }
                if (userBean.getVipType2() == 3) {
                    this.tvVipInfo.setText("特邀会员");
                    this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
                }
                if (userBean.getVipType2() == 5) {
                    this.llSvipLs.setVisibility(0);
                    this.tvVipInfo.setText("特供会员");
                    this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
                }
                if (userBean.getVipType2() == 6) {
                    this.tvVipInfo.setText("普通VIP");
                    this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
                }
            } else if (userBean.getVipType2() == 4) {
                this.llSvipLs.setVisibility(0);
                this.ivHhrType.setImageResource(R.drawable.icon_jp_hur);
                this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
                this.tvVipUpdate.setText("会员权益对比");
                this.tvVipInfo.setText("金牌会员");
                this.k = true;
            } else if (userBean.getVipId() == 138 || userBean.getVipId() == 141) {
                this.llSvipLs.setVisibility(0);
                this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
                this.tvVipInfo.setText("SVIP终身会员");
            } else {
                String vipTimeout = userBean.getVipTimeout();
                if (TextUtils.isEmpty(vipTimeout)) {
                    this.tvVipInfo.setVisibility(4);
                    return;
                }
                this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
                this.tvVipInfo.setText("SVIP会员");
                if (userBean.getVipId() == 1000) {
                    this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
                    this.tvVipInfo.setText("SVIP体验会员");
                }
                this.tvVipTime2.setText(vipTimeout.substring(0, vipTimeout.indexOf(" ")) + " 到期");
                this.tvVipTime2.setVisibility(0);
                this.llSvipLs.setVisibility(0);
                if (userBean.getVipId() == 139 || userBean.getVipId() == 142) {
                    this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
                }
            }
            this.tvSpecialCode.setText(userBean.getDiscountCode());
            if (glide.r_.a.n.d.q == 1) {
                this.tvKefuDesc.setText("在线客服");
            } else {
                this.tvKefuDesc.setText("联系客服");
            }
            if (TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId())) {
                this.tvInvitationCode.setText("填邀请码");
                this.ivInvitationCode.setImageResource(R.drawable.iv_invitation_code);
                if (glide.w_.a.b.b.y()) {
                    this.ivGetVipTag.setVisibility(8);
                } else {
                    this.ivGetVipTag.setImageResource(R.drawable.icon_get_vip_tag);
                }
            } else {
                this.tvInvitationCode.setText("我的老师");
                this.ivInvitationCode.setImageResource(R.drawable.icon_invitation_code_write2);
                this.ivGetVipTag.setVisibility(8);
            }
        }
        this.llCode.setVisibility(0);
        if (glide.w_.a.b.b.m()) {
            this.ivVipType.setVisibility(8);
            this.ivHhrType.setVisibility(8);
            this.llActivationCode.setVisibility(8);
            this.llRecord.setVisibility(8);
            this.flInvitationCodeWrite.setVisibility(8);
            this.flVipInfo.setVisibility(8);
            this.llIssuing.setVisibility(8);
            this.tvSvpls.setText("联系客服");
        } else {
            this.ivVipType.setVisibility(0);
            this.llActivationCode.setVisibility(0);
            this.llRecord.setVisibility(0);
            this.flInvitationCodeWrite.setVisibility(0);
            this.flVipInfo.setVisibility(0);
            this.llIssuing.setVisibility(0);
            this.tvSvpls.setText("会员客服");
        }
        this.tvAppInfo.setText("当前版本V" + glide.w_.a.m.c.B() + "_A_" + glide.w_.a.f.a_.a + "");
        this.tvCur.setVisibility(0);
        this.ivDzYqm.setVisibility(0);
        if (glide.w_.a.b.b.n()) {
            return;
        }
        if (glide.r_.a.n.d.q == 1) {
            this.tvKefuDesc.setText("在线客服");
        } else {
            this.tvKefuDesc.setText("联系客服");
        }
        R();
    }

    public final void U() {
        MainActivity mainActivity = (MainActivity) e();
        if (mainActivity == null || !glide.w_.a.b.b.n() || mainActivity.e1() || !TextUtils.isEmpty(glide.w_.a.b.b.j().getOpenid())) {
            return;
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t2().f(b()), new j(mainActivity));
    }

    public void V() {
        this.flToUpdate.performClick();
    }

    public synchronized void W() {
        char c2 = this.llScEwm.getVisibility() == 8 ? (char) 1 : (char) 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.viewYpTkmZw.getLayoutParams();
        if (c2 >= 1) {
            layoutParams.weight = 4.0f;
        } else {
            layoutParams.weight = 3.0f;
        }
        this.viewYpTkmZw.requestLayout();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_me;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        o();
        this.llScEwm.setVisibility(8);
        this.llZnKf.setVisibility(8);
        W();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.g = ((MainActivity) e()).S0();
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void kefuMsg(KefuMsgEventBean kefuMsgEventBean) {
        int i2 = kefuMsgEventBean.type;
        if (i2 != 0) {
            if (i2 == 1) {
                this.tvKefuUnreadMsgNum.setVisibility(8);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(kefuMsgEventBean.msg)) {
            this.tvKefuUnreadMsgNum.setVisibility(8);
            return;
        }
        try {
            int optInt = new JSONObject(kefuMsgEventBean.msg).optInt("unreadTotalNum");
            if (optInt == 0) {
                this.tvKefuUnreadMsgNum.setVisibility(8);
            } else {
                this.tvKefuUnreadMsgNum.setVisibility(0);
                this.tvKefuUnreadMsgNum.setText(optInt + "");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void o() {
        T(glide.w_.a.b.b.j());
    }

    @OnClick({R.id.iv_user_head, R.id.tv_go_login, R.id.tv_user_name, R.id.tv_phone_show, R.id.tv_copy_special_code, R.id.fl_vip_info, R.id.ll_yc_mall, R.id.ll_qsy, R.id.ll_me_works, R.id.ll_record, R.id.ll_zn_kf, R.id.ll_zt_bf, R.id.ll_qy_yp, R.id.ll_me_tg, R.id.ll_wd_tkm, R.id.ll_sc_ewm, R.id.ll_sc_pt_vip, R.id.ll_me_yet_buy_tg, R.id.ll_issuing, R.id.ll_my_team, R.id.fl_invitation_code_write, R.id.fl_message, R.id.iv_to_setting, R.id.ll_activation_code, R.id.ll_business_cooperation, R.id.fl_to_update, R.id.drag_kefu, R.id.tv_copy_user_phone, R.id.ll_svip_ls, R.id.iv_dz_yqm, R.id.fl_my_order, R.id.ll_me_gz})
    @RequiresApi(api = 23)
    public void onClick(View view) {
        if (glide.w_.a.m.c.F().booleanValue()) {
            return;
        }
        switch (view.getId()) {
            case R.id.fl_invitation_code_write /* 2131362200 */:
            case R.id.fl_message /* 2131362214 */:
            case R.id.fl_my_order /* 2131362217 */:
            case R.id.fl_vip_info /* 2131362294 */:
            case R.id.iv_dz_yqm /* 2131362453 */:
            case R.id.iv_to_setting /* 2131362803 */:
            case R.id.iv_user_head /* 2131362851 */:
            case R.id.ll_activation_code /* 2131362935 */:
            case R.id.ll_business_cooperation /* 2131363056 */:
            case R.id.ll_issuing /* 2131363182 */:
            case R.id.ll_me_gz /* 2131363236 */:
            case R.id.ll_me_tg /* 2131363237 */:
            case R.id.ll_me_works /* 2131363238 */:
            case R.id.ll_me_yet_buy_tg /* 2131363239 */:
            case R.id.ll_my_team /* 2131363248 */:
            case R.id.ll_qsy /* 2131363357 */:
            case R.id.ll_qy_yp /* 2131363361 */:
            case R.id.ll_record /* 2131363363 */:
            case R.id.ll_sc_ewm /* 2131363398 */:
            case R.id.ll_sc_pt_vip /* 2131363400 */:
            case R.id.ll_svip_ls /* 2131363466 */:
            case R.id.ll_wd_tkm /* 2131363528 */:
            case R.id.ll_yc_mall /* 2131363535 */:
            case R.id.ll_zn_kf /* 2131363558 */:
            case R.id.ll_zt_bf /* 2131363559 */:
            case R.id.tv_go_login /* 2131364850 */:
            case R.id.tv_user_name /* 2131365586 */:
                if (!glide.w_.a.b.b.n()) {
                    LoginActivity.i0(e(), 3);
                    return;
                }
                break;
        }
        switch (view.getId()) {
            case R.id.drag_kefu /* 2131362051 */:
                int i2 = glide.r_.a.n.d.q;
                if (i2 == 1) {
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).m2(), new f());
                    return;
                } else if (i2 == 2) {
                    KefuWebviewActivity.S(getActivity());
                    return;
                } else {
                    ContactServiceActivity.d0(e());
                    return;
                }
            case R.id.fl_invitation_code_write /* 2131362200 */:
                if (TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId())) {
                    InvitationCodeFillPop invitationCodeFillPop = new InvitationCodeFillPop(e());
                    invitationCodeFillPop.g0(new d());
                    invitationCodeFillPop.a0();
                    return;
                } else {
                    PtVipBean ptVipBean = new PtVipBean();
                    ptVipBean.setKey123("wdtdz_tz_kg_yc");
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new c());
                    return;
                }
            case R.id.fl_message /* 2131362214 */:
                if (TextUtils.isEmpty(this.j) || !this.j.startsWith("htt")) {
                    return;
                }
                WebViewActivity.d0(e(), "我接收的通知", this.j, true);
                return;
            case R.id.fl_my_order /* 2131362217 */:
                OrderActivity.N(e());
                return;
            case R.id.fl_to_update /* 2131362278 */:
                ((MainActivity) e()).N0(true);
                return;
            case R.id.fl_vip_info /* 2131362294 */:
                VipActivity.W0(e());
                return;
            case R.id.iv_dz_yqm /* 2131362453 */:
                DzYqmActivity.X(e());
                return;
            case R.id.iv_to_setting /* 2131362803 */:
                SettingActivity.g0(e());
                return;
            case R.id.ll_activation_code /* 2131362935 */:
                if (this.k) {
                    glide.w_.a.m.b.f("您当前已经是最高级别会员");
                    return;
                } else {
                    ActivationActivity.b0(getContext(), 1);
                    return;
                }
            case R.id.ll_business_cooperation /* 2131363056 */:
                PtVipBean ptVipBean2 = new PtVipBean();
                ptVipBean2.setKey123("shangwuhezuo_ulr_yc");
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean2), new e());
                return;
            case R.id.ll_issuing /* 2131363182 */:
                WebViewActivity.d0(e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                return;
            case R.id.ll_me_gz /* 2131363236 */:
                MyFragmentActivity.H(e(), 5);
                return;
            case R.id.ll_me_tg /* 2131363237 */:
                if (this.k) {
                    ScTgMeTgActivity.F(e());
                    return;
                } else {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.Q);
                    return;
                }
            case R.id.ll_me_works /* 2131363238 */:
                this.g.b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                return;
            case R.id.ll_me_yet_buy_tg /* 2131363239 */:
                MyFragmentActivity.H(e(), 4);
                return;
            case R.id.ll_my_team /* 2131363248 */:
                this.i = "http://go.ycxj.top/yc/h5/index.html#/pages/team/myteam";
                if (TextUtils.isEmpty("http://go.ycxj.top/yc/h5/index.html#/pages/team/myteam") || !this.i.startsWith("htt")) {
                    return;
                }
                WebViewActivity.d0(e(), "我的学员", this.i, true);
                return;
            case R.id.ll_qsy /* 2131363357 */:
                TaibenLibraryActivity.F(e());
                return;
            case R.id.ll_qy_yp /* 2131363361 */:
                if (!this.k) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.z);
                    return;
                } else if (this.n) {
                    CloudDiskActivity.e0(e());
                    return;
                } else {
                    YpOpenActivity.W(e());
                    return;
                }
            case R.id.ll_record /* 2131363363 */:
                QrCodeSaveActivity.G(e(), "赠送您一个易创相机特邀会员", "http://go.ycxj.top/yc/h5/index.html#/pages/zhuce/blue-regist?para=" + glide.w_.a.b.b.i());
                return;
            case R.id.ll_sc_ewm /* 2131363398 */:
                ScEwmActivity.Q(e());
                return;
            case R.id.ll_sc_pt_vip /* 2131363400 */:
                if (this.k) {
                    ScPtVipActivity.X(e());
                    return;
                } else {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.R);
                    return;
                }
            case R.id.ll_svip_ls /* 2131363466 */:
                if (glide.w_.a.b.b.s()) {
                    ContactServiceActivity.d0(e());
                    return;
                } else {
                    glide.w_.a.m.b.f("升级SVIP会员后可对接会员客服");
                    return;
                }
            case R.id.ll_wd_tkm /* 2131363528 */:
                if (TextUtils.isEmpty(this.m)) {
                    TkmActivity.I(e(), this.l);
                    return;
                } else {
                    if (this.m.startsWith("http")) {
                        WebViewActivity.d0(e(), "我的听课码", this.m, false);
                        return;
                    }
                    return;
                }
            case R.id.ll_yc_mall /* 2131363535 */:
                YcMallActivity.s0(e());
                return;
            case R.id.ll_zn_kf /* 2131363558 */:
                PtVipBean ptVipBean3 = new PtVipBean();
                ptVipBean3.setKey123("53kf_url");
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean3), new b());
                return;
            case R.id.ll_zt_bf /* 2131363559 */:
                UserBean j2 = glide.w_.a.b.b.j();
                if (j2.getVipType2() == 4 || j2.getVipId() == 138 || j2.getVipId() == 141) {
                    new glide.w_.a.g.c(e()).b(new q(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                    return;
                } else {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.f0);
                    return;
                }
            case R.id.tv_copy_special_code /* 2131364640 */:
                glide.w_.a.m.c.b("邀请码:" + this.tvSpecialCode.getText().toString());
                return;
            case R.id.tv_copy_user_phone /* 2131364642 */:
                glide.w_.a.m.c.b(glide.w_.a.b.b.j().getPhone());
                return;
            case R.id.tv_phone_show /* 2131365176 */:
                glide.w_.a.m.i.j("isPhoneShow", !glide.w_.a.m.i.a("isPhoneShow"));
                this.h = !this.h;
                S();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        this.o = glide.w_.a.b.b.j();
        if (glide.w_.a.b.b.n()) {
            L();
            G();
            P();
            I();
            H();
            U();
        }
        M();
        this.viewMessageRed.setVisibility(4);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("xx_kg");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new m());
        PtVipBean ptVipBean2 = new PtVipBean();
        ptVipBean2.setKey123("xx_title_yc");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean2), new n());
        PtVipBean ptVipBean3 = new PtVipBean();
        ptVipBean3.setKey123("kf_text");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean3), new o());
    }
}
