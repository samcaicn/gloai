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
public class ScPtVipJhmMoreAdapter extends BaseRecyclerAdapter<ScPtVipJhmBean> {
    public ScPtVipJhmMoreAdapter(@Nullable List<ScPtVipJhmBean> list) {
        super(R.layout.item_sc_pt_vip_jhm_more, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ScPtVipJhmBean scPtVipJhmBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_jhm);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_jh_info_skip);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sc_time);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_jhm_tag);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_change_tag);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_use_or_stop);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_yet_stop);
        textView2.setText(scPtVipJhmBean.getCount() + "人已激活 查看");
        textView.setText("激活码：" + scPtVipJhmBean.getCdk());
        textView3.setText("生成时间：" + j.b(scPtVipJhmBean.getCreateDate()));
        if (TextUtils.isEmpty(scPtVipJhmBean.getRemark())) {
            textView4.setText("暂未添加该激活码备注信息");
            textView5.setText("添加备注");
        } else {
            textView4.setText("备注：" + scPtVipJhmBean.getRemark());
            textView5.setText("修改备注");
        }
        textView7.setVisibility(8);
        textView6.setText("停用");
        textView6.setBackgroundResource(R.drawable.shape_sel_pt_jhm_one);
        textView6.setTextColor(Color.parseColor("#A2A9C8"));
        if (scPtVipJhmBean.getStatus() == 1) {
            textView6.setText("启用");
            textView6.setBackgroundResource(R.drawable.shape_sel_pt_jhm_qy);
            textView6.setTextColor(Color.parseColor("#FFFFFF"));
            textView7.setVisibility(0);
        }
    }
}
