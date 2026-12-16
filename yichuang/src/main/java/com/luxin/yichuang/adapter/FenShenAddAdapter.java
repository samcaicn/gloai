package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenAddAdapter extends BaseRecyclerAdapter<FenShenEntity> {
    public FenShenAddAdapter(@Nullable List<FenShenEntity> list) {
        super(R.layout.item_fen_shen2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FenShenEntity fenShenEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_fen_shen_type);
        ((TextView) baseViewHolder.getView(R.id.tv_fen_shen_name)).setText(fenShenEntity.getFenShenName());
        imageView.setVisibility(0);
        switch (fenShenEntity.getFenShenType()) {
            case 1:
                imageView.setImageResource(R.drawable.icon_fen_shen_mirror_x);
                return;
            case 2:
                imageView.setImageResource(R.drawable.icon_fen_shen_left_right);
                return;
            case 3:
                imageView.setImageResource(R.drawable.icon_fen_shen_left_back);
                return;
            case 4:
                imageView.setImageResource(R.drawable.icon_fen_shen_right_back);
                return;
            case 5:
                imageView.setImageResource(R.drawable.icon_fen_shen_hy);
                return;
            case 6:
                imageView.setImageResource(R.drawable.icon_fen_shen_left_top_hy);
                return;
            case 7:
                imageView.setImageResource(R.drawable.icon_fen_shen_right_top_hy);
                return;
            case 8:
                imageView.setImageResource(R.drawable.icon_fen_shen_zdy);
                return;
            case 9:
                imageView.setImageResource(R.drawable.icon_fen_shen_left_middle_right);
                return;
            case 10:
                imageView.setImageResource(R.drawable.icon_fen_shen_left_middle_right_hy);
                return;
            default:
                return;
        }
    }
}
