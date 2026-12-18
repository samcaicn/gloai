package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantClassificationAdapter;
import com.luxin.yichuang.adapter.TemplatePendantAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TieZhiEntity;
import com.luxin.yichuang.ui.act.AddPendantActivity;
import com.luxin.yichuang.ui.act.PendantBatchClassifyActivity;
import com.luxin.yichuang.ui.act.TieZhiLoopActivity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.b0;
import glide.r_.a.d.p;
import glide.r_.a.d.v0;
import glide.r_.a.n.g.m;
import glide.r_.a.n.g.u;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiPop extends BasePopupWindow {

    @BindView(R.id.fl_no_sel_transitions_container)
    public FrameLayout flNoSelTransitionsContainer;
    public glide.r_.a.p.i k;
    public TieZhiEntity l;

    @BindView(R.id.ll_add_tz)
    public LinearLayout llAddTz;

    @BindView(R.id.ll_classify)
    public LinearLayout llClassify;

    @BindView(2131363080)
    public LinearLayout llContent;

    @BindView(R.id.ll_have_tz)
    public LinearLayout llHaveTz;

    @BindView(R.id.ll_no_tz)
    public LinearLayout llNoTz;

    @BindView(R.id.ll_sel_transitions_container)
    public LinearLayout llSelTransitionsContainer;
    public List<BgBean.RelevancePendantBean> m;
    public PendantView n;
    public LSOLayerTouchViewCustom o;
    public final TemplatePendantAdapter p;
    public PendantClassificationAdapter q;
    public List<MaterialHotListBean.MaterialTypesBean> r;

    @BindView(R.id.rv_relevance_pendant)
    public RecyclerView rvRelevancePendant;

    @BindView(R.id.rv_tz_classify)
    public RecyclerView rvTzClassify;
    public String s;
    public int t;

    @BindView(R.id.tv_info)
    public TextView tvInfo;

    @BindView(R.id.tv_set_info)
    public TextView tvSetInfo;
    public int u;
    public int v;
    public long w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public a(TieZhiPop tieZhiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public b(TieZhiPop tieZhiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ BgBean.RelevancePendantBean b;
            public final /* synthetic */ int c;

            public a(InputMarqueeDialog inputMarqueeDialog, BgBean.RelevancePendantBean relevancePendantBean, int i) {
                this.a = inputMarqueeDialog;
                this.b = relevancePendantBean;
                this.c = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("贴纸名不能为空");
                    return;
                }
                boolean z = !a.equals(this.b.getPendantName());
                boolean z2 = this.c != this.a.c();
                if (this.a.b() == 0) {
                    z2 = false;
                }
                if (!z && !z2) {
                    glide.w_.a.m.b.f("贴纸名和贴纸位置都未修改");
                    return;
                }
                if (!z) {
                    if (TieZhiPop.this.t == 0) {
                        TieZhiPop.this.m.remove(this.b);
                        TieZhiPop.this.m.add(this.a.c(), this.b);
                    } else {
                        PendantClassifyEntity d = m.b().d(TieZhiPop.this.s, 1);
                        if (d != null) {
                            List data = TieZhiPop.this.p.getData();
                            data.remove(this.b);
                            data.add(this.a.c(), this.b);
                            Gson c = glide.w_.a.m.f.c();
                            ArrayList arrayList = new ArrayList();
                            Iterator it = data.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Long.valueOf(((BgBean.RelevancePendantBean) it.next()).getId()));
                            }
                            d.setPendantClassifyListIdsJson(c.toJson(arrayList));
                            m.b().i(d);
                        }
                    }
                    TieZhiPop.this.K0(0);
                    TieZhiPop.this.M0();
                    TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                    u.a().d(TieZhiPop.this.l);
                } else {
                    if (TieZhiPop.this.F0(a)) {
                        glide.w_.a.m.b.f("该贴纸名已经存在");
                        return;
                    }
                    this.b.setPendantName(a);
                    if (z2) {
                        if (TieZhiPop.this.t == 0) {
                            TieZhiPop.this.m.remove(this.b);
                            TieZhiPop.this.m.add(this.a.c(), this.b);
                        } else {
                            PendantClassifyEntity d2 = m.b().d(TieZhiPop.this.s, 1);
                            if (d2 != null) {
                                List data2 = TieZhiPop.this.p.getData();
                                data2.remove(this.b);
                                data2.add(this.a.c(), this.b);
                                Gson c2 = glide.w_.a.m.f.c();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = data2.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(Long.valueOf(((BgBean.RelevancePendantBean) it2.next()).getId()));
                                }
                                d2.setPendantClassifyListIdsJson(c2.toJson(arrayList2));
                                m.b().i(d2);
                            }
                        }
                        TieZhiPop.this.K0(0);
                    }
                    TieZhiPop.this.M0();
                    TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                    u.a().d(TieZhiPop.this.l);
                }
                this.a.dismiss();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.w_.a.i.b.a {
            public final /* synthetic */ BgBean.RelevancePendantBean a;

            public b(BgBean.RelevancePendantBean relevancePendantBean) {
                this.a = relevancePendantBean;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TieZhiPop.this.m.remove(this.a);
                TieZhiPop.this.G0();
                TieZhiPop.this.z0(this.a);
                TieZhiPop.this.M0();
                TieZhiPop.this.K0(0);
                TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                u.a().d(TieZhiPop.this.l);
                PendantCustomEntity j = glide.r_.a.n.d.j("T1");
                if (j == null || j.getId().longValue() != this.a.getId()) {
                    return;
                }
                TieZhiPop.this.n.k(null, j);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (TieZhiPop.this.E0()) {
                return;
            }
            BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TieZhiPop.this.p.getItem(i);
            switch (view.getId()) {
                case R.id.fl_content /* 2131362169 */:
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
                    if (pendantCustomEntity == null) {
                        return;
                    }
                    pendantCustomEntity.setTieZhi(true);
                    pendantCustomEntity.setTier("T1");
                    TieZhiPop.this.n.k(pendantCustomEntity, glide.r_.a.n.d.j("T1"));
                    return;
                case R.id.tv_full_screen /* 2131364797 */:
                    if (TieZhiPop.this.n != null) {
                        TieZhiPop.this.n.o(relevancePendantBean);
                        TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                        u.a().d(TieZhiPop.this.l);
                        if (TieZhiPop.this.o != null) {
                            TieZhiPop.this.o.v0("T1");
                            return;
                        }
                        return;
                    }
                    return;
                case R.id.tv_template_pendant_delete /* 2131365465 */:
                    TipPop tipPop = new TipPop(TieZhiPop.this.i());
                    tipPop.l0("是否确定删除当前贴纸？");
                    tipPop.p0(new b(relevancePendantBean));
                    tipPop.a0();
                    return;
                case R.id.tv_template_pendant_edit /* 2131365466 */:
                    InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(TieZhiPop.this.i());
                    inputMarqueeDialog.h(new a(inputMarqueeDialog, relevancePendantBean, i));
                    inputMarqueeDialog.show();
                    inputMarqueeDialog.s("改名字");
                    inputMarqueeDialog.m(relevancePendantBean.getPendantName());
                    inputMarqueeDialog.k("请输入贴纸名称");
                    inputMarqueeDialog.j();
                    inputMarqueeDialog.q("T1", i, TieZhiPop.this.p.getItemCount());
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.d {
        public d() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            TieZhiPop.this.t = i;
            if (TieZhiPop.this.q.b() != i) {
                TieZhiPop.this.q.c(i);
                TieZhiPop.this.q.notifyDataSetChanged();
                TieZhiPop tieZhiPop = TieZhiPop.this;
                tieZhiPop.s = ((MaterialHotListBean.MaterialTypesBean) tieZhiPop.q.getItem(i)).getName();
                TieZhiPop.this.M0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements RecycleItemTouchHelper2.a {
        public e() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            TieZhiPop.this.v = i2;
            TieZhiPop.this.p.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + TieZhiPop.this.u + ",mRvToPosition:" + TieZhiPop.this.v);
            if (TieZhiPop.this.u != TieZhiPop.this.v) {
                BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TieZhiPop.this.p.getItem(TieZhiPop.this.u);
                if (TieZhiPop.this.t == 0) {
                    TieZhiPop.this.m.remove(relevancePendantBean);
                    TieZhiPop.this.m.add(TieZhiPop.this.v, relevancePendantBean);
                } else {
                    PendantClassifyEntity d = m.b().d(TieZhiPop.this.s, 1);
                    if (d != null) {
                        List data = TieZhiPop.this.p.getData();
                        data.remove(relevancePendantBean);
                        data.add(TieZhiPop.this.v, relevancePendantBean);
                        Gson c = glide.w_.a.m.f.c();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = data.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((BgBean.RelevancePendantBean) it.next()).getId()));
                        }
                        d.setPendantClassifyListIdsJson(c.toJson(arrayList));
                        m.b().i(d);
                    }
                }
                TieZhiPop.this.K0(0);
                TieZhiPop.this.M0();
                TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                u.a().d(TieZhiPop.this.l);
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TieZhiPop.this.i(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TieZhiPop.this.u = viewHolder.getAdapterPosition();
                TieZhiPop tieZhiPop = TieZhiPop.this;
                tieZhiPop.v = tieZhiPop.u;
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + TieZhiPop.this.u + ",mRvToPosition:" + TieZhiPop.this.v);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<Long>> {
        public f(TieZhiPop tieZhiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<Long>> {
        public g(TieZhiPop tieZhiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<Long>> {
        public h(TieZhiPop tieZhiPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BasePopupWindow.d {
        public final /* synthetic */ PendantCustomEntity a;

        public i(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        public void onDismiss() {
            BgBean.RelevancePendantBean relevancePendantBean;
            int i = 0;
            TieZhiPop.this.llContent.setVisibility(0);
            while (true) {
                if (i >= TieZhiPop.this.m.size()) {
                    relevancePendantBean = null;
                    i = -1;
                    break;
                } else {
                    relevancePendantBean = (BgBean.RelevancePendantBean) TieZhiPop.this.m.get(i);
                    if (relevancePendantBean.getId() == this.a.getId().longValue()) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) glide.w_.a.m.f.b(glide.w_.a.m.f.a(this.a), BgBean.RelevancePendantBean.class);
            if (i != -1) {
                TieZhiPop.this.m.remove(relevancePendantBean);
                TieZhiPop.this.m.add(i, relevancePendantBean2);
                TieZhiPop.this.l.setPendantListJson(glide.w_.a.m.f.a(TieZhiPop.this.m));
                u.a().d(TieZhiPop.this.l);
                TieZhiPop.this.M0();
            }
            TieZhiPop.this.L0(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends glide.r_.a.p.i {
        public j(long j, long j2) {
            super(j, j2);
        }

        @Override // glide.r_.a.p.i
        public void g() {
            glide.w_.a.m.a.f("test888", "onFinish倒计时结束");
            PendantCustomEntity j = glide.r_.a.n.d.j("T1");
            int i = 0;
            if (j == null) {
                if (TieZhiPop.this.n != null) {
                    TieZhiPop.this.n.k((PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(TieZhiPop.this.m.get(0)), PendantCustomEntity.class), null);
                    return;
                }
                return;
            }
            Iterator it = TieZhiPop.this.m.iterator();
            int i2 = 0;
            while (it.hasNext() && ((BgBean.RelevancePendantBean) it.next()).getId() != j.getId().longValue()) {
                i2++;
            }
            if (TieZhiPop.this.l.getLoopMode() == 1) {
                if (i2 < TieZhiPop.this.m.size() - 1) {
                    i = i2 + 1;
                }
            } else if (TieZhiPop.this.l.getLoopMode() == 2) {
                i = TieZhiPop.this.C0(i2);
                glide.w_.a.m.a.b("aaae", "随机轮播index:" + i);
            } else {
                i = i2;
            }
            if (TieZhiPop.this.n != null) {
                TieZhiPop.this.n.k((PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(TieZhiPop.this.m.get(i)), PendantCustomEntity.class), j);
            }
        }

        @Override // glide.r_.a.p.i
        public void h(long j) {
            StringBuilder sb = new StringBuilder();
            sb.append("倒计时 ");
            long j2 = j / 1000;
            sb.append(j2);
            sb.append("s");
            glide.w_.a.m.a.c(sb.toString());
            glide.w_.a.m.a.f("test888", "onTick轮播倒计时 " + j2 + "s");
        }
    }

    public TieZhiPop(Context context) {
        super(context);
        this.r = new ArrayList();
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        Q0();
        TieZhiEntity c2 = u.a().c();
        this.l = c2;
        String str = c2.getRxUpDown() == 0 ? "显示在人前/" : this.l.getRxUpDown() == 1 ? "显示在人后/" : "";
        if (this.l.getLoopMode() == 0) {
            str = str + "手动切换";
        } else if (this.l.getLoopMode() == 1) {
            str = str + "顺序轮播";
        } else if (this.l.getLoopMode() == 2) {
            str = str + "随机轮播";
        }
        this.tvSetInfo.setText(str);
        List<BgBean.RelevancePendantBean> list = (List) glide.w_.a.m.f.c().fromJson(this.l.getPendantListJson(), new b(this).getType());
        this.m = list;
        if (list == null) {
            this.m = new ArrayList();
        }
        G0();
        L0(glide.r_.a.n.d.j("T1"));
        TemplatePendantAdapter templatePendantAdapter = new TemplatePendantAdapter(new ArrayList());
        this.p = templatePendantAdapter;
        templatePendantAdapter.d(true);
        templatePendantAdapter.addChildClickViewIds(new int[]{R.id.fl_content, R.id.tv_template_pendant_edit, R.id.tv_template_pendant_delete, R.id.tv_full_screen});
        templatePendantAdapter.setOnItemChildClickListener(new c());
        this.rvRelevancePendant.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvRelevancePendant.setAdapter(templatePendantAdapter);
        D0();
        this.rvTzClassify.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        PendantClassificationAdapter pendantClassificationAdapter = new PendantClassificationAdapter(this.r);
        this.q = pendantClassificationAdapter;
        pendantClassificationAdapter.c(0);
        this.t = 0;
        this.q.setOnItemClickListener(new d());
        this.rvTzClassify.setAdapter(this.q);
    }

    public void A0() {
        q.a.a.c.c().r(this);
    }

    public final long B0(int i2) {
        boolean z;
        Iterator<BgBean.RelevancePendantBean> it = this.m.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (i2 == it.next().getId()) {
                z = true;
                break;
            }
        }
        return z ? B0(i2 + 1) : i2;
    }

    public final int C0(int i2) {
        int nextInt = new Random().nextInt(this.m.size());
        return nextInt == i2 ? C0(i2) : nextInt;
    }

    public final void D0() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new e())).attachToRecyclerView(this.rvRelevancePendant);
    }

    public final boolean E0() {
        if (System.currentTimeMillis() - this.w < 500) {
            return true;
        }
        this.w = System.currentTimeMillis();
        return false;
    }

    public final boolean F0(String str) {
        Iterator<BgBean.RelevancePendantBean> it = this.m.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantName())) {
                return true;
            }
        }
        return false;
    }

    public final void G0() {
        if (this.m.size() != 0) {
            this.llNoTz.setVisibility(8);
            this.llAddTz.setVisibility(8);
            this.llClassify.setVisibility(0);
            this.llHaveTz.setVisibility(0);
            return;
        }
        this.flNoSelTransitionsContainer.setVisibility(8);
        this.llSelTransitionsContainer.setVisibility(8);
        this.llNoTz.setVisibility(0);
        this.llAddTz.setVisibility(0);
        this.llClassify.setVisibility(8);
        this.llHaveTz.setVisibility(8);
    }

    public final void H0() {
        this.r.clear();
        MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
        materialTypesBean.setName("全部贴纸");
        if (TextUtils.isEmpty(this.s)) {
            this.s = materialTypesBean.getName();
        }
        this.r.add(materialTypesBean);
        for (PendantClassifyEntity pendantClassifyEntity : m.b().g(1)) {
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName(pendantClassifyEntity.getPendantClassifyName());
            this.r.add(materialTypesBean2);
        }
        if (TextUtils.isEmpty(this.s) || m.b().d(this.s, 1) != null) {
            return;
        }
        this.t = 0;
        this.s = materialTypesBean.getName();
    }

    public synchronized void I0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void J0() {
        if (this.l != null) {
            I0('L' + (this.l.getLoopMode() + "_" + this.l.getRxUpDown()));
        }
    }

    public void K0(int i2) {
        PendantCustomEntity j2 = glide.r_.a.n.d.j("T1");
        for (BgBean.RelevancePendantBean relevancePendantBean : this.m) {
            relevancePendantBean.setSel(false);
            if (j2 != null) {
                glide.w_.a.m.a.b("aaav", "relevancePendantBean.isAutoPlay():" + relevancePendantBean.isAutoPlay());
                glide.w_.a.m.a.b("aaav", "relevancePendantBean.isPlay():" + relevancePendantBean.isPlay());
                if (relevancePendantBean.getId() == j2.getId().longValue()) {
                    relevancePendantBean.setSel(true);
                    if (i2 != 1) {
                        relevancePendantBean.setPlay(relevancePendantBean.isAutoPlay());
                    }
                }
            }
        }
        I0('J' + glide.w_.a.m.f.a(this.m));
    }

    public void L0(PendantCustomEntity pendantCustomEntity) {
        String str;
        String transitionsSel;
        String str2;
        if (pendantCustomEntity == null) {
            if (this.m.size() > 0) {
                this.flNoSelTransitionsContainer.setVisibility(0);
            }
            this.llSelTransitionsContainer.setVisibility(8);
            return;
        }
        this.flNoSelTransitionsContainer.setVisibility(8);
        if (this.m.size() > 0) {
            this.llSelTransitionsContainer.setVisibility(0);
        }
        String str3 = "名称：" + pendantCustomEntity.getPendantName();
        String str4 = pendantCustomEntity.getIsVideo() ? "/类型：视频" : "/类型：图片";
        String str5 = pendantCustomEntity.getIsPickGreen() ? pendantCustomEntity.getKtColorType() == 0 ? "/抠绿" : pendantCustomEntity.getKtColorType() == 1 ? "/抠蓝" : "/抠红" : "/不抠图";
        String str6 = "/延时" + (((float) pendantCustomEntity.getDelayShowTime()) / 1000.0f) + "秒出现";
        int alphaUse = (int) ((pendantCustomEntity.getAlphaUse() / 100.0f) * 100.0f);
        if (alphaUse < 0) {
            alphaUse = 0;
        }
        String str7 = "/透明度" + alphaUse + "%";
        String str8 = "/动画类型：";
        if (pendantCustomEntity.getIsOpenVoice()) {
            str = "/声音已开：音量" + pendantCustomEntity.getVoiceNum();
        } else {
            str = "/声音已关";
        }
        glide.w_.a.m.a.f("testxxx", "relevancePendantBean.getTransitionsSel()=" + pendantCustomEntity.getTransitionsSel() + "relevancePendantBean.getPendantName()=" + pendantCustomEntity.getPendantName());
        if (TextUtils.equals(pendantCustomEntity.getTransitionsSel(), "no_animation")) {
            str2 = "全局动画:";
            transitionsSel = "no_animation";
        } else {
            transitionsSel = pendantCustomEntity.getTransitionsSel();
            pendantCustomEntity.getTransitionsTime();
            str2 = "本场动画:";
        }
        transitionsSel.hashCode();
        char c2 = 65535;
        switch (transitionsSel.hashCode()) {
            case -1367982385:
                if (transitionsSel.equals("big_to_smaller")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1118360059:
                if (transitionsSel.equals("top_to_bottom")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1085344219:
                if (transitionsSel.equals("bottom_to_top")) {
                    c2 = 2;
                    break;
                }
                break;
            case -949311866:
                if (transitionsSel.equals("no_animation")) {
                    c2 = 3;
                    break;
                }
                break;
            case -87315416:
                if (transitionsSel.equals("right_to_left")) {
                    c2 = 4;
                    break;
                }
                break;
            case 92909918:
                if (transitionsSel.equals("alpha")) {
                    c2 = 5;
                    break;
                }
                break;
            case 664462176:
                if (transitionsSel.equals("small_to_bigger")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1553519760:
                if (transitionsSel.equals("left_to_right")) {
                    c2 = 7;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                String str9 = str2 + "逐渐缩小";
                str8 = "/动画类型：逐渐缩小";
                break;
            case 1:
                String str10 = str2 + "从上进入";
                str8 = "/动画类型：从上进入";
                break;
            case 2:
                String str11 = str2 + "从下进入";
                str8 = "/动画类型：从下进入";
                break;
            case 3:
                String str12 = str2 + "无效果";
                str8 = "/动画类型：无效果";
                break;
            case 4:
                String str13 = str2 + "从右进入";
                str8 = "/动画类型：从右进入";
                break;
            case 5:
                String str14 = str2 + "淡入";
                str8 = "/动画类型：淡入";
                break;
            case 6:
                String str15 = str2 + "逐渐放大";
                str8 = "/动画类型：逐渐放大";
                break;
            case 7:
                String str16 = str2 + "从左进入";
                str8 = "/动画类型：从左进入";
                break;
        }
        String str17 = "";
        if (pendantCustomEntity.getIsVideo()) {
            int playType = pendantCustomEntity.getPlayType();
            if (playType == 1) {
                str17 = "/一直循环";
            } else if (playType == 2) {
                str17 = "/播完暂停";
            } else if (playType == 3) {
                str17 = "/播完隐藏";
            }
        } else {
            str = "";
        }
        this.tvInfo.setText(str3 + str4 + str5 + str6 + str7 + str17 + str + str8);
    }

    public void M0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (this.t == 0) {
            arrayList.addAll(this.m);
        } else {
            PendantClassifyEntity d2 = m.b().d(this.s, 1);
            if (d2 != null && !TextUtils.isEmpty(d2.getPendantClassifyListIdsJson())) {
                Gson c2 = glide.w_.a.m.f.c();
                List list = (List) c2.fromJson(d2.getPendantClassifyListIdsJson(), new f(this).getType());
                boolean z2 = false;
                for (Long l : new ArrayList(list)) {
                    if (l == null) {
                        list.remove(l);
                        z2 = true;
                    }
                    Iterator<BgBean.RelevancePendantBean> it = this.m.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        BgBean.RelevancePendantBean next = it.next();
                        if (l != null && l.equals(Long.valueOf(next.getId()))) {
                            arrayList.add(next);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        list.remove(l);
                        z2 = true;
                    }
                }
                if (z2) {
                    d2.setPendantClassifyListIdsJson(c2.toJson(list));
                    m.b().i(d2);
                }
            }
        }
        TemplatePendantAdapter templatePendantAdapter = this.p;
        if (templatePendantAdapter != null) {
            templatePendantAdapter.setList(arrayList);
        }
    }

    public void N0(PendantView pendantView) {
        this.n = pendantView;
    }

    public void O0(int i2) {
        TieZhiLoopActivity tieZhiLoopActivity;
        TieZhiEntity tieZhiEntity = this.l;
        if (tieZhiEntity != null) {
            tieZhiEntity.setRxUpDown(i2);
            u.a().d(this.l);
            J0();
            q.a.a.c.c().l(new glide.r_.a.d.h(null, 6));
            if (!glide.w_.a.b.c.i().b(TieZhiLoopActivity.class) || (tieZhiLoopActivity = (TieZhiLoopActivity) glide.w_.a.b.c.i().h(TieZhiLoopActivity.class)) == null) {
                return;
            }
            tieZhiLoopActivity.M(i2);
        }
    }

    public void P0(LSOLayerTouchViewCustom lSOLayerTouchViewCustom) {
        this.o = lSOLayerTouchViewCustom;
    }

    public final void Q0() {
        this.llContent.setVisibility(0);
    }

    public final void R0() {
        glide.r_.a.p.i iVar = this.k;
        if (iVar != null) {
            iVar.d();
            this.k = null;
        }
    }

    public void a0() {
        super.a0();
        glide.r_.a.n.d.e = true;
        H0();
        M0();
    }

    public View b() {
        View e2 = e(R.layout.pop_tie_zhi);
        ButterKnife.bind(this, e2);
        return e2;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void eventString(p pVar) {
        if (TextUtils.equals(pVar.a(), "pendant_classify_refresh")) {
            H0();
            PendantClassificationAdapter pendantClassificationAdapter = this.q;
            if (pendantClassificationAdapter != null) {
                pendantClassificationAdapter.c(this.t);
                this.q.notifyDataSetChanged();
            }
            M0();
        }
    }

    @OnClick({R.id.ll_tie_zhi_set, R.id.tv_fold, R.id.tv_btn_transitions_settings, R.id.ll_add_tz, R.id.ll_add_tz2, R.id.tv_pendant_fl_gl, R.id.iv_help})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_help /* 2131362526 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.j);
                return;
            case R.id.ll_add_tz /* 2131362949 */:
            case R.id.ll_add_tz2 /* 2131362950 */:
                if (this.n != null) {
                    glide.r_.a.n.c.r(new ArrayList());
                    AddPendantActivity.e0(i());
                    return;
                }
                return;
            case R.id.ll_tie_zhi_set /* 2131363489 */:
                TieZhiLoopActivity.N(i());
                return;
            case R.id.tv_btn_transitions_settings /* 2131364548 */:
                PendantCustomEntity j2 = glide.r_.a.n.d.j("T1");
                if (j2 == null) {
                    return;
                }
                TierTieZhiSettingPop tierTieZhiSettingPop = new TierTieZhiSettingPop(i());
                tierTieZhiSettingPop.n0(this.n);
                tierTieZhiSettingPop.o0(j2);
                tierTieZhiSettingPop.S(new i(j2));
                tierTieZhiSettingPop.a0();
                this.llContent.setVisibility(8);
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_pendant_fl_gl /* 2131365148 */:
                PendantBatchClassifyActivity.W(i(), 0);
                return;
            default:
                return;
        }
    }

    public void onDismiss() {
        super.onDismiss();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void pendantRefreshEvent(b0 b0Var) {
        PendantCustomEntity a2 = b0Var.a();
        if (a2 == null || TextUtils.equals("T1", a2.getTier())) {
            if (b0Var.b() == 4) {
                if (a2 == null) {
                    return;
                }
                Iterator<BgBean.RelevancePendantBean> it = this.m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean next = it.next();
                    if (next.getId() == a2.getId().longValue()) {
                        next.setPlay(a2.isPlay());
                        break;
                    }
                }
                K0(1);
                return;
            }
            if (b0Var.b() != 5 || a2 == null) {
                return;
            }
            Iterator<BgBean.RelevancePendantBean> it2 = this.m.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next2 = it2.next();
                if (next2.getId() == a2.getId().longValue()) {
                    next2.setOpenVoice(a2.getIsOpenVoice());
                    next2.setVoiceNum(a2.getVoiceNum());
                    break;
                }
            }
            K0(0);
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l(threadMode = ThreadMode.MAIN)
    public void tierPendantChangeEvent(v0 v0Var) {
        PendantCustomEntity b2 = v0Var.b();
        if (b2 == null || TextUtils.equals("T1", b2.getTier())) {
            if (v0Var.a() == 0) {
                if (TextUtils.equals("T1", v0Var.c())) {
                    R0();
                    PendantCustomEntity j2 = glide.r_.a.n.d.j("T1");
                    if ((this.l.getLoopMode() == 1 || this.l.getLoopMode() == 2) && this.m.size() > 1 && j2 != null) {
                        long loopTime = this.m.get(0).getLoopTime();
                        Iterator<BgBean.RelevancePendantBean> it = this.m.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            BgBean.RelevancePendantBean next = it.next();
                            if (next.getId() == j2.getId().longValue()) {
                                loopTime = next.getLoopTime();
                                break;
                            }
                        }
                        y0(loopTime);
                    }
                    L0(j2);
                    TemplatePendantAdapter templatePendantAdapter = this.p;
                    if (templatePendantAdapter != null) {
                        templatePendantAdapter.notifyDataSetChanged();
                    }
                    K0(0);
                    return;
                }
                return;
            }
            if (v0Var.a() == 5) {
                if (b2 == null) {
                    return;
                }
                b2.setRelevance(false);
                b2.setTieZhi(true);
                b2.setTier("T1");
                long B0 = B0(500000);
                glide.w_.a.m.a.b("aaat", "newId：" + B0);
                b2.setId(Long.valueOf(B0));
                this.m.add(glide.w_.a.m.f.b(glide.w_.a.m.f.a(b2), BgBean.RelevancePendantBean.class));
                x0(b2);
                M0();
                G0();
                PendantCustomEntity j3 = glide.r_.a.n.d.j("T1");
                this.l.setPendantListJson(glide.w_.a.m.f.a(this.m));
                u.a().d(this.l);
                this.n.k(b2, j3);
                K0(0);
                return;
            }
            if (v0Var.a() == 6) {
                if (b2 == null) {
                    return;
                }
                Iterator it2 = new ArrayList(this.m).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) it2.next();
                    if (b2.getId().longValue() == relevancePendantBean.getId()) {
                        relevancePendantBean.setCenterPositionX(b2.getCenterPositionX());
                        relevancePendantBean.setCenterPositionY(b2.getCenterPositionY());
                        relevancePendantBean.setPendantWidth(b2.getPendantWidth());
                        relevancePendantBean.setPendantHeight(b2.getPendantHeight());
                        relevancePendantBean.setPendantRotation(b2.getPendantRotation());
                        relevancePendantBean.setOpenVoice(b2.getIsOpenVoice());
                        relevancePendantBean.setVoiceNum(b2.getVoiceNum());
                        break;
                    }
                }
                this.l.setPendantListJson(glide.w_.a.m.f.a(this.m));
                u.a().d(this.l);
                M0();
                return;
            }
            if (v0Var.a() == 7) {
                this.l = u.a().c();
                List list = (List) glide.w_.a.m.f.c().fromJson(this.l.getPendantListJson(), new a(this).getType());
                this.m.clear();
                if (list != null && list.size() > 0) {
                    this.m.addAll(list);
                    M0();
                }
                String str = this.l.getRxUpDown() == 0 ? "显示在人前/" : this.l.getRxUpDown() == 1 ? "显示在人后/" : "";
                if (this.l.getLoopMode() == 0) {
                    str = str + "手动切换";
                } else if (this.l.getLoopMode() == 1) {
                    str = str + "顺序轮播";
                } else if (this.l.getLoopMode() == 2) {
                    str = str + "随机轮播";
                }
                this.tvSetInfo.setText(str);
                R0();
                PendantCustomEntity j4 = glide.r_.a.n.d.j("T1");
                if (!(this.l.getLoopMode() == 1 || this.l.getLoopMode() == 2) || this.m.size() <= 1) {
                    return;
                }
                long loopTime2 = this.m.get(0).getLoopTime();
                Iterator<BgBean.RelevancePendantBean> it3 = this.m.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean next2 = it3.next();
                    if (j4 != null && next2.getId() == j4.getId().longValue()) {
                        loopTime2 = next2.getLoopTime();
                        break;
                    }
                }
                y0(loopTime2);
            }
        }
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }

    public final void x0(PendantCustomEntity pendantCustomEntity) {
        PendantClassifyEntity d2;
        if (pendantCustomEntity == null) {
            return;
        }
        if (this.t != 0 && (d2 = m.b().d(this.s, 1)) != null) {
            Gson c2 = glide.w_.a.m.f.c();
            List list = (List) c2.fromJson(d2.getPendantClassifyListIdsJson(), new g(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            list.add(0, pendantCustomEntity.getId());
            d2.setPendantClassifyListIdsJson(c2.toJson(list));
            m.b().i(d2);
        }
        I0('v' + glide.w_.a.m.f.a(m.b().g(1)));
    }

    public final void y0(long j2) {
        j jVar = new j(j2, 1000L);
        this.k = jVar;
        jVar.j();
    }

    public final void z0(BgBean.RelevancePendantBean relevancePendantBean) {
        Iterator<PendantClassifyEntity> it = m.b().g(1).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PendantClassifyEntity next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getPendantClassifyListIdsJson())) {
                Gson c2 = glide.w_.a.m.f.c();
                List list = (List) c2.fromJson(next.getPendantClassifyListIdsJson(), new h(this).getType());
                if (list.contains(Long.valueOf(relevancePendantBean.getId()))) {
                    list.remove(Long.valueOf(relevancePendantBean.getId()));
                    next.setPendantClassifyListIdsJson(c2.toJson(list));
                    m.b().i(next);
                    break;
                }
            }
        }
        I0('v' + glide.w_.a.m.f.a(m.b().g(1)));
    }
}
