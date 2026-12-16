package com.luxin.yichuang.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.six.common.base.BaseRecyclerAdapter;
import f.w.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncienAdapter extends BaseRecyclerAdapter<GameEntity> {
    public boolean a;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ancient_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_ancient_id);
        if (this.a) {
            textView.setTextColor(c.p(2131099827));
            textView2.setTextColor(c.p(2131099827));
        } else {
            textView.setTextColor(c.p(2131099803));
            textView2.setTextColor(c.p(2131099803));
        }
    }
}
