package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TemplateAdapter2;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import glide.i_.a.a.a.g.d;
import glide.r_.a.g.e;
import glide.r_.a.n.g.s;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneSelThemePop extends BasePopupWindow {
    public TemplateAdapter2 k;
    public b l;
    public TemplateEntity m;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (((TemplateEntity) SceneSelThemePop.this.k.getItem(i)).getServiceId() > 100000 && ((TemplateEntity) SceneSelThemePop.this.k.getItem(i)).getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                e.f(e.O);
                return;
            }
            SceneSelThemePop sceneSelThemePop = SceneSelThemePop.this;
            sceneSelThemePop.m = (TemplateEntity) sceneSelThemePop.k.getItem(i);
            if (SceneSelThemePop.this.k.b() != i) {
                SceneSelThemePop.this.k.c(i);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(TemplateEntity templateEntity);
    }

    public SceneSelThemePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        l().setFocusable(false);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TemplateAdapter2 templateAdapter2 = new TemplateAdapter2(s.i().n(false));
        this.k = templateAdapter2;
        templateAdapter2.setOnItemClickListener(new a());
        this.recyclerView.setAdapter(this.k);
    }

    public View b() {
        View e = e(R.layout.pop_scene_sel_theme);
        ButterKnife.bind(this, e);
        return e;
    }

    public void g0(b bVar) {
        this.l = bVar;
    }

    @OnClick({R.id.tv_close, R.id.tv_add, R.id.fl_create_new})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362172) {
            b bVar = this.l;
            if (bVar != null) {
                bVar.a(null);
            }
            f();
            return;
        }
        if (id != 2131364289) {
            if (id != 2131364615) {
                return;
            }
            f();
            return;
        }
        TemplateEntity templateEntity = this.m;
        if (templateEntity == null) {
            glide.w_.a.m.b.f("请先选择要加到哪个场景组");
            return;
        }
        b bVar2 = this.l;
        if (bVar2 != null) {
            bVar2.a(templateEntity);
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
