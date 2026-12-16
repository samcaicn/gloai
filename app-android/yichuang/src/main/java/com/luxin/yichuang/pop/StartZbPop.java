package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.PushStreamSettingsActivity;
import f.w.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StartZbPop extends BasePopupWindow {
    public Context k;

    @BindView(R.id.tv_btn_dy)
    public TextView tvBtnDy;

    @BindView(R.id.tv_btn_ks)
    public TextView tvBtnKs;

    @BindView(R.id.tv_btn_more)
    public TextView tvBtnMore;

    @BindView(R.id.tv_btn_sph)
    public TextView tvBtnSph;

    @BindView(R.id.tv_btn_xcx)
    public TextView tvBtnXcx;

    public View b() {
        View e = e(R.layout.pop_satrt_zb);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void e0() {
    }

    @OnClick({R.id.tv_close, R.id.tv_btn_dy, R.id.tv_btn_ks, R.id.tv_btn_pdd, R.id.tv_btn_sph, R.id.tv_btn_xcx, R.id.tv_btn_more})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_btn_dy /* 2131364452 */:
                PushStreamSettingsActivity.q0(this.k, 0);
                f();
                return;
            case R.id.tv_btn_ks /* 2131364471 */:
                PushStreamSettingsActivity.q0(this.k, 1);
                f();
                return;
            case R.id.tv_btn_more /* 2131364483 */:
                if (!b.s()) {
                    e0();
                    return;
                } else {
                    PushStreamSettingsActivity.q0(this.k, 5);
                    f();
                    return;
                }
            case R.id.tv_btn_pdd /* 2131364491 */:
                PushStreamSettingsActivity.q0(this.k, 2);
                f();
                return;
            case R.id.tv_btn_sph /* 2131364541 */:
                PushStreamSettingsActivity.q0(this.k, 3);
                f();
                return;
            case R.id.tv_btn_xcx /* 2131364556 */:
                if (!b.s()) {
                    e0();
                    return;
                } else {
                    PushStreamSettingsActivity.q0(this.k, 4);
                    f();
                    return;
                }
            case R.id.tv_close /* 2131364615 */:
                f();
                return;
            default:
                return;
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
