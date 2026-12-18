package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HomeZbExampleAdapter;
import com.luxin.yichuang.bean.HomeZbExampleBean;
import com.luxin.yichuang.net.requestBean.HomeZbExampleRequest;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.UseCjDetailsActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeZbExampleSonFragment extends BaseFragment {
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public HomeZbExampleAdapter k;

    @BindView(R.id.rv_zb_example)
    public RecyclerView rvZbExample;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomeZbExampleSonFragment.this.e(), 3);
                return;
            }
            HomeZbExampleBean homeZbExampleBean = (HomeZbExampleBean) HomeZbExampleSonFragment.this.k.getItem(i);
            if (HomeZbExampleSonFragment.this.g == 0) {
                UseCjDetailsActivity.e0(HomeZbExampleSonFragment.this.e(), homeZbExampleBean.getId());
            } else if (HomeZbExampleSonFragment.this.g == 1) {
                HelpPlayActivity.a0(HomeZbExampleSonFragment.this.e(), homeZbExampleBean.getCourseUrl(), homeZbExampleBean.getTitle());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<HomeZbExampleBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeZbExampleBean>> baseObjectResponse) {
            HomeZbExampleSonFragment.this.j = true;
            if (HomeZbExampleSonFragment.this.rvZbExample == null) {
                return;
            }
            List<HomeZbExampleBean> data = baseObjectResponse.getData();
            if (data != null && !data.isEmpty()) {
                HomeZbExampleSonFragment.this.k.setList(data);
            }
            HomeZbExampleSonFragment.this.v();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<HomeZbExampleBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeZbExampleBean>> baseObjectResponse) {
            HomeZbExampleSonFragment.this.j = true;
            if (HomeZbExampleSonFragment.this.rvZbExample == null) {
                return;
            }
            List<HomeZbExampleBean> data = baseObjectResponse.getData();
            if (data != null && !data.isEmpty()) {
                HomeZbExampleSonFragment.this.k.setList(data);
            }
            HomeZbExampleSonFragment.this.v();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static HomeZbExampleSonFragment y(int i, int i2) {
        HomeZbExampleSonFragment homeZbExampleSonFragment = new HomeZbExampleSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        bundle.putInt("id", i2);
        homeZbExampleSonFragment.setArguments(bundle);
        return homeZbExampleSonFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_home_zb_example_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.i) {
            return;
        }
        this.rvZbExample.setLayoutManager(new GridLayoutManager(e(), 2));
        HomeZbExampleAdapter homeZbExampleAdapter = new HomeZbExampleAdapter(new ArrayList());
        this.k = homeZbExampleAdapter;
        if (this.g == 1) {
            homeZbExampleAdapter.b(true);
        }
        this.k.setOnItemClickListener(new a());
        this.rvZbExample.setAdapter(this.k);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
        this.h = bundle.getInt("id");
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
        this.i = true;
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
        int i = this.g;
        if (i == 0) {
            x();
        } else if (i == 1) {
            w();
        }
    }

    public final void v() {
        if (this.k.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setIvNoDataImg(R.drawable.img_no_data11);
            noDataView.setHint("持续更新中\n敬请期待");
            noDataView.setMarginTop(50);
            this.k.setEmptyView(noDataView);
        }
    }

    public void w() {
        HomeZbExampleRequest homeZbExampleRequest = new HomeZbExampleRequest();
        homeZbExampleRequest.setSmollId(this.h);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).u0(homeZbExampleRequest).f(b()), new c());
    }

    public void x() {
        HomeZbExampleRequest homeZbExampleRequest = new HomeZbExampleRequest();
        homeZbExampleRequest.setIndustryId(this.h);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f2(homeZbExampleRequest).f(b()), new b());
    }
}
