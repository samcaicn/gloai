package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PtVipBean;
import com.six.common.act.WebViewActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YqPtVipTipPop extends BasePopupWindow {
    public glide.w_.a.i.b.a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "会员权益对比_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            WebViewActivity.d0(YqPtVipTipPop.this.i(), "会员权益对比", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public YqPtVipTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_yq_pt_vip_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(glide.w_.a.i.b.a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364299, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("quanyiduibi_yc");
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new a());
        } else {
            if (id != 2131364579) {
                return;
            }
            glide.w_.a.i.b.a aVar = this.k;
            if (aVar != null) {
                aVar.cancel();
            }
            f();
        }
    }
}
