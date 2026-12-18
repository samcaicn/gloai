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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScDetailsActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.i0;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneFragment extends BaseFragment {

    @BindView(R.id.edit_search_cj)
    public EditText editSearchCj;
    public int h;
    public ThemeSceneTypeAdapter i;
    public boolean j;

    @BindView(R.id.ll_home)
    public LinearLayout llHome;

    @BindView(R.id.ll_material_center)
    public LinearLayout llMaterialCenter;

    @BindView(R.id.ll_search_cj)
    public LinearLayout llSearchCj;
    public boolean m;
    public MaterialAdapter n;
    public glide.r_.a.f.e o;

    @BindView(R.id.rv_scene_type)
    public RecyclerView rvSceneType;

    @BindView(R.id.rv_search_cj)
    public RecyclerView rvSearchCj;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    @BindView(R.id.view_pager_center)
    public ViewPager viewPagerCenter;
    public final List<MaterialHotListBean.MaterialTypesBean> g = new ArrayList();
    public final List<Fragment> k = new ArrayList();
    public final List<Integer> l = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<MaterialHotListBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            SceneFragment sceneFragment = SceneFragment.this;
            if (sceneFragment.rvSceneType == null) {
                return;
            }
            sceneFragment.j = true;
            MaterialHotListBean data = baseObjectResponse.getData();
            SceneFragment.this.g.clear();
            SceneFragment.this.l.clear();
            if (SceneFragment.this.h == 3) {
                MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
                materialTypesBean.setName("已下载");
                materialTypesBean.setId(-3);
                SceneFragment.this.g.add(materialTypesBean);
                SceneFragment.this.l.add(-3);
            }
            if (SceneFragment.this.h == 2) {
                MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
                materialTypesBean2.setName("自定义");
                SceneFragment.this.g.add(materialTypesBean2);
                SceneFragment.this.l.add(-1);
            }
            MaterialHotListBean.MaterialTypesBean materialTypesBean3 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean3.setName("全部场景\n(最近更新)");
            materialTypesBean3.setId(-2);
            SceneFragment.this.g.add(materialTypesBean3);
            MaterialHotListBean.MaterialTypesBean materialTypesBean4 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean4.setName("热门");
            SceneFragment.this.g.add(materialTypesBean4);
            MaterialHotListBean.MaterialTypesBean materialTypesBean5 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean5.setName("场景示例");
            SceneFragment.this.g.add(materialTypesBean5);
            MaterialHotListBean.MaterialTypesBean materialTypesBean6 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean6.setName("金牌会员专属");
            materialTypesBean6.setId(5);
            SceneFragment.this.g.add(materialTypesBean6);
            MaterialHotListBean.MaterialTypesBean materialTypesBean7 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean7.setName("普通VIP专属");
            materialTypesBean7.setId(6);
            SceneFragment.this.g.add(materialTypesBean7);
            MaterialHotListBean.MaterialTypesBean materialTypesBean8 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean8.setName("特邀会员专属");
            materialTypesBean8.setId(2);
            SceneFragment.this.g.add(materialTypesBean8);
            SceneFragment.this.g.addAll(data.getMaterialTypeList());
            if (SceneFragment.this.h == 0) {
                SceneFragment.this.B();
            } else if (SceneFragment.this.h == 1 || SceneFragment.this.h == 2 || SceneFragment.this.h == 3) {
                SceneFragment.this.i.setList(SceneFragment.this.g);
                SceneFragment.this.C();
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
            SceneFragment.this.F();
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
            SceneFragment.this.F();
            TabLayout.Tab tabAt = SceneFragment.this.tabLayout.getTabAt(0);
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
            int i;
            if (glide.w_.a.b.b.t()) {
                i = 3;
            } else if (glide.w_.a.b.b.s()) {
                SceneFragment.this.viewPagerCenter.setCurrentItem(1, false);
                i = 0;
            } else {
                i = !glide.w_.a.b.b.A() ? 2 : 0;
                if (glide.w_.a.b.b.o()) {
                    i = 4;
                }
                if (glide.w_.a.b.b.r()) {
                    i = 5;
                }
            }
            SceneFragment.this.viewPagerCenter.setCurrentItem(i, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.d {
        public e() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (SceneFragment.this.i.b() != i) {
                SceneFragment.this.i.c(i);
                SceneFragment.this.i.notifyDataSetChanged();
                SceneFragment.this.viewPagerCenter.setCurrentItem(i, false);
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
            glide.w_.a.m.a.b("aaax", "position:" + i);
            if (SceneFragment.this.i.b() != i) {
                SceneFragment.this.i.c(i);
                SceneFragment.this.i.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.d {
        public g() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(SceneFragment.this.e(), 3);
            } else {
                ScDetailsActivity.O0(SceneFragment.this.e(), 2, glide.w_.a.m.f.a((MaterialHotListBean.HotListBean) SceneFragment.this.n.getItem(i)));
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
                SceneFragment.this.E();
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
            SceneFragment.this.E();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.HotListBean>>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.HotListBean>> baseObjectResponse) {
            List<MaterialHotListBean.HotListBean> data;
            if (SceneFragment.this.rvSearchCj == null || (data = baseObjectResponse.getData()) == null) {
                return;
            }
            SceneFragment.this.rvSearchCj.setVisibility(0);
            SceneFragment.this.n.setList(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static SceneFragment D(int i2) {
        SceneFragment sceneFragment = new SceneFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i2);
        sceneFragment.setArguments(bundle);
        return sceneFragment;
    }

    public final void A() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            commonRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).y1(commonRequest).f(b()), new a());
    }

    public final void B() {
        this.k.clear();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            this.k.add(SceneSonFragment.F(this.h, this.g.get(i2).getId()));
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.k, this.g));
        this.tabLayout.setupWithViewPager(this.viewPager);
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            this.tabLayout.getTabAt(i3).setCustomView(R.layout.tab_material_view);
        }
        this.tabLayout.addOnTabSelectedListener(new b());
        c().post(new c());
    }

    public final void C() {
        try {
            this.k.clear();
            ArrayList<MaterialHotListBean.MaterialTypesBean> arrayList = new ArrayList(this.g);
            if (this.h == 2) {
                arrayList.remove(0);
            }
            for (MaterialHotListBean.MaterialTypesBean materialTypesBean : arrayList) {
                this.l.add(Integer.valueOf(materialTypesBean.getId()));
                SceneSonFragment G = TextUtils.equals("金牌会员专属", materialTypesBean.getName()) ? SceneSonFragment.G(this.h, 5, materialTypesBean.getName()) : TextUtils.equals("特邀会员专属", materialTypesBean.getName()) ? SceneSonFragment.G(this.h, 2, materialTypesBean.getName()) : TextUtils.equals("场景示例", materialTypesBean.getName()) ? SceneSonFragment.G(1, 0, materialTypesBean.getName()) : TextUtils.equals("普通VIP专属", materialTypesBean.getName()) ? SceneSonFragment.G(1, 6, materialTypesBean.getName()) : SceneSonFragment.F(this.h, materialTypesBean.getId());
                if (this.h == 2) {
                    G.H(this.o);
                }
                this.k.add(G);
            }
            this.viewPagerCenter.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.k, this.g));
            c().post(new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void E() {
        String obj = this.editSearchCj.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.rvSearchCj.setVisibility(8);
            return;
        }
        MaterialSearchRequest materialSearchRequest = new MaterialSearchRequest();
        materialSearchRequest.setName(obj);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            materialSearchRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l0(materialSearchRequest), new j());
    }

    public final void F() {
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_main_tab);
                } else {
                    textView.setBackgroundColor(0);
                }
                textView.setText(this.g.get(i2).getName());
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_scene;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.m) {
            return;
        }
        this.llHome.setVisibility(8);
        this.llMaterialCenter.setVisibility(8);
        int i2 = this.h;
        if (i2 == 0) {
            this.llHome.setVisibility(0);
        } else if (i2 == 1 || i2 == 2 || i2 == 3) {
            this.llMaterialCenter.setVisibility(0);
            this.rvSceneType.setLayoutManager(new LinearLayoutManager(getContext()));
            if (this.h == 1) {
                this.i = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
            }
            if (this.h == 2) {
                this.i = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type_pop, new ArrayList());
            }
            if (this.h == 3) {
                this.i = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
            }
            this.i.setOnItemClickListener(new e());
            this.rvSceneType.setAdapter(this.i);
        }
        this.viewPagerCenter.addOnPageChangeListener(new f());
        this.rvSearchCj.setLayoutManager(new GridLayoutManager(e(), 3));
        MaterialAdapter materialAdapter = new MaterialAdapter(R.layout.item_scene_centre, new ArrayList());
        this.n = materialAdapter;
        this.rvSearchCj.setAdapter(materialAdapter);
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("未搜索到相关场景");
        this.n.setEmptyView(noDataView);
        this.n.setOnItemClickListener(new g());
        this.editSearchCj.addTextChangedListener(new h());
        this.editSearchCj.setOnEditorActionListener(new i());
        this.rvSearchCj.setVisibility(8);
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
        this.m = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.j) {
            return;
        }
        A();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(i0 i0Var) {
        if (i0Var.a() != null) {
            Fragment fragment = this.k.get(this.i.b());
            if (fragment instanceof SceneSonFragment) {
                ((SceneSonFragment) fragment).I(i0Var.a());
            }
        }
    }
}
