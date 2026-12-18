package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ScPtVipJhmUseInfoBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhUserAdapter extends BaseRecyclerAdapter<ScPtVipJhmUseInfoBean.ListDTO> {
    public ScPtVipJhUserAdapter(@Nullable List<ScPtVipJhmUseInfoBean.ListDTO> list) {
        super(R.layout.item_sc_pt_vip_jh_user, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ScPtVipJhmUseInfoBean.ListDTO listDTO) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_user_head);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_user_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_jh_time);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_jh_phone);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        b.u(getContext()).t(listDTO.getHeadImage()).i(R.drawable.icon_default_user_head).Z(R.drawable.icon_default_user_head).A0(imageView);
        textView.setText(listDTO.getName());
        textView2.setText("激活时间：" + j.b(listDTO.getCreateDate()));
        String phone = listDTO.getPhone();
        if (!TextUtils.isEmpty(phone) && phone.length() >= 11) {
            textView3.setText("手机号：" + phone.substring(0, 3) + "****" + phone.substring(7, 11));
        }
        int vipId = listDTO.getVipId();
        if (vipId == 2014) {
            imageView2.setImageResource(R.drawable.icon_vip_pt);
            return;
        }
        if (vipId == 2000 || vipId == 2002 || vipId == 2004 || vipId == 2005) {
            imageView2.setImageResource(R.drawable.icon_jp_hur);
            return;
        }
        if (vipId == 138 || vipId == 141) {
            imageView2.setImageResource(R.drawable.icon_vip_yj);
            return;
        }
        if (vipId == 139 || vipId == 142) {
            imageView2.setImageResource(R.drawable.icon_vip_nd);
            return;
        }
        if (vipId == 140 || vipId == 143) {
            imageView2.setImageResource(R.drawable.icon_vip_yd);
        } else if (vipId == 1000) {
            imageView2.setImageResource(R.drawable.icon_ti_yan_vip);
        } else {
            imageView2.setVisibility(8);
        }
    }
}
