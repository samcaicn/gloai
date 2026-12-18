package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusControllerDataAdapter extends BaseRecyclerAdapter<BgBean.locusAnimBean> {
    public LocusControllerDataAdapter(@Nullable List<BgBean.locusAnimBean> list) {
        super(R.layout.item_locus_controller, list);
        c.i(60.0f);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.locusAnimBean locusanimbean) {
        View view = baseViewHolder.getView(R.id.view_time);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tag);
        view.setVisibility(0);
        if (baseViewHolder.getAdapterPosition() == 0) {
            view.setVisibility(8);
        }
        view.requestLayout();
        textView.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        if (locusanimbean.isSelTag()) {
            view.setBackgroundColor(Color.parseColor("#349EFD"));
            textView.setBackgroundResource(R.drawable.icon_locus_anim_time_cir_sel);
        } else {
            view.setBackgroundColor(Color.parseColor("#D4D3D9"));
            textView.setBackgroundResource(R.drawable.icon_locus_anim_time_cir_sel_un);
        }
    }
}
