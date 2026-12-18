package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TgScGzBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeGzAdapter extends BaseRecyclerAdapter<TgScGzBean> {
    public MeGzAdapter(@Nullable List<TgScGzBean> list) {
        super(R.layout.item_me_gz, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgScGzBean tgScGzBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_user_tx);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_user_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tg_num);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_gz);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_no_gz);
        b.u(getContext()).t(tgScGzBean.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(imageView);
        textView2.setText(tgScGzBean.getCount() + "个素材");
        textView.setText(tgScGzBean.getName());
        linearLayout.setVisibility(8);
        textView3.setVisibility(8);
        if (tgScGzBean.getFollow() == 0) {
            linearLayout.setVisibility(0);
        } else if (tgScGzBean.getFollow() == 1) {
            textView3.setVisibility(0);
        }
    }
}
