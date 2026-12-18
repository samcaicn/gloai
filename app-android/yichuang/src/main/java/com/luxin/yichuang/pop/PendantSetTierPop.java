package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantTierSelAdapter;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.view.NiceImageView;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantSetTierPop extends BasePopupWindow {

    @BindView(R.id.iv_ready_pendant)
    public NiceImageView ivReadyPendant;
    public b k;
    public final PendantTierSelAdapter l;
    public final List<PendantTierBean> m;

    @BindView(R.id.rv_pendant_tier)
    public RecyclerView rvPendantTier;

    @BindView(R.id.tv_current_bg_name)
    public TextView tvCurrentBgName;

    @BindView(R.id.tv_ready_pendant_name)
    public TextView tvReadyPendantName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantTierBean pendantTierBean = (PendantTierBean) PendantSetTierPop.this.l.getItem(i);
            if (PendantSetTierPop.this.k != null) {
                PendantSetTierPop.this.k.a(pendantTierBean.getTierName(), pendantTierBean.getUsePendantCustomEntity());
                PendantSetTierPop.this.f();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(String str, PendantCustomEntity pendantCustomEntity);
    }

    public PendantSetTierPop(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
        this.rvPendantTier.setLayoutManager(new LinearLayoutManager(i()));
        PendantTierSelAdapter pendantTierSelAdapter = new PendantTierSelAdapter(arrayList);
        this.l = pendantTierSelAdapter;
        this.rvPendantTier.setAdapter(pendantTierSelAdapter);
        pendantTierSelAdapter.addChildClickViewIds(new int[]{R.id.tv_pendant_add});
        pendantTierSelAdapter.setOnItemChildClickListener(new a());
    }

    public View b() {
        View e = e(R.layout.pop_pendant_set_tier);
        ButterKnife.bind(this, e);
        return e;
    }

    public void g0(b bVar) {
        this.k = bVar;
    }

    public void h0(PendantCustomEntity pendantCustomEntity, BgBean bgBean) {
        if (bgBean == null) {
            return;
        }
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = pendantCustomEntity.getPendantBgPath();
        }
        glide.g_.a.b.t(i()).t(coverUrl).A0(this.ivReadyPendant);
        this.tvReadyPendantName.setText(pendantCustomEntity.getPendantName());
        String str = d.b;
        if (TextUtils.isEmpty(str)) {
            str = bgBean.getTierRelation();
        }
        List<String> d = d0.d(str);
        this.m.clear();
        int i = 0;
        for (String str2 : d) {
            PendantTierBean pendantTierBean = new PendantTierBean();
            pendantTierBean.setTierName(str2);
            Iterator<PendantCustomEntity> it = d.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PendantCustomEntity next = it.next();
                if (TextUtils.equals(str2, next.getTier())) {
                    pendantTierBean.setUsePendantCustomEntity(next);
                    break;
                }
            }
            if (!TextUtils.equals(str2, "P")) {
                if (i == 0) {
                    pendantTierBean.setPendantOneTier(true);
                }
                i++;
            }
            this.m.add(pendantTierBean);
        }
        this.l.notifyDataSetChanged();
        this.tvCurrentBgName.setText("绿幕墙  当前背景：背景:" + bgBean.getBgName());
    }

    @OnClick({2131362404})
    public void onClick(View view) {
        if (view.getId() != 2131362404) {
            return;
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
