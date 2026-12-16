package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierAddEndPop extends BasePopupWindow {
    public View.OnClickListener k;
    public View.OnClickListener l;

    @BindView(R.id.tv_tier_name)
    public TextView tvTierName;

    public TierAddEndPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_tier_add_end);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    public void f0(View.OnClickListener onClickListener) {
        this.l = onClickListener;
    }

    public void g0(String str) {
        this.tvTierName.setText(str);
    }

    @OnClick({2131364299, R.id.tv_tier_delete, 2131362404})
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        int id = view.getId();
        if (id == 2131364299) {
            View.OnClickListener onClickListener2 = this.k;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
        } else if (id == 2131365508 && (onClickListener = this.l) != null) {
            onClickListener.onClick(view);
        }
        f();
    }
}
