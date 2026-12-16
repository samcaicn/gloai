package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.six.common.base.BaseRecyclerAdapter;
import f.w.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameBankCardAdapter extends BaseRecyclerAdapter<GameEntity> {
    public boolean a;

    public GameBankCardAdapter(@Nullable List<GameEntity> list) {
        super(R.layout.item_game_bank_card, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_id_card);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bank_card_balance);
        if (this.a) {
            textView.setTextColor(c.p(2131099827));
            textView2.setTextColor(c.p(2131099827));
        } else {
            textView.setTextColor(c.p(2131099696));
            textView2.setTextColor(c.p(2131099696));
        }
        if (!TextUtils.isEmpty(gameEntity.getIdCard())) {
            textView.setText(gameEntity.getIdCard());
            textView2.setText(gameEntity.getBankCardBalance());
        } else {
            textView.setText("--");
            textView2.setText("--");
        }
    }

    public void b(boolean z) {
        this.a = z;
    }
}
