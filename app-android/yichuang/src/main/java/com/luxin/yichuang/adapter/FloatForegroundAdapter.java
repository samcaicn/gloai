package com.luxin.yichuang.adapter;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatForegroundAdapter extends BaseQuickAdapter<BgBean.ProductBean, BaseViewHolder> {
    public Context a;

    public FloatForegroundAdapter(List<BgBean.ProductBean> list, Context context) {
        super(R.layout.item_float_foreground, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.ProductBean productBean) {
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_play);
        if (productBean.isSel()) {
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            baseViewHolder.getView(R.id.tv_current_bg).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
            if (productBean.getProductType() == 2) {
                frameLayout.setVisibility(0);
            } else {
                frameLayout.setVisibility(8);
            }
        } else {
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            baseViewHolder.getView(R.id.tv_current_bg).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
            frameLayout.setVisibility(8);
        }
        b.u(this.a).t(productBean.getForegroundThumbnailUrl()).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
        baseViewHolder.setText(R.id.tv_bottom_name, productBean.getName());
    }
}
