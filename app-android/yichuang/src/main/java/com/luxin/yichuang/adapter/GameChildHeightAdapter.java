package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.six.common.base.BaseRecyclerAdapter;
import f.w.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameChildHeightAdapter extends BaseRecyclerAdapter<GameEntity> {
    public boolean a;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_sex);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_bb_height);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_mm_height);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_test_height);
        if (this.a) {
            textView.setTextColor(c.p(2131099825));
            textView2.setTextColor(c.p(2131099825));
            textView3.setTextColor(c.p(2131099825));
            textView4.setTextColor(c.p(2131099825));
            textView5.setTextColor(c.p(2131099825));
        } else {
            textView.setTextColor(c.p(2131099696));
            textView2.setTextColor(c.p(2131099696));
            textView3.setTextColor(c.p(2131099696));
            textView4.setTextColor(c.p(2131099696));
            textView5.setTextColor(c.p(2131099696));
        }
        if (!TextUtils.isEmpty(gameEntity.getName())) {
            textView.setText(gameEntity.getName());
            textView2.setText(gameEntity.getSex());
            textView3.setText(gameEntity.getBbHeight());
            textView4.setText(gameEntity.getMmHeight());
            textView5.setText(gameEntity.getTestHeight());
            return;
        }
        textView.setText("--");
        textView2.setText("--");
        textView3.setText("--");
        textView4.setText("--");
        textView5.setText("--");
    }
}
