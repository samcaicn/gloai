package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.i.b.a;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmTipPop extends BasePopupWindow {
    public a k;

    public LoginSetMmTipPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_login_set_mm_tip_layout);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364299})
    public void onClick(View view) {
        if (view.getId() != 2131364299) {
            return;
        }
        a aVar = this.k;
        if (aVar != null) {
            aVar.affirm();
        }
        f();
    }
}
