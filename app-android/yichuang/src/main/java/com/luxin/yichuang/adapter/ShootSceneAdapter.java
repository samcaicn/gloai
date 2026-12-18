package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PtkListBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneAdapter extends BaseRecyclerAdapter<PtkListBean> {
    public ShootSceneAdapter(@Nullable List<PtkListBean> list) {
        super(R.layout.item_shoot_scene, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PtkListBean ptkListBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_ptk_type);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ptk_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_vip_type);
        b.u(CommonApp.e()).t(ptkListBean.getFengmianPic()).Z(2131232369).i(2131232369).A0(imageView);
        imageView2.setVisibility(8);
        if (ptkListBean.getType() == 1) {
            imageView2.setVisibility(0);
        }
        textView.setText(ptkListBean.getUseCount() + " 人拍同款");
        textView2.setText(ptkListBean.getName());
        if (ptkListBean.getVip() == 1) {
            textView3.setText("免费");
            textView3.setTextColor(Color.parseColor("#2BDE9E"));
        } else if (ptkListBean.getVip() == 2) {
            textView3.setText("高级会员");
            textView3.setTextColor(Color.parseColor("#319AFE"));
        } else if (ptkListBean.getVip() == 3) {
            textView3.setText("金牌专属");
            textView3.setTextColor(Color.parseColor("#FFA41C"));
        }
    }
}
