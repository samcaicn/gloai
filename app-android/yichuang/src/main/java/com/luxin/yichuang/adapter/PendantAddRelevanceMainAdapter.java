package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.e;
import glide.r_.a.p.d0;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantAddRelevanceMainAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public String a;
    public PendantCustomEntity b;
    public c c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ PendantAddRelevanceSonAdapter a;

        public a(PendantAddRelevanceSonAdapter pendantAddRelevanceSonAdapter) {
            this.a = pendantAddRelevanceSonAdapter;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) this.a.getItem(i);
            int id = view.getId();
            if (id == 2131362223) {
                glide.w_.a.m.b.f("当前层级不可添加，请到对应的层级添加。");
                return;
            }
            if (id != 2131362784) {
                return;
            }
            if (pendantCustomEntity.isSel()) {
                glide.w_.a.m.b.f("该挂件已经选中");
                return;
            }
            q.a.a.c.c().l(new e(pendantCustomEntity, PendantAddRelevanceMainAdapter.this.b));
            if (PendantAddRelevanceMainAdapter.this.c != null) {
                PendantAddRelevanceMainAdapter.this.c.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d {
        public final /* synthetic */ PendantAddRelevanceSonAdapter a;

        public b(PendantAddRelevanceMainAdapter pendantAddRelevanceMainAdapter, PendantAddRelevanceSonAdapter pendantAddRelevanceSonAdapter) {
            this.a = pendantAddRelevanceSonAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public PendantAddRelevanceMainAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_pendant_add_relevance_main, list);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_no_pendant);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_add_relevance_pendant);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_no_pendant);
        RecyclerView view = baseViewHolder.getView(R.id.recycler_view_tier_pendant);
        if (pendantTierBean == null) {
            return;
        }
        String tierName = pendantTierBean.getTierName();
        if (TextUtils.equals(this.a, tierName)) {
            textView.setText(d0.b(tierName) + "关联挂件（可用）");
        } else {
            textView.setText(d0.b(tierName) + "关联挂件（" + d0.a(this.a) + "不可添加，请在" + d0.a(tierName) + "添加使用）");
        }
        textView2.setVisibility(8);
        textView3.setVisibility(8);
        view.setVisibility(8);
        linearLayout.setVisibility(8);
        if (pendantTierBean.getRelevancePedantList().size() <= 0) {
            textView2.setText(d0.a(tierName) + "还未关联预设挂件");
            textView2.setVisibility(0);
            linearLayout.setVisibility(0);
            if (TextUtils.equals(this.a, tierName)) {
                textView3.setVisibility(0);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = pendantTierBean.getRelevancePedantList().iterator();
        while (it.hasNext()) {
            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.c().fromJson(glide.c().toJson(it.next()), PendantCustomEntity.class);
            pendantCustomEntity.setRelevance(true);
            arrayList.add(pendantCustomEntity);
        }
        PendantAddRelevanceSonAdapter pendantAddRelevanceSonAdapter = new PendantAddRelevanceSonAdapter(arrayList);
        pendantAddRelevanceSonAdapter.e(this.a);
        pendantAddRelevanceSonAdapter.addChildClickViewIds(new int[]{R.id.iv_template_cover, R.id.fl_no_sel});
        pendantAddRelevanceSonAdapter.setOnItemChildClickListener(new a(pendantAddRelevanceSonAdapter));
        pendantAddRelevanceSonAdapter.setOnItemClickListener(new b(this, pendantAddRelevanceSonAdapter));
        view.setLayoutManager(new GridLayoutManager(getContext(), 4));
        view.setAdapter(pendantAddRelevanceSonAdapter);
        view.setVisibility(0);
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(c cVar) {
        this.c = cVar;
    }

    public void f(PendantCustomEntity pendantCustomEntity) {
        this.b = pendantCustomEntity;
    }
}
