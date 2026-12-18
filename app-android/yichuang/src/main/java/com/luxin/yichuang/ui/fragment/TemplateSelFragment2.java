package com.luxin.yichuang.ui.fragment;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.CjSelAdapter2;
import com.luxin.yichuang.adapter.TemplateZbjAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.pop.GuideShowPop4;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.LocusAnimPop;
import com.luxin.yichuang.pop.TemplateMorePopNew;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.d.i0;
import glide.r_.a.d.q0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateSelFragment2 extends BaseFragment {
    public TemplateZbjAdapter g;
    public TemplateEntity h;
    public CjSelAdapter2 i;
    public LSOSegmentLiveTest j;
    public int k;
    public glide.r_.a.g.d l;
    public LocusAnimPop m;
    public TemplateMorePopNew n;
    public boolean q;
    public boolean r;

    @BindView(R.id.rv_cj)
    public RecyclerView rvCj;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;
    public long t;
    public int u;
    public int v;
    public int w;
    public int x;
    public glide.r_.a.f.e y;
    public boolean o = true;
    public final List<LiveThemeBean> p = new ArrayList();
    public final List<TemplateEntity> s = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.TemplateSelFragment2$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0123a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ BgBean b;
            public final /* synthetic */ int c;

            /* renamed from: com.luxin.yichuang.ui.fragment.TemplateSelFragment2$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0124a extends TypeToken<List<BgBean>> {
                public C0124a(ViewOnClickListenerC0123a viewOnClickListenerC0123a) {
                }
            }

            public ViewOnClickListenerC0123a(InputMarqueeDialog inputMarqueeDialog, BgBean bgBean, int i) {
                this.a = inputMarqueeDialog;
                this.b = bgBean;
                this.c = i;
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
                TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
                if (templateSelFragment2.V(a, templateSelFragment2.i.getData())) {
                    glide.w_.a.m.b.f("该场景名已经存在");
                    return;
                }
                TemplateEntity B = s.i().B(TemplateSelFragment2.this.i.b().getId());
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0124a(this).getType());
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean bgBean = (BgBean) it.next();
                    if (bgBean.getBgPath().equals(this.b.getBgPath()) && bgBean.getCreteTime() == this.b.getCreteTime()) {
                        bgBean.setBgName(a);
                        this.b.setBgName(a);
                        TemplateSelFragment2.this.i.notifyItemChanged(this.c);
                        break;
                    }
                }
                int i = 0;
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                s.i().H(B);
                TemplateEntity templateEntity = null;
                Iterator it2 = TemplateSelFragment2.this.g.getData().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    TemplateEntity templateEntity2 = (TemplateEntity) it2.next();
                    if (Objects.equals(templateEntity2.getId(), TemplateSelFragment2.this.i.b().getId())) {
                        templateEntity = templateEntity2;
                        break;
                    }
                    i++;
                }
                if (templateEntity != null) {
                    TemplateSelFragment2.this.g.getData().remove(templateEntity);
                    TemplateSelFragment2.this.g.getData().add(i, B);
                    TemplateSelFragment2.this.g.notifyItemChanged(i);
                }
                TemplateSelFragment2.this.i.e(B);
                this.a.dismiss();
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() == 2131362461) {
                BgBean bgBean = (BgBean) TemplateSelFragment2.this.i.getItem(i);
                if (bgBean == null) {
                    return;
                }
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(TemplateSelFragment2.this.e());
                inputMarqueeDialog.h(new ViewOnClickListenerC0123a(inputMarqueeDialog, bgBean, i));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.k("请输入场景名称");
                inputMarqueeDialog.m(bgBean.getBgName());
                inputMarqueeDialog.j();
                return;
            }
            boolean z = true;
            boolean z2 = TemplateSelFragment2.this.i.d() && TemplateSelFragment2.this.i.c() == i;
            if (!z2) {
                TemplateEntity b = TemplateSelFragment2.this.i.b();
                if (b.getServiceId() > 100000 && b.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.O);
                    return;
                }
                if (b.getServiceId() == 99999) {
                    long currentTimeMillis = System.currentTimeMillis() - b.getCreateTime();
                    if (!glide.w_.a.b.b.s() && (!glide.w_.a.b.b.r() ? !glide.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.i * 1.0f : ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.h * 1.0f)) {
                        z = false;
                    }
                    if (!z) {
                        glide.r_.a.g.e.f(glide.r_.a.g.e.N);
                        return;
                    }
                }
                if (TemplateSelFragment2.this.j != null && TemplateSelFragment2.this.j.isBackGroundAdding()) {
                    glide.w_.a.m.b.f("场景切换过快，请慢一点");
                    return;
                }
                if (TemplateSelFragment2.this.m != null && TemplateSelFragment2.this.m.c2()) {
                    glide.w_.a.m.b.f("飞行轨迹未保存，请保存后切换场景或场景组！！！");
                    return;
                } else if (TemplateSelFragment2.this.l != null && TemplateSelFragment2.this.l.u0()) {
                    glide.w_.a.m.b.f("正在加载关联素材，请稍后切换场景");
                    return;
                }
            }
            int id = view.getId();
            if (id == 2131362190) {
                if (TemplateSelFragment2.this.U()) {
                    glide.w_.a.m.b.f("请慢一点");
                    return;
                } else {
                    if (z2) {
                        return;
                    }
                    TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
                    templateSelFragment2.h0(templateSelFragment2.i.b(), i);
                    return;
                }
            }
            if (id != 2131362772) {
                return;
            }
            if (TemplateSelFragment2.this.U()) {
                glide.w_.a.m.b.f("请慢一点");
                return;
            }
            if (!z2) {
                TemplateSelFragment2 templateSelFragment22 = TemplateSelFragment2.this;
                templateSelFragment22.h0(templateSelFragment22.i.b(), i);
            }
            q0 q0Var = new q0();
            q0Var.e(3);
            q.a.a.c.c().l(q0Var);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ List b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(b bVar) {
            }
        }

        public b(int i, List list) {
            this.a = i;
            this.b = list;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TemplateEntity templateEntity = (TemplateEntity) TemplateSelFragment2.this.s.get(this.a);
            this.b.remove(templateEntity);
            for (BgBean bgBean : (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType())) {
                if (glide.r_.a.n.c.m(bgBean.getBgPath())) {
                    glide.w_.a.m.e.e(bgBean.getBgPath());
                }
                for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                    if (glide.r_.a.n.c.m(productBean.getProductPath())) {
                        glide.w_.a.m.e.e(productBean.getProductPath());
                    }
                }
            }
            int i = 0;
            boolean templateIsSel = glide.w_.a.b.c.i().h(LmZbActivity.class) != null ? templateEntity.getTemplateIsSel() : false;
            s.i().g(templateEntity);
            i0 i0Var = new i0();
            i0Var.j(1);
            if (this.b.size() > 0) {
                while (i < this.b.size()) {
                    TemplateEntity templateEntity2 = (TemplateEntity) this.b.get(i);
                    glide.w_.a.m.a.c("changeTemplateEntity:" + templateEntity2.getTemplateName() + "-" + templateEntity2.getTemplateIsSel());
                    if (templateIsSel && i == 0 && glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                        templateEntity2.setTemplateIsSel(true);
                        i0Var.h(templateEntity2);
                    }
                    i++;
                    templateEntity2.setTemplateOrder(i);
                }
                s.i().l(this.b);
            } else {
                new glide.r_.a.n.a().a(templateIsSel);
                TemplateEntity r = s.i().r();
                if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null && templateIsSel) {
                    i0Var.h(r);
                }
                glide.w_.a.m.b.f("已经为您重新添加默认场景组~");
            }
            q.a.a.c.c().l(i0Var);
            if (TemplateSelFragment2.this.n != null) {
                TemplateSelFragment2.this.n.f();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(TemplateSelFragment2 templateSelFragment2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(d dVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public final /* synthetic */ List a;

            public b(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
                if (templateSelFragment2.rvZt == null) {
                    return;
                }
                templateSelFragment2.s.clear();
                TemplateSelFragment2.this.s.addAll(this.a);
                TemplateEntity b = TemplateSelFragment2.this.g.b();
                if (b != null) {
                    TemplateSelFragment2.this.g.c(s.i().B(b.getId()));
                }
                TemplateSelFragment2.this.g.setList(this.a);
                TemplateSelFragment2.this.b0();
            }
        }

        public d() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:68:0x0128, code lost:
        
            if (r7.getTemplateIsSel() != false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x013b, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0139, code lost:
        
            if (r7.getTemplateIsSel() != false) goto L54;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 467
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.TemplateSelFragment2.d.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean>> {
        public e(TemplateSelFragment2 templateSelFragment2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements RecycleItemTouchHelper2.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(f fVar) {
            }
        }

        public f() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            TemplateSelFragment2.this.v = i2;
            TemplateSelFragment2.this.i.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            if (TemplateSelFragment2.this.u != TemplateSelFragment2.this.v) {
                BgBean bgBean = (BgBean) TemplateSelFragment2.this.i.getItem(TemplateSelFragment2.this.u);
                if (bgBean == null) {
                    return;
                }
                TemplateEntity B = s.i().B(TemplateSelFragment2.this.i.b().getId());
                List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                Iterator it = new ArrayList(list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean bgBean2 = (BgBean) it.next();
                    if (bgBean2.getBgPath().equals(bgBean.getBgPath()) && bgBean2.getCreteTime() == bgBean.getCreteTime()) {
                        list.remove(bgBean2);
                        list.add(TemplateSelFragment2.this.v, bgBean2);
                        break;
                    }
                }
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                s.i().H(B);
                int i = 0;
                TemplateEntity templateEntity = null;
                Iterator it2 = TemplateSelFragment2.this.g.getData().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    TemplateEntity templateEntity2 = (TemplateEntity) it2.next();
                    if (Objects.equals(templateEntity2.getId(), TemplateSelFragment2.this.i.b().getId())) {
                        templateEntity = templateEntity2;
                        break;
                    }
                    i++;
                }
                if (templateEntity != null) {
                    TemplateSelFragment2.this.g.getData().remove(templateEntity);
                    TemplateSelFragment2.this.g.getData().add(i, B);
                    TemplateSelFragment2.this.g.notifyItemChanged(i);
                }
                TemplateSelFragment2.this.i.e(B);
                TemplateSelFragment2.this.i.setList(list);
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TemplateSelFragment2.this.e(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TemplateSelFragment2.this.u = viewHolder.getAdapterPosition();
                TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
                templateSelFragment2.v = templateSelFragment2.u;
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements TemplateMorePopNew.y {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
                if (TemplateSelFragment2.this.n == null) {
                    return;
                }
                TemplateSelFragment2.this.p.clear();
                TemplateSelFragment2.this.p.addAll(baseObjectResponse.getData());
                TemplateSelFragment2.this.n.G0(TemplateSelFragment2.this.p);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public g() {
        }

        @Override // com.luxin.yichuang.pop.TemplateMorePopNew.y
        public void a() {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U2().f(TemplateSelFragment2.this.b()), new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements TemplateMorePopNew.x {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            @Override // com.luxin.yichuang.pop.TemplateMorePopNew.x
            public void a(String str) {
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case 690244:
                        if (str.equals("删除")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 727753:
                        if (str.equals("复制")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 814397:
                        if (str.equals("排序")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 824820:
                        if (str.equals("改名")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1045307:
                        if (str.equals("编辑")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        if (this.a.getIsShootScene() && TextUtils.equals("魔拍专用场景组", this.a.getTemplateName())) {
                            glide.w_.a.m.b.f("该场景组为拍同款专用场景组，不允许删除");
                            return;
                        } else {
                            TemplateSelFragment2.this.O(this.a);
                            return;
                        }
                    case 1:
                        TemplateSelFragment2.this.Z();
                        return;
                    case 2:
                        TemplateSelFragment2.this.a0(this.a, 1);
                        return;
                    case 3:
                        if (this.a.getIsShootScene()) {
                            glide.w_.a.m.b.f("该场景组为拍同款专用场景组，不允许修改名称");
                            return;
                        } else {
                            TemplateSelFragment2.this.a0(this.a, 0);
                            return;
                        }
                    case 4:
                        if (!this.a.getTemplateIsSel()) {
                            TemplateSelFragment2.this.h0(this.a, 0);
                        }
                        q0 q0Var = new q0();
                        q0Var.e(3);
                        q.a.a.c.c().l(q0Var);
                        return;
                    default:
                        return;
                }
            }
        }

        public h() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TemplateEntity templateEntity = (TemplateEntity) TemplateSelFragment2.this.g.getData().get(i);
            if (templateEntity.getIsHide()) {
                glide.w_.a.m.b.f("场景组已被隐藏，如需使用，请到场景组管理内启用场景组。");
                return;
            }
            boolean z = true;
            if (templateEntity.getServiceId() > 100000 && templateEntity.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                glide.r_.a.g.e.f(glide.r_.a.g.e.O);
                return;
            }
            if (templateEntity.getServiceId() == 99999) {
                long currentTimeMillis = System.currentTimeMillis() - templateEntity.getCreateTime();
                if (!glide.w_.a.b.b.s() && (!glide.w_.a.b.b.r() ? !glide.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.i * 1.0f : ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.h * 1.0f)) {
                    z = false;
                }
                if (!z) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.N);
                    return;
                }
            }
            TemplateEntity B = s.i().B(templateEntity.getId());
            if (B != null) {
                templateEntity = B;
            }
            int id = view.getId();
            if (id != 2131362461) {
                if (id == 2131363855 && !Objects.equals(TemplateSelFragment2.this.g.b().getId(), templateEntity.getId())) {
                    TemplateSelFragment2.this.g.c(templateEntity);
                    TemplateSelFragment2.this.g.notifyDataSetChanged();
                    TemplateSelFragment2.this.b0();
                    return;
                }
                return;
            }
            if (TemplateSelFragment2.this.n == null || TemplateSelFragment2.this.n.o()) {
                return;
            }
            TemplateSelFragment2.this.n.I0(templateEntity);
            TemplateSelFragment2.this.n.F0(new a(templateEntity));
            TemplateSelFragment2.this.n.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BasePopupWindow.d {
        public i() {
        }

        public void onDismiss() {
            boolean z = true;
            boolean z2 = TemplateSelFragment2.this.i.d() && TemplateSelFragment2.this.i.c() == 0;
            if (!z2) {
                TemplateEntity b = TemplateSelFragment2.this.i.b();
                if (b.getServiceId() > 100000 && b.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.O);
                    return;
                }
                if (b.getServiceId() == 99999) {
                    long currentTimeMillis = System.currentTimeMillis() - b.getCreateTime();
                    if (!glide.w_.a.b.b.s() && (!glide.w_.a.b.b.r() ? !glide.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.i * 1.0f : ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.h * 1.0f)) {
                        z = false;
                    }
                    if (!z) {
                        glide.r_.a.g.e.f(glide.r_.a.g.e.N);
                        return;
                    }
                }
                if (TemplateSelFragment2.this.j != null && TemplateSelFragment2.this.j.isBackGroundAdding()) {
                    glide.w_.a.m.b.f("场景切换过快，请慢一点");
                    return;
                }
                if (TemplateSelFragment2.this.m != null && TemplateSelFragment2.this.m.c2()) {
                    glide.w_.a.m.b.f("飞行轨迹未保存，请保存后切换场景或场景组！！！");
                    return;
                } else if (TemplateSelFragment2.this.l != null && TemplateSelFragment2.this.l.u0()) {
                    glide.w_.a.m.b.f("正在加载关联素材，请稍后切换场景");
                    return;
                }
            }
            if (z2) {
                return;
            }
            TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
            templateSelFragment2.h0(templateSelFragment2.i.b(), 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ int b;

        public j(TemplateEntity templateEntity, int i) {
            this.a = templateEntity;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TemplateSelFragment2.this.i != null) {
                TemplateSelFragment2.this.i.g(this.a);
                TemplateSelFragment2.this.i.f(this.b);
                TemplateSelFragment2.this.i.f(this.b);
                TemplateSelFragment2.this.i.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements RecycleItemTouchHelper2.a {
        public k() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            TemplateSelFragment2.this.x = i2;
            TemplateSelFragment2.this.g.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + TemplateSelFragment2.this.w + ",mRvToPosition:" + TemplateSelFragment2.this.x);
            if (TemplateSelFragment2.this.w != TemplateSelFragment2.this.x) {
                TemplateEntity templateEntity = (TemplateEntity) TemplateSelFragment2.this.g.getItem(TemplateSelFragment2.this.w);
                List<TemplateEntity> m = s.i().m();
                m.remove(templateEntity);
                m.add(TemplateSelFragment2.this.x, templateEntity);
                int i = 0;
                while (i < m.size()) {
                    TemplateEntity templateEntity2 = m.get(i);
                    i++;
                    templateEntity2.setTemplateOrder(i);
                }
                s.i().l(m);
                TemplateSelFragment2.this.Z();
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TemplateSelFragment2.this.e(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TemplateSelFragment2.this.w = viewHolder.getAdapterPosition();
                TemplateSelFragment2 templateSelFragment2 = TemplateSelFragment2.this;
                templateSelFragment2.x = templateSelFragment2.w;
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + TemplateSelFragment2.this.w + ",mRvToPosition:" + TemplateSelFragment2.this.x);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ int b;
        public final /* synthetic */ InputMarqueeDialog c;
        public final /* synthetic */ int d;

        public l(TemplateEntity templateEntity, int i, InputMarqueeDialog inputMarqueeDialog, int i2) {
            this.a = templateEntity;
            this.b = i;
            this.c = inputMarqueeDialog;
            this.d = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TemplateEntity B = s.i().B(this.a.getId());
            if (this.b == 0) {
                String a = this.c.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("场景组名不能为空");
                    return;
                }
                if (!(!a.equals(this.a.getTemplateName()))) {
                    glide.w_.a.m.b.f("场景组名未修改");
                    return;
                }
                List<TemplateEntity> m = s.i().m();
                if (m != null) {
                    Iterator<TemplateEntity> it = m.iterator();
                    while (it.hasNext()) {
                        if (it.next().getTemplateName().equals(a)) {
                            glide.w_.a.m.b.f("该场景组名已经存在");
                            return;
                        }
                    }
                }
                B.setTemplateName(a);
                s.i().H(B);
                glide.w_.a.m.b.f("场景名修改成功");
            } else {
                int i = 0;
                if (!(this.d != this.c.c())) {
                    this.c.dismiss();
                    return;
                }
                List<TemplateEntity> m2 = s.i().m();
                m2.remove(B);
                m2.add(this.c.c(), B);
                while (i < m2.size()) {
                    TemplateEntity templateEntity = m2.get(i);
                    i++;
                    templateEntity.setTemplateOrder(i);
                }
                s.i().l(m2);
                glide.w_.a.m.b.f("位置调整成功");
            }
            i0 i0Var = new i0();
            i0Var.j(1);
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                if (B.getTemplateIsSel()) {
                    i0Var.i(B.getTemplateName());
                }
                i0Var.g(B.getTemplateName());
            }
            q.a.a.c.c().l(i0Var);
            this.c.dismiss();
            if (TemplateSelFragment2.this.n != null) {
                TemplateSelFragment2.this.n.f();
            }
        }
    }

    public static TemplateSelFragment2 X() {
        return new TemplateSelFragment2();
    }

    public final void O(TemplateEntity templateEntity) {
        Iterator<TemplateEntity> it = this.s.iterator();
        boolean z = false;
        int i2 = 0;
        while (it.hasNext() && !it.next().equals(templateEntity)) {
            i2++;
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateEntity templateEntity2 : this.s) {
            if (templateEntity2.getId() != null && templateEntity2.getId().longValue() != -1) {
                arrayList.add(templateEntity2);
                if (!templateEntity2.getIsHide()) {
                    z = true;
                }
            }
        }
        if (!z) {
            glide.w_.a.m.b.f("请保留一个场景组可用！");
            return;
        }
        TipPop tipPop = new TipPop(e());
        tipPop.l0("场景组删除后将不能恢复，是否需要删除？");
        tipPop.i0("同意");
        tipPop.j0("不同意");
        tipPop.p0(new b(i2, arrayList));
        tipPop.a0();
    }

    public int P(List<TemplateEntity> list, int i2, boolean z) {
        boolean z2 = false;
        int size = z ? i2 >= list.size() - 1 ? 0 : i2 + 1 : i2 <= 0 ? list.size() - 1 : i2 - 1;
        TemplateEntity templateEntity = list.get(size);
        if (templateEntity.getIsHide()) {
            return P(list, size, z);
        }
        if (templateEntity.getServiceId() > 100000 && templateEntity.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
            this.q = true;
            return P(list, size, z);
        }
        if (templateEntity.getServiceId() == 99999) {
            long currentTimeMillis = System.currentTimeMillis() - templateEntity.getCreateTime();
            if (glide.w_.a.b.b.s() || (!glide.w_.a.b.b.r() ? !(!glide.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.i * 1.0f) : ((float) currentTimeMillis) / 8.64E7f <= glide.w_.a.b.b.h * 1.0f)) {
                z2 = true;
            }
            if (!z2) {
                this.r = true;
                return P(list, size, z);
            }
        }
        return size;
    }

    public TemplateEntity Q() {
        TemplateEntity templateEntity;
        glide.w_.a.m.a.d("aaae", "getNextTemplate");
        if (this.g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.g.getData());
        if (arrayList.size() > 1 && (templateEntity = this.h) != null) {
            int indexOf = arrayList.indexOf(templateEntity);
            this.q = false;
            this.r = false;
            int P = P(arrayList, indexOf, true);
            if (indexOf != P) {
                return arrayList.get(P);
            }
        }
        return null;
    }

    public final void R() {
        if (this.g != null) {
            return;
        }
        this.rvZt.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.rvZt.setLayoutManager(new LinearLayoutManager(getContext()));
        TemplateZbjAdapter templateZbjAdapter = new TemplateZbjAdapter(new ArrayList());
        this.g = templateZbjAdapter;
        templateZbjAdapter.c(s.i().w());
        TemplateMorePopNew templateMorePopNew = new TemplateMorePopNew(e());
        this.n = templateMorePopNew;
        templateMorePopNew.H0(new g());
        Z();
        this.g.addChildClickViewIds(new int[]{R.id.rl_content_view, R.id.iv_edite});
        this.g.setOnItemChildClickListener(new h());
        this.rvZt.setAdapter(this.g);
        S();
    }

    public final void S() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new k())).attachToRecyclerView(this.rvZt);
    }

    public final void T() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new f())).attachToRecyclerView(this.rvCj);
    }

    public final boolean U() {
        if (System.currentTimeMillis() - this.t < 500) {
            return true;
        }
        this.t = System.currentTimeMillis();
        return false;
    }

    public final boolean V(String str, List<BgBean> list) {
        Iterator<BgBean> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getBgName())) {
                return true;
            }
        }
        return false;
    }

    public void W(boolean z, boolean z2) {
        glide.w_.a.m.a.d("aaae", "lastTemplate");
        if (this.g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.g.getData());
        if (arrayList.size() <= 1) {
            if (z) {
                glide.w_.a.m.b.f("没有更多场景组了，请先添加场景组~");
                return;
            }
            return;
        }
        TemplateEntity templateEntity = this.h;
        if (templateEntity != null) {
            int indexOf = arrayList.indexOf(templateEntity);
            this.q = false;
            this.r = false;
            int P = P(arrayList, arrayList.indexOf(this.h), false);
            if (this.q && z) {
                glide.w_.a.m.b.f("当前团队素材体验期已过，已为您自动跳过此类场景组~");
            }
            if (this.r && z) {
                glide.w_.a.m.b.f("当前导入素材体验期已过，已为您自动跳过此类场景组~");
            }
            if (indexOf != P) {
                h0(arrayList.get(P), z2 ? ((List) glide.w_.a.m.f.c().fromJson(r7.getBgBeanJson(), new c(this).getType())).size() - 1 : 0);
            }
        }
    }

    public void Y(boolean z) {
        glide.w_.a.m.a.d("aaae", "nextTemplate");
        if (this.g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.g.getData());
        if (arrayList.size() <= 1) {
            if (z) {
                glide.w_.a.m.b.f("没有更多场景组了，请先添加场景组~");
                return;
            }
            return;
        }
        TemplateEntity templateEntity = this.h;
        if (templateEntity != null) {
            int indexOf = arrayList.indexOf(templateEntity);
            this.q = false;
            this.r = false;
            int P = P(arrayList, arrayList.indexOf(this.h), true);
            if (this.q && z) {
                glide.w_.a.m.b.f("当前团队素材体验期已过，已为您自动跳过此类场景组~");
            }
            if (this.r && z) {
                glide.w_.a.m.b.f("当前导入素材体验期已过，已为您自动跳过此类场景组~");
            }
            if (indexOf != P) {
                h0(arrayList.get(P), 0);
            }
        }
    }

    public synchronized void Z() {
        glide.w_.a.m.a.b("aaat", "refreshTemplate");
        new d().start();
    }

    public final void a0(TemplateEntity templateEntity, int i2) {
        Iterator<TemplateEntity> it = this.s.iterator();
        int i3 = 0;
        while (it.hasNext() && !it.next().equals(templateEntity)) {
            i3++;
        }
        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(e());
        inputMarqueeDialog.h(new l(templateEntity, i2, inputMarqueeDialog, i3));
        inputMarqueeDialog.show();
        inputMarqueeDialog.s("改名字");
        inputMarqueeDialog.m(templateEntity.getTemplateName());
        inputMarqueeDialog.k("请输入场景组名称");
        inputMarqueeDialog.j();
        inputMarqueeDialog.r(i3 + 1, this.s.size());
        inputMarqueeDialog.e(i2);
    }

    public void b0() {
        TemplateZbjAdapter templateZbjAdapter = this.g;
        if (templateZbjAdapter == null || this.i == null || templateZbjAdapter.b() == null) {
            return;
        }
        this.i.e(this.g.b());
        this.i.setList((List) new Gson().fromJson(this.g.b().getBgBeanJson(), new e(this).getType()));
    }

    public void c0() {
        TemplateZbjAdapter templateZbjAdapter = this.g;
        if (templateZbjAdapter != null) {
            templateZbjAdapter.c(s.i().w());
            this.g.notifyDataSetChanged();
            b0();
            if (glide.w_.a.m.i.d("is_show_cj_sel", 0) < 1) {
                GuideShowPop4 guideShowPop4 = new GuideShowPop4(getContext());
                guideShowPop4.S(new i());
                CjSelAdapter2 cjSelAdapter2 = this.i;
                if (cjSelAdapter2 != null && cjSelAdapter2.getData().size() > 0) {
                    guideShowPop4.e0((BgBean) this.i.getData().get(0));
                }
                guideShowPop4.a0();
                glide.w_.a.m.i.k("is_show_cj_sel", 1);
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_template_sel2;
    }

    public void d0(glide.r_.a.f.e eVar) {
        this.y = eVar;
    }

    public void e0(glide.r_.a.g.d dVar, LocusAnimPop locusAnimPop) {
        this.l = dVar;
        this.m = locusAnimPop;
    }

    public void f0(TemplateEntity templateEntity, int i2) {
        this.h = templateEntity;
        c().post(new j(templateEntity, i2));
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    public void g0(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.j = lSOSegmentLiveTest;
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.h = s.i().w();
        R();
        this.rvCj.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.rvCj.setLayoutManager(new GridLayoutManager(getContext(), 3));
        CjSelAdapter2 cjSelAdapter2 = new CjSelAdapter2(new ArrayList());
        this.i = cjSelAdapter2;
        cjSelAdapter2.addChildClickViewIds(new int[]{R.id.iv_tc, R.id.fl_frame, R.id.iv_edite});
        this.i.setOnItemChildClickListener(new a());
        this.rvCj.setAdapter(this.i);
        T();
        b0();
    }

    public final void h0(TemplateEntity templateEntity, int i2) {
        this.h = templateEntity;
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            List data = this.g.getData();
            for (int i3 = 0; i3 < data.size(); i3++) {
                TemplateEntity templateEntity2 = (TemplateEntity) data.get(i3);
                if (templateEntity2.getId() != null) {
                    if (!templateEntity2.getId().equals(templateEntity.getId())) {
                        templateEntity2.setTemplateIsSel(false);
                    } else if (templateEntity2.getId().longValue() != 0) {
                        if (!templateEntity2.getTemplateIsSel()) {
                            glide.w_.a.m.a.c("setTemplateIsSel 2");
                            templateEntity2.setTemplateIsSel(true);
                        }
                        this.h = templateEntity2;
                    }
                }
            }
            this.g.setList(data);
            if (this.k != 2) {
                i0(templateEntity, i2);
            }
            this.k = 0;
        }
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    public final void i0(TemplateEntity templateEntity, int i2) {
        TemplateEntity B = s.i().B(templateEntity.getId());
        if (B != null) {
            templateEntity = B;
        }
        glide.r_.a.f.e eVar = this.y;
        if (eVar != null) {
            eVar.a(templateEntity, i2);
        } else {
            q.a.a.c.c().l(new q0(templateEntity, i2));
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.h.c.a();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(i0 i0Var) {
        if (i0Var.c() != null) {
            glide.w_.a.m.a.d("aaae", "refreshSelThemeEvent");
            int d2 = i0Var.d();
            this.k = d2;
            if (d2 != 2) {
                Z();
            }
            h0(i0Var.c(), 0);
        }
    }
}
