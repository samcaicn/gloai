package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.g_.a.b;
import glide.g_.a.n.e;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantIsAddPop extends BasePopupWindow {

    @BindView(R.id.iv_template_cover)
    public ImageView ivTemplateCover;
    public View.OnClickListener k;
    public View.OnClickListener l;

    @BindView(R.id.tv_add)
    public TextView tvAdd;

    @BindView(2131365057)
    public TextView tvName;

    public PendantIsAddPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        l().setFocusable(false);
    }

    public View b() {
        View e = e(R.layout.pop_pendant_is_add);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(View.OnClickListener onClickListener) {
        this.l = onClickListener;
    }

    public void f0(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    public void g0(PendantCustomEntity pendantCustomEntity) {
        this.tvName.setText(pendantCustomEntity.getPendantName());
        if (!pendantCustomEntity.isSvga()) {
            b.t(i()).t(pendantCustomEntity.getPendantBgPath()).q0(new e().Z(2131232369).i(2131232369)).A0(this.ivTemplateCover);
        } else if (TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
            this.ivTemplateCover.setImageResource(R.drawable.icon_svga_cover);
        } else {
            b.t(i()).t(pendantCustomEntity.getThumbnailUrl()).q0(new e().Z(2131232369).i(2131232369)).A0(this.ivTemplateCover);
        }
    }

    public void h0(String str) {
        this.tvAdd.setText(str);
    }

    @OnClick({R.id.tv_close, 2131364579, R.id.tv_add})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364289) {
            View.OnClickListener onClickListener = this.k;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            f();
            return;
        }
        if (id != 2131364579) {
            if (id != 2131364615) {
                return;
            }
            f();
        } else {
            View.OnClickListener onClickListener2 = this.l;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
            f();
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
