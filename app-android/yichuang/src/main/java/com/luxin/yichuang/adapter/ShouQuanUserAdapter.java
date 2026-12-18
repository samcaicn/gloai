package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdScAuthUserBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShouQuanUserAdapter extends BaseRecyclerAdapter<TdScAuthUserBean> {
    public ShouQuanUserAdapter(@Nullable List<TdScAuthUserBean> list) {
        super(R.layout.item_shou_quan_user, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdScAuthUserBean tdScAuthUserBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_user_head);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_user_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_type);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_user_lao_shi);
        ((ImageView) baseViewHolder.getView(R.id.iv_shou_quan_type)).setImageResource(tdScAuthUserBean.getDownloadStatus() == 1 ? R.drawable.icon_kg_kai : R.drawable.icon_kg_guan);
        e i = b.u(getContext()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i.G0(tdScAuthUserBean.getHeadImage());
        i.A0(imageView);
        if (TextUtils.isEmpty(tdScAuthUserBean.getName())) {
            textView.setText("尾号：" + b(tdScAuthUserBean.getPhone()));
        } else {
            textView.setText(tdScAuthUserBean.getName());
        }
        if (TextUtils.isEmpty(tdScAuthUserBean.getUpUserName())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText("他的老师：" + tdScAuthUserBean.getUpUserName());
            textView2.setVisibility(0);
        }
        imageView2.setImageResource(R.drawable.icon_vip_no);
        if (tdScAuthUserBean.getVipStatus() != 1) {
            if (tdScAuthUserBean.getVipType2() == 1) {
                imageView2.setImageResource(R.drawable.icon_vip_th);
            }
            if (tdScAuthUserBean.getVipType2() == 3) {
                imageView2.setImageResource(R.drawable.icon_vip_ty);
            }
            if (tdScAuthUserBean.getVipType2() == 5) {
                imageView2.setImageResource(R.drawable.icon_vip_tg);
            }
            if (tdScAuthUserBean.getVipType2() == 6) {
                imageView2.setImageResource(R.drawable.icon_vip_pt);
                return;
            }
            return;
        }
        if (tdScAuthUserBean.getVipType2() == 4) {
            imageView2.setImageResource(R.drawable.icon_jp_hur);
            return;
        }
        if (tdScAuthUserBean.getVipId() == 138 || tdScAuthUserBean.getVipId() == 141) {
            imageView2.setImageResource(R.drawable.icon_vip_yj);
            return;
        }
        imageView2.setImageResource(R.drawable.icon_vip_yd);
        if (tdScAuthUserBean.getVipId() == 1000) {
            imageView2.setImageResource(R.drawable.icon_ti_yan_vip);
        }
        if (tdScAuthUserBean.getVipId() == 139 || tdScAuthUserBean.getVipId() == 142) {
            imageView2.setImageResource(R.drawable.icon_vip_nd);
        }
    }

    public String b(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }
}
