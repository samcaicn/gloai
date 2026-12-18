package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LocusAllAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.LocusEditPop;
import com.luxin.yichuang.pop.LocusSaveTipPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.y;
import glide.r_.a.n.g.k;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAllPop extends BasePopupWindow {

    @BindView(R.id.fl_bottom_btn)
    public FrameLayout flBottomBtn;

    @BindView(R.id.fl_rv_root)
    public FrameLayout flRvRoot;
    public boolean k;
    public LocusAnimPop l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;
    public final LocusAllAdapter m;
    public boolean n;
    public d o;
    public LocusEntity p;
    public LocusEntity q;

    @BindView(R.id.rv_locus_all)
    public RecyclerView rvLocusAll;

    @BindView(R.id.tv_fold)
    public TextView tvFold;

    @BindView(R.id.tv_help)
    public TextView tvHelp;

    @BindView(R.id.tv_no_data)
    public TextView tvNoData;

    @BindView(R.id.tv_sel_locus_use)
    public TextView tvSelLocusUse;

    @BindView(2131365531)
    public TextView tvTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LocusAllPop.this.flRvRoot.getLayoutParams().height = glide.w_.a.m.c.i(180.0f);
            LocusAllPop.this.flRvRoot.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LocusAllPop.this.flRvRoot.getLayoutParams().height = glide.w_.a.m.c.i(400.0f);
            LocusAllPop.this.flRvRoot.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements LocusEditPop.a {
            public final /* synthetic */ LocusEditPop a;
            public final /* synthetic */ int b;

            /* renamed from: com.luxin.yichuang.pop.LocusAllPop$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0002a implements LocusSaveTipPop.a {
                public C0002a() {
                }

                @Override // com.luxin.yichuang.pop.LocusSaveTipPop.a
                public void a(int i) {
                    if (i != 2131365580) {
                        return;
                    }
                    q.a.a.c.c().l(new y(5));
                    LocusAllPop.this.l.Y1(LocusAllPop.this.p);
                    LocusAllPop.this.l.i3(true);
                    a.this.a.f();
                    LocusAllPop.this.f();
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements View.OnClickListener {
                public final /* synthetic */ InputMarqueeDialog a;

                public b(InputMarqueeDialog inputMarqueeDialog) {
                    this.a = inputMarqueeDialog;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String a = this.a.a();
                    if (TextUtils.isEmpty(a)) {
                        glide.w_.a.m.b.f("轨迹名称不能为空");
                        return;
                    }
                    boolean z = !a.equals(LocusAllPop.this.p.getLocusAnimName());
                    Iterator<LocusEntity> it = k.c().g().iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(it.next().getLocusAnimName(), a)) {
                            glide.w_.a.m.b.f("轨迹名称已经存在");
                            return;
                        }
                    }
                    if (!z) {
                        this.a.dismiss();
                        return;
                    }
                    LocusAllPop.this.p.setLocusAnimName(a);
                    LocusAllPop.this.m.notifyItemChanged(a.this.b);
                    a aVar = a.this;
                    aVar.a.f0(LocusAllPop.this.p);
                    k.c().h(LocusAllPop.this.p);
                    this.a.dismiss();
                    glide.w_.a.m.b.f("轨迹改名成功");
                    a.this.a.f();
                    LocusAllPop.this.w0();
                }
            }

            /* renamed from: com.luxin.yichuang.pop.LocusAllPop$c$a$c, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class ViewOnClickListenerC0003c implements View.OnClickListener {
                public final /* synthetic */ InputMarqueeDialog a;

                public ViewOnClickListenerC0003c(InputMarqueeDialog inputMarqueeDialog) {
                    this.a = inputMarqueeDialog;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i = 0;
                    if (!(a.this.b - 1 != this.a.b())) {
                        this.a.dismiss();
                        return;
                    }
                    List<LocusEntity> g = k.c().g();
                    LocusEntity locusEntity = null;
                    Iterator<LocusEntity> it = g.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        LocusEntity next = it.next();
                        if (Objects.equals(LocusAllPop.this.p.getId(), next.getId())) {
                            locusEntity = next;
                            break;
                        }
                    }
                    if (locusEntity != null) {
                        g.remove(locusEntity);
                    }
                    g.add(this.a.c(), LocusAllPop.this.p);
                    while (i < g.size()) {
                        LocusEntity locusEntity2 = g.get(i);
                        i++;
                        locusEntity2.setPx(i);
                    }
                    k.c().f(g);
                    LocusAllPop.this.v0();
                    this.a.dismiss();
                    glide.w_.a.m.b.f("位置调整成功");
                    a.this.a.f();
                    LocusAllPop.this.w0();
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class d implements glide.w_.a.i.b.a {
                public d() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    LocusAllPop.this.m.getData().remove(LocusAllPop.this.p);
                    LocusAllPop.this.m.notifyDataSetChanged();
                    k.c().a(LocusAllPop.this.p);
                    glide.w_.a.m.b.e("轨迹删除成功");
                    a.this.a.f();
                    LocusAllPop.this.w0();
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a(LocusEditPop locusEditPop, int i) {
                this.a = locusEditPop;
                this.b = i;
            }

            @Override // com.luxin.yichuang.pop.LocusEditPop.a
            public void a(int i) {
                switch (i) {
                    case R.id.tv_locus_change_index /* 2131364980 */:
                        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(LocusAllPop.this.i());
                        inputMarqueeDialog.h(new ViewOnClickListenerC0003c(inputMarqueeDialog));
                        inputMarqueeDialog.show();
                        inputMarqueeDialog.j();
                        inputMarqueeDialog.e(1);
                        inputMarqueeDialog.m(LocusAllPop.this.p.getLocusAnimName());
                        inputMarqueeDialog.o(this.b - 1, LocusAllPop.this.m.getData().size() - 2);
                        return;
                    case R.id.tv_locus_edit /* 2131364985 */:
                        LocusAllPop.this.l.F3(LocusAllPop.this.p);
                        LocusAllPop.this.k = true;
                        LocusAllPop.this.f();
                        q.a.a.c.c().l(new y(5));
                        this.a.f();
                        return;
                    case R.id.tv_locus_locus_copy /* 2131364988 */:
                        LocusEntity locusEntity = (LocusEntity) glide.c().fromJson(glide.a(LocusAllPop.this.p), LocusEntity.class);
                        locusEntity.setLocusAnimCreateTime(System.currentTimeMillis());
                        locusEntity.setId(null);
                        locusEntity.setLocusAnimName(locusEntity.getLocusAnimName() + "_复制");
                        LocusAllPop locusAllPop = LocusAllPop.this;
                        locusAllPop.p0(locusEntity, locusAllPop.m.getData());
                        k.c().e(locusEntity);
                        List<LocusEntity> g = k.c().g();
                        g.remove(locusEntity);
                        g.add(this.b, locusEntity);
                        Iterator<LocusEntity> it = g.iterator();
                        int i2 = 1;
                        while (it.hasNext()) {
                            it.next().setPx(i2);
                            i2++;
                        }
                        k.c().f(g);
                        LocusAllPop.this.v0();
                        glide.w_.a.m.b.f("轨迹复制成功");
                        this.a.f();
                        LocusAllPop.this.w0();
                        return;
                    case R.id.tv_locus_locus_del /* 2131364989 */:
                        TipPop tipPop = new TipPop(LocusAllPop.this.i());
                        tipPop.l0("是否删除该条轨迹数据？");
                        tipPop.i0("删除");
                        tipPop.p0(new d());
                        tipPop.a0();
                        return;
                    case R.id.tv_locus_locus_use_cj /* 2131364990 */:
                        if (LocusAllPop.this.l.j2()) {
                            LocusSaveTipPop locusSaveTipPop = new LocusSaveTipPop(LocusAllPop.this.i());
                            locusSaveTipPop.f0(LocusAllPop.this.p.getLocusAnimName());
                            locusSaveTipPop.e0(new C0002a());
                            locusSaveTipPop.a0();
                            return;
                        }
                        q.a.a.c.c().l(new y(5));
                        LocusAllPop.this.l.Y1(LocusAllPop.this.p);
                        LocusAllPop.this.l.i3(true);
                        this.a.f();
                        LocusAllPop.this.f();
                        return;
                    case R.id.tv_rename /* 2131365249 */:
                        InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(LocusAllPop.this.i());
                        inputMarqueeDialog2.h(new b(inputMarqueeDialog2));
                        inputMarqueeDialog2.show();
                        inputMarqueeDialog2.s("改名字");
                        inputMarqueeDialog2.m(LocusAllPop.this.p.getLocusAnimName());
                        inputMarqueeDialog2.k("请输入轨迹名称");
                        inputMarqueeDialog2.j();
                        return;
                    default:
                        return;
                }
            }
        }

        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            LocusAllPop locusAllPop = LocusAllPop.this;
            locusAllPop.p = (LocusEntity) locusAllPop.m.getItem(i);
            int id = view.getId();
            if (id == 2131362454) {
                LocusEditPop locusEditPop = new LocusEditPop(LocusAllPop.this.i());
                locusEditPop.e0(new a(locusEditPop, i));
                locusEditPop.f0(LocusAllPop.this.p);
                locusEditPop.a0();
                return;
            }
            if (id != 2131363221) {
                return;
            }
            LocusAllPop.this.q = null;
            if (LocusAllPop.this.n) {
                LocusAllPop.this.tvSelLocusUse.setBackgroundResource(R.drawable.sel_login_btn_un2);
            }
            if (TextUtils.equals(LocusAllPop.this.p.getLocusAnimName(), k.c().b())) {
                LocusEntity locusEntity = new LocusEntity();
                locusEntity.setIsCustom(true);
                LocusAllPop locusAllPop2 = LocusAllPop.this;
                locusAllPop2.p0(locusEntity, locusAllPop2.m.getData());
                LocusAllPop.this.l.F3(locusEntity);
                LocusAllPop.this.k = true;
                LocusAllPop.this.f();
                q.a.a.c.c().l(new y(5));
                return;
            }
            if (TextUtils.equals(LocusAllPop.this.p.getLocusAnimName(), k.c().d())) {
                LocusAllPop.this.l.U2();
                LocusAllPop.this.m.c(null);
                return;
            }
            if (LocusAllPop.this.m.b() != null && LocusAllPop.this.m.b().getLocusAnimCreateTime() == LocusAllPop.this.p.getLocusAnimCreateTime()) {
                LocusAllPop.this.l.U2();
                LocusAllPop.this.m.c(null);
                return;
            }
            LocusAllPop.this.m.c(LocusAllPop.this.p);
            LocusAllPop.this.l.e4(LocusAllPop.this.p);
            LocusAllPop locusAllPop3 = LocusAllPop.this;
            locusAllPop3.q = locusAllPop3.p;
            if (LocusAllPop.this.n) {
                LocusAllPop.this.tvSelLocusUse.setBackgroundResource(2131232580);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(LocusEntity locusEntity);
    }

    public LocusAllPop(Context context, boolean z) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.n = z;
        if (z) {
            this.tvTitle.setText("人像层 选择轨迹模板");
            this.tvHelp.setVisibility(8);
            this.tvFold.setText("返回");
            this.flRvRoot.post(new a());
            this.flBottomBtn.setVisibility(0);
        } else {
            this.flRvRoot.post(new b());
            this.flBottomBtn.setVisibility(8);
            this.tvNoData.setVisibility(8);
        }
        this.rvLocusAll.setLayoutManager(new GridLayoutManager(i(), 5));
        LocusAllAdapter locusAllAdapter = new LocusAllAdapter(new ArrayList());
        this.m = locusAllAdapter;
        locusAllAdapter.d(z);
        locusAllAdapter.addChildClickViewIds(new int[]{R.id.ll_locus_root, R.id.iv_edit_change});
        locusAllAdapter.setOnItemChildClickListener(new c());
        this.rvLocusAll.setAdapter(locusAllAdapter);
        v0();
    }

    public void A0(d dVar) {
        this.o = dVar;
    }

    public void a0() {
        super.a0();
    }

    public View b() {
        View e = e(R.layout.pop_locus_all);
        ButterKnife.bind(this, e);
        return e;
    }

    public void m0(List<BgBean.locusAnimBean> list, String str, boolean z) {
        LocusEntity locusEntity = new LocusEntity();
        locusEntity.setIsCustom(true);
        locusEntity.setLocusAnimName(str);
        p0(locusEntity, this.m.getData());
        locusEntity.setLocusAnimCreateTime(System.currentTimeMillis());
        locusEntity.setIsLoop(z);
        locusEntity.setLocusBeanListJson(glide.a(list));
        List<LocusEntity> g = k.c().g();
        k.c().e(locusEntity);
        g.add(locusEntity);
        Iterator<LocusEntity> it = g.iterator();
        int i = 1;
        while (it.hasNext()) {
            it.next().setPx(i);
            i++;
        }
        k.c().f(g);
        w0();
        v0();
        glide.w_.a.m.b.f("轨迹“" + str + "”已另存为模板");
    }

    public void n0(LocusEntity locusEntity) {
        ArrayList arrayList = new ArrayList();
        if (locusEntity != null) {
            if (locusEntity.getId() == null) {
                arrayList.addAll(k.c().g());
                if (!TextUtils.isEmpty(locusEntity.getLocusBeanListJson())) {
                    locusEntity.setLocusAnimCreateTime(System.currentTimeMillis());
                    k.c().e(locusEntity);
                    arrayList.add(locusEntity);
                    Iterator it = arrayList.iterator();
                    int i = 1;
                    while (it.hasNext()) {
                        ((LocusEntity) it.next()).setPx(i);
                        i++;
                    }
                    k.c().f(arrayList);
                }
            } else {
                k.c().h(locusEntity);
                arrayList.addAll(k.c().g());
            }
            w0();
        }
        v0();
    }

    public void o0() {
        this.k = false;
        a0();
    }

    @OnClick({R.id.tv_help, R.id.tv_fold, R.id.tv_sel_locus_use})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364787) {
            d dVar = this.o;
            if (dVar != null) {
                dVar.a(null);
            }
            f();
            this.k = false;
            return;
        }
        if (id == 2131364870) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.e);
            return;
        }
        if (id != 2131365322) {
            return;
        }
        if (this.q == null) {
            glide.w_.a.m.b.f("请先选择轨迹");
            return;
        }
        d dVar2 = this.o;
        if (dVar2 != null) {
            dVar2.a(this.p);
        }
        f();
    }

    public final void p0(LocusEntity locusEntity, List<LocusEntity> list) {
        String locusAnimName = locusEntity.getLocusAnimName();
        if (TextUtils.isEmpty(locusAnimName)) {
            locusAnimName = "自定义1";
            locusEntity.setLocusAnimName("自定义1");
        }
        Iterator<LocusEntity> it = list.iterator();
        while (it.hasNext()) {
            if (locusAnimName.equals(it.next().getLocusAnimName())) {
                char[] charArray = locusAnimName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!s0(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                String sb2 = sb.toString();
                glide.w_.a.m.a.b("aaae", "number:" + sb2);
                if (TextUtils.isEmpty(sb2)) {
                    locusEntity.setLocusAnimName(locusAnimName + "1");
                } else {
                    String sb3 = sb.reverse().toString();
                    String replace = locusAnimName.replace(sb3, "");
                    glide.w_.a.m.a.b("aaae", "number:" + sb3);
                    glide.w_.a.m.a.b("aaae", "startName:" + replace);
                    locusEntity.setLocusAnimName(replace + (Integer.parseInt(sb3) + 1));
                }
                p0(locusEntity, list);
                return;
            }
        }
    }

    public String q0(String str) {
        LocusEntity locusEntity = new LocusEntity();
        locusEntity.setLocusAnimName(str + "轨迹");
        p0(locusEntity, this.m.getData());
        return locusEntity.getLocusAnimName();
    }

    public boolean r0() {
        return this.k;
    }

    public boolean s0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public void t0() {
        if (this.n) {
            return;
        }
        LocusAnimPop locusAnimPop = this.l;
        if (locusAnimPop != null) {
            locusAnimPop.U2();
        }
        LocusAllAdapter locusAllAdapter = this.m;
        if (locusAllAdapter != null) {
            locusAllAdapter.c(null);
        }
    }

    public boolean u0(String str) {
        Iterator it = this.m.getData().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, ((LocusEntity) it.next()).getLocusAnimName())) {
                glide.w_.a.m.b.f("轨迹名称已经存在");
                return false;
            }
        }
        return true;
    }

    public void v0() {
        ArrayList arrayList = new ArrayList();
        if (!this.n) {
            LocusEntity locusEntity = new LocusEntity();
            locusEntity.setLocusAnimName(k.c().b());
            arrayList.add(locusEntity);
            LocusEntity locusEntity2 = new LocusEntity();
            locusEntity2.setLocusAnimName(k.c().d());
            arrayList.add(locusEntity2);
        }
        arrayList.addAll(k.c().g());
        this.tvNoData.setVisibility(8);
        if (this.n && arrayList.size() == 0) {
            this.tvNoData.setVisibility(0);
        }
        LocusAllAdapter locusAllAdapter = this.m;
        if (locusAllAdapter != null) {
            locusAllAdapter.setList(arrayList);
        }
    }

    public void w0() {
        x0("Z07" + glide.a(k.c().g()));
    }

    public synchronized void x0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void y0(glide.r_.a.d.k kVar) {
        String b2 = kVar.b();
        if (kVar.c() != 17 || TextUtils.isEmpty(b2)) {
            return;
        }
        String[] split = b2.split("-");
        String str = split[0];
        str.hashCode();
        if (str.equals("36")) {
            int parseInt = Integer.parseInt(split[1]);
            if (parseInt == 100000) {
                LocusEntity locusEntity = new LocusEntity();
                locusEntity.setIsCustom(true);
                p0(locusEntity, this.m.getData());
                this.l.F3(locusEntity);
                this.l.T3("P");
                return;
            }
            if (parseInt == 0) {
                this.l.U2();
                this.m.c(null);
                return;
            }
            for (LocusEntity locusEntity2 : this.m.getData()) {
                if (locusEntity2.getId() != null && locusEntity2.getId().longValue() == parseInt) {
                    this.p = locusEntity2;
                    if (this.m.b() == null || this.m.b().getLocusAnimCreateTime() != this.p.getLocusAnimCreateTime()) {
                        this.m.c(this.p);
                        this.l.e4(this.p);
                        return;
                    } else {
                        this.l.U2();
                        this.m.c(null);
                        return;
                    }
                }
            }
            return;
        }
        if (str.equals("37")) {
            int parseInt2 = Integer.parseInt(split[1]);
            String str2 = split[2];
            if (!TextUtils.equals("0", str2)) {
                if (TextUtils.equals("1", str2)) {
                    for (LocusEntity locusEntity3 : this.m.getData()) {
                        if (locusEntity3.getId() != null && locusEntity3.getId().longValue() == parseInt2) {
                            x0("Z08" + locusEntity3.getLocusAnimName() + "&#&4");
                            this.l.Y1(locusEntity3);
                            this.l.i3(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            for (LocusEntity locusEntity4 : this.m.getData()) {
                if (locusEntity4.getId() != null && locusEntity4.getId().longValue() == parseInt2) {
                    if (this.l.j2()) {
                        x0("Z08" + locusEntity4.getLocusAnimName() + "&#&1");
                        return;
                    }
                    x0("Z08" + locusEntity4.getLocusAnimName() + "&#&3");
                    return;
                }
            }
        }
    }

    public void z0(LocusAnimPop locusAnimPop) {
        this.l = locusAnimPop;
    }
}
