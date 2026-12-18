package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.CxYqmBean;
import com.luxin.yichuang.pop.BuyYqmTipPop;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.HuifuMiniappOrderStatusBean;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.PhoneLoginRequest;
import com.six.common.net.requestBean.paymentVipRequest;
import com.six.common.pop.TipPop;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import glide.r_.a.p.l;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DzYqmActivity extends BaseActivity {

    @BindView(R.id.edit_input_yqm_jp)
    public EditText editInputYqmJp;

    @BindView(R.id.edit_input_yqm_pt)
    public EditText editInputYqmPt;
    public boolean g;
    public boolean h = true;
    public CxYqmBean i;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public boolean j;
    public String k;
    public String l;
    public boolean m;
    public boolean n;
    public long o;

    @BindView(R.id.tv_special_code)
    public TextView tvSpecialCode;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DzYqmActivity dzYqmActivity = DzYqmActivity.this;
            dzYqmActivity.Z(false, dzYqmActivity.i.getNew1());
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
                } else {
                    DzYqmActivity dzYqmActivity = DzYqmActivity.this;
                    dzYqmActivity.Z(false, dzYqmActivity.i.getNew1());
                }
            }
        }

        public b() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            DzYqmActivity.this.m().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<Integer>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (DzYqmActivity.this.tvUserName == null) {
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<CxYqmBean>> {
        public final /* synthetic */ String d;

        public d(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CxYqmBean> baseObjectResponse) {
            DzYqmActivity dzYqmActivity = DzYqmActivity.this;
            if (dzYqmActivity.tvUserName == null) {
                return;
            }
            dzYqmActivity.i = baseObjectResponse.getData();
            DzYqmActivity.this.j = true;
            DzYqmActivity.this.T(this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<CxYqmBean>> {
        public final /* synthetic */ String d;

        public e(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CxYqmBean> baseObjectResponse) {
            DzYqmActivity dzYqmActivity = DzYqmActivity.this;
            if (dzYqmActivity.tvUserName == null) {
                return;
            }
            dzYqmActivity.i = baseObjectResponse.getData();
            DzYqmActivity.this.j = false;
            DzYqmActivity.this.T(this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            DzYqmActivity.this.Z(true, this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public g() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            DzYqmActivity.this.W();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.w_.a.i.b.a {
        public h() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            DzYqmActivity.this.W();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<PayVipBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            DzYqmActivity.this.Y(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<HuifuMiniappOrderStatusBean>> {
        public j(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            DzYqmActivity.this.n = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HuifuMiniappOrderStatusBean> baseObjectResponse) {
            DzYqmActivity.this.n = false;
            HuifuMiniappOrderStatusBean data = baseObjectResponse.getData();
            if (data != null && data.isPaid() && TextUtils.equals(DzYqmActivity.this.k, data.getOrderNo())) {
                DzYqmActivity.this.m = false;
                String str2 = DzYqmActivity.this.l;
                DzYqmActivity.this.k = null;
                DzYqmActivity.this.l = null;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                DzYqmActivity.this.Z(false, str2);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            DzYqmActivity.this.n = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<Integer>> {
        public final /* synthetic */ String d;
        public final /* synthetic */ boolean e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                k kVar = k.this;
                DzYqmActivity.this.Z(kVar.e, kVar.d);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public k(String str, boolean z) {
            this.d = str;
            this.e = z;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.DzYqmActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            if (this.e) {
                glide.w_.a.m.b.f(str);
                return;
            }
            var r2 = DzYqmActivity.this;
            r2.l();
            TipPop tipPop = new TipPop(r2);
            tipPop.l0("支付成功，但是修改邀请码失败，请点击重试，或者联系客服处理");
            tipPop.i0("重试");
            tipPop.p0(new a());
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (DzYqmActivity.this.tvUserName == null) {
                return;
            }
            if (baseObjectResponse.getData().intValue() == 2) {
                glide.w_.a.m.b.f("邀请码修改失败");
            } else if (baseObjectResponse.getData().intValue() == 3) {
                glide.w_.a.m.b.f("邀请码修改成功");
                glide.w_.a.b.b.H(this.d);
                DzYqmActivity.this.tvSpecialCode.setText(this.d);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void X(Context context) {
        context.startActivity(new Intent(context, (Class<?>) DzYqmActivity.class));
    }

    public final void S() {
        if (!this.m || this.n || TextUtils.isEmpty(this.k) || System.currentTimeMillis() - this.o < 1000) {
            return;
        }
        this.n = true;
        HashMap hashMap = new HashMap();
        hashMap.put("orderNo", this.k);
        hashMap.put("orderType", "member");
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).k(hashMap).f(j()), new j(false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str) {
        CxYqmBean cxYqmBean = this.i;
        if (cxYqmBean == null) {
            return;
        }
        if (cxYqmBean.getIsUse().intValue() == 1) {
            String str2 = str + "此邀请码已被他人占用，请重新选择邀请码";
            SpannableString spannableString = new SpannableString(str2);
            int indexOf = str2.indexOf(str);
            spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf, str.length() + indexOf, 17);
            l();
            TipPop tipPop = new TipPop(this);
            tipPop.l0(spannableString);
            tipPop.i0("重新查询");
            tipPop.a0();
            return;
        }
        if (!this.j) {
            String old = this.i.getOld();
            String new1 = this.i.getNew1();
            String str3 = "您确定将原邀请码" + old + "修改为" + new1 + "吗？";
            SpannableString spannableString2 = new SpannableString(str3);
            int indexOf2 = str3.indexOf(old);
            spannableString2.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf2, old.length() + indexOf2, 17);
            int indexOf3 = str3.indexOf(new1);
            spannableString2.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf3, new1.length() + indexOf3, 17);
            l();
            BuyYqmTipPop buyYqmTipPop = new BuyYqmTipPop(this);
            buyYqmTipPop.e0(spannableString2);
            buyYqmTipPop.f0(new h());
            buyYqmTipPop.a0();
            return;
        }
        if (!this.h) {
            String old2 = this.i.getOld();
            String new12 = this.i.getNew1();
            String str4 = "您已使用过金牌会员特权定制邀请码" + old2 + "，可选择99元/次付费定制新的邀请码" + new12;
            SpannableString spannableString3 = new SpannableString(str4);
            int indexOf4 = str4.indexOf(old2);
            spannableString3.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf4, old2.length() + indexOf4, 17);
            int indexOf5 = str4.indexOf(new12);
            spannableString3.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf5, new12.length() + indexOf5, 17);
            l();
            BuyYqmTipPop buyYqmTipPop2 = new BuyYqmTipPop(this);
            buyYqmTipPop2.e0(spannableString3);
            buyYqmTipPop2.f0(new g());
            buyYqmTipPop2.a0();
            return;
        }
        String old3 = this.i.getOld();
        String new13 = this.i.getNew1();
        String str5 = "您确定将原邀请码" + old3 + "修改为" + new13 + "吗？";
        SpannableString spannableString4 = new SpannableString(str5);
        int indexOf6 = str5.indexOf(old3);
        spannableString4.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf6, old3.length() + indexOf6, 17);
        int indexOf7 = str5.indexOf(new13);
        spannableString4.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf7, new13.length() + indexOf7, 17);
        l();
        TipPop tipPop2 = new TipPop(this);
        tipPop2.l0(spannableString4);
        tipPop2.i0("确定使用");
        tipPop2.p0(new f(str));
        tipPop2.a0();
    }

    public String U(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void V(String str) {
        if (TextUtils.isEmpty(str)) {
            glide.w_.a.m.b.f("业务订单号为空，请重新下单");
            return;
        }
        IWXAPI g2 = CommonApp.g();
        if (g2 == null || !g2.isWXAppInstalled()) {
            glide.w_.a.m.b.f("请先安装微信");
            return;
        }
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = glide.w_.a.b.a.m;
        req.path = "pages/huifu-entry/index?orderNo=" + Uri.encode(str) + "&orderType=member&launchId=" + System.currentTimeMillis();
        req.miniprogramType = 0;
        if (!g2.sendReq(req)) {
            glide.w_.a.m.b.f("打开微信支付小程序失败，请稍后重试");
        } else {
            this.m = true;
            this.o = System.currentTimeMillis();
        }
    }

    public final void W() {
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setVipItemId(2013);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(k()), new i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(PayVipBean payVipBean) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", "付费定制邀请码");
            jSONObject.put("total_fee", payVipBean.getSumPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean.getSumPrice());
            jSONObject.put("out_trade_no", payVipBean.getOrderNo());
            jSONObject.put("notify_url", payVipBean.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean.getNotifyurl());
            jSONObject.put("package_name", getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            jSONObject.put(glide.v_.a.e.a.j, true);
            this.k = payVipBean.getOrderNo();
            CxYqmBean cxYqmBean = this.i;
            this.l = cxYqmBean == null ? null : cxYqmBean.getNew1();
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            glide.v_.a.a f2 = glide.v_.a.a.f();
            l();
            f2.h(this, jSONObject.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Z(boolean z, String str) {
        PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
        phoneLoginRequest.setCode(str);
        phoneLoginRequest.setFufeiUpdate(!z ? 1 : 0);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).O1(phoneLoginRequest).f(j()), new k(str, z));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_dz_yqm;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == glide.v_.a.e.a.q && i3 == glide.v_.a.e.a.k && intent != null) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.i.equals(stringExtra)) {
                V(this.k);
                return;
            }
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                m().post(new a());
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_cx_jp, R.id.tv_cx_pt})
    public void onClick(View view) {
        PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
        switch (view.getId()) {
            case R.id.tv_cx_jp /* 2131364668 */:
                if (!this.g) {
                    l();
                    TipPop tipPop = new TipPop(this);
                    tipPop.l0("请升级为金牌会员可不限次数免费定制邀请码或选择下方付费定制（99元/次）");
                    tipPop.a0();
                    return;
                }
                this.i = null;
                String obj = this.editInputYqmJp.getText().toString();
                if (l.b(this.editInputYqmJp)) {
                    phoneLoginRequest.setCode(obj);
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).T0(phoneLoginRequest).f(j()), new d(obj));
                    return;
                }
                return;
            case R.id.tv_cx_pt /* 2131364669 */:
                this.i = null;
                String obj2 = this.editInputYqmPt.getText().toString();
                if (l.b(this.editInputYqmPt)) {
                    phoneLoginRequest.setCode(obj2);
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).T0(phoneLoginRequest).f(j()), new e(obj2));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        S();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.setTitle("定制邀请码", 2131099969);
        this.e.f(8);
        A();
        UserBean j2 = glide.w_.a.b.b.j();
        if (j2.getVipStatus() != 1) {
            if (j2.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (j2.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j2.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j2.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
            }
        } else if (j2.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
            this.g = true;
        } else if (j2.getVipId() == 138 || j2.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
        } else if (j2.getVipId() == 139 || j2.getVipId() == 142) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
        } else {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
            if (j2.getVipId() == 1000) {
                this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
            }
        }
        l();
        glide.g_.a.e i2 = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i2.G0(j2.getHeadImage());
        i2.A0(this.ivUserHead);
        if (TextUtils.isEmpty(j2.getName())) {
            this.tvUserName.setText("尾号：" + U(j2.getPhone()));
        } else {
            this.tvUserName.setText(j2.getName());
        }
        this.tvSpecialCode.setText(j2.getDiscountCode());
        if (this.g) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).D().f(j()), new c());
        }
    }
}
