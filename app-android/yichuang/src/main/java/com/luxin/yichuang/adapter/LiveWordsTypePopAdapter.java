package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveWordsTypeBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveWordsTypePopAdapter extends BaseRecyclerAdapter<LiveWordsTypeBean> {
    public LiveWordsTypePopAdapter(@Nullable List<LiveWordsTypeBean> list) {
        super(R.layout.item_live_words_type_pop, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveWordsTypeBean liveWordsTypeBean) {
        ((TextView) baseViewHolder.getView(2131365531)).setText(liveWordsTypeBean.getWordsTypeName());
    }

    public void b(int i) {
    }
}
