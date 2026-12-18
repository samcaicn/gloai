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
public class CopyLinkPop extends BasePopupWindow {

    @BindView(R.id.tv_link)
    public TextView tvLink;

    public CopyLinkPop(Context context, String str) {
        super(context);
        W(17);
        P(false);
        T(true);
        Q(context.getResources().getColor(2131099699));
        N(false);
        l().setFocusable(false);
        U(false);
        this.tvLink.setText(str);
    }

    public View b() {
        View e = e(R.layout.pop_copy_link);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.iv_copy})
    public void onClick(View view) {
        if (view.getId() != 2131362414) {
            return;
        }
        c.b(this.tvLink.getText().toString());
        f();
    }
}
