package com.luxin.yichuang.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ShareAwardHistoryPlanBean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PopShareAwardHistoryPlanAdapter extends BaseQuickAdapter<ShareAwardHistoryPlanBean, BaseViewHolder> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ShareAwardHistoryPlanBean shareAwardHistoryPlanBean) {
        baseViewHolder.setText(R.id.tv_plan_desc, "加入“" + shareAwardHistoryPlanBean.getName() + "”");
        baseViewHolder.setText(R.id.tv_date, shareAwardHistoryPlanBean.getCreate_date());
    }
}
