package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TierBgSelAdapter;
import com.luxin.yichuang.adapter.TierQgSelAdapter;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.AddThemeBgActivity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.f0;
import glide.r_.a.d.p;
import glide.r_.a.d.q0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.e0;
import glide.r_.a.p.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierQgBgSelPop extends BasePopupWindow {

    @BindView(R.id.fl_bg_bottom)
    public FrameLayout flBgBottom;

    @BindView(R.id.iv_loop_vip_tag)
    public ImageView ivLoopVipTag;

    @BindView(R.id.iv_vip_mark_fz)
    public ImageView ivVipMarkFz;

    @BindView(R.id.iv_vip_mark_tcq)
    public ImageView ivVipMarkTcq;

    @BindView(R.id.iv_vip_mark_th)
    public ImageView ivVipMarkTh;
    public final TierBgSelAdapter k;
    public final TierQgSelAdapter l;

    @BindView(R.id.ll_add_bg)
    public LinearLayout llAddBg;

    @BindView(R.id.ll_add_del)
    public LinearLayout llAddDel;

    @BindView(R.id.ll_bg)
    public LinearLayout llBg;

    @BindView(2131363080)
    public LinearLayout llContent;

    @BindView(R.id.ll_edit_content)
    public LinearLayout llEditContent;

    @BindView(R.id.ll_no_data)
    public LinearLayout llNoData;

    @BindView(R.id.ll_qg)
    public LinearLayout llQg;

    @BindView(R.id.ll_qg_show_loop_set)
    public LinearLayout llQgShowLoopSet;
    public final List<BgBean> m;
    public final List<BgBean.ProductBean> n;
    public String o;
    public String p;
    public String q;
    public TemplateEntity r;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;

    @BindView(R.id.rv_bg)
    public RecyclerView rvBg;

    @BindView(R.id.rv_qg)
    public RecyclerView rvQg;
    public boolean s;

    @BindView(R.id.switch_portrait)
    public Switch switchPortrait;

    @BindView(R.id.switch_portrait_loop)
    public Switch switchPortraitLoop;

    @BindView(R.id.switch_yan_bo)
    public Switch switchYanBo;
    public m t;

    @BindView(R.id.tv_add_bg_index)
    public TextView tvAddBgIndex;

    @BindView(R.id.tv_bg_name)
    public TextView tvBgName;

    @BindView(R.id.tv_btn_bg_voice_setting)
    public TextView tvBtnBgVoiceSetting;

    @BindView(R.id.tv_edit_bg_tcq)
    public TextView tvEditBgTcq;

    @BindView(R.id.tv_fold)
    public TextView tvFold;

    @BindView(R.id.tv_theme_auto_play_state)
    public TextView tvThemeAutoPlayState;

    @BindView(R.id.tv_tier_name)
    public TextView tvTierName;

    @BindView(R.id.tv_ty)
    public TextView tvTy;
    public ZbSettingConfig u;
    public int v;

    @BindView(R.id.view_no_permission)
    public View viewNoPermission;
    public int w;
    public int x;
    public long y;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;
        public final /* synthetic */ BgBean b;

        /* renamed from: com.luxin.yichuang.pop.TierQgBgSelPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0026a extends TypeToken<List<BgBean>> {
            public C0026a(a aVar) {
            }
        }

        public a(InputMarqueeDialog inputMarqueeDialog, BgBean bgBean) {
            this.a = inputMarqueeDialog;
            this.b = bgBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("场景名不能为空");
                return;
            }
            if (!(!a.equals(this.b.getBgName()))) {
                glide.w_.a.m.b.f("场景名未修改");
                return;
            }
            if (TierQgBgSelPop.this.H0(a)) {
                glide.w_.a.m.b.f("该场景名已经存在");
                return;
            }
            TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
            List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0026a(this).getType());
            BgBean bgBean = null;
            int i = 0;
            Iterator<BgBean> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean next = it.next();
                if (next.getBgPath().equals(this.b.getBgPath()) && next.getCreteTime() == this.b.getCreteTime()) {
                    next.setBgName(a);
                    bgBean = next;
                    break;
                }
                i++;
            }
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            TierQgBgSelPop.this.r = B;
            s.i().H(B);
            TierQgBgSelPop.this.m.clear();
            TierQgBgSelPop.this.m.addAll(list);
            TierQgBgSelPop.this.k.d();
            q0 q0Var = new q0();
            q0Var.h(TierQgBgSelPop.this.r);
            q0Var.e(1);
            q0Var.f(TierQgBgSelPop.this.k.c());
            q.a.a.c.c().l(q0Var);
            TierQgBgSelPop tierQgBgSelPop = TierQgBgSelPop.this;
            tierQgBgSelPop.L0(tierQgBgSelPop.r, list, bgBean, i);
            if (TierQgBgSelPop.this.t != null) {
                TierQgBgSelPop.this.t.b(bgBean);
            }
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BasePopupWindow.d {
        public final /* synthetic */ int a;
        public final /* synthetic */ BgBean b;

        public b(int i, BgBean bgBean) {
            this.a = i;
            this.b = bgBean;
        }

        public void onDismiss() {
            TierQgBgSelPop.this.rlRootView.setVisibility(0);
            if (this.a != this.b.getKtMode()) {
                TierQgBgSelPop.this.k.notifyItemChanged(TierQgBgSelPop.this.k.c());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c(TierQgBgSelPop tierQgBgSelPop) {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.a.a.c.c().l(new glide.r_.a.d.k(111));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public d(TierQgBgSelPop tierQgBgSelPop) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                q.a.a.c.c().l(new glide.r_.a.d.k(111));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements CompoundButton.OnCheckedChangeListener {
        public e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.o()) {
                    glide.r_.a.g.e.b();
                    TierQgBgSelPop.this.switchPortraitLoop.setChecked(false);
                    return;
                }
                if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
                    TierQgBgSelPop.this.r.setTemplateCarouselSwitch(z);
                    s.i().H(TierQgBgSelPop.this.r);
                }
                TierQgBgSelPop.this.tvThemeAutoPlayState.setText(z ? "已打开" : "已关闭");
                q0 q0Var = new q0();
                q0Var.h(TierQgBgSelPop.this.r);
                q0Var.e(5);
                q.a.a.c.c().l(q0Var);
                q.a.a.c.c().l(new glide.r_.a.d.k(320));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements CompoundButton.OnCheckedChangeListener {
        public f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
                B.setIsYanBo(z);
                s.i().H(B);
                TierQgBgSelPop.this.r = B;
                q0 q0Var = new q0();
                q0Var.h(TierQgBgSelPop.this.r);
                q0Var.e(4);
                q.a.a.c.c().l(q0Var);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.b {
        public g() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            BgBean bgBean = (BgBean) TierQgBgSelPop.this.k.getItem(i);
            int id = view.getId();
            if (id != 2131361957) {
                if (id != 2131364374) {
                    return;
                }
                TierQgBgSelPop.this.D0(bgBean);
                return;
            }
            if (TierQgBgSelPop.this.k.c() != i) {
                BgBean bgBean2 = (BgBean) TierQgBgSelPop.this.k.getItem(i);
                if (bgBean2.isProtect()) {
                    glide.w_.a.m.b.e(z.c(bgBean2));
                    return;
                }
                if (TextUtils.isEmpty(TierQgBgSelPop.this.o)) {
                    TierQgBgSelPop.this.o = "新增场景组";
                }
                TierQgBgSelPop.this.p = "属于：" + TierQgBgSelPop.this.o;
                TierQgBgSelPop tierQgBgSelPop = TierQgBgSelPop.this;
                tierQgBgSelPop.tvTierName.setText(tierQgBgSelPop.p);
                glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
                kVar.f(8);
                kVar.g(true);
                kVar.e(glide.w_.a.m.f.c().toJson(bgBean2));
                q.a.a.c.c().l(kVar);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public final /* synthetic */ BgBean.ProductBean a;

            /* renamed from: com.luxin.yichuang.pop.TierQgBgSelPop$h$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0027a extends TypeToken<List<BgBean>> {
                public C0027a(a aVar) {
                }
            }

            public a(BgBean.ProductBean productBean) {
                this.a = productBean;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0027a(this).getType());
                BgBean bgBean = (BgBean) list.get(TierQgBgSelPop.this.k.c());
                TierQgBgSelPop.this.n.remove(this.a);
                TierQgBgSelPop.this.l.notifyDataSetChanged();
                f0 f0Var = new f0();
                f0Var.f(this.a.getProductPath());
                q.a.a.c.c().l(f0Var);
                bgBean.setProductBeanList(TierQgBgSelPop.this.n);
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                TierQgBgSelPop.this.m.clear();
                TierQgBgSelPop.this.m.addAll(list);
                TierQgBgSelPop.this.r = B;
                s.i().H(B);
                if (TierQgBgSelPop.this.l.c() != null && TierQgBgSelPop.this.l.c().getCreteTime() == this.a.getCreteTime()) {
                    int b = TierQgBgSelPop.this.l.b();
                    if (TierQgBgSelPop.this.n.size() == b) {
                        b--;
                    }
                    TierQgBgSelPop.this.l.d(TierQgBgSelPop.this.n.size() > 0 ? (BgBean.ProductBean) TierQgBgSelPop.this.n.get(b) : null);
                }
                q0 q0Var = new q0();
                q0Var.h(TierQgBgSelPop.this.r);
                q0Var.g(TierQgBgSelPop.this.l.b());
                q0Var.e(2);
                q.a.a.c.c().l(q0Var);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public h() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            BgBean.ProductBean productBean = (BgBean.ProductBean) TierQgBgSelPop.this.l.getItem(i);
            int id = view.getId();
            if (id != 2131361957) {
                if (id != 2131364374) {
                    return;
                }
                TipPop tipPop = new TipPop(TierQgBgSelPop.this.i());
                tipPop.i0("移除");
                tipPop.l0("是否要移除此前景？");
                tipPop.p0(new a(productBean));
                tipPop.a0();
                return;
            }
            if (LmZbActivity.Z1) {
                BgBean.ProductBean productBean2 = (BgBean.ProductBean) TierQgBgSelPop.this.l.getItem(i);
                TierQgBgSelPop.this.l.d(productBean2);
                TierQgBgSelPop.this.q = "前景层";
                TierQgBgSelPop tierQgBgSelPop = TierQgBgSelPop.this;
                tierQgBgSelPop.tvTierName.setText(tierQgBgSelPop.q);
                glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
                kVar.f(9);
                kVar.e(glide.w_.a.m.f.c().toJson(productBean2));
                q.a.a.c.c().l(kVar);
                return;
            }
            if (TierQgBgSelPop.this.l.b() != i) {
                BgBean.ProductBean productBean3 = (BgBean.ProductBean) TierQgBgSelPop.this.l.getItem(i);
                TierQgBgSelPop.this.l.d(productBean3);
                TierQgBgSelPop.this.q = "前景层";
                TierQgBgSelPop tierQgBgSelPop2 = TierQgBgSelPop.this;
                tierQgBgSelPop2.tvTierName.setText(tierQgBgSelPop2.q);
                glide.r_.a.d.k kVar2 = new glide.r_.a.d.k(-1);
                kVar2.f(9);
                kVar2.e(glide.w_.a.m.f.c().toJson(productBean3));
                q.a.a.c.c().l(kVar2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements RecycleItemTouchHelper2.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(i iVar) {
            }
        }

        public i() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            TierQgBgSelPop.this.w = i2;
            TierQgBgSelPop.this.k.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + TierQgBgSelPop.this.v + ",mRvToPosition:" + TierQgBgSelPop.this.w);
            if (TierQgBgSelPop.this.v != TierQgBgSelPop.this.w) {
                BgBean bgBean = (BgBean) TierQgBgSelPop.this.k.getItem(TierQgBgSelPop.this.v);
                if (bgBean == null) {
                    return;
                }
                TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                Iterator it = new ArrayList(list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean bgBean2 = (BgBean) it.next();
                    if (bgBean2.getBgPath().equals(bgBean.getBgPath()) && bgBean2.getCreteTime() == bgBean.getCreteTime()) {
                        list.remove(bgBean2);
                        list.add(TierQgBgSelPop.this.w, bgBean2);
                        break;
                    }
                }
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                TierQgBgSelPop.this.r = B;
                s.i().H(B);
                TierQgBgSelPop.this.m.clear();
                TierQgBgSelPop.this.m.addAll(list);
                TierQgBgSelPop.this.k.e();
                if (TierQgBgSelPop.this.x != TierQgBgSelPop.this.k.c()) {
                    TierQgBgSelPop tierQgBgSelPop = TierQgBgSelPop.this;
                    tierQgBgSelPop.x = tierQgBgSelPop.k.c();
                    TierQgBgSelPop.this.k.g(TierQgBgSelPop.this.x, (BgBean) TierQgBgSelPop.this.m.get(TierQgBgSelPop.this.x));
                    if (TierQgBgSelPop.this.t != null) {
                        TierQgBgSelPop.this.t.a(TierQgBgSelPop.this.x);
                    }
                    q0 q0Var = new q0();
                    q0Var.h(TierQgBgSelPop.this.r);
                    q0Var.e(1);
                    q0Var.f(TierQgBgSelPop.this.k.c());
                    q.a.a.c.c().l(q0Var);
                    q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                }
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TierQgBgSelPop.this.i(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TierQgBgSelPop.this.v = viewHolder.getAdapterPosition();
                TierQgBgSelPop tierQgBgSelPop = TierQgBgSelPop.this;
                tierQgBgSelPop.w = tierQgBgSelPop.v;
                TierQgBgSelPop tierQgBgSelPop2 = TierQgBgSelPop.this;
                tierQgBgSelPop2.x = tierQgBgSelPop2.k.c();
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + TierQgBgSelPop.this.v + ",mRvToPosition:" + TierQgBgSelPop.this.w);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public final /* synthetic */ BgBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(j jVar) {
            }
        }

        public j(BgBean bgBean) {
            this.a = bgBean;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
            if (B == null) {
                return;
            }
            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
            Iterator it = new ArrayList(list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean bgBean = (BgBean) it.next();
                if (bgBean.getBgPath().equals(this.a.getBgPath()) && bgBean.getCreteTime() == this.a.getCreteTime()) {
                    list.remove(bgBean);
                    if (glide.r_.a.n.c.m(bgBean.getBgPath())) {
                        glide.w_.a.m.e.e(bgBean.getBgPath());
                    }
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        if (glide.r_.a.n.c.m(productBean.getProductPath())) {
                            glide.w_.a.m.e.e(productBean.getProductPath());
                        }
                    }
                }
            }
            glide.w_.a.m.a.b("aatt", "mBgBeanList.size():" + TierQgBgSelPop.this.m.size());
            TierQgBgSelPop.this.m.remove(this.a);
            TierQgBgSelPop.this.k.d();
            glide.w_.a.m.a.b("aatt", "mBgBeanList.size():" + TierQgBgSelPop.this.m.size());
            if (TierQgBgSelPop.this.k.b().getCreteTime() == this.a.getCreteTime()) {
                int c = TierQgBgSelPop.this.k.c();
                if (TierQgBgSelPop.this.m.size() == c) {
                    c--;
                }
                TierQgBgSelPop.this.k.g(c, (BgBean) TierQgBgSelPop.this.m.get(c));
            }
            B.setTemplateCoverPath(((BgBean) list.get(0)).getBgPath());
            B.setTemplateThumbnailUrl("");
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            TierQgBgSelPop.this.r = B;
            s.i().H(B);
            q0 q0Var = new q0();
            q0Var.h(TierQgBgSelPop.this.r);
            q0Var.e(1);
            q0Var.f(TierQgBgSelPop.this.k.c());
            q.a.a.c.c().l(q0Var);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.r_.a.f.b {
        public k() {
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (z || glide.w_.a.b.b.o()) {
                TierQgBgSelPop.this.A0(true);
            } else {
                glide.r_.a.g.e.i();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;
        public final /* synthetic */ int b;
        public final /* synthetic */ BgBean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(l lVar) {
            }
        }

        public l(InputMarqueeDialog inputMarqueeDialog, int i, BgBean bgBean) {
            this.a = inputMarqueeDialog;
            this.b = i;
            this.c = bgBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int c = this.a.c();
            if (!(this.b != c)) {
                this.a.dismiss();
                return;
            }
            TemplateEntity B = s.i().B(TierQgBgSelPop.this.r.getId());
            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
            Iterator it = new ArrayList(list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean bgBean = (BgBean) it.next();
                if (bgBean.getBgPath().equals(this.c.getBgPath()) && bgBean.getCreteTime() == this.c.getCreteTime()) {
                    list.remove(bgBean);
                    list.add(c, bgBean);
                    break;
                }
            }
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            TierQgBgSelPop.this.r = B;
            s.i().H(B);
            TierQgBgSelPop.this.m.clear();
            TierQgBgSelPop.this.m.addAll(list);
            TierQgBgSelPop.this.k.g(c, (BgBean) TierQgBgSelPop.this.m.get(c));
            if (TierQgBgSelPop.this.t != null) {
                TierQgBgSelPop.this.t.a(c);
            }
            q0 q0Var = new q0();
            q0Var.h(TierQgBgSelPop.this.r);
            q0Var.e(1);
            q0Var.f(TierQgBgSelPop.this.k.c());
            q.a.a.c.c().l(q0Var);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            glide.w_.a.m.b.f("位置调整成功");
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface m {
        void a(int i);

        void b(BgBean bgBean);
    }

    public TierQgBgSelPop(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.n = arrayList2;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.switchPortrait.setOnCheckedChangeListener(new d(this));
        this.switchPortraitLoop.setOnCheckedChangeListener(new e());
        this.switchYanBo.setOnCheckedChangeListener(new f());
        this.rvBg.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TierBgSelAdapter tierBgSelAdapter = new TierBgSelAdapter(arrayList);
        this.k = tierBgSelAdapter;
        tierBgSelAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.tv_bg_delete});
        tierBgSelAdapter.setOnItemChildClickListener(new g());
        this.rvBg.setAdapter(tierBgSelAdapter);
        F0();
        this.rvQg.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TierQgSelAdapter tierQgSelAdapter = new TierQgSelAdapter(arrayList2);
        this.l = tierQgSelAdapter;
        tierQgSelAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.tv_bg_edit, R.id.tv_bg_delete});
        tierQgSelAdapter.setOnItemChildClickListener(new h());
        this.rvQg.setAdapter(tierQgSelAdapter);
        if (glide.w_.a.m.i.b("is_zk_bg_edit", true)) {
            this.llEditContent.setVisibility(0);
            glide.w_.a.m.i.j("is_zk_bg_edit", true);
        } else {
            this.llEditContent.setVisibility(8);
            glide.w_.a.m.i.j("is_zk_bg_edit", false);
        }
    }

    public static boolean I0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public final void A0(boolean z) {
        if (this.m.size() >= 100) {
            glide.w_.a.m.b.e("当前场景组的场景已经超过100个，请创建新的场景组添加");
            return;
        }
        glide.w_.a.h.c.c(true, false, true);
        glide.w_.a.h.c.d = 100;
        glide.r_.a.n.c.n(1);
        glide.r_.a.n.c.s(this.k.c());
        glide.r_.a.n.c.j = z;
        AddThemeBgActivity.n0(i(), this.r);
    }

    public final void B0() {
    }

    public final void C0(BgBean bgBean) {
        String bgName = bgBean.getBgName();
        if (TextUtils.isEmpty(bgName)) {
            bgName = "复制场景";
            bgBean.setBgName("复制场景");
        }
        Iterator<BgBean> it = this.m.iterator();
        while (it.hasNext()) {
            if (bgName.equals(it.next().getBgName())) {
                char[] charArray = bgName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!I0(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                String sb2 = sb.toString();
                glide.w_.a.m.a.b("aaae", "number:" + sb2);
                if (TextUtils.isEmpty(sb2)) {
                    bgBean.setBgName(bgName + "1");
                } else {
                    String sb3 = sb.reverse().toString();
                    String replace = bgName.replace(sb3, "");
                    glide.w_.a.m.a.b("aaae", "number:" + sb3);
                    glide.w_.a.m.a.b("aaae", "startName:" + replace);
                    bgBean.setBgName(replace + (Integer.parseInt(sb3) + 1));
                }
                C0(bgBean);
                return;
            }
        }
    }

    public final void D0(BgBean bgBean) {
        if (bgBean == null) {
            return;
        }
        if (this.m.size() <= 1) {
            glide.w_.a.m.b.e("请最少保留一个场景");
            return;
        }
        TipPop tipPop = new TipPop(i());
        tipPop.i0("移除");
        String str = "请确认是否需要移除“" + bgBean.getBgName() + "”及场景图层中的人像、挂件、前景";
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#7E51FF")), str.indexOf("“"), str.indexOf("”") + 1, 17);
        tipPop.l0(spannableString);
        tipPop.p0(new j(bgBean));
        tipPop.a0();
    }

    public final void E0(List<BgBean> list) {
        ArrayList arrayList = new ArrayList();
        for (BgBean bgBean : list) {
            arrayList.add(bgBean.getBgPath());
            Iterator<BgBean.ProductBean> it = bgBean.getProductBeanList().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getProductPath());
            }
        }
        for (String str : glide.r_.a.n.c.g) {
            if (!arrayList.contains(str)) {
                glide.w_.a.m.e.e(str);
            }
        }
    }

    public final void F0() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new i())).attachToRecyclerView(this.rvBg);
    }

    public final boolean G0() {
        if (System.currentTimeMillis() - this.y < 500) {
            return true;
        }
        this.y = System.currentTimeMillis();
        return false;
    }

    public final boolean H0(String str) {
        Iterator<BgBean> it = this.m.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getBgName())) {
                return true;
            }
        }
        return false;
    }

    public void J0(boolean z) {
        this.s = z;
        this.llQg.setVisibility(8);
        this.llBg.setVisibility(8);
        if (z) {
            this.tvTierName.setText(this.p);
            this.llBg.setVisibility(0);
        } else {
            this.tvTierName.setText(this.q);
            this.llQg.setVisibility(0);
        }
        this.viewNoPermission.setVisibility(8);
        this.tvTy.setVisibility(8);
        if (this.llQg.getVisibility() != 0 || glide.w_.a.b.b.y()) {
            return;
        }
        this.tvTy.setVisibility(0);
        if (glide.w_.a.b.b.f416f) {
            this.tvTy.setText("SVIP功能，限时体验中");
        } else {
            this.viewNoPermission.setVisibility(0);
            this.tvTy.setText("SVIP功能，限时体验已到期");
        }
    }

    public void K0() {
        if (glide.w_.a.b.b.x() || glide.w_.a.b.b.f416f) {
            this.ivVipMarkTcq.setVisibility(0);
        } else {
            this.ivVipMarkTcq.setVisibility(0);
        }
        if (glide.w_.a.b.b.s()) {
            this.ivVipMarkFz.setVisibility(0);
        } else {
            this.ivVipMarkFz.setVisibility(0);
        }
        if (glide.w_.a.b.b.x()) {
            this.ivVipMarkTh.setVisibility(0);
        } else {
            this.ivVipMarkTh.setVisibility(0);
        }
    }

    public void L0(TemplateEntity templateEntity, List<BgBean> list, BgBean bgBean, int i2) {
        if (list.size() <= i2) {
            return;
        }
        glide.w_.a.m.a.b("aabb", "setBgData_selPosition:" + i2);
        glide.w_.a.m.a.b("aabb", "bgData.get(selPosition).getrXtransitionsSel():" + list.get(i2).getrXtransitionsSel());
        this.r = templateEntity;
        this.switchYanBo.setChecked(templateEntity.getFinalIsYanBo());
        this.o = templateEntity.getTemplateName();
        this.m.clear();
        this.m.addAll(list);
        if (TextUtils.isEmpty(this.o)) {
            this.o = "新增场景组";
        }
        String str = "1层-背景层 属于：" + this.o;
        this.p = str;
        if (this.s) {
            this.tvTierName.setText(str);
            this.tvBgName.setText(this.p);
        }
        if (this.u != null) {
            glide.w_.a.m.a.b("aaat", "setOpenKtGlCj");
            this.k.f(this.u.isOpenKtGlCj());
        }
        this.switchPortraitLoop.setChecked(this.r.getTemplateCarouselSwitch());
        this.k.g(i2, bgBean);
        this.rvBg.scrollToPosition(i2);
        this.tvAddBgIndex.setText("在[" + (i2 + 1) + "]前添加");
        this.tvEditBgTcq.setText(TextUtils.isEmpty(bgBean.getPromptContent()) ? "无提词" : "有提词");
        if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
            this.tvBtnBgVoiceSetting.setText(bgBean.isBgVoiceOpen() ? "有声音" : "无声音");
        } else {
            this.tvBtnBgVoiceSetting.setText("无声音");
        }
    }

    public void M0() {
        this.l.d(null);
        this.l.notifyDataSetChanged();
    }

    public void N0(m mVar) {
        this.t = mVar;
    }

    public void O0(ZbSettingConfig zbSettingConfig) {
        this.u = zbSettingConfig;
        this.switchPortrait.setChecked(zbSettingConfig.isOpenProduct());
    }

    public void P0() {
    }

    public void a0() {
        super.a0();
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        if (glide.w_.a.b.b.x() || glide.w_.a.b.b.f416f) {
            this.ivVipMarkTcq.setVisibility(0);
        } else {
            this.ivVipMarkTcq.setVisibility(0);
        }
        if (glide.w_.a.b.b.s()) {
            this.ivVipMarkFz.setVisibility(0);
        } else {
            this.ivVipMarkFz.setVisibility(0);
        }
        if (glide.w_.a.b.b.x()) {
            this.ivVipMarkTh.setVisibility(0);
        } else {
            this.ivVipMarkTh.setVisibility(0);
        }
        this.ivLoopVipTag.setVisibility(0);
        if (!glide.w_.a.b.b.w()) {
            this.ivLoopVipTag.setVisibility(0);
        }
        this.llAddDel.setVisibility(0);
        this.llAddBg.setVisibility(0);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void addImgRefreshEvent(glide.r_.a.d.c cVar) {
        if (glide.r_.a.n.c.d != null) {
            this.m.clear();
            this.m.addAll(glide.r_.a.n.c.d);
            this.k.d();
            TemplateEntity B = s.i().B(this.r.getId());
            B.setBgBeanJson(glide.w_.a.m.f.c().toJson(this.m));
            int c2 = this.k.c();
            BgBean bgBean = this.m.get(c2);
            int i2 = glide.r_.a.n.c.a;
            if (i2 == 1 || i2 == 3) {
                if (!TextUtils.isEmpty(B.getTemplateCoverPath()) && !B.getTemplateCoverPath().equals(this.m.get(0).getBgPath())) {
                    B.setTemplateThumbnailUrl("");
                }
                B.setTemplateCoverPath(this.m.get(0).getBgPath());
                q0 q0Var = new q0();
                q0Var.h(B);
                q0Var.e(1);
                if (glide.r_.a.n.c.a == 3) {
                    E0(this.m);
                    this.k.g(c2, bgBean);
                    q0Var.f(c2);
                } else {
                    this.k.d();
                    m mVar = this.t;
                    if (mVar != null) {
                        mVar.a(this.k.c());
                    }
                    if (glide.r_.a.n.c.j) {
                        q0Var.f(c2 - 1);
                    } else {
                        q0Var.f(this.m.size() - 1);
                    }
                }
                q.a.a.c.c().l(q0Var);
            }
            s.i().H(B);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            if (glide.r_.a.n.c.a == 2) {
                ArrayList arrayList = new ArrayList(bgBean.getProductBeanList());
                this.n.clear();
                this.n.addAll(arrayList);
                if (this.l.c() != null || this.n.size() <= 0) {
                    this.l.notifyDataSetChanged();
                } else {
                    this.l.d(this.n.get(0));
                }
                q0 q0Var2 = new q0();
                q0Var2.h(B);
                q0Var2.g(this.l.b());
                q0Var2.e(2);
                q.a.a.c.c().l(q0Var2);
                if (!this.switchPortrait.isChecked()) {
                    this.tvFold.postDelayed(new c(this), 300L);
                }
            }
            if (glide.r_.a.n.c.a == 4) {
                E0(this.m);
            }
            this.r = B;
        }
        glide.w_.a.m.a.b("aatt", "背景前景数据改变完成，清理配置数据");
        glide.r_.a.n.c.c();
    }

    public View b() {
        View e2 = e(R.layout.pop_tier_qg_bg_sel);
        ButterKnife.bind(this, e2);
        return e2;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void controllerCmdEvent(glide.r_.a.d.k kVar) {
        TemplateEntity B;
        if (kVar.a() != 351 || (B = s.i().B(this.r.getId())) == null) {
            return;
        }
        this.r = B;
        this.switchPortraitLoop.setChecked(B.getTemplateCarouselSwitch());
        if (this.r.getTemplateCarouselSwitch()) {
            glide.w_.a.m.b.f("退出图层编辑模式后场景自动换场景生效~");
        }
        q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
    }

    public void f() {
        super.f();
        P0();
        q.a.a.c.c().r(this);
        glide.w_.a.h.c.a();
        glide.r_.a.n.c.c();
    }

    @OnClick({R.id.tv_change_bg_fz, R.id.tv_btn_bg_voice_setting, R.id.tv_fold, R.id.ll_add_bg, R.id.tv_add_bg_index, R.id.ll_add_qg, R.id.tv_change_bg_path, R.id.tv_change_bg_position, R.id.tv_change_bg_name, R.id.tv_edit_bg_tcq, R.id.tv_bg_help, R.id.view_no_permission, R.id.tv_setting, R.id.tv_bg_del})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_add_bg /* 2131362938 */:
                if (s.i().p("") < glide.w_.a.b.b.k) {
                    A0(false);
                    return;
                } else if (glide.w_.a.b.b.s() || glide.w_.a.b.b.o()) {
                    A0(false);
                    return;
                } else {
                    glide.r_.a.g.e.i();
                    return;
                }
            case R.id.ll_add_qg /* 2131362946 */:
                B0();
                return;
            case R.id.tv_add_bg_index /* 2131364290 */:
                if (s.i().p("") >= glide.w_.a.b.b.k) {
                    glide.r_.a.h.c.b(new k());
                    return;
                } else {
                    A0(true);
                    return;
                }
            case R.id.tv_bg_del /* 2131364373 */:
                D0(this.k.b());
                return;
            case R.id.tv_bg_help /* 2131364376 */:
                glide.r_.a.p.h0.a.d((BaseActivity) i());
                return;
            case R.id.tv_btn_bg_voice_setting /* 2131364422 */:
                BgBean b2 = this.k.b();
                if (b2 == null) {
                    return;
                }
                if (glide.w_.a.m.e.v(b2.getBgPath())) {
                    new BgVoicePop(i(), b2).a0();
                    return;
                } else {
                    glide.w_.a.m.b.f("图片不能设置声音");
                    return;
                }
            case R.id.tv_change_bg_fz /* 2131364585 */:
                if (G0()) {
                    return;
                }
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.V);
                    return;
                }
                BgBean bgBean = (BgBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.k.b()), BgBean.class);
                if (bgBean == null) {
                    return;
                }
                File externalFilesDir = CommonApp.e().getExternalFilesDir("bg_file");
                File externalFilesDir2 = CommonApp.e().getExternalFilesDir("product_file");
                long currentTimeMillis = System.currentTimeMillis();
                String bgPath = bgBean.getBgPath();
                if (glide.r_.a.n.c.m(bgPath)) {
                    String[] split = bgBean.getBgPath().split("\\.");
                    bgPath = externalFilesDir + File.separator + currentTimeMillis + "." + split[split.length - 1];
                    glide.w_.a.m.e.x(new File(bgBean.getBgPath()), new File(bgPath));
                }
                int i2 = 1;
                for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                    String productPath = productBean.getProductPath();
                    if (glide.r_.a.n.c.m(productPath)) {
                        String[] split2 = productBean.getProductPath().split("\\.");
                        i2++;
                        currentTimeMillis += i2;
                        productPath = externalFilesDir2 + File.separator + currentTimeMillis + "." + split2[split2.length - 1];
                        glide.w_.a.m.e.x(new File(productBean.getProductPath()), new File(productPath));
                    }
                    productBean.setProductPath(productPath);
                    productBean.setCreteTime(currentTimeMillis);
                    productBean.setThemeId(this.r.getId().longValue());
                    productBean.setThemeName(this.r.getTemplateName());
                }
                bgBean.setBgPath(bgPath);
                bgBean.setBgOrder(2);
                bgBean.setThemeId(this.r.getId().longValue());
                bgBean.setThemeName(this.r.getTemplateName());
                bgBean.setCreteTime(currentTimeMillis);
                C0(bgBean);
                int c2 = this.k.c() + 1;
                this.m.add(c2, bgBean);
                this.k.g(c2, bgBean);
                this.r.setBgBeanJson(glide.w_.a.m.f.c().toJson(this.m));
                s.i().H(this.r);
                q0 q0Var = new q0();
                q0Var.h(this.r);
                q0Var.e(1);
                q0Var.f(this.k.c());
                q.a.a.c.c().l(q0Var);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                return;
            case R.id.tv_change_bg_name /* 2131364586 */:
                BgBean b3 = this.k.b();
                if (b3 == null) {
                    return;
                }
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                inputMarqueeDialog.h(new a(inputMarqueeDialog, b3));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.k("请输入场景名称");
                inputMarqueeDialog.m(b3.getBgName());
                inputMarqueeDialog.j();
                return;
            case R.id.tv_change_bg_path /* 2131364587 */:
                if (!glide.w_.a.b.b.x()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.W);
                    return;
                }
                glide.w_.a.h.c.c(true, false, true);
                glide.w_.a.h.c.d = 1;
                glide.r_.a.n.c.n(3);
                glide.r_.a.n.c.s(this.k.c());
                AddThemeBgActivity.n0(i(), this.r);
                return;
            case R.id.tv_change_bg_position /* 2131364588 */:
                BgBean b4 = this.k.b();
                if (b4 == null) {
                    return;
                }
                int c3 = this.k.c();
                InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(i());
                inputMarqueeDialog2.h(new l(inputMarqueeDialog2, c3, b4));
                inputMarqueeDialog2.show();
                inputMarqueeDialog2.j();
                inputMarqueeDialog2.d();
                inputMarqueeDialog2.m(b4.getBgName());
                inputMarqueeDialog2.f(c3, this.m.size());
                return;
            case R.id.tv_edit_bg_tcq /* 2131364760 */:
                if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f416f) {
                    glide.r_.a.g.e.c();
                    return;
                }
                BgBean bgBean2 = this.m.get(this.k.c());
                bgBean2.setThemeId(this.r.getId().longValue());
                new PromptDialog(i(), bgBean2).show();
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_setting /* 2131365353 */:
                BgBean b5 = this.k.b();
                int ktMode = b5.getKtMode();
                SceneSettingPop sceneSettingPop = new SceneSettingPop(i());
                sceneSettingPop.m0(this.u);
                sceneSettingPop.i0(b5);
                sceneSettingPop.S(new b(ktMode, b5));
                sceneSettingPop.a0();
                this.rlRootView.setVisibility(8);
                return;
            case R.id.view_no_permission /* 2131365783 */:
                glide.r_.a.g.e.n("多层体验");
                return;
            default:
                return;
        }
    }
}
