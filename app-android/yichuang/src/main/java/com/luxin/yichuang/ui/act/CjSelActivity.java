package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.CjSelAdapter;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.i0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.e0;
import glide.w_.a.g.e;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelActivity extends BaseActivity {
    public boolean g;
    public TemplateEntity h;
    public CjSelAdapter i;
    public final List<Integer> j = new ArrayList();
    public String k;
    public boolean l;
    public long m;
    public int n;
    public int o;

    @BindView(R.id.rv_cj)
    public RecyclerView rvCj;

    @BindView(R.id.tv_del)
    public TextView tvDel;

    @BindView(R.id.tv_gl)
    public TextView tvGl;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.act.CjSelActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0033a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ BgBean b;
            public final /* synthetic */ int c;

            /* renamed from: com.luxin.yichuang.ui.act.CjSelActivity$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0034a extends TypeToken<List<BgBean>> {
                public C0034a(ViewOnClickListenerC0033a viewOnClickListenerC0033a) {
                }
            }

            public ViewOnClickListenerC0033a(InputMarqueeDialog inputMarqueeDialog, BgBean bgBean, int i) {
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
                CjSelActivity cjSelActivity = CjSelActivity.this;
                if (cjSelActivity.V(a, cjSelActivity.i.getData())) {
                    glide.w_.a.m.b.f("该场景名已经存在");
                    return;
                }
                TemplateEntity B = s.i().B(CjSelActivity.this.h.getId());
                List list = (List) glide.c().fromJson(B.getBgBeanJson(), new C0034a(this).getType());
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean bgBean = (BgBean) it.next();
                    if (bgBean.getBgPath().equals(this.b.getBgPath()) && bgBean.getCreteTime() == this.b.getCreteTime()) {
                        bgBean.setBgName(a);
                        this.b.setBgName(a);
                        CjSelActivity.this.i.notifyItemChanged(this.c);
                        break;
                    }
                }
                B.setBgBeanJson(glide.a(list));
                CjSelActivity.this.h = B;
                s.i().H(B);
                this.a.dismiss();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends e {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CjSelActivity] */
            @Override // glide.w_.a.g.d
            public void c() {
                var r0 = CjSelActivity.this;
                r0.l();
                LmZbActivity.s6(r0);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends e {
            public c() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CjSelActivity] */
            @Override // glide.w_.a.g.d
            public void c() {
                var r0 = CjSelActivity.this;
                r0.l();
                LmZbActivity.m6(r0);
            }
        }

        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CjSelActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id == 2131361957) {
                if (CjSelActivity.this.g) {
                    if (CjSelActivity.this.j.contains(Integer.valueOf(i))) {
                        CjSelActivity.this.j.remove(Integer.valueOf(i));
                    } else {
                        if (CjSelActivity.this.j.size() == CjSelActivity.this.i.getItemCount() - 1) {
                            glide.w_.a.m.b.f("当前场景组请至少保留一个场景");
                            return;
                        }
                        CjSelActivity.this.j.add(Integer.valueOf(i));
                    }
                    CjSelActivity.this.i.d(CjSelActivity.this.j);
                    CjSelActivity.this.i.notifyDataSetChanged();
                    return;
                }
                for (TemplateEntity templateEntity : s.i().x()) {
                    templateEntity.setTemplateIsSel(false);
                    s.i().H(templateEntity);
                }
                CjSelActivity.this.h.setTemplateIsSel(true);
                i.k("template_quit_sel_bg_index", i);
                i.l("template_quit_sel_id", CjSelActivity.this.h.getId().longValue());
                glide.w_.a.m.a.b("aaat", "clickTemplateEntity.getServiceId():" + CjSelActivity.this.h.getServiceId());
                s.i().H(CjSelActivity.this.h);
                CjSelActivity cjSelActivity = CjSelActivity.this;
                cjSelActivity.l();
                new glide.w_.a.g.c(cjSelActivity).b(new c(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
                return;
            }
            if (id == 2131362461) {
                BgBean bgBean = (BgBean) CjSelActivity.this.i.getItem(i);
                if (bgBean == null) {
                    return;
                }
                var r0 = CjSelActivity.this;
                r0.l();
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(r0);
                inputMarqueeDialog.h(new ViewOnClickListenerC0033a(inputMarqueeDialog, bgBean, i));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.k("请输入场景名称");
                inputMarqueeDialog.m(bgBean.getBgName());
                inputMarqueeDialog.j();
                return;
            }
            if (id != 2131362772) {
                return;
            }
            for (TemplateEntity templateEntity2 : s.i().x()) {
                templateEntity2.setTemplateIsSel(false);
                s.i().H(templateEntity2);
            }
            CjSelActivity.this.h.setTemplateIsSel(true);
            i.k("template_quit_sel_bg_index", i);
            i.l("template_quit_sel_id", CjSelActivity.this.h.getId().longValue());
            glide.w_.a.m.a.b("aaat", "clickTemplateEntity.getServiceId():" + CjSelActivity.this.h.getServiceId());
            s.i().H(CjSelActivity.this.h);
            CjSelActivity cjSelActivity2 = CjSelActivity.this;
            cjSelActivity2.l();
            new glide.w_.a.g.c(cjSelActivity2).b(new b(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RecycleItemTouchHelper2.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(b bVar) {
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            CjSelActivity.this.o = i2;
            CjSelActivity.this.i.notifyItemMoved(i, i2);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + CjSelActivity.this.n + ",mRvToPosition:" + CjSelActivity.this.o);
            if (CjSelActivity.this.n != CjSelActivity.this.o) {
                BgBean bgBean = (BgBean) CjSelActivity.this.i.getItem(CjSelActivity.this.n);
                if (bgBean == null) {
                    return;
                }
                TemplateEntity B = s.i().B(CjSelActivity.this.h.getId());
                List list = (List) glide.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                Iterator it = new ArrayList(list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BgBean bgBean2 = (BgBean) it.next();
                    if (bgBean2.getBgPath().equals(bgBean.getBgPath()) && bgBean2.getCreteTime() == bgBean.getCreteTime()) {
                        list.remove(bgBean2);
                        list.add(CjSelActivity.this.o, bgBean2);
                        break;
                    }
                }
                B.setBgBeanJson(glide.a(list));
                CjSelActivity.this.h = B;
                s.i().H(B);
                CjSelActivity.this.l = true;
                CjSelActivity.this.i.setList(list);
            }
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
            }
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CjSelActivity] */
        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                var r0 = CjSelActivity.this;
                r0.l();
                e0.a(r0, 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                CjSelActivity.this.n = viewHolder.getAdapterPosition();
                CjSelActivity cjSelActivity = CjSelActivity.this;
                cjSelActivity.o = cjSelActivity.n;
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + CjSelActivity.this.n + ",mRvToPosition:" + CjSelActivity.this.o);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(CjSelActivity cjSelActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(d dVar) {
            }
        }

        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            List list = (List) new Gson().fromJson(CjSelActivity.this.k, new a(this).getType());
            ArrayList arrayList = new ArrayList();
            for (Integer num : CjSelActivity.this.j) {
                if (list.size() > num.intValue()) {
                    BgBean bgBean = (BgBean) list.get(num.intValue());
                    arrayList.add(bgBean);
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
            list.removeAll(arrayList);
            CjSelActivity.this.k = glide.a(list);
            CjSelActivity.this.e.setTitle(CjSelActivity.this.h.getTemplateName() + "(" + list.size() + ")");
            CjSelActivity.this.h.setBgBeanJson(CjSelActivity.this.k);
            CjSelActivity.this.j.clear();
            CjSelActivity.this.i.d(CjSelActivity.this.j);
            CjSelActivity.this.i.setList(list);
            s.i().H(CjSelActivity.this.h);
            CjSelActivity.this.l = true;
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void W(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) CjSelActivity.class);
        intent.putExtra("cjzId", j);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        if (this.g) {
            T();
        } else {
            super.E();
        }
    }

    public final void T() {
        this.g = false;
        this.tvGl.setVisibility(0);
        this.tvDel.setVisibility(8);
        TemplateEntity templateEntity = this.h;
        if (templateEntity != null) {
            this.e.setTitle(templateEntity.getTemplateName());
        }
        this.j.clear();
        this.i.c(this.g);
        this.i.d(this.j);
        this.i.notifyDataSetChanged();
    }

    public final void U() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new b())).attachToRecyclerView(this.rvCj);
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

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        if (this.l) {
            new i0().j(1);
        }
        super.finish();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_cj_sel;
    }

    public void onBackPressed() {
        if (this.g) {
            T();
        } else {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_gl, R.id.tv_del})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364682) {
            if (this.j.size() == 0) {
                glide.w_.a.m.b.f("请先选择想要删除的场景");
                return;
            }
            l();
            TipPop tipPop = new TipPop(this);
            tipPop.l0("场景删除后将不能恢复，是否需要删除？");
            tipPop.i0("删除");
            tipPop.j0("取消");
            tipPop.p0(new d());
            tipPop.a0();
            return;
        }
        if (id != 2131364842) {
            return;
        }
        this.g = true;
        this.tvGl.setVisibility(8);
        this.tvDel.setVisibility(0);
        this.i.c(this.g);
        this.i.d(this.j);
        this.i.notifyDataSetChanged();
        if (this.h != null) {
            this.e.setTitle("管理场景");
            this.k = this.h.getBgBeanJson();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        TemplateEntity B = s.i().B(Long.valueOf(this.m));
        this.h = B;
        if (B != null) {
            this.k = B.getBgBeanJson();
        }
        List list = (List) new Gson().fromJson(this.k, new c(this).getType());
        if (this.h != null) {
            this.e.setTitle(this.h.getTemplateName() + "(" + list.size() + ")");
        }
        this.i.setList(list);
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099969);
        this.k = "";
        this.tvGl.setVisibility(0);
        this.tvDel.setVisibility(8);
        RecyclerView recyclerView = this.rvCj;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        CjSelAdapter cjSelAdapter = new CjSelAdapter(new ArrayList());
        this.i = cjSelAdapter;
        cjSelAdapter.addChildClickViewIds(new int[]{R.id.iv_tc, R.id.card_content, R.id.iv_edite});
        this.i.setOnItemChildClickListener(new a());
        this.rvCj.setAdapter(this.i);
        U();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.m = intent.getLongExtra("cjzId", 0L);
        this.h = s.i().B(Long.valueOf(this.m));
    }
}
