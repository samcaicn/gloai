package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MyFragmentActivity;
import com.luxin.yichuang.ui.act.ScDetailsActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeFragment extends BaseFragment {

    @BindView(R.id.edit_search_zt)
    public EditText editSearchZt;
    public ThemeSceneTypeAdapter g;
    public int h;
    public boolean i;
    public List<MaterialHotListBean.MaterialTypesBean> j;
    public boolean k;
    public LiveThemeAdapter l;

    @BindView(R.id.ll_home)
    public LinearLayout llHome;

    @BindView(R.id.ll_material_center)
    public LinearLayout llMaterialCenter;

    @BindView(R.id.ll_search_zt)
    public LinearLayout llSearchZt;

    @BindView(R.id.rv_search_zt)
    public RecyclerView rvSearchZt;

    @BindView(R.id.rv_theme_type)
    public RecyclerView rvThemeType;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    @BindView(R.id.view_pager_center)
    public ViewPager viewPagerCenter;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>> baseObjectResponse) {
            ThemeFragment themeFragment = ThemeFragment.this;
            if (themeFragment.rvThemeType == null) {
                return;
            }
            themeFragment.i = true;
            ThemeFragment.this.j.clear();
            if (ThemeFragment.this.h == 2 || ThemeFragment.this.h == 3) {
                MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
                materialTypesBean.setName("已下载");
                ThemeFragment.this.j.add(materialTypesBean);
            }
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName("全部场景组\n(最近更新)");
            MaterialHotListBean.MaterialTypesBean materialTypesBean3 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean3.setName("热门");
            ThemeFragment.this.j.add(materialTypesBean2);
            ThemeFragment.this.j.add(materialTypesBean3);
            MaterialHotListBean.MaterialTypesBean materialTypesBean4 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean4.setName("场景组示例");
            ThemeFragment.this.j.add(materialTypesBean4);
            MaterialHotListBean.MaterialTypesBean materialTypesBean5 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean5.setName("金牌会员专属");
            materialTypesBean5.setId(5);
            ThemeFragment.this.j.add(materialTypesBean5);
            MaterialHotListBean.MaterialTypesBean materialTypesBean6 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean6.setName("普通VIP专属");
            materialTypesBean6.setId(6);
            ThemeFragment.this.j.add(materialTypesBean6);
            MaterialHotListBean.MaterialTypesBean materialTypesBean7 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean7.setName("特邀会员专属");
            materialTypesBean7.setId(2);
            ThemeFragment.this.j.add(materialTypesBean7);
            if (baseObjectResponse.getData() != null) {
                ThemeFragment.this.j.addAll(baseObjectResponse.getData());
            }
            if (ThemeFragment.this.h == 0) {
                ThemeFragment.this.B();
            } else {
                ThemeFragment.this.g.setList(ThemeFragment.this.j);
                ThemeFragment.this.C();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TabLayout.OnTabSelectedListener {
        public b() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            ThemeFragment.this.F();
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ThemeFragment.this.F();
            glide.w_.a.b.b.s();
            TabLayout.Tab tabAt = ThemeFragment.this.tabLayout.getTabAt(3);
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (glide.w_.a.b.b.t()) {
                r1 = 4;
            } else if (!glide.w_.a.b.b.s()) {
                r1 = glide.w_.a.b.b.A() ? 1 : 3;
                if (glide.w_.a.b.b.o()) {
                    r1 = 5;
                }
                if (glide.w_.a.b.b.r()) {
                    r1 = 6;
                }
            }
            ThemeFragment.this.viewPagerCenter.setCurrentItem(r1, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.d {
        public e() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (ThemeFragment.this.g.b() != i) {
                ThemeFragment.this.g.c(i);
                ThemeFragment.this.g.notifyDataSetChanged();
                ThemeFragment.this.viewPagerCenter.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements ViewPager.OnPageChangeListener {
        public f() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            if (ThemeFragment.this.g.b() != i) {
                ThemeFragment.this.g.c(i);
                ThemeFragment.this.g.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.d {
        public g() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(ThemeFragment.this.e(), 3);
            } else {
                ScDetailsActivity.O0(ThemeFragment.this.e(), 3, glide.w_.a.m.f.a((LiveThemeBean) ThemeFragment.this.l.getData().get(i)));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements TextWatcher {
        public h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                ThemeFragment.this.E();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements TextView.OnEditorActionListener {
        public i() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            ThemeFragment.this.E();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            List<LiveThemeBean> data;
            if (ThemeFragment.this.rvSearchZt == null || (data = baseObjectResponse.getData()) == null) {
                return;
            }
            ThemeFragment.this.rvSearchZt.setVisibility(0);
            ThemeFragment.this.l.setList(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public ThemeFragment() {
        new ArrayList();
    }

    public static ThemeFragment D(int i2) {
        ThemeFragment themeFragment = new ThemeFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i2);
        themeFragment.setArguments(bundle);
        return themeFragment;
    }

    public final void A() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).L().f(b()), new a());
    }

    public final void B() {
        ArrayList arrayList = new ArrayList();
        for (MaterialHotListBean.MaterialTypesBean materialTypesBean : this.j) {
            arrayList.add(ThemeSonFragment.E(this.h, materialTypesBean.getId(), materialTypesBean.getName()));
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, this.j));
        this.tabLayout.setupWithViewPager(this.viewPager);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            this.tabLayout.getTabAt(i2).setCustomView(R.layout.tab_material_view);
        }
        this.tabLayout.addOnTabSelectedListener(new b());
        c().post(new c());
    }

    public final void C() {
        ArrayList arrayList = new ArrayList();
        for (MaterialHotListBean.MaterialTypesBean materialTypesBean : new ArrayList(this.j)) {
            if (!TextUtils.isEmpty(materialTypesBean.getName())) {
                arrayList.add(ThemeSonFragment.E(this.h, materialTypesBean.getId(), materialTypesBean.getName()));
            }
        }
        this.viewPagerCenter.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, this.j));
        c().post(new d());
    }

    public final void E() {
        String obj = this.editSearchZt.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.rvSearchZt.setVisibility(8);
        } else {
            z(obj);
        }
    }

    public final void F() {
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_main_tab);
                } else {
                    textView.setBackgroundColor(0);
                }
                textView.setText(this.j.get(i2).getName());
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_them;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.k) {
            return;
        }
        this.llHome.setVisibility(8);
        this.llMaterialCenter.setVisibility(8);
        if (this.h == 0) {
            this.llHome.setVisibility(0);
        } else {
            this.llMaterialCenter.setVisibility(0);
            this.rvThemeType.setLayoutManager(new LinearLayoutManager(getContext()));
            if (this.h == 2) {
                this.g = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
            }
            if (this.h == 3) {
                this.g = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type_pop, new ArrayList());
            }
            this.g.setOnItemClickListener(new e());
            this.rvThemeType.setAdapter(this.g);
        }
        this.j = new ArrayList();
        this.viewPagerCenter.addOnPageChangeListener(new f());
        if (e() instanceof ShootSelSceneActivity) {
            this.llSearchZt.setVisibility(0);
        }
        if (e() instanceof MyFragmentActivity) {
            this.llSearchZt.setVisibility(0);
        }
        this.rvSearchZt.setVisibility(8);
        this.rvSearchZt.setLayoutManager(new GridLayoutManager(e(), 3));
        this.l = new LiveThemeAdapter(R.layout.item_theme_scene_centre, new ArrayList());
        NoDataView noDataView = new NoDataView(getContext());
        noDataView.setHint("未搜索到相关场景组");
        this.l.setEmptyView(noDataView);
        this.rvSearchZt.setAdapter(this.l);
        this.l.setOnItemClickListener(new g());
        this.editSearchZt.addTextChangedListener(new h());
        this.editSearchZt.setOnEditorActionListener(new i());
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.h = bundle.getInt("showType");
    }

    @OnClick({R.id.tv_search})
    public void onClick(View view) {
        if (view.getId() != 2131365308) {
            return;
        }
        E();
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.w_.a.m.a.a("onDestroyView");
        this.k = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.i) {
            return;
        }
        A();
    }

    public final void z(String str) {
        MaterialSearchRequest materialSearchRequest = new MaterialSearchRequest();
        materialSearchRequest.setName(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).n(materialSearchRequest), new j());
    }
}
