package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelAdapter3 extends BaseRecyclerAdapter<BgBean> {
    public int a;
    public BgBean b;

    public CjSelAdapter3(@Nullable List<BgBean> list) {
        super(R.layout.item_gj_dui_qi_cj, list);
        this.a = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_root_view);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_yet_sel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cj_cover);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_cj_name);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_order_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_cur_cj);
        textView2.setText(bgBean.getBgName());
        e i = b.u(CommonApp.e()).i();
        i.G0(bgBean.getBgPath());
        i.Z(2131232369).i(2131232369).A0(imageView);
        textView3.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        linearLayout.setBackgroundColor(Color.parseColor("#00349EFD"));
        textView.setVisibility(4);
        imageView2.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            linearLayout.setBackgroundColor(Color.parseColor("#33349EFD"));
            textView.setVisibility(0);
            imageView2.setVisibility(0);
        }
        textView4.setVisibility(8);
        BgBean bgBean2 = this.b;
        if (bgBean2 != null && TextUtils.equals(bgBean2.getBgPath(), bgBean.getBgPath()) && this.b.getCreteTime() == bgBean.getCreteTime()) {
            textView4.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(BgBean bgBean) {
        this.b = bgBean;
    }

    public void d(int i) {
        this.a = i;
    }
}
