package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FlowLayoutAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public FlowLayoutAdapter(@Nullable List<String> list) {
        super(R.layout.item_flow_layout, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_flow_content);
        textView.setText(str);
        textView.setBackgroundResource(R.drawable.shape_use_sel_tag_sel_un);
        textView.setTextColor(Color.parseColor("#6F768B"));
        if (TextUtils.equals(this.a, str)) {
            textView.setBackgroundResource(R.drawable.shape_use_sel_tag_sel);
            textView.setTextColor(Color.parseColor("#349EFD"));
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
