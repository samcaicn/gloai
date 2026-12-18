package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.view.RingProgressBar;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.i.e;
import glide.r_.a.n.c;
import glide.r_.a.n.g.f;
import glide.w_.a.b.b;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialAdapter extends BaseRecyclerAdapter<MaterialHotListBean.HotListBean> implements e {
    public int a;
    public int b;
    public RingProgressBar c;
    public int d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
    }

    public MaterialAdapter(int i, @Nullable List<MaterialHotListBean.HotListBean> list) {
        super(i, list);
        this.b = -1;
        this.d = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.HotListBean hotListBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_yet_download);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_mark);
        RingProgressBar ringProgressBar = (RingProgressBar) baseViewHolder.getView(R.id.ringProgressBar);
        ringProgressBar.setVisibility(8);
        boolean d = glide.b().d(hotListBean);
        String[] split = hotListBean.getVideoUrl().split("\\.");
        String str = hotListBean.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        sb.append(glide.w_.a.b.a.f415f);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("template_material");
        sb.append(str2);
        sb.append(str);
        String sb2 = sb.toString();
        if (this.d == 2131558741) {
            FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
            TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
            frameLayout.setVisibility(8);
            AddBgBean g = TextUtils.isEmpty(hotListBean.getBgBeanJson()) ? d ? c.g(sb2) : c.g(hotListBean.getVideoUrl()) : c.h(sb2, hotListBean.getId());
            if (g != null) {
                frameLayout.setVisibility(0);
                textView3.setText(c.k(g));
            }
        }
        textView2.setVisibility(8);
        if (d) {
            textView2.setVisibility(0);
        }
        int vip = hotListBean.getVip();
        if (vip == 1) {
            imageView2.setImageResource(R.drawable.icon_vip_mark);
        } else if (vip == 2) {
            imageView2.setImageResource(R.drawable.icon_ty_vip_tag);
        } else if (vip == 3) {
            imageView2.setImageResource(R.drawable.icon_th_vip_tag);
        } else if (vip == 4) {
            imageView2.setImageResource(R.drawable.icon_tg_vip_tag);
        } else if (vip == 5) {
            imageView2.setImageResource(R.drawable.icon_yp_jp);
        } else if (vip == 6) {
            imageView2.setImageResource(R.drawable.icon_pt_vip_tag);
        } else {
            imageView2.setImageResource(R.drawable.icon_no_vip_mark);
        }
        if (b.s()) {
            if (vip != 5) {
                imageView2.setVisibility(8);
            } else if (b.t()) {
                imageView2.setVisibility(8);
            }
        }
        imageView2.setVisibility(0);
        textView.setText(hotListBean.getName());
        glide.g_.a.b.u(CommonApp.e()).t(hotListBean.getPicUrl()).Z(2131232369).i(2131232369).A0(imageView);
        if (this.a == 2) {
            View view = baseViewHolder.getView(R.id.view_sel);
            ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
            view.setVisibility(8);
            imageView3.setVisibility(8);
        }
        if (this.b == baseViewHolder.getAdapterPosition()) {
            ringProgressBar.setVisibility(0);
            this.c = ringProgressBar;
        }
    }

    public void b(a aVar) {
    }

    public void c(int i) {
    }

    public void d(int i) {
        this.a = i;
    }

    public int getDownloadPosition() {
        return this.b;
    }

    public void setDownloadPosition(int i) {
        this.b = i;
        notifyDataSetChanged();
    }

    public void setRingProgress(int i) {
        RingProgressBar ringProgressBar = this.c;
        if (ringProgressBar != null) {
            ringProgressBar.setProgress(i);
        }
    }
}
