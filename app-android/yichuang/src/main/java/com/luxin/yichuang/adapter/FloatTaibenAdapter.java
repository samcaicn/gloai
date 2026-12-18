package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.i.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatTaibenAdapter extends BaseRecyclerAdapter<LiveTaibenBean> implements e {
    public int a;
    public boolean b;

    public FloatTaibenAdapter(@Nullable List<LiveTaibenBean> list) {
        super(R.layout.item_float_taiben, list);
        this.a = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveTaibenBean liveTaibenBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_switch);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_edite);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_edite);
        textView.setText(liveTaibenBean.getTitle());
        textView2.setText(this.a == liveTaibenBean.getId() ? "使用中" : "使用");
        textView2.setBackgroundResource(this.a == liveTaibenBean.getId() ? R.drawable.shape_float_taiben_tab_un : R.drawable.shape_float_taiben_tab);
        imageView.setVisibility(8);
        textView3.setVisibility(8);
        if (liveTaibenBean.getStatus() != 3) {
            imageView.setVisibility(0);
            textView3.setVisibility(0);
        }
        if (this.b) {
            imageView.setVisibility(8);
            textView3.setVisibility(8);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }

    public void d(boolean z) {
        this.b = z;
    }
}
