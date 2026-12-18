package com.luxin.yichuang.app;

import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.TextView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveDrainageBean;
import com.luxin.yichuang.bean.RegisterCodeInfoBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.luxin.yichuang.net.requestBean.WechatBindRequest;
import com.luxin.yichuang.ui.act.BindActivity;
import com.luxin.yichuang.ui.act.BindWxValidateActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserInfoBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.WechatOpenIdBean;
import com.six.common.bean.WechatUserInfoBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.PhoneLoginRequest;
import com.six.common.net.requestBean.WechatLoginRequest;
import com.six.common.pop.TipPop;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import glide.r_.a.d.a1;
import glide.r_.a.d.d0;
import k.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyActivity extends BaseActivity {
    public boolean g = true;
    public CountDownTimer h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends CountDownTimer {
        public final /* synthetic */ TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, long j2, TextView textView) {
            super(j, j2);
            this.a = textView;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            MyActivity.this.g = true;
            this.a.setText("获取验证码");
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            this.a.setText((j / 1000) + "s重新获取");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ TextView d;

        public b(TextView textView) {
            this.d = textView;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MyActivity myActivity = MyActivity.this;
            myActivity.g = true;
            myActivity.h.cancel();
            this.d.setText("获取验证码");
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MyActivity.this.Q(false);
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
            MyActivity.this.Q(true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MyActivity.this.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<String>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            if (MyActivity.this.isFinishing() || baseObjectResponse.getData() == null || glide.w_.a.b.b.b().equals(baseObjectResponse.getData())) {
                return;
            }
            glide.w_.a.b.b.G(baseObjectResponse.getData());
            MyActivity.this.Q(true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements l<WechatOpenIdBean> {
        public e() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(WechatOpenIdBean wechatOpenIdBean) {
            MyActivity.this.R(wechatOpenIdBean);
        }

        public void onComplete() {
        }

        public void onError(Throwable th) {
            MyActivity.this.o();
        }

        public void onSubscribe(k.a.q.b bVar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements l<WechatUserInfoBean> {
        public f() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(WechatUserInfoBean wechatUserInfoBean) {
            MyActivity.this.Y(wechatUserInfoBean);
        }

        public void onComplete() {
        }

        public void onError(Throwable th) {
            MyActivity.this.o();
        }

        public void onSubscribe(k.a.q.b bVar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<UserInfoBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TipPop tipPop = new TipPop(glide.w_.a.b.c.i().j());
            tipPop.q0("绑定失败");
            tipPop.l0(str);
            tipPop.m0(R.color.bg_F94F4F);
            tipPop.g0();
            tipPop.r0();
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserInfoBean> baseObjectResponse) {
            UserInfoBean data = baseObjectResponse.getData();
            if (data == null || data.getUserInfo() == null) {
                glide.w_.a.m.b.f("微信绑定失败,请重试！");
                return;
            }
            glide.w_.a.m.b.f("微信绑定成功");
            glide.w_.a.b.b.O(baseObjectResponse.getData().getUser_token());
            glide.w_.a.b.b.N(baseObjectResponse.getData().getUserInfo());
            glide.w_.a.b.b.L(data.getUseCdk());
            MyActivity.this.W();
            q.a.a.c.c().l(new a1(1));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.c("onSuccessNoData:" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<UserInfoBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
            glide.w_.a.b.b.D();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserInfoBean> baseObjectResponse) {
            UserInfoBean data = baseObjectResponse.getData();
            if (data == null || data.getUserInfo() == null) {
                glide.w_.a.m.b.f("登录失败,请重试！");
                return;
            }
            glide.w_.a.m.a.c("user:" + baseObjectResponse.getData().getUserInfo().toString());
            glide.w_.a.m.b.f("微信登录成功");
            glide.w_.a.b.b.O(baseObjectResponse.getData().getUser_token());
            glide.w_.a.b.b.L(data.getUseCdk());
            MyActivity.this.Z(baseObjectResponse.getData().getUserInfo());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<LiveDrainageBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveDrainageBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null || baseObjectResponse.getData().getSumNumber() == 0) {
                return;
            }
            MyActivity.this.O(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<UserInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                MyActivity.this.V();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public j() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.app.MyActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError:" + str);
            if (TextUtils.isEmpty(str) || !(str.contains("未注册") || str.contains("未设置密码"))) {
                glide.w_.a.m.b.f(str);
                return;
            }
            var r1 = MyActivity.this;
            r1.l();
            TipPop tipPop = new TipPop(r1);
            tipPop.l0("该手机号未注册，第一次请用验证码登录");
            if (str.contains("未设置密码")) {
                tipPop.l0("该手机号暂未设置密码，请先设置密码，或者使用验证码登录");
            }
            tipPop.p0(new a());
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("用验证码登录");
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserInfoBean> baseObjectResponse) {
            UserInfoBean data = baseObjectResponse.getData();
            if (data == null || data.getUserInfo() == null) {
                glide.w_.a.m.b.f("登录失败,请重试！");
                return;
            }
            glide.w_.a.b.b.O(data.getUser_token());
            glide.w_.a.b.b.L(data.getUseCdk());
            glide.w_.a.b.b.M(data.getUserInfo().getId());
            MyActivity.this.T(data.getUserInfo());
            q.a.a.c.c().l(new d0(data.getUserInfo()));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<RegisterCodeInfoBean>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("checkRegisterCode onError:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<RegisterCodeInfoBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据异常!");
            } else {
                MyActivity.this.I(baseObjectResponse.getData());
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.c("checkRegisterCode onSuccessNoData:" + str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void G() {
        glide.w_.a.m.a.c("bindService");
        ((MyApp) getApplication()).n();
    }

    public void H(SYLoginRequest sYLoginRequest) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).Q(sYLoginRequest), new k());
    }

    public void I(RegisterCodeInfoBean registerCodeInfoBean) {
    }

    public void J(String str) {
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.b) glide.w_.a.f.j_.a.a().b(glide.w_.a.f.g_.b.class)).a(glide.w_.a.b.a.k, glide.w_.a.b.a.l, str, "authorization_code").f(j()), new e());
    }

    public void K() {
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).c(), new d());
    }

    public void L(ServiceQRBean serviceQRBean) {
    }

    public MyActivity M() {
        return this;
    }

    public void N() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).c2(), new i());
    }

    public void O(LiveDrainageBean liveDrainageBean) {
    }

    public void P() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(j()), new c(false));
    }

    public void Q(boolean z) {
    }

    public final void R(WechatOpenIdBean wechatOpenIdBean) {
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.b) glide.w_.a.f.j_.a.a().b(glide.w_.a.f.g_.b.class)).b(wechatOpenIdBean.getAccess_token(), wechatOpenIdBean.getOpenid()).f(j()), new f());
    }

    public void S(SYLoginRequest sYLoginRequest) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).j0(sYLoginRequest), new j());
    }

    public void T(UserBean userBean) {
    }

    public void U(String str, TextView textView) {
        this.g = false;
        a aVar = new a(60000L, 200L, textView);
        this.h = aVar;
        aVar.start();
        PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
        phoneLoginRequest.setPhone(str);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).h(phoneLoginRequest), new b(textView));
    }

    public void V() {
    }

    public void W() {
    }

    public void X() {
        IWXAPI g2 = CommonApp.g();
        if (!g2.isWXAppInstalled()) {
            glide.w_.a.m.b.f("未安装微信，无法登录");
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "skit_wx_login";
        g2.sendReq(req);
    }

    public void Y(WechatUserInfoBean wechatUserInfoBean) {
        if (TextUtils.isEmpty(wechatUserInfoBean.getOpenid())) {
            return;
        }
        if (!glide.w_.a.b.c.i().c(BindActivity.class) && !glide.w_.a.b.c.i().c(BindWxValidateActivity.class)) {
            glide.w_.a.m.a.c("wechatLogin");
            WechatLoginRequest wechatLoginRequest = new WechatLoginRequest();
            wechatLoginRequest.setHeadImage(wechatUserInfoBean.getHeadimgurl());
            wechatLoginRequest.setName(wechatUserInfoBean.getNickname());
            wechatLoginRequest.setOpenid(wechatUserInfoBean.getOpenid());
            wechatLoginRequest.setSex(wechatUserInfoBean.getSex() != 1 ? "女" : "男");
            wechatLoginRequest.setUnionid(wechatUserInfoBean.getUnionid());
            glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).l(wechatLoginRequest).f(j()), new h());
            return;
        }
        glide.w_.a.m.a.c("wechatBind");
        WechatBindRequest wechatBindRequest = new WechatBindRequest();
        if (!TextUtils.isEmpty(glide.w_.a.b.b.i())) {
            wechatBindRequest.setId(Integer.parseInt(glide.w_.a.b.b.i()));
        }
        wechatBindRequest.setHeadImage(wechatUserInfoBean.getHeadimgurl());
        wechatBindRequest.setName(wechatUserInfoBean.getNickname());
        wechatBindRequest.setOpenid(wechatUserInfoBean.getOpenid());
        wechatBindRequest.setSex(wechatUserInfoBean.getSex() != 1 ? "女" : "男");
        wechatBindRequest.setUnionid(wechatUserInfoBean.getUnionid());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).d0(wechatBindRequest).f(j()), new g());
    }

    public void Z(UserBean userBean) {
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return 0;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
    }
}
