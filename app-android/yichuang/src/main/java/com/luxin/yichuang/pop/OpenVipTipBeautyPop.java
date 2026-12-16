package com.luxin.yichuang.pop;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.ActivationActivity;
import com.luxin.yichuang.ui.act.VipActivity;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OpenVipTipBeautyPop extends BasePopupWindow {
    public View b() {
        View e = e(R.layout.pop_open_vip_beauty_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({2131364299, 2131364579, R.id.ll_activation})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131362934) {
            ActivationActivity.b0(i(), 1);
        } else if (id == 2131364299) {
            VipActivity.W0(i());
        }
        f();
    }
}
