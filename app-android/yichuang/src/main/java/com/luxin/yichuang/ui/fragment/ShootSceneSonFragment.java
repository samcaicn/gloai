package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ShootSceneAdapter;
import com.luxin.yichuang.bean.PtkListBean;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.SceneShootDetailsActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.u_.a.a.b.c.g;
import glide.w_.a.f.h_.m;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneSonFragment extends BaseFragment {
    public int g;
    public boolean h = false;
    public boolean i;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public ShootSceneAdapter j;
    public boolean k;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.u_.a.a.b.c.e {
        public a() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (ShootSceneSonFragment.this.h) {
                ShootSceneSonFragment.this.y();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements g {
        public b() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            ShootSceneSonFragment.this.j.removeAllFooterView();
            ShootSceneSonFragment.this.smartRefreshLayout.z(true);
            ShootSceneSonFragment.this.y();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(ShootSceneSonFragment.this.e(), 3);
            } else {
                SceneShootDetailsActivity.x0(ShootSceneSonFragment.this.e(), (PtkListBean) ShootSceneSonFragment.this.j.getItem(i));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<Integer>> {
        public d(ShootSceneSonFragment shootSceneSonFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<PtkListBean>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = ShootSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ShootSceneSonFragment.this.smartRefreshLayout.o();
            ShootSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtkListBean>> baseObjectResponse) {
            ImageView imageView = ShootSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ShootSceneSonFragment.this.k = true;
            ShootSceneSonFragment.this.smartRefreshLayout.o();
            ShootSceneSonFragment.this.smartRefreshLayout.j();
            ShootSceneSonFragment.this.j.setList(baseObjectResponse.getData());
            if (!ShootSceneSonFragment.this.h) {
                ShootSceneSonFragment.this.smartRefreshLayout.z(false);
            }
            ShootSceneSonFragment.this.w();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<PtkListBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = ShootSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ShootSceneSonFragment.this.smartRefreshLayout.o();
            ShootSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtkListBean>> baseObjectResponse) {
            ImageView imageView = ShootSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ShootSceneSonFragment.this.k = true;
            ShootSceneSonFragment.this.smartRefreshLayout.o();
            ShootSceneSonFragment.this.smartRefreshLayout.j();
            ShootSceneSonFragment.this.j.setList(baseObjectResponse.getData());
            if (!ShootSceneSonFragment.this.h) {
                ShootSceneSonFragment.this.smartRefreshLayout.z(false);
                ShootSceneSonFragment.this.x();
            }
            ShootSceneSonFragment.this.w();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static ShootSceneSonFragment z(int i) {
        ShootSceneSonFragment shootSceneSonFragment = new ShootSceneSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i);
        shootSceneSonFragment.setArguments(bundle);
        return shootSceneSonFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.i) {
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
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.smartRefreshLayout.getLayoutParams();
        layoutParams.rightMargin = glide.w_.a.m.c.i(11.0f);
        layoutParams.leftMargin = glide.w_.a.m.c.i(11.0f);
        this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
        this.j = new ShootSceneAdapter(new ArrayList());
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.j.setOnItemClickListener(new c());
        this.recyclerView.setAdapter(this.j);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("sceneTypeId");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        m.j().f();
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.k = false;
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
        if (!this.k) {
            y();
        }
        glide.w_.a.m.a.a("onResume");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
        glide.w_.a.m.a.a("onStop");
    }

    @l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        ShootSceneAdapter shootSceneAdapter = this.j;
        if (shootSceneAdapter != null) {
            shootSceneAdapter.notifyDataSetChanged();
        }
    }

    public final void w() {
        if (this.j.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            if (this.g == -1) {
                noDataView.setHint("暂无最近使用~");
            } else {
                noDataView.setHint("更多拍同款定期更新，敬请期待~");
            }
            noDataView.setMarginTop(50);
            this.j.setEmptyView(noDataView);
        }
    }

    public final void x() {
        if (this.j.getData().size() <= 0 || this.j.getItemCount() > this.j.getData().size()) {
            return;
        }
        this.j.addFooterView(new NoMoreDataView(e()));
        this.smartRefreshLayout.z(false);
    }

    public final void y() {
        glide.w_.a.m.a.a("getPtkList");
        if (this.j.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        int i = this.g;
        if (i == -1) {
            String h = i.h("ptk_zui_jin_sy");
            if (!TextUtils.isEmpty(h)) {
                materialListRequest.setIds((List) glide.w_.a.m.f.c().fromJson(h, new d(this).getType()));
            } else {
                materialListRequest.setIds(new ArrayList());
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).M(materialListRequest).f(b()), new e());
            return;
        }
        materialListRequest.setFlot(i);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p(materialListRequest).f(b()), new f());
    }
}
