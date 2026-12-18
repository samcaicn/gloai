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
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HomeZbExampleAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.HomeZbExampleBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.HomeZbExampleRequest;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.UseCjDetailsActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeZbExampleFragment extends BaseFragment {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public int g;
    public ThemeSceneTypeAdapter i;
    public boolean j;
    public boolean l;

    @BindView(2131363080)
    public LinearLayout llContent;
    public HomeZbExampleAdapter m;

    @BindView(R.id.rv_search)
    public RecyclerView rvSearch;

    @BindView(R.id.rv_zb_example_type)
    public RecyclerView rvZbExampleType;

    @BindView(R.id.view_pager_zb_example)
    public ViewPager viewPagerZbExample;
    public final List<MaterialHotListBean.MaterialTypesBean> h = new ArrayList();
    public final List<Fragment> k = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (HomeZbExampleFragment.this.i.b() != i) {
                HomeZbExampleFragment.this.i.c(i);
                HomeZbExampleFragment.this.i.notifyDataSetChanged();
                HomeZbExampleFragment.this.viewPagerZbExample.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ViewPager.OnPageChangeListener {
        public b() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            glide.w_.a.m.a.b("aaax", "position:" + i);
            if (HomeZbExampleFragment.this.i.b() != i) {
                HomeZbExampleFragment.this.i.c(i);
                HomeZbExampleFragment.this.i.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomeZbExampleFragment.this.e(), 3);
                return;
            }
            HomeZbExampleBean homeZbExampleBean = (HomeZbExampleBean) HomeZbExampleFragment.this.m.getItem(i);
            if (HomeZbExampleFragment.this.g == 0) {
                UseCjDetailsActivity.e0(HomeZbExampleFragment.this.e(), homeZbExampleBean.getId());
            } else if (HomeZbExampleFragment.this.g == 1) {
                HelpPlayActivity.a0(HomeZbExampleFragment.this.e(), homeZbExampleBean.getCourseUrl(), homeZbExampleBean.getTitle());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                HomeZbExampleFragment.this.C();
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
    public class e implements TextView.OnEditorActionListener {
        public e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            HomeZbExampleFragment.this.C();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<HomeZbExampleBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeZbExampleBean>> baseObjectResponse) {
            List<HomeZbExampleBean> data;
            if (HomeZbExampleFragment.this.rvSearch == null || (data = baseObjectResponse.getData()) == null || data.isEmpty()) {
                return;
            }
            HomeZbExampleFragment.this.rvSearch.setVisibility(0);
            HomeZbExampleFragment.this.m.setList(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<List<HomeZbExampleBean>>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeZbExampleBean>> baseObjectResponse) {
            List<HomeZbExampleBean> data;
            if (HomeZbExampleFragment.this.rvSearch == null || (data = baseObjectResponse.getData()) == null || data.isEmpty()) {
                return;
            }
            HomeZbExampleFragment.this.rvSearch.setVisibility(0);
            HomeZbExampleFragment.this.m.setList(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>> baseObjectResponse) {
            HomeZbExampleFragment.this.j = true;
            if (HomeZbExampleFragment.this.rvZbExampleType == null) {
                return;
            }
            MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean.setName("全部");
            HomeZbExampleFragment.this.h.add(materialTypesBean);
            HomeZbExampleFragment.this.h.addAll(baseObjectResponse.getData());
            HomeZbExampleFragment.this.i.setList(HomeZbExampleFragment.this.h);
            HomeZbExampleFragment.this.A();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>> baseObjectResponse) {
            HomeZbExampleFragment.this.j = true;
            if (HomeZbExampleFragment.this.rvZbExampleType == null) {
                return;
            }
            MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean.setName("全部");
            HomeZbExampleFragment.this.h.add(materialTypesBean);
            HomeZbExampleFragment.this.h.addAll(baseObjectResponse.getData());
            HomeZbExampleFragment.this.i.setList(HomeZbExampleFragment.this.h);
            HomeZbExampleFragment.this.A();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static HomeZbExampleFragment B(int i2) {
        HomeZbExampleFragment homeZbExampleFragment = new HomeZbExampleFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i2);
        homeZbExampleFragment.setArguments(bundle);
        return homeZbExampleFragment;
    }

    public final void A() {
        try {
            this.k.clear();
            Iterator<MaterialHotListBean.MaterialTypesBean> it = this.h.iterator();
            while (it.hasNext()) {
                this.k.add(HomeZbExampleSonFragment.y(this.g, it.next().getId()));
            }
            this.viewPagerZbExample.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.k, this.h));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void C() {
        String obj = this.editSearch.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.rvSearch.setVisibility(8);
            this.llContent.setVisibility(0);
            return;
        }
        this.llContent.setVisibility(8);
        int i2 = this.g;
        if (i2 == 0) {
            HomeZbExampleRequest homeZbExampleRequest = new HomeZbExampleRequest();
            homeZbExampleRequest.setKeyword(obj);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f2(homeZbExampleRequest).f(b()), new f());
        } else if (i2 == 1) {
            HomeZbExampleRequest homeZbExampleRequest2 = new HomeZbExampleRequest();
            homeZbExampleRequest2.setKeyword(obj);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f2(homeZbExampleRequest2).f(b()), new g());
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_home_zb_example;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.l) {
            return;
        }
        this.rvZbExampleType.setLayoutManager(new LinearLayoutManager(getContext()));
        ThemeSceneTypeAdapter themeSceneTypeAdapter = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
        this.i = themeSceneTypeAdapter;
        themeSceneTypeAdapter.setOnItemClickListener(new a());
        this.rvZbExampleType.setAdapter(this.i);
        this.viewPagerZbExample.addOnPageChangeListener(new b());
        this.rvSearch.setLayoutManager(new GridLayoutManager(e(), 3));
        HomeZbExampleAdapter homeZbExampleAdapter = new HomeZbExampleAdapter(new ArrayList());
        this.m = homeZbExampleAdapter;
        if (this.g == 1) {
            homeZbExampleAdapter.b(true);
        }
        this.rvSearch.setAdapter(this.m);
        NoDataView noDataView = new NoDataView(e());
        noDataView.setIvNoDataImg(R.drawable.img_no_data11);
        noDataView.setHint("持续更新中\n敬请期待");
        this.m.setEmptyView(noDataView);
        this.m.setOnItemClickListener(new c());
        this.editSearch.addTextChangedListener(new d());
        this.editSearch.setOnEditorActionListener(new e());
        this.rvSearch.setVisibility(8);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
    }

    @OnClick({R.id.tv_search})
    public void onClick(View view) {
        if (view.getId() != 2131365308) {
            return;
        }
        C();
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
        this.l = true;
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
        int i2 = this.g;
        if (i2 == 0) {
            z();
        } else if (i2 == 1) {
            y();
        }
    }

    public final void y() {
        HomeZbExampleRequest homeZbExampleRequest = new HomeZbExampleRequest();
        homeZbExampleRequest.setBigId(11);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P1(homeZbExampleRequest), new i());
    }

    public final void z() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).D1(), new h());
    }
}
