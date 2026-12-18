package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.alipay.sdk.app.PayTask;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PayTgBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.sgl.library.activity.LibH5PayActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.HuifuMiniappOrderStatusBean;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PlayPop extends BasePopupWindow {
    public String A;
    public String B;
    public String C;
    public h D;
    public PayTgBean E;

    @BindView(R.id.iv_sel_wx)
    public ImageView ivSelWx;

    @BindView(R.id.iv_sel_zfb)
    public ImageView ivSelZfb;
    public final BaseActivity k;
    public int l;

    @BindView(R.id.ll_sel_wx_pay)
    public LinearLayout llSelWxPay;

    @BindView(R.id.ll_sel_zfb_pay)
    public LinearLayout llSelZfbPay;
    public double m;
    public glide.v_.a.g.b.a n;
    public double o;
    public String p;
    public final List<glide.v_.a.g.a> q;
    public String r;
    public String s;
    public int t;

    @BindView(R.id.tv_Offer_num)
    public TextView tvOfferNum;

    @BindView(R.id.tv_pay_num)
    public TextView tvPayNum;

    @BindView(R.id.tv_play_title)
    public TextView tvPlayTitle;

    @BindView(R.id.tv_yet_sel_wx)
    public TextView tvYetSelWx;

    @BindView(R.id.tv_yet_sel_zfb)
    public TextView tvYetSelZfb;
    public boolean u;
    public boolean v;

    @BindView(2131365774)
    public View viewLine;
    public boolean w;
    public long x;
    public String y;
    public PayVipBean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            PlayPop.this.m = Double.parseDouble(baseObjectResponse.getData().getValue123());
            PlayPop.this.tvOfferNum.setText("再减" + PlayPop.this.m + "元");
            PlayPop.this.tvOfferNum.setVisibility(0);
            if (!TextUtils.isEmpty(PlayPop.this.B)) {
                double parseDouble = Double.parseDouble(PlayPop.this.B) - PlayPop.this.m;
                if (parseDouble > 0.0d) {
                    PlayPop.this.C = glide.w_.a.m.c.k(parseDouble);
                    if (PlayPop.this.l == 0) {
                        PlayPop playPop = PlayPop.this;
                        playPop.tvPayNum.setText(playPop.C);
                    }
                } else {
                    PlayPop playPop2 = PlayPop.this;
                    playPop2.C = playPop2.B;
                }
            }
            glide.w_.a.m.a.b("aaax", "OfferNum：" + PlayPop.this.m);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.v_.a.g.b.b {
        public b() {
        }

        @Override // glide.v_.a.g.b.b
        public void g(List<glide.v_.a.g.a> list, int i) {
            PlayPop playPop = PlayPop.this;
            if (playPop.llSelWxPay == null) {
                return;
            }
            playPop.q.clear();
            PlayPop.this.q.addAll(list);
            boolean z = false;
            boolean z2 = false;
            for (glide.v_.a.g.a aVar : PlayPop.this.q) {
                if (aVar.a() == 0) {
                    PlayPop.this.llSelZfbPay.setVisibility(0);
                    z = true;
                }
                if (aVar.a() == 1) {
                    z2 = true;
                }
            }
            if (z && z2) {
                PlayPop.this.llSelZfbPay.setVisibility(0);
                PlayPop.this.viewLine.setVisibility(0);
                PlayPop.this.llSelWxPay.setVisibility(0);
            } else {
                if (z) {
                    PlayPop.this.llSelZfbPay.setVisibility(0);
                    PlayPop.this.viewLine.setVisibility(8);
                    PlayPop.this.llSelWxPay.setVisibility(8);
                }
                if (z2) {
                    PlayPop.this.llSelZfbPay.setVisibility(8);
                    PlayPop.this.viewLine.setVisibility(8);
                    PlayPop.this.llSelWxPay.setVisibility(0);
                    PlayPop.this.llSelWxPay.performClick();
                }
            }
            if (PlayPop.this.l == 0) {
                String str = PlayPop.this.o + "";
                Iterator it = PlayPop.this.q.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar2 = (glide.v_.a.g.a) it.next();
                    if (aVar2.a() == 0) {
                        PlayPop.this.r = aVar2.b();
                        PlayPop.this.n.m(str, PlayPop.this.r);
                        break;
                    }
                }
            } else if (PlayPop.this.l == 1) {
                Iterator it2 = PlayPop.this.q.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar3 = (glide.v_.a.g.a) it2.next();
                    if (aVar3.a() == 1) {
                        String format = new DecimalFormat("0.00").format(((Double.parseDouble(aVar3.c()) / 100.0d) + 1.0d) * PlayPop.this.o);
                        PlayPop.this.r = aVar3.b();
                        PlayPop.this.n.m(format, PlayPop.this.r);
                        break;
                    }
                }
            }
            PlayPop.this.n.k();
        }

        @Override // glide.v_.a.g.b.b
        public void h(String str) {
            PlayPop.this.k.o();
            if (glide.v_.a.e.a.n.equals(PlayPop.this.r) && str != null) {
                PlayPop playPop = PlayPop.this;
                playPop.E0(str, playPop.n.i().toString());
            } else {
                if (!glide.v_.a.e.a.o.equals(PlayPop.this.r) || str == null) {
                    glide.v_.a.e.a.p.equals(PlayPop.this.r);
                    return;
                }
                Intent intent = new Intent((Context) PlayPop.this.k, (Class<?>) LibH5PayActivity.class);
                intent.putExtra(glide.v_.a.e.a.c, str);
                PlayPop.this.k.startActivityForResult(intent, glide.v_.a.e.a.d);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.v_.a.f.c_.b {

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
                if (PlayPop.this.D != null) {
                    PlayPop.this.D.a();
                }
            }
        }

        public c() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            PlayPop.this.k.runOnUiThread(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ Map a;

            public a(Map map) {
                this.a = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.v_.a.d.a aVar = new glide.v_.a.d.a(this.a);
                aVar.a();
                String b = aVar.b();
                if (TextUtils.equals(b, "9000")) {
                    PlayPop.this.t = 0;
                    PlayPop.this.G0();
                } else if (!TextUtils.equals(b, "6001")) {
                    PlayPop.this.F0("支付失败");
                } else {
                    glide.w_.a.m.b.f("取消支付");
                    PlayPop.this.x0();
                }
            }
        }

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayPop.this.k.m().post(new a(new PayTask(PlayPop.this.k).payV2(this.a, true)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.v_.a.f.c_.a {
        public e(PlayPop playPop) {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public f(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            if (PlayPop.this.t < 20) {
                PlayPop.this.G0();
                PlayPop.j0(PlayPop.this);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            if (glide.w_.a.b.b.j().equals(data)) {
                return;
            }
            glide.w_.a.b.b.N(data);
            PlayPop.this.H0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<HuifuMiniappOrderStatusBean>> {
        public g(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            PlayPop.this.w = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HuifuMiniappOrderStatusBean> baseObjectResponse) {
            PlayPop.this.w = false;
            HuifuMiniappOrderStatusBean data = baseObjectResponse.getData();
            if (data == null || !data.isPaid()) {
                return;
            }
            PlayPop.this.D0(data.getOrderNo());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            PlayPop.this.w = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void a();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.six.common.base.BaseActivity, android.app.Activity] */
    public PlayPop(Context context) {
        super(context);
        this.q = new ArrayList();
        this.y = "member";
        var r0 = (BaseActivity) i();
        this.k = r0;
        Q(context.getResources().getColor(2131099698));
        W(80);
        P(true);
        T(true);
        this.llSelZfbPay.setVisibility(4);
        this.viewLine.setVisibility(4);
        this.llSelWxPay.setVisibility(4);
        glide.v_.a.g.b.a aVar = new glide.v_.a.g.b.a(r0, new b());
        this.n = aVar;
        aVar.h();
    }

    public static /* synthetic */ int j0(PlayPop playPop) {
        int i = playPop.t;
        playPop.t = i + 1;
        return i;
    }

    public final void A0(String str) {
        B0(str, "member");
    }

    public final void B0(String str, String str2) {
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
        req.path = "pages/huifu-entry/index?orderNo=" + Uri.encode(str) + "&orderType=" + Uri.encode(str2) + "&launchId=" + System.currentTimeMillis();
        req.miniprogramType = 0;
        if (!g2.sendReq(req)) {
            glide.w_.a.m.b.f("打开微信支付小程序失败，请稍后重试");
            return;
        }
        this.p = str;
        this.y = str2;
        this.v = true;
        this.x = System.currentTimeMillis();
        f();
    }

    public void C0(int i, int i2, @Nullable Intent intent) {
        if (i == glide.v_.a.e.a.d) {
            if (i2 == glide.v_.a.e.a.e || i2 == glide.v_.a.e.a.f413f) {
                glide.v_.a.a.f().d(this.n.i().toString(), new c());
            }
        }
    }

    public void D0(String str) {
        if (TextUtils.isEmpty(this.p) || !TextUtils.equals(this.p, str)) {
            return;
        }
        this.v = false;
        this.t = 0;
        G0();
    }

    public void E0(String str, String str2) {
        this.s = str2;
        new Thread(new d(str)).start();
    }

    public void F0(String str) {
        glide.w_.a.m.b.f(str);
    }

    public void G0() {
        if (this.tvPayNum == null) {
            return;
        }
        if (this.u) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(this.k.j()), new f(false));
        } else {
            H0();
        }
    }

    public void H0() {
        glide.w_.a.m.b.f("支付成功");
        h hVar = this.D;
        if (hVar != null) {
            hVar.a();
        }
    }

    public void I0(h hVar) {
        this.D = hVar;
    }

    public void J0(String str) {
        String k = glide.w_.a.m.c.k(Double.parseDouble(str));
        this.B = k;
        this.C = k;
        this.tvPayNum.setText(k);
    }

    public void K0(PayTgBean payTgBean) {
        this.E = payTgBean;
    }

    public void L0(PayVipBean payVipBean) {
        this.z = payVipBean;
    }

    public void M0(String str) {
        this.A = str;
        this.tvPlayTitle.setText(str);
    }

    public void N0(boolean z) {
        this.u = z;
    }

    public final void O0(PayTgBean payTgBean, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            jSONObject.put("total_fee", payTgBean.getPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payTgBean.getPrice());
            jSONObject.put("out_trade_no", payTgBean.getOrderNo());
            jSONObject.put("notify_url", payTgBean.getNotifyUrl());
            glide.w_.a.m.a.e("notify_url" + payTgBean.getNotifyUrl());
            jSONObject.put("package_name", this.k.getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.o = Double.parseDouble(this.n.j(jSONObject.toString()).getString("total_fee"));
            this.n.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void P0(PayVipBean payVipBean, String str, double d2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            if (this.l != 0 || d2 == 0.0d) {
                jSONObject.put("total_fee", payVipBean.getSumPrice());
            } else {
                double parseDouble = Double.parseDouble(payVipBean.getSumPrice()) - d2;
                if (parseDouble > 0.0d) {
                    jSONObject.put("total_fee", String.valueOf(parseDouble));
                    glide.w_.a.m.a.b("aaax", "支付的时候减免了_减免后价格sumPrice：" + parseDouble);
                } else {
                    jSONObject.put("total_fee", payVipBean.getSumPrice());
                }
            }
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean.getSumPrice());
            jSONObject.put("out_trade_no", payVipBean.getOrderNo());
            this.p = payVipBean.getOrderNo();
            jSONObject.put("notify_url", payVipBean.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean.getNotifyurl());
            jSONObject.put("package_name", this.k.getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.o = Double.parseDouble(this.n.j(jSONObject.toString()).getString("total_fee"));
            this.n.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a0() {
        super.a0();
        this.tvOfferNum.setVisibility(8);
        this.ivSelZfb.setImageResource(2131231240);
        this.tvYetSelZfb.setVisibility(0);
        this.tvYetSelWx.setVisibility(8);
        this.ivSelWx.setImageResource(2131231241);
        this.l = 0;
    }

    public View b() {
        View e2 = e(R.layout.pop_pay);
        ButterKnife.bind(this, e2);
        return e2;
    }

    @OnClick({R.id.ll_sel_zfb_pay, R.id.ll_sel_wx_pay, R.id.ll_pay})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131363275) {
            PayVipBean payVipBean = this.z;
            if (payVipBean != null) {
                if (this.l == 1) {
                    A0(payVipBean.getOrderNo());
                } else {
                    P0(payVipBean, this.A, this.m);
                }
            }
            PayTgBean payTgBean = this.E;
            if (payTgBean != null) {
                if (this.l == 1) {
                    B0(payTgBean.getOrderNo(), "team_material");
                    return;
                } else {
                    O0(payTgBean, this.A);
                    return;
                }
            }
            return;
        }
        if (id == 2131363430) {
            this.ivSelZfb.setImageResource(2131231241);
            this.tvYetSelZfb.setVisibility(8);
            this.tvYetSelWx.setVisibility(0);
            this.ivSelWx.setImageResource(2131231240);
            this.l = 1;
            this.tvPayNum.setText(this.B);
            return;
        }
        if (id != 2131363432) {
            return;
        }
        this.ivSelZfb.setImageResource(2131231240);
        this.tvYetSelZfb.setVisibility(0);
        this.tvYetSelWx.setVisibility(8);
        this.ivSelWx.setImageResource(2131231241);
        this.l = 0;
        this.tvPayNum.setText(this.C);
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void w0() {
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("ali_pay_jian");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new a());
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }

    public final void x0() {
        glide.v_.a.f.b_.b(this.s, new e(this));
    }

    public void y0() {
        if (!this.v || this.w || TextUtils.isEmpty(this.p) || System.currentTimeMillis() - this.x < 1000) {
            return;
        }
        this.w = true;
        HashMap hashMap = new HashMap();
        hashMap.put("orderNo", this.p);
        hashMap.put("orderType", this.y);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).k(hashMap).f(this.k.j()), new g(false));
    }

    public void z0() {
        this.m = 0.0d;
        glide.w_.a.m.a.b("aaax", "initOfferNum：" + this.m);
    }
}
