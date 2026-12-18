package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TemplateManageAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.i0;
import glide.r_.a.d.s0;
import glide.r_.a.n.g.s;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateManageActivity extends BaseActivity {
    public boolean g;
    public TemplateManageAdapter h;

    @BindView(R.id.iv_checkbox)
    public ImageView ivCheckbox;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_sel_num)
    public TextView tvSelNum;
    public final Gson i = new Gson();
    public final List<LiveThemeBean> j = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TemplateManageActivity.this.M();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            TemplateManageActivity.this.j.clear();
            TemplateManageActivity.this.j.addAll(baseObjectResponse.getData());
            TemplateManageActivity.this.M();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            TemplateManageActivity.this.M();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Comparator<TemplateEntity> {
        public b(TemplateManageActivity templateManageActivity) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TemplateEntity templateEntity, TemplateEntity templateEntity2) {
            int templateOrder = templateEntity.getTemplateOrder();
            long templateOrder2 = templateEntity2.getTemplateOrder();
            long j = templateOrder;
            if (j > templateOrder2) {
                return 1;
            }
            return j == templateOrder2 ? 0 : -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TemplateEntity templateEntity = (TemplateEntity) TemplateManageActivity.this.h.getData().get(i);
            boolean z = !templateEntity.isCheck();
            templateEntity.setCheck(z);
            Iterator it = TemplateManageActivity.this.h.getData().iterator();
            boolean z2 = true;
            int i2 = 0;
            while (it.hasNext()) {
                if (((TemplateEntity) it.next()).isCheck()) {
                    i2++;
                } else {
                    z2 = false;
                }
            }
            if (!z) {
                TemplateManageActivity.this.ivCheckbox.setImageResource(2131231249);
                TemplateManageActivity.this.g = false;
            } else if (z2) {
                TemplateManageActivity.this.ivCheckbox.setImageResource(2131231248);
                TemplateManageActivity.this.g = true;
            }
            TemplateManageActivity.this.tvSelNum.setText(i2 + "个场景组");
            TemplateManageActivity.this.h.notifyItemChanged(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(d dVar) {
            }
        }

        public d(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            int i = 0;
            boolean z = false;
            for (TemplateEntity templateEntity : this.a) {
                if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null && templateEntity.getTemplateIsSel()) {
                    z = true;
                }
                for (BgBean bgBean : (List) TemplateManageActivity.this.i.fromJson(templateEntity.getBgBeanJson(), new a(this).getType())) {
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
            s.i().h(this.a);
            TemplateManageActivity.this.h.getData().removeAll(this.a);
            i0 i0Var = new i0();
            i0Var.j(1);
            i0Var.f(true);
            if (TemplateManageActivity.this.h.getData().size() > 0) {
                while (i < TemplateManageActivity.this.h.getData().size()) {
                    TemplateEntity templateEntity2 = (TemplateEntity) TemplateManageActivity.this.h.getData().get(i);
                    if (z && i == 0 && glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                        templateEntity2.setTemplateIsSel(true);
                        i0Var.h(templateEntity2);
                    }
                    i++;
                    templateEntity2.setTemplateOrder(i);
                }
                s.i().l(TemplateManageActivity.this.h.getData());
                TemplateManageActivity.this.h.notifyDataSetChanged();
            } else {
                new glide.r_.a.n.a().a(z);
                TemplateEntity r = s.i().r();
                if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null && z) {
                    i0Var.h(r);
                }
                TemplateManageActivity.this.N();
                glide.w_.a.m.b.f("已经为您重新添加默认场景组~");
            }
            q.a.a.c.c().l(i0Var);
            q.a.a.c.c().l(new s0());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Comparator<TemplateEntity> {
        public e(TemplateManageActivity templateManageActivity) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TemplateEntity templateEntity, TemplateEntity templateEntity2) {
            int templateOrder = templateEntity.getTemplateOrder();
            long templateOrder2 = templateEntity2.getTemplateOrder();
            long j = templateOrder;
            if (j > templateOrder2) {
                return 1;
            }
            return j == templateOrder2 ? 0 : -1;
        }
    }

    public static void O(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TemplateManageActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        if (this.h == null) {
            return;
        }
        boolean z = true;
        ArrayList arrayList = new ArrayList();
        for (TemplateEntity templateEntity : this.h.getData()) {
            if (templateEntity.isCheck()) {
                arrayList.add(templateEntity);
            }
            if (z && !templateEntity.isCheck() && !templateEntity.getIsHide()) {
                z = false;
            }
        }
        if (z) {
            glide.w_.a.m.b.f("请至少保留一个可用场景组");
            return;
        }
        if (arrayList.size() == 0) {
            glide.w_.a.m.b.f("请至少选中一个场景组");
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("场景组删除后将不能恢复，是否需要删除？");
        tipPop.i0("同意");
        tipPop.j0("不同意");
        tipPop.p0(new d(arrayList));
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        List<TemplateEntity> m = s.i().m();
        Collections.sort(m, new b(this));
        TemplateManageAdapter templateManageAdapter = new TemplateManageAdapter(m);
        this.h = templateManageAdapter;
        templateManageAdapter.c(this.j);
        this.h.addChildClickViewIds(new int[]{R.id.card_content});
        this.h.addChildClickViewIds(new int[]{R.id.checkbox_is_sel});
        this.h.setOnItemChildClickListener(new c());
        this.recyclerView.setAdapter(this.h);
        l();
        this.h.setEmptyView(new NoDataView(this));
    }

    public final void N() {
        List<TemplateEntity> m = s.i().m();
        Collections.sort(m, new e(this));
        this.h.setList(m);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_template_manage;
    }

    @OnClick({R.id.ll_checkbox, R.id.tv_delete})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131363064) {
            if (id != 2131364693) {
                return;
            }
            L();
            return;
        }
        boolean z = !this.g;
        this.g = z;
        if (z) {
            this.ivCheckbox.setImageResource(2131231248);
            this.tvSelNum.setText(this.h.getData().size() + "个场景组");
        } else {
            this.ivCheckbox.setImageResource(2131231249);
            this.tvSelNum.setText("0个场景组");
        }
        this.h.a(this.g);
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("场景组管理");
        this.e.f(0);
        this.e.setIvBg(2131099969);
        this.e.a();
        this.tvSelNum.setText("0个场景组");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U2().f(k()), new a());
    }
}
