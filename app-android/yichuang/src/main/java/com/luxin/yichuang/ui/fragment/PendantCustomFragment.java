package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantClassificationAdapter2;
import com.luxin.yichuang.adapter.PendantCustomAdapter;
import com.luxin.yichuang.adapter.PendantRecentAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.PendantSetTierPop;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.AddPendantActivity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseFragment;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.a_.c_.m1;
import glide.r_.a.d.s0;
import glide.r_.a.d.u0;
import glide.r_.a.d.v0;
import glide.r_.a.j.a;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantCustomFragment extends BaseFragment {
    public PendantClassificationAdapter2 B;
    public String D;
    public int E;
    public glide.r_.a.j.a H;
    public boolean I;
    public String J;
    public PendantCustomEntity K;
    public boolean L;
    public TemplateEntity M;
    public int N;
    public boolean P;
    public PendantCustomEntity Q;
    public boolean R;
    public glide.r_.a.d.f S;
    public int T;
    public boolean U;
    public boolean V;
    public int g;
    public PendantCustomAdapter h;
    public glide.r_.a.f.c j;
    public long k;

    @BindView(R.id.ll_recent_use)
    public LinearLayout llRecentUse;

    @BindView(R.id.ll_rv_data)
    public LinearLayout llRvData;

    @BindView(R.id.ll_slide)
    public LinearLayout llSlide;
    public PendantRecentAdapter m;
    public PendantCustomEntity n;
    public boolean o;
    public volatile boolean p;
    public Runnable q;
    public int r;

    @BindView(R.id.rv_all_pendant)
    public RecyclerView rvAllPendant;

    @BindView(R.id.rv_pendant_classify)
    public RecyclerView rvPendantClassify;

    @BindView(R.id.rv_recent_pendant)
    public RecyclerView rvRecentPendant;
    public int s;
    public PendantCustomEntity t;
    public int u;
    public j0 v;
    public boolean w;
    public LSOSegmentLiveTest x;
    public boolean y;
    public BgBean z;
    public final List<PendantCustomEntity> i = new ArrayList();
    public final List<PendantCustomEntity> l = new ArrayList();
    public List<BgBean.RelevancePendantBean> A = new ArrayList();
    public List<MaterialHotListBean.MaterialTypesBean> C = new ArrayList();
    public boolean F = true;
    public final List<PendantCustomEntity> G = new ArrayList();
    public List<PendantCustomEntity> O = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ PendantCustomEntity b;

        public a(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
            this.a = pendantCustomEntity;
            this.b = pendantCustomEntity2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            PendantCustomEntity pendantCustomEntity;
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getTier(), this.a.getTier()) && ((pendantCustomEntity = this.b) == null || !TextUtils.equals(pendantCustomEntity.getTier(), this.a.getTier()))) {
                    z = true;
                    break;
                }
            }
            z = false;
            if (z) {
                return;
            }
            PendantCustomFragment.this.c().removeCallbacks(PendantCustomFragment.this.q);
            PendantCustomFragment.this.c().postDelayed(PendantCustomFragment.this.q, 2000L);
            if (PendantCustomFragment.this.p) {
                glide.w_.a.m.a.b("ddd", "正在添加");
            } else if (PendantCustomFragment.this.j != null) {
                PendantCustomFragment.this.j.i(this.a);
                PendantCustomFragment.this.p = true;
                glide.w_.a.m.a.b("ddd", "调用挂件添加回调");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public a0(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ PendantCustomEntity a;

        public b(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantCustomFragment.this.c().removeCallbacks(PendantCustomFragment.this.q);
            PendantCustomFragment.this.c().postDelayed(PendantCustomFragment.this.q, 2000L);
            if (PendantCustomFragment.this.p) {
                glide.w_.a.m.a.b("ddd", "正在添加");
                return;
            }
            if (PendantCustomFragment.this.j != null) {
                PendantCustomEntity pendantCustomEntity = this.a;
                pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
                PendantCustomFragment.this.j.i(this.a);
                PendantCustomFragment.this.p = true;
                glide.w_.a.m.a.b("ddd", "调用挂件添加回调");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 implements Runnable {
        public b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = PendantCustomFragment.this.rvAllPendant;
            if (recyclerView == null || recyclerView.getScrollState() != 0 || PendantCustomFragment.this.rvAllPendant.isComputingLayout()) {
                return;
            }
            PendantCustomFragment.this.h.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements s.n {
        public final /* synthetic */ PendantCustomEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PendantCustomFragment.this.c().removeCallbacks(PendantCustomFragment.this.q);
                PendantCustomFragment.this.c().postDelayed(PendantCustomFragment.this.q, 2000L);
                if (PendantCustomFragment.this.p) {
                    glide.w_.a.m.a.b("ddd", "正在添加");
                    return;
                }
                if (PendantCustomFragment.this.j != null) {
                    PendantCustomEntity pendantCustomEntity = c.this.a;
                    pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
                    PendantCustomFragment.this.j.i(c.this.a);
                    PendantCustomFragment.this.p = true;
                    glide.w_.a.m.a.b("ddd", "调用挂件添加回调");
                }
            }
        }

        public c(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.r_.a.n.g.s.n
        public void a(TemplateEntity templateEntity, BgBean bgBean) {
            if (templateEntity == null || bgBean == null) {
                return;
            }
            PendantCustomFragment.this.M = templateEntity;
            glide.r_.a.d.i0 i0Var = new glide.r_.a.d.i0();
            i0Var.j(1);
            q.a.a.c.c().l(i0Var);
            if (PendantCustomFragment.this.v != null) {
                PendantCustomFragment.this.v.d(PendantCustomFragment.this.M);
            }
            PendantCustomEntity pendantCustomEntity = null;
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PendantCustomEntity next = it.next();
                if (TextUtils.equals(next.getTier(), this.a.getTier())) {
                    pendantCustomEntity = next;
                    break;
                }
            }
            long j = 0;
            if (pendantCustomEntity != null && PendantCustomFragment.this.j != null) {
                PendantCustomFragment.this.j.e(pendantCustomEntity);
                j = 380;
            }
            PendantCustomFragment.this.c().postDelayed(new a(), j);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 implements Runnable {
        public final /* synthetic */ int a;

        public c0(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = PendantCustomFragment.this.rvAllPendant;
            if (recyclerView == null || recyclerView.getScrollState() != 0 || PendantCustomFragment.this.rvAllPendant.isComputingLayout() || PendantCustomFragment.this.h.getItemCount() <= this.a) {
                return;
            }
            PendantCustomFragment.this.h.notifyItemChanged(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements PendantSetTierPop.b {
        public final /* synthetic */ PendantCustomEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.a.setTier(this.a);
                PendantCustomFragment.this.c().removeCallbacks(PendantCustomFragment.this.q);
                PendantCustomFragment.this.c().postDelayed(PendantCustomFragment.this.q, 2000L);
                if (PendantCustomFragment.this.p) {
                    glide.w_.a.m.a.b("ddd", "正在添加");
                    return;
                }
                if (PendantCustomFragment.this.j != null) {
                    PendantCustomEntity pendantCustomEntity = d.this.a;
                    pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
                    PendantCustomFragment.this.j.i(d.this.a);
                    PendantCustomFragment.this.p = true;
                    glide.w_.a.m.a.b("ddd", "调用挂件添加回调");
                }
            }
        }

        public d(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // com.luxin.yichuang.pop.PendantSetTierPop.b
        public void a(String str, PendantCustomEntity pendantCustomEntity) {
            long j;
            if (pendantCustomEntity == null || PendantCustomFragment.this.j == null) {
                j = 0;
            } else {
                PendantCustomFragment.this.j.e(pendantCustomEntity);
                j = 380;
            }
            PendantCustomFragment.this.c().postDelayed(new a(str), j);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 implements Runnable {
        public d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantCustomFragment.this.p = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public final /* synthetic */ PendantCustomEntity a;

        public e(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PendantCustomFragment.this.l.remove(this.a);
            PendantCustomEntity i = glide.r_.a.n.g.n.c().i(this.a.getId().longValue());
            if (i != null) {
                i.setIsRecentUse(false);
                glide.r_.a.n.g.n.c().l(i);
            }
            PendantCustomFragment.this.m.notifyDataSetChanged();
            PendantCustomFragment.this.T0();
            PendantCustomFragment.this.c1();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends TypeToken<List<BgBean>> {
        public e0(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {
        public final /* synthetic */ PendantCustomEntity a;

        public f(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PendantCustomFragment.this.r0(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 implements RecycleItemTouchHelper2.a {
        public f0() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            if (i == 0 || i2 == 0) {
                return;
            }
            PendantCustomFragment.this.s = i2;
            PendantCustomFragment.this.h.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            if (PendantCustomFragment.this.r != 0 && PendantCustomFragment.this.s != 0 && PendantCustomFragment.this.r != PendantCustomFragment.this.s) {
                PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) PendantCustomFragment.this.i.get(PendantCustomFragment.this.r);
                PendantCustomFragment.this.i.remove(pendantCustomEntity);
                PendantCustomFragment.this.i.add(PendantCustomFragment.this.s, pendantCustomEntity);
                if (PendantCustomFragment.this.E == 0) {
                    PendantCustomFragment.this.G.remove(pendantCustomEntity);
                    PendantCustomFragment.this.G.add(PendantCustomFragment.this.s - 1, pendantCustomEntity);
                }
                PendantCustomFragment.this.j0();
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.2f);
                viewHolder.itemView.setScaleY(1.2f);
                PendantCustomFragment.this.r = viewHolder.getAdapterPosition();
                PendantCustomFragment pendantCustomFragment = PendantCustomFragment.this;
                pendantCustomFragment.s = pendantCustomFragment.r;
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            if (!PendantCustomFragment.this.o) {
                return 0;
            }
            if (viewHolder == null || viewHolder.getAdapterPosition() != 0) {
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }
            return 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;

        public g(PendantCustomFragment pendantCustomFragment, String str) {
            this.a = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            q.a.a.c.c().l(new glide.r_.a.d.c0(this.a));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 extends TypeToken<List<BgBean>> {
        public g0(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements s.n {
        public final /* synthetic */ PendantCustomEntity a;

        public h(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.r_.a.n.g.s.n
        public void a(TemplateEntity templateEntity, BgBean bgBean) {
            if (templateEntity != null && bgBean != null) {
                PendantCustomFragment.this.M = templateEntity;
                PendantCustomFragment.this.z = bgBean;
            }
            if (!this.a.isSel()) {
                this.a.setRelevance(true);
                PendantCustomFragment.this.i0(this.a, null);
            }
            if (PendantCustomFragment.this.v != null) {
                PendantCustomFragment.this.v.d(PendantCustomFragment.this.M);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public h0(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;
        public final /* synthetic */ PendantCustomEntity b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(i iVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(i iVar) {
            }
        }

        public i(InputMarqueeDialog inputMarqueeDialog, PendantCustomEntity pendantCustomEntity) {
            this.a = inputMarqueeDialog;
            this.b = pendantCustomEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a2 = this.a.a();
            if (TextUtils.isEmpty(a2)) {
                glide.w_.a.m.b.f("挂件名不能为空");
                return;
            }
            boolean z = !a2.equals(this.b.getPendantName());
            boolean z2 = this.a.b() != 0 ? PendantCustomFragment.this.g - 1 != this.a.c() : false;
            if (!z && !z2) {
                glide.w_.a.m.b.f("挂件名和挂件位置都未修改");
                return;
            }
            if (z && z2) {
                if (PendantCustomFragment.this.y0(a2)) {
                    glide.w_.a.m.b.f("该挂件名已经存在");
                    return;
                }
                this.b.setPendantName(a2);
                int indexOf = PendantCustomFragment.this.l.indexOf(this.b);
                if (indexOf != -1) {
                    ((PendantCustomEntity) PendantCustomFragment.this.l.get(indexOf)).setPendantName(a2);
                    PendantCustomFragment.this.m.notifyItemChanged(indexOf);
                }
                PendantCustomFragment.this.g = this.a.c();
                PendantCustomFragment.this.i.remove(this.b);
                PendantCustomFragment.this.i.add(PendantCustomFragment.this.g + 1, this.b);
                if (PendantCustomFragment.this.E == 0) {
                    PendantCustomFragment.this.G.remove(this.b);
                    PendantCustomFragment.this.G.add(PendantCustomFragment.this.g, this.b);
                }
                PendantCustomFragment.this.j0();
                this.a.dismiss();
                if (PendantCustomFragment.this.M != null && PendantCustomFragment.this.M.getFinalIsYanBo() && PendantCustomFragment.this.A.size() > 0) {
                    boolean p0 = PendantCustomFragment.this.p0();
                    PendantCustomFragment.this.V = true;
                    if (p0) {
                        TemplateEntity B = glide.r_.a.n.g.s.i().B(PendantCustomFragment.this.M.getId());
                        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                        BgBean bgBean = (BgBean) list.get(PendantCustomFragment.this.N);
                        bgBean.setRelevancePendantBeanList(PendantCustomFragment.this.A);
                        B.setBgBeanJson(glide.w_.a.m.f.c().toJson(list));
                        glide.r_.a.n.g.s.i().H(B);
                        PendantCustomFragment.this.M = B;
                        PendantCustomFragment.this.z = bgBean;
                        if (PendantCustomFragment.this.v != null) {
                            PendantCustomFragment.this.v.i(PendantCustomFragment.this.M, PendantCustomFragment.this.z);
                        }
                    }
                }
            }
            if (z && !z2) {
                if (PendantCustomFragment.this.y0(a2)) {
                    glide.w_.a.m.b.f("该挂件名已经存在");
                    return;
                }
                PendantCustomEntity i = glide.r_.a.n.g.n.c().i(this.b.getId().longValue());
                if (i != null) {
                    i.setPendantName(a2);
                    glide.r_.a.n.g.n.c().l(i);
                }
                this.b.setPendantName(a2);
                this.a.dismiss();
                PendantCustomFragment pendantCustomFragment = PendantCustomFragment.this;
                pendantCustomFragment.G0(pendantCustomFragment.g);
                int indexOf2 = PendantCustomFragment.this.l.indexOf(this.b);
                if (indexOf2 != -1) {
                    ((PendantCustomEntity) PendantCustomFragment.this.l.get(indexOf2)).setPendantName(a2);
                    PendantCustomFragment.this.m.notifyItemChanged(indexOf2);
                }
                if (PendantCustomFragment.this.M != null && PendantCustomFragment.this.M.getFinalIsYanBo() && PendantCustomFragment.this.A.size() > 0) {
                    boolean p02 = PendantCustomFragment.this.p0();
                    PendantCustomFragment.this.V = true;
                    if (p02) {
                        TemplateEntity B2 = glide.r_.a.n.g.s.i().B(PendantCustomFragment.this.M.getId());
                        List list2 = (List) glide.w_.a.m.f.c().fromJson(B2.getBgBeanJson(), new b(this).getType());
                        BgBean bgBean2 = (BgBean) list2.get(PendantCustomFragment.this.N);
                        bgBean2.setRelevancePendantBeanList(PendantCustomFragment.this.A);
                        B2.setBgBeanJson(glide.w_.a.m.f.c().toJson(list2));
                        glide.r_.a.n.g.s.i().H(B2);
                        PendantCustomFragment.this.M = B2;
                        PendantCustomFragment.this.z = bgBean2;
                        if (PendantCustomFragment.this.v != null) {
                            PendantCustomFragment.this.v.i(PendantCustomFragment.this.M, PendantCustomFragment.this.z);
                        }
                    }
                }
                PendantCustomFragment.this.c1();
            }
            if (z || !z2) {
                return;
            }
            PendantCustomFragment.this.g = this.a.c();
            PendantCustomFragment.this.i.remove(this.b);
            PendantCustomFragment.this.i.add(PendantCustomFragment.this.g + 1, this.b);
            if (PendantCustomFragment.this.E == 0) {
                PendantCustomFragment.this.G.remove(this.b);
                PendantCustomFragment.this.G.add(PendantCustomFragment.this.g, this.b);
            }
            PendantCustomFragment.this.j0();
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i0 extends TypeToken<List<Long>> {
        public i0(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public final /* synthetic */ PendantCustomEntity a;

        public j(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PendantCustomFragment.this.G.remove(this.a);
            PendantCustomFragment.this.h.getData().remove(this.a);
            glide.r_.a.n.g.n.c().a(this.a);
            if (PendantCustomFragment.this.l.indexOf(this.a) != -1) {
                PendantCustomFragment.this.l.remove(this.a);
                PendantCustomFragment.this.m.notifyDataSetChanged();
            }
            PendantCustomFragment.this.X0();
            if (PendantCustomFragment.this.j != null) {
                PendantCustomFragment.this.j.e(this.a);
                q.a.a.c.c().l(new glide.r_.a.d.b0(2));
            }
            if (PendantCustomFragment.this.v != null) {
                PendantCustomFragment.this.v.b(this.a);
            }
            PendantCustomFragment.this.q0(this.a);
            PendantCustomFragment.this.c1();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j0 {
        void a(TemplateEntity templateEntity);

        void b(PendantCustomEntity pendantCustomEntity);

        void c(BgBean.RelevancePendantBean relevancePendantBean, PendantCustomEntity pendantCustomEntity);

        void d(TemplateEntity templateEntity);

        void e(List<PendantCustomEntity> list);

        void f();

        void g(int i);

        void h(TemplateEntity templateEntity);

        void i(TemplateEntity templateEntity, BgBean bgBean);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.d {
        public k() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            PendantCustomFragment.this.E = i;
            if (PendantCustomFragment.this.B.b() != i) {
                PendantCustomFragment.this.B.c(i);
                PendantCustomFragment.this.B.notifyDataSetChanged();
                PendantCustomFragment pendantCustomFragment = PendantCustomFragment.this;
                pendantCustomFragment.D = ((MaterialHotListBean.MaterialTypesBean) pendantCustomFragment.B.getItem(i)).getName();
                PendantCustomFragment.this.f1();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TypeToken<List<Long>> {
        public l(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements Runnable {
        public final /* synthetic */ PendantCustomEntity a;

        public m(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTier(PendantCustomFragment.this.J);
            v0 v0Var = new v0();
            v0Var.e(2);
            v0Var.f(this.a);
            q.a.a.c.c().l(v0Var);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TypeToken<List<BgBean>> {
        public n(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends TypeToken<List<BgBean>> {
        public o(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends TypeToken<List<BgBean>> {
        public p(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public q(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TypeToken<List<BgBean>> {
        public r(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public s(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements glide.i_.a.a.a.g.b {
        public t() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id != 2131361957) {
                if (id != 2131364761) {
                    return;
                }
                PendantCustomFragment pendantCustomFragment = PendantCustomFragment.this;
                pendantCustomFragment.S0((PendantCustomEntity) pendantCustomFragment.m.getItem(i));
                return;
            }
            if (PendantCustomFragment.this.x0()) {
                return;
            }
            PendantCustomFragment pendantCustomFragment2 = PendantCustomFragment.this;
            pendantCustomFragment2.h1((PendantCustomEntity) pendantCustomFragment2.m.getItem(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements s.n {
            public final /* synthetic */ PendantCustomEntity a;

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // glide.r_.a.n.g.s.n
            public void a(TemplateEntity templateEntity, BgBean bgBean) {
                Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().getId().longValue() == this.a.getId().longValue()) {
                        if (PendantCustomFragment.this.j != null) {
                            PendantCustomFragment.this.j.e(this.a);
                        }
                    }
                }
                PendantCustomFragment.this.M = templateEntity;
                PendantCustomFragment.this.z = bgBean;
                PendantCustomFragment.this.h.notifyDataSetChanged();
                if (PendantCustomFragment.this.v != null) {
                    PendantCustomFragment.this.v.d(PendantCustomFragment.this.M);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements a.f {
            public final /* synthetic */ PendantCustomEntity a;

            public b(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // glide.r_.a.j.a.f
            public void a(int i) {
                PendantCustomFragment.this.P0(this.a, i);
            }

            @Override // glide.r_.a.j.a.f
            public void b(int i) {
                PendantCustomFragment.this.I0(this.a, i);
            }

            @Override // glide.r_.a.j.a.f
            public void c() {
            }

            @Override // glide.r_.a.j.a.f
            public void d() {
                PendantCustomFragment.this.Q0(this.a);
            }

            @Override // glide.r_.a.j.a.f
            public void e(int i) {
                PendantCustomFragment.this.N0(this.a, i);
            }

            @Override // glide.r_.a.j.a.f
            public void f(int i) {
                PendantCustomFragment.this.J0(this.a, i);
            }
        }

        public u() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantCustomFragment.this.g = i;
            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) PendantCustomFragment.this.h.getItem(i);
            switch (view.getId()) {
                case R.id.card_content /* 2131361957 */:
                    if (PendantCustomFragment.this.x0()) {
                        return;
                    }
                    if (PendantCustomFragment.this.z == null || !PendantCustomFragment.this.z.isProtect()) {
                        PendantCustomFragment.this.k0(i, pendantCustomEntity);
                        return;
                    } else {
                        glide.w_.a.m.b.e(glide.r_.a.p.z.c(PendantCustomFragment.this.z));
                        return;
                    }
                case R.id.iv_edit_delete /* 2131362456 */:
                    PendantCustomFragment.this.l0(pendantCustomEntity);
                    return;
                case R.id.iv_edit_name /* 2131362458 */:
                    PendantCustomFragment.this.m0(pendantCustomEntity);
                    return;
                case R.id.tv_setting /* 2131365353 */:
                    if (pendantCustomEntity.isRelevance()) {
                        glide.w_.a.m.b.f("该挂件在当前场景属于关联挂件，请前往\"关联素材设置\"界面进行设置");
                        return;
                    }
                    if (PendantCustomFragment.this.H != null) {
                        PendantCustomFragment.this.H.dismiss();
                        PendantCustomFragment.this.H = null;
                    }
                    PendantCustomFragment.this.H = new glide.r_.a.j.a(PendantCustomFragment.this.e());
                    PendantCustomFragment.this.H.g(new b(pendantCustomEntity));
                    PendantCustomFragment.this.H.show();
                    PendantCustomFragment.this.H.e(pendantCustomEntity);
                    return;
                case R.id.tv_yet_add /* 2131365663 */:
                    if (PendantCustomFragment.this.x0()) {
                        return;
                    }
                    if (PendantCustomFragment.this.z == null || !PendantCustomFragment.this.z.isProtect()) {
                        glide.r_.a.n.g.s.i().f(PendantCustomFragment.this.M, PendantCustomFragment.this.N, pendantCustomEntity, new a(pendantCustomEntity));
                        return;
                    } else {
                        glide.w_.a.m.b.e(glide.r_.a.p.z.c(PendantCustomFragment.this.z));
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v extends TypeToken<List<BgBean>> {
        public v(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public w(PendantCustomFragment pendantCustomFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements Runnable {
        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PendantCustomFragment.this.v != null) {
                PendantCustomFragment.this.v.i(PendantCustomFragment.this.M, PendantCustomFragment.this.z);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements Runnable {
        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantCustomFragment.this.v0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z extends TypeToken<List<BgBean>> {
        public z(PendantCustomFragment pendantCustomFragment) {
        }
    }

    public PendantCustomFragment() {
        new ArrayList();
    }

    public static PendantCustomFragment E0(int i2) {
        PendantCustomFragment pendantCustomFragment = new PendantCustomFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i2);
        pendantCustomFragment.setArguments(bundle);
        return pendantCustomFragment;
    }

    public void A0(boolean z2) {
        this.P = z2;
        glide.w_.a.m.a.b("aaar", "onResume");
        if (z2) {
            F0();
        }
    }

    public final void B0(boolean z2) {
        this.C.clear();
        MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
        materialTypesBean.setName("全部挂件");
        if (z2) {
            this.D = materialTypesBean.getName();
        }
        this.C.add(materialTypesBean);
        for (PendantClassifyEntity pendantClassifyEntity : glide.r_.a.n.g.m.b().g(0)) {
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName(pendantClassifyEntity.getPendantClassifyName());
            this.C.add(materialTypesBean2);
        }
        if (z2 || this.E == 0 || glide.r_.a.n.g.m.b().d(this.D, 0) != null) {
            return;
        }
        this.E = 0;
        this.D = materialTypesBean.getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void C0() {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.PendantCustomFragment.C0():void");
    }

    public final void D0() {
        List<PendantCustomEntity> k2 = glide.r_.a.n.g.n.c().k();
        if (k2 != null) {
            this.l.clear();
            this.l.addAll(k2);
            for (PendantCustomEntity pendantCustomEntity : this.l) {
                pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
            }
        }
    }

    public final synchronized void F0() {
        if (this.P && this.h != null) {
            if (z0()) {
                RecyclerView recyclerView = this.rvAllPendant;
                if (recyclerView != null && recyclerView.getScrollState() == 0 && !this.rvAllPendant.isComputingLayout()) {
                    this.h.notifyDataSetChanged();
                }
            } else {
                c().post(new b0());
            }
        }
    }

    public final synchronized void G0(int i2) {
        if (this.P && this.h != null) {
            if (z0()) {
                RecyclerView recyclerView = this.rvAllPendant;
                if (recyclerView != null && recyclerView.getScrollState() == 0 && !this.rvAllPendant.isComputingLayout() && this.h.getItemCount() > i2) {
                    this.h.notifyItemChanged(i2);
                }
            } else {
                c().post(new c0(i2));
            }
        }
    }

    public void H0(PendantCustomEntity pendantCustomEntity, float f2) {
        if (this.x != null && glide.r_.a.n.d.a_.contains(pendantCustomEntity)) {
            Iterator<m1> it = this.x.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                String T = next.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    next.y0(pendantCustomEntity.getAlphaFloat());
                    break;
                }
            }
        }
        LSOSegmentLiveTest lSOSegmentLiveTest = this.x;
        if (lSOSegmentLiveTest == null || pendantCustomEntity != null) {
            return;
        }
        lSOSegmentLiveTest.getCameraLayer().y0(f2);
    }

    public void I0(PendantCustomEntity pendantCustomEntity, int i2) {
        if (this.x != null && glide.r_.a.n.d.a_.contains(pendantCustomEntity)) {
            Iterator<m1> it = this.x.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                String T = next.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    int ktColorType = pendantCustomEntity.getKtColorType();
                    if (ktColorType == 0) {
                        next.u0(glide.r_.a.p.g0.d(0, i2));
                    } else if (ktColorType == 1) {
                        next.s0(glide.r_.a.p.g0.c(1, i2));
                    }
                }
            }
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setChromaticAberration(pendantCustomEntity.getChromaticAberration());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setChromaticAberration(pendantCustomEntity.getChromaticAberration());
            G0(indexOf2);
        }
    }

    public void J0(PendantCustomEntity pendantCustomEntity, int i2) {
        if (this.x != null && glide.r_.a.n.d.a_.contains(pendantCustomEntity)) {
            Iterator<m1> it = this.x.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                String T = next.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    if (i2 == 0) {
                        next.p0(LSOGreenMattingType.GREEN_MATTING);
                        next.u0(glide.r_.a.p.g0.d(0, pendantCustomEntity.getChromaticAberration()));
                    } else if (i2 == 1) {
                        next.p0(LSOGreenMattingType.BLUE_MATTING);
                        next.s0(glide.r_.a.p.g0.c(1, pendantCustomEntity.getChromaticAberration()));
                    } else if (i2 == 2) {
                        next.p0(LSOGreenMattingType.RED_MATTING);
                    } else if (i2 == 3) {
                        next.p0(LSOGreenMattingType.NONE);
                    }
                }
            }
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setKtColorType(pendantCustomEntity.getKtColorType());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setKtColorType(pendantCustomEntity.getKtColorType());
            G0(indexOf2);
        }
    }

    public void K0(PendantCustomEntity pendantCustomEntity) {
        if (this.x != null && glide.r_.a.n.d.a_.contains(pendantCustomEntity)) {
            Iterator<m1> it = this.x.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                String T = next.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    if (pendantCustomEntity.getKtColorType() == 0) {
                        next.t0(pendantCustomEntity.getMaxYz());
                    }
                }
            }
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setChromaticAberration(pendantCustomEntity.getChromaticAberration());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setChromaticAberration(pendantCustomEntity.getChromaticAberration());
            G0(indexOf2);
        }
    }

    public void L0(PendantCustomEntity pendantCustomEntity) {
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setIsAutoPlay(pendantCustomEntity.getIsAutoPlay());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setIsAutoPlay(pendantCustomEntity.getIsAutoPlay());
            G0(indexOf2);
        }
    }

    public void M0(PendantCustomEntity pendantCustomEntity) {
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setPlayType(pendantCustomEntity.getPlayType());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setPlayType(pendantCustomEntity.getPlayType());
            G0(indexOf2);
        }
    }

    public void N0(PendantCustomEntity pendantCustomEntity, int i2) {
        pendantCustomEntity.setVoiceNum(i2);
        glide.r_.a.f.c cVar = this.j;
        if (cVar != null) {
            cVar.h(pendantCustomEntity);
        }
    }

    public void O0(PendantCustomEntity pendantCustomEntity) {
        glide.r_.a.f.c cVar = this.j;
        if (cVar != null) {
            cVar.h(pendantCustomEntity);
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setIsOpenVoice(pendantCustomEntity.getIsOpenVoice());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setIsOpenVoice(pendantCustomEntity.getIsOpenVoice());
            G0(indexOf2);
        }
    }

    public void P0(PendantCustomEntity pendantCustomEntity, int i2) {
        if (this.x != null && glide.r_.a.n.d.a_.contains(pendantCustomEntity)) {
            Iterator<m1> it = this.x.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                String T = next.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    next.n0(i2);
                    break;
                }
            }
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.G.get(indexOf).setStrength(pendantCustomEntity.getStrength());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setStrength(pendantCustomEntity.getStrength());
            G0(indexOf2);
        }
    }

    public TemplateEntity Q0(PendantCustomEntity pendantCustomEntity) {
        TemplateEntity templateEntity = this.M;
        if (templateEntity == null || !templateEntity.getFinalIsYanBo()) {
            PendantCustomEntity i2 = glide.r_.a.n.g.n.c().i(pendantCustomEntity.getId().longValue());
            if (i2 != null) {
                glide.r_.a.n.g.n.c().l(o0(i2, pendantCustomEntity));
            }
        } else {
            R0(pendantCustomEntity, this.N);
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            o0(this.G.get(indexOf), pendantCustomEntity);
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            o0(this.i.get(indexOf2), pendantCustomEntity);
            G0(indexOf2);
        }
        return this.M;
    }

    public void R0(PendantCustomEntity pendantCustomEntity, int i2) {
        TemplateEntity templateEntity = this.M;
        if (templateEntity == null || !templateEntity.getFinalIsYanBo()) {
            return;
        }
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.M.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new e0(this).getType());
        if (list.size() <= i2) {
            return;
        }
        BgBean bgBean = (BgBean) list.get(i2);
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) glide.w_.a.m.f.b(glide.w_.a.m.f.a(pendantCustomEntity), BgBean.RelevancePendantBean.class);
        ArrayList arrayList = new ArrayList(relevancePendantBeanList);
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) arrayList.get(i3);
            if (relevancePendantBean.getId() == relevancePendantBean2.getId()) {
                relevancePendantBeanList.remove(relevancePendantBean2);
                relevancePendantBean.setCenterPositionX(relevancePendantBean2.getCenterPositionX());
                relevancePendantBean.setCenterPositionY(relevancePendantBean2.getCenterPositionY());
                relevancePendantBean.setPendantWidth(relevancePendantBean2.getPendantWidth());
                relevancePendantBean.setPendantHeight(relevancePendantBean2.getPendantHeight());
                relevancePendantBean.setPendantRotation(relevancePendantBean2.getPendantRotation());
                relevancePendantBean.setLocusAnimBeanList(relevancePendantBean2.getLocusAnimBeanList());
                relevancePendantBeanList.add(i3, relevancePendantBean);
                break;
            }
            i3++;
        }
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        this.z = bgBean;
        this.M = B;
        glide.r_.a.n.g.s.i().H(B);
        Y0(this.M, i2);
    }

    public final void S0(PendantCustomEntity pendantCustomEntity) {
        TipPop tipPop = new TipPop(e());
        tipPop.l0("是否将挂件从最近使用中移除？");
        tipPop.p0(new e(pendantCustomEntity));
        tipPop.a0();
    }

    public final void T0() {
        if (this.o) {
            return;
        }
        if (this.l.size() == 0) {
            this.llRecentUse.setVisibility(8);
        }
        this.llSlide.setVisibility(8);
        if (this.l.size() > 4) {
            this.llSlide.setVisibility(0);
        }
    }

    public final PendantCustomEntity U0(PendantCustomEntity pendantCustomEntity) {
        for (PendantCustomEntity pendantCustomEntity2 : this.G) {
            pendantCustomEntity2.setSel(false);
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (pendantCustomEntity2.equals(it.next())) {
                    pendantCustomEntity2.setSel(true);
                    break;
                }
            }
        }
        for (PendantCustomEntity pendantCustomEntity3 : this.l) {
            pendantCustomEntity3.setSel(false);
            Iterator<PendantCustomEntity> it2 = glide.r_.a.n.d.g().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (pendantCustomEntity3.equals(it2.next())) {
                    pendantCustomEntity3.setSel(true);
                    break;
                }
            }
        }
        PendantCustomEntity a1 = pendantCustomEntity != null ? a1(pendantCustomEntity) : null;
        this.m.notifyDataSetChanged();
        F0();
        glide.w_.a.m.a.b("aaat", "refreshListData_sendPendantData:");
        b1('U' + glide.w_.a.m.f.c().toJson(glide.r_.a.n.d.g()));
        return a1;
    }

    public void V0(TemplateEntity templateEntity, int i2) {
        Gson c2 = glide.w_.a.m.f.c();
        BgBean bgBean = (BgBean) ((List) c2.fromJson(templateEntity.getBgBeanJson(), new z(this).getType())).get(i2);
        this.M = templateEntity;
        this.N = i2;
        this.z = bgBean;
        this.A.clear();
        this.A.addAll((List) c2.fromJson(c2.toJson(this.z.getRelevancePendantBeanList()), new a0(this).getType()));
    }

    public void W0() {
        this.O.clear();
        if (glide.r_.a.n.d.g) {
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (it.hasNext()) {
                this.O.add((PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(it.next()), PendantCustomEntity.class));
            }
        }
    }

    public final void X0() {
        PendantCustomEntity i2;
        int i3 = 0;
        try {
            for (PendantCustomEntity pendantCustomEntity : this.G) {
                if (pendantCustomEntity.getId() != null && (i2 = glide.r_.a.n.g.n.c().i(pendantCustomEntity.getId().longValue())) != null) {
                    i3++;
                    i2.setPendantOrder(i3);
                    i2.setPendantName(pendantCustomEntity.getPendantName());
                    glide.r_.a.n.g.n.c().l(i2);
                }
            }
            F0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void Y0(TemplateEntity templateEntity, int i2) {
        this.w = false;
        j1(templateEntity, i2);
    }

    public void Z0() {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList(this.x.getOverLayerList());
            if (arrayList.size() > 0) {
                ArrayList<PendantCustomEntity> arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String T = ((m1) it.next()).T();
                    if (!TextUtils.isEmpty(T)) {
                        long parseLong = Long.parseLong(T);
                        int indexOf = this.G.indexOf(glide.r_.a.n.g.n.c().i(parseLong));
                        if (indexOf != -1) {
                            arrayList2.add(this.G.get(indexOf));
                        } else {
                            BgBean bgBean = this.z;
                            if (bgBean != null) {
                                Iterator<BgBean.RelevancePendantBean> it2 = bgBean.getRelevancePendantBeanList().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        BgBean.RelevancePendantBean next = it2.next();
                                        if (parseLong == next.getId()) {
                                            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(next), PendantCustomEntity.class);
                                            pendantCustomEntity.setRelevance(true);
                                            arrayList2.add(pendantCustomEntity);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                PendantCustomEntity pendantCustomEntity2 = null;
                Iterator<PendantCustomEntity> it3 = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    PendantCustomEntity next2 = it3.next();
                    if (TextUtils.equals("T1", next2.getTier())) {
                        pendantCustomEntity2 = next2;
                        break;
                    }
                }
                for (PendantCustomEntity pendantCustomEntity3 : arrayList2) {
                    Iterator<PendantCustomEntity> it4 = glide.r_.a.n.d.g().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            PendantCustomEntity next3 = it4.next();
                            if (pendantCustomEntity3.equals(next3)) {
                                pendantCustomEntity3.setTier(next3.getTier());
                                pendantCustomEntity3.setVoiceNum(next3.getVoiceNum());
                                break;
                            }
                        }
                    }
                }
                glide.r_.a.n.d.a_.clear();
                glide.r_.a.n.d.a_.addAll(arrayList2);
                if (pendantCustomEntity2 != null) {
                    glide.r_.a.n.d.b(pendantCustomEntity2);
                }
                j0 j0Var = this.v;
                if (j0Var != null) {
                    j0Var.f();
                }
                if (this.h != null) {
                    F0();
                    this.m.notifyDataSetChanged();
                }
            }
        }
    }

    public PendantCustomEntity a1(PendantCustomEntity pendantCustomEntity) {
        PendantCustomEntity i2;
        if (!pendantCustomEntity.isSel() && !pendantCustomEntity.isRelevance() && (i2 = glide.r_.a.n.g.n.c().i(pendantCustomEntity.getId().longValue())) != null) {
            pendantCustomEntity = i2;
        }
        if (!pendantCustomEntity.isSel() && pendantCustomEntity.isRelevance()) {
            Iterator<BgBean.RelevancePendantBean> it = this.A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (pendantCustomEntity.getId().longValue() == next.getId()) {
                    pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(next), PendantCustomEntity.class);
                    pendantCustomEntity.setRelevance(true);
                    break;
                }
            }
        }
        for (PendantCustomEntity pendantCustomEntity2 : this.O) {
            if (pendantCustomEntity2.getId() != null && pendantCustomEntity.getId() != null && pendantCustomEntity2.getId().equals(pendantCustomEntity.getId())) {
                pendantCustomEntity.setTier(pendantCustomEntity2.getTier());
                pendantCustomEntity.setCenterPositionX(pendantCustomEntity2.getCenterPositionX());
                pendantCustomEntity.setCenterPositionY(pendantCustomEntity2.getCenterPositionY());
                pendantCustomEntity.setPendantWidth(pendantCustomEntity2.getPendantWidth());
                pendantCustomEntity.setPendantHeight(pendantCustomEntity2.getPendantHeight());
                pendantCustomEntity.setPendantRotation(pendantCustomEntity2.getPendantRotation());
                pendantCustomEntity.setVoiceNum(pendantCustomEntity2.getVoiceNum());
                pendantCustomEntity.setKtColorType(pendantCustomEntity2.getKtColorType());
                pendantCustomEntity.setStrength(pendantCustomEntity2.getStrength());
                pendantCustomEntity.setChromaticAberration(pendantCustomEntity2.getChromaticAberration());
                pendantCustomEntity.setTransitionsSel(pendantCustomEntity2.getTransitionsSel());
                pendantCustomEntity.setTransitionsTime(pendantCustomEntity2.getTransitionsTime());
            }
        }
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf == -1) {
            return pendantCustomEntity;
        }
        PendantCustomEntity pendantCustomEntity3 = this.G.get(indexOf);
        pendantCustomEntity3.setSel(pendantCustomEntity.isSel());
        pendantCustomEntity3.setIsSetBottom(pendantCustomEntity.getIsSetBottom());
        pendantCustomEntity3.setPlayType(pendantCustomEntity.getPlayType());
        pendantCustomEntity3.setIsOpenVoice(pendantCustomEntity.getIsOpenVoice());
        pendantCustomEntity3.setIsAutoPlay(pendantCustomEntity.getIsAutoPlay());
        pendantCustomEntity3.setPlay(pendantCustomEntity.isPlay());
        pendantCustomEntity3.setVoiceNum(pendantCustomEntity.getVoiceNum());
        pendantCustomEntity3.setCenterPositionX(pendantCustomEntity.getCenterPositionX());
        pendantCustomEntity3.setCenterPositionY(pendantCustomEntity.getCenterPositionY());
        pendantCustomEntity3.setPendantWidth(pendantCustomEntity.getPendantWidth());
        pendantCustomEntity3.setPendantHeight(pendantCustomEntity.getPendantHeight());
        pendantCustomEntity3.setPendantRotation(pendantCustomEntity.getPendantRotation());
        int indexOf2 = this.l.indexOf(pendantCustomEntity3);
        if (indexOf2 != -1) {
            this.l.remove(pendantCustomEntity3);
            this.l.add(indexOf2, pendantCustomEntity3);
        }
        return pendantCustomEntity3;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void addPendantEvent(glide.r_.a.d.e eVar) {
        if (this.I) {
            return;
        }
        j0 j0Var = this.v;
        if (j0Var != null) {
            j0Var.g(eVar.a());
        }
        PendantCustomEntity b2 = eVar.b();
        if (b2 != null) {
            i0(b2, eVar.c());
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void addPendantEvent(glide.r_.a.d.f fVar) {
        this.R = true;
        this.S = fVar;
        glide.w_.a.m.a.b("aaae", "挂件添加完成通知:");
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void addPendantSuccess(glide.r_.a.d.d dVar) {
        if (this.u == 1) {
            return;
        }
        if (this.x != null && dVar.b() != 5) {
            ArrayList arrayList = new ArrayList(this.x.getOverLayerList());
            if (arrayList.size() > 0) {
                ArrayList<PendantCustomEntity> arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String T = ((m1) it.next()).T();
                    if (!TextUtils.isEmpty(T)) {
                        long parseLong = Long.parseLong(T);
                        int indexOf = this.G.indexOf(glide.r_.a.n.g.n.c().i(parseLong));
                        if (indexOf != -1) {
                            arrayList2.add(this.G.get(indexOf));
                        } else {
                            BgBean bgBean = this.z;
                            if (bgBean != null) {
                                Iterator<BgBean.RelevancePendantBean> it2 = bgBean.getRelevancePendantBeanList().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    BgBean.RelevancePendantBean next = it2.next();
                                    if (parseLong == next.getId()) {
                                        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(next), PendantCustomEntity.class);
                                        pendantCustomEntity.setRelevance(true);
                                        arrayList2.add(pendantCustomEntity);
                                        break;
                                    }
                                }
                            }
                            List list = (List) glide.w_.a.m.f.c().fromJson(glide.r_.a.n.g.u.a().c().getPendantListJson(), new s(this).getType());
                            if (list == null) {
                                list = new ArrayList();
                            }
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) it3.next();
                                    if (parseLong == relevancePendantBean.getId()) {
                                        PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(relevancePendantBean), PendantCustomEntity.class);
                                        pendantCustomEntity2.setTieZhi(true);
                                        arrayList2.add(pendantCustomEntity2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                for (PendantCustomEntity pendantCustomEntity3 : arrayList2) {
                    Iterator<PendantCustomEntity> it4 = glide.r_.a.n.d.g().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            PendantCustomEntity next2 = it4.next();
                            if (pendantCustomEntity3.equals(next2)) {
                                pendantCustomEntity3.setTier(next2.getTier());
                                pendantCustomEntity3.setVoiceNum(next2.getVoiceNum());
                                break;
                            }
                        }
                    }
                }
                glide.r_.a.n.d.a_.clear();
                glide.r_.a.n.d.a_.addAll(arrayList2);
                glide.w_.a.m.a.b("aaat", "重新处理是否选中完毕_event.getType():" + dVar.b());
            }
        }
        dVar.b();
        for (PendantCustomEntity pendantCustomEntity4 : dVar.a()) {
            if (pendantCustomEntity4 != null && !this.G.contains(pendantCustomEntity4)) {
                if (dVar.b() == 1) {
                    this.p = false;
                    pendantCustomEntity4.setSel(true);
                } else if (dVar.b() == 2) {
                    pendantCustomEntity4.setSel(false);
                }
                j0 j0Var = this.v;
                if (j0Var != null) {
                    j0Var.c(null, pendantCustomEntity4);
                }
                v0 v0Var = new v0();
                v0Var.g(pendantCustomEntity4.getTier());
                v0Var.d(pendantCustomEntity4.isSel());
                q.a.a.c.c().l(v0Var);
            } else if (pendantCustomEntity4 != null) {
                if (dVar.b() == 1) {
                    glide.w_.a.m.a.a("预设挂件设置成功");
                    pendantCustomEntity4.setSel(true);
                    this.p = false;
                    U0(pendantCustomEntity4);
                    j0 j0Var2 = this.v;
                    if (j0Var2 != null) {
                        j0Var2.c(null, pendantCustomEntity4);
                    }
                } else if (dVar.b() == 2) {
                    PendantCustomEntity U0 = U0(pendantCustomEntity4);
                    if (U0 != null) {
                        pendantCustomEntity4 = U0;
                    }
                    pendantCustomEntity4.setSel(false);
                    j0 j0Var3 = this.v;
                    if (j0Var3 != null) {
                        j0Var3.c(null, pendantCustomEntity4);
                    }
                }
                v0 v0Var2 = new v0();
                v0Var2.g(pendantCustomEntity4.getTier());
                q.a.a.c.c().l(v0Var2);
            }
        }
        if (dVar.b() == 5) {
            U0(null);
            j0 j0Var4 = this.v;
            if (j0Var4 != null) {
                j0Var4.e(this.G);
            }
            q.a.a.c.c().l(new v0());
        }
        glide.w_.a.m.a.b("aacc", "AddOrCancelPendantSuccessEvent_post_TierPendantChangeEvent_event.getType():" + dVar.b());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void addPendantSuccessEvent(glide.r_.a.d.g gVar) {
        if (gVar.a() != 1) {
            this.Q = null;
            return;
        }
        PendantCustomEntity pendantCustomEntity = this.Q;
        if (pendantCustomEntity == null || !pendantCustomEntity.isSel()) {
            return;
        }
        glide.w_.a.m.a.b("ddd", "替换挂件");
        glide.r_.a.f.c cVar = this.j;
        if (cVar != null) {
            cVar.e(this.Q);
        }
    }

    public synchronized void b1(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null) {
            s2.D(str);
            glide.w_.a.m.a.a("sendMessageToClient_message:" + str);
        }
    }

    public void c1() {
        q.a.a.c.c().l(new glide.r_.a.d.p("pendant_data_db_refresh"));
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void controllerCmdEvent(glide.r_.a.d.k kVar) {
        PendantCustomEntity pendantCustomEntity;
        PendantCustomEntity pendantCustomEntity2;
        PendantCustomEntity pendantCustomEntity3;
        PendantCustomEntity pendantCustomEntity4;
        PendantCustomEntity pendantCustomEntity5;
        PendantCustomEntity pendantCustomEntity6;
        PendantCustomEntity pendantCustomEntity7;
        PendantCustomEntity pendantCustomEntity8;
        PendantCustomEntity pendantCustomEntity9;
        PendantCustomEntity pendantCustomEntity10;
        PendantCustomEntity pendantCustomEntity11;
        PendantCustomEntity pendantCustomEntity12;
        PendantCustomEntity a1;
        if (this.u == 1) {
            return;
        }
        int a2 = kVar.a();
        int c2 = kVar.c();
        String b2 = kVar.b();
        if (c2 != 0 && !TextUtils.isEmpty(b2)) {
            if (c2 != 1) {
                if (c2 == 2) {
                    PendantCustomEntity pendantCustomEntity13 = (PendantCustomEntity) glide.w_.a.m.f.b(b2, PendantCustomEntity.class);
                    this.t = pendantCustomEntity13;
                    if (!TextUtils.equals("T1", pendantCustomEntity13.getTier()) && (a1 = a1(this.t)) != null) {
                        this.t = a1;
                    }
                    this.T = this.t.getVoiceNum().intValue();
                    this.U = this.t.getIsOpenVoice();
                    return;
                }
                if (c2 != 3) {
                    return;
                }
                int indexOf = this.l.indexOf((PendantCustomEntity) glide.w_.a.m.f.b(b2, PendantCustomEntity.class));
                if (indexOf != -1) {
                    PendantCustomEntity i2 = glide.r_.a.n.g.n.c().i(this.l.remove(indexOf).getId().longValue());
                    if (i2 != null) {
                        i2.setIsRecentUse(false);
                        glide.r_.a.n.g.n.c().l(i2);
                    }
                    this.m.notifyDataSetChanged();
                    F0();
                    T0();
                    return;
                }
                return;
            }
            if (this.F && !x0()) {
                PendantCustomEntity pendantCustomEntity14 = (PendantCustomEntity) glide.w_.a.m.f.b(b2, PendantCustomEntity.class);
                String tier = pendantCustomEntity14.getTier();
                if (!TextUtils.equals("T1", tier)) {
                    if (pendantCustomEntity14.isSel()) {
                        glide.w_.a.m.a.b("aaax", "遥控器不能再取消使用挂件");
                        return;
                    }
                    Iterator<BgBean.RelevancePendantBean> it = this.A.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().getId() == pendantCustomEntity14.getId().longValue()) {
                                pendantCustomEntity14.setRelevance(true);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    PendantCustomEntity a12 = a1(pendantCustomEntity14);
                    if (a12 != null) {
                        pendantCustomEntity14 = a12;
                    }
                }
                pendantCustomEntity14.setTier(tier);
                if (pendantCustomEntity14 != null) {
                    this.t = pendantCustomEntity14;
                    String tier2 = pendantCustomEntity14.getTier();
                    PendantCustomEntity pendantCustomEntity15 = null;
                    Iterator<PendantCustomEntity> it2 = glide.r_.a.n.d.g().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        PendantCustomEntity next = it2.next();
                        if (TextUtils.equals(tier2, next.getTier())) {
                            next.setSel(true);
                            pendantCustomEntity15 = next;
                            break;
                        }
                    }
                    if (!pendantCustomEntity14.isSel()) {
                        u0 u0Var = new u0();
                        u0Var.l(20);
                        u0Var.n(pendantCustomEntity14.getTier());
                        q.a.a.c.c().l(u0Var);
                    }
                    i0(pendantCustomEntity14, pendantCustomEntity15);
                    return;
                }
                return;
            }
            return;
        }
        if (this.F) {
            if (a2 != 713) {
                if (a2 != 999) {
                    switch (a2) {
                        case 611:
                            break;
                        case 612:
                            glide.r_.a.f.c cVar = this.j;
                            if (cVar == null || (pendantCustomEntity = this.t) == null) {
                                return;
                            }
                            cVar.d(pendantCustomEntity);
                            return;
                        case 613:
                            if (this.j == null || (pendantCustomEntity2 = this.t) == null) {
                                return;
                            }
                            if (pendantCustomEntity2.isSel()) {
                                this.t.setIsSetBottom(true);
                                this.j.d(this.t);
                                return;
                            } else {
                                this.t.setIsSetBottom(false);
                                this.j.i(this.t);
                                return;
                            }
                        case 614:
                            if (this.j == null || (pendantCustomEntity3 = this.t) == null) {
                                return;
                            }
                            pendantCustomEntity3.setIsSetBottom(true);
                            if (this.t.isSel()) {
                                this.t.setIsSetBottom(false);
                                this.j.d(this.t);
                                return;
                            } else {
                                this.t.setIsSetBottom(true);
                                this.j.i(this.t);
                                return;
                            }
                        case 615:
                            glide.r_.a.f.c cVar2 = this.j;
                            if (cVar2 == null || (pendantCustomEntity4 = this.t) == null) {
                                return;
                            }
                            cVar2.f(true, pendantCustomEntity4);
                            return;
                        case 616:
                            glide.r_.a.f.c cVar3 = this.j;
                            if (cVar3 == null || (pendantCustomEntity5 = this.t) == null) {
                                return;
                            }
                            cVar3.f(false, pendantCustomEntity5);
                            return;
                        case 617:
                            break;
                        case 618:
                            if (this.j == null || (pendantCustomEntity6 = this.t) == null) {
                                return;
                            }
                            pendantCustomEntity6.setVoiceNum(pendantCustomEntity6.getVoiceNum().intValue() + 10);
                            if (this.t.getVoiceNum().intValue() >= 100) {
                                this.t.setVoiceNum(100);
                            }
                            PendantCustomEntity i3 = glide.r_.a.n.g.n.c().i(this.t.getId().longValue());
                            if (i3 != null) {
                                i3.setVoiceNum(this.t.getVoiceNum());
                                glide.r_.a.n.g.n.c().l(i3);
                            }
                            this.j.h(this.t);
                            glide.r_.a.j.a aVar = this.H;
                            if (aVar != null) {
                                aVar.f(this.t.getVoiceNum().intValue());
                                return;
                            }
                            return;
                        case 619:
                            if (this.j == null || (pendantCustomEntity7 = this.t) == null) {
                                return;
                            }
                            pendantCustomEntity7.setVoiceNum(pendantCustomEntity7.getVoiceNum().intValue() - 10);
                            if (this.t.getVoiceNum().intValue() <= 0) {
                                this.t.setVoiceNum(0);
                            }
                            this.j.h(this.t);
                            glide.r_.a.j.a aVar2 = this.H;
                            if (aVar2 != null) {
                                aVar2.f(this.t.getVoiceNum().intValue());
                                return;
                            }
                            return;
                        case 620:
                            if (this.j == null || (pendantCustomEntity8 = this.t) == null) {
                                return;
                            }
                            pendantCustomEntity8.setIsOpenVoice(!pendantCustomEntity8.getIsOpenVoice());
                            this.j.h(this.t);
                            return;
                        case 621:
                            if (this.j == null || (pendantCustomEntity9 = this.t) == null) {
                                return;
                            }
                            pendantCustomEntity9.setPlay(!pendantCustomEntity9.isPlay());
                            this.j.a(this.t);
                            return;
                        case 622:
                            glide.r_.a.f.c cVar4 = this.j;
                            if (cVar4 == null || (pendantCustomEntity10 = this.t) == null) {
                                return;
                            }
                            cVar4.c(pendantCustomEntity10);
                            if (TextUtils.equals("T1", this.t.getTier())) {
                                return;
                            }
                            int l2 = glide.r_.a.n.d.l(this.t.getTier());
                            if (l2 != -1) {
                                TemplateEntity B = glide.r_.a.n.g.s.i().B(this.M.getId());
                                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new n(this).getType());
                                BgBean bgBean = (BgBean) list.get(this.N);
                                bgBean.setPendantTierShowHideInfo(glide.r_.a.n.d.r(bgBean.getPendantTierShowHideInfo(), this.t.getTier(), l2 == 1));
                                glide.r_.a.n.d.t(this.t.getTier(), -1);
                                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                                glide.r_.a.n.g.s.i().H(B);
                                this.M = B;
                                this.z = bgBean;
                                j0 j0Var = this.v;
                                if (j0Var != null) {
                                    j0Var.h(B);
                                }
                            }
                            if (!TextUtils.isEmpty(glide.r_.a.n.d.c)) {
                                TemplateEntity B2 = glide.r_.a.n.g.s.i().B(this.M.getId());
                                List list2 = (List) glide.w_.a.m.f.c().fromJson(B2.getBgBeanJson(), new o(this).getType());
                                BgBean bgBean2 = (BgBean) list2.get(this.N);
                                if (!TextUtils.equals(bgBean2.getTierRelationActual(), glide.r_.a.n.d.c)) {
                                    bgBean2.setTierRelation(glide.r_.a.n.d.c);
                                    B2.setBgBeanJson(glide.w_.a.m.f.a(list2));
                                    glide.r_.a.n.g.s.i().H(B2);
                                    this.M = B2;
                                    this.z = bgBean2;
                                    j0 j0Var2 = this.v;
                                    if (j0Var2 != null) {
                                        j0Var2.h(B2);
                                    }
                                    glide.w_.a.m.a.b("aaae", "挂件层级有变化，修改层级数据结束");
                                }
                            }
                            if (this.T == this.t.getVoiceNum().intValue() && this.U == this.t.getIsOpenVoice()) {
                                return;
                            }
                            PendantCustomEntity i4 = glide.r_.a.n.g.n.c().i(this.t.getId().longValue());
                            if (i4 != null) {
                                i4.setVoiceNum(this.t.getVoiceNum());
                                i4.setIsOpenVoice(this.t.getIsOpenVoice());
                                glide.r_.a.n.g.n.c().l(i4);
                            }
                            TemplateEntity B3 = glide.r_.a.n.g.s.i().B(this.M.getId());
                            List list3 = (List) glide.w_.a.m.f.c().fromJson(B3.getBgBeanJson(), new p(this).getType());
                            for (BgBean.RelevancePendantBean relevancePendantBean : ((BgBean) list3.get(this.N)).getRelevancePendantBeanList()) {
                                if (relevancePendantBean.getId() == this.t.getId().longValue()) {
                                    relevancePendantBean.setVoiceNum(this.t.getVoiceNum());
                                    relevancePendantBean.setOpenVoice(this.t.getIsOpenVoice());
                                    B3.setBgBeanJson(glide.w_.a.m.f.a(list3));
                                    glide.r_.a.n.g.s.i().H(B3);
                                    this.M = B3;
                                    V0(B3, this.N);
                                    j0 j0Var3 = this.v;
                                    if (j0Var3 != null) {
                                        j0Var3.h(this.M);
                                    }
                                    glide.w_.a.m.a.b("aaae", "挂件声音大小变化:刷新场景组");
                                    return;
                                }
                            }
                            return;
                        case 623:
                            if (this.j == null || (pendantCustomEntity11 = this.t) == null || pendantCustomEntity11.getIsFullScreen()) {
                                return;
                            }
                            t0(this.t.getId().longValue());
                            return;
                        default:
                            if (this.j == null || (pendantCustomEntity12 = this.t) == null || pendantCustomEntity12.getIsFullScreen()) {
                                return;
                            }
                            this.j.g(this.t, a2);
                            return;
                    }
                }
                c1();
                return;
            }
            BgBean bgBean3 = this.z;
            if (bgBean3 != null && bgBean3.isProtect()) {
                d1(glide.r_.a.p.z.d(this.z));
                return;
            }
            glide.r_.a.f.c cVar5 = this.j;
            if (cVar5 != null) {
                cVar5.b();
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_pendant_custom;
    }

    public synchronized void d1(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null) {
            s2.G(str);
        }
    }

    public void e1(boolean z2) {
        this.F = z2;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void eventString(glide.r_.a.d.p pVar) {
        if (TextUtils.equals(pVar.a(), "pendant_classify_refresh")) {
            B0(false);
            PendantClassificationAdapter2 pendantClassificationAdapter2 = this.B;
            if (pendantClassificationAdapter2 != null) {
                pendantClassificationAdapter2.c(this.E);
                this.B.notifyDataSetChanged();
            }
            if (this.E == 0) {
                C0();
            } else {
                C0();
                f1();
            }
        }
    }

    public void f1() {
        boolean z2;
        if (this.E == 0) {
            this.i.clear();
            this.i.add(this.n);
            this.i.addAll(this.G);
            F0();
            return;
        }
        this.i.clear();
        this.i.add(this.n);
        PendantClassifyEntity d2 = glide.r_.a.n.g.m.b().d(this.D, 0);
        if (d2 != null && !TextUtils.isEmpty(d2.getPendantClassifyListIdsJson())) {
            Gson c2 = glide.w_.a.m.f.c();
            List list = (List) c2.fromJson(d2.getPendantClassifyListIdsJson(), new i0(this).getType());
            boolean z3 = false;
            for (Long l2 : new ArrayList(list)) {
                if (l2 == null) {
                    list.remove(l2);
                    z3 = true;
                }
                Iterator<PendantCustomEntity> it = this.G.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    PendantCustomEntity next = it.next();
                    if (l2 != null && next.getId() != null && l2.equals(next.getId())) {
                        this.i.add(next);
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    list.remove(l2);
                    z3 = true;
                }
            }
            if (z3) {
                d2.setPendantClassifyListIdsJson(c2.toJson(list));
                glide.r_.a.n.g.m.b().i(d2);
            }
        }
        F0();
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    public void g1(boolean z2) {
        this.L = z2;
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        glide.w_.a.m.a.a("pendantCustomFragment_initView:");
        C0();
        D0();
        T0();
        if (this.u == 1) {
            this.llRecentUse.setVisibility(8);
        }
        this.llRecentUse.setVisibility(8);
        this.rvPendantClassify.setLayoutManager(new LinearLayoutManager(getContext()));
        B0(true);
        PendantClassificationAdapter2 pendantClassificationAdapter2 = new PendantClassificationAdapter2(this.C);
        this.B = pendantClassificationAdapter2;
        pendantClassificationAdapter2.c(0);
        this.E = 0;
        this.B.setOnItemClickListener(new k());
        this.rvPendantClassify.setAdapter(this.B);
        PendantRecentAdapter pendantRecentAdapter = new PendantRecentAdapter(this.l);
        this.m = pendantRecentAdapter;
        pendantRecentAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.tv_edit_delete});
        this.m.setOnItemChildClickListener(new t());
        this.rvRecentPendant.setLayoutManager(new LinearLayoutManager(e(), 0, false));
        this.rvRecentPendant.setAdapter(this.m);
        PendantCustomAdapter pendantCustomAdapter = new PendantCustomAdapter(this.i);
        this.h = pendantCustomAdapter;
        pendantCustomAdapter.d(this.u);
        this.h.addChildClickViewIds(new int[]{R.id.card_content, R.id.iv_edit_name, R.id.iv_edit_delete, R.id.tv_setting, R.id.tv_yet_add});
        this.h.setOnItemChildClickListener(new u());
        this.rvAllPendant.setLayoutManager(new GridLayoutManager(e(), 4));
        this.rvAllPendant.setAdapter(this.h);
        w0();
        this.q = new d0();
        h0();
        ((LinearLayout.LayoutParams) this.llRvData.getLayoutParams()).bottomMargin = 0;
    }

    public final void h0() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setHint("暂无数据，请先添加挂件~");
            noDataView.setMarginTop(50);
            this.h.setEmptyView(noDataView);
        }
    }

    public void h1(PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity == null) {
            return;
        }
        if (this.x != null) {
            boolean z2 = false;
            ArrayList arrayList = new ArrayList(this.x.getOverLayerList());
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String T = ((m1) it.next()).T();
                    if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (pendantCustomEntity.isSel() != z2) {
                Z0();
                pendantCustomEntity.setSel(z2);
            }
        }
        if (!pendantCustomEntity.isSel()) {
            s0(pendantCustomEntity);
            return;
        }
        glide.r_.a.f.c cVar = this.j;
        if (cVar != null) {
            cVar.e(pendantCustomEntity);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    public void i0(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
        glide.r_.a.f.c cVar;
        boolean z2;
        boolean z3;
        PendantCustomEntity a1;
        glide.w_.a.m.a.b("aaxx", "addOrReplacePendant");
        if (pendantCustomEntity != null && (a1 = a1(pendantCustomEntity)) != null) {
            a1.setTier(pendantCustomEntity.getTier());
            a1.setRelevance(pendantCustomEntity.isRelevance());
            pendantCustomEntity = a1;
        }
        if (this.x != null) {
            ArrayList arrayList = new ArrayList(this.x.getOverLayerList());
            boolean z4 = false;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                z2 = false;
                z3 = false;
                while (it.hasNext()) {
                    String T = ((m1) it.next()).T();
                    if (!TextUtils.isEmpty(T)) {
                        long parseLong = Long.parseLong(T);
                        if (pendantCustomEntity != null && parseLong == pendantCustomEntity.getId().longValue()) {
                            z2 = true;
                        }
                        if (pendantCustomEntity2 != null && parseLong == pendantCustomEntity2.getId().longValue()) {
                            z3 = true;
                        }
                    }
                }
            } else {
                z2 = false;
                z3 = false;
            }
            if (pendantCustomEntity != null && pendantCustomEntity.isSel() != z2) {
                Z0();
                pendantCustomEntity.setSel(z2);
                z4 = true;
            }
            if (pendantCustomEntity2 != null && pendantCustomEntity2.isSel() != z3) {
                if (!z4) {
                    Z0();
                }
                pendantCustomEntity2.setSel(z3);
            }
        }
        if (pendantCustomEntity != null && pendantCustomEntity.isSel() && (cVar = this.j) != null) {
            cVar.e(pendantCustomEntity);
        }
        this.Q = pendantCustomEntity2;
        if (pendantCustomEntity != null && pendantCustomEntity.isSel()) {
            q.a.a.c.c().l(new glide.r_.a.d.g(1));
        } else if (pendantCustomEntity == null) {
            q.a.a.c.c().l(new glide.r_.a.d.g(1));
        } else {
            pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
            c().postDelayed(new a(pendantCustomEntity, pendantCustomEntity2), 0L);
        }
    }

    public void i1(j0 j0Var) {
        this.v = j0Var;
    }

    public final void j0() {
        if (this.E == 0) {
            X0();
        } else {
            PendantClassifyEntity d2 = glide.r_.a.n.g.m.b().d(this.D, 0);
            if (d2 != null) {
                Gson c2 = glide.w_.a.m.f.c();
                ArrayList arrayList = new ArrayList();
                for (PendantCustomEntity pendantCustomEntity : this.i) {
                    if (pendantCustomEntity.getId() != null && !TextUtils.isEmpty(pendantCustomEntity.getPendantBgPath())) {
                        arrayList.add(pendantCustomEntity.getId());
                    }
                }
                d2.setPendantClassifyListIdsJson(c2.toJson(arrayList));
                glide.r_.a.n.g.m.b().i(d2);
            }
            F0();
        }
        c1();
    }

    public synchronized void j1(TemplateEntity templateEntity, int i2) {
        Gson c2 = glide.w_.a.m.f.c();
        List list = (List) c2.fromJson(templateEntity.getBgBeanJson(), new v(this).getType());
        BgBean bgBean = (BgBean) list.get(i2);
        this.M = templateEntity;
        this.N = i2;
        this.z = bgBean;
        this.A.clear();
        List list2 = (List) c2.fromJson(c2.toJson(this.z.getRelevancePendantBeanList()), new w(this).getType());
        this.A.addAll(list2);
        glide.r_.a.n.c.r(list2);
        TemplateEntity templateEntity2 = this.M;
        if (templateEntity2 == null || !templateEntity2.getFinalIsYanBo()) {
            if (this.V) {
                C0();
                D0();
                this.V = false;
            }
        } else if (this.A.size() > 0) {
            boolean p0 = p0();
            this.V = true;
            if (p0) {
                bgBean.setRelevancePendantBeanList(this.A);
                TemplateEntity B = glide.r_.a.n.g.s.i().B(templateEntity.getId());
                B.setBgBeanJson(glide.w_.a.m.f.c().toJson(list));
                glide.r_.a.n.g.s.i().H(B);
                this.M = B;
                this.z = bgBean;
                c().post(new x());
            }
        } else {
            c().post(new y());
        }
        if (!this.w) {
            c1();
            this.w = true;
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.u = bundle.getInt("showType");
    }

    public final void k0(int i2, PendantCustomEntity pendantCustomEntity) {
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        if (i2 == 0) {
            glide.r_.a.n.b.a = this.D;
            glide.r_.a.n.b.b = this.E;
            AddPendantActivity.e0(e());
            return;
        }
        boolean z5 = this.I;
        if (z5) {
            if (!z5) {
                h1(pendantCustomEntity);
                return;
            }
            pendantCustomEntity.setTier(this.J);
            if (this.u == 1) {
                m1(pendantCustomEntity);
                return;
            } else if (pendantCustomEntity.isSel()) {
                glide.w_.a.m.b.f("该挂件已经选中");
                return;
            } else {
                q.a.a.c.c().l(new glide.r_.a.d.e(pendantCustomEntity, this.K));
                return;
            }
        }
        BgBean bgBean = this.z;
        if (bgBean == null) {
            return;
        }
        List<String> d2 = glide.r_.a.p.d0.d(bgBean.getTierRelation());
        int indexOf = d2.indexOf("P");
        d2.remove("D");
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = this.z.getRelevancePendantBeanList();
        int i3 = indexOf + 1;
        String str2 = "";
        String str3 = "";
        String str4 = str3;
        while (true) {
            if (i3 >= d2.size()) {
                str = "";
                break;
            }
            str = d2.get(i3);
            if (glide.r_.a.n.d.j(str) == null) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = str;
                }
                Iterator<BgBean.RelevancePendantBean> it = relevancePendantBeanList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(it.next().getTier(), str)) {
                            z4 = true;
                            break;
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                }
                if (!z4) {
                    break;
                }
            }
            i3++;
            str4 = str;
        }
        if (TextUtils.isEmpty(str)) {
            String tierRelation = this.z.getTierRelation();
            List<String> d3 = glide.r_.a.p.d0.d(tierRelation);
            ArrayList arrayList = new ArrayList();
            for (char c2 : "ABCUVW".toCharArray()) {
                arrayList.add(String.valueOf(c2));
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z3 = false;
                    z2 = false;
                    break;
                }
                String str5 = (String) it2.next();
                if (!d3.contains(str5)) {
                    if (glide.w_.a.b.b.s()) {
                        String str6 = tierRelation + str5;
                        this.z.setTierRelation(str6);
                        glide.r_.a.n.d.c = str6;
                        glide.r_.a.p.d0.a = str6;
                        if (glide.r_.a.n.d.g) {
                            glide.r_.a.n.d.b = str6;
                        }
                        glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
                        kVar.e(str6);
                        kVar.f(4);
                        q.a.a.c.c().l(kVar);
                        str = str5;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = true;
                }
            }
            if (z3 || TextUtils.isEmpty(str3)) {
                str3 = str;
            }
        } else {
            str3 = str;
            z2 = false;
        }
        if (TextUtils.isEmpty(str3) && z2 && !glide.w_.a.b.b.s()) {
            glide.r_.a.g.e.d(glide.r_.a.g.e.e0);
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            TipPop tipPop = new TipPop(e());
            tipPop.l0("如需继续添加挂件，请前往“场景编辑”选定图层添加");
            tipPop.i0("前往");
            tipPop.p0(new g(this, str4));
            tipPop.a0();
            return;
        }
        boolean z6 = glide.w_.a.b.b.x() || glide.w_.a.b.b.f416f || (glide.w_.a.b.b.p() && "ABC".contains(str3));
        if (glide.w_.a.b.b.o()) {
            List<String> d4 = glide.r_.a.p.d0.d(this.z.getTierRelation());
            int i4 = 0;
            boolean z7 = false;
            while (i4 < d4.size()) {
                String str7 = d4.get(i4);
                if (TextUtils.equals(str7, "B")) {
                    z7 = true;
                }
                if (TextUtils.equals("P", str7)) {
                    str2 = i4 == d4.size() - 1 ? d4.get(d4.size() - 2) : d4.get(i4 + 1);
                }
                i4++;
            }
            if (!z7 ? TextUtils.equals(str3, str2) : TextUtils.equals(str3, "B")) {
                z6 = true;
            }
        }
        if (!z6) {
            glide.r_.a.g.e.f(glide.r_.a.g.e.k);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it3 = this.z.getRelevancePendantBeanList().iterator();
        while (it3.hasNext()) {
            BgBean.RelevancePendantBean next = it3.next();
            Iterator<BgBean.RelevancePendantBean> it4 = it3;
            if (TextUtils.equals("A", next.getTier())) {
                arrayList2.add(next);
            }
            if (TextUtils.equals("B", next.getTier())) {
                arrayList3.add(next);
            }
            if (TextUtils.equals("C", next.getTier())) {
                arrayList4.add(next);
            }
            if (TextUtils.equals("U", next.getTier())) {
                arrayList5.add(next);
            }
            if (TextUtils.equals("V", next.getTier())) {
                arrayList6.add(next);
            }
            if (TextUtils.equals("W", next.getTier())) {
                arrayList7.add(next);
            }
            it3 = it4;
        }
        int i5 = (!glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "A") || arrayList2.size() <= 0) ? 0 : 1;
        if (glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "B") && arrayList3.size() > 0) {
            i5++;
        }
        if (glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "C") && arrayList4.size() > 0) {
            i5++;
        }
        if (glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "U") && arrayList5.size() > 0) {
            i5++;
        }
        if (glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "V") && arrayList6.size() > 0) {
            i5++;
        }
        if (glide.r_.a.n.d.k(this.z.getPendantTierShowHideInfo(), "W") && arrayList7.size() > 0) {
            i5++;
        }
        int i6 = i5;
        pendantCustomEntity.setTier(str3);
        if (i6 < 3) {
            r0(pendantCustomEntity);
            return;
        }
        TipPop tipPop2 = new TipPop(getContext());
        tipPop2.l0("一个场景内设置的默认展示 视频挂件超过3个，可能导致切换到该场景时，挂件展示出现延迟，您是否继续设置 更多默认展示挂件? ");
        tipPop2.i0("继续设置");
        tipPop2.p0(new f(pendantCustomEntity));
        tipPop2.a0();
    }

    public void k1(glide.r_.a.f.c cVar) {
        this.j = cVar;
    }

    public final void l0(PendantCustomEntity pendantCustomEntity) {
        TipPop tipPop = new TipPop(e());
        tipPop.l0("挂件删除后将不能恢复，是否需要删除？");
        tipPop.p0(new j(pendantCustomEntity));
        tipPop.a0();
    }

    public void l1(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.x = lSOSegmentLiveTest;
    }

    public final void m0(PendantCustomEntity pendantCustomEntity) {
        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(e());
        inputMarqueeDialog.h(new i(inputMarqueeDialog, pendantCustomEntity));
        inputMarqueeDialog.show();
        inputMarqueeDialog.s("改名字");
        inputMarqueeDialog.m(pendantCustomEntity.getPendantName());
        inputMarqueeDialog.k("请输入挂件名称");
        inputMarqueeDialog.j();
        inputMarqueeDialog.p(this.g, this.i.size() - 1);
    }

    public final void m1(PendantCustomEntity pendantCustomEntity) {
        pendantCustomEntity.setRelevance(true);
        if (glide.r_.a.n.d.d) {
            v0 v0Var = new v0();
            v0Var.e(2);
            v0Var.f(pendantCustomEntity);
            q.a.a.c.c().l(v0Var);
            return;
        }
        glide.r_.a.d.j0 j0Var = new glide.r_.a.d.j0(1, this.J);
        j0Var.d(pendantCustomEntity);
        q.a.a.c.c().l(j0Var);
        q.a.a.c.c().l(new glide.r_.a.d.e(pendantCustomEntity, this.K));
    }

    public void n0(PendantCustomEntity pendantCustomEntity) {
        if (this.m == null || this.h == null) {
            return;
        }
        int indexOf = this.l.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            this.l.get(indexOf).setPendantName(pendantCustomEntity.getPendantName());
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            this.i.get(indexOf2).setPendantName(pendantCustomEntity.getPendantName());
        }
        int indexOf3 = this.G.indexOf(pendantCustomEntity);
        if (indexOf3 != -1) {
            this.G.get(indexOf3).setPendantName(pendantCustomEntity.getPendantName());
        }
        this.m.notifyDataSetChanged();
        F0();
    }

    public final PendantCustomEntity o0(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
        if (pendantCustomEntity == null) {
            return null;
        }
        pendantCustomEntity.setPlayType(pendantCustomEntity2.getPlayType());
        pendantCustomEntity.setIsAutoPlay(pendantCustomEntity2.getIsAutoPlay());
        pendantCustomEntity.setIsOpenVoice(pendantCustomEntity2.getIsOpenVoice());
        pendantCustomEntity.setKtColorType(pendantCustomEntity2.getKtColorType());
        pendantCustomEntity.setStrength(pendantCustomEntity2.getStrength());
        pendantCustomEntity.setChromaticAberration(pendantCustomEntity2.getChromaticAberration());
        pendantCustomEntity.setVoiceNum(pendantCustomEntity2.getVoiceNum());
        pendantCustomEntity.setTransitionsTime(pendantCustomEntity2.getTransitionsTime());
        pendantCustomEntity.setTransitionsSel(pendantCustomEntity2.getTransitionsSel());
        pendantCustomEntity.setCenterPositionX(pendantCustomEntity2.getCenterPositionX());
        pendantCustomEntity.setCenterPositionY(pendantCustomEntity2.getCenterPositionY());
        pendantCustomEntity.setPendantWidth(pendantCustomEntity2.getPendantWidth());
        pendantCustomEntity.setPendantHeight(pendantCustomEntity2.getPendantHeight());
        pendantCustomEntity.setPendantRotation(pendantCustomEntity2.getPendantRotation());
        return pendantCustomEntity;
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        if (this.u == 0) {
            this.i.clear();
            this.l.clear();
            c1();
        }
        if (this.u == 1 && this.y) {
            s0 s0Var = new s0();
            s0Var.b(true);
            q.a.a.c.c().l(s0Var);
        }
        super.onDestroy();
        c().removeCallbacks(this.q);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.R) {
            if (this.S.a() == 1) {
                if (this.E == 0) {
                    glide.w_.a.m.a.b("aaae", "回到挂件界面，开始加载新数据:");
                    C0();
                } else {
                    C0();
                    f1();
                }
            }
            PendantCustomEntity b2 = this.S.b();
            if (b2 == null || this.u != 1) {
                return;
            }
            c().postDelayed(new m(b2), 600L);
        }
    }

    public boolean p0() {
        TemplateEntity templateEntity = this.M;
        if ((templateEntity != null && !templateEntity.getFinalIsYanBo()) || this.m == null || this.h == null) {
            return false;
        }
        Iterator<PendantCustomEntity> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().setRelevance(false);
        }
        Iterator<PendantCustomEntity> it2 = this.i.iterator();
        while (it2.hasNext()) {
            it2.next().setRelevance(false);
        }
        boolean z2 = false;
        for (PendantCustomEntity pendantCustomEntity : this.G) {
            pendantCustomEntity.setRelevance(false);
            Iterator<BgBean.RelevancePendantBean> it3 = this.A.iterator();
            while (true) {
                if (it3.hasNext()) {
                    BgBean.RelevancePendantBean next = it3.next();
                    if (pendantCustomEntity.getId() != null && next.getId() == pendantCustomEntity.getId().longValue()) {
                        pendantCustomEntity.setRelevance(true);
                        pendantCustomEntity.setPlay(next.isAutoPlay());
                        pendantCustomEntity.setTier(next.getTier());
                        pendantCustomEntity.setPlayType(next.getPlayType());
                        pendantCustomEntity.setIsAutoPlay(next.isAutoPlay());
                        pendantCustomEntity.setIsOpenVoice(next.isOpenVoice());
                        pendantCustomEntity.setIsSetBottom(next.isSetBottom());
                        pendantCustomEntity.setCenterPositionX(next.getCenterPositionX());
                        pendantCustomEntity.setCenterPositionY(next.getCenterPositionY());
                        pendantCustomEntity.setPendantWidth(next.getPendantWidth());
                        pendantCustomEntity.setPendantHeight(next.getPendantHeight());
                        pendantCustomEntity.setPendantRotation(next.getPendantRotation());
                        pendantCustomEntity.setVoiceNum(next.getVoiceNum());
                        pendantCustomEntity.setKtColorType(next.getKtColorType());
                        pendantCustomEntity.setStrength(next.getStrength());
                        pendantCustomEntity.setChromaticAberration(next.getChromaticAberration());
                        pendantCustomEntity.setTransitionsSel(next.getTransitionsSel());
                        pendantCustomEntity.setTransitionsTime(next.getTransitionsTime());
                        pendantCustomEntity.setIsPickGreen(next.isPickGreen());
                        pendantCustomEntity.setMaxYz(next.getMaxYz());
                        pendantCustomEntity.setAlpha(next.getAlpha());
                        pendantCustomEntity.setDelayShowTime(next.getDelayShowTime());
                        if (TextUtils.isEmpty(next.getThumbnailUrl()) && !TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
                            next.setThumbnailUrl(pendantCustomEntity.getThumbnailUrl());
                            z2 = true;
                        }
                        if (next.getId() == 0) {
                            next.setId(pendantCustomEntity.getId().longValue());
                            z2 = true;
                        }
                        if (!TextUtils.equals(next.getPendantName(), pendantCustomEntity.getPendantName())) {
                            next.setPendantName(pendantCustomEntity.getPendantName());
                            z2 = true;
                        }
                        int indexOf = this.l.indexOf(pendantCustomEntity);
                        if (indexOf != -1) {
                            this.l.remove(indexOf);
                            this.l.add(indexOf, pendantCustomEntity);
                        }
                        int indexOf2 = this.i.indexOf(pendantCustomEntity);
                        if (indexOf2 != -1) {
                            this.i.remove(indexOf2);
                            this.i.add(indexOf2, pendantCustomEntity);
                        }
                    }
                }
            }
        }
        for (PendantCustomEntity pendantCustomEntity2 : this.O) {
            for (PendantCustomEntity pendantCustomEntity3 : this.G) {
                if (pendantCustomEntity2.getId() != null && pendantCustomEntity3.getId() != null && pendantCustomEntity2.getId().equals(pendantCustomEntity3.getId())) {
                    pendantCustomEntity3.setTier(pendantCustomEntity2.getTier());
                    pendantCustomEntity3.setCenterPositionX(pendantCustomEntity2.getCenterPositionX());
                    pendantCustomEntity3.setCenterPositionY(pendantCustomEntity2.getCenterPositionY());
                    pendantCustomEntity3.setPendantWidth(pendantCustomEntity2.getPendantWidth());
                    pendantCustomEntity3.setPendantHeight(pendantCustomEntity2.getPendantHeight());
                    pendantCustomEntity3.setPendantRotation(pendantCustomEntity2.getPendantRotation());
                    pendantCustomEntity3.setVoiceNum(pendantCustomEntity2.getVoiceNum());
                    pendantCustomEntity3.setKtColorType(pendantCustomEntity2.getKtColorType());
                    pendantCustomEntity3.setStrength(pendantCustomEntity2.getStrength());
                    pendantCustomEntity3.setChromaticAberration(pendantCustomEntity2.getChromaticAberration());
                    pendantCustomEntity3.setTransitionsSel(pendantCustomEntity2.getTransitionsSel());
                    pendantCustomEntity3.setTransitionsTime(pendantCustomEntity2.getTransitionsTime());
                    int indexOf3 = this.l.indexOf(pendantCustomEntity3);
                    if (indexOf3 != -1) {
                        this.l.remove(indexOf3);
                        this.l.add(indexOf3, pendantCustomEntity3);
                    }
                    int indexOf4 = this.i.indexOf(pendantCustomEntity3);
                    if (indexOf4 != -1) {
                        this.i.remove(indexOf4);
                        this.i.add(indexOf4, pendantCustomEntity3);
                    }
                }
            }
        }
        this.m.notifyDataSetChanged();
        F0();
        return z2;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void pendantRefreshEvent(glide.r_.a.d.b0 b0Var) {
        PendantCustomEntity a2;
        int indexOf;
        if (b0Var.b() == 1) {
            C0();
            if (this.E != 0) {
                this.E = 0;
                this.B.c(0);
                this.B.notifyDataSetChanged();
            }
            F0();
            c1();
            PendantCustomEntity a3 = b0Var.a();
            if (a3 == null || x0()) {
                return;
            }
            int indexOf2 = this.G.indexOf(a3);
            if (indexOf2 != -1) {
                a3 = this.G.get(indexOf2);
            }
            if (!this.I) {
                if (this.L) {
                    return;
                }
                h1(a3);
                return;
            } else {
                a3.setTier(this.J);
                if (this.u == 1) {
                    m1(a3);
                    return;
                } else {
                    q.a.a.c.c().l(new glide.r_.a.d.e(a3, this.K));
                    return;
                }
            }
        }
        if (b0Var.b() == 6) {
            PendantCustomEntity a4 = b0Var.a();
            if (a4 == null || x0()) {
                return;
            }
            int indexOf3 = this.G.indexOf(a4);
            if (indexOf3 != -1) {
                a4 = this.G.get(indexOf3);
            }
            if (!this.I) {
                if (this.L) {
                    return;
                }
                h1(a4);
                return;
            } else {
                a4.setTier(this.J);
                if (this.u == 1) {
                    m1(a4);
                    return;
                } else {
                    q.a.a.c.c().l(new glide.r_.a.d.e(a4, this.K));
                    return;
                }
            }
        }
        if (b0Var.b() != 3) {
            if (b0Var.b() == 4) {
                PendantCustomEntity a5 = b0Var.a();
                if (a5 == null || this.t == null || !a5.getId().equals(this.t.getId())) {
                    return;
                }
                this.t.setPlay(a5.isPlay());
                return;
            }
            if (b0Var.b() != 5 || (a2 = b0Var.a()) == null || this.t == null || !a2.getId().equals(this.t.getId())) {
                return;
            }
            this.t.setIsOpenVoice(a2.getIsOpenVoice());
            return;
        }
        PendantCustomEntity a6 = b0Var.a();
        if (a6 == null || (indexOf = this.G.indexOf(a6)) == -1) {
            return;
        }
        int strength = a6.getStrength();
        int chromaticAberration = a6.getChromaticAberration();
        PendantCustomEntity pendantCustomEntity = this.G.get(indexOf);
        pendantCustomEntity.setPlayType(a6.getPlayType());
        pendantCustomEntity.setIsAutoPlay(a6.getIsAutoPlay());
        pendantCustomEntity.setIsOpenVoice(a6.getIsOpenVoice());
        pendantCustomEntity.setKtColorType(a6.getKtColorType());
        pendantCustomEntity.setStrength(strength);
        pendantCustomEntity.setChromaticAberration(chromaticAberration);
        int indexOf4 = this.i.indexOf(pendantCustomEntity);
        if (indexOf4 != -1) {
            this.i.remove(pendantCustomEntity);
            this.i.add(indexOf4, pendantCustomEntity);
        }
        int indexOf5 = this.l.indexOf(pendantCustomEntity);
        if (indexOf5 != -1) {
            this.l.remove(pendantCustomEntity);
            this.l.add(indexOf5, pendantCustomEntity);
        }
    }

    public final void q0(PendantCustomEntity pendantCustomEntity) {
        Iterator<PendantClassifyEntity> it = glide.r_.a.n.g.m.b().g(0).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PendantClassifyEntity next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getPendantClassifyListIdsJson())) {
                Gson c2 = glide.w_.a.m.f.c();
                List list = (List) c2.fromJson(next.getPendantClassifyListIdsJson(), new l(this).getType());
                if (list.contains(pendantCustomEntity.getId())) {
                    list.remove(pendantCustomEntity.getId());
                    next.setPendantClassifyListIdsJson(c2.toJson(list));
                    glide.r_.a.n.g.m.b().i(next);
                    break;
                }
            }
        }
        b1('v' + glide.w_.a.m.f.a(glide.r_.a.n.g.m.b().g(0)));
    }

    public final void r0(PendantCustomEntity pendantCustomEntity) {
        glide.r_.a.n.g.s.i().b(this.M, this.N, this.z.getTierRelation(), pendantCustomEntity, new h(pendantCustomEntity), true);
    }

    public final void s0(PendantCustomEntity pendantCustomEntity) {
        glide.r_.a.f.c cVar;
        TemplateEntity templateEntity = this.M;
        if (templateEntity == null || !templateEntity.getFinalIsYanBo()) {
            PendantSetTierPop pendantSetTierPop = new PendantSetTierPop(e());
            pendantSetTierPop.h0(pendantCustomEntity, this.z);
            pendantSetTierPop.g0(new d(pendantCustomEntity));
            pendantSetTierPop.a0();
            return;
        }
        if (!pendantCustomEntity.isRelevance()) {
            List<String> d2 = glide.r_.a.p.d0.d(this.z.getTierRelation());
            d2.remove("P");
            String str = d2.size() > 0 ? d2.get(d2.size() - 1) : "";
            if (!glide.w_.a.b.b.y() && !glide.w_.a.b.b.f416f) {
                str = "B";
            }
            if (!glide.w_.a.b.b.y() && !glide.w_.a.b.b.f416f) {
                glide.r_.a.g.e.n("多层体验");
                return;
            }
            int indexOf = this.G.indexOf(pendantCustomEntity);
            if (indexOf != -1) {
                this.G.get(indexOf).setTier(str);
                this.G.get(indexOf).setRelevance(true);
            }
            pendantCustomEntity.setTier(str);
            F0();
            glide.r_.a.n.g.s.i().a(this.M, this.N, pendantCustomEntity, new c(pendantCustomEntity));
            return;
        }
        pendantCustomEntity.getTier();
        if (!glide.w_.a.b.b.y() && !glide.w_.a.b.b.f416f) {
            glide.r_.a.g.e.n("多层体验");
            return;
        }
        PendantCustomEntity pendantCustomEntity2 = null;
        Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PendantCustomEntity next = it.next();
            if (TextUtils.equals(next.getTier(), pendantCustomEntity.getTier())) {
                pendantCustomEntity2 = next;
                break;
            }
        }
        long j2 = 0;
        if (pendantCustomEntity2 != null && (cVar = this.j) != null) {
            cVar.e(pendantCustomEntity2);
            j2 = 380;
        }
        c().postDelayed(new b(pendantCustomEntity), j2);
    }

    public TemplateEntity t0(long j2) {
        BgBean.RelevancePendantBean relevancePendantBean;
        if (j2 >= 500000) {
            u0(j2);
            return null;
        }
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.M.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new r(this).getType());
        int size = list.size();
        int i2 = this.N;
        if (size <= i2) {
            return null;
        }
        BgBean bgBean = (BgBean) list.get(i2);
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        int i3 = 0;
        while (true) {
            if (i3 >= relevancePendantBeanList.size()) {
                break;
            }
            relevancePendantBean = relevancePendantBeanList.get(i3);
            if (j2 != relevancePendantBean.getId()) {
                i3++;
            } else if (this.x != null) {
                for (m1 m1Var : new ArrayList(this.x.getOverLayerList())) {
                    String T = m1Var.T();
                    if (glide.r_.a.p.g0.a(T) && j2 == Long.parseLong(T)) {
                        float I = m1Var.I();
                        float H = m1Var.H();
                        float w2 = this.x.getBackGroundLayer().w() / I;
                        m1Var.k0(glide.w_.a.m.c.y() / 2.0f, glide.r_.a.g.a.b / 2.0f);
                        float f2 = I * w2;
                        float f3 = H * w2;
                        m1Var.D0(f2, f3);
                        m1Var.B0(0.0f);
                        relevancePendantBean.setPendantWidth(f2);
                        relevancePendantBean.setPendantHeight(f3);
                        relevancePendantBean.setCenterPositionX(glide.w_.a.m.c.y() / 2.0f);
                        relevancePendantBean.setCenterPositionY(glide.r_.a.g.a.b / 2.0f);
                        relevancePendantBean.setPendantRotation(0.0f);
                        if (!glide.r_.a.g.a.a && glide.r_.a.g.a.c > 0.0f) {
                            List<Float> b2 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, relevancePendantBean.getCenterPositionX(), relevancePendantBean.getCenterPositionY());
                            relevancePendantBean.setPendantWidth(relevancePendantBean.getPendantWidth() * b2.get(0).floatValue());
                            relevancePendantBean.setPendantHeight(relevancePendantBean.getPendantHeight() * b2.get(0).floatValue());
                            relevancePendantBean.setCenterPositionX(b2.get(1).floatValue());
                            relevancePendantBean.setCenterPositionY(b2.get(2).floatValue());
                        }
                    }
                }
            }
        }
        relevancePendantBean = null;
        if (relevancePendantBean == null) {
            return null;
        }
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        glide.r_.a.n.g.s.i().H(B);
        this.z = bgBean;
        this.M = B;
        Y0(B, this.N);
        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(relevancePendantBean), PendantCustomEntity.class);
        pendantCustomEntity.setRelevance(true);
        pendantCustomEntity.setPlay(relevancePendantBean.isAutoPlay());
        int indexOf = this.G.indexOf(pendantCustomEntity);
        if (indexOf != -1) {
            o0(this.G.get(indexOf), pendantCustomEntity);
        }
        int indexOf2 = this.i.indexOf(pendantCustomEntity);
        if (indexOf2 != -1) {
            o0(this.i.get(indexOf2), pendantCustomEntity);
            G0(indexOf2);
        }
        j0 j0Var = this.v;
        if (j0Var != null) {
            j0Var.a(this.M);
        }
        return this.M;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        if (s0Var == null || !s0Var.a()) {
            return;
        }
        C0();
    }

    public void u0(long j2) {
        BgBean.RelevancePendantBean relevancePendantBean = null;
        q.a.a.c.c().l(new glide.r_.a.d.h(null, 9));
        Iterator it = ((List) glide.w_.a.m.f.c().fromJson(glide.r_.a.n.g.u.a().c().getPendantListJson(), new q(this).getType())).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) it.next();
            if (relevancePendantBean2.getId() == j2) {
                relevancePendantBean = relevancePendantBean2;
                break;
            }
        }
        if (relevancePendantBean == null || relevancePendantBean.isFullScreen() || this.x == null) {
            return;
        }
        for (m1 m1Var : new ArrayList(this.x.getOverLayerList())) {
            String T = m1Var.T();
            if (glide.r_.a.p.g0.a(T)) {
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

    public final void v0() {
        if (this.m == null || this.h == null) {
            return;
        }
        Iterator<PendantCustomEntity> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().setRelevance(false);
        }
        Iterator<PendantCustomEntity> it2 = this.i.iterator();
        while (it2.hasNext()) {
            it2.next().setRelevance(false);
        }
        Iterator<PendantCustomEntity> it3 = this.G.iterator();
        while (it3.hasNext()) {
            it3.next().setRelevance(false);
        }
        this.m.notifyDataSetChanged();
        F0();
    }

    public final void w0() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new f0())).attachToRecyclerView(this.rvAllPendant);
    }

    public final boolean x0() {
        if (System.currentTimeMillis() - this.k < 500) {
            return true;
        }
        this.k = System.currentTimeMillis();
        return false;
    }

    public final boolean y0(String str) {
        Iterator<PendantCustomEntity> it = this.G.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantName())) {
                return true;
            }
        }
        return false;
    }

    public boolean z0() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
