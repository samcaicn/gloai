package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantNetTypeAdapter extends BaseRecyclerAdapter<String> {
    public int a;

    public AddPendantNetTypeAdapter(@Nullable List<String> list) {
        super(R.layout.item_add_pendant_net_type, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        View view = baseViewHolder.getView(R.id.view_sel);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        textView.setText(str);
        frameLayout.setBackgroundColor(c.p(2131099969));
        textView.setTextColor(Color.parseColor("#676A76"));
        view.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            frameLayout.setBackgroundColor(Color.parseColor("#33349EFD"));
            view.setVisibility(0);
            textView.setTextColor(Color.parseColor("#349EFD"));
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
