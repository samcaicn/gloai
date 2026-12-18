package com.luxin.yichuang.pop;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop3 extends BasePopupWindow {

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_move_jt)
    public ImageView ivMoveJt;

    public GuideShowPop3(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_guide_show3);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(BgBean.RelevancePendantBean relevancePendantBean) {
        if (relevancePendantBean.isSvga()) {
            if (!TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
                b.t(i()).t(relevancePendantBean.getThumbnailUrl()).Z(2131232369).i(2131232369).A0(this.ivCover);
            } else {
                this.ivCover.setImageResource(R.drawable.icon_svga_cover);
            }
        } else {
            b.t(i()).t(relevancePendantBean.getPendantBgPath()).Z(2131232369).i(2131232369).A0(this.ivCover);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ivMoveJt, "translationX", 0.0f, -100.0f, 0.0f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        ofFloat.start();
    }

    @OnClick({R.id.tv_me_zd})
    public void onClick(View view) {
        if (view.getId() == 2131365038) {
            f();
        }
    }
}
