package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseRecyclerAdapter;
import f.i_.a.a.a.g.d;
import f.r_.a.d.k0;
import f.r_.a.g.e;
import f.r_.a.n.g.s;
import f.w_.a.m.f;
import f.w_.a.m.i;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeSceneMainAdapter extends BaseRecyclerAdapter<TemplateEntity> {
    public c a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(LiveThemeSceneMainAdapter liveThemeSceneMainAdapter) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d {
        public final /* synthetic */ LiveThemeSceneSonAdapter a;
        public final /* synthetic */ TemplateEntity b;

        public b(LiveThemeSceneSonAdapter liveThemeSceneSonAdapter, TemplateEntity templateEntity) {
            this.a = liveThemeSceneSonAdapter;
            this.b = templateEntity;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            BgBean bgBean = (BgBean) this.a.getItem(i);
            TemplateEntity B = s.i().B(this.b.getId());
            if (B != null) {
                if (B.getServiceId() > 100000 && B.getZtType() != 1 && !f.w_.a.b.b.v() && !f.w_.a.b.b.g) {
                    e.f(e.O);
                    return;
                } else if (B.getServiceId() == 99999) {
                    long currentTimeMillis = System.currentTimeMillis() - B.getCreateTime();
                    if (!(f.w_.a.b.b.s() || (!f.w_.a.b.b.r() ? !f.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > ((float) f.w_.a.b.b.i) * 1.0f : ((float) currentTimeMillis) / 8.64E7f > ((float) f.w_.a.b.b.h) * 1.0f))) {
                        e.f(e.N);
                        return;
                    }
                }
            }
            if (f.r_.a.n.c.a != 0) {
                if (!f.w_.a.b.b.s()) {
                    e.d(e.V);
                    return;
                }
                int i2 = f.r_.a.n.c.a;
                if (i2 == 3 || i2 == 4) {
                    f.r_.a.n.c.l.clear();
                }
                AddBgBean f2 = f.r_.a.n.c.f(bgBean);
                if (f2 != null) {
                    f.r_.a.n.c.l.remove(f2);
                } else {
                    AddBgBean addBgBean = new AddBgBean();
                    addBgBean.setAddBgOrQgLocalPath(bgBean.getBgPath());
                    addBgBean.setBgBean((BgBean) f.c().fromJson(f.a(bgBean), BgBean.class));
                    if (!f.r_.a.n.c.a(addBgBean)) {
                        return;
                    }
                }
                q.a.a.c.c().l(new f.r_.a.d.b());
                return;
            }
            s.i().E();
            for (TemplateEntity templateEntity : s.i().x()) {
                templateEntity.setTemplateIsSel(false);
                s.i().H(templateEntity);
            }
            if (B == null) {
                return;
            }
            B.setTemplateIsSel(true);
            s.i().H(B);
            i.k("template_quit_sel_bg_index", i);
            i.l("template_quit_sel_id", B.getId().longValue());
            if (f.r_.a.g.f.a()) {
                q.a.a.c.c().l(new k0(B, i));
                f.w_.a.b.c.i().g(ShootSelSceneActivity.class);
            } else if (LiveThemeSceneMainAdapter.this.a != null) {
                LiveThemeSceneMainAdapter.this.a.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public LiveThemeSceneMainAdapter(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_live_theme_scene_main, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        RecyclerView view = baseViewHolder.getView(R.id.recycler_view);
        List list = (List) f.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setText("共" + list.size() + "个场景");
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        LiveThemeSceneSonAdapter liveThemeSceneSonAdapter = new LiveThemeSceneSonAdapter(R.layout.item_live_theme_scene_son, list);
        liveThemeSceneSonAdapter.setOnItemClickListener(new b(liveThemeSceneSonAdapter, templateEntity));
        view.setAdapter(liveThemeSceneSonAdapter);
    }

    public void c(c cVar) {
        this.a = cVar;
    }

    public void d(int i) {
    }
}
