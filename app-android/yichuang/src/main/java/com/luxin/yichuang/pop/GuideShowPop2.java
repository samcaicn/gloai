package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.r_.a.g.a;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop2 extends BasePopupWindow {

    @BindView(R.id.iv_show_zt)
    public ImageView ivShowZt;

    @BindView(R.id.view_zw)
    public View viewZw;

    public GuideShowPop2(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_guide_show2);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(boolean z) {
        if (z) {
            this.ivShowZt.setImageResource(R.drawable.icon_tier_toux_show);
        } else {
            this.ivShowZt.setImageResource(R.drawable.icon_tier_toux_hide);
        }
    }

    public void f0(int i) {
        int i2;
        if (a.a) {
            i2 = 0;
        } else {
            i2 = (c.x() - a.b) / 2;
            glide.w_.a.m.a.b("aaxx", "needAddHeight：" + i2);
        }
        if (i >= 0) {
            int i3 = c.i((i * 44) + 128) + i2;
            glide.w_.a.m.a.b("aaxx", "height：" + i3);
            this.viewZw.getLayoutParams().height = i3;
        }
    }

    @OnClick({R.id.tv_me_zd})
    public void onClick(View view) {
        if (view.getId() == 2131365038) {
            f();
        }
    }
}
