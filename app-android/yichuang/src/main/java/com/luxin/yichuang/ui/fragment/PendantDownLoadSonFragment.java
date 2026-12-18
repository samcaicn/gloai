package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantPresetAdapter;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScDetailsActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.b0;
import glide.r_.a.d.s0;
import glide.u_.a.a.b.c.g;
import glide.w_.a.f.h_.m;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantDownLoadSonFragment extends BaseFragment {
    public int g;
    public PendantPresetAdapter h;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean l;
    public PendantBean.ListDTO m;
    public boolean n;
    public boolean o;
    public String p;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public int i = 1;
    public int j = 50;
    public boolean k = true;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PendantBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = PendantDownLoadSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            PendantDownLoadSonFragment.this.smartRefreshLayout.o();
            PendantDownLoadSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PendantBean> baseObjectResponse) {
            PendantDownLoadSonFragment pendantDownLoadSonFragment = PendantDownLoadSonFragment.this;
            if (pendantDownLoadSonFragment.ivLoading == null) {
                return;
            }
            pendantDownLoadSonFragment.n = true;
            PendantDownLoadSonFragment.this.ivLoading.setVisibility(8);
            PendantDownLoadSonFragment.this.smartRefreshLayout.o();
            PendantDownLoadSonFragment.this.smartRefreshLayout.j();
            PendantBean data = baseObjectResponse.getData();
            glide.t_.a.f.f("testpendant").d(glide.w_.a.m.f.a(data), new Object[0]);
            if (data.isIsFirstPage()) {
                PendantDownLoadSonFragment.this.h.setList(data.getList());
            } else {
                PendantDownLoadSonFragment.this.h.addData(data.getList());
            }
            PendantDownLoadSonFragment.this.k = data.isHasNextPage();
            if (!PendantDownLoadSonFragment.this.k) {
                PendantDownLoadSonFragment.this.smartRefreshLayout.z(false);
                PendantDownLoadSonFragment.this.B();
            } else {
                PendantDownLoadSonFragment.this.i = data.getNextPage();
            }
            PendantDownLoadSonFragment.this.A();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PendantBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = PendantDownLoadSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            PendantDownLoadSonFragment.this.smartRefreshLayout.o();
            PendantDownLoadSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PendantBean> baseObjectResponse) {
            PendantDownLoadSonFragment pendantDownLoadSonFragment = PendantDownLoadSonFragment.this;
            if (pendantDownLoadSonFragment.ivLoading == null) {
                return;
            }
            pendantDownLoadSonFragment.n = true;
            PendantDownLoadSonFragment.this.ivLoading.setVisibility(8);
            PendantDownLoadSonFragment.this.smartRefreshLayout.o();
            PendantDownLoadSonFragment.this.smartRefreshLayout.j();
            PendantBean data = baseObjectResponse.getData();
            glide.t_.a.f.f("testpendant").d(glide.w_.a.m.f.a(data), new Object[0]);
            if (data.isIsFirstPage()) {
                PendantDownLoadSonFragment.this.h.setList(data.getList());
            } else {
                PendantDownLoadSonFragment.this.h.addData(data.getList());
            }
            PendantDownLoadSonFragment.this.k = data.isHasNextPage();
            if (!PendantDownLoadSonFragment.this.k) {
                PendantDownLoadSonFragment.this.smartRefreshLayout.z(false);
                PendantDownLoadSonFragment.this.B();
            } else {
                PendantDownLoadSonFragment.this.i = data.getNextPage();
            }
            PendantDownLoadSonFragment.this.A();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.u_.a.a.b.c.e {
        public c() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (PendantDownLoadSonFragment.this.k) {
                PendantDownLoadSonFragment.this.D();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements g {
        public d() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            PendantDownLoadSonFragment.this.i = 1;
            PendantDownLoadSonFragment.this.h.removeAllFooterView();
            PendantDownLoadSonFragment.this.smartRefreshLayout.z(true);
            PendantDownLoadSonFragment.this.D();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.d {
        public e() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(PendantDownLoadSonFragment.this.e(), 3);
                return;
            }
            PendantDownLoadSonFragment pendantDownLoadSonFragment = PendantDownLoadSonFragment.this;
            pendantDownLoadSonFragment.m = (PendantBean.ListDTO) pendantDownLoadSonFragment.h.getItem(i);
            ScDetailsActivity.O0(PendantDownLoadSonFragment.this.e(), 1, glide.w_.a.m.f.a(PendantDownLoadSonFragment.this.m));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<PendantBean.ListDTO>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            PendantDownLoadSonFragment.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PendantBean.ListDTO>> baseObjectResponse) {
            PendantDownLoadSonFragment pendantDownLoadSonFragment = PendantDownLoadSonFragment.this;
            if (pendantDownLoadSonFragment.recyclerView == null) {
                return;
            }
            pendantDownLoadSonFragment.h.setList(baseObjectResponse.getData());
            PendantDownLoadSonFragment.this.ivLoading.setVisibility(8);
            PendantDownLoadSonFragment.this.A();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static PendantDownLoadSonFragment E(int i, boolean z) {
        PendantDownLoadSonFragment pendantDownLoadSonFragment = new PendantDownLoadSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putBoolean("isAddRelevance", z);
        pendantDownLoadSonFragment.setArguments(bundle);
        return pendantDownLoadSonFragment;
    }

    public final void A() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setMarginTop(50);
            if (!TextUtils.isEmpty(this.p)) {
                noDataView.setHint("未搜索到相关挂件");
            }
            this.h.setEmptyView(noDataView);
        }
    }

    public final void B() {
        if (this.h.getData().size() <= 0 || this.h.getItemCount() > this.h.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("更多挂件定时更新，敬请期待~");
        this.h.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void C() {
        glide.w_.a.m.a.a("getNewestPendantList");
        if (this.h.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.i);
        commonRequest.setPageSize(this.j);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C0(commonRequest).f(b()), new b());
    }

    public final void D() {
        glide.w_.a.m.a.a("getPendantList");
        int i = this.g;
        if (i == -2) {
            return;
        }
        if (i == -3) {
            C();
            return;
        }
        if (this.h.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setTypeId(this.g);
        materialListRequest.setPageNum(this.i);
        materialListRequest.setPageSize(this.j);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h(materialListRequest).f(b()), new a());
    }

    public void F(String str) {
        if (this.recyclerView == null) {
            return;
        }
        this.p = str;
        if (TextUtils.isEmpty(str)) {
            PendantPresetAdapter pendantPresetAdapter = this.h;
            if (pendantPresetAdapter != null) {
                pendantPresetAdapter.setList(new ArrayList());
            }
            ImageView imageView = this.ivLoading;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        this.recyclerView.setVisibility(0);
        this.ivLoading.setVisibility(0);
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setName(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C(commonRequest).f(b()), new f());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_scene_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.l) {
            return;
        }
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new c());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new d());
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        if (this.g == -2) {
            this.ivLoading.setVisibility(8);
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        } else {
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }
        PendantPresetAdapter pendantPresetAdapter = new PendantPresetAdapter(new ArrayList());
        this.h = pendantPresetAdapter;
        pendantPresetAdapter.d(this.o);
        this.h.setOnItemClickListener(new e());
        this.recyclerView.setAdapter(this.h);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("type");
        this.o = bundle.getBoolean("isAddRelevance", false);
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        m.j().f();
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
        glide.w_.a.m.a.a("onResume");
        if (this.n) {
            return;
        }
        this.i = 1;
        D();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void pendantRefreshEvent(b0 b0Var) {
        if (b0Var.b() == 2 || b0Var.b() == 1) {
            this.h.notifyDataSetChanged();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        if (s0Var == null || !s0Var.a()) {
            return;
        }
        this.h.notifyDataSetChanged();
    }
}
