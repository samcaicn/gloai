package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class KtReinforcePop extends BasePopupWindow {

    @BindView(R.id.iv_kqs_tip)
    public ImageView ivKqsTip;

    @BindView(R.id.tv_wlm_tip)
    public TextView tvWlmTip;

    public KtReinforcePop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099699));
        N(false);
        l().setFocusable(false);
        U(false);
    }

    public View b() {
        View e = e(R.layout.pop_kt_reinforce);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0() {
        this.ivKqsTip.setVisibility(8);
        this.tvWlmTip.setVisibility(0);
    }

    public void f0(String str) {
        this.tvWlmTip.setText(str);
        this.ivKqsTip.setVisibility(8);
        this.tvWlmTip.setVisibility(0);
    }

    @OnClick({2131364579})
    public void onClick(View view) {
        if (view.getId() != 2131364579) {
            return;
        }
        f();
    }
}
