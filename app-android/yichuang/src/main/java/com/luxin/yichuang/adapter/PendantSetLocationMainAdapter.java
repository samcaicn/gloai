package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import f.r.a.p.d0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantSetLocationMainAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public b a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements f.i.a.a.a.g.b {
        public final /* synthetic */ PendantTierBean a;
        public final /* synthetic */ PendantSetLocationSonAdapter b;

        public a(PendantTierBean pendantTierBean, PendantSetLocationSonAdapter pendantSetLocationSonAdapter) {
            this.a = pendantTierBean;
            this.b = pendantSetLocationSonAdapter;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id != 2131365139) {
                if (id == 2131365156 && PendantSetLocationMainAdapter.this.a != null) {
                    PendantSetLocationMainAdapter.this.a.b(this.a, (BgBean.RelevancePendantBean) this.b.getItem(i));
                    return;
                }
                return;
            }
            if (PendantSetLocationMainAdapter.this.a != null) {
                PendantSetLocationMainAdapter.this.a.a(this.a, (BgBean.RelevancePendantBean) this.b.getItem(i));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(PendantTierBean pendantTierBean, BgBean.RelevancePendantBean relevancePendantBean);

        void b(PendantTierBean pendantTierBean, BgBean.RelevancePendantBean relevancePendantBean);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_tier_portrait);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_tier_pendant);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        RecyclerView view = baseViewHolder.getView(R.id.recycler_view_pendant);
        String tierName = pendantTierBean.getTierName();
        relativeLayout.setVisibility(8);
        linearLayout.setVisibility(8);
        if (TextUtils.equals(tierName, "P")) {
            relativeLayout.setVisibility(0);
            return;
        }
        linearLayout.setVisibility(0);
        textView.setText(d0.a(tierName));
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        view.setItemAnimator((RecyclerView.ItemAnimator) null);
        PendantSetLocationSonAdapter pendantSetLocationSonAdapter = new PendantSetLocationSonAdapter(pendantTierBean.getRelevancePedantList());
        pendantSetLocationSonAdapter.addChildClickViewIds(new int[]{R.id.tv_pendant_adjust, R.id.tv_pendant_preview});
        pendantSetLocationSonAdapter.setOnItemChildClickListener(new a(pendantTierBean, pendantSetLocationSonAdapter));
        pendantSetLocationSonAdapter.b(pendantTierBean.getAdjustPendant());
        pendantSetLocationSonAdapter.c(pendantTierBean.getPreviewPendant());
        view.setAdapter(pendantSetLocationSonAdapter);
    }
}
