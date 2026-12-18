package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.i.b.a;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StartZbTipPop extends BasePopupWindow {
    public a k;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(2131365528)
    public TextView tvTipContent;

    public StartZbTipPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_start_zb_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    public void f0(CharSequence charSequence) {
        this.tvTipContent.setText(charSequence);
    }

    @OnClick({2131364299, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            a aVar = this.k;
            if (aVar != null) {
                aVar.affirm();
            }
            f();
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
