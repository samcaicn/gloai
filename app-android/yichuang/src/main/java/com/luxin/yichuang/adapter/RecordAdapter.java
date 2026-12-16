package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public RecordAdapter(@Nullable List<String> list) {
        super(R.layout.item_kzq_record, list);
        this.a = "";
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_record_type);
        textView.setText(str);
        if (!TextUtils.isEmpty(this.a) && str.contains(this.a)) {
            textView.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        } else {
            textView.setBackgroundResource(R.drawable.shape_djw_no_sel_bg);
        }
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        if (TextUtils.equals(this.a, str)) {
            return;
        }
        this.a = str;
        notifyDataSetChanged();
    }
}
