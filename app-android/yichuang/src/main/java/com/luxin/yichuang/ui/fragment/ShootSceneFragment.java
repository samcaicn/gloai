package com.luxin.yichuang.ui.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ShootSceneSearchAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.PtkListBean;
import com.luxin.yichuang.bean.SceneShootTypeBean;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.ui.act.SceneShootDetailsActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneFragment extends BaseFragment {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public boolean h;
    public ShootSceneSearchAdapter j;
    public int l;

    @BindView(R.id.ll_search)
    public LinearLayout llSearch;

    @BindView(R.id.recycler_view_search)
    public RecyclerView recyclerViewSearch;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;
    public final List<SceneShootTypeBean> g = new ArrayList();
    public final List<Fragment> i = new ArrayList();
    public List<PtkListBean> k = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            SceneShootDetailsActivity.x0(ShootSceneFragment.this.e(), (PtkListBean) ShootSceneFragment.this.j.getItem(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0) {
                ShootSceneFragment.this.A();
                return;
            }
            ShootSceneFragment.this.k.clear();
            ShootSceneFragment.this.j.notifyDataSetChanged();
            ShootSceneFragment.this.recyclerViewSearch.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<PtkListBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtkListBean>> baseObjectResponse) {
            ShootSceneFragment.this.k.clear();
            ShootSceneFragment.this.k.addAll(baseObjectResponse.getData());
            ShootSceneFragment.this.j.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<SceneShootTypeBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<SceneShootTypeBean>> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            ShootSceneFragment shootSceneFragment = ShootSceneFragment.this;
            if (shootSceneFragment.tabLayout == null) {
                return;
            }
            shootSceneFragment.h = true;
            ShootSceneFragment.this.g.clear();
            if (glide.w_.a.b.c.i().h(ShootSelSceneActivity.class) != null) {
                SceneShootTypeBean sceneShootTypeBean = new SceneShootTypeBean();
                sceneShootTypeBean.setName("最近使用");
                sceneShootTypeBean.setId(-1);
                ShootSceneFragment.this.g.add(sceneShootTypeBean);
            }
            ShootSceneFragment.this.g.addAll(baseObjectResponse.getData());
            ShootSceneFragment.this.y();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TabLayout.OnTabSelectedListener {
        public e() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            ShootSceneFragment.this.B();
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShootSceneFragment.this.B();
            TabLayout.Tab tabAt = ShootSceneFragment.this.tabLayout.getTabAt(0);
            if (ShootSceneFragment.this.l == 1) {
                tabAt = ShootSceneFragment.this.tabLayout.getTabAt(1);
            }
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    public static ShootSceneFragment z(int i) {
        ShootSceneFragment shootSceneFragment = new ShootSceneFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        shootSceneFragment.setArguments(bundle);
        return shootSceneFragment;
    }

    public final void A() {
        this.recyclerViewSearch.setVisibility(0);
        String obj = this.editSearch.getText().toString();
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setName(obj);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p(materialListRequest).f(b()), new c());
    }

    public final void B() {
        for (int i = 0; i < this.g.size(); i++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_319afe_r4);
                    textView.setTextColor(Color.parseColor("#FFFFFF"));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_cee5fc_r4);
                    textView.setTextColor(Color.parseColor("#1E2D66"));
                }
                textView.setText(this.g.get(i).getName());
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_shoot_scene;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.recyclerViewSearch.setVisibility(8);
        if (this.l == 0) {
            this.llSearch.setVisibility(8);
            return;
        }
        this.recyclerViewSearch.setLayoutManager(new GridLayoutManager(e(), 2));
        this.j = new ShootSceneSearchAdapter(this.k);
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("未搜索到拍同款素材");
        noDataView.setMarginTop(50);
        this.j.setEmptyView(noDataView);
        this.j.setOnItemClickListener(new a());
        this.recyclerViewSearch.setAdapter(this.j);
        this.editSearch.addTextChangedListener(new b());
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.l = bundle.getInt("showType");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        x();
    }

    public final void x() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).a1().f(b()), new d());
    }

    public final void y() {
        this.i.clear();
        String[] strArr = new String[this.g.size()];
        for (int i = 0; i < this.g.size(); i++) {
            String name = this.g.get(i).getName();
            this.i.add(ShootSceneSonFragment.z(this.g.get(i).getId()));
            strArr[i] = name;
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.i, strArr));
        this.tabLayout.setupWithViewPager(this.viewPager);
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            this.tabLayout.getTabAt(i2).setCustomView(R.layout.tab_scene_shoot_view);
        }
        this.tabLayout.addOnTabSelectedListener(new e());
        c().post(new f());
    }
}
