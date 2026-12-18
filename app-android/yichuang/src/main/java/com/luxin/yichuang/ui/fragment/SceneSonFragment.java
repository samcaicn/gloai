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
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.MaterialItemBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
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
import glide.r_.a.d.i0;
import glide.r_.a.d.s0;
import glide.w_.a.f.h_.m;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneSonFragment extends BaseFragment {
    public int g;
    public int h;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean l;
    public MaterialAdapter m;
    public boolean o;
    public boolean p;
    public MaterialHotListBean.HotListBean q;
    public String r;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    public glide.r_.a.f.e s;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public int i = 1;
    public int j = 20;
    public boolean k = true;
    public List<MaterialHotListBean.HotListBean> n = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<MaterialItemBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.o = true;
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                SceneSonFragment.this.m.setList(data.getList());
                if (data.getList().size() == 0) {
                    SceneSonFragment.this.m.getData().clear();
                    SceneSonFragment.this.m.notifyDataSetChanged();
                }
            } else {
                SceneSonFragment.this.m.addData(data.getList());
            }
            SceneSonFragment.this.k = data.isHasNextPage();
            if (!SceneSonFragment.this.k) {
                SceneSonFragment.this.smartRefreshLayout.z(false);
                SceneSonFragment.this.A();
            } else {
                SceneSonFragment.this.i = data.getNextPage();
            }
            SceneSonFragment.this.z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.u_.a.a.b.c.e {
        public b() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (SceneSonFragment.this.k) {
                SceneSonFragment.this.C();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.u_.a.a.b.c.g {
        public c() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            SceneSonFragment.this.i = 1;
            SceneSonFragment.this.m.removeAllFooterView();
            SceneSonFragment.this.smartRefreshLayout.z(true);
            SceneSonFragment.this.C();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MaterialAdapter.a {
        public d(SceneSonFragment sceneSonFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.d {
        public e() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(SceneSonFragment.this.e(), 3);
            } else {
                ScDetailsActivity.O0(SceneSonFragment.this.e(), 2, glide.w_.a.m.f.a(SceneSonFragment.this.m.getData().get(i)));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<ArrayList<MaterialHotListBean.HotListBean>> {
        public f(SceneSonFragment sceneSonFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<MaterialItemBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.o = true;
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                SceneSonFragment.this.m.setList(data.getList());
                if (data.getList().size() == 0) {
                    SceneSonFragment.this.m.getData().clear();
                    SceneSonFragment.this.m.notifyDataSetChanged();
                }
            } else {
                SceneSonFragment.this.m.addData(data.getList());
            }
            SceneSonFragment.this.k = data.isHasNextPage();
            if (!SceneSonFragment.this.k) {
                SceneSonFragment.this.smartRefreshLayout.z(false);
                SceneSonFragment.this.A();
            } else {
                SceneSonFragment.this.i = data.getNextPage();
            }
            SceneSonFragment.this.z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<MaterialHotListBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            SceneSonFragment sceneSonFragment = SceneSonFragment.this;
            if (sceneSonFragment.ivLoading == null) {
                return;
            }
            sceneSonFragment.n.clear();
            SceneSonFragment.this.n.addAll(baseObjectResponse.getData().getHotList());
            SceneSonFragment.this.o = true;
            SceneSonFragment.this.smartRefreshLayout.A(false);
            SceneSonFragment.this.smartRefreshLayout.z(false);
            SceneSonFragment.this.m.setList(SceneSonFragment.this.n);
            SceneSonFragment.this.A();
            SceneSonFragment.this.z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<MaterialItemBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = SceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            SceneSonFragment.this.o = true;
            SceneSonFragment.this.smartRefreshLayout.o();
            SceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                SceneSonFragment.this.m.setList(data.getList());
                if (data.getList().size() == 0) {
                    SceneSonFragment.this.m.getData().clear();
                    SceneSonFragment.this.m.notifyDataSetChanged();
                }
            } else {
                SceneSonFragment.this.m.addData(data.getList());
            }
            SceneSonFragment.this.k = data.isHasNextPage();
            if (!SceneSonFragment.this.k) {
                SceneSonFragment.this.smartRefreshLayout.z(false);
                SceneSonFragment.this.A();
            } else {
                SceneSonFragment.this.i = data.getNextPage();
            }
            SceneSonFragment.this.z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static SceneSonFragment F(int i2, int i3) {
        SceneSonFragment sceneSonFragment = new SceneSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i3);
        bundle.putInt("showType", i2);
        sceneSonFragment.setArguments(bundle);
        return sceneSonFragment;
    }

    public static SceneSonFragment G(int i2, int i3, String str) {
        SceneSonFragment sceneSonFragment = new SceneSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i3);
        bundle.putInt("showType", i2);
        bundle.putString("title", str);
        sceneSonFragment.setArguments(bundle);
        return sceneSonFragment;
    }

    public final void A() {
        if (this.m.getData().size() <= 0 || this.m.getItemCount() > this.m.getData().size()) {
            return;
        }
        this.m.addFooterView(new NoMoreDataView(e()));
        this.smartRefreshLayout.z(false);
    }

    public final void B() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            commonRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).y1(commonRequest).f(b()), new h());
    }

    public final void C() {
        glide.w_.a.m.a.a("getMaterialList");
        if (!TextUtils.isEmpty(this.r) && (this.r.equals("金牌会员专属") || this.r.equals("特供会员专属") || this.r.equals("特惠会员专属") || this.r.equals("特邀会员专属") || this.r.equals("免费场景") || this.r.equals("场景示例") || this.r.equals("普通VIP专属"))) {
            E();
            return;
        }
        int i2 = this.g;
        if (i2 == -3) {
            this.smartRefreshLayout.A(false);
            this.smartRefreshLayout.z(false);
            this.n.clear();
            List<DownloadedSceneEntity> e2 = glide.r_.a.n.g.f.b().e();
            if (e2 != null && e2.size() != 0) {
                Gson gson = new Gson();
                this.n.addAll((ArrayList) gson.fromJson(gson.toJson(e2), new f(this).getType()));
            }
            this.m.setList(this.n);
            return;
        }
        if (i2 == 0) {
            B();
            return;
        }
        if (i2 == -2) {
            D();
            return;
        }
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setTypeId(this.g);
        materialListRequest.setPageNum(this.i);
        materialListRequest.setPageSize(this.j);
        materialListRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            materialListRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).W2(materialListRequest).f(b()), new g());
    }

    public final void D() {
        glide.w_.a.m.a.a("getNewestMaterialList");
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.i);
        commonRequest.setPageSize(this.j);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).i0(commonRequest).f(b()), new i());
    }

    public final void E() {
        glide.w_.a.m.a.a("meterialByVip");
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setVip(this.g);
        commonRequest.setPageNum(this.i);
        commonRequest.setPageSize(this.j);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U0(commonRequest).f(b()), new a());
    }

    public void H(glide.r_.a.f.e eVar) {
        this.s = eVar;
    }

    public void I(MaterialHotListBean.HotListBean hotListBean) {
        MaterialHotListBean.HotListBean hotListBean2 = this.q;
        if (hotListBean2 == null || hotListBean2.getId() != hotListBean.getId()) {
            this.q = hotListBean;
            glide.r_.a.f.e eVar = this.s;
            if (eVar != null) {
                eVar.b(hotListBean);
            }
        }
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
        if (this.l) {
            return;
        }
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new b());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new c());
        int i2 = this.h;
        if (i2 == 0) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
            this.m = new MaterialAdapter(R.layout.item_scene_home, new ArrayList());
        } else if (i2 == 1 || i2 == 3) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
            this.m = new MaterialAdapter(R.layout.item_scene_centre, new ArrayList());
        } else if (i2 == 2) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 3));
            MaterialAdapter materialAdapter = new MaterialAdapter(R.layout.item_theme_scene_my, new ArrayList());
            this.m = materialAdapter;
            materialAdapter.d(this.h);
            this.m.c(this.g);
            this.m.b(new d(this));
        }
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.m.setOnItemClickListener(new e());
        this.recyclerView.setAdapter(this.m);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("sceneTypeId");
        this.h = bundle.getInt("showType");
        this.r = bundle.getString("title");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        m.j().f();
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.o = false;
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
        this.p = true;
        if (!this.o) {
            this.i = 1;
            C();
        }
        glide.w_.a.m.a.a("onResume");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
        this.p = false;
        glide.w_.a.m.a.a("onStop");
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(i0 i0Var) {
        MaterialHotListBean.HotListBean a2;
        if (this.p && this.h == 2 && (a2 = i0Var.a()) != null) {
            I(a2);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        MaterialAdapter materialAdapter = this.m;
        if (materialAdapter != null) {
            materialAdapter.notifyDataSetChanged();
        }
    }

    public final void z() {
        if (this.m.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setHint("更多素材定期更新，敬请期待~");
            noDataView.setMarginTop(50);
            this.m.setEmptyView(noDataView);
        }
    }
}
