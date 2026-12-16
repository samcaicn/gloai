package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.SearchGcBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SearchGcAdapter extends BaseRecyclerAdapter<SearchGcBean> {
    public String a;

    public SearchGcAdapter(@Nullable List<SearchGcBean> list) {
        super(R.layout.item_search_gc, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, SearchGcBean searchGcBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_position);
        TextView textView2 = (TextView) baseViewHolder.getView(2131365057);
        String str = "" + (baseViewHolder.getAdapterPosition() + 1);
        if (baseViewHolder.getAdapterPosition() < 9) {
            str = "0" + str;
        }
        textView.setText(str);
        String gcTitle = searchGcBean.getGcTitle();
        textView2.setText(gcTitle);
        if (TextUtils.isEmpty(this.a)) {
            return;
        }
        SpannableString spannableString = new SpannableString(gcTitle);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#349EFD"));
        int indexOf = gcTitle.indexOf(this.a);
        int length = this.a.length() + indexOf;
        if (indexOf < 0 || length > gcTitle.length()) {
            return;
        }
        spannableString.setSpan(foregroundColorSpan, indexOf, length, 17);
        textView2.setText(spannableString);
    }

    public void b(String str) {
        this.a = str;
    }
}
