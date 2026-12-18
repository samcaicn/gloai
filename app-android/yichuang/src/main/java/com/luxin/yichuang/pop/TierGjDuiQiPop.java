package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.CjSelAdapter3;
import com.luxin.yichuang.adapter.GjDuiQiGjAdapter;
import com.luxin.yichuang.adapter.GjDuiQiTierAdapter;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.PendantView;
import glide.r_.a.p.d0;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierGjDuiQiPop extends BasePopupWindow {

    @BindView(R.id.fl_gj_root_view)
    public FrameLayout flGjRootView;

    @BindView(R.id.iv_gj_cover)
    public ImageView ivGjCover;
    public final CjSelAdapter3 k;
    public final GjDuiQiTierAdapter l;

    @BindView(R.id.ll_rx)
    public LinearLayout llRx;
    public final GjDuiQiGjAdapter m;
    public BgBean n;
    public BgBean o;
    public PendantCustomEntity p;
    public TemplateEntity q;
    public int r;

    @BindView(R.id.rv_cj)
    public RecyclerView rvCj;

    @BindView(R.id.rv_gj)
    public RecyclerView rvGj;

    @BindView(R.id.rv_tier)
    public RecyclerView rvTier;
    public PendantView s;

    @BindView(R.id.tv_gj_name)
    public TextView tvGjName;

    @BindView(R.id.tv_no_gj)
    public TextView tvNoGj;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str;
            if (TierGjDuiQiPop.this.k.b() != i) {
                TierGjDuiQiPop tierGjDuiQiPop = TierGjDuiQiPop.this;
                tierGjDuiQiPop.n = (BgBean) tierGjDuiQiPop.k.getItem(i);
                TierGjDuiQiPop.this.k.d(i);
                TierGjDuiQiPop.this.k.notifyDataSetChanged();
                String tierRelation = TierGjDuiQiPop.this.n.getTierRelation();
                if (glide.r_.a.n.d.g) {
                    tierRelation = glide.r_.a.n.d.b;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(d0.d(tierRelation));
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = "";
                        break;
                    }
                    str = (String) it.next();
                    if ("ABCUVW".contains(str)) {
                        TierGjDuiQiPop tierGjDuiQiPop2 = TierGjDuiQiPop.this;
                        if (tierGjDuiQiPop2.l0(tierGjDuiQiPop2.n, str).size() > 0) {
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    str = "P";
                }
                Collections.reverse(arrayList);
                arrayList.add("背景");
                if (!i.a("djw_is_gl_set")) {
                    arrayList.remove("D");
                }
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (it2.hasNext() && !TextUtils.equals((String) it2.next(), str)) {
                    i2++;
                }
                TierGjDuiQiPop.this.l.d(tierRelation);
                TierGjDuiQiPop.this.l.e(str);
                TierGjDuiQiPop.this.l.setList(arrayList);
                TierGjDuiQiPop.this.rvTier.scrollToPosition(i2);
                if (TextUtils.equals("P", str)) {
                    TierGjDuiQiPop.this.llRx.setVisibility(0);
                    TierGjDuiQiPop.this.flGjRootView.setVisibility(8);
                } else {
                    TierGjDuiQiPop.this.llRx.setVisibility(8);
                    TierGjDuiQiPop.this.flGjRootView.setVisibility(0);
                }
                if (!TextUtils.equals(TierGjDuiQiPop.this.o.getBgPath(), TierGjDuiQiPop.this.n.getBgPath()) || TierGjDuiQiPop.this.o.getCreteTime() != TierGjDuiQiPop.this.n.getCreteTime()) {
                    TierGjDuiQiPop.this.m.c(false);
                } else {
                    TierGjDuiQiPop.this.m.c(true);
                }
                GjDuiQiGjAdapter gjDuiQiGjAdapter = TierGjDuiQiPop.this.m;
                TierGjDuiQiPop tierGjDuiQiPop3 = TierGjDuiQiPop.this;
                gjDuiQiGjAdapter.setList(tierGjDuiQiPop3.l0(tierGjDuiQiPop3.n, str));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) TierGjDuiQiPop.this.l.getItem(i);
            if (TextUtils.equals("背景", str) || TextUtils.equals("D", str) || TextUtils.equals(str, TierGjDuiQiPop.this.l.b())) {
                return;
            }
            if (TextUtils.equals("P", str)) {
                TierGjDuiQiPop.this.llRx.setVisibility(0);
                TierGjDuiQiPop.this.flGjRootView.setVisibility(8);
            } else {
                TierGjDuiQiPop.this.llRx.setVisibility(8);
                TierGjDuiQiPop.this.flGjRootView.setVisibility(0);
                GjDuiQiGjAdapter gjDuiQiGjAdapter = TierGjDuiQiPop.this.m;
                TierGjDuiQiPop tierGjDuiQiPop = TierGjDuiQiPop.this;
                gjDuiQiGjAdapter.setList(tierGjDuiQiPop.l0(tierGjDuiQiPop.n, str));
            }
            TierGjDuiQiPop.this.l.e(str);
            TierGjDuiQiPop.this.l.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131364745) {
                return;
            }
            BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TierGjDuiQiPop.this.m.getItem(i);
            if (TierGjDuiQiPop.this.m.b() && relevancePendantBean.getId() == TierGjDuiQiPop.this.p.getId().longValue()) {
                glide.w_.a.m.b.f("不需要选择自身对齐");
            } else {
                TierGjDuiQiPop.this.m0(relevancePendantBean.getPendantWidth(), relevancePendantBean.getCenterPositionX(), relevancePendantBean.getCenterPositionY(), relevancePendantBean.getPendantRotation());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean>> {
        public d(TierGjDuiQiPop tierGjDuiQiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean>> {
        public e(TierGjDuiQiPop tierGjDuiQiPop) {
        }
    }

    public TierGjDuiQiPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.llRx.setVisibility(8);
        this.flGjRootView.setVisibility(0);
        this.rvCj.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        CjSelAdapter3 cjSelAdapter3 = new CjSelAdapter3(new ArrayList());
        this.k = cjSelAdapter3;
        cjSelAdapter3.setOnItemClickListener(new a());
        this.rvCj.setAdapter(cjSelAdapter3);
        this.rvTier.setLayoutManager(new LinearLayoutManager(i()));
        GjDuiQiTierAdapter gjDuiQiTierAdapter = new GjDuiQiTierAdapter(new ArrayList());
        this.l = gjDuiQiTierAdapter;
        gjDuiQiTierAdapter.setOnItemClickListener(new b());
        this.rvTier.setAdapter(gjDuiQiTierAdapter);
        this.rvGj.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        GjDuiQiGjAdapter gjDuiQiGjAdapter = new GjDuiQiGjAdapter(new ArrayList());
        this.m = gjDuiQiGjAdapter;
        gjDuiQiGjAdapter.addChildClickViewIds(new int[]{R.id.tv_dui_qi_gj});
        gjDuiQiGjAdapter.setOnItemChildClickListener(new c());
        this.rvGj.setAdapter(gjDuiQiGjAdapter);
    }

    public View b() {
        View e2 = e(R.layout.pop_tier_gj_dui_qi);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public List<BgBean.RelevancePendantBean> l0(BgBean bgBean, String str) {
        ArrayList arrayList = new ArrayList();
        for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
            if (TextUtils.equals(str, relevancePendantBean.getTier())) {
                arrayList.add(relevancePendantBean);
            }
        }
        if (arrayList.size() == 0) {
            this.tvNoGj.setVisibility(0);
        } else {
            this.tvNoGj.setVisibility(8);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m0(float r24, float r25, float r26, float r27) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.TierGjDuiQiPop.m0(float, float, float, float):void");
    }

    public void n0(PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity != null) {
            this.p = pendantCustomEntity;
            this.m.d(pendantCustomEntity);
            glide.g_.a.b.t(i()).t(pendantCustomEntity.getPendantBgPath()).i(2131232369).Z(2131232369).A0(this.ivGjCover);
            this.tvGjName.setText("当前挂件：" + pendantCustomEntity.getPendantName());
        }
    }

    public void o0(PendantView pendantView) {
        this.s = pendantView;
    }

    @OnClick({R.id.tv_fold, R.id.tv_dui_qi_rx, R.id.iv_help})
    public void onClick(View view) {
        char c2;
        float f2;
        float f3;
        int id = view.getId();
        if (id == 2131362526) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.n);
            return;
        }
        if (id != 2131364746) {
            if (id != 2131364787) {
                return;
            }
            f();
            return;
        }
        float layerWidth = this.n.getLayerWidth();
        if (layerWidth == 0.0f) {
            layerWidth = this.n.getLayerWidth2();
            c2 = 2;
        } else {
            c2 = 1;
        }
        if (layerWidth == 0.0f) {
            f2 = 0.0f;
            f3 = 0.0f;
        } else if (c2 == 1) {
            f2 = this.n.getCenterX();
            f3 = this.n.getCenterY();
        } else {
            f2 = this.n.getCenterX2();
            f3 = this.n.getCenterY2();
        }
        m0(layerWidth, f2, f3, 0.0f);
    }

    public void p0(TemplateEntity templateEntity, BgBean bgBean, String str) {
        if (templateEntity != null) {
            this.q = templateEntity;
            this.o = bgBean;
            this.n = bgBean;
            List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new d(this).getType());
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean bgBean2 = (BgBean) it.next();
                if (bgBean != null && TextUtils.equals(bgBean.getBgPath(), bgBean2.getBgPath()) && bgBean.getCreteTime() == bgBean2.getCreteTime()) {
                    this.k.d(i2);
                    break;
                }
                i2++;
            }
            this.r = i2;
            this.k.c(bgBean);
            this.k.setList(list);
            this.rvCj.scrollToPosition(i2);
            String tierRelation = bgBean.getTierRelation();
            if (glide.r_.a.n.d.g) {
                tierRelation = glide.r_.a.n.d.b;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(d0.d(tierRelation));
            Collections.reverse(arrayList);
            arrayList.add("背景");
            if (!i.a("djw_is_gl_set")) {
                arrayList.remove("D");
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext() && !TextUtils.equals((String) it2.next(), str)) {
                i++;
            }
            this.l.d(tierRelation);
            this.l.e(str);
            this.l.setList(arrayList);
            this.rvTier.scrollToPosition(i);
            this.m.c(true);
            this.m.setList(l0(bgBean, str));
        }
    }
}
