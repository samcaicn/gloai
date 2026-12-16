package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.UseCjDetailBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjJcAdapter extends BaseRecyclerAdapter<UseCjDetailBean.Course> {
    public UseCjJcAdapter(@Nullable List<UseCjDetailBean.Course> list) {
        super(R.layout.item_use_cj_jc, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, UseCjDetailBean.Course course) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_jc_text);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        textView.setText(course.getTitle());
        textView2.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
    }
}
