package com.luxin.yichuang.adapter;

import android.media.MediaPlayer;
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
import glide.w_.a.m.a;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import glide.w_.a.m.j;
import java.io.IOException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierBgSelAdapter extends BaseRecyclerAdapter<BgBean> {
    public BgBean a;
    public int b;
    public boolean c;

    public TierBgSelAdapter(@Nullable List<BgBean> list) {
        super(R.layout.item_tier_bg_qg_sel, list);
        this.b = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_cover);
        View view = baseViewHolder.getView(R.id.view_sel);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_bg_type);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sjx_sel);
        View view2 = baseViewHolder.getView(2131365774);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_kt_type);
        b.u(getContext()).t(bgBean.getBgPath()).A0(appCompatImageView);
        textView.setText(bgBean.getBgName());
        view.setVisibility(8);
        textView3.setVisibility(8);
        imageView.setVisibility(4);
        textView4.setText("图片");
        if (e.v(bgBean.getBgPath())) {
            textView4.setText("视频");
        }
        textView5.setVisibility(8);
        if (this.c) {
            textView5.setVisibility(0);
            int ktMode = bgBean.getKtMode();
            if (ktMode == 0) {
                textView5.setText("未设置");
                textView5.setTextColor(c.p(R.color.bg_F94F4F));
                textView5.setVisibility(8);
            } else if (ktMode == 1) {
                textView5.setTextColor(c.p(2131099969));
                textView5.setText("实景");
            } else if (ktMode == 2) {
                textView5.setTextColor(c.p(2131099799));
                textView5.setText("绿幕");
            } else if (ktMode == 3) {
                textView5.setTextColor(c.p(2131099969));
                textView5.setText("无绿幕");
            } else if (ktMode == 4) {
                textView5.setTextColor(c.p(2131099838));
                textView5.setText("蓝幕");
            }
        }
        if (this.b == baseViewHolder.getAdapterPosition()) {
            view.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setVisibility(0);
            try {
                if (e.v(bgBean.getBgPath())) {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    try {
                        mediaPlayer.setDataSource(bgBean.getBgPath());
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
        if (baseViewHolder.getAdapterPosition() == getItemCount() - 1) {
            view2.setVisibility(8);
        }
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
    }

    public BgBean b() {
        return this.a;
    }

    public int c() {
        if (this.a != null) {
            for (int i = 0; i < getData().size(); i++) {
                BgBean bgBean = (BgBean) getData().get(i);
                if (this.a.getBgPath().equals(bgBean.getBgPath()) && this.a.getCreteTime() == bgBean.getCreteTime()) {
                    this.b = i;
                    a.b("aatt", "getSelPosition:" + this.b);
                    return this.b;
                }
            }
        }
        a.b("aatt", "getSelPosition:" + this.b);
        return this.b;
    }

    public void d() {
        if (this.a != null) {
            int i = 0;
            while (true) {
                if (i >= getData().size()) {
                    break;
                }
                BgBean bgBean = (BgBean) getData().get(i);
                if (this.a.getBgPath().equals(bgBean.getBgPath()) && this.a.getCreteTime() == bgBean.getCreteTime()) {
                    this.b = i;
                    notifyDataSetChanged();
                    break;
                }
                i++;
            }
        }
        a.b("aatt", "refreshSelPosition:" + this.b);
    }

    public void e() {
        if (this.a != null) {
            int i = 0;
            while (true) {
                if (i >= getData().size()) {
                    break;
                }
                BgBean bgBean = (BgBean) getData().get(i);
                if (this.a.getBgPath().equals(bgBean.getBgPath()) && this.a.getCreteTime() == bgBean.getCreteTime()) {
                    this.b = i;
                    break;
                }
                i++;
            }
        }
        a.b("aatt", "refreshSelPosition:" + this.b);
    }

    public void f(boolean z) {
        this.c = z;
    }

    public void g(int i, BgBean bgBean) {
        a.b("aatt", "setSelPosition:" + i);
        this.b = i;
        this.a = bgBean;
        notifyDataSetChanged();
    }
}
