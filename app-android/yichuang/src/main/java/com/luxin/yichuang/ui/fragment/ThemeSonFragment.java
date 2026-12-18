package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.LiveThemePageBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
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
import glide.r_.a.d.s0;
import glide.r_.a.n.g.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeSonFragment extends BaseFragment {
    public int g;
    public int h;
    public String i;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public LiveThemeAdapter j;
    public boolean k;
    public boolean l;
    public int m = 1;
    public int n = 20;
    public boolean o = true;

    @BindView(R.id.rv_theme)
    public RecyclerView rvTheme;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.k = true;
            ThemeSonFragment.this.j.setList(baseObjectResponse.getData());
            if (baseObjectResponse.getData().size() == 0) {
                ThemeSonFragment.this.j.getData().clear();
                ThemeSonFragment.this.j.notifyDataSetChanged();
            }
            ThemeSonFragment.this.ivLoading.setVisibility(8);
            ThemeSonFragment.this.rvTheme.setVisibility(0);
            ThemeSonFragment.this.o = false;
            ThemeSonFragment.this.z();
            ThemeSonFragment.this.y();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public final /* synthetic */ List d;

        public b(List list) {
            this.d = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.k = true;
            ArrayList arrayList = new ArrayList();
            List list = this.d;
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.addAll(baseObjectResponse.getData());
            ThemeSonFragment.this.j.setList(arrayList);
            if (arrayList.size() == 0) {
                ThemeSonFragment.this.j.getData().clear();
                ThemeSonFragment.this.j.notifyDataSetChanged();
            }
            ThemeSonFragment.this.ivLoading.setVisibility(8);
            ThemeSonFragment.this.o = false;
            ThemeSonFragment.this.z();
            ThemeSonFragment.this.y();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.k = true;
            ThemeSonFragment.this.j.setList(baseObjectResponse.getData());
            if (baseObjectResponse.getData().size() == 0) {
                ThemeSonFragment.this.j.getData().clear();
                ThemeSonFragment.this.j.notifyDataSetChanged();
            }
            ThemeSonFragment.this.ivLoading.setVisibility(8);
            ThemeSonFragment.this.rvTheme.setVisibility(0);
            ThemeSonFragment.this.o = false;
            ThemeSonFragment.this.z();
            ThemeSonFragment.this.y();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<LiveThemePageBean>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ThemeSonFragment themeSonFragment = ThemeSonFragment.this;
            if (themeSonFragment.ivLoading == null) {
                return;
            }
            themeSonFragment.smartRefreshLayout.o();
            ThemeSonFragment.this.smartRefreshLayout.j();
            ThemeSonFragment.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemePageBean> baseObjectResponse) {
            ImageView imageView = ThemeSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ThemeSonFragment.this.rvTheme.setVisibility(0);
            ThemeSonFragment.this.k = true;
            ThemeSonFragment.this.smartRefreshLayout.o();
            ThemeSonFragment.this.smartRefreshLayout.j();
            LiveThemePageBean data = baseObjectResponse.getData();
            if (data.isFirstPage()) {
                ThemeSonFragment.this.j.setList(data.getList());
                if (data.getList().size() == 0) {
                    ThemeSonFragment.this.j.getData().clear();
                    ThemeSonFragment.this.j.notifyDataSetChanged();
                }
            } else {
                ThemeSonFragment.this.j.addData(data.getList());
            }
            ThemeSonFragment.this.o = data.isHasNextPage();
            if (!ThemeSonFragment.this.o) {
                ThemeSonFragment.this.smartRefreshLayout.z(false);
                ThemeSonFragment.this.z();
            } else {
                ThemeSonFragment.this.m = data.getNextPage();
            }
            ThemeSonFragment.this.y();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.u_.a.a.b.c.e {
        public e() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (ThemeSonFragment.this.o) {
                ThemeSonFragment.this.C();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.u_.a.a.b.c.g {
        public f() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            ThemeSonFragment.this.m = 1;
            ThemeSonFragment.this.j.removeAllFooterView();
            ThemeSonFragment.this.smartRefreshLayout.z(true);
            ThemeSonFragment.this.C();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.d {
        public g() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(ThemeSonFragment.this.e(), 3);
            } else {
                ScDetailsActivity.O0(ThemeSonFragment.this.e(), 3, glide.w_.a.m.f.a((LiveThemeBean) ThemeSonFragment.this.j.getData().get(i)));
            }
        }
    }

    public ThemeSonFragment() {
        new ArrayList();
    }

    public static ThemeSonFragment E(int i, int i2, String str) {
        ThemeSonFragment themeSonFragment = new ThemeSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        bundle.putInt("themeTypeId", i2);
        bundle.putString("themeTypeName", str);
        themeSonFragment.setArguments(bundle);
        return themeSonFragment;
    }

    public final void A() {
        if (this.j.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o1().f(b()), new a());
    }

    public final void B() {
        if (this.j.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.m);
        commonRequest.setPageSize(this.n);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).K2(commonRequest).f(b()), new d());
    }

    public final void C() {
        if (this.i.equals("热门")) {
            A();
            return;
        }
        if (!this.i.equals("免费场景组") && !this.i.equals("场景组示例")) {
            if (!this.i.equals("金牌会员专属") && !this.i.equals("特供会员专属") && !this.i.equals("特惠会员专属") && !this.i.equals("特邀会员专属") && !this.i.equals("普通VIP专属")) {
                if (this.i.equals("全部场景组\n(最近更新)")) {
                    B();
                    return;
                }
                if (this.i.equals("已下载")) {
                    if (this.ivLoading == null) {
                        return;
                    }
                    this.smartRefreshLayout.A(false);
                    this.smartRefreshLayout.z(false);
                    List<ThemeEntity> c2 = t.a().c();
                    ArrayList arrayList = new ArrayList();
                    Gson c3 = glide.w_.a.m.f.c();
                    Iterator<ThemeEntity> it = c2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(c3.fromJson(it.next().getThemeBeanJson(), LiveThemeBean.class));
                    }
                    this.j.setList(arrayList);
                    this.ivLoading.setVisibility(8);
                    this.rvTheme.setVisibility(0);
                    this.o = false;
                    if (this.j.getEmptyLayout() == null) {
                        NoDataView noDataView = new NoDataView(e());
                        noDataView.setHint("没有已下载的场景组");
                        noDataView.setMarginTop(50);
                        this.j.setEmptyView(noDataView);
                        return;
                    }
                    return;
                }
                D();
                return;
            }
            F(null);
            return;
        }
        this.h = 0;
        F(null);
    }

    public final void D() {
        if (this.j.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            commonRequest.setLiveType(1);
        }
        commonRequest.setTypeId(this.h);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).a2(commonRequest).f(b()), new c());
    }

    public final void F(List<LiveThemeBean> list) {
        if (this.j.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setVip(this.h);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).A0(commonRequest).f(b()), new b(list));
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_them_son;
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
        this.smartRefreshLayout.C(new e());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new f());
        if (this.g == 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.smartRefreshLayout.getLayoutParams();
            layoutParams.leftMargin = glide.w_.a.m.c.i(6.0f);
            layoutParams.rightMargin = glide.w_.a.m.c.i(6.0f);
        }
        int i = this.g;
        if (i == 0 || i == 1) {
            this.rvTheme.setLayoutManager(new GridLayoutManager(getContext(), 2));
            this.j = new LiveThemeAdapter(R.layout.item_theme_scene_home, new ArrayList());
        } else if (i == 2) {
            this.rvTheme.setLayoutManager(new GridLayoutManager(getContext(), 2));
            this.j = new LiveThemeAdapter(R.layout.item_theme_scene_centre, new ArrayList());
        } else if (i == 3) {
            this.rvTheme.setLayoutManager(new GridLayoutManager(getContext(), 3));
            this.j = new LiveThemeAdapter(R.layout.item_theme_scene_my, new ArrayList());
        }
        this.j.setOnItemClickListener(new g());
        this.rvTheme.setAdapter(this.j);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
        this.h = bundle.getInt("themeTypeId");
        this.i = bundle.getString("themeTypeName");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.k = false;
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
        glide.w_.a.m.a.b("aaat", "onResume_isInitLoadData:" + this.k + ",themeTypeName:" + this.i);
        if (this.k) {
            return;
        }
        C();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        LiveThemeAdapter liveThemeAdapter = this.j;
        if (liveThemeAdapter != null) {
            liveThemeAdapter.notifyDataSetChanged();
        }
        if (!this.i.equals("已下载") || this.ivLoading == null) {
            return;
        }
        List<ThemeEntity> c2 = t.a().c();
        ArrayList arrayList = new ArrayList();
        Gson c3 = glide.w_.a.m.f.c();
        Iterator<ThemeEntity> it = c2.iterator();
        while (it.hasNext()) {
            arrayList.add(c3.fromJson(it.next().getThemeBeanJson(), LiveThemeBean.class));
        }
        this.j.setList(arrayList);
        this.k = true;
        this.ivLoading.setVisibility(8);
        this.rvTheme.setVisibility(0);
        this.o = false;
        y();
    }

    public final void y() {
        if (this.j.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setHint("更多素材定期更新，敬请期待~");
            noDataView.setMarginTop(50);
            this.j.setEmptyView(noDataView);
        }
    }

    public final void z() {
        if (this.j.getData().size() <= 0 || this.j.getItemCount() > this.j.getData().size()) {
            return;
        }
        this.j.addFooterView(new NoMoreDataView(e()));
        this.smartRefreshLayout.z(false);
    }
}
