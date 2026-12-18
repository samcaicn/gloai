package com.luxin.yichuang.adapter;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.ForegroundBean;
import com.luxin.yichuang.view.RingProgressBar;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.c;
import glide.w_.a.b.a;
import glide.w_.a.b.b;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundAdapter extends BaseRecyclerAdapter<ForegroundBean.ForesDTO> {
    public int a;
    public RingProgressBar b;

    public ForegroundAdapter(int i, @Nullable List<ForegroundBean.ForesDTO> list) {
        super(i, list);
        this.a = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ForegroundBean.ForesDTO foresDTO) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_mark);
        RingProgressBar ringProgressBar = (RingProgressBar) baseViewHolder.getView(R.id.ringProgressBar);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_yet_download);
        ringProgressBar.setVisibility(8);
        imageView2.setVisibility(0);
        String[] split = foresDTO.getFore_url().split("\\.");
        String str = foresDTO.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        sb.append(a.f415f);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("foreground");
        sb.append(str2);
        sb.append(str);
        String sb2 = sb.toString();
        File file = new File(sb2);
        boolean z = file.exists() && file.length() > 0;
        imageView2.setVisibility(0);
        textView2.setVisibility(8);
        if (z) {
            imageView2.setImageResource(R.drawable.icon_downloade_mark);
            imageView2.setVisibility(8);
            textView2.setVisibility(0);
        } else {
            if (foresDTO.getVip() == 1) {
                imageView2.setImageResource(R.drawable.icon_vip_mark);
            } else {
                imageView2.setImageResource(R.drawable.icon_no_vip_mark);
            }
            if (b.s()) {
                imageView2.setVisibility(8);
            }
        }
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        frameLayout.setVisibility(8);
        AddBgBean g = z ? c.g(sb2) : c.g(foresDTO.getFore_url());
        if (g != null) {
            frameLayout.setVisibility(0);
            textView3.setText(c.k(g));
        }
        if (b.m()) {
            imageView2.setVisibility(8);
        }
        textView.setText(foresDTO.getName());
        glide.g_.a.b.u(CommonApp.e()).t(foresDTO.getFore_url()).Z(2131232369).i(2131232369).A0(imageView);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            ringProgressBar.setVisibility(0);
            this.b = ringProgressBar;
        }
        imageView2.setVisibility(0);
    }

    public int getDownloadPosition() {
        return this.a;
    }

    public void setDownloadPosition(int i) {
        this.a = i;
        notifyDataSetChanged();
    }

    public void setRingProgress(int i) {
        RingProgressBar ringProgressBar = this.b;
        if (ringProgressBar != null) {
            ringProgressBar.setProgress(i);
        }
    }
}
