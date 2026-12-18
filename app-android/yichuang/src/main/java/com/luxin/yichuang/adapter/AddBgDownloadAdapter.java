package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.ui.act.AddPendantActivity;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.photos.PhotoBean;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.w_.a.b.c;
import glide.w_.a.m.j;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgDownloadAdapter extends BaseRecyclerAdapter<PhotoBean> {
    public Context a;
    public boolean b;

    public AddBgDownloadAdapter(@Nullable List<PhotoBean> list, Context context) {
        super(R.layout.item_add_bg_download, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PhotoBean photoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(2131362642);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(2131362847);
        TextView textView = (TextView) baseViewHolder.getView(2131365518);
        TextView textView2 = (TextView) baseViewHolder.getView(2131364781);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_type);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_mark);
        imageView3.setVisibility(8);
        if (this.b) {
            imageView3.setVisibility(0);
            int a = photoBean.a();
            if (a == 1) {
                imageView3.setImageResource(R.drawable.icon_vip_mark);
            } else if (a == 2) {
                imageView3.setImageResource(R.drawable.icon_ty_vip_tag);
            } else if (a == 3) {
                imageView3.setImageResource(R.drawable.icon_th_vip_tag);
            } else if (a == 4) {
                imageView3.setImageResource(R.drawable.icon_tg_vip_tag);
            } else if (a == 5) {
                imageView3.setImageResource(R.drawable.icon_yp_jp);
            } else if (a == 6) {
                imageView3.setImageResource(R.drawable.icon_pt_vip_tag);
            } else {
                imageView3.setImageResource(R.drawable.icon_no_vip_mark);
            }
        }
        String str = photoBean.b;
        if (TextUtils.isEmpty(str)) {
            str = photoBean.k;
        } else {
            File file = new File(str);
            if (!file.exists() || file.length() <= 0) {
                str = photoBean.k;
            }
        }
        e Z = b.u(this.a).i().Z(2131232369);
        Z.G0(str);
        Z.A0(imageView);
        boolean contains = photoBean.c.contains("video");
        boolean contains2 = photoBean.c.contains("image");
        if (contains) {
            imageView2.setImageResource(2131231726);
            textView3.setText("视频");
            if (photoBean.g > 0) {
                textView.setVisibility(0);
                textView.setText(j.j(photoBean.g));
            }
        }
        if (!TextUtils.isEmpty(photoBean.a)) {
            textView2.setText(photoBean.a);
        }
        if (contains2) {
            textView3.setText("图片");
            if (photoBean.b.toLowerCase().endsWith("gif")) {
                imageView2.setImageResource(2131231723);
                textView.setVisibility(0);
                textView.setText("GIF");
            } else {
                imageView2.setImageResource(2131231723);
                textView.setVisibility(8);
            }
        }
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        frameLayout.setVisibility(8);
        if (c.i().h(AddPendantActivity.class) != null) {
            AddPendantBean c = glide.r_.a.n.b.c(photoBean.b);
            if (c != null) {
                frameLayout.setVisibility(0);
                textView4.setText(glide.r_.a.n.b.f(c));
                return;
            }
            return;
        }
        AddBgBean i = glide.r_.a.n.c.i(photoBean.b, photoBean.m);
        if (i != null) {
            frameLayout.setVisibility(0);
            textView4.setText(glide.r_.a.n.c.k(i));
        }
    }

    public void b(boolean z) {
        this.b = z;
    }
}
