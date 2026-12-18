package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ForegroundAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.ForegroundBean;
import com.luxin.yichuang.bean.ForegroundPageBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.ui.act.ForegroundPreviewActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.p.a0;
import glide.u_.a.a.b.a.f;
import glide.u_.a.a.b.c.g;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundSonFragment extends BaseFragment {
    public int g;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean k;
    public ForegroundAdapter l;
    public boolean n;
    public ForegroundBean.ForesDTO o;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public int h = 1;
    public int i = 20;
    public boolean j = true;
    public List<ForegroundBean.ForesDTO> m = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.u_.a.a.b.c.e {
        public a() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(f fVar) {
            if (ForegroundSonFragment.this.j) {
                ForegroundSonFragment.this.G();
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
            ForegroundSonFragment.this.h = 1;
            ForegroundSonFragment.this.l.removeAllFooterView();
            ForegroundSonFragment.this.smartRefreshLayout.z(true);
            ForegroundSonFragment.this.G();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {
            public final /* synthetic */ ForegroundBean.ForesDTO a;

            public a(ForegroundBean.ForesDTO foresDTO) {
                this.a = foresDTO;
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (z) {
                    ForegroundSonFragment.this.J(this.a, true);
                } else {
                    glide.r_.a.g.e.j(0);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.r_.a.f.b {
            public final /* synthetic */ ForegroundBean.ForesDTO a;

            public b(ForegroundBean.ForesDTO foresDTO) {
                this.a = foresDTO;
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (z) {
                    ForegroundSonFragment.this.J(this.a, false);
                } else {
                    glide.r_.a.g.e.j(0);
                }
            }
        }

        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id == 2131362668) {
                if (!glide.w_.a.b.b.n()) {
                    LoginActivity.i0(ForegroundSonFragment.this.e(), 3);
                    return;
                }
                ForegroundBean.ForesDTO foresDTO = (ForegroundBean.ForesDTO) ForegroundSonFragment.this.l.getData().get(i);
                if (foresDTO.getVip() != 1) {
                    ForegroundSonFragment.this.J(foresDTO, true);
                    return;
                } else {
                    glide.r_.a.h.c.b(new a(foresDTO));
                    return;
                }
            }
            if (id != 2131362795) {
                return;
            }
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(ForegroundSonFragment.this.e(), 3);
                return;
            }
            ForegroundBean.ForesDTO foresDTO2 = (ForegroundBean.ForesDTO) ForegroundSonFragment.this.l.getData().get(i);
            if (foresDTO2.getVip() != 1) {
                ForegroundSonFragment.this.J(foresDTO2, false);
            } else {
                glide.r_.a.h.c.b(new b(foresDTO2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends l {
        public final /* synthetic */ ForegroundBean.ForesDTO a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                int indexOf = ForegroundSonFragment.this.l.getData().indexOf(d.this.a);
                if (indexOf != -1 && indexOf != ForegroundSonFragment.this.l.getDownloadPosition()) {
                    ForegroundSonFragment.this.l.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                ForegroundSonFragment.this.l.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ForegroundSonFragment.this.l.setDownloadPosition(-1);
                if (new File(d.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    if (glide.r_.a.n.c.g(d.this.a.getFore_url()) != null) {
                        glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                        bVar.b(1);
                        q.a.a.c.c().l(bVar);
                    }
                    AppCompatActivity e = ForegroundSonFragment.this.e();
                    String fore_url = d.this.a.getFore_url();
                    d dVar = d.this;
                    ForegroundPreviewActivity.F(e, fore_url, dVar.c, dVar.a.getName());
                    if (ForegroundSonFragment.this.o == null || !ForegroundSonFragment.this.o.equals(d.this.a)) {
                        return;
                    }
                    ForegroundSonFragment.this.o = null;
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ForegroundSonFragment.this.o.equals(d.this.a)) {
                    ForegroundSonFragment.this.o = null;
                }
                ForegroundSonFragment.this.l.setDownloadPosition(-1);
            }
        }

        public d(ForegroundBean.ForesDTO foresDTO, String str, String str2) {
            this.a = foresDTO;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (ForegroundSonFragment.this.recyclerView == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            ForegroundSonFragment.this.c().post(new b());
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            ForegroundSonFragment foregroundSonFragment = ForegroundSonFragment.this;
            if (foregroundSonFragment.recyclerView == null) {
                return;
            }
            foregroundSonFragment.c().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            if (a0.a(ForegroundSonFragment.this.e())) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (ForegroundSonFragment.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            ForegroundSonFragment.this.c().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<ForegroundPageBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = ForegroundSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ForegroundSonFragment.this.smartRefreshLayout.o();
            ForegroundSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ForegroundPageBean> baseObjectResponse) {
            ImageView imageView = ForegroundSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            ForegroundSonFragment.this.n = true;
            ForegroundSonFragment.this.smartRefreshLayout.o();
            ForegroundSonFragment.this.smartRefreshLayout.j();
            ForegroundPageBean data = baseObjectResponse.getData();
            glide.t_.a.f.f("testhehe").d(data.getList().get(data.getList().size() - 1).getName() + "前景json为:" + data.getList().get(data.getList().size() - 1).getForegroundJson(), new Object[0]);
            if (data.isIsFirstPage()) {
                ForegroundSonFragment.this.l.setList(data.getList());
                if (data.getList().size() == 0) {
                    ForegroundSonFragment.this.l.getData().clear();
                    ForegroundSonFragment.this.l.notifyDataSetChanged();
                }
            } else {
                ForegroundSonFragment.this.l.addData(data.getList());
            }
            ForegroundSonFragment.this.j = data.isHasNextPage();
            if (!ForegroundSonFragment.this.j) {
                ForegroundSonFragment.this.smartRefreshLayout.z(false);
                ForegroundSonFragment.this.E();
            } else {
                ForegroundSonFragment.this.h = data.getNextPage();
            }
            ForegroundSonFragment.this.D();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static ForegroundSonFragment H(int i, List<ForegroundBean.ForesDTO> list) {
        ForegroundSonFragment foregroundSonFragment = new ForegroundSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i);
        bundle.putParcelableArrayList("hotListBeans", (ArrayList) list);
        foregroundSonFragment.setArguments(bundle);
        return foregroundSonFragment;
    }

    public final void D() {
        if (this.l.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setMarginTop(50);
            this.l.setEmptyView(noDataView);
        }
    }

    public final void E() {
        if (this.l.getData().size() <= 0 || this.l.getItemCount() > this.l.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("更多前景定时更新，敬请期待~");
        this.l.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void F(String str, String str2, ForegroundBean.ForesDTO foresDTO) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(foresDTO.getFore_url(), new d(foresDTO, str, str2));
    }

    public final void G() {
        glide.w_.a.m.a.a("getMaterialList");
        if (this.g == 0) {
            this.n = true;
            this.smartRefreshLayout.A(false);
            this.smartRefreshLayout.z(false);
            this.l.setList(this.m);
            return;
        }
        if (this.l.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageSize(this.i);
        commonRequest.setPageNum(this.h);
        commonRequest.setFore_type_id(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).v2(commonRequest).f(b()), new e());
    }

    public void I() {
        ForegroundAdapter foregroundAdapter = this.l;
        if (foregroundAdapter != null) {
            foregroundAdapter.notifyDataSetChanged();
        }
    }

    public final void J(ForegroundBean.ForesDTO foresDTO, boolean z) {
        String[] split = foresDTO.getFore_url().split("\\.");
        String str = foresDTO.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("foreground");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        String str4 = str2 + str3 + "foreground" + str3 + foresDTO.getName() + ".temp";
        File file = new File(sb2);
        boolean z2 = file.exists() && file.length() > 0;
        if (!z) {
            AddBgBean g = glide.r_.a.n.c.g(foresDTO.getFore_url());
            if (g == null) {
                g = glide.r_.a.n.c.g(sb2);
            }
            if (g != null) {
                glide.r_.a.n.c.l.remove(g);
            } else {
                AddBgBean addBgBean = new AddBgBean();
                addBgBean.setAddBgOrQgLocalPath(sb2);
                addBgBean.setBgOrQgName(foresDTO.getName());
                addBgBean.setAddBgOrQgDownloadPath(foresDTO.getFore_url());
                addBgBean.setForegroundJson(foresDTO.getForegroundJson());
                if (!glide.r_.a.n.c.a(addBgBean)) {
                    return;
                }
            }
            q.a.a.c.c().l(new glide.r_.a.d.b());
            return;
        }
        if (z2) {
            ForegroundPreviewActivity.F(e(), foresDTO.getFore_url(), sb2, foresDTO.getName());
            return;
        }
        ForegroundBean.ForesDTO foresDTO2 = this.o;
        if (foresDTO2 == null) {
            m.j().f();
            this.o = foresDTO;
            F(str4, sb2, foresDTO);
        } else {
            if (foresDTO2.equals(foresDTO)) {
                return;
            }
            m.j().f();
            this.o = foresDTO;
            F(str4, sb2, foresDTO);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_bg_scene_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.k) {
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
        this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
        this.l = new ForegroundAdapter(R.layout.item_scene_add_bg, new ArrayList());
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.l.addChildClickViewIds(new int[]{R.id.iv_preview, R.id.iv_theme_scene_cover});
        this.l.setOnItemChildClickListener(new c());
        this.recyclerView.setAdapter(this.l);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        int i = bundle.getInt("sceneTypeId");
        this.g = i;
        if (i == 0) {
            this.m = bundle.getParcelableArrayList("hotListBeans");
            glide.w_.a.m.a.c("hotListBean:" + this.m.size());
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        m.j().f();
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.n = false;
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
        if (!this.n) {
            this.h = 1;
            G();
        }
        glide.w_.a.m.a.a("onResume");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
        glide.w_.a.m.a.a("onStop");
    }
}
