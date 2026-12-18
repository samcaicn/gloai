package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TgScMainBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.w_.a.m.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScMeAdapter extends BaseRecyclerAdapter<TgScMainBean> {
    public TgScMeAdapter(@Nullable List<TgScMainBean> list) {
        super(R.layout.item_tg_sc_me, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgScMainBean tgScMainBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_xg_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tg_type);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_price);
        b.u(getContext()).t(tgScMainBean.getCover()).Z(2131232369).i(2131232369).A0(imageView);
        textView.setText(tgScMainBean.getName());
        int type = tgScMainBean.getType();
        if (type == 1) {
            textView2.setText("场景组");
        } else if (type == 2) {
            textView2.setText("场景");
        } else if (type == 3) {
            if (tgScMainBean.isSvga()) {
                textView2.setText("SVGA");
            } else if (e.v(tgScMainBean.getUrl())) {
                textView2.setText("视频挂件");
            } else {
                textView2.setText("图片挂件");
            }
        }
        textView3.setText(tgScMainBean.getPrice() + "");
    }
}
