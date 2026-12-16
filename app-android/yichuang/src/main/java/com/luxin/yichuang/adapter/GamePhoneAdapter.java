package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.six.common.base.BaseRecyclerAdapter;
import f.w.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GamePhoneAdapter extends BaseRecyclerAdapter<GameEntity> {
    public boolean a;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_phone);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_price);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_level);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_proposal);
        if (this.a) {
            textView.setTextColor(c.p(2131099798));
            textView2.setTextColor(c.p(2131099798));
            textView3.setTextColor(c.p(2131099798));
            textView4.setTextColor(c.p(2131099798));
        } else {
            textView.setTextColor(c.p(2131099806));
            textView2.setTextColor(c.p(2131099806));
            textView3.setTextColor(c.p(2131099806));
            textView4.setTextColor(c.p(2131099806));
        }
        if (!TextUtils.isEmpty(gameEntity.getPhoneNum())) {
            textView.setText(gameEntity.getPhoneNum());
            textView2.setText(gameEntity.getPhonePrice() + "元");
            textView3.setText(gameEntity.getPhoneLevel());
            textView4.setText(gameEntity.getPhoneProposal());
            return;
        }
        textView.setText("--");
        textView2.setText("--");
        textView3.setText("--");
        textView4.setText("--");
    }
}
