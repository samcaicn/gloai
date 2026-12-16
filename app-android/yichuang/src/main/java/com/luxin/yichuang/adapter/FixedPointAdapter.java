package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FixedPointAdapter extends BaseRecyclerAdapter<BgBean.locusAnimBean> {
    public FixedPointAdapter(@Nullable List<BgBean.locusAnimBean> list) {
        super(R.layout.item_fixed_point, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.locusAnimBean locusanimbean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tag_name);
        View view = baseViewHolder.getView(R.id.view_time);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tag);
        View view2 = baseViewHolder.getView(R.id.view_placeholder);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_tag_name);
        view2.setVisibility(8);
        view.setVisibility(8);
        if (baseViewHolder.getAdapterPosition() == 0) {
            view2.setVisibility(4);
            view.setVisibility(8);
        } else {
            view2.setVisibility(8);
            view.setVisibility(0);
        }
        if (locusanimbean.isSelTag()) {
            view.setBackgroundColor(Color.parseColor("#349EFD"));
            view2.setBackgroundColor(Color.parseColor("#349EFD"));
            frameLayout.setBackgroundResource(R.drawable.shape_fixed_point_sel);
            imageView.setImageResource(R.drawable.icon_locus_anim_time_cir_sel);
        } else {
            view.setBackgroundColor(Color.parseColor("#D4D3D9"));
            view2.setBackgroundColor(Color.parseColor("#D4D3D9"));
            frameLayout.setBackgroundResource(R.drawable.shape_fixed_point_sel_un);
            imageView.setImageResource(R.drawable.icon_locus_anim_time_cir_sel_un);
        }
        textView.setText("位置" + (baseViewHolder.getAdapterPosition() + 1));
    }
}
