package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantClassifyManagerAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p;
import glide.r_.a.n.d;
import glide.r_.a.n.g.m;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyManagerDetailActivity extends BaseActivity {
    public static int j = 105;
    public static int k = 104;
    public List<PendantClassifyEntity> g = new ArrayList();
    public PendantClassifyManagerAdapter h;
    public boolean i;

    @BindView(R.id.rv_classify_manager)
    public RecyclerView rvClassifyManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.act.PendantClassifyManagerDetailActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0057a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ PendantClassifyEntity b;

            public ViewOnClickListenerC0057a(InputMarqueeDialog inputMarqueeDialog, PendantClassifyEntity pendantClassifyEntity) {
                this.a = inputMarqueeDialog;
                this.b = pendantClassifyEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (!TextUtils.isEmpty(a)) {
                    if (!PendantClassifyManagerDetailActivity.this.J(a) && !a.equals("未分类")) {
                        this.b.setPendantClassifyName(a);
                        glide.w_.a.m.b.f("分类名称修改成功");
                        PendantClassifyManagerDetailActivity.this.i = true;
                        m.b().i(this.b);
                        PendantClassifyManagerDetailActivity.this.h.notifyDataSetChanged();
                        q.a.a.c.c().l(new p("pendant_classify_refresh"));
                        this.a.dismiss();
                        PendantClassifyManagerDetailActivity.this.K();
                        return;
                    }
                    glide.w_.a.m.b.f("分类名称已存在");
                    return;
                }
                glide.w_.a.m.b.f("分类名称不能为空");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.w_.a.i.b.a {
            public final /* synthetic */ PendantClassifyEntity a;
            public final /* synthetic */ TipPop b;

            public b(PendantClassifyEntity pendantClassifyEntity, TipPop tipPop) {
                this.a = pendantClassifyEntity;
                this.b = tipPop;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                m.b().a(this.a);
                PendantClassifyManagerDetailActivity.this.g.remove(this.a);
                glide.w_.a.m.b.f("分类删除成功");
                PendantClassifyManagerDetailActivity.this.i = true;
                PendantClassifyManagerDetailActivity.this.h.notifyDataSetChanged();
                q.a.a.c.c().l(new p("pendant_classify_refresh"));
                this.b.f();
                PendantClassifyManagerDetailActivity.this.K();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                this.b.f();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ int b;
            public final /* synthetic */ PendantClassifyEntity c;

            public c(InputMarqueeDialog inputMarqueeDialog, int i, PendantClassifyEntity pendantClassifyEntity) {
                this.a = inputMarqueeDialog;
                this.b = i;
                this.c = pendantClassifyEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int c = this.a.c();
                if (c != this.b) {
                    if (c > 0 && c <= PendantClassifyManagerDetailActivity.this.g.size()) {
                        PendantClassifyManagerDetailActivity.this.g.remove(this.c);
                        PendantClassifyManagerDetailActivity.this.g.add(c, this.c);
                        long currentTimeMillis = System.currentTimeMillis();
                        int i = -1;
                        for (PendantClassifyEntity pendantClassifyEntity : PendantClassifyManagerDetailActivity.this.g) {
                            i++;
                            pendantClassifyEntity.setOrderTime(i + currentTimeMillis);
                            if (pendantClassifyEntity.getId() != null) {
                                m.b().i(pendantClassifyEntity);
                            }
                        }
                        PendantClassifyManagerDetailActivity.this.h.notifyDataSetChanged();
                        q.a.a.c.c().l(new p("pendant_classify_refresh"));
                        glide.w_.a.m.b.f("位置调整成功");
                        PendantClassifyManagerDetailActivity.this.i = true;
                        this.a.dismiss();
                        PendantClassifyManagerDetailActivity.this.K();
                        return;
                    }
                    glide.w_.a.m.b.f("请输入1~" + PendantClassifyManagerDetailActivity.this.g.size() + "的排序");
                    return;
                }
                this.a.dismiss();
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantClassifyEntity pendantClassifyEntity = (PendantClassifyEntity) PendantClassifyManagerDetailActivity.this.g.get(i);
            int id = view.getId();
            if (id == 2131364445) {
                TipPop tipPop = new TipPop(PendantClassifyManagerDetailActivity.this);
                tipPop.n0(17);
                tipPop.l0("是否要删除此分类呢？\n（删除分类不会删除里面的挂件）");
                tipPop.p0(new b(pendantClassifyEntity, tipPop));
                tipPop.a0();
                return;
            }
            if (id == 2131364487) {
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(PendantClassifyManagerDetailActivity.this);
                inputMarqueeDialog.show();
                inputMarqueeDialog.m(pendantClassifyEntity.getPendantClassifyName());
                inputMarqueeDialog.j();
                inputMarqueeDialog.d();
                inputMarqueeDialog.g(i, PendantClassifyManagerDetailActivity.this.g.size());
                inputMarqueeDialog.h(new c(inputMarqueeDialog, i, pendantClassifyEntity));
                return;
            }
            if (id != 2131364521) {
                return;
            }
            InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(PendantClassifyManagerDetailActivity.this);
            inputMarqueeDialog2.show();
            inputMarqueeDialog2.s("改名字");
            inputMarqueeDialog2.m(pendantClassifyEntity.getPendantClassifyName());
            inputMarqueeDialog2.k("请输入分类名称");
            inputMarqueeDialog2.j();
            inputMarqueeDialog2.h(new ViewOnClickListenerC0057a(inputMarqueeDialog2, pendantClassifyEntity));
        }
    }

    public static void L(Activity activity) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) PendantClassifyManagerDetailActivity.class), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void E() {
        Intent intent = new Intent();
        intent.putExtra("isChangeData", this.i);
        setResult(k, intent);
        finish();
    }

    public final boolean J(String str) {
        Iterator<PendantClassifyEntity> it = this.g.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantClassifyName())) {
                return true;
            }
        }
        return false;
    }

    public void K() {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D('v' + glide.a(m.b().e()));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_classify_manager_detail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("isChangeData", this.i);
        setResult(k, intent);
        finish();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.g.clear();
        this.g.addAll(m.b().f());
        this.h.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("挂件分类管理");
        if (d.e) {
            this.e.setTitle("贴纸分类管理");
        }
        this.g = new ArrayList();
        this.h = new PendantClassifyManagerAdapter(this.g);
        this.rvClassifyManager.setLayoutManager(new LinearLayoutManager(this));
        this.rvClassifyManager.setAdapter(this.h);
        this.h.addChildClickViewIds(new int[]{R.id.tv_btn_rename, R.id.tv_btn_del, R.id.tv_btn_order});
        this.h.setOnItemChildClickListener(new a());
    }
}
