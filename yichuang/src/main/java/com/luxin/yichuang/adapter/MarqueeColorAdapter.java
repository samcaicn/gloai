package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MarqueeColorAdapter extends BaseRecyclerAdapter<String> {
    public int a;
    public int b;

    public MarqueeColorAdapter(@Nullable List<String> list) {
        super(R.layout.item_marquee_color, list);
        this.b = R.layout.item_marquee_color;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        baseViewHolder.getView(R.id.view_color).setBackgroundColor(Color.parseColor(str));
        if (this.b == 2131558705) {
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel);
            if (baseViewHolder.getAdapterPosition() != this.a) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            if (str.equals("#FFFFFF")) {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou);
            } else {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou_white);
            }
        }
    }
}
