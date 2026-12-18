package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeSceneTypeAdapter extends BaseRecyclerAdapter<MaterialHotListBean.MaterialTypesBean> {
    public int a;
    public int b;

    public ThemeSceneTypeAdapter(int i, @Nullable List<MaterialHotListBean.MaterialTypesBean> list) {
        super(i, list);
        this.b = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.MaterialTypesBean materialTypesBean) {
        View view = baseViewHolder.getView(R.id.view_sel);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        textView.setText(materialTypesBean.getName());
        relativeLayout.setBackgroundColor(c.p(2131099969));
        textView.setTextColor(Color.parseColor("#676A76"));
        view.setVisibility(8);
        if (this.b == 2131558782) {
            ImageView imageView = (ImageView) baseViewHolder.getView(2131362537);
            imageView.setVisibility(8);
            if (TextUtils.equals("分类管理", materialTypesBean.getName())) {
                imageView.setVisibility(0);
            }
        }
        if (this.a == baseViewHolder.getAdapterPosition()) {
            relativeLayout.setBackgroundColor(Color.parseColor("#33349EFD"));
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
