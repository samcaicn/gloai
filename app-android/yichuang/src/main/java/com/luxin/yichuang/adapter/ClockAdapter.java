package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.g.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockAdapter extends BaseRecyclerAdapter<ClockEntity> {
    public ClockEntity a;

    public ClockAdapter(@Nullable List<ClockEntity> list) {
        super(R.layout.item_clock, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ClockEntity clockEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_clock_bg);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_use);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_clock_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_sel_no_clock);
        frameLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        imageView2.setVisibility(0);
        ClockEntity clockEntity2 = this.a;
        if (clockEntity2 != null && TextUtils.equals(clockEntity2.getClockName(), clockEntity.getClockName())) {
            frameLayout.setVisibility(0);
        }
        String clockName = clockEntity.getClockName();
        textView.setText(clockName);
        if (TextUtils.equals(clockName, "不使用时钟")) {
            frameLayout2.setVisibility(0);
            if (this.a == null) {
                frameLayout.setVisibility(0);
            }
        } else {
            imageView.setImageResource(b.d().b(clockName));
        }
        if (TextUtils.equals(clockName, "无边框白字") || TextUtils.equals(clockName, "无边框黑字")) {
            imageView2.setVisibility(8);
        }
        if (TextUtils.equals(clockName, "常规-蓝色") || TextUtils.equals(clockName, "常规-金属")) {
            imageView2.setImageResource(R.drawable.icon_pt_vip_mark_tag);
        } else {
            imageView2.setImageResource(2131232048);
        }
        boolean z = glide.w_.a.b.b.a_;
    }

    public ClockEntity b() {
        return this.a;
    }

    public void c(ClockEntity clockEntity) {
        this.a = clockEntity;
        notifyDataSetChanged();
    }
}
