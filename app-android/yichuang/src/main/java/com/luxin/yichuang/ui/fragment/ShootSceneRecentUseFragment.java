package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ShootSceneRecentUseAdapter;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import f.r.a.d.k0;
import f.r.a.n.g.s;
import f.w.a.g.e;
import f.w.a.m.f;
import f.w.a.m.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneRecentUseFragment extends BaseFragment {
    public ShootSceneRecentUseAdapter g;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(ShootSceneRecentUseFragment shootSceneRecentUseFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements f.i.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends e {
            public a() {
            }

            @Override // f.w.a.g.d
            public void c() {
                LmZbActivity.o6(ShootSceneRecentUseFragment.this.e());
            }
        }

        /* renamed from: com.luxin.yichuang.ui.fragment.ShootSceneRecentUseFragment$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0116b implements f.w.a.i.b.a {
            public final /* synthetic */ BgBean a;

            public C0116b(BgBean bgBean) {
                this.a = bgBean;
            }

            @Override // f.w.a.i.b.a
            public void affirm() {
                ShootSceneRecentUseFragment.this.g.getData().remove(this.a);
                ShootSceneRecentUseFragment.this.g.notifyDataSetChanged();
                String bgPath = this.a.getBgPath();
                if (f.r.a.n.c.m(bgPath)) {
                    f.w.a.m.e.e(bgPath);
                    f.w.a.m.a.b("aaat", "删除文件:" + bgPath);
                }
                TemplateEntity y = s.i().y();
                y.setBgBeanJson(f.c().toJson(ShootSceneRecentUseFragment.this.g.getData()));
                s.i().H(y);
            }

            @Override // f.w.a.i.b.a
            public void cancel() {
            }
        }

        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            BgBean bgBean = (BgBean) ShootSceneRecentUseFragment.this.g.getItem(i);
            int id = view.getId();
            if (id != 2131362795) {
                if (id != 2131364693) {
                    return;
                }
                TipPop tipPop = new TipPop(ShootSceneRecentUseFragment.this.e());
                tipPop.l0("拍同款场景删除不可恢复，是否确认删除？");
                tipPop.p0(new C0116b(bgBean));
                tipPop.a0();
                return;
            }
            TemplateEntity y = s.i().y();
            s.i().E();
            for (TemplateEntity templateEntity : s.i().m()) {
                if (templateEntity.getTemplateIsSel()) {
                    templateEntity.setTemplateIsSel(false);
                    s.i().H(templateEntity);
                }
            }
            y.setTemplateIsSel(true);
            s.i().H(y);
            i.k("template_quit_sel_bg_index", i);
            i.l("template_quit_sel_id", y.getId().longValue());
            if (f.r.a.g.f.a()) {
                q.a.a.c.c().l(new k0(y, i));
                f.w.a.b.c.i().g(ShootSelSceneActivity.class);
            } else {
                new f.w.a.g.c(ShootSceneRecentUseFragment.this.e()).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(ShootSceneRecentUseFragment shootSceneRecentUseFragment) {
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.layout_recycler_view;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.recyclerView.getLayoutParams();
        layoutParams.rightMargin = f.w.a.m.c.i(11.0f);
        layoutParams.leftMargin = f.w.a.m.c.i(11.0f);
        this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
        f.w.a.m.a.b("aaat", "ThemeShootSceneFragment_onResume");
        TemplateEntity y = s.i().y();
        List list = (List) new Gson().fromJson(y.getBgBeanJson(), new a(this).getType());
        if (list == null) {
            list = new ArrayList();
        }
        boolean z = false;
        for (BgBean bgBean : new ArrayList(list)) {
            if (!f.w.a.m.e.q(bgBean.getBgPath())) {
                list.remove(bgBean);
                z = true;
            }
        }
        if (z) {
            y.setBgBeanJson(f.c().toJson(list));
            s.i().H(y);
        }
        this.g = new ShootSceneRecentUseAdapter(new ArrayList());
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("暂无最近使用场景");
        noDataView.setMarginTop(50);
        this.g.setEmptyView(noDataView);
        this.g.addChildClickViewIds(new int[]{R.id.iv_theme_scene_cover, R.id.tv_delete});
        this.g.setOnItemChildClickListener(new b());
        this.recyclerView.setAdapter(this.g);
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        Collection collection = (List) new Gson().fromJson(s.i().y().getBgBeanJson(), new c(this).getType());
        if (collection == null) {
            collection = new ArrayList();
        }
        this.g.setList(collection);
    }
}
