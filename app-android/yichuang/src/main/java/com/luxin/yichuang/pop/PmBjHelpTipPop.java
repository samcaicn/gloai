package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.i.b.a;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PmBjHelpTipPop extends BasePopupWindow {
    public a k;

    public PmBjHelpTipPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_pm_bj_help_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({R.id.ll_affirm, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362954) {
            a aVar = this.k;
            if (aVar != null) {
                aVar.affirm();
                return;
            }
            return;
        }
        if (id != 2131364579) {
            return;
        }
        a aVar2 = this.k;
        if (aVar2 != null) {
            aVar2.cancel();
        }
        f();
    }
}
