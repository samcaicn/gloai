package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GjDuiQiGjAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public PendantCustomEntity a;
    public boolean b;

    public GjDuiQiGjAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_gj_dui_qi_gj, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        PendantCustomEntity pendantCustomEntity;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_gj_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_gj_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_cur_gj);
        textView.setText(relevancePendantBean.getPendantName());
        e i = b.u(CommonApp.e()).i();
        i.G0(relevancePendantBean.getPendantBgPath());
        i.Z(2131232369).i(2131232369).A0(imageView);
        textView2.setVisibility(8);
        if (this.b && (pendantCustomEntity = this.a) != null && pendantCustomEntity.getId().longValue() == relevancePendantBean.getId()) {
            textView2.setVisibility(0);
        }
    }

    public boolean b() {
        return this.b;
    }

    public void c(boolean z) {
        this.b = z;
    }

    public void d(PendantCustomEntity pendantCustomEntity) {
        this.a = pendantCustomEntity;
    }
}
