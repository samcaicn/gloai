package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeSceneMainAdapter;
import com.luxin.yichuang.adapter.LiveThemeSceneSonAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.view.NoDataView;
import glide.r_.a.d.k0;
import glide.r_.a.d.q0;
import glide.r_.a.n.g.s;
import glide.w_.a.g.e;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeSceneFragment extends BaseFragment {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public LiveThemeSceneSonAdapter g;
    public List<TemplateEntity> h = new ArrayList();
    public List<BgBean> i = new ArrayList();
    public LiveThemeSceneMainAdapter j;
    public int k;
    public boolean l;
    public LinearLayoutManager m;
    public boolean n;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.recycler_view_search)
    public RecyclerView recyclerViewSearch;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements LiveThemeSceneMainAdapter.c {

        /* renamed from: com.luxin.yichuang.ui.fragment.LiveThemeSceneFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0100a extends e {
            public C0100a() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                if (LiveThemeSceneFragment.this.k != 1) {
                    LmZbActivity.o6(LiveThemeSceneFragment.this.e());
                } else {
                    s.i().d();
                    LmZbActivity.m6(LiveThemeSceneFragment.this.e());
                }
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.adapter.LiveThemeSceneMainAdapter.c
        public void a() {
            new glide.w_.a.g.c(LiveThemeSceneFragment.this.e()).b(new C0100a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(b bVar) {
            }
        }

        /* renamed from: com.luxin.yichuang.ui.fragment.LiveThemeSceneFragment$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0101b extends e {
            public C0101b() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                if (LiveThemeSceneFragment.this.k != 1) {
                    LmZbActivity.o6(LiveThemeSceneFragment.this.e());
                } else {
                    s.i().d();
                    LmZbActivity.m6(LiveThemeSceneFragment.this.e());
                }
            }
        }

        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            BgBean bgBean = (BgBean) LiveThemeSceneFragment.this.g.getItem(i);
            TemplateEntity B = s.i().B(Long.valueOf(bgBean.getThemeId()));
            if (B != null) {
                if (B.getServiceId() > 100000 && B.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.O);
                    return;
                } else if (B.getServiceId() == 99999) {
                    long currentTimeMillis = System.currentTimeMillis() - B.getCreateTime();
                    if (!(glide.w_.a.b.b.s() || (!glide.w_.a.b.b.r() ? !glide.w_.a.b.b.v() || ((float) currentTimeMillis) / 8.64E7f > ((float) glide.w_.a.b.b.i) * 1.0f : ((float) currentTimeMillis) / 8.64E7f > ((float) glide.w_.a.b.b.h) * 1.0f))) {
                        glide.r_.a.g.e.f(glide.r_.a.g.e.N);
                        return;
                    }
                }
            }
            if (glide.r_.a.n.c.a != 0) {
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.V);
                    return;
                }
                int i2 = glide.r_.a.n.c.a;
                if (i2 == 3 || i2 == 4) {
                    glide.r_.a.n.c.l.clear();
                }
                AddBgBean f2 = glide.r_.a.n.c.f(bgBean);
                if (f2 != null) {
                    glide.r_.a.n.c.l.remove(f2);
                } else {
                    AddBgBean addBgBean = new AddBgBean();
                    addBgBean.setAddBgOrQgLocalPath(bgBean.getBgPath());
                    addBgBean.setBgBean((BgBean) glide.c().fromJson(glide.a(bgBean), BgBean.class));
                    if (!glide.r_.a.n.c.a(addBgBean)) {
                        return;
                    }
                }
                q.a.a.c.c().l(new glide.r_.a.d.b());
                return;
            }
            if (B == null) {
                return;
            }
            List list = (List) new Gson().fromJson(B.getBgBeanJson(), new a(this).getType());
            int i3 = 0;
            while (true) {
                if (i3 >= list.size()) {
                    i3 = 0;
                    break;
                } else if (TextUtils.equals(((BgBean) list.get(i3)).getBgPath(), bgBean.getBgPath())) {
                    break;
                } else {
                    i3++;
                }
            }
            s.i().E();
            for (TemplateEntity templateEntity : s.i().m()) {
                if (templateEntity.getTemplateIsSel()) {
                    templateEntity.setTemplateIsSel(false);
                    s.i().H(templateEntity);
                }
            }
            B.setTemplateIsSel(true);
            s.i().H(B);
            i.k("template_quit_sel_bg_index", i3);
            i.l("template_quit_sel_id", B.getId().longValue());
            if (!glide.r_.a.g.f.a()) {
                new glide.w_.a.g.c(LiveThemeSceneFragment.this.e()).b(new C0101b(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            } else {
                q.a.a.c.c().l(new k0(B, i3));
                glide.w_.a.b.c.i().g(ShootSelSceneActivity.class);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0) {
                LiveThemeSceneFragment.this.B();
                return;
            }
            LiveThemeSceneFragment.this.i.clear();
            LiveThemeSceneFragment.this.g.notifyDataSetChanged();
            LiveThemeSceneFragment.this.recyclerViewSearch.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean>> {
        public d(LiveThemeSceneFragment liveThemeSceneFragment) {
        }
    }

    public static LiveThemeSceneFragment y(int i) {
        LiveThemeSceneFragment liveThemeSceneFragment = new LiveThemeSceneFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        liveThemeSceneFragment.setArguments(bundle);
        return liveThemeSceneFragment;
    }

    public void A() {
        this.n = true;
        if (this.l) {
            LiveThemeSceneSonAdapter liveThemeSceneSonAdapter = this.g;
            if (liveThemeSceneSonAdapter != null) {
                liveThemeSceneSonAdapter.notifyDataSetChanged();
            }
            z();
            this.n = false;
        }
    }

    public final void B() {
        this.recyclerViewSearch.setVisibility(0);
        this.i.clear();
        String obj = this.editSearch.getText().toString();
        Iterator<TemplateEntity> it = this.h.iterator();
        while (it.hasNext()) {
            for (BgBean bgBean : (List) glide.c().fromJson(it.next().getBgBeanJson(), new d(this).getType())) {
                if (bgBean.getBgName().contains(obj)) {
                    this.i.add(bgBean);
                }
            }
        }
        this.g.notifyDataSetChanged();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_live_theme_scene;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(e());
        this.m = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.h.clear();
        this.h.addAll(s.i().n(false));
        LiveThemeSceneMainAdapter liveThemeSceneMainAdapter = new LiveThemeSceneMainAdapter(this.h);
        this.j = liveThemeSceneMainAdapter;
        liveThemeSceneMainAdapter.c(new a());
        this.j.d(this.k);
        this.recyclerView.setAdapter(this.j);
        this.recyclerViewSearch.setVisibility(8);
        this.recyclerViewSearch.setLayoutManager(new GridLayoutManager(e(), 2));
        this.g = new LiveThemeSceneSonAdapter(R.layout.item_live_theme_scene_son2, this.i);
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("未搜索到素材");
        noDataView.setMarginTop(50);
        this.g.setEmptyView(noDataView);
        this.g.setOnItemClickListener(new b());
        this.recyclerViewSearch.setAdapter(this.g);
        this.editSearch.addTextChangedListener(new c());
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.k = bundle.getInt("showType");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onPause() {
        super.onPause();
        this.l = false;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        this.l = true;
        if (this.n) {
            LiveThemeSceneSonAdapter liveThemeSceneSonAdapter = this.g;
            if (liveThemeSceneSonAdapter != null) {
                liveThemeSceneSonAdapter.notifyDataSetChanged();
            }
            z();
            this.n = false;
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void templateGoLmZbEvent(q0 q0Var) {
        if (q0Var.a() != 1 || this.j == null || this.g == null) {
            return;
        }
        this.h.clear();
        this.h.addAll(s.i().n(false));
        this.j.notifyDataSetChanged();
        if (!TextUtils.isEmpty(this.editSearch.getText().toString())) {
            B();
            return;
        }
        this.i.clear();
        this.g.notifyDataSetChanged();
        this.recyclerViewSearch.setVisibility(8);
    }

    public final void z() {
        RecyclerView findViewById;
        if (this.j != null) {
            int findFirstVisibleItemPosition = this.m.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = (this.m.findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1;
            for (int i = 0; i < findLastVisibleItemPosition; i++) {
                View findViewByPosition = this.m.findViewByPosition(findFirstVisibleItemPosition + i);
                if (findViewByPosition != null && (findViewById = findViewByPosition.findViewById(R.id.recycler_view)) != null && findViewById.getAdapter() != null) {
                    findViewById.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }
}
