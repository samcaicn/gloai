package com.luxin.yichuang.pop;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelTcModePop extends BasePopupWindow {
    public View.OnClickListener k;

    public View b() {
        View e = e(R.layout.pop_sel_tc_mode);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f() {
        super.f();
    }

    @OnClick({R.id.ll_tc_zn_tc_pop, R.id.ll_tc_ys_tc_pop, R.id.iv_close_pop})
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        f();
    }
}
