package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.bean.SkipWxBean;
import com.luxin.yichuang.net.requestBean.ServiceQRRequest;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import glide.r_.a.p.m;
import glide.w_.a.f.f_;
import glide.w_.a.g.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ContactServiceActivity extends MyActivity {
    public boolean i;

    @BindView(R.id.iv_service_qrcode)
    public ImageView ivServiceQRcode;
    public String j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (ContactServiceActivity.this.ivServiceQRcode == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "客服_内容：" + value123);
            ContactServiceActivity.this.j = value123;
            ContactServiceActivity contactServiceActivity = ContactServiceActivity.this;
            contactServiceActivity.l();
            glide.g_.a.b.w(contactServiceActivity).t(ContactServiceActivity.this.j).A0(ContactServiceActivity.this.ivServiceQRcode);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<ServiceQRBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ContactServiceActivity.this.o();
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ServiceQRBean> baseObjectResponse) {
            ContactServiceActivity.this.o();
            if (baseObjectResponse.getData() == null) {
                return;
            }
            ContactServiceActivity.this.L(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a(c cVar) {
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

        public c() {
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [com.luxin.yichuang.ui.act.ContactServiceActivity, android.content.Context, com.luxin.yichuang.app.MyActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            if (TextUtils.isEmpty(ContactServiceActivity.this.j)) {
                return;
            }
            var r0 = ContactServiceActivity.this;
            r0.M();
            m.c(r0, ContactServiceActivity.this.j, m.a() + "客服二维码.png", new a(this));
        }
    }

    public static void d0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ContactServiceActivity.class));
    }

    public static void e0(Context context, boolean z) {
        Intent intent = new Intent(context, (Class<?>) ContactServiceActivity.class);
        intent.putExtra("isOrDer", z);
        context.startActivity(intent);
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void L(ServiceQRBean serviceQRBean) {
        super.L(serviceQRBean);
        if (this.ivServiceQRcode == null) {
            return;
        }
        this.j = serviceQRBean.getKfUrl();
        glide.g_.a.b.w(this).t(this.j).A0(this.ivServiceQRcode);
    }

    public void c0() {
        B();
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P2(), new b());
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_contact_service;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
    }

    @OnClick({R.id.tv_skip_wx, R.id.tv_save})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131365280) {
            l();
            new glide.w_.a.g.c(this).b(new c(), "android.permission.WRITE_EXTERNAL_STORAGE");
            return;
        }
        if (id != 2131365401) {
            return;
        }
        SkipWxBean skipWxBean = new SkipWxBean();
        skipWxBean.setPhone(glide.w_.a.b.b.g());
        skipWxBean.setToWhere("../kefu/kefu");
        glide.w_.a.m.c.d(glide.w_.a.m.f.a(skipWxBean));
        IWXAPI g = CommonApp.g();
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = "gh_4a745bd43255";
        req.miniprogramType = 0;
        g.sendReq(req);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        new ServiceQRRequest().setType(1);
        if (!this.i) {
            c0();
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("vip_kf");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(j()), new a(false));
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        glide.w_.a.m.a.a("initView");
        this.e.setTitle("联系客服");
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getBooleanExtra("isOrDer", false);
    }
}
