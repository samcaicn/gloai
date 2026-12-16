package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.FloatTitleTabBean;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatTitleTabAdapter extends BaseQuickAdapter<FloatTitleTabBean, BaseViewHolder> {
    public FloatTitleTabAdapter(List<FloatTitleTabBean> list) {
        super(R.layout.item_float_title_tab, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FloatTitleTabBean floatTitleTabBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        textView.setText(floatTitleTabBean.getTitleName());
        if (floatTitleTabBean.isSelect()) {
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            textView.setBackgroundResource(R.drawable.shape_float_title_selector);
        } else {
            textView.setTextColor(Color.parseColor("#E1E0E4"));
            textView.setBackgroundResource(R.drawable.ic_float_title_tab_bg);
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_container);
        if (floatTitleTabBean.isShow()) {
            linearLayout.getLayoutParams().height = -2;
            linearLayout.getLayoutParams().width = -2;
            linearLayout.setVisibility(0);
        } else {
            linearLayout.getLayoutParams().height = 0;
            linearLayout.getLayoutParams().width = 0;
            linearLayout.setVisibility(8);
        }
    }
}
