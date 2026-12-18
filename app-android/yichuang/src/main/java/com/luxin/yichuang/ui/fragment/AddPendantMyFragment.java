package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddPendantAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import com.six.common.base.BaseFragment;
import com.six.common.view.NoDataView;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.f;
import glide.r_.a.g.e;
import glide.r_.a.n.g.m;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantMyFragment extends BaseFragment {
    public ThemeSceneTypeAdapter g;
    public List<MaterialHotListBean.MaterialTypesBean> h = new ArrayList();
    public String i;
    public AddPendantAdapter j;
    public int k;
    public boolean l;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rv_pendant_classify)
    public RecyclerView rvPendantClassify;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (AddPendantMyFragment.this.g.b() != i) {
                AddPendantMyFragment.this.g.c(i);
                AddPendantMyFragment.this.g.notifyDataSetChanged();
                AddPendantMyFragment addPendantMyFragment = AddPendantMyFragment.this;
                addPendantMyFragment.i = ((MaterialHotListBean.MaterialTypesBean) addPendantMyFragment.g.getItem(i)).getName();
                AddPendantMyFragment.this.x();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            AddPendantBean addPendantBean = (AddPendantBean) AddPendantMyFragment.this.j.getItem(i);
            PendantBean.ListDTO listDTO = addPendantBean.getListDTO();
            if (listDTO != null && listDTO.getVip() == 1 && !glide.w_.a.b.b.s()) {
                e.d(e.l0);
                return;
            }
            if (listDTO != null && listDTO.getVip() == 5 && !glide.w_.a.b.b.t()) {
                e.d(e.m0);
                return;
            }
            if (glide.r_.a.n.b.d(addPendantBean)) {
                glide.r_.a.n.b.g(addPendantBean);
                if (AddPendantMyFragment.this.l) {
                    glide.r_.a.n.b.c.clear();
                }
            } else {
                if (AddPendantMyFragment.this.l) {
                    glide.r_.a.n.b.c.clear();
                }
                glide.r_.a.n.b.a(addPendantBean);
            }
            q.a.a.c.c().l(new f());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<Long>> {
        public c(AddPendantMyFragment addPendantMyFragment) {
        }
    }

    public static AddPendantMyFragment u(int i) {
        AddPendantMyFragment addPendantMyFragment = new AddPendantMyFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        addPendantMyFragment.setArguments(bundle);
        return addPendantMyFragment;
    }

    public static AddPendantMyFragment v(int i, boolean z) {
        AddPendantMyFragment addPendantMyFragment = new AddPendantMyFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putBoolean("isSelTg", z);
        addPendantMyFragment.setArguments(bundle);
        return addPendantMyFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_pendant_my;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        int i = this.k;
        if (i == 1) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
            this.rvPendantClassify.setVisibility(0);
            this.rvPendantClassify.setLayoutManager(new LinearLayoutManager(getContext()));
            t();
            ThemeSceneTypeAdapter themeSceneTypeAdapter = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, this.h);
            this.g = themeSceneTypeAdapter;
            themeSceneTypeAdapter.c(0);
            this.g.setOnItemClickListener(new a());
            this.rvPendantClassify.setAdapter(this.g);
        } else if (i == 2) {
            this.rvPendantClassify.setVisibility(8);
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
            ((LinearLayout.LayoutParams) this.recyclerView.getLayoutParams()).topMargin = 0;
        }
        AddPendantAdapter addPendantAdapter = new AddPendantAdapter(new ArrayList());
        this.j = addPendantAdapter;
        addPendantAdapter.setOnItemClickListener(new b());
        NoDataView noDataView = new NoDataView(e());
        noDataView.setMarginTop(100);
        this.j.setEmptyView(noDataView);
        this.recyclerView.setAdapter(this.j);
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.k = bundle.getInt("type");
        this.l = bundle.getBoolean("isSelTg");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        x();
    }

    public final void t() {
        this.h.clear();
        MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
        materialTypesBean.setName("全部挂件");
        this.i = "全部挂件";
        this.h.add(materialTypesBean);
        for (PendantClassifyEntity pendantClassifyEntity : m.b().g(0)) {
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName(pendantClassifyEntity.getPendantClassifyName());
            this.h.add(materialTypesBean2);
        }
    }

    public void w() {
        AddPendantAdapter addPendantAdapter = this.j;
        if (addPendantAdapter != null) {
            addPendantAdapter.notifyDataSetChanged();
        }
    }

    public final void x() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = this.k;
        if (i == 1) {
            List<PendantCustomEntity> g = this.l ? n.c().g(e().getExternalFilesDir(null).getAbsolutePath()) : n.c().f();
            ArrayList<PendantCustomEntity> arrayList2 = new ArrayList();
            if (TextUtils.equals("全部挂件", this.i)) {
                arrayList2.addAll(g);
            } else {
                PendantClassifyEntity d = m.b().d(this.i, 0);
                if (d != null && !TextUtils.isEmpty(d.getPendantClassifyListIdsJson())) {
                    Gson c2 = glide.w_.a.m.f.c();
                    List list = (List) c2.fromJson(d.getPendantClassifyListIdsJson(), new c(this).getType());
                    boolean z2 = false;
                    for (Long l : new ArrayList(list)) {
                        if (l == null) {
                            list.remove(l);
                            z2 = true;
                        }
                        Iterator<PendantCustomEntity> it = g.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            PendantCustomEntity next = it.next();
                            if (l != null && next.getId() != null && l.equals(next.getId())) {
                                arrayList2.add(next);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            list.remove(l);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        d.setPendantClassifyListIdsJson(c2.toJson(list));
                        m.b().i(d);
                    }
                }
            }
            for (PendantCustomEntity pendantCustomEntity : arrayList2) {
                AddPendantBean addPendantBean = new AddPendantBean();
                addPendantBean.setPendantBeanName(pendantCustomEntity.getPendantName());
                addPendantBean.setPendantCustomEntity(pendantCustomEntity);
                arrayList.add(addPendantBean);
            }
        } else if (i == 2) {
            for (PendantNetEntity pendantNetEntity : o.a().c()) {
                AddPendantBean addPendantBean2 = new AddPendantBean();
                addPendantBean2.setPendantBeanName(pendantNetEntity.getPendantName());
                addPendantBean2.setListDTO((PendantBean.ListDTO) glide.w_.a.m.f.c().fromJson(pendantNetEntity.getPendantJson(), PendantBean.ListDTO.class));
                arrayList.add(addPendantBean2);
            }
        }
        this.j.setList(arrayList);
    }
}
