package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ScPtVipJhmBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmAdapter extends BaseRecyclerAdapter<ScPtVipJhmBean> {
    public ScPtVipJhmAdapter(@Nullable List<ScPtVipJhmBean> list) {
        super(R.layout.item_sc_pt_vip_jhm, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ScPtVipJhmBean scPtVipJhmBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_jhm);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_jh_state);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_jh_time);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_jh_user);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_bt_jh);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_yet_use_jhm);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_jhm_tag);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_change_tag);
        textView6.setVisibility(8);
        textView.setText("激活码：" + scPtVipJhmBean.getCdk());
        if (TextUtils.isEmpty(scPtVipJhmBean.getRemark())) {
            textView7.setText("暂未添加该激活码备注信息");
            textView8.setText("添加备注");
        } else {
            textView7.setText("备注：" + scPtVipJhmBean.getRemark());
            textView8.setText("修改备注");
        }
        if (scPtVipJhmBean.getUseStatus() == 1) {
            textView2.setText("已激活");
            textView2.setTextColor(Color.parseColor("#06BF5E"));
            textView5.setVisibility(8);
            textView4.setVisibility(0);
            String userPhone = scPtVipJhmBean.getUserPhone();
            if (!TextUtils.isEmpty(userPhone) && userPhone.length() >= 11) {
                userPhone = userPhone.substring(0, 3) + "  " + userPhone.substring(3, 7) + "  " + userPhone.substring(7, 11);
            }
            textView4.setText("激活用户：" + scPtVipJhmBean.getUserName() + "（" + userPhone + "）");
            StringBuilder sb = new StringBuilder();
            sb.append("激活时间：");
            sb.append(j.b(scPtVipJhmBean.getUseDate()));
            textView3.setText(sb.toString());
            return;
        }
        textView2.setText("未激活");
        textView2.setTextColor(Color.parseColor("#A2A9C8"));
        textView4.setVisibility(8);
        textView3.setText("生成时间：" + j.b(scPtVipJhmBean.getCreateDate()));
        if (TextUtils.isEmpty(scPtVipJhmBean.getSalesRemark())) {
            textView5.setVisibility(0);
            textView6.setVisibility(8);
            return;
        }
        String salesRemark = scPtVipJhmBean.getSalesRemark();
        if (!TextUtils.isEmpty(salesRemark) && salesRemark.length() >= 11) {
            salesRemark = salesRemark.substring(0, 3) + "  " + salesRemark.substring(3, 7) + "  " + salesRemark.substring(7, 11);
        }
        textView4.setVisibility(0);
        textView4.setText("使用手机号：" + salesRemark);
        textView5.setVisibility(8);
        textView6.setVisibility(0);
    }
}
