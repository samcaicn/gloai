package com.luxin.yichuang.adapter;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenDetailsAdapter extends BaseRecyclerAdapter<LiveTaibenBean.WordsBean> {
    public TaibenDetailsAdapter(@Nullable List<LiveTaibenBean.WordsBean> list) {
        super(R.layout.item_taiben_details, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveTaibenBean.WordsBean wordsBean) {
        baseViewHolder.setText(2131365531, wordsBean.getWordsName());
        baseViewHolder.setText(R.id.tv_content, wordsBean.getContent());
    }
}
