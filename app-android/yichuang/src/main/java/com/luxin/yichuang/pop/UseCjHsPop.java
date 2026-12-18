package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjHsPop extends BasePopupWindow {
    public String k;

    @BindView(R.id.tv_hs)
    public TextView tvHs;

    public UseCjHsPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_use_cj_hs);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(String str) {
        this.k = str;
        this.tvHs.setText(str);
    }

    @OnClick({R.id.ll_copy_hs, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363082) {
            c.b(this.k);
        } else {
            if (id != 2131364579) {
                return;
            }
            f();
        }
    }
}
