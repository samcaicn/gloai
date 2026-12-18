package com.luxin.yichuang.pop;

import android.animation.AnimatorSet;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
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
import com.luxin.yichuang.adapter.TierSelAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.pop.TierDjwPop;
import com.luxin.yichuang.pop.TierPendantRelevancePop;
import com.luxin.yichuang.pop.TierQgBgSelPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.a_.c_.m1;
import glide.r_.a.d.i0;
import glide.r_.a.d.j0;
import glide.r_.a.d.u0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.c0;
import o.h0;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;
import glide.r.a.p.d0;
import o.d0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierSelPop extends BasePopupWindow {
    public long A;
    public final List<String> B;
    public TierDjwPop C;
    public int D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public String I;
    public boolean J;

    @BindView(R.id.iv_add_tier)
    public ImageView ivAddTier;

    @BindView(R.id.iv_delete_tier)
    public ImageView ivDeleteTier;

    @BindView(R.id.iv_sq)
    public ImageView ivSq;

    @BindView(R.id.iv_tier_down)
    public ImageView ivTierDown;

    @BindView(R.id.iv_tier_up)
    public ImageView ivTierUp;

    @BindView(R.id.iv_zk)
    public ImageView ivZk;
    public final TierSelAdapter k;
    public String l;

    @BindView(R.id.ll_pop_content_view)
    public LinearLayout llPopContentView;

    @BindView(R.id.ll_pop_root_view)
    public LinearLayout llPopRootView;
    public final List<String> m;
    public final List<PendantTierBean> n;
    public final TierPortraitSettingPop o;
    public final TierQgBgSelPop p;
    public final TierPendantRelevancePop q;
    public v r;

    @BindView(R.id.rv_tier)
    public RecyclerView rvTier;
    public BgBean s;
    public PendantView t;

    @BindView(R.id.tv_btn_update_bg)
    public TextView tvBtnUpdateBg;
    public TemplateEntity u;
    public int v;

    @BindView(R.id.view_zw)
    public View viewZw;
    public boolean w;
    public AnimatorSet x;
    public int y;
    public BaseActivity z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TierSelPop.this.q.D0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TierSelPop.this.y0(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TierSelPop.this.y0(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TierSelPop tierSelPop = TierSelPop.this;
            tierSelPop.u1(tierSelPop.s);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements s.n {
        public final /* synthetic */ PendantCustomEntity a;

        public e(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.r_.a.n.g.s.n
        public void a(TemplateEntity templateEntity, BgBean bgBean) {
            if (templateEntity != null && bgBean != null) {
                TierSelPop.this.u = templateEntity;
                TierSelPop.this.s = bgBean;
                TierSelPop.this.t.L(TierSelPop.this.u, true);
                TierSelPop.this.w = true;
            }
            TierSelPop.this.t.l(TierSelPop.this.u);
            TierSelPop.this.t.s();
            if (!this.a.isSel()) {
                this.a.setRelevance(true);
                TierSelPop.this.t.k(this.a, ((PendantTierBean) TierSelPop.this.n.get(TierSelPop.this.k.c())).getUsePendantCustomEntity());
            }
            int i = 0;
            while (true) {
                if (i >= TierSelPop.this.n.size()) {
                    break;
                }
                PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.n.get(i);
                if (TextUtils.equals(this.a.getTier(), pendantTierBean.getTierName())) {
                    pendantTierBean.setShowGjLayer(true);
                    TierSelPop.this.k.notifyItemChanged(i);
                    break;
                }
                i++;
            }
            for (int i2 = 0; i2 < TierSelPop.this.n.size(); i2++) {
                PendantTierBean pendantTierBean2 = (PendantTierBean) TierSelPop.this.n.get(i2);
                if (TextUtils.equals(this.a.getTier(), pendantTierBean2.getTierName())) {
                    pendantTierBean2.setShowDefaultPendantId(templateEntity.getId().longValue());
                    TierSelPop.this.k.notifyItemChanged(i2);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean>> {
        public f(TierSelPop tierSelPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean>> {
        public g(TierSelPop tierSelPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ BgBean d;
        public final /* synthetic */ List e;

        public h(BgBean bgBean, List list) {
            this.d = bgBean;
            this.e = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("校验失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            if (data.size() > 0) {
                for (String str2 : data) {
                    if (TextUtils.equals(str2, this.d.getDownloadUrl())) {
                        this.d.setDownloadUrl("");
                        this.e.add(this.d);
                    }
                    List<BgBean.ProductBean> productBeanList = this.d.getProductBeanList();
                    if (productBeanList != null && productBeanList.size() > 0) {
                        for (BgBean.ProductBean productBean : productBeanList) {
                            if (TextUtils.equals(str2, productBean.getDownloadUrl())) {
                                productBean.setDownloadUrl("");
                                this.e.add(productBean);
                            }
                        }
                    }
                    List<BgBean.RelevancePendantBean> relevancePendantBeanList = this.d.getRelevancePendantBeanList();
                    if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                        for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                            if (TextUtils.equals(str2, relevancePendantBean.getDownloadUrl())) {
                                relevancePendantBean.setDownloadUrl("");
                                this.e.add(relevancePendantBean);
                            }
                        }
                    }
                }
            }
            glide.w_.a.m.a.f("testaaa", "共有" + this.e.size() + "个需要处理");
            TierSelPop tierSelPop = TierSelPop.this;
            tierSelPop.w1(this.e, tierSelPop.u, this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ Object d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List f84f;
        public final /* synthetic */ List g;
        public final /* synthetic */ TemplateEntity h;
        public final /* synthetic */ BgBean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z, Object obj, List list, List list2, List list3, TemplateEntity templateEntity, BgBean bgBean) {
            super(z);
            this.d = obj;
            this.e = list;
            this.f84f = list2;
            this.g = list3;
            this.h = templateEntity;
            this.i = bgBean;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            this.g.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TierSelPop.this.v1(this.g, this.h, this.i);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData");
            String data = baseObjectResponse.getData();
            Object obj = this.d;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setDownloadUrl(data);
            }
            this.e.remove(this.d);
            TierSelPop.this.z.C("正在进行场景上传" + (this.f84f.size() - this.e.size()) + "/" + this.f84f.size());
            StringBuilder sb = new StringBuilder();
            sb.append("剩余");
            sb.append(this.e.size());
            glide.w_.a.m.a.f("testaaa", sb.toString());
            if (this.e.size() == 0) {
                TierSelPop.this.v1(this.g, this.h, this.i);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            this.g.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TierSelPop.this.v1(this.g, this.h, this.i);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;
        public final /* synthetic */ TemplateEntity b;
        public final /* synthetic */ BgBean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.a.f("testaaa", "onError=" + str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(baseObjectResponse.getData(), BgBean.class);
                glide.w_.a.m.a.f("testaaa", "(data.getServiceId()=" + bgBean.getServiceId());
                j jVar = j.this;
                TierSelPop.this.x1(bgBean, jVar.c);
                j jVar2 = j.this;
                jVar2.c.setThemeId(TierSelPop.this.u.getId().longValue());
                glide.r_.a.n.g.s.i().F(j.this.c);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            }
        }

        public j(List list, TemplateEntity templateEntity, BgBean bgBean) {
            this.a = list;
            this.b = templateEntity;
            this.c = bgBean;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TierSelPop.this.w1(this.a, this.b, this.c);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            glide.t_.a.f.f("testupdate").f("上传的背景json为:" + glide.w_.a.m.f.a(this.c));
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).K0(this.c), new a());
            this.c.setThemeId(TierSelPop.this.u.getId().longValue());
            glide.r_.a.n.g.s.i().F(this.c);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.b {
        public k() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            switch (view.getId()) {
                case R.id.iv_djw_state /* 2131362446 */:
                    PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.k.getItem(i);
                    if (pendantTierBean.getDjwShowOrHide() == 1) {
                        pendantTierBean.setDjwShowOrHide(2);
                    } else {
                        pendantTierBean.setDjwShowOrHide(1);
                    }
                    TierSelPop.this.C.r0(pendantTierBean.getDjwShowOrHide(), false);
                    TierSelPop.this.k.notifyItemChanged(i);
                    return;
                case R.id.iv_gj_show_hide /* 2131362515 */:
                    TierSelPop.this.F0((PendantTierBean) TierSelPop.this.k.getItem(i), i, false, true);
                    return;
                case R.id.iv_rx_state /* 2131362711 */:
                    q.a.a.c.c().l(new glide.r_.a.d.k(260));
                    return;
                case R.id.tv_tier /* 2131365506 */:
                    TierSelPop.this.p.P0();
                    TierSelPop.this.o.t0();
                    TierSelPop.this.q.a1();
                    TierSelPop.this.j1(i);
                    TierSelPop.this.p1(i);
                    return;
                case R.id.view_no_permission /* 2131365783 */:
                    if (((PendantTierBean) TierSelPop.this.k.getItem(i)).getTierName().contains("D")) {
                        glide.r_.a.g.e.f(glide.r_.a.g.e.j);
                        return;
                    } else {
                        glide.r_.a.g.e.n("多层体验");
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ BgBean d;

        public l(BgBean bgBean) {
            this.d = bgBean;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.f("testaaa", "onError=" + str);
            glide.w_.a.m.b.f("场景上传失败!" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            BgBean bgBean = (BgBean) glide.w_.a.m.f.b(baseObjectResponse.getData(), BgBean.class);
            glide.t_.a.f.f("testxxx").d(glide.w_.a.m.f.a(bgBean), new Object[0]);
            TierSelPop.this.x1(bgBean, this.d);
            this.d.setThemeId(TierSelPop.this.u.getId().longValue());
            glide.r_.a.n.g.s.i().F(this.d);
            glide.w_.a.m.b.f("场景上传成功!");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            glide.w_.a.m.b.f("场景上传成功!");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<Integer>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TierSelPop.this.tvBtnUpdateBg.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (baseObjectResponse.getData().intValue() < 1) {
                TierSelPop.this.tvBtnUpdateBg.setVisibility(8);
            } else {
                TierSelPop.this.tvBtnUpdateBg.setVisibility(0);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            TierSelPop.this.tvBtnUpdateBg.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends RecyclerView.OnScrollListener {
        public n() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            TierSelPop.this.y += i2;
            glide.w_.a.m.a.b("aaac", "dy：" + i2);
            glide.w_.a.m.a.b("aaac", "sumScrollDy：" + TierSelPop.this.y);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements TierQgBgSelPop.m {
        public o() {
        }

        @Override // com.luxin.yichuang.pop.TierQgBgSelPop.m
        public void a(int i) {
            TierSelPop.this.v = i;
        }

        @Override // com.luxin.yichuang.pop.TierQgBgSelPop.m
        public void b(BgBean bgBean) {
            TierSelPop.this.w = true;
            if (bgBean != null) {
                int i = 0;
                for (PendantTierBean pendantTierBean : TierSelPop.this.n) {
                    if (TextUtils.equals("背景", pendantTierBean.getTierName())) {
                        pendantTierBean.setShowTierInfo("背景:" + bgBean.getBgName());
                        TierSelPop.this.k.notifyItemChanged(i);
                        return;
                    }
                    i++;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements TierPendantRelevancePop.l {
        public p() {
        }

        @Override // com.luxin.yichuang.pop.TierPendantRelevancePop.l
        public void a(TemplateEntity templateEntity, BgBean bgBean, String str) {
            TierSelPop.this.u = templateEntity;
            TierSelPop.this.s = bgBean;
            if (TierSelPop.this.t != null) {
                TierSelPop.this.t.L(TierSelPop.this.u, true);
                TierSelPop.this.t.l(TierSelPop.this.u);
            }
            TierSelPop.this.w = true;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (int i = 0; i < TierSelPop.this.n.size(); i++) {
                PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.n.get(i);
                if (TextUtils.equals(pendantTierBean.getTierName(), str)) {
                    pendantTierBean.setRelevancePedantList(TierSelPop.this.s.getRelevancePendantBeanList());
                    pendantTierBean.setShowTierInfo(TierSelPop.this.t1(str) ? "不展示" : "未使用");
                    TierSelPop.this.k.notifyItemChanged(i);
                    return;
                }
            }
        }

        @Override // com.luxin.yichuang.pop.TierPendantRelevancePop.l
        public void b(String str, BgBean.RelevancePendantBean relevancePendantBean) {
            PendantCustomEntity usePendantCustomEntity;
            for (int i = 0; i < TierSelPop.this.n.size(); i++) {
                PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.n.get(i);
                if (TextUtils.equals(str, pendantTierBean.getTierName())) {
                    if (relevancePendantBean != null && (usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity()) != null && usePendantCustomEntity.getId().longValue() == relevancePendantBean.getId()) {
                        pendantTierBean.setShowTierInfo(relevancePendantBean.getPendantName());
                    }
                    TierSelPop.this.k.notifyItemChanged(i);
                    return;
                }
            }
        }

        @Override // com.luxin.yichuang.pop.TierPendantRelevancePop.l
        public void c(String str, boolean z) {
            for (int i = 0; i < TierSelPop.this.n.size(); i++) {
                PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.n.get(i);
                if (TextUtils.equals(str, pendantTierBean.getTierName())) {
                    TierSelPop.this.F0(pendantTierBean, i, false, z);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements TierDjwPop.c {
        public q() {
        }

        @Override // com.luxin.yichuang.pop.TierDjwPop.c
        public void a(int i) {
            for (int i2 = 0; i2 < TierSelPop.this.k.getData().size(); i2++) {
                PendantTierBean pendantTierBean = (PendantTierBean) TierSelPop.this.k.getItem(i2);
                if (TextUtils.equals(pendantTierBean.getTierName(), "D")) {
                    pendantTierBean.setDjwShowOrHide(i);
                    TierSelPop.this.k.notifyItemChanged(i2);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TierSelPop.this.s1();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements Runnable {
        public s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TierSelPop.this.p.o()) {
                return;
            }
            TierSelPop.this.p.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends TypeToken<List<BgBean>> {
        public t(TierSelPop tierSelPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends TypeToken<List<BgBean>> {
        public u(TierSelPop tierSelPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface v {
        void a(String str);

        void b();

        void c(int i);

        void d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TierSelPop(BaseActivity baseActivity, ZbSettingConfig zbSettingConfig) {
        super(baseActivity);
        this.m = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        new ArrayList();
        this.z = baseActivity;
        W(8388693);
        P(false);
        T(false);
        Q(baseActivity.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.rvTier.setLayoutManager(new LinearLayoutManager(i()));
        TierSelAdapter tierSelAdapter = new TierSelAdapter(arrayList);
        this.k = tierSelAdapter;
        tierSelAdapter.addChildClickViewIds(new int[]{R.id.tv_tier, R.id.iv_gj_show_hide, R.id.iv_rx_state, R.id.view_no_permission, R.id.iv_djw_state});
        tierSelAdapter.setOnItemChildClickListener(new k());
        this.rvTier.setAdapter(tierSelAdapter);
        this.rvTier.addOnScrollListener(new n());
        TierPortraitSettingPop tierPortraitSettingPop = new TierPortraitSettingPop(i());
        this.o = tierPortraitSettingPop;
        tierPortraitSettingPop.s0(zbSettingConfig);
        TierQgBgSelPop tierQgBgSelPop = new TierQgBgSelPop(i());
        this.p = tierQgBgSelPop;
        tierQgBgSelPop.N0(new o());
        TierPendantRelevancePop tierPendantRelevancePop = new TierPendantRelevancePop(i(), zbSettingConfig);
        this.q = tierPendantRelevancePop;
        tierPendantRelevancePop.S0(new p());
        char[] charArray = "ABCUVW".toCharArray();
        this.B = new ArrayList();
        for (char c2 : charArray) {
            this.B.add(String.valueOf(c2));
        }
        TierDjwPop tierDjwPop = new TierDjwPop(i());
        this.C = tierDjwPop;
        tierDjwPop.u0(new q());
        A0();
    }

    public void A0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q1(), new m());
    }

    public int B0() {
        return this.D;
    }

    public final List<BgBean.RelevancePendantBean> C0(String str) {
        ArrayList arrayList = new ArrayList();
        for (BgBean.RelevancePendantBean relevancePendantBean : this.s.getRelevancePendantBeanList()) {
            if (TextUtils.equals(relevancePendantBean.getTier(), str)) {
                arrayList.add(relevancePendantBean);
            }
        }
        return arrayList;
    }

    public BgBean.RelevancePendantBean D0(String str) {
        for (BgBean.RelevancePendantBean relevancePendantBean : this.s.getRelevancePendantBeanList()) {
            if (TextUtils.equals(relevancePendantBean.getTier(), str)) {
                return relevancePendantBean;
            }
        }
        return null;
    }

    public final String E0() {
        ArrayList<String> arrayList = new ArrayList(this.m);
        Collections.reverse(arrayList);
        String str = "";
        for (String str2 : arrayList) {
            if (str.length() >= 8) {
                return str;
            }
            str = str + str2;
        }
        glide.w_.a.m.a.b("ddd", "tierRelation:" + str);
        return str;
    }

    public final void F0(PendantTierBean pendantTierBean, int i2, boolean z, boolean z2) {
        String str;
        BgBean.RelevancePendantBean D0;
        PendantCustomEntity pendantCustomEntity;
        m1 l2;
        String str2;
        m1 l3;
        boolean z3 = false;
        if (pendantTierBean.isShowGjLayer()) {
            str = glide.r_.a.n.d.r(this.s.getPendantTierShowHideInfo(), pendantTierBean.getTierName(), false);
            pendantTierBean.setShowGjLayer(false);
            this.k.notifyItemChanged(i2);
            PendantCustomEntity i3 = glide.r_.a.n.d.i(pendantTierBean.getTierName());
            if (i3 == null || (l3 = x.l(i3.getTier())) == null) {
                str2 = "图层已隐藏";
            } else {
                str2 = "素材“" + i3.getPendantName() + "”已隐藏";
                glide.a_.c_.k V = l3.V();
                if (V != null) {
                    V.pause();
                }
                l3.G0(false);
                if (this.k.c() == i2) {
                    q.a.a.c.c().l(new glide.r_.a.d.k(281));
                }
            }
            if (!z) {
                glide.w_.a.m.b.f(str2);
            }
        } else {
            String r2 = glide.r_.a.n.d.r(this.s.getPendantTierShowHideInfo(), pendantTierBean.getTierName(), true);
            pendantTierBean.setShowGjLayer(true);
            this.k.notifyItemChanged(i2);
            PendantCustomEntity i4 = glide.r_.a.n.d.i(pendantTierBean.getTierName());
            StringBuilder sb = new StringBuilder();
            sb.append("useEntity != null:");
            sb.append(i4 != null);
            glide.w_.a.m.a.b("aaxx", sb.toString());
            String str3 = "图层已开启";
            if (i4 == null || (l2 = x.l(i4.getTier())) == null) {
                z3 = true;
            } else {
                glide.a_.c_.k V2 = l2.V();
                if (V2 != null) {
                    V2.start();
                }
                l2.G0(true);
                str3 = "素材“" + i4.getPendantName() + "”展示中";
                if (this.k.c() == i2) {
                    q.a.a.c.c().l(new glide.r_.a.d.k(280));
                }
            }
            if (z3 && z2 && (D0 = D0(pendantTierBean.getTierName())) != null && (pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(D0), PendantCustomEntity.class)) != null) {
                pendantCustomEntity.setRelevance(true);
                this.t.k(pendantCustomEntity, null);
                str3 = "素材“" + pendantCustomEntity.getPendantName() + "”展示中";
            }
            if (!z) {
                glide.w_.a.m.b.f(str3);
            }
            str = r2;
        }
        if (z) {
            glide.r_.a.n.d.t(pendantTierBean.getTierName(), pendantTierBean.isShowGjLayer() ? 1 : 0);
        } else {
            glide.r_.a.n.d.t(pendantTierBean.getTierName(), -1);
            this.s.setPendantTierShowHideInfo(str);
            TemplateEntity F = glide.r_.a.n.g.s.i().F(this.s);
            this.u = F;
            PendantView pendantView = this.t;
            if (pendantView != null) {
                pendantView.M(F, this.v);
                this.t.N(this.u, 2);
            }
            this.w = true;
            this.q.V0(this.s);
        }
        this.q.X0(pendantTierBean.isShowGjLayer(), pendantTierBean.getTierName());
        if (pendantTierBean.isShowGjLayer()) {
            U0("Z151_" + pendantTierBean.getTierName());
            return;
        }
        U0("Z152_" + pendantTierBean.getTierName());
    }

    public void G0() {
        if (this.llPopContentView.getVisibility() == 8) {
            this.llPopContentView.setVisibility(0);
            this.ivZk.setVisibility(8);
        }
        this.C.a0();
        this.J = false;
    }

    public final boolean H0() {
        if (System.currentTimeMillis() - this.A < 1200) {
            return true;
        }
        this.A = System.currentTimeMillis();
        return false;
    }

    public boolean I0() {
        return this.E;
    }

    public boolean J0() {
        return this.J;
    }

    public void K0() {
        this.C.j0();
    }

    public void L0(String str) {
    }

    public void M0(int i2) {
        for (int i3 = 0; i3 < this.k.getData().size(); i3++) {
            PendantTierBean pendantTierBean = (PendantTierBean) this.k.getItem(i3);
            if (TextUtils.equals(pendantTierBean.getTierName(), "D")) {
                this.C.s0(i2);
                if (i2 == 3) {
                    pendantTierBean.setDjwShowOrHide(1);
                } else {
                    pendantTierBean.setDjwShowOrHide(2);
                }
                this.C.v0();
                this.k.notifyItemChanged(i3);
                return;
            }
        }
    }

    public void N0() {
        Iterator<PendantTierBean> it = this.n.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PendantTierBean next = it.next();
            String tierName = next.getTierName();
            if (TextUtils.equals("A", tierName) || TextUtils.equals("B", tierName) || TextUtils.equals("C", tierName) || TextUtils.equals("U", tierName) || TextUtils.equals("V", tierName) || TextUtils.equals("W", tierName)) {
                next.setShowTierInfo(t1(tierName) ? "不展示" : "未使用");
                next.setUsePendantCustomEntity(null);
                Iterator<PendantCustomEntity> it2 = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        PendantCustomEntity next2 = it2.next();
                        if (TextUtils.equals(next2.getTier(), tierName)) {
                            next2.setSel(true);
                            next.setUsePendantCustomEntity(next2);
                            next.setShowTierInfo(next2.getPendantName());
                            next.setRelevancePedantList(this.s.getRelevancePendantBeanList());
                            break;
                        }
                    }
                }
            }
        }
        this.k.g(this.s.getRxAlpha());
        this.k.notifyDataSetChanged();
        int c2 = this.k.c();
        String d2 = this.k.d();
        boolean z = TextUtils.equals("A", d2) || TextUtils.equals("B", d2) || TextUtils.equals("C", d2) || TextUtils.equals("U", d2) || TextUtils.equals("V", d2) || TextUtils.equals("W", d2);
        glide.w_.a.m.a.b("aatt", "refreshPendant_tier:" + d2);
        if (z) {
            this.q.O0();
            this.q.Y0(this.s, d2, this.n.get(c2).getUsePendantCustomEntity());
            if (!this.q.o() && (this.q.I0() == null || !this.q.I0().o())) {
                s1();
            }
            v vVar = this.r;
            if (vVar != null) {
                vVar.a(d2);
                glide.w_.a.m.a.b("aacc", "refreshPendant_onSetTier");
            }
        }
    }

    public void O0(String str) {
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            PendantTierBean pendantTierBean = this.n.get(i2);
            if (TextUtils.equals(str, pendantTierBean.getTierName())) {
                pendantTierBean.setShowGjLayer(true);
                this.k.notifyItemChanged(i2);
                this.q.X0(pendantTierBean.isShowGjLayer(), str);
                return;
            }
        }
    }

    public void P0() {
        TierPortraitSettingPop tierPortraitSettingPop = this.o;
        if (tierPortraitSettingPop != null) {
            tierPortraitSettingPop.p0();
        }
    }

    public void Q0() {
        this.p.K0();
    }

    public void R0() {
        PendantView pendantView = this.t;
        if (pendantView != null) {
            pendantView.s();
        }
        this.C.f();
        this.p.f();
        this.q.f();
        z0();
        if (this.w) {
            i0 i0Var = new i0();
            i0Var.j(1);
            q.a.a.c.c().l(i0Var);
            q.a.a.c.c().l(new j0(3, ""));
            this.w = false;
        }
        glide.r_.a.n.d.d = false;
        this.o.f();
        f();
        q.a.a.c.c().l(new glide.r_.a.d.p("pop_edit_finish"));
    }

    public void S0() {
        TierSelAdapter tierSelAdapter;
        if (this.s == null || (tierSelAdapter = this.k) == null) {
            return;
        }
        String d2 = tierSelAdapter.d();
        if (TextUtils.isEmpty(d2) || "PD背景".contains(d2)) {
            return;
        }
        this.s.setCurSelTier(this.k.d());
        this.s.setCurSelTierTime(System.currentTimeMillis());
        glide.r_.a.n.g.s.i().F(this.s);
        u0 u0Var = new u0();
        u0Var.l(22);
        q.a.a.c.c().l(u0Var);
    }

    public void T0(float f2, float f3, float f4) {
        this.C.l0(f2, f3, f4);
    }

    public synchronized void U0(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.D(str);
        }
    }

    public void V0(int i2) {
        this.C.o0(i2);
    }

    public void W0(BgBean bgBean) {
        this.s = bgBean;
        this.o.k0(bgBean);
        this.o.o0(this.s);
    }

    public void X0() {
        this.p.M0();
    }

    public void Y0(boolean z) {
        this.F = z;
        this.C.p0(z);
        StringBuilder sb = new StringBuilder();
        sb.append("tierSelAdapter == null：");
        sb.append(this.k == null);
        glide.w_.a.m.a.b("aaxx", sb.toString());
        if (this.k == null) {
            return;
        }
        for (int i2 = 0; i2 < this.k.getData().size(); i2++) {
            PendantTierBean pendantTierBean = (PendantTierBean) this.k.getItem(i2);
            if (TextUtils.equals(pendantTierBean.getTierName(), "D")) {
                if (this.F) {
                    this.G = 3;
                    if (pendantTierBean.getDjwShowOrHide() != 1) {
                        pendantTierBean.setDjwShowOrHide(1);
                        this.C.r0(1, false);
                    }
                }
                this.k.e(this.F);
                this.k.notifyItemChanged(i2);
                return;
            }
        }
    }

    public void Z0(String str) {
        this.C.q0(str);
    }

    public void a1(int i2) {
        this.G = i2;
        this.C.s0(i2);
    }

    public View b() {
        View e2 = e(R.layout.pop_tier_sel);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void b0(View view) {
        super.b0(view);
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    public void b1(int i2) {
        TierPortraitSettingPop tierPortraitSettingPop = this.o;
        if (tierPortraitSettingPop != null) {
            tierPortraitSettingPop.n0(i2);
        }
    }

    public void c1(String str) {
        TierSelAdapter tierSelAdapter = this.k;
        if (tierSelAdapter != null) {
            tierSelAdapter.f(str);
        }
    }

    public void d1(v vVar) {
        this.r = vVar;
    }

    public void e1(PendantView pendantView) {
        this.t = pendantView;
        this.q.U0(pendantView);
        this.o.l0(pendantView);
    }

    public void f() {
        super.f();
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        S0();
        q.a.a.c.c().r(this);
    }

    public void f1(boolean z) {
        this.o.m0(z);
        TierSelAdapter tierSelAdapter = this.k;
        if (tierSelAdapter != null) {
            tierSelAdapter.h(z);
        }
    }

    public void g1(List<BgBean.ProductBean> list, int i2, boolean z) {
    }

    public void h1(List<BgBean.ProductBean> list, boolean z, int i2) {
        int i3 = 0;
        for (PendantTierBean pendantTierBean : this.n) {
            if (TextUtils.equals("前景", pendantTierBean.getTierName())) {
                BgBean.ProductBean productBean = list.size() > i2 ? list.get(i2) : null;
                if (productBean != null) {
                    pendantTierBean.setShowTierInfo("前景:" + productBean.getName());
                } else {
                    pendantTierBean.setShowTierInfo("前景:未使用");
                }
                if (!z) {
                    pendantTierBean.setShowTierInfo("前景:已隐藏");
                }
                this.k.notifyItemChanged(i3);
                return;
            }
            i3++;
        }
    }

    public void i1(int i2) {
        this.v = i2;
    }

    public final void j1(int i2) {
        if (glide.r_.a.n.d.d) {
            PendantView pendantView = this.t;
            if (pendantView != null) {
                pendantView.s();
            }
            String tierName = this.n.get(i2).getTierName();
            String d2 = this.k.d();
            boolean z = TextUtils.equals("前景", d2) || TextUtils.equals("背景", d2);
            if (!(TextUtils.equals("前景", tierName) || TextUtils.equals("背景", tierName)) || !z) {
                this.p.P0();
                this.p.f();
            }
            boolean z2 = !TextUtils.isEmpty(d2) && "ABCUVW".contains(d2);
            boolean z3 = !TextUtils.isEmpty(tierName) && "ABCUVW".contains(tierName);
            this.q.G0();
            if (!z3 || !z2) {
                this.q.a1();
                this.q.f();
            }
            this.k.i(i2);
            this.k.notifyDataSetChanged();
            p1(i2);
            glide.w_.a.m.a.b("aaae", "tier:" + tierName + ",lastTier:" + d2);
            if (this.r != null && !TextUtils.equals(tierName, d2)) {
                this.r.a(tierName);
            }
            TextUtils.equals("P", d2);
            if (!TextUtils.equals("P", tierName)) {
                this.o.t0();
                this.o.i0();
                this.o.f();
            }
            this.q.f();
            if (this.q.I0() != null && this.q.I0().o()) {
                this.q.I0().f();
            }
            if (!TextUtils.equals("D", tierName) && this.C.o()) {
                this.C.f();
            }
            tierName.hashCode();
            char c2 = 65535;
            switch (tierName.hashCode()) {
                case 65:
                    if (tierName.equals("A")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 66:
                    if (tierName.equals("B")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 67:
                    if (tierName.equals("C")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 68:
                    if (tierName.equals("D")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 80:
                    if (tierName.equals("P")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 85:
                    if (tierName.equals("U")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 86:
                    if (tierName.equals("V")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 87:
                    if (tierName.equals("W")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 679362:
                    if (tierName.equals("前景")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1048355:
                    if (tierName.equals("背景")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                case 5:
                case 6:
                case 7:
                    this.q.Y0(this.s, tierName, this.n.get(i2).getUsePendantCustomEntity());
                    this.q.K0();
                    this.q.P0();
                    this.rvTier.postDelayed(new r(), 50L);
                    break;
                case 3:
                    if (!this.C.o()) {
                        this.C.a0();
                        break;
                    }
                    break;
                case 4:
                    if (!this.o.o()) {
                        this.o.a0();
                        break;
                    }
                    break;
                case '\b':
                    this.p.J0(false);
                    this.rvTier.postDelayed(new s(), 50L);
                    break;
                case '\t':
                    this.p.J0(true);
                    if (!this.p.o()) {
                        this.p.a0();
                        break;
                    }
                    break;
            }
            q.a.a.c.c().l(new glide.r_.a.d.p("pop_edit_sel_tire"));
        }
    }

    public void k1(String str) {
        Iterator<PendantTierBean> it = this.n.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().getTierName())) {
                j1(i2);
                return;
            }
            i2++;
        }
    }

    public void l1(TemplateEntity templateEntity, int i2, boolean z, int i3) {
        int i4;
        if (this.k == null) {
            return;
        }
        this.v = i2;
        if (templateEntity == null) {
            return;
        }
        this.u = templateEntity;
        this.q.W0(templateEntity, i2);
        String d2 = this.k.d();
        glide.w_.a.m.a.b("aatt", "之前选中的层级：" + d2);
        List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new u(this).getType());
        if (list.size() <= i2) {
            return;
        }
        BgBean bgBean = list.get(i2);
        this.s = bgBean;
        this.k.g(bgBean.getRxAlpha());
        glide.w_.a.m.a.b("aacc", "RelevancePendantBeanList().size:" + this.s.getRelevancePendantBeanList().size());
        this.p.L0(templateEntity, list, this.s, i2);
        this.C.t0(this.s);
        this.o.k0(this.s);
        this.l = this.s.getTierRelation();
        glide.w_.a.m.a.b("aaax", "setTierData:" + this.l);
        this.k.j(this.l);
        if (glide.r_.a.n.d.g) {
            this.l = glide.r_.a.n.d.b;
        }
        this.m.clear();
        this.m.addAll(d0.d(this.l));
        Collections.reverse(this.m);
        if (this.m.size() >= 8) {
            this.ivAddTier.setImageResource(R.drawable.icon_zb_edit_add_tier0);
            this.ivAddTier.setEnabled(false);
        } else {
            this.ivAddTier.setImageResource(R.drawable.icon_zb_edit_add_tier1);
            this.ivAddTier.setEnabled(true);
        }
        this.n.clear();
        this.D = -1;
        int i5 = 0;
        int i6 = 0;
        for (String str : this.m) {
            PendantTierBean pendantTierBean = new PendantTierBean();
            pendantTierBean.setTierName(str);
            if (TextUtils.equals(str, "P")) {
                pendantTierBean.setShowTierInfo("人像");
            } else if (TextUtils.equals(str, "D")) {
                pendantTierBean.setShowTierInfo("多机位投屏");
                this.k.e(this.F);
                if (!this.F) {
                    pendantTierBean.setDjwShowOrHide(this.s.getDjwShowOrHide());
                } else if (this.G == 3) {
                    pendantTierBean.setDjwShowOrHide(1);
                } else {
                    pendantTierBean.setDjwShowOrHide(2);
                }
                pendantTierBean.setDjwCut(this.s.getDjwCut());
                i5 = i6;
            } else {
                pendantTierBean.setShowTierInfo(t1(str) ? "不展示" : "未使用");
                if (i6 == 0) {
                    pendantTierBean.setPendantOneTier(true);
                }
                int l2 = glide.r_.a.n.d.l(pendantTierBean.getTierName());
                if (l2 != -1) {
                    pendantTierBean.setShowGjLayer(l2 == 1);
                } else {
                    pendantTierBean.setShowGjLayer(glide.r_.a.n.d.k(this.s.getPendantTierShowHideInfo(), str));
                }
                if (this.D == -1) {
                    this.D = i6;
                    this.E = pendantTierBean.isShowGjLayer();
                }
            }
            i6++;
            this.n.add(pendantTierBean);
        }
        if (!glide.w_.a.m.i.a("djw_is_gl_set") && (i4 = this.D) > i5) {
            this.D = i4 - 1;
        }
        PendantTierBean pendantTierBean2 = new PendantTierBean();
        pendantTierBean2.setTierName("背景");
        pendantTierBean2.setShowTierInfo("背景:" + this.s.getBgName());
        if (list.size() > i2) {
            list.remove(i2);
            list.add(0, this.s);
        }
        pendantTierBean2.setBgBeanList(list);
        this.n.add(pendantTierBean2);
        String str2 = "";
        int i7 = 0;
        int i8 = -1;
        for (PendantTierBean pendantTierBean3 : this.n) {
            String tierName = pendantTierBean3.getTierName();
            if (TextUtils.equals(tierName, d2)) {
                i8 = i7;
            }
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PendantCustomEntity next = it.next();
                if (TextUtils.equals(next.getTier(), tierName)) {
                    pendantTierBean3.setUsePendantCustomEntity(next);
                    pendantTierBean3.setShowTierInfo(next.getPendantName());
                    break;
                }
            }
            Iterator<BgBean.RelevancePendantBean> it2 = this.s.getRelevancePendantBeanList().iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(it2.next().getTier(), tierName)) {
                    pendantTierBean3.setRelevancePedantList(this.s.getRelevancePendantBeanList());
                    if (glide.r_.a.n.d.k(this.s.getPendantTierShowHideInfo(), tierName) && TextUtils.isEmpty(str2)) {
                        str2 = tierName;
                    }
                }
            }
            i7++;
        }
        String str3 = TextUtils.isEmpty(str2) ? "背景" : str2;
        this.k.notifyDataSetChanged();
        this.o.o0(this.s);
        if (this.H) {
            this.H = false;
            if (TextUtils.isEmpty(this.I)) {
                if (i8 == -1 || i8 == this.k.c()) {
                    return;
                }
                glide.w_.a.m.a.b("aatt", "之前选的图层和现在bg数据的position不一致了：");
                k1(d2);
                return;
            }
            if ("PD背景".contains(this.I)) {
                k1(this.I);
            } else {
                String curSelTier = this.s.getCurSelTier();
                boolean z2 = System.currentTimeMillis() - this.s.getCurSelTierTime() <= 3600000;
                if (TextUtils.isEmpty(curSelTier) || !z2) {
                    k1(str3);
                } else if (this.m.contains(curSelTier)) {
                    k1(curSelTier);
                }
            }
            this.I = "";
        }
    }

    public final void m1(String str, PendantTierBean pendantTierBean, boolean z) {
        int i2;
        if (TextUtils.equals(pendantTierBean.getTierName(), "背景")) {
            return;
        }
        int indexOf = this.m.indexOf(str);
        boolean z2 = false;
        if (z) {
            i2 = indexOf - 1;
            if (!glide.w_.a.m.i.a("djw_is_gl_set") && this.m.indexOf("D") == i2) {
                i2--;
            }
            if (i2 < 0) {
                if (str.equals("P")) {
                    glide.w_.a.m.b.f(i().getString(R.string.portrait_tier) + "已经在最顶层了");
                } else {
                    glide.w_.a.m.b.f(d0.a(str) + "已经在最顶层了");
                }
            }
            z2 = true;
        } else {
            i2 = indexOf + 1;
            if (!glide.w_.a.m.i.a("djw_is_gl_set") && this.m.indexOf("D") == i2) {
                i2++;
            }
            if (i2 >= this.m.size()) {
                if (str.equals("P")) {
                    glide.w_.a.m.b.f(i().getString(R.string.portrait_tier) + "已经在最底层了");
                } else {
                    glide.w_.a.m.b.f(d0.a(str) + "已经在最底层了");
                }
            }
            z2 = true;
        }
        if (z2) {
            this.m.remove(str);
            this.m.add(i2, str);
            this.n.remove(pendantTierBean);
            this.n.add(i2, pendantTierBean);
            this.k.i(i2);
            p1(i2);
            this.k.notifyDataSetChanged();
            String E0 = E0();
            this.l = E0;
            this.k.j(E0);
            if (glide.r_.a.n.d.g) {
                glide.r_.a.n.d.b = this.l;
            } else {
                glide.w_.a.m.a.b("aaae", "更新的层级：" + this.l);
                TemplateEntity I = glide.r_.a.n.g.s.i().I(this.u, this.v, this.l);
                this.u = I;
                this.t.l(I);
                this.w = true;
            }
            glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
            kVar.e(this.l);
            kVar.f(4);
            q.a.a.c.c().l(kVar);
        }
    }

    public void n1(TemplateEntity templateEntity, BgBean bgBean) {
        this.u = templateEntity;
        this.s = bgBean;
        List<PendantTierBean> list = this.n;
        if (list != null && this.k != null && list.size() > this.k.c()) {
            this.q.Y0(this.s, this.k.d(), this.n.get(this.k.c()).getUsePendantCustomEntity());
        }
        this.o.o0(this.s);
        this.p.L0(this.u, (List) glide.w_.a.m.f.c().fromJson(this.u.getBgBeanJson(), new t(this).getType()), this.s, this.v);
    }

    public void o1(ZbSettingConfig zbSettingConfig) {
        this.p.O0(zbSettingConfig);
        TierPortraitSettingPop tierPortraitSettingPop = this.o;
        if (tierPortraitSettingPop != null) {
            tierPortraitSettingPop.r0(zbSettingConfig);
        }
    }

    @OnClick({R.id.iv_zk, R.id.iv_add_tier, R.id.iv_delete_tier, R.id.iv_edit_tc, R.id.iv_sq, R.id.iv_tier_up, R.id.iv_tier_down, R.id.ll_btn_frames, R.id.ll_btn_voice, R.id.tv_btn_update_bg, R.id.iv_last_cj, R.id.iv_pop_next_cj})
    public void onClick(View view) {
        glide.w_.a.m.a.b("aaae", "点击按钮：");
        boolean z = true;
        boolean z2 = false;
        switch (view.getId()) {
            case R.id.iv_add_tier /* 2131362354 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.e0);
                    return;
                }
                String tierRelation = this.s.getTierRelation();
                List<String> d2 = d0.d(tierRelation);
                for (String str : this.B) {
                    if (!d2.contains(str)) {
                        String str2 = tierRelation + str;
                        this.s.setTierRelation(str2);
                        glide.w_.a.m.a.b("aaae", "新增层级后层级关系：" + this.s.getTierRelation());
                        this.u = glide.r_.a.n.g.s.i().F(this.s);
                        this.l = str2;
                        this.k.j(str2);
                        String str3 = this.l;
                        glide.r_.a.n.d.c = str3;
                        d0.a = str2;
                        if (glide.r_.a.n.d.g) {
                            glide.r_.a.n.d.b = str3;
                        }
                        glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
                        kVar.e(str3);
                        kVar.f(4);
                        q.a.a.c.c().l(kVar);
                        l1(this.u, this.v, false, 0);
                        k1(str);
                        TierAddEndPop tierAddEndPop = new TierAddEndPop(i());
                        tierAddEndPop.g0(d0.c(str));
                        tierAddEndPop.e0(new a());
                        tierAddEndPop.f0(new b(str));
                        tierAddEndPop.a0();
                        return;
                    }
                }
                return;
            case R.id.iv_delete_tier /* 2131362430 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.e0);
                    return;
                }
                String d3 = this.k.d();
                if (C0(this.k.d()).size() <= 0) {
                    y0(d3);
                    return;
                }
                TipPop tipPop = new TipPop(i());
                tipPop.l0("当前层有素材，您确定要删除吗？");
                tipPop.p0(new c(d3));
                tipPop.a0();
                return;
            case R.id.iv_edit_tc /* 2131362459 */:
                R0();
                return;
            case R.id.iv_last_cj /* 2131362568 */:
                this.I = this.k.d();
                this.H = true;
                v vVar = this.r;
                if (vVar != null) {
                    vVar.c(1);
                    return;
                }
                return;
            case R.id.iv_pop_next_cj /* 2131362660 */:
                this.I = this.k.d();
                this.H = true;
                v vVar2 = this.r;
                if (vVar2 != null) {
                    vVar2.c(2);
                    return;
                }
                return;
            case R.id.iv_sq /* 2131362757 */:
                if (this.llPopContentView.getVisibility() == 0) {
                    this.llPopContentView.setVisibility(8);
                    this.ivZk.setVisibility(0);
                    return;
                }
                return;
            case R.id.iv_tier_down /* 2131362797 */:
                PendantTierBean pendantTierBean = this.n.get(this.k.c());
                if (!glide.w_.a.b.b.y() && pendantTierBean.isPendant() && !glide.w_.a.b.b.f416f) {
                    glide.r_.a.g.e.n("多层体验");
                    z = false;
                }
                if (z) {
                    m1(pendantTierBean.getTierName(), pendantTierBean, false);
                    return;
                }
                return;
            case R.id.iv_tier_up /* 2131362801 */:
                PendantTierBean pendantTierBean2 = this.n.get(this.k.c());
                if (glide.w_.a.b.b.y() || !pendantTierBean2.isPendant() || glide.w_.a.b.b.f416f) {
                    z2 = true;
                } else {
                    glide.r_.a.g.e.n("多层体验");
                }
                if (z2) {
                    m1(pendantTierBean2.getTierName(), pendantTierBean2, true);
                    return;
                }
                return;
            case R.id.iv_zk /* 2131362913 */:
                if (this.llPopContentView.getVisibility() == 8) {
                    this.llPopContentView.setVisibility(0);
                    this.ivZk.setVisibility(8);
                    return;
                }
                return;
            case R.id.ll_btn_frames /* 2131363002 */:
                v vVar3 = this.r;
                if (vVar3 != null) {
                    vVar3.b();
                    return;
                }
                return;
            case R.id.ll_btn_voice /* 2131363055 */:
                v vVar4 = this.r;
                if (vVar4 != null) {
                    vVar4.d();
                    return;
                }
                return;
            case R.id.tv_btn_update_bg /* 2131364550 */:
                if (H0()) {
                    return;
                }
                TipPop tipPop2 = new TipPop(this.z);
                tipPop2.l0("是否要上传当前场景?");
                tipPop2.j0("取消");
                tipPop2.i0("确定");
                tipPop2.p0(new d());
                tipPop2.a0();
                return;
            default:
                return;
        }
    }

    public final void p1(int i2) {
        glide.w_.a.m.a.b("aaae", "position:" + i2);
        glide.w_.a.m.a.b("aaae", "pendantTierBeanList.size():" + this.n.size());
        if (this.m.size() >= 8) {
            this.ivAddTier.setImageResource(R.drawable.icon_zb_edit_add_tier0);
            this.ivAddTier.setEnabled(false);
        } else {
            this.ivAddTier.setImageResource(R.drawable.icon_zb_edit_add_tier1);
            this.ivAddTier.setEnabled(true);
        }
        this.ivTierUp.setImageResource(R.drawable.icon_zb_edit_up0);
        this.ivTierDown.setImageResource(R.drawable.icon_zb_edit_down0);
        this.ivTierUp.setEnabled(false);
        this.ivTierDown.setEnabled(false);
        this.ivDeleteTier.setImageResource(R.drawable.icon_zb_edit_sub_tier0);
        this.ivDeleteTier.setEnabled(false);
        String tierName = this.n.get(i2).getTierName();
        if (i2 == 0) {
            this.ivTierDown.setImageResource(R.drawable.icon_zb_edit_down1);
            this.ivTierDown.setEnabled(true);
            if (TextUtils.equals("P", tierName) || TextUtils.equals("D", tierName)) {
                return;
            }
            this.ivDeleteTier.setImageResource(R.drawable.icon_zb_edit_sub_tier1);
            this.ivDeleteTier.setEnabled(true);
            return;
        }
        if (i2 == this.n.size() - 1) {
            return;
        }
        if (i2 == this.n.size() - 2) {
            this.ivTierUp.setImageResource(R.drawable.icon_zb_edit_up1);
            this.ivTierUp.setEnabled(true);
            if (TextUtils.equals("P", tierName) || TextUtils.equals("D", tierName)) {
                return;
            }
            this.ivDeleteTier.setImageResource(R.drawable.icon_zb_edit_sub_tier1);
            this.ivDeleteTier.setEnabled(true);
            return;
        }
        this.ivTierUp.setImageResource(R.drawable.icon_zb_edit_up1);
        this.ivTierDown.setImageResource(R.drawable.icon_zb_edit_down1);
        this.ivTierUp.setEnabled(true);
        this.ivTierDown.setEnabled(true);
        if (TextUtils.equals("P", tierName) || TextUtils.equals("D", tierName)) {
            return;
        }
        this.ivDeleteTier.setImageResource(R.drawable.icon_zb_edit_sub_tier1);
        this.ivDeleteTier.setEnabled(true);
    }

    public void q1() {
        if (this.llPopContentView.getVisibility() == 0) {
            this.llPopContentView.setVisibility(8);
            this.ivZk.setVisibility(0);
        }
        this.C.f();
        this.J = true;
    }

    public void r1(boolean z) {
        v vVar;
        if (!z || (vVar = this.r) == null) {
            return;
        }
        vVar.a(this.k.d());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshBgBean(glide.r_.a.d.p pVar) {
        TierPendantRelevancePop tierPendantRelevancePop;
        if (!pVar.a().equals("sel_pop_bgbean_refresh")) {
            if (pVar.a().equals("tier_sel_pop_close")) {
                R0();
                return;
            } else {
                if (!pVar.a().equals("follow_change") || (tierPendantRelevancePop = this.q) == null) {
                    return;
                }
                tierPendantRelevancePop.N0();
                return;
            }
        }
        glide.w_.a.m.a.b("aatt", "SEL_POP_BGBEAN_REFRESH");
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.u.getId());
        this.u = B;
        this.s = (BgBean) ((List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new g(this).getType())).get(this.v);
        PendantView pendantView = this.t;
        if (pendantView != null) {
            pendantView.N(this.u, 2);
        }
        N0();
        this.w = true;
    }

    public void s1() {
        glide.w_.a.m.a.b("aaat", "tierPendantRelevancePop.isShowing():" + this.q.o());
        if (this.q.o()) {
            return;
        }
        this.q.T0(this.k.b());
        this.q.a0();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void showOrHideEditPop(glide.r_.a.d.o oVar) {
        int i2 = oVar.a;
        if (i2 == 0) {
            r1(false);
        } else if (i2 == 1) {
            r1(true);
        }
    }

    public Animation t() {
        return m(0.0f, -1.0f, 100);
    }

    public boolean t1(String str) {
        Iterator<BgBean.RelevancePendantBean> it = this.s.getRelevancePendantBeanList().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getTier(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0187, code lost:
    
        if (r10.equals("W") == false) goto L36;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0172. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x01cf. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:89:0x026c. Please report as an issue. */
    @q.a.a.l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tierPendantChangeEvent(glide.r_.a.d.v0 r33) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.TierSelPop.tierPendantChangeEvent(glide.r_.a.d.v0):void");
    }

    public void u1(BgBean bgBean) {
        if (bgBean == null) {
            return;
        }
        this.z.y(200);
        this.z.C("开始准备上传场景");
        ArrayList arrayList = new ArrayList();
        bgBean.setScreenWidth(glide.w_.a.m.c.y());
        bgBean.setScreenHeight(glide.w_.a.m.c.x());
        bgBean.setYunJinDownloadJson(bgBean.getYunJinEntityJson());
        bgBean.setFenShenDownloadJson(bgBean.getFenShenJson());
        ArrayList arrayList2 = new ArrayList();
        if (TextUtils.isEmpty(bgBean.getDownloadUrl())) {
            arrayList.add(bgBean);
        } else {
            if (bgBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                bgBean.setDownloadUrl(bgBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
            }
            arrayList2.add(bgBean.getDownloadUrl());
        }
        List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
        if (productBeanList != null && productBeanList.size() > 0) {
            for (BgBean.ProductBean productBean : productBeanList) {
                if (TextUtils.isEmpty(productBean.getDownloadUrl())) {
                    arrayList.add(productBean);
                }
            }
        }
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                if (TextUtils.isEmpty(relevancePendantBean.getDownloadUrl())) {
                    arrayList.add(relevancePendantBean);
                } else {
                    if (relevancePendantBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                        relevancePendantBean.setDownloadUrl(relevancePendantBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                    }
                    arrayList2.add(relevancePendantBean.getDownloadUrl());
                }
            }
        }
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(arrayList2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new h(bgBean, arrayList));
    }

    public void v1(List<Object> list, TemplateEntity templateEntity, BgBean bgBean) {
        this.z.C("场景上传完成!");
        this.z.o();
        if (bgBean.getBgType() == 1) {
            bgBean.setBgType(0);
        }
        if (list.size() <= 0) {
            glide.t_.a.f.f("testupdate").f("上传的背景json为:" + glide.w_.a.m.f.a(bgBean));
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).K0(bgBean), new l(bgBean));
            bgBean.setThemeId(this.u.getId().longValue());
            glide.r_.a.n.g.s.i().F(bgBean);
            return;
        }
        TipPop tipPop = new TipPop(this.z);
        tipPop.l0("有" + list.size() + "张图片上传失败,是否继续重新上传?");
        tipPop.j0("取消");
        tipPop.i0("重试");
        tipPop.p0(new j(list, templateEntity, bgBean));
        tipPop.a0();
    }

    public void w1(List<Object> list, TemplateEntity templateEntity, BgBean bgBean) {
        String str;
        String pendantBgPath;
        int i2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        if (list.size() <= 0) {
            v1(arrayList2, templateEntity, bgBean);
            return;
        }
        this.z.C("正在进行场景上传0/" + list.size());
        for (Object obj : list) {
            if (obj instanceof BgBean) {
                pendantBgPath = ((BgBean) obj).getBgPath();
                i2 = 1;
            } else {
                if (obj instanceof BgBean.ProductBean) {
                    str = ((BgBean.ProductBean) obj).getProductPath();
                } else if (obj instanceof BgBean.RelevancePendantBean) {
                    pendantBgPath = ((BgBean.RelevancePendantBean) obj).getPendantBgPath();
                    i2 = 2;
                } else {
                    str = "";
                }
                pendantBgPath = str;
                i2 = 0;
            }
            File file = new File(pendantBgPath);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).F1(d0.b.c("file", file.getName(), h0.c(c0.d("multipart/form-data"), file)), i2, glide.w_.a.b.b.i()), new i(false, obj, arrayList, list, arrayList2, templateEntity, bgBean));
        }
    }

    public Animation x() {
        return m(-1.0f, 0.0f, 100);
    }

    public void x0() {
    }

    public BgBean x1(BgBean bgBean, BgBean bgBean2) {
        bgBean2.setServiceId(bgBean.getServiceId());
        if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() != 0) {
            for (int i2 = 0; i2 < bgBean.getProductBeanList().size(); i2++) {
                bgBean2.getProductBeanList().get(i2).setServiceId(bgBean.getProductBeanList().get(i2).getServiceId());
            }
        }
        if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() != 0) {
            for (int i3 = 0; i3 < bgBean.getRelevancePendantBeanList().size(); i3++) {
                bgBean2.getRelevancePendantBeanList().get(i3).setServiceId(bgBean.getRelevancePendantBeanList().get(i3).getServiceId());
            }
        }
        return bgBean2;
    }

    public final void y0(String str) {
        if (glide.r_.a.n.d.j(str) != null) {
            this.t.k(glide.r_.a.n.d.j(str), null);
        }
        PendantTierBean pendantTierBean = this.n.get(this.k.c());
        List<BgBean.RelevancePendantBean> C0 = C0(this.k.d());
        glide.w_.a.m.a.b("aaae", "删除层级前关联挂件数量：" + this.s.getRelevancePendantBeanList().size());
        this.s.getRelevancePendantBeanList().removeAll(C0);
        glide.w_.a.m.a.b("aaae", "删除层级后关联挂件数量：" + this.s.getRelevancePendantBeanList().size());
        String replace = this.s.getTierRelation().replace(str, "");
        this.s.setTierRelation(replace);
        this.l = replace;
        this.k.j(replace);
        String str2 = this.l;
        glide.r_.a.n.d.c = str2;
        glide.r_.a.p.d0.a = replace;
        if (glide.r_.a.n.d.g) {
            glide.r_.a.n.d.b = str2;
        }
        this.u = glide.r_.a.n.g.s.i().F(this.s);
        this.n.remove(pendantTierBean);
        int c2 = this.k.c();
        int i2 = c2 == 0 ? 0 : c2 - 1;
        if (!glide.w_.a.m.i.a("djw_is_gl_set") && TextUtils.equals("D", ((PendantTierBean) this.k.getItem(i2)).getTierName())) {
            i2 = i2 == 0 ? i2 + 1 : i2 - 1;
        }
        j1(i2);
        this.ivAddTier.setImageResource(R.drawable.icon_zb_edit_add_tier1);
        this.ivAddTier.setEnabled(true);
        this.m.clear();
        this.m.addAll(glide.r_.a.p.d0.d(this.l));
        Collections.reverse(this.m);
        glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
        kVar.e(this.l);
        kVar.f(4);
        q.a.a.c.c().l(kVar);
    }

    public void y1(String str) {
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            PendantTierBean pendantTierBean = this.n.get(i2);
            if (TextUtils.equals(str, pendantTierBean.getTierName())) {
                F0(pendantTierBean, i2, true, true);
                return;
            }
        }
    }

    public void z0() {
        this.o.f();
        this.p.f();
        this.q.f();
        if (this.q.I0() == null || !this.q.I0().o()) {
            return;
        }
        this.q.I0().f();
    }
}
