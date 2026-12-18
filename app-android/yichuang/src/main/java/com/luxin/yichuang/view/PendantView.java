package com.luxin.yichuang.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.pop.TierRelevancePendantSelPop;
import com.luxin.yichuang.pop.TierSelPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.PendantBatchClassifyActivity;
import com.luxin.yichuang.ui.fragment.PendantControlFragment;
import com.luxin.yichuang.ui.fragment.PendantCustomFragment;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.base.BaseActivity;
import glide.a_.c_.m1;
import glide.r_.a.d.i0;
import glide.r_.a.d.j0;
import glide.r_.a.d.w0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.g0;
import glide.r_.a.p.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantView extends RelativeLayout {
    public int a;
    public final List<Fragment> b;
    public PendantControlFragment c;
    public PendantCustomFragment d;
    public LSOSegmentLiveTest e;

    /* renamed from: f, reason: collision with root package name */
    public FragmentManager f191f;
    public TemplateEntity g;
    public int h;
    public boolean i;
    public TierRelevancePendantSelPop j;
    public j k;
    public i l;
    public TierSelPop m;

    @BindView(R.id.view_pager_stickers)
    public CanScrollViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements PendantCustomFragment.j0 {
        public a() {
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void a(TemplateEntity templateEntity) {
            PendantView.this.g = templateEntity;
            PendantView.this.k.a(PendantView.this.g, 5);
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void b(PendantCustomEntity pendantCustomEntity) {
            if (PendantView.this.c != null) {
                PendantView.this.c.v(pendantCustomEntity);
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void c(BgBean.RelevancePendantBean relevancePendantBean, PendantCustomEntity pendantCustomEntity) {
            if (PendantView.this.c != null) {
                PendantView.this.c.w(relevancePendantBean, pendantCustomEntity);
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void d(TemplateEntity templateEntity) {
            PendantView.this.g = templateEntity;
            PendantView.this.L(templateEntity, true);
            if (PendantView.this.k != null) {
                PendantView.this.k.a(PendantView.this.g, 0);
                glide.w_.a.m.a.b("aatt", "我的挂件内，选择了某个挂件关联:刷新场景组");
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void e(List<PendantCustomEntity> list) {
            if (PendantView.this.c != null) {
                PendantView.this.c.u(list, PendantView.this.i);
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void f() {
            if (PendantView.this.c != null) {
                PendantView.this.c.z();
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void g(int i) {
            if (i == 1) {
                PendantView.this.viewPager.setCurrentItem(1, false);
                return;
            }
            if (i == 2) {
                PendantView.this.viewPager.setCurrentItem(2, false);
            } else {
                if (i != 3 || PendantView.this.d == null) {
                    return;
                }
                PendantView.this.d.C0();
                PendantView.this.d.f1();
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void h(TemplateEntity templateEntity) {
            PendantView.this.g = templateEntity;
            PendantView.this.L(templateEntity, false);
            if (PendantView.this.k != null) {
                PendantView.this.k.a(PendantView.this.g, 4);
                glide.w_.a.m.a.b("aatt", "保存了声音开关大小的时候刷新到activity");
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantCustomFragment.j0
        public void i(TemplateEntity templateEntity, BgBean bgBean) {
            PendantView.this.g = templateEntity;
            if (PendantView.this.c != null) {
                PendantView.this.c.x(templateEntity, PendantView.this.h, false);
            }
            PendantView.this.m.n1(templateEntity, bgBean);
            if (PendantView.this.k != null) {
                PendantView.this.k.a(PendantView.this.g, 3);
                glide.w_.a.m.a.b("aatt", "我的挂件fragment里，将关联挂件数据同步到挂件列表的时候，有数据不同步的情况更新数据:刷新场景组");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements PendantControlFragment.j {
        public b() {
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantControlFragment.j
        public void a(String str) {
            if (PendantView.this.m != null) {
                PendantView.this.m.L0(str);
            }
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantControlFragment.j
        public void b(List<PendantTierBean> list, String str, PendantCustomEntity pendantCustomEntity) {
            PendantView.this.F(list, str, pendantCustomEntity);
        }

        @Override // com.luxin.yichuang.ui.fragment.PendantControlFragment.j
        public void c(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
            if (PendantView.this.d != null) {
                PendantView.this.d.i0(pendantCustomEntity, pendantCustomEntity2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TierRelevancePendantSelPop.c {
        public c() {
        }

        @Override // com.luxin.yichuang.pop.TierRelevancePendantSelPop.c
        public void onClose() {
            PendantView.this.R();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantView pendantView = PendantView.this;
            pendantView.a = pendantView.getHeight();
            PendantView.this.S();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PendantView.this.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ j0 a;

        public f(j0 j0Var) {
            this.a = j0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantView.this.G(this.a.b());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public final /* synthetic */ j0 a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements s.n {
            public a() {
            }

            @Override // glide.r_.a.n.g.s.n
            public void a(TemplateEntity templateEntity, BgBean bgBean) {
                if (templateEntity == null || bgBean == null) {
                    return;
                }
                PendantView.this.g = templateEntity;
                i0 i0Var = new i0();
                i0Var.j(1);
                q.a.a.c.c().l(i0Var);
                PendantView pendantView = PendantView.this;
                pendantView.L(pendantView.g, true);
                if (PendantView.this.k != null) {
                    PendantView.this.k.a(PendantView.this.g, 0);
                    glide.w_.a.m.a.b("aatt", "演播场景组，添加了关联挂件:刷新场景组");
                }
            }
        }

        public g(j0 j0Var) {
            this.a = j0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.i().a(PendantView.this.g, PendantView.this.h, this.a.a(), new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean>> {
        public h(PendantView pendantView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j {
        void a(TemplateEntity templateEntity, int i);
    }

    public PendantView(Context context) {
        this(context, null);
    }

    public PendantView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PendantView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = new ArrayList();
        t(context);
    }

    public void A(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.L0(pendantCustomEntity);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void AddOrCancelPendantSuccessEvent(w0 w0Var) {
        i iVar;
        if (w0Var.c != 8 || (iVar = this.l) == null) {
            return;
        }
        iVar.a();
    }

    public void B(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.M0(pendantCustomEntity);
        }
    }

    public void C(PendantCustomEntity pendantCustomEntity, int i2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.N0(pendantCustomEntity, i2);
        }
    }

    public void D(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.O0(pendantCustomEntity);
        }
    }

    public void E(PendantCustomEntity pendantCustomEntity, int i2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.P0(pendantCustomEntity, i2);
        }
    }

    public void F(List<PendantTierBean> list, String str, PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment;
        r();
        if (this.e != null) {
            boolean z = false;
            ArrayList arrayList = new ArrayList(this.e.getOverLayerList());
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String T = ((m1) it.next()).T();
                    if (!TextUtils.isEmpty(T)) {
                        long parseLong = Long.parseLong(T);
                        if (pendantCustomEntity != null && parseLong == pendantCustomEntity.getId().longValue()) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (pendantCustomEntity != null && pendantCustomEntity.isSel() != z && (pendantCustomFragment = this.d) != null) {
                pendantCustomFragment.Z0();
            }
        }
        if (!this.g.getFinalIsYanBo()) {
            PendantCustomFragment pendantCustomFragment2 = this.d;
            if (pendantCustomFragment2 != null) {
                pendantCustomFragment2.g1(true);
                return;
            }
            return;
        }
        if (this.j == null) {
            TierRelevancePendantSelPop tierRelevancePendantSelPop = new TierRelevancePendantSelPop(getContext());
            this.j = tierRelevancePendantSelPop;
            tierRelevancePendantSelPop.g0(new c());
        }
        this.j.f0(list, str, pendantCustomEntity);
        this.j.a0();
    }

    public void G(String str) {
        r();
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.g1(true);
        }
    }

    public TemplateEntity H(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            return pendantCustomFragment.Q0(pendantCustomEntity);
        }
        return null;
    }

    public void I(TemplateEntity templateEntity, int i2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.V0(templateEntity, i2);
        }
    }

    public void J() {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.W0();
        }
    }

    public void K(PendantCustomEntity pendantCustomEntity) {
        TemplateEntity B = s.i().B(this.g.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new h(this).getType());
        int size = list.size();
        int i2 = this.h;
        if (size <= i2) {
            return;
        }
        for (BgBean.RelevancePendantBean relevancePendantBean : ((BgBean) list.get(i2)).getRelevancePendantBeanList()) {
            if (relevancePendantBean.getId() == pendantCustomEntity.getId().longValue()) {
                relevancePendantBean.setCenterPositionX(pendantCustomEntity.getCenterPositionX());
                relevancePendantBean.setCenterPositionY(pendantCustomEntity.getCenterPositionY());
                relevancePendantBean.setPendantWidth(pendantCustomEntity.getPendantWidth());
                relevancePendantBean.setPendantHeight(pendantCustomEntity.getPendantHeight());
                relevancePendantBean.setPendantRotation(pendantCustomEntity.getPendantRotation());
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                s.i().H(B);
                this.g = B;
                I(B, this.h);
                j jVar = this.k;
                if (jVar != null) {
                    jVar.a(this.g, 1);
                    glide.w_.a.m.a.b("aatt", "挂件位置变化:刷新场景组");
                    return;
                }
                return;
            }
        }
    }

    public void L(TemplateEntity templateEntity, boolean z) {
        this.g = templateEntity;
        PendantControlFragment pendantControlFragment = this.c;
        if (pendantControlFragment != null) {
            pendantControlFragment.x(templateEntity, this.h, z);
        }
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.Y0(templateEntity, this.h);
        }
    }

    public void M(TemplateEntity templateEntity, int i2) {
        PendantControlFragment pendantControlFragment = this.c;
        if (pendantControlFragment != null) {
            pendantControlFragment.y(templateEntity, i2);
        }
    }

    public void N(TemplateEntity templateEntity, int i2) {
        glide.w_.a.m.a.b("aatt", "refreshTemplate:刷新场景组");
        this.g = templateEntity;
        j jVar = this.k;
        if (jVar != null) {
            jVar.a(templateEntity, i2);
        }
    }

    public void O() {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.c1();
        }
    }

    public void P(TemplateEntity templateEntity) {
        PendantControlFragment pendantControlFragment = this.c;
        if (pendantControlFragment != null) {
            pendantControlFragment.B(templateEntity, this.h);
        }
    }

    public void Q() {
        PendantControlFragment pendantControlFragment = this.c;
        if (pendantControlFragment != null) {
            pendantControlFragment.C("P", 1);
        }
    }

    public void R() {
        if (getVisibility() == 8 || getVisibility() == 4) {
            setVisibility(0);
            PendantCustomFragment pendantCustomFragment = this.d;
            if (pendantCustomFragment != null) {
                pendantCustomFragment.A0(true);
            }
            if (this.a > 0) {
                S();
            } else {
                post(new d());
            }
        }
    }

    public final void S() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", this.a, 0.0f);
        ofFloat.setDuration(50L);
        ofFloat.start();
    }

    public void k(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.i0(pendantCustomEntity, pendantCustomEntity2);
        }
    }

    public void l(TemplateEntity templateEntity) {
        glide.w_.a.m.a.b("aatt", "addRelevanceSuccess:刷新场景组");
        this.g = templateEntity;
        j jVar = this.k;
        if (jVar != null) {
            jVar.a(templateEntity, 0);
        }
    }

    public void m(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.n0(pendantCustomEntity);
        }
    }

    public void n(BgBean.RelevancePendantBean relevancePendantBean) {
        TemplateEntity t0;
        if (this.d == null || relevancePendantBean.isFullScreen() || (t0 = this.d.t0(relevancePendantBean.getId())) == null) {
            return;
        }
        this.g = t0;
    }

    public void o(BgBean.RelevancePendantBean relevancePendantBean) {
        if (relevancePendantBean.isFullScreen() || this.e == null) {
            return;
        }
        for (m1 m1Var : new ArrayList(this.e.getOverLayerList())) {
            String T = m1Var.T();
            if (g0.a(T)) {
                if (relevancePendantBean.getId() == Long.parseLong(T)) {
                    float I = m1Var.I();
                    float H = m1Var.H();
                    float min = Math.min(glide.w_.a.m.c.y() / I, glide.w_.a.m.c.x() / H);
                    m1Var.k0(glide.w_.a.m.c.y() / 2.0f, glide.w_.a.m.c.x() / 2.0f);
                    float f2 = I * min;
                    float f3 = H * min;
                    m1Var.D0(f2, f3);
                    m1Var.B0(0.0f);
                    relevancePendantBean.setPendantWidth(f2);
                    relevancePendantBean.setPendantHeight(f3);
                    relevancePendantBean.setCenterPositionX(glide.w_.a.m.c.y() / 2.0f);
                    relevancePendantBean.setCenterPositionY(glide.w_.a.m.c.x() / 2.0f);
                    relevancePendantBean.setPendantRotation(0.0f);
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.tv_close, R.id.ll_pendant_view_root, R.id.tv_help, R.id.tv_pendant_fl_gl})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364615) {
            r();
        } else if (id == 2131364870) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.d);
        } else {
            if (id != 2131365148) {
                return;
            }
            PendantBatchClassifyActivity.W(getContext(), 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    public void p(float f2, float f3, float f4, float f5, BgBean.RelevancePendantBean relevancePendantBean) {
        if (this.e != null) {
            for (m1 m1Var : new ArrayList(this.e.getOverLayerList())) {
                String T = m1Var.T();
                if (g0.a(T)) {
                    if (relevancePendantBean.getId() == Long.parseLong(T)) {
                        float I = m1Var.I();
                        float H = m1Var.H();
                        float f6 = f2 / I;
                        m1Var.k0(f3, f4);
                        float f7 = I * f6;
                        float f8 = H * f6;
                        m1Var.D0(f7, f8);
                        m1Var.B0(f5);
                        relevancePendantBean.setPendantWidth(f7);
                        relevancePendantBean.setPendantHeight(f8);
                        relevancePendantBean.setCenterPositionX(f3);
                        relevancePendantBean.setCenterPositionY(f4);
                        relevancePendantBean.setPendantRotation(f5);
                        if (glide.r_.a.g.a.a || glide.r_.a.g.a.c <= 0.0f) {
                            return;
                        }
                        List<Float> b2 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, relevancePendantBean.getCenterPositionX(), relevancePendantBean.getCenterPositionY());
                        relevancePendantBean.setPendantWidth(relevancePendantBean.getPendantWidth() * b2.get(0).floatValue());
                        relevancePendantBean.setPendantHeight(relevancePendantBean.getPendantHeight() * b2.get(0).floatValue());
                        relevancePendantBean.setCenterPositionX(b2.get(1).floatValue());
                        relevancePendantBean.setCenterPositionY(b2.get(2).floatValue());
                        return;
                    }
                }
            }
        }
    }

    public void q(BgBean.RelevancePendantBean relevancePendantBean) {
        if (this.e != null) {
            for (m1 m1Var : new ArrayList(this.e.getOverLayerList())) {
                String T = m1Var.T();
                if (g0.a(T)) {
                    if (relevancePendantBean.getId() == Long.parseLong(T)) {
                        float I = m1Var.I();
                        float H = m1Var.H();
                        float w = this.e.getBackGroundLayer().w() / I;
                        m1Var.k0(glide.w_.a.m.c.y() / 2.0f, glide.r_.a.g.a.b / 2.0f);
                        float f2 = I * w;
                        float f3 = H * w;
                        m1Var.D0(f2, f3);
                        m1Var.B0(0.0f);
                        relevancePendantBean.setPendantWidth(f2);
                        relevancePendantBean.setPendantHeight(f3);
                        relevancePendantBean.setCenterPositionX(glide.w_.a.m.c.y() / 2.0f);
                        relevancePendantBean.setCenterPositionY(glide.r_.a.g.a.b / 2.0f);
                        relevancePendantBean.setPendantRotation(0.0f);
                        if (glide.r_.a.g.a.a || glide.r_.a.g.a.c <= 0.0f) {
                            return;
                        }
                        List<Float> b2 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, relevancePendantBean.getCenterPositionX(), relevancePendantBean.getCenterPositionY());
                        relevancePendantBean.setPendantWidth(relevancePendantBean.getPendantWidth() * b2.get(0).floatValue());
                        relevancePendantBean.setPendantHeight(relevancePendantBean.getPendantHeight() * b2.get(0).floatValue());
                        relevancePendantBean.setCenterPositionX(b2.get(1).floatValue());
                        relevancePendantBean.setCenterPositionY(b2.get(2).floatValue());
                        return;
                    }
                }
            }
        }
    }

    public void r() {
        if (getVisibility() == 0) {
            PendantCustomFragment pendantCustomFragment = this.d;
            if (pendantCustomFragment != null) {
                pendantCustomFragment.A0(false);
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", 0.0f, this.a);
            ofFloat.setDuration(50L);
            ofFloat.addListener(new e());
            ofFloat.start();
        }
    }

    public void s() {
        r();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void selYanBoPendantAddEvent(j0 j0Var) {
        if (j0Var.c() == 0) {
            s();
            this.viewPager.postDelayed(new f(j0Var), 100L);
            return;
        }
        if (j0Var.c() == 1) {
            this.viewPager.postDelayed(new g(j0Var), 100L);
            return;
        }
        if (j0Var.c() != 3) {
            if (j0Var.c() == 4) {
                m(j0Var.a());
                PendantCustomFragment pendantCustomFragment = this.d;
                if (pendantCustomFragment != null) {
                    pendantCustomFragment.j1(this.g, this.h);
                    return;
                }
                return;
            }
            return;
        }
        TemplateEntity B = s.i().B(this.g.getId());
        this.g = B;
        L(B, true);
        j jVar = this.k;
        if (jVar != null) {
            jVar.a(this.g, 0);
            glide.w_.a.m.a.b("aatt", "在编辑模式里修改了关联挂件的情况下重新设置数据:刷新场景组");
        }
    }

    public void setActResume(boolean z) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.e1(z);
        }
    }

    public void setOnPendantAddSuccess(i iVar) {
        this.l = iVar;
    }

    public void setOnRefreshTemplateCallback(j jVar) {
        this.k = jVar;
    }

    public void setRelevancePendantList(TemplateEntity templateEntity, int i2, boolean z) {
        this.g = templateEntity;
        this.h = i2;
        this.i = z;
        PendantControlFragment pendantControlFragment = this.c;
        if (pendantControlFragment != null) {
            if (glide.r_.a.n.d.g) {
                pendantControlFragment.x(templateEntity, i2, true);
            } else {
                pendantControlFragment.G(templateEntity, i2, z);
            }
        }
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.j1(templateEntity, i2);
        }
    }

    public void setSelStickersCallback(glide.r_.a.f.c cVar) {
        this.d.k1(cVar);
    }

    public void setShootVideoCamera(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.e = lSOSegmentLiveTest;
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.l1(lSOSegmentLiveTest);
        }
    }

    public void setTierSelPop(TierSelPop tierSelPop) {
        this.m = tierSelPop;
    }

    public final void t(Context context) {
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_pendant, (ViewGroup) this, true));
        this.viewPager.setNoScroll(true);
        this.c = PendantControlFragment.t();
        this.d = PendantCustomFragment.E0(0);
        this.b.add(this.c);
        this.b.add(this.d);
        BaseActivity baseActivity = (BaseActivity) getContext();
        if (this.f191f == null) {
            this.f191f = baseActivity.getSupportFragmentManager();
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(this.f191f, this.b, new String[]{""}));
        this.viewPager.setOffscreenPageLimit(this.b.size());
        this.d.i1(new a());
        this.c.H(new b());
        this.viewPager.setCurrentItem(1, false);
    }

    public void u(TemplateEntity templateEntity) {
        glide.w_.a.m.a.b("aatt", "locusAnimDataChange:刷新场景组");
        this.g = templateEntity;
        j jVar = this.k;
        if (jVar != null) {
            jVar.a(templateEntity, 2);
        }
    }

    public void v(int i2, int i3, @Nullable Intent intent) {
        if (this.d == null || getVisibility() != 0) {
            return;
        }
        this.d.onActivityResult(i2, i3, intent);
    }

    public void w(PendantCustomEntity pendantCustomEntity, float f2) {
        if (pendantCustomEntity == null) {
            x.c = f2;
            x.y();
        } else {
            x.u(pendantCustomEntity);
        }
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.H0(pendantCustomEntity, f2);
        }
    }

    public void x(PendantCustomEntity pendantCustomEntity, int i2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.I0(pendantCustomEntity, i2);
        }
    }

    public void y(PendantCustomEntity pendantCustomEntity, int i2) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.J0(pendantCustomEntity, i2);
        }
    }

    public void z(PendantCustomEntity pendantCustomEntity) {
        PendantCustomFragment pendantCustomFragment = this.d;
        if (pendantCustomFragment != null) {
            pendantCustomFragment.K0(pendantCustomEntity);
        }
    }
}
