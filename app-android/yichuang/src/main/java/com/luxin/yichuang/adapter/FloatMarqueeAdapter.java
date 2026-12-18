package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import glide.r_.a.p.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatMarqueeAdapter extends BaseQuickAdapter<MarqueeTemplateBean, BaseViewHolder> {
    public boolean a;

    public FloatMarqueeAdapter(List<MarqueeTemplateBean> list) {
        super(R.layout.item_float_marquee, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MarqueeTemplateBean marqueeTemplateBean) {
        baseViewHolder.setText(R.id.tv_template_name, marqueeTemplateBean.getTemplateName());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_btn_use);
        if (this.a) {
            if (marqueeTemplateBean.isSel()) {
                textView.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 14.0f)).setSolidColor(Color.parseColor("#2B2449")).build());
                textView.setText("使用中");
                return;
            } else {
                textView.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 14.0f)).setSolidColor(Color.parseColor("#A751FF")).build());
                textView.setText("使用");
                return;
            }
        }
        textView.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 14.0f)).setSolidColor(Color.parseColor("#A751FF")).build());
        textView.setText("使用");
    }

    public void b(boolean z) {
        this.a = z;
        notifyDataSetChanged();
    }
}
