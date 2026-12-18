package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.YunJinGlAdapter;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.YunJinEditPop;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.i_.a.a.a.g.b;
import glide.r_.a.d.y;
import glide.r_.a.n.g.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinGlActivity extends BaseActivity {
    public YunJinGlAdapter g;
    public List<YunJinEntity> h = new ArrayList();

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements b {
        public final /* synthetic */ List a;

        /* renamed from: com.luxin.yichuang.ui.act.YunJinGlActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0092a implements YunJinEditPop.a {
            public final /* synthetic */ int a;
            public final /* synthetic */ YunJinEditPop b;

            /* renamed from: com.luxin.yichuang.ui.act.YunJinGlActivity$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class ViewOnClickListenerC0093a implements View.OnClickListener {
                public final /* synthetic */ InputMarqueeDialog a;
                public final /* synthetic */ YunJinEntity b;

                public ViewOnClickListenerC0093a(InputMarqueeDialog inputMarqueeDialog, YunJinEntity yunJinEntity) {
                    this.a = inputMarqueeDialog;
                    this.b = yunJinEntity;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String a = this.a.a();
                    if (TextUtils.isEmpty(a)) {
                        glide.w_.a.m.b.f("运镜名称不能为空");
                        return;
                    }
                    boolean z = !a.equals(this.b.getYunJinName());
                    Iterator it = YunJinGlActivity.this.h.iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(((YunJinEntity) it.next()).getYunJinName(), a)) {
                            glide.w_.a.m.b.f("运镜名称已经存在");
                            return;
                        }
                    }
                    if (!z) {
                        this.a.dismiss();
                        return;
                    }
                    this.b.setYunJinName(a);
                    YunJinGlActivity.this.g.notifyDataSetChanged();
                    this.a.dismiss();
                    v.e().j(this.b);
                    q.a.a.c.c().l(new y(10));
                }
            }

            /* renamed from: com.luxin.yichuang.ui.act.YunJinGlActivity$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements View.OnClickListener {
                public final /* synthetic */ InputMarqueeDialog a;
                public final /* synthetic */ YunJinEntity b;

                public b(InputMarqueeDialog inputMarqueeDialog, YunJinEntity yunJinEntity) {
                    this.a = inputMarqueeDialog;
                    this.b = yunJinEntity;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int c = this.a.c();
                    C0092a c0092a = C0092a.this;
                    if (!(c0092a.a != c)) {
                        this.a.dismiss();
                        return;
                    }
                    List<YunJinEntity> data = YunJinGlActivity.this.g.getData();
                    data.remove(this.b);
                    data.add(c, this.b);
                    int i = v.e().a;
                    for (YunJinEntity yunJinEntity : data) {
                        yunJinEntity.setPx(i);
                        i++;
                        v.e().j(yunJinEntity);
                    }
                    YunJinGlActivity.this.g.notifyDataSetChanged();
                    q.a.a.c.c().l(new y(10));
                    glide.w_.a.m.b.f("位置调整成功");
                    C0092a.this.b.f();
                    this.a.dismiss();
                }
            }

            /* renamed from: com.luxin.yichuang.ui.act.YunJinGlActivity$a$a$c */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class c implements glide.w_.a.i.b.a {
                public final /* synthetic */ YunJinEntity a;

                public c(YunJinEntity yunJinEntity) {
                    this.a = yunJinEntity;
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    C0092a.this.b.f();
                    v.e().a(this.a);
                    a.this.a.remove(this.a);
                    YunJinGlActivity.this.g.notifyDataSetChanged();
                    q.a.a.c.c().l(new y(10));
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public C0092a(int i, YunJinEditPop yunJinEditPop) {
                this.a = i;
                this.b = yunJinEditPop;
            }

            /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YunJinGlActivity] */
            /* JADX WARN: Type inference failed for: r1v18, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YunJinGlActivity] */
            /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YunJinGlActivity] */
            @Override // com.luxin.yichuang.pop.YunJinEditPop.a
            public void a(int i) {
                YunJinEntity yunJinEntity = (YunJinEntity) YunJinGlActivity.this.g.getItem(this.a);
                if (i == 1) {
                    var r1 = YunJinGlActivity.this;
                    r1.l();
                    InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(r1);
                    inputMarqueeDialog.h(new ViewOnClickListenerC0093a(inputMarqueeDialog, yunJinEntity));
                    inputMarqueeDialog.show();
                    inputMarqueeDialog.s("改名字");
                    inputMarqueeDialog.m(yunJinEntity.getYunJinName());
                    inputMarqueeDialog.k("请输入运镜名称");
                    inputMarqueeDialog.j();
                    return;
                }
                if (i == 2) {
                    var r12 = YunJinGlActivity.this;
                    r12.l();
                    InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(r12);
                    inputMarqueeDialog2.h(new b(inputMarqueeDialog2, yunJinEntity));
                    inputMarqueeDialog2.show();
                    inputMarqueeDialog2.j();
                    inputMarqueeDialog2.d();
                    inputMarqueeDialog2.m(yunJinEntity.getYunJinName());
                    inputMarqueeDialog2.u(this.a, YunJinGlActivity.this.g.getData().size());
                    return;
                }
                if (i == 3) {
                    var r13 = YunJinGlActivity.this;
                    r13.l();
                    TipPop tipPop = new TipPop(r13);
                    tipPop.l0("是否删除该运镜？");
                    tipPop.i0("删除");
                    tipPop.p0(new c(yunJinEntity));
                    tipPop.a0();
                }
            }
        }

        public a(List list) {
            this.a = list;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YunJinGlActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131363116) {
                return;
            }
            var r2 = YunJinGlActivity.this;
            r2.l();
            YunJinEditPop yunJinEditPop = new YunJinEditPop(r2);
            yunJinEditPop.e0(new C0092a(i, yunJinEditPop));
            yunJinEditPop.a0();
        }
    }

    public static void H(Context context) {
        context.startActivity(new Intent(context, (Class<?>) YunJinGlActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_yun_jin_gl;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("运镜管理");
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.h.clear();
        this.h.addAll(v.e().i());
        ArrayList arrayList = new ArrayList();
        for (YunJinEntity yunJinEntity : this.h) {
            if (yunJinEntity.getPx() > v.e().a) {
                arrayList.add(yunJinEntity);
            }
        }
        this.g = new YunJinGlAdapter(arrayList);
        l();
        NoDataView noDataView = new NoDataView(this);
        noDataView.setHint("没有找到自定义的运镜~");
        this.g.setEmptyView(noDataView);
        this.g.addChildClickViewIds(new int[]{R.id.ll_edit});
        this.g.setOnItemChildClickListener(new a(arrayList));
        this.recyclerView.setAdapter(this.g);
    }
}
