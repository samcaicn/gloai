package com.luxin.yichuang.adapter;

import android.content.Context;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.i.d;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MarqueeTemplateInnerAdapter extends BaseRecyclerAdapter<String> implements d {
    public MarqueeTemplateInnerAdapter(@Nullable List<String> list, Context context) {
        super(R.layout.item_inner_marquee_template_item, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        baseViewHolder.setText(R.id.tv_content, str);
    }
}
