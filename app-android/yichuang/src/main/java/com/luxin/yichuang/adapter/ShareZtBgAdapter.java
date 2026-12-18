package com.luxin.yichuang.adapter;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareZtBgAdapter extends BaseQuickAdapter<BgBean, BaseViewHolder> {
    public int a;

    public ShareZtBgAdapter(List<BgBean> list) {
        super(R.layout.item_share_zt_bg, list);
        this.a = c.y() - c.i(140.0f);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        ((FrameLayout) baseViewHolder.getView(R.id.fl_root_view)).getLayoutParams().width = this.a;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_videoPlayView);
        frameLayout.setVisibility(8);
        if (e.v(bgBean.getBgPath())) {
            b.u(getContext()).t(bgBean.getBgPath()).A0(imageView);
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            return;
        }
        b.u(getContext()).t(bgBean.getBgPath()).A0(imageView);
    }
}
