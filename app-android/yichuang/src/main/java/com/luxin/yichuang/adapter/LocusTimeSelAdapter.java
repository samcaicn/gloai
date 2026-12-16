package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusTimeSelAdapter extends BaseRecyclerAdapter<String> {
    public LocusTimeSelAdapter(@Nullable List<String> list) {
        super(R.layout.item_locus_time_sel, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_time_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_time_s);
        textView.setVisibility(0);
        textView2.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(4);
            textView2.setVisibility(4);
        }
        if (TextUtils.equals(str, "按素材时长")) {
            textView2.setVisibility(4);
        }
        textView.setText(str);
    }
}
