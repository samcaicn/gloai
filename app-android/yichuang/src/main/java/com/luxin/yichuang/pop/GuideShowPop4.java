package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop4 extends BasePopupWindow {

    @BindView(R.id.iv_cj_cover)
    public ImageView ivCjCover;

    @BindView(R.id.tv_cj_name)
    public TextView tvCjName;

    public GuideShowPop4(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_guide_show4);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(BgBean bgBean) {
        b.t(i()).t(bgBean.getBgPath()).Z(2131232369).i(2131232369).A0(this.ivCjCover);
        this.tvCjName.setText(bgBean.getBgName());
    }

    @OnClick({R.id.iv_zd, R.id.fl_frame})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362190 || id == 2131362910) {
            f();
        }
    }
}
