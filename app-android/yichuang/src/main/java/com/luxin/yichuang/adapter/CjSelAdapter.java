package com.luxin.yichuang.adapter;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.widget.FrameLayout;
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
import glide.r_.a.p.z;
import glide.w_.a.m.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelAdapter extends BaseRecyclerAdapter<BgBean> {
    public boolean a;
    public List<Integer> b;

    public CjSelAdapter(@Nullable List<BgBean> list) {
        super(R.layout.item_cj_sel, list);
        this.b = new ArrayList();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order_num);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_tc);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_video_time);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_sc_bh);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_sc_bh);
        textView.setText(bgBean.getBgName());
        e i = b.u(CommonApp.e()).i();
        i.G0(bgBean.getBgPath());
        i.Z(2131232369).i(2131232369).A0(imageView);
        linearLayout.setVisibility(8);
        if (bgBean.isProtect()) {
            linearLayout.setVisibility(0);
            textView5.setText(z.c(bgBean));
        }
        frameLayout.setVisibility(8);
        if (this.a) {
            imageView2.setVisibility(8);
            if (this.b.size() > 0) {
                String b = b(baseViewHolder.getAdapterPosition());
                if (!TextUtils.isEmpty(b)) {
                    textView3.setText(b);
                    frameLayout.setVisibility(0);
                }
            }
        } else {
            imageView2.setVisibility(0);
        }
        textView2.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        textView4.setVisibility(8);
        if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(bgBean.getBgPath());
                mediaPlayer.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            textView4.setText(j.j(mediaPlayer.getDuration()));
            textView4.setVisibility(0);
            mediaPlayer.release();
        }
    }

    public String b(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= this.b.size()) {
                i2 = -1;
                break;
            }
            if (i == this.b.get(i3).intValue()) {
                i2 = i3 + 1;
                break;
            }
            i3++;
        }
        if (i2 == -1) {
            return "";
        }
        if (i2 >= 10) {
            return String.valueOf(i2);
        }
        return "0" + i2;
    }

    public void c(boolean z) {
        this.a = z;
    }

    public void d(List<Integer> list) {
        this.b.clear();
        this.b.addAll(list);
    }
}
