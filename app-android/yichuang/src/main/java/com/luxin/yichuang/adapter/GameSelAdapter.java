package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameSelAdapter extends BaseRecyclerAdapter<GameEntity> {
    public int a;

    public GameSelAdapter(int i, @Nullable List<GameEntity> list) {
        super(i, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_game_type);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_game_vip_need);
        View view = baseViewHolder.getView(R.id.view_game_use);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_game_name);
        imageView2.setVisibility(0);
        textView.setTextColor(c.p(2131099969));
        switch (gameEntity.getGameType()) {
            case 1:
            case 2:
                imageView.setImageResource(R.drawable.bg_game_type_ancient);
                imageView2.setImageResource(R.drawable.icon_yp_jp);
                textView.setText("穿越到古代");
                break;
            case 3:
                imageView.setImageResource(R.drawable.bg_game_type_height);
                imageView2.setImageResource(R.drawable.icon_vip_mark);
                textView.setText("测长大身高");
                break;
            case 4:
                imageView.setImageResource(R.drawable.bg_game_type_phone);
                imageView2.setImageResource(R.drawable.icon_pt_vip_tag);
                textView.setText("手机号估价");
                break;
            case 5:
                imageView.setImageResource(R.drawable.bg_game_type_one_gold);
                imageView2.setImageResource(R.drawable.icon_yp_jp);
                textView.setText("第一桶金");
                break;
            case 6:
                imageView.setImageResource(R.drawable.bg_game_type_delay_retire);
                imageView2.setImageResource(R.drawable.icon_vip_mark);
                textView.setText("退休年龄计算");
                break;
        }
        view.setVisibility(8);
        if (gameEntity.getGameType() == this.a) {
            view.setVisibility(0);
            textView.setTextColor(c.p(2131099838));
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
        notifyDataSetChanged();
    }
}
