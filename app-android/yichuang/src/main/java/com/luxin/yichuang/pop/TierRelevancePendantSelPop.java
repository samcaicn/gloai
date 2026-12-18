package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantAddRelevanceMainAdapter;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.d.j0;
import glide.r_.a.p.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierRelevancePendantSelPop extends BasePopupWindow {

    @BindView(2131362404)
    public ImageView ivClose;
    public final PendantAddRelevanceMainAdapter k;
    public String l;
    public final List<PendantTierBean> m;
    public PendantCustomEntity n;
    public c o;

    @BindView(R.id.recycler_view_add_relevance)
    public RecyclerView recyclerViewAddRelevance;

    @BindView(R.id.tv_tier_name)
    public TextView tvTierName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantTierBean pendantTierBean = (PendantTierBean) TierRelevancePendantSelPop.this.k.getItem(i);
            if (view.getId() != 2131364292) {
                return;
            }
            q.a.a.c.c().l(new j0(0, pendantTierBean.getTierName()));
            TierRelevancePendantSelPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements PendantAddRelevanceMainAdapter.c {
        public b() {
        }

        @Override // com.luxin.yichuang.adapter.PendantAddRelevanceMainAdapter.c
        public void a() {
            TierRelevancePendantSelPop.this.ivClose.performClick();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void onClose();
    }

    public TierRelevancePendantSelPop(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.recyclerViewAddRelevance.setLayoutManager(new LinearLayoutManager(i()));
        PendantAddRelevanceMainAdapter pendantAddRelevanceMainAdapter = new PendantAddRelevanceMainAdapter(arrayList);
        this.k = pendantAddRelevanceMainAdapter;
        pendantAddRelevanceMainAdapter.addChildClickViewIds(new int[]{R.id.tv_add_relevance_pendant});
        pendantAddRelevanceMainAdapter.setOnItemChildClickListener(new a());
        pendantAddRelevanceMainAdapter.f(this.n);
        pendantAddRelevanceMainAdapter.d(this.l);
        pendantAddRelevanceMainAdapter.e(new b());
        this.recyclerViewAddRelevance.setAdapter(pendantAddRelevanceMainAdapter);
    }

    public View b() {
        View e = e(R.layout.pop_tier_pendant_relevance_sel);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f0(List<PendantTierBean> list, String str, PendantCustomEntity pendantCustomEntity) {
        this.m.clear();
        ArrayList arrayList = new ArrayList();
        Iterator<PendantTierBean> it = list.iterator();
        PendantTierBean pendantTierBean = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PendantTierBean next = it.next();
            String tierName = next.getTierName();
            if (TextUtils.equals("A", tierName) || TextUtils.equals("B", tierName) || TextUtils.equals("C", tierName) || TextUtils.equals("U", tierName) || TextUtils.equals("V", tierName) || TextUtils.equals("W", tierName)) {
                arrayList.addAll(next.getRelevancePedantList());
                if (TextUtils.equals(tierName, str)) {
                    pendantTierBean = next;
                }
            }
        }
        glide.r_.a.n.c.r(arrayList);
        this.m.add(0, pendantTierBean);
        this.l = str;
        this.n = pendantCustomEntity;
        PendantAddRelevanceMainAdapter pendantAddRelevanceMainAdapter = this.k;
        if (pendantAddRelevanceMainAdapter != null) {
            pendantAddRelevanceMainAdapter.f(pendantCustomEntity);
            this.k.d(str);
            this.k.notifyDataSetChanged();
        }
        this.tvTierName.setText(d0.b(str) + "关联挂件");
    }

    public void g0(c cVar) {
        this.o = cVar;
    }

    @OnClick({2131362404, R.id.view_line_add_pendant})
    public void onClick(View view) {
        if (view.getId() != 2131362404) {
            return;
        }
        f();
        c cVar = this.o;
        if (cVar != null) {
            cVar.onClose();
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 60);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 60);
    }
}
