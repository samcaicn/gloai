package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.LanSongSDK.box.LSOCopyNodeType;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FenShenAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.FenShenAddSelPop;
import com.luxin.yichuang.pop.FenShenSetPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.a_.c_.d0;
import glide.a_.c_.m1;
import glide.a_.c_.v0;
import glide.r_.a.p.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenPop extends BasePopupWindow {
    public final SpannableString k;
    public FenShenAdapter l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;
    public final FenShenAddSelPop m;
    public FenShenSetPop n;
    public LSOSegmentLiveTest o;
    public m1 p;
    public m1 q;
    public m1 r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;
    public m1 s;
    public glide.r_.a.g.d t;
    public FenShenEntity u;
    public BgBean v;
    public FenShenEntity w;
    public int x;
    public int y;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.pop.FenShenPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0001a implements glide.w_.a.i.b.a {
            public final /* synthetic */ FenShenEntity a;

            public C0001a(FenShenEntity fenShenEntity) {
                this.a = fenShenEntity;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                FenShenEntity b = FenShenPop.this.l.b();
                if (b != null && b.getId().equals(this.a.getId())) {
                    FenShenPop.this.l.c(null);
                    FenShenPop.this.G0();
                }
                glide.r_.a.n.g.g.c().a(this.a);
                FenShenPop.this.l.getData().remove(this.a);
                FenShenPop.this.l.notifyDataSetChanged();
                FenShenPop fenShenPop = FenShenPop.this;
                fenShenPop.K0(fenShenPop.v);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            FenShenEntity fenShenEntity = (FenShenEntity) FenShenPop.this.l.getItem(i);
            int id = view.getId();
            if (id == 2131362454) {
                FenShenPop.this.u = fenShenEntity;
                FenShenPop.this.E0(fenShenEntity, false, null);
                if (FenShenPop.this.n.o()) {
                    return;
                }
                FenShenPop.this.l.c(FenShenPop.this.u);
                FenShenPop.this.l.notifyDataSetChanged();
                FenShenPop.this.n.y0(FenShenPop.this.o);
                FenShenPop.this.n.t0(FenShenPop.this.u);
                FenShenPop.this.n.a0();
                return;
            }
            if (id == 2131362456) {
                TipPop tipPop = new TipPop(FenShenPop.this.i());
                tipPop.l0("是否删除这个分身？");
                tipPop.p0(new C0001a(fenShenEntity));
                tipPop.a0();
                return;
            }
            if (id != 2131363121) {
                return;
            }
            if (fenShenEntity.getId() == null) {
                if (TextUtils.equals(fenShenEntity.getFenShenName(), glide.r_.a.n.g.g.c().d())) {
                    FenShenPop.this.l.c(null);
                    FenShenPop.this.G0();
                    FenShenPop.this.l.notifyDataSetChanged();
                    return;
                } else if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.k0);
                    return;
                } else {
                    FenShenPop.this.llRootView.setVisibility(8);
                    FenShenPop.this.m.a0();
                    return;
                }
            }
            int fenShenType = fenShenEntity.getFenShenType();
            boolean z = true;
            boolean z2 = fenShenType == 7 || fenShenType == 9;
            if (!glide.w_.a.b.b.s()) {
                if (glide.w_.a.b.b.o() && (fenShenType == 3 || fenShenType == 4 || fenShenType == 6 || fenShenType == 7)) {
                    z = false;
                }
                if (z) {
                    if (!z2) {
                        glide.r_.a.g.e.d(glide.r_.a.g.e.k0);
                        return;
                    } else if (!glide.w_.a.b.b.f416f) {
                        glide.r_.a.g.e.d(glide.r_.a.g.e.k0);
                        return;
                    }
                }
            }
            FenShenEntity b = FenShenPop.this.l.b();
            if (b == null || !b.getId().equals(fenShenEntity.getId())) {
                FenShenPop.this.E0(fenShenEntity, false, null);
                FenShenPop.this.l.c(fenShenEntity);
                FenShenPop.this.l.notifyDataSetChanged();
            } else {
                FenShenPop.this.l.c(null);
                FenShenPop.this.G0();
                FenShenPop.this.l.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements p {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ m1 e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f31f;
        public final /* synthetic */ float g;
        public final /* synthetic */ BgBean h;
        public final /* synthetic */ FenShenEntity i;

        public b(float f2, float f3, float f4, float f5, m1 m1Var, float f6, float f7, BgBean bgBean, FenShenEntity fenShenEntity) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
            this.e = m1Var;
            this.f31f = f6;
            this.g = f7;
            this.h = bgBean;
            this.i = fenShenEntity;
        }

        @Override // com.luxin.yichuang.pop.FenShenPop.p
        public void a() {
            float f2 = this.a;
            float f3 = this.c * (f2 / this.b);
            float f4 = f2 / 2.0f;
            float f5 = this.d / 2.0f;
            FenShenPop.this.t.l1(FenShenPop.this.q, FenShenPop.this.r, FenShenPop.this.s);
            this.e.D0(f2, f3);
            this.e.k0(f4, f5);
            float f6 = f2 * 0.8f;
            float f7 = f6 / 4.0f;
            float f8 = f4 - f7;
            float f9 = f4 + f7;
            float f10 = 0.8f * f3;
            FenShenPop.this.p.D0(f6, f10);
            FenShenPop.this.p.k0(f8, f5);
            FenShenPop.this.p.y0(1.0f);
            FenShenPop.this.q.G0(true);
            FenShenPop.this.q.D0(f6, f10);
            FenShenPop.this.q.k0(f9, f5);
            FenShenPop.this.q.y0(1.0f);
            FenShenPop.this.r.G0(true);
            float f11 = f2 * 0.6f;
            float f12 = f3 * 0.6f;
            FenShenPop.this.r.D0(f11, f12);
            float f13 = f11 / 4.0f;
            FenShenPop.this.r.k0(f8 - f13, f5);
            FenShenPop.this.r.y0(1.0f);
            FenShenPop.this.s.G0(true);
            FenShenPop.this.s.D0(f11, f12);
            FenShenPop.this.s.k0(f9 + f13, f5);
            FenShenPop.this.s.y0(1.0f);
            FenShenPop.M0(this.e, this.b, this.c, this.f31f, this.g);
            if (this.h != null && this.i.getFollowRxType() == 0 && this.h.getRxDelayShowTime() > 0) {
                FenShenPop.this.q.y0(0.0f);
                FenShenPop.this.r.y0(0.0f);
                FenShenPop.this.s.y0(0.0f);
            }
            BgBean bgBean = this.h;
            if (bgBean == null || bgBean.isShowRx()) {
                return;
            }
            FenShenPop.this.q.G0(false);
            FenShenPop.this.r.G0(false);
            FenShenPop.this.s.G0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements p {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ m1 e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f32f;
        public final /* synthetic */ float g;
        public final /* synthetic */ BgBean h;
        public final /* synthetic */ FenShenEntity i;

        public c(float f2, float f3, float f4, float f5, m1 m1Var, float f6, float f7, BgBean bgBean, FenShenEntity fenShenEntity) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
            this.e = m1Var;
            this.f32f = f6;
            this.g = f7;
            this.h = bgBean;
            this.i = fenShenEntity;
        }

        @Override // com.luxin.yichuang.pop.FenShenPop.p
        public void a() {
            float f2 = this.a;
            float f3 = this.c * (f2 / this.b);
            float f4 = f2 / 2.0f;
            float f5 = this.d / 2.0f;
            FenShenPop.this.t.i1(13);
            FenShenPop.this.t.l1(FenShenPop.this.q, FenShenPop.this.r, FenShenPop.this.s);
            this.e.D0(f2, f3);
            this.e.k0(f4, f5);
            float f6 = f2 * 0.8f;
            float f7 = f6 / 4.0f;
            float f8 = f4 - f7;
            float f9 = f4 + f7;
            float f10 = 0.8f * f3;
            FenShenPop.this.p.D0(f6, f10);
            FenShenPop.this.p.k0(f8, f5);
            FenShenPop.this.p.y0(1.0f);
            FenShenPop.this.q.G0(true);
            FenShenPop.this.q.D0(f6, f10);
            FenShenPop.this.q.k0(f9, f5);
            FenShenPop.this.q.y0(1.0f);
            FenShenPop.this.r.G0(true);
            float f11 = f2 * 0.6f;
            float f12 = f3 * 0.6f;
            FenShenPop.this.r.D0(f11, f12);
            float f13 = f11 / 4.0f;
            FenShenPop.this.r.k0(f8 - f13, f5);
            FenShenPop.this.r.y0(1.0f);
            FenShenPop.this.s.G0(true);
            FenShenPop.this.s.D0(f11, f12);
            FenShenPop.this.s.k0(f9 + f13, f5);
            FenShenPop.this.s.y0(1.0f);
            FenShenPop.M0(this.e, this.b, this.c, this.f32f, this.g);
            if (this.h != null && this.i.getFollowRxType() == 0 && this.h.getRxDelayShowTime() > 0) {
                FenShenPop.this.q.y0(0.0f);
                FenShenPop.this.r.y0(0.0f);
                FenShenPop.this.s.y0(0.0f);
            }
            BgBean bgBean = this.h;
            if (bgBean == null || bgBean.isShowRx()) {
                return;
            }
            FenShenPop.this.q.G0(false);
            FenShenPop.this.r.G0(false);
            FenShenPop.this.s.G0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FenShenPop fenShenPop = FenShenPop.this;
            if (fenShenPop.llRootView == null || fenShenPop.n.o()) {
                return;
            }
            FenShenPop.this.l.c(null);
            FenShenPop.this.l.notifyDataSetChanged();
            FenShenPop.this.n.y0(FenShenPop.this.o);
            FenShenPop.this.n.t0(FenShenPop.this.u);
            FenShenPop.this.n.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements d0 {
        public final /* synthetic */ p a;

        public e(p pVar) {
            this.a = pVar;
        }

        public void a(m1 m1Var) {
            FenShenPop.this.q = m1Var;
            glide.w_.a.m.a.b("aaat", "fenShenZSLayer2_onSuccess");
            FenShenPop.this.A0(this.a);
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements d0 {
        public final /* synthetic */ p a;

        public f(p pVar) {
            this.a = pVar;
        }

        public void a(m1 m1Var) {
            FenShenPop.this.r = m1Var;
            glide.w_.a.m.a.b("aaat", "fenShenZSLayer3_onSuccess");
            FenShenPop.this.A0(this.a);
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements d0 {
        public final /* synthetic */ p a;

        public g(p pVar) {
            this.a = pVar;
        }

        public void a(m1 m1Var) {
            FenShenPop.this.s = m1Var;
            glide.w_.a.m.a.b("aaat", "fenShenZSLayer4_onSuccess");
            FenShenPop.this.A0(this.a);
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements FenShenSetPop.g {
        public final /* synthetic */ List a;
        public final /* synthetic */ FenShenEntity b;
        public final /* synthetic */ FenShenEntity c;

        public h(List list, FenShenEntity fenShenEntity, FenShenEntity fenShenEntity2) {
            this.a = list;
            this.b = fenShenEntity;
            this.c = fenShenEntity2;
        }

        @Override // com.luxin.yichuang.pop.FenShenSetPop.g
        public void a(boolean z) {
            FenShenPop.this.u = null;
            this.a.clear();
            this.a.add(this.b);
            this.a.add(this.c);
            this.a.addAll(glide.r_.a.n.g.g.c().g());
            if (z) {
                FenShenPop.this.l.c((FenShenEntity) this.a.get(r0.size() - 1));
                FenShenPop.this.l.notifyDataSetChanged();
                FenShenPop fenShenPop = FenShenPop.this;
                fenShenPop.K0(fenShenPop.v);
            } else {
                if (FenShenPop.this.p != null) {
                    FenShenPop.this.p.G0(false);
                }
                FenShenPop.this.w = null;
                FenShenPop.this.L0("Q");
                FenShenPop.this.l.c(null);
            }
            FenShenPop.this.l.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements FenShenAddSelPop.b {
        public i() {
        }

        @Override // com.luxin.yichuang.pop.FenShenAddSelPop.b
        public void a(FenShenEntity fenShenEntity) {
            FenShenPop.this.m.f();
            if (fenShenEntity == null) {
                FenShenPop.this.llRootView.setVisibility(0);
                return;
            }
            FenShenPop.this.u = fenShenEntity;
            FenShenPop.this.u.setAddFenShenType(fenShenEntity.getFenShenType());
            FenShenPop.this.u.setCreateTime(System.currentTimeMillis());
            FenShenPop.this.u.setFenShenName("自定分身");
            FenShenPop.this.u.setId(null);
            FenShenPop fenShenPop = FenShenPop.this;
            fenShenPop.C0(fenShenPop.u);
            FenShenPop.this.E0(fenShenEntity, true, null);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BasePopupWindow.d {
        public j() {
        }

        public void onDismiss() {
            FenShenPop.this.llRootView.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements v0 {
        public final /* synthetic */ int a;
        public final /* synthetic */ List b;
        public final /* synthetic */ q c;

        public k(int i, List list, q qVar) {
            this.a = i;
            this.b = list;
            this.c = qVar;
        }

        public void onError(String str) {
        }

        public void onSuccess() {
            if (this.a == this.b.size() - 1) {
                FenShenPop.this.q = null;
                FenShenPop.this.r = null;
                FenShenPop.this.s = null;
                glide.w_.a.m.a.b("aaat", "234分身已全部删除_releaseLayer：");
                FenShenPop.this.t.h1();
                q qVar = this.c;
                if (qVar != null) {
                    qVar.a();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements d0 {
        public final /* synthetic */ FenShenEntity a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ BgBean c;

        public l(FenShenEntity fenShenEntity, boolean z, BgBean bgBean) {
            this.a = fenShenEntity;
            this.b = z;
            this.c = bgBean;
        }

        public void a(m1 m1Var) {
            FenShenPop.this.p = m1Var;
            FenShenPop.this.n.w0(FenShenPop.this.p);
            FenShenPop.this.P0(this.a, this.b, this.c);
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements p {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ m1 e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f33f;
        public final /* synthetic */ float g;
        public final /* synthetic */ BgBean h;
        public final /* synthetic */ FenShenEntity i;

        public m(float f2, float f3, float f4, float f5, m1 m1Var, float f6, float f7, BgBean bgBean, FenShenEntity fenShenEntity) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
            this.e = m1Var;
            this.f33f = f6;
            this.g = f7;
            this.h = bgBean;
            this.i = fenShenEntity;
        }

        @Override // com.luxin.yichuang.pop.FenShenPop.p
        public void a() {
            float f2 = this.a;
            float f3 = this.c * (f2 / this.b);
            float f4 = f2 / 2.0f;
            float f5 = this.d / 2.0f;
            FenShenPop.this.t.k1(FenShenPop.this.q);
            this.e.k0(f4, f5);
            this.e.D0(f2, f3);
            float f6 = f2 * 0.8f;
            float f7 = f3 * 0.8f;
            FenShenPop.this.p.D0(f6, f7);
            FenShenPop.this.p.k0(0.4f * f4, f5);
            FenShenPop.this.q.G0(true);
            FenShenPop.this.q.D0(f6, f7);
            FenShenPop.this.q.k0(f4 * 1.6f, f5);
            FenShenPop.this.q.y0(1.0f);
            FenShenPop.M0(this.e, this.b, this.c, this.f33f, this.g);
            if (this.h != null && this.i.getFollowRxType() == 0 && this.h.getRxDelayShowTime() > 0) {
                FenShenPop.this.q.y0(0.0f);
            }
            BgBean bgBean = this.h;
            if (bgBean == null || bgBean.isShowRx()) {
                return;
            }
            FenShenPop.this.q.G0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements p {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ m1 e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f34f;
        public final /* synthetic */ float g;
        public final /* synthetic */ BgBean h;
        public final /* synthetic */ FenShenEntity i;

        public n(float f2, float f3, float f4, float f5, m1 m1Var, float f6, float f7, BgBean bgBean, FenShenEntity fenShenEntity) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
            this.e = m1Var;
            this.f34f = f6;
            this.g = f7;
            this.h = bgBean;
            this.i = fenShenEntity;
        }

        @Override // com.luxin.yichuang.pop.FenShenPop.p
        public void a() {
            float f2 = this.a;
            float f3 = this.c * (f2 / this.b);
            float f4 = f2 / 2.0f;
            float f5 = this.d / 2.0f;
            FenShenPop.this.t.k1(FenShenPop.this.q);
            this.e.D0(f2, f3);
            this.e.k0(f4, f5);
            float f6 = f2 * 0.8f;
            float f7 = f3 * 0.8f;
            FenShenPop.this.p.D0(f6, f7);
            FenShenPop.this.p.k0(0.4f * f4, f5);
            FenShenPop.this.p.y0(0.7f);
            FenShenPop.this.q.G0(true);
            FenShenPop.this.q.D0(f6, f7);
            FenShenPop.this.q.k0(f4 * 1.6f, f5);
            FenShenPop.this.q.y0(0.7f);
            FenShenPop.M0(this.e, this.b, this.c, this.f34f, this.g);
            if (this.h != null && this.i.getFollowRxType() == 0 && this.h.getRxDelayShowTime() > 0) {
                FenShenPop.this.q.y0(0.0f);
            }
            BgBean bgBean = this.h;
            if (bgBean == null || bgBean.isShowRx()) {
                return;
            }
            FenShenPop.this.q.G0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements p {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ m1 e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f35f;
        public final /* synthetic */ float g;
        public final /* synthetic */ BgBean h;
        public final /* synthetic */ FenShenEntity i;

        public o(float f2, float f3, float f4, float f5, m1 m1Var, float f6, float f7, BgBean bgBean, FenShenEntity fenShenEntity) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
            this.e = m1Var;
            this.f35f = f6;
            this.g = f7;
            this.h = bgBean;
            this.i = fenShenEntity;
        }

        @Override // com.luxin.yichuang.pop.FenShenPop.p
        public void a() {
            FenShenPop.this.t.i1(11);
            float f2 = this.a;
            float f3 = this.c * (f2 / this.b);
            float f4 = f2 / 2.0f;
            float f5 = this.d / 2.0f;
            FenShenPop.this.t.k1(FenShenPop.this.q);
            this.e.k0(f4, f5);
            this.e.D0(f2, f3);
            float f6 = f2 * 0.8f;
            float f7 = f3 * 0.8f;
            FenShenPop.this.p.D0(f6, f7);
            FenShenPop.this.p.k0(0.4f * f4, f5);
            FenShenPop.this.q.G0(true);
            FenShenPop.this.q.D0(f6, f7);
            FenShenPop.this.q.k0(f4 * 1.6f, f5);
            FenShenPop.this.q.y0(1.0f);
            FenShenPop.M0(this.e, this.b, this.c, this.f35f, this.g);
            if (this.h != null && this.i.getFollowRxType() == 0 && this.h.getRxDelayShowTime() > 0) {
                FenShenPop.this.q.y0(0.0f);
            }
            BgBean bgBean = this.h;
            if (bgBean == null || bgBean.isShowRx()) {
                return;
            }
            FenShenPop.this.q.G0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface p {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface q {
        void a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x020a. Please report as an issue. */
    public FenShenPop(Context context) {
        super(context);
        String str;
        String str2;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        int i2 = 1;
        U(true);
        String str3 = "三重幻影";
        if (glide.r_.a.n.g.g.c().g().size() == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("三胞胎1");
            arrayList.add("三胞胎2");
            arrayList.add("五胞胎1");
            arrayList.add("五胞胎2");
            arrayList.add("双胞胎");
            arrayList.add("右后分身");
            arrayList.add("左后分身");
            arrayList.add("三重幻影");
            arrayList.add("幻影分身");
            arrayList.add("左后幻影");
            arrayList.add("右后幻影");
            arrayList.add("镜像分身");
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                String str4 = (String) it.next();
                String str5 = str3;
                FenShenEntity fenShenEntity = new FenShenEntity();
                fenShenEntity.setFenShenName(str4);
                fenShenEntity.setPx(i2);
                fenShenEntity.setFenShenType(F0(str4));
                i2++;
                arrayList2.add(fenShenEntity);
                str3 = str5;
                it = it2;
            }
            str = str3;
            glide.r_.a.n.g.g.c().f(arrayList2);
        } else {
            str = "三重幻影";
        }
        if (glide.r_.a.n.g.g.c().h(12) == null) {
            ArrayList<String> arrayList3 = new ArrayList();
            arrayList3.add("三胞胎2");
            arrayList3.add("五胞胎1");
            arrayList3.add("五胞胎2");
            ArrayList arrayList4 = new ArrayList();
            for (String str6 : arrayList3) {
                FenShenEntity fenShenEntity2 = new FenShenEntity();
                fenShenEntity2.setFenShenName(str6);
                fenShenEntity2.setFenShenType(F0(str6));
                arrayList4.add(fenShenEntity2);
            }
            glide.r_.a.n.g.g.c().f(arrayList4);
            FenShenEntity h2 = glide.r_.a.n.g.g.c().h(9);
            if (h2 != null) {
                h2.setFenShenName("三胞胎1");
                glide.r_.a.n.g.g.c().j(h2);
            }
            FenShenEntity h3 = glide.r_.a.n.g.g.c().h(2);
            if (h3 != null) {
                h3.setFenShenName("双胞胎");
                glide.r_.a.n.g.g.c().j(h3);
            }
            for (FenShenEntity fenShenEntity3 : glide.r_.a.n.g.g.c().g()) {
                if (fenShenEntity3.getFenShenType() != 8) {
                    String fenShenName = fenShenEntity3.getFenShenName();
                    fenShenName.hashCode();
                    char c2 = 65535;
                    switch (fenShenName.hashCode()) {
                        case 21671036:
                            str2 = str;
                            if (fenShenName.equals("双胞胎")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 627860440:
                            str2 = str;
                            if (fenShenName.equals("三胞胎1")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 627860441:
                            str2 = str;
                            if (fenShenName.equals("三胞胎2")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 631778362:
                            str2 = str;
                            if (fenShenName.equals(str2)) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 632001389:
                            if (fenShenName.equals("五胞胎1")) {
                                str2 = str;
                                c2 = 4;
                                break;
                            }
                            break;
                        case 632001390:
                            if (fenShenName.equals("五胞胎2")) {
                                str2 = str;
                                c2 = 5;
                                break;
                            }
                            break;
                        case 661604640:
                            if (fenShenName.equals("右后分身")) {
                                str2 = str;
                                c2 = 6;
                                break;
                            }
                            break;
                        case 661691409:
                            if (fenShenName.equals("右后幻影")) {
                                str2 = str;
                                c2 = 7;
                                break;
                            }
                            break;
                        case 737482317:
                            if (fenShenName.equals("左后分身")) {
                                str2 = str;
                                c2 = '\b';
                                break;
                            }
                            break;
                        case 737569086:
                            if (fenShenName.equals("左后幻影")) {
                                str2 = str;
                                c2 = '\t';
                                break;
                            }
                            break;
                        case 744722491:
                            if (fenShenName.equals("幻影分身")) {
                                str2 = str;
                                c2 = '\n';
                                break;
                            }
                            break;
                        case 1159656344:
                            if (fenShenName.equals("镜像分身")) {
                                str2 = str;
                                c2 = 11;
                                break;
                            }
                            break;
                    }
                    str2 = str;
                    switch (c2) {
                        case 0:
                            fenShenEntity3.setPx(5);
                            break;
                        case 1:
                            fenShenEntity3.setPx(1);
                            break;
                        case 2:
                            fenShenEntity3.setPx(2);
                            break;
                        case 3:
                            fenShenEntity3.setPx(8);
                            break;
                        case 4:
                            fenShenEntity3.setPx(3);
                            break;
                        case 5:
                            fenShenEntity3.setPx(4);
                            break;
                        case 6:
                            fenShenEntity3.setPx(6);
                            break;
                        case 7:
                            fenShenEntity3.setPx(11);
                            break;
                        case '\b':
                            fenShenEntity3.setPx(7);
                            break;
                        case '\t':
                            fenShenEntity3.setPx(10);
                            break;
                        case '\n':
                            fenShenEntity3.setPx(9);
                            break;
                        case 11:
                            fenShenEntity3.setPx(12);
                            break;
                    }
                    glide.r_.a.n.g.g.c().j(fenShenEntity3);
                    str = str2;
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        FenShenEntity fenShenEntity4 = new FenShenEntity();
        fenShenEntity4.setFenShenName(glide.r_.a.n.g.g.c().b());
        FenShenEntity fenShenEntity5 = new FenShenEntity();
        fenShenEntity5.setFenShenName(glide.r_.a.n.g.g.c().d());
        arrayList5.add(fenShenEntity4);
        arrayList5.add(fenShenEntity5);
        arrayList5.addAll(glide.r_.a.n.g.g.c().g());
        this.recyclerView.setLayoutManager(new GridLayoutManager(i(), 5));
        FenShenAdapter fenShenAdapter = new FenShenAdapter(arrayList5);
        this.l = fenShenAdapter;
        fenShenAdapter.addChildClickViewIds(new int[]{R.id.ll_fen_shen_root_view, R.id.iv_edit_change, R.id.iv_edit_delete});
        this.l.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.l);
        FenShenSetPop fenShenSetPop = new FenShenSetPop(i());
        this.n = fenShenSetPop;
        fenShenSetPop.x0(new h(arrayList5, fenShenEntity4, fenShenEntity5));
        FenShenAddSelPop fenShenAddSelPop = new FenShenAddSelPop(i());
        this.m = fenShenAddSelPop;
        fenShenAddSelPop.g0(new i());
        this.n.S(new j());
        SpannableString spannableString = new SpannableString("1.分身说明：复制一个与人像属性相同的人像\n\n2.调整分身排序：长按拖动分身可调整顺序\n\n3.分身跟随本体运动：开启分身会跟随人像设置的动画、轨迹一起运动");
        this.k = spannableString;
        StyleSpan styleSpan = new StyleSpan(1);
        StyleSpan styleSpan2 = new StyleSpan(1);
        StyleSpan styleSpan3 = new StyleSpan(1);
        spannableString.setSpan(styleSpan, 0, 7, 33);
        spannableString.setSpan(styleSpan2, 23, 32, 33);
        spannableString.setSpan(styleSpan3, 45, 56, 33);
    }

    public static void M0(m1 m1Var, float f2, float f3, float f4, float f5) {
        x.x(m1Var.I(), m1Var.H(), f2, f3, m1Var.O(), m1Var.P(), f4, f5, m1Var.Q());
        m1Var.D0(f2, f3);
        m1Var.k0(f4, f5);
    }

    public final synchronized void A0(p pVar) {
        this.y++;
        glide.w_.a.m.a.b("aaat", "addCall:_yetAddFenShenNum" + this.y + ",needAddFenShenNum:" + this.x);
        if (this.y == this.x && pVar != null) {
            pVar.a();
        }
    }

    public final void B0(p pVar) {
        this.y = 0;
        m1 cameraLayer = this.o.getCameraLayer();
        if (cameraLayer != null) {
            int i2 = this.x;
            if (i2 == 1 || i2 == 3) {
                if (this.q == null) {
                    this.o.h(cameraLayer, LSOCopyNodeType.showNode, new e(pVar));
                } else {
                    A0(pVar);
                }
            }
            if (this.x == 3) {
                if (this.r == null) {
                    this.o.h(cameraLayer, LSOCopyNodeType.showNode, new f(pVar));
                } else {
                    A0(pVar);
                }
                if (this.s == null) {
                    this.o.h(cameraLayer, LSOCopyNodeType.showNode, new g(pVar));
                } else {
                    A0(pVar);
                }
            }
        }
    }

    public final void C0(FenShenEntity fenShenEntity) {
        String fenShenName = fenShenEntity.getFenShenName();
        if (TextUtils.isEmpty(fenShenName)) {
            fenShenName = "自定分身";
            fenShenEntity.setFenShenName("自定分身");
        }
        Iterator<FenShenEntity> it = glide.r_.a.n.g.g.c().g().iterator();
        while (it.hasNext()) {
            if (fenShenName.equals(it.next().getFenShenName())) {
                char[] charArray = fenShenName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!I0(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    fenShenEntity.setFenShenName(fenShenName + "1");
                } else {
                    String sb2 = sb.reverse().toString();
                    fenShenEntity.setFenShenName(fenShenName.replace(sb2, "") + (Integer.parseInt(sb2) + 1));
                }
                C0(fenShenEntity);
                return;
            }
        }
    }

    public void D0(q qVar) {
        G0();
        if (o()) {
            this.n.f();
            f();
        }
        ArrayList arrayList = new ArrayList();
        m1 m1Var = this.q;
        if (m1Var != null) {
            arrayList.add(m1Var);
        }
        m1 m1Var2 = this.r;
        if (m1Var2 != null) {
            arrayList.add(m1Var2);
        }
        m1 m1Var3 = this.s;
        if (m1Var3 != null) {
            arrayList.add(m1Var3);
        }
        if (arrayList.size() == 0) {
            if (qVar != null) {
                qVar.a();
            }
        } else {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.o.releaseLayer((m1) arrayList.get(i2), new k(i2, arrayList, qVar));
            }
        }
    }

    public final void E0(FenShenEntity fenShenEntity, boolean z, BgBean bgBean) {
        if (this.o == null) {
            return;
        }
        if (bgBean == null) {
            q.a.a.c.c().l(new glide.r_.a.d.k(306));
        }
        m1 cameraLayer = this.o.getCameraLayer();
        if (cameraLayer != null) {
            if (this.p == null) {
                this.o.h(cameraLayer, LSOCopyNodeType.showNode, new l(fenShenEntity, z, bgBean));
            } else {
                P0(fenShenEntity, z, bgBean);
            }
        }
    }

    public final int F0(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 21671036:
                if (str.equals("双胞胎")) {
                    c2 = 0;
                    break;
                }
                break;
            case 627860440:
                if (str.equals("三胞胎1")) {
                    c2 = 1;
                    break;
                }
                break;
            case 627860441:
                if (str.equals("三胞胎2")) {
                    c2 = 2;
                    break;
                }
                break;
            case 631778362:
                if (str.equals("三重幻影")) {
                    c2 = 3;
                    break;
                }
                break;
            case 632001389:
                if (str.equals("五胞胎1")) {
                    c2 = 4;
                    break;
                }
                break;
            case 632001390:
                if (str.equals("五胞胎2")) {
                    c2 = 5;
                    break;
                }
                break;
            case 661604640:
                if (str.equals("右后分身")) {
                    c2 = 6;
                    break;
                }
                break;
            case 661691409:
                if (str.equals("右后幻影")) {
                    c2 = 7;
                    break;
                }
                break;
            case 737482317:
                if (str.equals("左后分身")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 737569086:
                if (str.equals("左后幻影")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 744722491:
                if (str.equals("幻影分身")) {
                    c2 = '\n';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 2;
            case 1:
                return 9;
            case 2:
                return 11;
            case 3:
                return 10;
            case 4:
                return 12;
            case 5:
                return 13;
            case 6:
                return 4;
            case 7:
                return 7;
            case '\b':
                return 3;
            case '\t':
                return 6;
            case '\n':
                return 5;
            default:
                return 1;
        }
    }

    public void G0() {
        this.w = null;
        m1 m1Var = this.p;
        if (m1Var != null) {
            m1Var.G0(false);
        }
        H0();
        this.l.c(null);
        this.l.notifyDataSetChanged();
        L0("Q");
    }

    public void H0() {
        m1 m1Var = this.q;
        if (m1Var != null) {
            m1Var.G0(false);
        }
        m1 m1Var2 = this.r;
        if (m1Var2 != null) {
            m1Var2.G0(false);
        }
        m1 m1Var3 = this.s;
        if (m1Var3 != null) {
            m1Var3.G0(false);
        }
    }

    public boolean I0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public void J0(boolean z) {
        FenShenEntity fenShenEntity = this.w;
        if (fenShenEntity == null || fenShenEntity.getFollowRxType() != 0) {
            return;
        }
        m1 m1Var = this.p;
        if (m1Var != null) {
            if (z) {
                m1Var.G0(true);
                this.p.y0((100 - this.w.getRxAlpha()) / 100.0f);
            } else {
                m1Var.y0(0.0f);
            }
        }
        m1 m1Var2 = this.q;
        if (m1Var2 != null) {
            if (z) {
                m1Var2.G0(true);
                this.q.y0((100 - this.w.getRxAlpha()) / 100.0f);
            } else {
                m1Var2.y0(0.0f);
            }
        }
        m1 m1Var3 = this.r;
        if (m1Var3 != null) {
            if (z) {
                m1Var3.G0(true);
                this.r.y0((100 - this.w.getRxAlpha()) / 100.0f);
            } else {
                m1Var3.y0(0.0f);
            }
        }
        m1 m1Var4 = this.s;
        if (m1Var4 != null) {
            if (!z) {
                m1Var4.y0(0.0f);
                return;
            }
            m1Var4.G0(true);
            this.s.y0((100 - this.w.getRxAlpha()) / 100.0f);
        }
    }

    public void K0(BgBean bgBean) {
        this.v = bgBean;
        List<FenShenEntity> g2 = glide.r_.a.n.g.g.c().g();
        ArrayList arrayList = new ArrayList();
        if (bgBean != null && !TextUtils.isEmpty(bgBean.getFenShenJson())) {
            FenShenEntity fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(bgBean.getFenShenJson(), FenShenEntity.class);
            FenShenEntity fenShenEntity2 = null;
            Iterator<FenShenEntity> it = g2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FenShenEntity next = it.next();
                if (next.getCreateTime() == next.getCreateTime() && next.getId().equals(next.getId())) {
                    fenShenEntity2 = next;
                    break;
                }
            }
            if (fenShenEntity2 == null) {
                arrayList.add(fenShenEntity);
            }
        }
        arrayList.addAll(g2);
        L0('P' + glide.w_.a.m.f.a(arrayList));
        if (this.w == null) {
            L0("Q");
            return;
        }
        L0('Q' + glide.w_.a.m.f.a(this.w));
    }

    public synchronized void L0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void N0(float f2) {
        m1 m1Var = this.p;
        if (m1Var != null) {
            m1Var.y0(f2);
        }
        m1 m1Var2 = this.q;
        if (m1Var2 != null) {
            m1Var2.y0(f2);
        }
        m1 m1Var3 = this.r;
        if (m1Var3 != null) {
            m1Var3.y0(f2);
        }
        m1 m1Var4 = this.s;
        if (m1Var4 != null) {
            m1Var4.y0(f2);
        }
    }

    public final void O0(m1 m1Var) {
        FenShenEntity fenShenEntity = this.u;
        if (fenShenEntity != null) {
            fenShenEntity.setRxWidth(m1Var.I());
            this.u.setRxHeight(m1Var.H());
            this.u.setRxX(m1Var.O());
            this.u.setRxY(m1Var.P());
            this.u.setCopyRxWidth(this.p.I());
            this.u.setCopyRxHeight(this.p.H());
            this.u.setCopyRxX(this.p.O());
            this.u.setCopyRxY(this.p.P());
            this.u.setFenShenType(8);
        }
    }

    public final void P0(FenShenEntity fenShenEntity, boolean z, BgBean bgBean) {
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        FenShenEntity fenShenEntity2;
        this.w = fenShenEntity;
        L0('Q' + glide.w_.a.m.f.a(this.w));
        m1 m1Var = this.p;
        if (m1Var != null) {
            m1Var.G0(true);
            m1 cameraLayer = this.o.getCameraLayer();
            if (cameraLayer != null) {
                float I = cameraLayer.I();
                float H = cameraLayer.H();
                float O = cameraLayer.O();
                float P = cameraLayer.P();
                float y = glide.w_.a.m.c.y();
                float f11 = glide.r_.a.g.a.b;
                if (this.t.q0()) {
                    this.t.d0();
                }
                if (this.p.K() < 1.0f) {
                    this.p.y0(1.0f);
                }
                if (bgBean != null && fenShenEntity.getFollowRxType() == 0) {
                    if (bgBean.getRxDelayShowTime() > 0) {
                        this.p.y0(0.0f);
                    }
                    if (!bgBean.isShowRx()) {
                        this.p.G0(false);
                    }
                }
                this.t.i1(0);
                this.p.w0("gs");
                this.t.j1(this.p);
                H0();
                int fenShenType = fenShenEntity.getFenShenType();
                switch (fenShenType) {
                    case 1:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f12 = (y / 4.0f) * 3.0f;
                        float f13 = (f12 / I) * H;
                        cameraLayer.D0(f12, f13);
                        float f14 = f12 / 2.0f;
                        float f15 = f12 / 10.0f;
                        float f16 = f11 / 2.0f;
                        cameraLayer.k0(f14 - f15, f16);
                        this.p.D0(f12, f13);
                        this.p.k0((y - f14) + f15, f16);
                        if (!this.t.q0()) {
                            this.t.c0();
                            break;
                        }
                        break;
                    case 2:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f17 = (y / 4.0f) * 3.0f;
                        float f18 = (f17 / I) * H;
                        cameraLayer.D0(f17, f18);
                        float f19 = f17 / 2.0f;
                        float f20 = f17 / 10.0f;
                        float f21 = f11 / 2.0f;
                        cameraLayer.k0(f19 - f20, f21);
                        this.p.D0(f17, f18);
                        this.p.k0((y - f19) + f20, f21);
                        break;
                    case 3:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f22 = (y / I) * H;
                        cameraLayer.D0(y, f22);
                        float f23 = y / 2.0f;
                        float f24 = f11 / 2.0f;
                        cameraLayer.k0(f23, f24);
                        this.p.D0(y * 0.8f, f22 * 0.8f);
                        this.p.k0(f23 * 0.4f, f24);
                        break;
                    case 4:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f25 = (y / I) * H;
                        cameraLayer.D0(y, f25);
                        float f26 = y / 2.0f;
                        float f27 = f11 / 2.0f;
                        cameraLayer.k0(f26, f27);
                        this.p.D0(y * 0.8f, f25 * 0.8f);
                        this.p.k0(f26 * 1.6f, f27);
                        break;
                    case 5:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f28 = (y / I) * H;
                        cameraLayer.D0(y, f28);
                        float f29 = y / 2.0f;
                        float f30 = f11 / 2.0f;
                        cameraLayer.k0(f29, f30);
                        this.p.D0(y * 1.5f, f28 * 1.5f);
                        this.p.k0(f29, f30 / 1.2f);
                        this.p.y0(0.7f);
                        if (bgBean != null && bgBean.getRxDelayShowTime() > 0) {
                            this.p.y0(0.0f);
                            break;
                        }
                        break;
                    case 6:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f31 = (y / I) * H;
                        cameraLayer.D0(y, f31);
                        float f32 = y / 2.0f;
                        float f33 = f11 / 2.0f;
                        cameraLayer.k0(f32, f33);
                        this.p.D0(y * 1.5f, f31 * 1.5f);
                        this.p.k0(f32 * 0.8f, f33 / 1.2f);
                        this.p.y0(0.7f);
                        if (bgBean != null && bgBean.getRxDelayShowTime() > 0) {
                            this.p.y0(0.0f);
                            break;
                        }
                        break;
                    case 7:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        float f34 = (y / I) * H;
                        float f35 = y / 2.0f;
                        float f36 = f11 / 2.0f;
                        cameraLayer.D0(y, f34);
                        cameraLayer.k0(f35, f36);
                        this.p.D0(y * 1.5f, f34 * 1.5f);
                        this.p.k0(f35 * 1.2f, f36 / 1.2f);
                        this.p.y0(0.7f);
                        if (bgBean != null && bgBean.getRxDelayShowTime() > 0) {
                            this.p.y0(0.0f);
                            break;
                        }
                        break;
                    case 8:
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        if (fenShenEntity.getRxWidth() != 0.0f) {
                            if (fenShenEntity.getAddFenShenType() == 1 && !this.t.q0()) {
                                this.t.c0();
                            }
                            float rxX = fenShenEntity.getRxX();
                            float rxY = fenShenEntity.getRxY();
                            float rxWidth = fenShenEntity.getRxWidth();
                            float rxHeight = fenShenEntity.getRxHeight();
                            float copyRxX = fenShenEntity.getCopyRxX();
                            float copyRxY = fenShenEntity.getCopyRxY();
                            float copyRxWidth = fenShenEntity.getCopyRxWidth();
                            float copyRxHeight = fenShenEntity.getCopyRxHeight();
                            if (glide.r_.a.g.a.a) {
                                f6 = rxHeight;
                                f7 = copyRxX;
                                f8 = copyRxY;
                                f9 = copyRxWidth;
                                f10 = copyRxHeight;
                            } else {
                                List<Float> c2 = glide.r_.a.g.a.c(y, f11, glide.r_.a.g.a.c, glide.r_.a.g.a.d, rxX, rxY, true);
                                float floatValue = c2.get(1).floatValue();
                                float floatValue2 = c2.get(2).floatValue();
                                rxWidth *= c2.get(0).floatValue();
                                float floatValue3 = rxHeight * c2.get(0).floatValue();
                                List<Float> c3 = glide.r_.a.g.a.c(y, f11, glide.r_.a.g.a.c, glide.r_.a.g.a.d, copyRxX, copyRxY, true);
                                float floatValue4 = c3.get(1).floatValue();
                                float floatValue5 = c3.get(2).floatValue();
                                float floatValue6 = copyRxWidth * c3.get(0).floatValue();
                                float floatValue7 = copyRxHeight * c3.get(0).floatValue();
                                f6 = floatValue3;
                                f7 = floatValue4;
                                f8 = floatValue5;
                                f9 = floatValue6;
                                f10 = floatValue7;
                                rxX = floatValue;
                                rxY = floatValue2;
                            }
                            cameraLayer.D0(rxWidth, f6);
                            cameraLayer.k0(rxX, rxY);
                            cameraLayer.y0((100 - fenShenEntity.getRxAlpha()) / 100.0f);
                            this.p.D0(f9, f10);
                            this.p.k0(f7, f8);
                            this.p.y0((100 - fenShenEntity.getCopyRxAlpha()) / 100.0f);
                            if (fenShenEntity.getFollowRxType() == 1) {
                                this.p.w0("");
                            }
                            glide.w_.a.m.a.b("aaae", "rxWidth:" + rxWidth);
                            glide.w_.a.m.a.b("aaae", "rxHeight:" + f6);
                            glide.w_.a.m.a.b("aaae", "rxX:" + rxX);
                            glide.w_.a.m.a.b("aaae", "rxY:" + rxY);
                            glide.w_.a.m.a.b("aaae", "fenShenEntity.getRxAlpha():" + fenShenEntity.getRxAlpha());
                            glide.w_.a.m.a.b("aaae", "copyRxWidth:" + f9);
                            glide.w_.a.m.a.b("aaae", "copyRxHeight:" + f10);
                            glide.w_.a.m.a.b("aaae", "copyRxX:" + f7);
                            glide.w_.a.m.a.b("aaae", "copyRxY:" + f8);
                            glide.w_.a.m.a.b("aaae", "fenShenEntity.getCopyRxAlpha():" + fenShenEntity.getCopyRxAlpha());
                            f2 = f4;
                            f3 = f5;
                            M0(cameraLayer, I, H, f3, f2);
                            if (bgBean != null && bgBean.getRxDelayShowTime() > 0) {
                                cameraLayer.y0(0.0f);
                                if (fenShenEntity.getFollowRxType() == 0) {
                                    this.p.y0(0.0f);
                                    break;
                                }
                            }
                        }
                        f2 = f4;
                        f3 = f5;
                        break;
                    case 9:
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        this.x = 1;
                        B0(new m(y, I, H, f11, cameraLayer, f5, P, bgBean, fenShenEntity));
                        f2 = f4;
                        f3 = f5;
                        break;
                    case 10:
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        this.x = 1;
                        B0(new n(y, I, H, f11, cameraLayer, f5, P, bgBean, fenShenEntity));
                        f2 = f4;
                        f3 = f5;
                        break;
                    case 11:
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        this.x = 1;
                        B0(new o(y, I, H, f11, cameraLayer, f5, P, bgBean, fenShenEntity));
                        f2 = f4;
                        f3 = f5;
                        break;
                    case 12:
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        this.x = 3;
                        B0(new b(y, I, H, f11, cameraLayer, f5, P, bgBean, fenShenEntity));
                        f2 = f4;
                        f3 = f5;
                        break;
                    case 13:
                        this.x = 3;
                        i2 = fenShenType;
                        f4 = P;
                        f5 = O;
                        B0(new c(y, I, H, f11, cameraLayer, O, P, bgBean, fenShenEntity));
                        f2 = f4;
                        f3 = f5;
                        break;
                    default:
                        i2 = fenShenType;
                        f2 = P;
                        f3 = O;
                        break;
                }
                int i3 = i2;
                if (i3 == 9 || i3 == 10 || i3 == 11 || i3 == 12 || i3 == 13 || i3 == 8) {
                    return;
                }
                M0(cameraLayer, I, H, f3, f2);
                if (z) {
                    if ((i3 == 1 || i3 == 2 || i3 == 5) && (fenShenEntity2 = this.u) != null) {
                        if (i3 == 5) {
                            fenShenEntity2.setCopyRxAlpha(30);
                        }
                        O0(cameraLayer);
                        this.llRootView.post(new d());
                    }
                }
            }
        }
    }

    public void Q0(glide.r_.a.g.d dVar) {
        this.t = dVar;
    }

    public void R0(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.o = lSOSegmentLiveTest;
    }

    public void S0(FenShenEntity fenShenEntity, BgBean bgBean) {
        this.l.c(fenShenEntity);
        this.l.notifyDataSetChanged();
        E0(fenShenEntity, false, bgBean);
    }

    public View b() {
        View e2 = e(R.layout.pop_fen_shen);
        ButterKnife.bind(this, e2);
        return e2;
    }

    @OnClick({R.id.tv_fen_shen_sm, R.id.tv_fold})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364779) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.i);
        } else {
            if (id != 2131364787) {
                return;
            }
            f();
        }
    }
}
