package com.luxin.yichuang.ui.act;

import android.text.TextUtils;
import android.view.View;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.PtVipBean;
import com.six.common.act.WebViewActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import f.w.a.f.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivationVipSelActivity extends MyActivity {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ActivationVipSelActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w.a.m.a.b("getConfigNew", "53客服_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            ?? r4 = ActivationVipSelActivity.this;
            r4.l();
            WebViewActivity.e0(r4, "智能客服", value123, false, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_activation_vip_sel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_help, R.id.fl_jh_vip_jhm, R.id.fl_jh_vip_ddh})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_jh_vip_ddh /* 2131362201 */:
                l();
                ActivationActivity.b0(this, 2);
                return;
            case R.id.fl_jh_vip_jhm /* 2131362202 */:
                l();
                ActivationActivity.b0(this, 1);
                return;
            case R.id.tv_help /* 2131364870 */:
                PtVipBean ptVipBean = new PtVipBean();
                ptVipBean.setKey123("53kf_url");
                f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean), new a());
                return;
            default:
                return;
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("激活VIP");
    }
}
