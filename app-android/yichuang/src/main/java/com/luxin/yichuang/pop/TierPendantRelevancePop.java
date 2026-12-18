package com.luxin.yichuang.pop;

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TemplatePendantAdapter;
import com.luxin.yichuang.adapter.TierRelevancePendantAdapter;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.pop.TierPendantSettingPop;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.AddPendantActivity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.pop.TipPop;
import glide.r_.a.d.a0;
import glide.r_.a.d.o;
import glide.r_.a.d.p;
import glide.r_.a.d.y;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.s;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierPendantRelevancePop extends BasePopupWindow {
    public AnimatorSet A;
    public ZbSettingConfig B;
    public TierPendantSettingPop C;
    public int D;
    public int E;

    @BindView(R.id.fl_no_sel_transitions_container)
    public FrameLayout flNoSelTransitionsContainer;

    @BindView(R.id.iv_follow)
    public ImageView ivFollow;

    @BindView(R.id.iv_follow_vip_tag)
    public ImageView ivFollowVipTag;

    @BindView(R.id.iv_gj_anim_vip_tag)
    public ImageView ivGjAnimVipTag;

    @BindView(R.id.iv_hide_show_tire)
    public ImageView ivHideShowTire;
    public PendantView k;
    public PendantCustomEntity l;

    @BindView(R.id.ll_add_gl_gj)
    public LinearLayout llAddGlGj;

    @BindView(2131363080)
    public LinearLayout llContent;

    @BindView(R.id.ll_fold)
    public LinearLayout llFold;

    @BindView(R.id.ll_follow)
    public LinearLayout llFollow;

    @BindView(R.id.ll_hide_show_tire)
    public LinearLayout llHideShowTire;

    @BindView(R.id.ll_no_data)
    public LinearLayout llNoData;

    @BindView(R.id.ll_pendant_manager)
    public LinearLayout llPendantManager;

    @BindView(R.id.ll_pendant_show)
    public LinearLayout llPendantShow;

    @BindView(R.id.ll_sel_transitions_container)
    public LinearLayout llSelTransitionsContainer;
    public String m;
    public BgBean n;
    public l o;
    public TemplateEntity p;
    public int q;
    public int r;

    @BindView(R.id.rv_relevance_pendant)
    public RecyclerView rvRelevancePendant;

    @BindView(R.id.rv_relevance_pendant_manage)
    public RecyclerView rvRelevancePendantManage;
    public final TemplatePendantAdapter s;
    public final List<BgBean.RelevancePendantBean> t;

    @BindView(R.id.tv_bg_name)
    public TextView tvBgName;

    @BindView(R.id.tv_fold)
    public TextView tvFold;

    @BindView(R.id.tv_follow)
    public TextView tvFollow;

    @BindView(R.id.tv_hide_show_tire)
    public TextView tvHideShowTire;

    @BindView(R.id.tv_info)
    public TextView tvInfo;

    @BindView(R.id.tv_pendant_name)
    public TextView tvPendantName;

    @BindView(R.id.tv_sel_default)
    public TextView tvSelDefault;

    @BindView(R.id.tv_ty)
    public TextView tvTy;
    public final TierRelevancePendantAdapter u;
    public final List<BgBean.RelevancePendantBean> v;

    @BindView(R.id.view_frame)
    public View viewFrame;

    @BindView(2131365774)
    public View viewLine;

    @BindView(R.id.view_no_permission)
    public View viewNoPermission;
    public final BgBean.RelevancePendantBean w;
    public final BgBean.RelevancePendantBean x;
    public long y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.pop.TierPendantRelevancePop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0024a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ BgBean.RelevancePendantBean b;
            public final /* synthetic */ int c;

            /* renamed from: com.luxin.yichuang.pop.TierPendantRelevancePop$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0025a extends TypeToken<List<BgBean>> {
                public C0025a(ViewOnClickListenerC0024a viewOnClickListenerC0024a) {
                }
            }

            public ViewOnClickListenerC0024a(InputMarqueeDialog inputMarqueeDialog, BgBean.RelevancePendantBean relevancePendantBean, int i) {
                this.a = inputMarqueeDialog;
                this.b = relevancePendantBean;
                this.c = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("挂件名不能为空");
                    return;
                }
                boolean z = !a.equals(this.b.getPendantName());
                boolean z2 = this.c != this.a.c();
                if (!z && !z2) {
                    glide.w_.a.m.b.f("挂件名和挂件位置都未修改");
                    return;
                }
                if (!z) {
                    TierPendantRelevancePop.this.F0(this.a, this.b);
                    return;
                }
                if (TierPendantRelevancePop.this.M0(a)) {
                    glide.w_.a.m.b.f("该挂件名已经存在");
                    return;
                }
                TemplateEntity B = s.i().B(TierPendantRelevancePop.this.p.getId());
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0025a(this).getType());
                BgBean bgBean = (BgBean) list.get(TierPendantRelevancePop.this.q);
                Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean next = it.next();
                    if (next.getId() == this.b.getId()) {
                        next.setPendantName(a);
                        PendantCustomEntity i = n.c().i(this.b.getId());
                        if (i != null) {
                            i.setPendantName(a);
                            n.c().l(i);
                            TierPendantRelevancePop.this.k.m(i);
                        }
                        B.setBgBeanJson(glide.w_.a.m.f.a(list));
                        TierPendantRelevancePop.this.n = bgBean;
                        TierPendantRelevancePop.this.p = B;
                        s.i().H(B);
                        TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                        tierPendantRelevancePop.Y0(tierPendantRelevancePop.n, TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
                        if (TierPendantRelevancePop.this.o != null) {
                            TierPendantRelevancePop.this.o.a(TierPendantRelevancePop.this.p, TierPendantRelevancePop.this.n, null);
                            TierPendantRelevancePop.this.o.b(TierPendantRelevancePop.this.m, next);
                        }
                    }
                }
                if (z2) {
                    TierPendantRelevancePop.this.F0(this.a, this.b);
                } else {
                    this.a.dismiss();
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(a aVar) {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (TierPendantRelevancePop.this.L0()) {
                return;
            }
            BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TierPendantRelevancePop.this.s.getItem(i);
            switch (view.getId()) {
                case R.id.fl_content /* 2131362169 */:
                    BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) TierPendantRelevancePop.this.s.getItem(i);
                    if (TierPendantRelevancePop.this.l != null && relevancePendantBean2.getId() == TierPendantRelevancePop.this.l.getId().longValue()) {
                        if (TierPendantRelevancePop.this.o != null) {
                            TierPendantRelevancePop.this.o.c(TierPendantRelevancePop.this.m, false);
                            return;
                        }
                        return;
                    }
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean2), PendantCustomEntity.class);
                    if (pendantCustomEntity == null) {
                        return;
                    }
                    pendantCustomEntity.setRelevance(true);
                    if (TierPendantRelevancePop.this.l != null) {
                        glide.w_.a.m.a.f("testxxx", "selPendant.getIsOpenVoice()=" + TierPendantRelevancePop.this.l.getIsOpenVoice());
                    }
                    if (!glide.r_.a.n.d.k(TierPendantRelevancePop.this.n.getPendantTierShowHideInfo(), TierPendantRelevancePop.this.m) && TierPendantRelevancePop.this.o != null) {
                        TierPendantRelevancePop.this.o.c(TierPendantRelevancePop.this.m, false);
                    }
                    TierPendantRelevancePop.this.k.k(pendantCustomEntity, TierPendantRelevancePop.this.l);
                    return;
                case R.id.tv_full_screen /* 2131364797 */:
                    if (TierPendantRelevancePop.this.k != null) {
                        TierPendantRelevancePop.this.k.n(relevancePendantBean);
                        return;
                    }
                    return;
                case R.id.tv_template_pendant_delete /* 2131365465 */:
                    TierPendantRelevancePop.this.t.remove(relevancePendantBean);
                    TierPendantRelevancePop.this.s.notifyDataSetChanged();
                    TierPendantRelevancePop.this.v.remove(relevancePendantBean);
                    TierPendantRelevancePop.this.u.notifyDataSetChanged();
                    if (relevancePendantBean.isSel()) {
                        TierPendantRelevancePop.this.k.k(null, (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class));
                    }
                    TemplateEntity B = s.i().B(TierPendantRelevancePop.this.p.getId());
                    List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new b(this).getType());
                    BgBean bgBean = (BgBean) list.get(TierPendantRelevancePop.this.q);
                    bgBean.getRelevancePendantBeanList().remove(relevancePendantBean);
                    B.setBgBeanJson(glide.w_.a.m.f.a(list));
                    TierPendantRelevancePop.this.n = bgBean;
                    TierPendantRelevancePop.this.p = B;
                    s.i().H(B);
                    TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                    tierPendantRelevancePop.Y0(tierPendantRelevancePop.n, TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
                    if (TierPendantRelevancePop.this.o != null) {
                        TierPendantRelevancePop.this.o.a(TierPendantRelevancePop.this.p, TierPendantRelevancePop.this.n, TierPendantRelevancePop.this.m);
                        return;
                    }
                    return;
                case R.id.tv_template_pendant_edit /* 2131365466 */:
                    InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(TierPendantRelevancePop.this.i());
                    inputMarqueeDialog.h(new ViewOnClickListenerC0024a(inputMarqueeDialog, relevancePendantBean, i));
                    inputMarqueeDialog.show();
                    inputMarqueeDialog.s("改名字");
                    inputMarqueeDialog.m(relevancePendantBean.getPendantName());
                    inputMarqueeDialog.k("请输入挂件名称");
                    inputMarqueeDialog.j();
                    inputMarqueeDialog.q(TierPendantRelevancePop.this.m, i, TierPendantRelevancePop.this.s.getItemCount());
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public b() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TierPendantRelevancePop.this.R0(true);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < TierPendantRelevancePop.this.t.size(); i++) {
                BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TierPendantRelevancePop.this.t.get(i);
                Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (relevancePendantBean.getId() == it.next().getId().longValue() && TierPendantRelevancePop.this.r != i) {
                            TierPendantRelevancePop.this.r = i;
                            TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                            tierPendantRelevancePop.rvRelevancePendant.scrollToPosition(tierPendantRelevancePop.r);
                            glide.w_.a.m.a.b("aacc", "selPendantPosition：" + TierPendantRelevancePop.this.r);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.d {
        public d(TierPendantRelevancePop tierPendantRelevancePop) {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements RecycleItemTouchHelper2.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(e eVar) {
            }
        }

        public e() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            TierPendantRelevancePop.this.E = i2;
            TierPendantRelevancePop.this.s.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + TierPendantRelevancePop.this.D + ",mRvToPosition:" + TierPendantRelevancePop.this.E);
            if (TierPendantRelevancePop.this.D != TierPendantRelevancePop.this.E) {
                TemplateEntity B = s.i().B(TierPendantRelevancePop.this.p.getId());
                int i = TierPendantRelevancePop.this.E;
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                BgBean bgBean = (BgBean) list.get(TierPendantRelevancePop.this.q);
                List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                ArrayList arrayList = new ArrayList();
                for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                    if (TextUtils.equals(relevancePendantBean.getTier(), TierPendantRelevancePop.this.m)) {
                        arrayList.add(relevancePendantBean);
                    }
                }
                relevancePendantBeanList.removeAll(arrayList);
                BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) TierPendantRelevancePop.this.s.getItem(TierPendantRelevancePop.this.D);
                arrayList.remove(relevancePendantBean2);
                arrayList.add(i, relevancePendantBean2);
                relevancePendantBeanList.addAll(arrayList);
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                TierPendantRelevancePop.this.n = bgBean;
                TierPendantRelevancePop.this.p = B;
                s.i().H(B);
                TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                tierPendantRelevancePop.Y0(tierPendantRelevancePop.n, TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
                if (TierPendantRelevancePop.this.o != null) {
                    TierPendantRelevancePop.this.o.a(TierPendantRelevancePop.this.p, TierPendantRelevancePop.this.n, null);
                }
                TierPendantRelevancePop.this.C.s0(TierPendantRelevancePop.this.p, TierPendantRelevancePop.this.n);
                TierPendantRelevancePop.this.C.u0(TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TierPendantRelevancePop.this.i(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TierPendantRelevancePop.this.D = viewHolder.getAdapterPosition();
                TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                tierPendantRelevancePop.E = tierPendantRelevancePop.D;
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + TierPendantRelevancePop.this.D + ",mRvToPosition:" + TierPendantRelevancePop.this.E);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean>> {
        public f(TierPendantRelevancePop tierPendantRelevancePop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ InputMarqueeDialog b;
        public final /* synthetic */ BgBean.RelevancePendantBean c;
        public final /* synthetic */ int d;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(g gVar) {
            }
        }

        public g(int i, InputMarqueeDialog inputMarqueeDialog, BgBean.RelevancePendantBean relevancePendantBean, int i2) {
            this.a = i;
            this.b = inputMarqueeDialog;
            this.c = relevancePendantBean;
            this.d = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a == 1) {
                String a2 = this.b.a();
                if (TextUtils.isEmpty(a2)) {
                    glide.w_.a.m.b.f("挂件名不能为空");
                    return;
                }
                if (!a2.equals(this.c.getPendantName())) {
                    if (TierPendantRelevancePop.this.M0(a2)) {
                        glide.w_.a.m.b.f("该挂件名已经存在");
                        return;
                    }
                    TemplateEntity B = s.i().B(TierPendantRelevancePop.this.p.getId());
                    List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                    BgBean bgBean = (BgBean) list.get(TierPendantRelevancePop.this.q);
                    Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BgBean.RelevancePendantBean next = it.next();
                        if (next.getId() == this.c.getId()) {
                            next.setPendantName(a2);
                            PendantCustomEntity i = n.c().i(this.c.getId());
                            if (i != null) {
                                i.setPendantName(a2);
                                n.c().l(i);
                                TierPendantRelevancePop.this.k.m(i);
                            }
                            B.setBgBeanJson(glide.w_.a.m.f.a(list));
                            TierPendantRelevancePop.this.n = bgBean;
                            TierPendantRelevancePop.this.p = B;
                            s.i().H(B);
                            TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                            tierPendantRelevancePop.Y0(tierPendantRelevancePop.n, TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
                            if (TierPendantRelevancePop.this.o != null) {
                                TierPendantRelevancePop.this.o.a(TierPendantRelevancePop.this.p, TierPendantRelevancePop.this.n, null);
                                TierPendantRelevancePop.this.o.b(TierPendantRelevancePop.this.m, next);
                            }
                        }
                    }
                    this.b.dismiss();
                }
            }
            if (this.a == 2) {
                if (!(this.d != this.b.c())) {
                    this.b.dismiss();
                } else {
                    TierPendantRelevancePop.this.F0(this.b, this.c);
                    glide.w_.a.m.b.f("位置调整成功");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean>> {
        public h(TierPendantRelevancePop tierPendantRelevancePop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements TierPendantSettingPop.h {
        public i(TierPendantRelevancePop tierPendantRelevancePop) {
        }

        @Override // com.luxin.yichuang.pop.TierPendantSettingPop.h
        public void a(TemplateEntity templateEntity) {
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BasePopupWindow.d {
        public j() {
        }

        public void onDismiss() {
            TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
            tierPendantRelevancePop.Y0(tierPendantRelevancePop.n, TierPendantRelevancePop.this.m, TierPendantRelevancePop.this.l);
            if (glide.r_.a.n.d.h) {
                TierPendantRelevancePop.this.a0();
                q.a.a.c.c().l(new o(1));
                glide.r_.a.n.d.h = false;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.w_.a.i.b.a {
        public k() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            if (TierPendantRelevancePop.this.l != null) {
                TierPendantRelevancePop tierPendantRelevancePop = TierPendantRelevancePop.this;
                tierPendantRelevancePop.H0(tierPendantRelevancePop.l.getId().longValue());
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface l {
        void a(TemplateEntity templateEntity, BgBean bgBean, String str);

        void b(String str, BgBean.RelevancePendantBean relevancePendantBean);

        void c(String str, boolean z);
    }

    public TierPendantRelevancePop(Context context, ZbSettingConfig zbSettingConfig) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.t = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.v = arrayList2;
        BgBean.RelevancePendantBean relevancePendantBean = new BgBean.RelevancePendantBean();
        this.w = relevancePendantBean;
        BgBean.RelevancePendantBean relevancePendantBean2 = new BgBean.RelevancePendantBean();
        this.x = relevancePendantBean2;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.B = zbSettingConfig;
        this.C = new TierPendantSettingPop(context, zbSettingConfig);
        this.rvRelevancePendant.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TemplatePendantAdapter templatePendantAdapter = new TemplatePendantAdapter(arrayList);
        this.s = templatePendantAdapter;
        templatePendantAdapter.c(true);
        templatePendantAdapter.d(true);
        templatePendantAdapter.addChildClickViewIds(new int[]{R.id.fl_content, R.id.tv_template_pendant_edit, R.id.tv_template_pendant_delete, R.id.tv_full_screen});
        templatePendantAdapter.setOnItemChildClickListener(new a());
        this.rvRelevancePendant.setAdapter(templatePendantAdapter);
        J0();
        relevancePendantBean.setPendantName("关联挂件");
        relevancePendantBean.setCreateTime(System.currentTimeMillis());
        relevancePendantBean2.setPendantName("默认展示");
        relevancePendantBean2.setCreateTime(System.currentTimeMillis() + 10);
        this.rvRelevancePendantManage.setLayoutManager(new GridLayoutManager(i(), 5));
        TierRelevancePendantAdapter tierRelevancePendantAdapter = new TierRelevancePendantAdapter(arrayList2);
        this.u = tierRelevancePendantAdapter;
        tierRelevancePendantAdapter.setOnItemClickListener(new d(this));
        this.rvRelevancePendantManage.setAdapter(tierRelevancePendantAdapter);
    }

    public void D0() {
        if (this.k != null) {
            BgBean bgBean = this.n;
            if (bgBean != null) {
                glide.r_.a.n.c.r(bgBean.getRelevancePendantBeanList());
            }
            glide.r_.a.n.b.a = "全部挂件";
            glide.r_.a.n.b.b = 1;
            AddPendantActivity.e0(i());
        }
    }

    public final void E0(long j2, int i2) {
        BgBean.RelevancePendantBean relevancePendantBean;
        Iterator it = this.s.getData().iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                relevancePendantBean = null;
                break;
            }
            relevancePendantBean = (BgBean.RelevancePendantBean) it.next();
            if (relevancePendantBean.getId() == j2) {
                break;
            } else {
                i3++;
            }
        }
        BgBean.RelevancePendantBean relevancePendantBean2 = relevancePendantBean;
        if (relevancePendantBean2 == null) {
            return;
        }
        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
        inputMarqueeDialog.h(new g(i2, inputMarqueeDialog, relevancePendantBean2, i3));
        inputMarqueeDialog.show();
        inputMarqueeDialog.s("改名字");
        inputMarqueeDialog.m(relevancePendantBean2.getPendantName());
        inputMarqueeDialog.k("请输入挂件名称");
        inputMarqueeDialog.j();
        if (i2 == 2) {
            inputMarqueeDialog.d();
            inputMarqueeDialog.q(this.m, i3, this.s.getItemCount());
        }
    }

    public final void F0(InputMarqueeDialog inputMarqueeDialog, BgBean.RelevancePendantBean relevancePendantBean) {
        TemplateEntity B = s.i().B(this.p.getId());
        int c2 = inputMarqueeDialog.c();
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new f(this).getType());
        BgBean bgBean = (BgBean) list.get(this.q);
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        ArrayList arrayList = new ArrayList();
        for (BgBean.RelevancePendantBean relevancePendantBean2 : relevancePendantBeanList) {
            if (TextUtils.equals(relevancePendantBean2.getTier(), this.m)) {
                arrayList.add(relevancePendantBean2);
            }
        }
        relevancePendantBeanList.removeAll(arrayList);
        arrayList.remove(relevancePendantBean);
        arrayList.add(c2, relevancePendantBean);
        relevancePendantBeanList.addAll(arrayList);
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        this.n = bgBean;
        this.p = B;
        s.i().H(B);
        Y0(this.n, this.m, this.l);
        l lVar = this.o;
        if (lVar != null) {
            lVar.a(this.p, this.n, null);
        }
        inputMarqueeDialog.dismiss();
        this.C.s0(this.p, this.n);
        this.C.u0(this.m, this.l);
    }

    public void G0() {
        this.llPendantManager.setVisibility(8);
        this.llPendantShow.setVisibility(0);
    }

    public final void H0(long j2) {
        PendantCustomEntity pendantCustomEntity;
        BgBean.RelevancePendantBean relevancePendantBean;
        Iterator it = this.s.getData().iterator();
        while (true) {
            pendantCustomEntity = null;
            if (!it.hasNext()) {
                relevancePendantBean = null;
                break;
            } else {
                relevancePendantBean = (BgBean.RelevancePendantBean) it.next();
                if (relevancePendantBean.getId() == j2) {
                    break;
                }
            }
        }
        if (relevancePendantBean == null) {
            return;
        }
        this.t.remove(relevancePendantBean);
        this.s.notifyDataSetChanged();
        this.v.remove(relevancePendantBean);
        this.u.notifyDataSetChanged();
        if (relevancePendantBean.isSel()) {
            PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
            if (glide.r_.a.n.d.k(this.n.getPendantTierShowHideInfo(), this.m) && this.t.size() > 0) {
                pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(this.t.get(0)), PendantCustomEntity.class);
                if (pendantCustomEntity2 == null) {
                    return;
                } else {
                    pendantCustomEntity2.setRelevance(true);
                }
            }
            this.k.k(pendantCustomEntity, pendantCustomEntity2);
        }
        TemplateEntity B = s.i().B(this.p.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new h(this).getType());
        BgBean bgBean = (BgBean) list.get(this.q);
        bgBean.getRelevancePendantBeanList().remove(relevancePendantBean);
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        this.n = bgBean;
        this.p = B;
        s.i().H(B);
        Y0(this.n, this.m, this.l);
        l lVar = this.o;
        if (lVar != null) {
            lVar.a(this.p, this.n, this.m);
        }
    }

    public void I() {
        super.I();
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        glide.r_.a.n.d.s = true;
    }

    public TierPendantSettingPop I0() {
        return this.C;
    }

    public final void J0() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new e())).attachToRecyclerView(this.rvRelevancePendant);
    }

    public void K0() {
        this.r = 0;
    }

    public final boolean L0() {
        if (System.currentTimeMillis() - this.y < 500) {
            return true;
        }
        this.y = System.currentTimeMillis();
        return false;
    }

    public final boolean M0(String str) {
        Iterator<PendantCustomEntity> it = n.c().f().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantName())) {
                return true;
            }
        }
        return false;
    }

    public void N0() {
        if (glide.r_.a.n.d.u(this.m)) {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel);
        } else {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel_un);
        }
    }

    public void O0() {
        TemplatePendantAdapter templatePendantAdapter = this.s;
        if (templatePendantAdapter != null) {
            templatePendantAdapter.notifyDataSetChanged();
        }
    }

    public void P0() {
        if (this.s != null) {
            this.tvBgName.postDelayed(new c(), 100L);
        }
    }

    public void Q0(PendantCustomEntity pendantCustomEntity) {
        String str;
        String transitionsSel;
        if (pendantCustomEntity == null) {
            this.flNoSelTransitionsContainer.setVisibility(0);
            this.llSelTransitionsContainer.setVisibility(8);
            return;
        }
        this.flNoSelTransitionsContainer.setVisibility(8);
        this.llSelTransitionsContainer.setVisibility(0);
        glide.w_.a.m.a.f("testxxx", "relevancePendantBean.getTransitionsSel()=" + pendantCustomEntity.getTransitionsSel() + "relevancePendantBean.getPendantName()=" + pendantCustomEntity.getPendantName());
        StringBuilder sb = new StringBuilder();
        sb.append("名称：");
        sb.append(pendantCustomEntity.getPendantName());
        String sb2 = sb.toString();
        String str2 = pendantCustomEntity.getIsVideo() ? "/类型：视频" : "/类型：图片";
        String str3 = pendantCustomEntity.getIsPickGreen() ? pendantCustomEntity.getKtColorType() == 0 ? "/抠绿" : pendantCustomEntity.getKtColorType() == 1 ? "/抠蓝" : "/抠红" : "/不抠图";
        String str4 = "/延时" + (((float) pendantCustomEntity.getDelayShowTime()) / 1000.0f) + "秒出现";
        int alphaUse = (int) ((pendantCustomEntity.getAlphaUse() / 100.0f) * 100.0f);
        if (alphaUse < 0) {
            alphaUse = 0;
        }
        String str5 = "/透明度" + alphaUse + "%";
        String str6 = "/动画类型：";
        if (pendantCustomEntity.getIsOpenVoice()) {
            str = "/声音已开：音量" + pendantCustomEntity.getVoiceNum();
        } else {
            str = "/声音已关";
        }
        if (this.B != null) {
            String str7 = "全局动画:";
            if (TextUtils.equals(pendantCustomEntity.getTransitionsSel(), "no_animation")) {
                ZbSettingConfig zbSettingConfig = this.B;
                if (zbSettingConfig != null) {
                    transitionsSel = zbSettingConfig.getSelPendantTransitions();
                    this.B.getPendantTransitionsTime();
                } else {
                    transitionsSel = "no_animation";
                }
            } else {
                transitionsSel = pendantCustomEntity.getTransitionsSel();
                pendantCustomEntity.getTransitionsTime();
                str7 = "本场动画:";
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
                    String str8 = str7 + "逐渐缩小";
                    str6 = "/动画类型：逐渐缩小";
                    break;
                case 1:
                    String str9 = str7 + "从上进入";
                    str6 = "/动画类型：从上进入";
                    break;
                case 2:
                    String str10 = str7 + "从下进入";
                    str6 = "/动画类型：从下进入";
                    break;
                case 3:
                    String str11 = str7 + "无效果";
                    str6 = "/动画类型：无效果";
                    break;
                case 4:
                    String str12 = str7 + "从右进入";
                    str6 = "/动画类型：从右进入";
                    break;
                case 5:
                    String str13 = str7 + "淡入";
                    str6 = "/动画类型：淡入";
                    break;
                case 6:
                    String str14 = str7 + "逐渐放大";
                    str6 = "/动画类型：逐渐放大";
                    break;
                case 7:
                    String str15 = str7 + "从左进入";
                    str6 = "/动画类型：从左进入";
                    break;
            }
            String str16 = "";
            if (pendantCustomEntity.getIsVideo()) {
                int playType = pendantCustomEntity.getPlayType();
                if (playType == 1) {
                    str16 = "/一直循环";
                } else if (playType == 2) {
                    str16 = "/播完暂停";
                } else if (playType == 3) {
                    str16 = "/播完隐藏";
                }
            } else {
                str = "";
            }
            this.tvInfo.setText(sb2 + str2 + str3 + str4 + str5 + str16 + str + str6);
        }
    }

    public final void R0(boolean z) {
        String w = glide.r_.a.n.d.w(this.n.getFollowInfo(), this.m, z ? 1 : 0);
        if (!TextUtils.isEmpty(w)) {
            this.n.setFollowInfo(w);
            s.i().F(this.n);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
        glide.r_.a.n.d.q(this.n.getFollowInfo());
        if (glide.r_.a.n.d.u(this.m)) {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel);
        } else {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel_un);
        }
        PendantView pendantView = this.k;
        if (pendantView != null) {
            pendantView.Q();
        }
    }

    public void S0(l lVar) {
        this.o = lVar;
    }

    public void T0(PendantTierBean pendantTierBean) {
        if (pendantTierBean == null) {
            return;
        }
        this.viewNoPermission.setVisibility(8);
        this.tvTy.setVisibility(8);
        int i2 = 0;
        if (glide.w_.a.b.b.f416f) {
            if (!glide.w_.a.b.b.x()) {
                String tierName = pendantTierBean.getTierName();
                if (glide.w_.a.b.b.p()) {
                    if ("UVW".contains(tierName)) {
                        this.tvTy.setVisibility(0);
                        this.tvTy.setText("SVIP功能，限时体验中");
                    }
                } else if (pendantTierBean.isPendant()) {
                    this.tvTy.setVisibility(0);
                    this.tvTy.setText("SVIP功能，限时体验中");
                }
            }
        } else if (!glide.w_.a.b.b.x()) {
            String tierName2 = pendantTierBean.getTierName();
            if (glide.w_.a.b.b.p()) {
                if ("UVW".contains(tierName2)) {
                    this.tvTy.setVisibility(0);
                    this.tvTy.setText("SVIP功能，限时体验已到期");
                    this.viewNoPermission.setVisibility(0);
                }
            } else if (pendantTierBean.isPendant()) {
                this.tvTy.setVisibility(0);
                this.tvTy.setText("SVIP功能，限时体验已到期");
                this.viewNoPermission.setVisibility(0);
            }
        }
        if (glide.w_.a.b.b.o()) {
            List<String> d2 = d0.d(this.n.getTierRelation());
            String str = "";
            boolean z = false;
            while (i2 < d2.size()) {
                String str2 = d2.get(i2);
                if (TextUtils.equals(str2, "B")) {
                    z = true;
                }
                if (TextUtils.equals("P", str2)) {
                    str = i2 == d2.size() - 1 ? d2.get(d2.size() - 2) : d2.get(i2 + 1);
                }
                i2++;
            }
            if (z) {
                if (TextUtils.equals(this.m, "B")) {
                    this.tvTy.setVisibility(8);
                    this.viewNoPermission.setVisibility(8);
                    return;
                }
                return;
            }
            if (TextUtils.equals(this.m, str)) {
                this.tvTy.setVisibility(8);
                this.viewNoPermission.setVisibility(8);
            }
        }
    }

    public void U0(PendantView pendantView) {
        this.k = pendantView;
        this.C.r0(pendantView);
    }

    public void V0(BgBean bgBean) {
        this.n = bgBean;
    }

    public void W0(TemplateEntity templateEntity, int i2) {
        this.p = templateEntity;
        this.q = i2;
    }

    public void X0(boolean z, String str) {
        if (TextUtils.equals(this.m, str)) {
            if (z) {
                this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel);
                this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_show);
                this.tvHideShowTire.setText("显示中");
                TemplatePendantAdapter templatePendantAdapter = this.s;
                if (templatePendantAdapter != null) {
                    templatePendantAdapter.e("已选中");
                    this.s.notifyDataSetChanged();
                    return;
                }
                return;
            }
            this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel_un);
            this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_hide);
            this.tvHideShowTire.setText("隐藏中");
            TemplatePendantAdapter templatePendantAdapter2 = this.s;
            if (templatePendantAdapter2 != null) {
                templatePendantAdapter2.e("已隐藏");
                this.s.notifyDataSetChanged();
            }
        }
    }

    public void Y0(BgBean bgBean, String str, PendantCustomEntity pendantCustomEntity) {
        glide.w_.a.m.a.b("aacc", "setTierPendant:");
        this.tvSelDefault.setText("请选择" + d0.a(str) + "默认展示挂件");
        this.m = str;
        this.l = pendantCustomEntity;
        this.n = bgBean;
        this.t.clear();
        this.v.clear();
        for (BgBean.RelevancePendantBean relevancePendantBean : this.n.getRelevancePendantBeanList()) {
            if (TextUtils.equals(relevancePendantBean.getTier(), str)) {
                this.t.add(relevancePendantBean);
                this.v.add(relevancePendantBean);
            }
        }
        this.s.notifyDataSetChanged();
        this.u.notifyDataSetChanged();
        if (this.t.size() == 0) {
            this.llNoData.setVisibility(0);
            this.llSelTransitionsContainer.setVisibility(8);
            this.flNoSelTransitionsContainer.setVisibility(8);
        } else {
            this.llNoData.setVisibility(8);
            Q0(this.l);
            this.viewFrame.setVisibility(0);
            Z0();
        }
        this.tvBgName.setText(bgBean.getBgName());
        this.tvPendantName.setText(d0.b(str) + "未使用挂件");
        if (pendantCustomEntity != null) {
            this.tvPendantName.setText(d0.b(str) + pendantCustomEntity.getPendantName());
        }
        this.C.s0(this.p, this.n);
        this.C.u0(str, this.l);
        if (glide.r_.a.n.d.u(str)) {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel);
        } else {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel_un);
        }
        X0(glide.r_.a.n.d.k(this.n.getPendantTierShowHideInfo(), str), str);
    }

    public final synchronized void Z0() {
    }

    public void a0() {
        super.a0();
        Z0();
        this.ivFollowVipTag.setVisibility(0);
        this.ivGjAnimVipTag.setVisibility(0);
        if (!glide.w_.a.b.b.s()) {
            this.ivFollowVipTag.setVisibility(0);
            this.ivGjAnimVipTag.setVisibility(0);
        }
        if (this.t.size() <= 1 || !glide.w_.a.m.i.a("is_show_yj_jc") || glide.w_.a.m.i.a("is_show_gj_move")) {
            return;
        }
        GuideShowPop3 guideShowPop3 = new GuideShowPop3(i());
        guideShowPop3.e0(this.t.get(1));
        guideShowPop3.a0();
        glide.w_.a.m.i.j("is_show_gj_move", true);
    }

    public void a1() {
    }

    public View b() {
        View e2 = e(R.layout.pop_tier_pendant_relevance);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
        a1();
        AnimatorSet animatorSet = this.A;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.A = null;
        }
    }

    public void g(boolean z) {
        super.g(z);
        q.a.a.c.c().r(this);
        glide.r_.a.n.d.s = false;
    }

    @OnClick({R.id.ll_follow, R.id.ll_add_gl_gj, R.id.tv_fold, R.id.tv_close_manege, R.id.ll_hide_show_tire, R.id.view_no_permission, R.id.tv_gj_qp, R.id.tv_setting, R.id.tv_change_gj_name, R.id.tv_change_gj_position, R.id.tv_btn_locus_anim, R.id.tv_gj_del})
    public void onClick(View view) {
        l lVar;
        l lVar2;
        l lVar3;
        switch (view.getId()) {
            case R.id.ll_add_gl_gj /* 2131362944 */:
                D0();
                return;
            case R.id.ll_follow /* 2131363124 */:
                if (!(!glide.r_.a.n.d.u(this.m))) {
                    R0(false);
                    glide.w_.a.m.b.f("已取消本层挂件跟随人像");
                    return;
                } else {
                    if (!glide.w_.a.b.b.s()) {
                        glide.r_.a.g.e.d(glide.r_.a.g.e.b0);
                        return;
                    }
                    TipPop tipPop = new TipPop(i());
                    tipPop.q0("挂件跟随人像的联动设置");
                    tipPop.l0("您确认跟随后 本层的挂件 会跟随人像 的位置和大小一起变化。\n\n常用于设计 人的行动道具或出场特效，比如 天使的翅膀，飞毯、风火轮等。\n\n当人像移动或有人像动画或飞行轨迹 时产生效果。");
                    tipPop.i0("跟随人像联动");
                    tipPop.t0(2.0f);
                    tipPop.p0(new b());
                    tipPop.a0();
                    return;
                }
            case R.id.ll_hide_show_tire /* 2131363167 */:
                l lVar4 = this.o;
                if (lVar4 != null) {
                    lVar4.c(this.m, true);
                    return;
                }
                return;
            case R.id.tv_btn_locus_anim /* 2131364477 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.c0);
                    return;
                }
                if (!glide.r_.a.n.d.k(this.n.getPendantTierShowHideInfo(), this.m) && (lVar = this.o) != null) {
                    lVar.c(this.m, false);
                }
                y yVar = new y(8);
                yVar.h(this.m);
                q.a.a.c.c().l(yVar);
                f();
                return;
            case R.id.tv_change_gj_name /* 2131364589 */:
                PendantCustomEntity pendantCustomEntity = this.l;
                if (pendantCustomEntity != null) {
                    E0(pendantCustomEntity.getId().longValue(), 1);
                    return;
                }
                return;
            case R.id.tv_change_gj_position /* 2131364590 */:
                PendantCustomEntity pendantCustomEntity2 = this.l;
                if (pendantCustomEntity2 != null) {
                    E0(pendantCustomEntity2.getId().longValue(), 2);
                    return;
                }
                return;
            case R.id.tv_close_manege /* 2131364620 */:
                if (this.z) {
                    this.llPendantManager.setVisibility(8);
                    this.llPendantShow.setVisibility(0);
                    return;
                }
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_gj_del /* 2131364832 */:
                TipPop tipPop2 = new TipPop(i());
                tipPop2.l0("是否确认移除该关联挂件？");
                tipPop2.p0(new k());
                tipPop2.a0();
                return;
            case R.id.tv_gj_qp /* 2131364837 */:
                if (this.l == null || this.k == null) {
                    return;
                }
                if (!glide.r_.a.n.d.k(this.n.getPendantTierShowHideInfo(), this.m) && (lVar2 = this.o) != null) {
                    lVar2.c(this.m, false);
                }
                this.k.n((BgBean.RelevancePendantBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.l), BgBean.RelevancePendantBean.class));
                return;
            case R.id.tv_setting /* 2131365353 */:
                this.C = new TierPendantSettingPop(i(), this.B);
                if (!glide.r_.a.n.d.k(this.n.getPendantTierShowHideInfo(), this.m) && (lVar3 = this.o) != null) {
                    lVar3.c(this.m, false);
                }
                this.C.p0(new i(this));
                this.C.r0(this.k);
                this.C.s0(this.p, this.n);
                this.C.u0(this.m, this.l);
                this.C.S(new j());
                this.C.a0();
                q.a.a.c.c().l(new o(0));
                f();
                return;
            case R.id.view_no_permission /* 2131365783 */:
                glide.r_.a.g.e.n("多层体验");
                return;
            default:
                return;
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tierPendantChangeEvent(a0 a0Var) {
        List<BgBean.RelevancePendantBean> list;
        TextView textView;
        if (a0Var == null || (list = this.t) == null || list.size() <= 0 || this.r > this.t.size() - 1) {
            return;
        }
        PendantCustomEntity a2 = a0Var.a();
        BgBean.RelevancePendantBean relevancePendantBean = this.t.get(this.r);
        if (a2.getId().longValue() == relevancePendantBean.getId() && relevancePendantBean.isVideo() && (textView = (TextView) this.s.getViewByPosition(this.r, 2131365518)) != null) {
            textView.setText(a0Var.b() + "秒");
        }
    }
}
