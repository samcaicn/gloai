package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LsShowBgAdapter2 extends BaseRecyclerAdapter<String> {
    public int a;

    public LsShowBgAdapter2(List<String> list) {
        super(R.layout.item_ls_show_bg2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_mark_item);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(2131363853);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_index);
        relativeLayout.getLayoutParams().width = c.y() - c.i(120.0f);
        relativeLayout.requestLayout();
        e i = b.u(getContext()).i();
        i.G0(str);
        i.Z(2131232369).i(2131232369).A0(imageView);
        int i2 = this.a;
        if (i2 == 1) {
            imageView2.setImageResource(R.drawable.icon_vip_mark);
        } else if (i2 == 2) {
            imageView2.setImageResource(R.drawable.icon_ty_vip_tag);
        } else if (i2 == 3) {
            imageView2.setImageResource(R.drawable.icon_th_vip_tag);
        } else if (i2 == 4) {
            imageView2.setImageResource(R.drawable.icon_tg_vip_tag);
        } else if (i2 == 5) {
            imageView2.setImageResource(R.drawable.icon_yp_jp);
        } else if (i2 == 6) {
            imageView2.setImageResource(R.drawable.icon_pt_vip_tag);
        } else {
            imageView2.setImageResource(R.drawable.icon_no_vip_mark);
        }
        textView.setText((baseViewHolder.getAdapterPosition() + 1) + "/" + getData().size());
    }

    public void b(int i) {
        this.a = i;
    }
}
