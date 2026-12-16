package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcColorAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public TcColorAdapter(@Nullable List<String> list) {
        super(R.layout.item_tc_color, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        baseViewHolder.getView(R.id.view_color).setBackgroundColor(Color.parseColor(str));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        View view = baseViewHolder.getView(R.id.view_white_frame);
        view.setVisibility(8);
        if (TextUtils.equals(str, this.a)) {
            imageView.setVisibility(0);
            if (str.equals("#FFFFFF")) {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou);
            } else {
                imageView.setImageResource(R.drawable.ic_marquee_selcolor_gou_white);
            }
        } else {
            imageView.setVisibility(8);
        }
        if (TextUtils.equals(str, "#000000")) {
            view.setVisibility(0);
        }
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
        notifyDataSetChanged();
    }
}
