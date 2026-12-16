package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameGoldAdapter extends BaseRecyclerAdapter<String> {
    public GameGoldAdapter(@Nullable List<String> list) {
        super(R.layout.item_game_one_gold, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_end_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_num);
        String[] split = str.split("_");
        if (split.length == 2) {
            textView.setText(split[0]);
            textView2.setText(split[1]);
        }
    }
}
