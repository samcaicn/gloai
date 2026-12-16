package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import f.g.a.b;
import f.g.a.j.k.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatBgAdapter extends BaseQuickAdapter<BgBean, BaseViewHolder> {
    public Context a;
    public String b;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365518);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_kt_type);
        if (bgBean.isSel()) {
            baseViewHolder.getAdapterPosition();
            if (!TextUtils.isEmpty(this.b)) {
                textView2.setText(this.b);
            }
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            textView2.setVisibility(0);
            baseViewHolder.getView(R.id.iv_current_bg).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
            if (bgBean.getBgType() == 2) {
                baseViewHolder.getView(R.id.fl_play).setVisibility(0);
            } else {
                baseViewHolder.getView(R.id.fl_play).setVisibility(8);
            }
            if (bgBean.getBgType() == 2) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        } else {
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            textView2.setVisibility(8);
            baseViewHolder.getView(R.id.iv_current_bg).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
            baseViewHolder.getView(R.id.fl_play).setVisibility(8);
            textView.setVisibility(8);
        }
        b.u(this.a).t(bgBean.getBgThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).g(h.d).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
        baseViewHolder.setText(R.id.tv_bottom_name, bgBean.getBgName());
    }
}
