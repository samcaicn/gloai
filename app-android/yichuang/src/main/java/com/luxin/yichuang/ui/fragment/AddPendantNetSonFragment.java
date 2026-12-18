package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddPendantAdapter;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.u_.a.a.b.a.f;
import glide.u_.a.a.b.c.g;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantNetSonFragment extends BaseFragment {
    public int g = 1;
    public int h = 50;
    public boolean i = true;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean j;
    public boolean k;
    public int l;
    public AddPendantAdapter m;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.u_.a.a.b.c.e {
        public a() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(f fVar) {
            if (AddPendantNetSonFragment.this.i) {
                AddPendantNetSonFragment.this.z();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements g {
        public b() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            AddPendantNetSonFragment.this.g = 1;
            AddPendantNetSonFragment.this.m.removeAllFooterView();
            AddPendantNetSonFragment.this.smartRefreshLayout.z(true);
            AddPendantNetSonFragment.this.z();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            PendantBean.ListDTO listDTO = ((AddPendantBean) AddPendantNetSonFragment.this.m.getItem(i)).getListDTO();
            if (listDTO != null && listDTO.getVip() == 1 && !glide.w_.a.b.b.s()) {
                glide.r_.a.g.e.d(glide.r_.a.g.e.l0);
                return;
            }
            if (listDTO != null && listDTO.getVip() == 5 && !glide.w_.a.b.b.t()) {
                glide.r_.a.g.e.d(glide.r_.a.g.e.m0);
                return;
            }
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                AddPendantBean addPendantBean = (AddPendantBean) AddPendantNetSonFragment.this.m.getItem(i);
                if (glide.r_.a.n.b.d(addPendantBean)) {
                    glide.r_.a.n.b.g(addPendantBean);
                } else {
                    glide.r_.a.n.b.a(addPendantBean);
                }
                q.a.a.c.c().l(new glide.r_.a.d.f());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PendantBean>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddPendantNetSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddPendantNetSonFragment.this.smartRefreshLayout.o();
            AddPendantNetSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PendantBean> baseObjectResponse) {
            AddPendantNetSonFragment addPendantNetSonFragment = AddPendantNetSonFragment.this;
            if (addPendantNetSonFragment.ivLoading == null) {
                return;
            }
            addPendantNetSonFragment.k = true;
            AddPendantNetSonFragment.this.ivLoading.setVisibility(8);
            AddPendantNetSonFragment.this.smartRefreshLayout.o();
            AddPendantNetSonFragment.this.smartRefreshLayout.j();
            PendantBean data = baseObjectResponse.getData();
            glide.t_.a.f.f("testpendant").d(glide.w_.a.m.f.a(data), new Object[0]);
            ArrayList arrayList = new ArrayList();
            for (PendantBean.ListDTO listDTO : data.getList()) {
                AddPendantBean addPendantBean = new AddPendantBean();
                addPendantBean.setPendantBeanName(listDTO.getPendantName());
                addPendantBean.setListDTO(listDTO);
                arrayList.add(addPendantBean);
            }
            if (data.isIsFirstPage()) {
                AddPendantNetSonFragment.this.m.setList(arrayList);
            } else {
                AddPendantNetSonFragment.this.m.addData(arrayList);
            }
            AddPendantNetSonFragment.this.i = data.isHasNextPage();
            if (AddPendantNetSonFragment.this.i) {
                AddPendantNetSonFragment.this.g = data.getNextPage();
            } else {
                AddPendantNetSonFragment.this.smartRefreshLayout.z(false);
                AddPendantNetSonFragment.this.x();
            }
            AddPendantNetSonFragment.this.w();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<PendantBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddPendantNetSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddPendantNetSonFragment.this.smartRefreshLayout.o();
            AddPendantNetSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PendantBean> baseObjectResponse) {
            AddPendantNetSonFragment addPendantNetSonFragment = AddPendantNetSonFragment.this;
            if (addPendantNetSonFragment.ivLoading == null) {
                return;
            }
            addPendantNetSonFragment.k = true;
            AddPendantNetSonFragment.this.ivLoading.setVisibility(8);
            AddPendantNetSonFragment.this.smartRefreshLayout.o();
            AddPendantNetSonFragment.this.smartRefreshLayout.j();
            PendantBean data = baseObjectResponse.getData();
            glide.t_.a.f.f("testpendant").d(glide.w_.a.m.f.a(data), new Object[0]);
            ArrayList arrayList = new ArrayList();
            for (PendantBean.ListDTO listDTO : data.getList()) {
                AddPendantBean addPendantBean = new AddPendantBean();
                addPendantBean.setPendantBeanName(listDTO.getPendantName());
                addPendantBean.setListDTO(listDTO);
                arrayList.add(addPendantBean);
            }
            if (data.isIsFirstPage()) {
                AddPendantNetSonFragment.this.m.setList(arrayList);
            } else {
                AddPendantNetSonFragment.this.m.addData(arrayList);
            }
            AddPendantNetSonFragment.this.i = data.isHasNextPage();
            if (AddPendantNetSonFragment.this.i) {
                AddPendantNetSonFragment.this.g = data.getNextPage();
            } else {
                AddPendantNetSonFragment.this.smartRefreshLayout.z(false);
                AddPendantNetSonFragment.this.x();
            }
            AddPendantNetSonFragment.this.w();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static AddPendantNetSonFragment A(int i) {
        AddPendantNetSonFragment addPendantNetSonFragment = new AddPendantNetSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        addPendantNetSonFragment.setArguments(bundle);
        return addPendantNetSonFragment;
    }

    public void B() {
        AddPendantAdapter addPendantAdapter = this.m;
        if (addPendantAdapter != null) {
            addPendantAdapter.notifyDataSetChanged();
        }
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
        if (this.j) {
            return;
        }
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new a());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new b());
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        AddPendantAdapter addPendantAdapter = new AddPendantAdapter(new ArrayList());
        this.m = addPendantAdapter;
        addPendantAdapter.setOnItemClickListener(new c());
        this.recyclerView.setAdapter(this.m);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.l = bundle.getInt("type");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.w_.a.m.a.a("onDestroyView");
        this.j = true;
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
        if (!this.k) {
            this.g = 1;
            z();
        } else {
            this.m.notifyDataSetChanged();
        }
    }

    public final void w() {
        if (this.m.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setMarginTop(50);
            this.m.setEmptyView(noDataView);
        }
    }

    public final void x() {
        if (this.m.getData().size() <= 0 || this.m.getItemCount() > this.m.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("更多挂件定时更新，敬请期待~");
        this.m.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void y() {
        glide.w_.a.m.a.a("getNewestPendantList");
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.g);
        commonRequest.setPageSize(this.h);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C0(commonRequest).f(b()), new e());
    }

    public final void z() {
        glide.w_.a.m.a.a("getPendantList");
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        if (this.l == -3) {
            y();
            return;
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setTypeId(this.l);
        materialListRequest.setPageNum(this.g);
        materialListRequest.setPageSize(this.h);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h(materialListRequest).f(b()), new d());
    }
}
