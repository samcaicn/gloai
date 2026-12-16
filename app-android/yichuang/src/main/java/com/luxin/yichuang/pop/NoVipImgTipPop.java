package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.VipActivity;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoVipImgTipPop extends BasePopupWindow {

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_user_phone)
    public TextView tvUserPhone;

    public View b() {
        View e = e(R.layout.pop_no_vip_img_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.tv_skip_vip, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362404) {
            if (id != 2131365399) {
                return;
            }
            VipActivity.W0(i());
            f();
        }
        f();
    }
}
