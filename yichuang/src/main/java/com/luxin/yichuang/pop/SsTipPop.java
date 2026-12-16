package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SsTipPop extends BasePopupWindow {
    public SsTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_ss);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.tv_i_know, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            f();
        } else {
            if (id != 2131364889) {
                return;
            }
            f();
        }
    }
}
