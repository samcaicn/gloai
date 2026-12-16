package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PmBjColorAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public PmBjColorAdapter(@Nullable List<String> list) {
        super(R.layout.item_pm_bz_color, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        baseViewHolder.getView(R.id.view_color).setBackgroundColor(Color.parseColor(str));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        if (TextUtils.equals(str, this.a)) {
            imageView.setVisibility(0);
            if (str.equals("#FFFFFF")) {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou);
                return;
            } else {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou_white);
                return;
            }
        }
        imageView.setVisibility(8);
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
    }
}
