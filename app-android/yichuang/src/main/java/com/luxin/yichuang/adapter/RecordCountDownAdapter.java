package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordCountDownAdapter extends BaseRecyclerAdapter<String> {
    public int a;

    public RecordCountDownAdapter(@Nullable List<String> list) {
        super(R.layout.item_record_count_down, list);
        this.a = 1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_is_sel);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_sel_count_down);
        textView.setText(str);
        if (baseViewHolder.getAdapterPosition() == this.a) {
            imageView.setVisibility(0);
            textView.setTextColor(Color.parseColor("#36A0FD"));
            textView.setTextSize(15.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            return;
        }
        imageView.setVisibility(8);
        textView.setTextColor(Color.parseColor("#444444"));
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.defaultFromStyle(0));
    }

    public void b(int i) {
        this.a = i;
    }
}
