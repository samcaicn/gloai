package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantBatchClassifyTabAdapter;
import com.luxin.yichuang.adapter.PendantClassifyBitchManagerAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.ChoiseClassifyPop;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.p;
import glide.r_.a.n.g.m;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantBatchClassifyActivity extends BaseActivity {
    public PendantBatchClassifyTabAdapter g;
    public List<PendantClassifyEntity> h;

    @BindView(2131362730)
    public ImageView ivSelect;
    public List<PendantCustomEntity> j;
    public PendantClassifyBitchManagerAdapter k;
    public List<PendantCustomEntity> l;
    public String p;

    @BindView(R.id.rv_classify)
    public RecyclerView rvClassify;

    @BindView(R.id.rv_pendant)
    public RecyclerView rvPendant;

    @BindView(R.id.tv_all_select)
    public TextView tvAllSelect;

    @BindView(R.id.tv_btn_ok)
    public TextView tvBtnOk;

    @BindView(R.id.tv_gj_or_tz_text)
    public TextView tvGjOrTzText;

    @BindView(R.id.tv_moveto_desc)
    public TextView tvMovetoDesc;
    public int i = 0;
    public List<Long> m = new ArrayList();
    public int n = 0;
    public int o = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() == 2131363886 && i != PendantBatchClassifyActivity.this.i) {
                ((PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(PendantBatchClassifyActivity.this.i)).setSel(false);
                ((PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(i)).setSel(true);
                PendantBatchClassifyActivity.this.i = i;
                PendantBatchClassifyActivity.this.g.notifyDataSetChanged();
                PendantBatchClassifyActivity.this.U();
                if (((PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(PendantBatchClassifyActivity.this.i)).isSelAll()) {
                    PendantBatchClassifyActivity.this.ivSelect.setImageResource(R.drawable.ic_classify_selector);
                } else {
                    PendantBatchClassifyActivity.this.ivSelect.setImageResource(R.drawable.ic_classify_unselector);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) PendantBatchClassifyActivity.this.j.get(i);
            if (view.getId() != 2131363280) {
                return;
            }
            if (PendantBatchClassifyActivity.this.m.contains(pendantCustomEntity.getId())) {
                PendantBatchClassifyActivity.this.m.remove(pendantCustomEntity.getId());
                pendantCustomEntity.setSel(false);
                ((PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(PendantBatchClassifyActivity.this.i)).setSelAll(false);
                PendantBatchClassifyActivity.this.ivSelect.setImageResource(R.drawable.ic_classify_unselector);
            } else {
                PendantBatchClassifyActivity.this.m.add(pendantCustomEntity.getId());
                pendantCustomEntity.setSel(true);
            }
            PendantBatchClassifyActivity.this.k.notifyDataSetChanged();
            PendantBatchClassifyActivity.this.tvMovetoDesc.setText("已选中" + PendantBatchClassifyActivity.this.m.size() + "个挂件");
            if (glide.r_.a.n.d.e) {
                PendantBatchClassifyActivity.this.tvMovetoDesc.setText("已选中" + PendantBatchClassifyActivity.this.m.size() + "个贴纸");
            }
            boolean z = true;
            for (int i2 = 0; i2 < PendantBatchClassifyActivity.this.j.size(); i2++) {
                if (!((PendantCustomEntity) PendantBatchClassifyActivity.this.j.get(i2)).isSel()) {
                    z = false;
                }
            }
            if (z) {
                ((PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(PendantBatchClassifyActivity.this.i)).setSelAll(true);
                PendantBatchClassifyActivity.this.ivSelect.setImageResource(R.drawable.ic_classify_selector);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public c(PendantBatchClassifyActivity pendantBatchClassifyActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<Long>> {
        public d(PendantBatchClassifyActivity pendantBatchClassifyActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<Long>> {
        public e(PendantBatchClassifyActivity pendantBatchClassifyActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements ChoiseClassifyPop.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<Long>> {
            public a(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<Long>> {
            public b(f fVar) {
            }
        }

        public f() {
        }

        @Override // com.luxin.yichuang.pop.ChoiseClassifyPop.b
        public void a(int i) {
            PendantBatchClassifyActivity.this.n = i;
            PendantClassifyEntity pendantClassifyEntity = (PendantClassifyEntity) PendantBatchClassifyActivity.this.h.get(PendantBatchClassifyActivity.this.n);
            for (PendantClassifyEntity pendantClassifyEntity2 : PendantBatchClassifyActivity.this.h) {
                boolean z = false;
                if (pendantClassifyEntity.getPendantClassifyName().equals(pendantClassifyEntity2.getPendantClassifyName())) {
                    List list = (List) glide.w_.a.m.f.c().fromJson(pendantClassifyEntity2.getPendantClassifyListIdsJson(), new a(this).getType());
                    if (list == null) {
                        list = new ArrayList();
                    }
                    for (Long l : PendantBatchClassifyActivity.this.m) {
                        if (!list.contains(l)) {
                            list.add(l);
                            z = true;
                        }
                    }
                    pendantClassifyEntity2.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(list));
                } else {
                    List list2 = (List) glide.w_.a.m.f.c().fromJson(pendantClassifyEntity2.getPendantClassifyListIdsJson(), new b(this).getType());
                    if (list2 == null) {
                        list2 = new ArrayList();
                    }
                    for (Long l2 : PendantBatchClassifyActivity.this.m) {
                        if (list2.contains(l2)) {
                            list2.remove(l2);
                            z = true;
                        }
                    }
                    pendantClassifyEntity2.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(list2));
                }
                if (z && !pendantClassifyEntity2.getPendantClassifyName().equals("未分类")) {
                    m.b().i(pendantClassifyEntity2);
                }
            }
            PendantBatchClassifyActivity.this.m.clear();
            PendantBatchClassifyActivity.this.U();
            if (glide.r_.a.n.d.e) {
                glide.w_.a.m.b.f("贴纸移动成功");
            } else {
                glide.w_.a.m.b.f("挂件移动成功");
            }
            q.a.a.c.c().l(new p("pendant_classify_refresh"));
            PendantBatchClassifyActivity.this.V();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public g(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("分类名称不能为空");
                return;
            }
            if (a.length() > 5) {
                glide.w_.a.m.b.f("分类名称不能超过5个字");
                return;
            }
            if (PendantBatchClassifyActivity.this.T(a) || a.equals("未分类")) {
                glide.w_.a.m.b.f("该分类名称已存在");
                return;
            }
            glide.w_.a.m.b.f("添加成功");
            PendantClassifyEntity pendantClassifyEntity = new PendantClassifyEntity(null, a, "", System.currentTimeMillis(), glide.r_.a.n.d.e ? 1 : 0);
            PendantBatchClassifyActivity.this.h.add(pendantClassifyEntity);
            PendantBatchClassifyActivity.this.g.notifyDataSetChanged();
            m.b().c(pendantClassifyEntity);
            q.a.a.c.c().l(new p("pendant_classify_refresh"));
            this.a.dismiss();
            PendantBatchClassifyActivity.this.V();
        }
    }

    public static void W(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) PendantBatchClassifyActivity.class);
        intent.putExtra("currentSelTabPosition", i);
        context.startActivity(intent);
    }

    public final void P() {
        if (glide.r_.a.n.d.e) {
            this.p = "贴纸分类" + this.o;
        } else {
            this.p = "挂件分类" + this.o;
        }
        if (T(this.p)) {
            this.o++;
            P();
        }
    }

    public List<PendantCustomEntity> Q() {
        if (!glide.r_.a.n.d.e) {
            ArrayList arrayList = new ArrayList();
            List<Long> list = (List) glide.w_.a.m.f.c().fromJson(this.h.get(this.i).getPendantClassifyListIdsJson(), new e(this).getType());
            if (list != null && list.size() > 0) {
                for (Long l : list) {
                    Iterator<PendantCustomEntity> it = this.l.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            PendantCustomEntity next = it.next();
                            if (l.equals(next.getId())) {
                                next.setSel(false);
                                if (this.m.contains(next.getId())) {
                                    next.setSel(true);
                                }
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        List<BgBean.RelevancePendantBean> list2 = (List) glide.w_.a.m.f.c().fromJson(u.a().c().getPendantListJson(), new c(this).getType());
        if (list2 == null) {
            list2 = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        List<Long> list3 = (List) glide.w_.a.m.f.c().fromJson(this.h.get(this.i).getPendantClassifyListIdsJson(), new d(this).getType());
        if (list3 != null && list3.size() > 0) {
            for (Long l2 : list3) {
                for (BgBean.RelevancePendantBean relevancePendantBean : list2) {
                    if (l2.equals(Long.valueOf(relevancePendantBean.getId()))) {
                        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
                        pendantCustomEntity.setSel(false);
                        if (this.m.contains(pendantCustomEntity.getId())) {
                            pendantCustomEntity.setSel(true);
                        }
                        arrayList2.add(pendantCustomEntity);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final void R(int i) {
        this.h.clear();
        List<Long> h = m.b().h();
        PendantClassifyEntity pendantClassifyEntity = new PendantClassifyEntity();
        pendantClassifyEntity.setPendantClassifyName("未分类");
        pendantClassifyEntity.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(h));
        this.h.add(pendantClassifyEntity);
        List<PendantClassifyEntity> f2 = m.b().f();
        if (f2 != null && f2.size() > 0) {
            this.h.addAll(f2);
        }
        this.i = i;
        List<PendantClassifyEntity> list = this.h;
        if (list != null && list.size() > 0) {
            if (this.i >= this.h.size()) {
                this.i = 0;
            }
            this.h.get(this.i).setSel(true);
        }
        this.g.notifyDataSetChanged();
        this.l = n.c().f();
        U();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S() {
        this.rvClassify.setLayoutManager(new LinearLayoutManager(this));
        this.h = new ArrayList();
        PendantBatchClassifyTabAdapter pendantBatchClassifyTabAdapter = new PendantBatchClassifyTabAdapter(this.h);
        this.g = pendantBatchClassifyTabAdapter;
        pendantBatchClassifyTabAdapter.b(true);
        this.rvClassify.setAdapter(this.g);
        this.g.addChildClickViewIds(new int[]{R.id.rl_root_view});
        this.g.setOnItemChildClickListener(new a());
        this.rvPendant.setLayoutManager(new GridLayoutManager(this, 3));
        this.j = new ArrayList();
        PendantClassifyBitchManagerAdapter pendantClassifyBitchManagerAdapter = new PendantClassifyBitchManagerAdapter(this, this.j);
        this.k = pendantClassifyBitchManagerAdapter;
        this.rvPendant.setAdapter(pendantClassifyBitchManagerAdapter);
        this.k.addChildClickViewIds(new int[]{R.id.ll_pendant_container});
        this.k.setOnItemChildClickListener(new b());
    }

    public final boolean T(String str) {
        Iterator<PendantClassifyEntity> it = this.h.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantClassifyName())) {
                return true;
            }
        }
        return false;
    }

    public void U() {
        this.j.clear();
        this.j.addAll(Q());
        this.k.notifyDataSetChanged();
        this.tvMovetoDesc.setText("已选中" + this.m.size() + "个挂件");
        if (glide.r_.a.n.d.e) {
            this.tvMovetoDesc.setText("已选中" + this.m.size() + "个贴纸");
        }
    }

    public void V() {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D('v' + glide.w_.a.m.f.a(m.b().e()));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_pendant_batch_classify;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == PendantClassifyManagerDetailActivity.j && intent != null && intent.getBooleanExtra("isChangeData", false)) {
            R(this.i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({2131362730, R.id.tv_all_select, R.id.tv_btn_ok, R.id.fl_btn_create_classify, R.id.tv_btn_manager})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_btn_create_classify /* 2131362155 */:
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(this);
                inputMarqueeDialog.h(new g(inputMarqueeDialog));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("新建分类");
                this.o = this.h.size();
                P();
                inputMarqueeDialog.m(this.p);
                inputMarqueeDialog.k("请输入分类名称");
                inputMarqueeDialog.j();
                return;
            case 2131362730:
            case R.id.tv_all_select /* 2131364312 */:
                PendantClassifyEntity pendantClassifyEntity = this.h.get(this.i);
                boolean z = !pendantClassifyEntity.isSelAll();
                pendantClassifyEntity.setSelAll(z);
                if (z) {
                    this.ivSelect.setImageResource(R.drawable.ic_classify_selector);
                    for (PendantCustomEntity pendantCustomEntity : this.j) {
                        if (!this.m.contains(pendantCustomEntity.getId())) {
                            this.m.add(pendantCustomEntity.getId());
                        }
                        pendantCustomEntity.setSel(true);
                    }
                } else {
                    this.ivSelect.setImageResource(R.drawable.ic_classify_unselector);
                    for (PendantCustomEntity pendantCustomEntity2 : this.j) {
                        if (this.m.contains(pendantCustomEntity2.getId())) {
                            this.m.remove(pendantCustomEntity2.getId());
                        }
                        pendantCustomEntity2.setSel(false);
                    }
                }
                this.tvMovetoDesc.setText("已选中" + this.m.size() + "个挂件");
                if (glide.r_.a.n.d.e) {
                    this.tvMovetoDesc.setText("已选中" + this.m.size() + "个贴纸");
                }
                this.k.notifyDataSetChanged();
                return;
            case R.id.tv_btn_manager /* 2131364478 */:
                PendantClassifyManagerDetailActivity.L(this);
                return;
            case R.id.tv_btn_ok /* 2131364486 */:
                if (this.m.size() != 0) {
                    ChoiseClassifyPop choiseClassifyPop = new ChoiseClassifyPop(this, this.h);
                    choiseClassifyPop.a0();
                    choiseClassifyPop.f0(new f());
                    return;
                } else if (glide.r_.a.n.d.e) {
                    glide.w_.a.m.b.f("请选择需要移动的贴纸");
                    return;
                } else {
                    glide.w_.a.m.b.f("请选择需要移动的挂件");
                    return;
                }
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        int intExtra = getIntent().getIntExtra("currentSelTabPosition", 0);
        this.i = intExtra;
        R(intExtra);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("批量分类");
        this.e.a();
        this.e.setIvBg(2131099969);
        this.e.f(0);
        this.tvGjOrTzText.setText("请选择挂件");
        if (glide.r_.a.n.d.e) {
            this.tvGjOrTzText.setText("请选择贴纸");
        }
        S();
    }
}
