package com.luxin.yichuang.adapter;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.VipFunctionBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipFunctionAdapter extends BaseRecyclerAdapter<VipFunctionBean> {
    public VipFunctionAdapter(List<VipFunctionBean> list) {
        super(R.layout.item_vip_function, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipFunctionBean vipFunctionBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img_function);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_videoPlayView);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_open_close_voice);
        frameLayout.setVisibility(8);
        linearLayout.setVisibility(8);
        if (vipFunctionBean.getType() == 1) {
            b.u(getContext()).t(vipFunctionBean.getUrl()).A0(imageView);
        } else if (vipFunctionBean.getType() == 2) {
            b.u(getContext()).t(vipFunctionBean.getFengmian()).A0(imageView);
            frameLayout.setVisibility(0);
            linearLayout.setVisibility(0);
            frameLayout.removeAllViews();
        }
    }
}
