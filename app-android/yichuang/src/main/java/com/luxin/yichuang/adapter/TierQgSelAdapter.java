package com.luxin.yichuang.adapter;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import glide.g_.a.b;
import glide.w_.a.m.e;
import glide.w_.a.m.j;
import java.io.IOException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierQgSelAdapter extends BaseRecyclerAdapter<BgBean.ProductBean> {
    public BgBean.ProductBean a;
    public int b;

    public TierQgSelAdapter(@Nullable List<BgBean.ProductBean> list) {
        super(R.layout.item_tier_bg_qg_sel, list);
        this.b = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.ProductBean productBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_cover);
        View view = baseViewHolder.getView(R.id.view_sel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        View view2 = baseViewHolder.getView(2131365774);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_bg_type);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_bg_delete);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sjx_sel);
        b.u(getContext()).t(productBean.getProductPath()).A0(appCompatImageView);
        textView.setText(productBean.getName());
        textView4.setVisibility(0);
        imageView2.setVisibility(8);
        textView5.setVisibility(0);
        view.setVisibility(8);
        imageView.setVisibility(8);
        textView3.setVisibility(8);
        textView4.setText("图片");
        if (e.v(productBean.getProductPath())) {
            textView4.setText("视频");
        }
        if (this.a != null && TextUtils.equals(productBean.getProductPath(), this.a.getProductPath()) && productBean.getCreteTime() == this.a.getCreteTime()) {
            view.setVisibility(0);
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            this.b = baseViewHolder.getAdapterPosition();
            try {
                if (e.v(productBean.getProductPath())) {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    try {
                        mediaPlayer.setDataSource(productBean.getProductPath());
                        mediaPlayer.prepare();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    long duration = mediaPlayer.getDuration();
                    mediaPlayer.release();
                    if (duration > 0) {
                        textView4.setText(j.n(duration));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        view2.setVisibility(0);
        if (getData().size() - 1 == baseViewHolder.getAdapterPosition()) {
            view2.setVisibility(8);
        }
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
    }

    public int b() {
        if (this.a != null) {
            for (int i = 0; i < getData().size(); i++) {
                BgBean.ProductBean productBean = (BgBean.ProductBean) getData().get(i);
                if (productBean.getProductPath().equals(this.a.getProductPath()) && productBean.getCreteTime() == this.a.getCreteTime()) {
                    this.b = i;
                    return i;
                }
            }
        }
        return this.b;
    }

    public BgBean.ProductBean c() {
        return this.a;
    }

    public void d(BgBean.ProductBean productBean) {
        if (productBean == null) {
            this.a = null;
            this.b = -1;
            notifyDataSetChanged();
        } else if (this.a == null) {
            this.a = productBean;
            notifyDataSetChanged();
        } else {
            if (TextUtils.equals(productBean.getProductPath(), this.a.getProductPath()) && productBean.getCreteTime() == this.a.getCreteTime()) {
                return;
            }
            this.a = productBean;
            notifyDataSetChanged();
        }
    }
}
