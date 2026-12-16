package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WeekAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public WeekAdapter(@Nullable List<String> list) {
        super(R.layout.item_week, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_week_num);
        View view = baseViewHolder.getView(2131365774);
        textView.setText(str);
        view.setVisibility(4);
        if (TextUtils.equals(str, this.a)) {
            view.setVisibility(0);
        }
    }

    public void b(String str) {
        this.a = str;
        notifyDataSetChanged();
    }
}
