package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TgScMainBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScMeAdapter2 extends BaseRecyclerAdapter<TgScMainBean> {
    public int a;

    public TgScMeAdapter2(@Nullable List<TgScMainBean> list) {
        super(R.layout.item_tg_sc_me2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgScMainBean tgScMainBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_xg_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_edit_tg);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_edit_view);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.ll_no_pass);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_state);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tg_type);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_buy_num);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_price);
        View view = baseViewHolder.getView(R.id.view_hide_line);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_hide_tg);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_show_tg);
        b.u(getContext()).t(tgScMainBean.getCover()).Z(2131232369).i(2131232369).A0(imageView);
        imageView2.setVisibility(8);
        linearLayout.setVisibility(8);
        if (tgScMainBean.isEdit()) {
            linearLayout.setVisibility(0);
        } else {
            imageView2.setVisibility(0);
        }
        frameLayout.setVisibility(8);
        view.setVisibility(8);
        textView6.setVisibility(8);
        textView7.setVisibility(8);
        textView.setText("--");
        int status1 = tgScMainBean.getStatus1();
        if (status1 == 0) {
            textView.setText("审核中");
        } else if (status1 == 1) {
            textView.setText("已上架");
            view.setVisibility(0);
            textView6.setVisibility(0);
        } else if (status1 == 2) {
            textView.setText("已隐藏");
            view.setVisibility(0);
            textView7.setVisibility(0);
        } else if (status1 == 3) {
            textView.setText("已下架");
        } else if (status1 == 4) {
            textView.setText("被驳回");
            frameLayout.setVisibility(0);
        }
        int i = this.a;
        if (i == 1) {
            textView2.setText("场景组");
        } else if (i == 2) {
            textView2.setText("场景");
        } else if (i == 3) {
            textView2.setText("视频挂件");
        } else if (i == 4) {
            textView2.setText("图片挂件");
        } else if (i == 5) {
            textView2.setText("SVGA");
        }
        textView3.setText(tgScMainBean.getName());
        textView4.setText(tgScMainBean.getCount() + "人购买");
        textView5.setText(tgScMainBean.getPrice() + "");
    }

    public void b(int i) {
        this.a = i;
    }
}
