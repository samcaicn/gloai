package com.luxin.yichuang.adapter;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.e;
import glide.r_.a.n.b;
import glide.r_.a.n.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScMainAdapter extends BaseRecyclerAdapter<TgScMainBean> {
    public boolean a;
    public int b;

    public TgScMainAdapter(@Nullable List<TgScMainBean> list) {
        super(R.layout.item_tg_sc_main, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgScMainBean tgScMainBean) {
        AddPendantBean e;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_xg_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_type);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_tg_user_head);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tg_user_name);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_tag);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_preview);
        frameLayout.setVisibility(8);
        imageView4.setVisibility(8);
        if (this.b == 2) {
            AddBgBean j = c.j(tgScMainBean.getUrl(), (int) tgScMainBean.getId());
            if (j != null) {
                frameLayout.setVisibility(0);
                textView4.setText(c.k(j));
                imageView3.setVisibility(8);
                imageView4.setVisibility(0);
            } else {
                imageView3.setVisibility(0);
            }
        }
        if (this.b == 3 && (e = b.e(tgScMainBean.getJson())) != null) {
            frameLayout.setVisibility(0);
            textView4.setText(b.f(e));
        }
        if (this.a) {
            imageView3.setImageResource(R.drawable.icon_tg_buy_tag);
        }
        e i = glide.g_.a.b.u(getContext()).i();
        i.G0(tgScMainBean.getCover());
        i.Z(2131232369).i(2131232369).A0(imageView);
        int type = tgScMainBean.getType();
        if (type == 1) {
            textView.setText("场景组");
        } else if (type == 2) {
            textView.setText("场景");
        } else if (type == 3) {
            if (tgScMainBean.isSvga()) {
                textView.setText("SVGA");
            } else if (glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                textView.setText("视频挂件");
            } else {
                textView.setText("图片挂件");
            }
        }
        textView2.setText(tgScMainBean.getName());
        glide.g_.a.b.u(getContext()).t(tgScMainBean.getHead_image()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(imageView2);
        textView3.setText(tgScMainBean.getUserName());
    }

    public void b(int i) {
        this.b = i;
    }

    public void c(boolean z) {
        this.a = z;
    }
}
