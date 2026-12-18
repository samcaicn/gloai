package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.MaterialItemBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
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
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgSceneSonFragment extends BaseFragment {
    public int g;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean k;
    public MaterialAdapter l;
    public boolean n;
    public MaterialHotListBean.HotListBean o;
    public String p;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public int h = 1;
    public int i = 20;
    public boolean j = true;
    public List<MaterialHotListBean.HotListBean> m = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.u_.a.a.b.c.e {
        public a() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (AddBgSceneSonFragment.this.j) {
                AddBgSceneSonFragment.this.J();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.u_.a.a.b.c.g {
        public b() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            AddBgSceneSonFragment.this.h = 1;
            AddBgSceneSonFragment.this.l.removeAllFooterView();
            AddBgSceneSonFragment.this.smartRefreshLayout.z(true);
            AddBgSceneSonFragment.this.J();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            boolean z = false;
            boolean z2 = true;
            if (id == 2131362668) {
                if (!glide.w_.a.b.b.n()) {
                    LoginActivity.i0(AddBgSceneSonFragment.this.e(), 3);
                    return;
                }
                MaterialHotListBean.HotListBean hotListBean = (MaterialHotListBean.HotListBean) AddBgSceneSonFragment.this.l.getData().get(i);
                int vip = hotListBean.getVip();
                if (vip != 1 ? vip != 2 ? vip != 3 ? vip != 4 ? vip != 5 ? vip != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A() : glide.w_.a.b.b.s()) {
                    z = true;
                }
                if (z) {
                    AddBgSceneSonFragment.this.R(hotListBean, true);
                    return;
                } else {
                    glide.r_.a.g.e.j(vip);
                    return;
                }
            }
            if (id != 2131362795) {
                return;
            }
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(AddBgSceneSonFragment.this.e(), 3);
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = (MaterialHotListBean.HotListBean) AddBgSceneSonFragment.this.l.getData().get(i);
            int vip2 = hotListBean2.getVip();
            if (vip2 != 1 ? !(vip2 != 2 ? vip2 != 3 ? vip2 != 4 ? vip2 != 5 ? vip2 != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A()) : !glide.w_.a.b.b.s()) {
                z2 = false;
            }
            if (z2) {
                AddBgSceneSonFragment.this.R(hotListBean2, false);
            } else {
                glide.r_.a.g.e.j(vip2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends l {
        public final /* synthetic */ MaterialHotListBean.HotListBean a;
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
                int indexOf = AddBgSceneSonFragment.this.l.getData().indexOf(d.this.a);
                if (indexOf != -1 && indexOf != AddBgSceneSonFragment.this.l.getDownloadPosition()) {
                    AddBgSceneSonFragment.this.l.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                AddBgSceneSonFragment.this.l.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AddBgSceneSonFragment.this.l.setDownloadPosition(-1);
                if (new File(d.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    if (glide.r_.a.n.c.g(d.this.a.getVideoUrl()) != null) {
                        glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                        bVar.b(1);
                        q.a.a.c.c().l(bVar);
                    }
                    AppCompatActivity e = AddBgSceneSonFragment.this.e();
                    d dVar = d.this;
                    PreviewSceneActivity.L(e, dVar.c, dVar.a.getForePic());
                    d dVar2 = d.this;
                    AddBgSceneSonFragment.this.Q(dVar2.a);
                    if (AddBgSceneSonFragment.this.o == null || !AddBgSceneSonFragment.this.o.equals(d.this.a)) {
                        return;
                    }
                    AddBgSceneSonFragment.this.o = null;
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AddBgSceneSonFragment.this.o.equals(d.this.a)) {
                    AddBgSceneSonFragment.this.o = null;
                }
                AddBgSceneSonFragment.this.l.setDownloadPosition(-1);
            }
        }

        public d(MaterialHotListBean.HotListBean hotListBean, String str, String str2) {
            this.a = hotListBean;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (AddBgSceneSonFragment.this.recyclerView == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            AddBgSceneSonFragment.this.c().post(new b());
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            AddBgSceneSonFragment addBgSceneSonFragment = AddBgSceneSonFragment.this;
            if (addBgSceneSonFragment.recyclerView == null) {
                return;
            }
            addBgSceneSonFragment.c().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            if (a0.a(AddBgSceneSonFragment.this.e())) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddBgSceneSonFragment.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            AddBgSceneSonFragment.this.c().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<ArrayList<MaterialHotListBean.HotListBean>> {
        public e(AddBgSceneSonFragment addBgSceneSonFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<MaterialItemBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.n = true;
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                AddBgSceneSonFragment.this.l.setList(data.getList());
                if (data.getList().size() == 0) {
                    AddBgSceneSonFragment.this.l.getData().clear();
                    AddBgSceneSonFragment.this.l.notifyDataSetChanged();
                }
            } else {
                AddBgSceneSonFragment.this.l.addData(data.getList());
            }
            AddBgSceneSonFragment.this.j = data.isHasNextPage();
            if (!AddBgSceneSonFragment.this.j) {
                AddBgSceneSonFragment.this.smartRefreshLayout.z(false);
                AddBgSceneSonFragment.this.G();
            } else {
                AddBgSceneSonFragment.this.h = data.getNextPage();
            }
            AddBgSceneSonFragment.this.F();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<MaterialHotListBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            AddBgSceneSonFragment addBgSceneSonFragment = AddBgSceneSonFragment.this;
            if (addBgSceneSonFragment.ivLoading == null) {
                return;
            }
            addBgSceneSonFragment.m.clear();
            AddBgSceneSonFragment.this.m.addAll(baseObjectResponse.getData().getHotList());
            AddBgSceneSonFragment.this.n = true;
            AddBgSceneSonFragment.this.smartRefreshLayout.A(false);
            AddBgSceneSonFragment.this.smartRefreshLayout.z(false);
            AddBgSceneSonFragment.this.l.setList(AddBgSceneSonFragment.this.m);
            AddBgSceneSonFragment.this.G();
            AddBgSceneSonFragment.this.F();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<MaterialItemBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.n = true;
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                AddBgSceneSonFragment.this.l.setList(data.getList());
                if (data.getList().size() == 0) {
                    AddBgSceneSonFragment.this.l.getData().clear();
                    AddBgSceneSonFragment.this.l.notifyDataSetChanged();
                }
            } else {
                AddBgSceneSonFragment.this.l.addData(data.getList());
            }
            AddBgSceneSonFragment.this.j = data.isHasNextPage();
            if (!AddBgSceneSonFragment.this.j) {
                AddBgSceneSonFragment.this.smartRefreshLayout.z(false);
                AddBgSceneSonFragment.this.G();
            } else {
                AddBgSceneSonFragment.this.h = data.getNextPage();
            }
            AddBgSceneSonFragment.this.F();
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
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialItemBean> baseObjectResponse) {
            ImageView imageView = AddBgSceneSonFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgSceneSonFragment.this.n = true;
            AddBgSceneSonFragment.this.smartRefreshLayout.o();
            AddBgSceneSonFragment.this.smartRefreshLayout.j();
            MaterialItemBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                AddBgSceneSonFragment.this.l.setList(data.getList());
                if (data.getList().size() == 0) {
                    AddBgSceneSonFragment.this.l.getData().clear();
                    AddBgSceneSonFragment.this.l.notifyDataSetChanged();
                }
            } else {
                AddBgSceneSonFragment.this.l.addData(data.getList());
            }
            AddBgSceneSonFragment.this.j = data.isHasNextPage();
            if (!AddBgSceneSonFragment.this.j) {
                AddBgSceneSonFragment.this.smartRefreshLayout.z(false);
                AddBgSceneSonFragment.this.G();
            } else {
                AddBgSceneSonFragment.this.h = data.getNextPage();
            }
            AddBgSceneSonFragment.this.F();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static AddBgSceneSonFragment M(int i2) {
        AddBgSceneSonFragment addBgSceneSonFragment = new AddBgSceneSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i2);
        addBgSceneSonFragment.setArguments(bundle);
        return addBgSceneSonFragment;
    }

    public static AddBgSceneSonFragment N(int i2, String str) {
        AddBgSceneSonFragment addBgSceneSonFragment = new AddBgSceneSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("sceneTypeId", i2);
        bundle.putString("title", str);
        addBgSceneSonFragment.setArguments(bundle);
        return addBgSceneSonFragment;
    }

    public final void F() {
        if (this.l.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setMarginTop(50);
            this.l.setEmptyView(noDataView);
        }
    }

    public final void G() {
        if (this.l.getData().size() <= 0 || this.l.getItemCount() > this.l.getData().size()) {
            return;
        }
        this.l.addFooterView(new NoMoreDataView(e()));
        this.smartRefreshLayout.z(false);
    }

    public final void H(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(hotListBean.getVideoUrl(), new d(hotListBean, str, str2));
    }

    public final void I() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            commonRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).y1(commonRequest).f(b()), new g());
    }

    public final void J() {
        glide.w_.a.m.a.a("getMaterialList");
        if (!TextUtils.isEmpty(this.p) && (this.p.equals("金牌会员专属") || this.p.equals("特供会员专属") || this.p.equals("特惠会员专属") || this.p.equals("特邀会员专属") || this.p.equals("免费场景") || this.p.equals("场景示例") || this.p.equals("普通VIP专属"))) {
            L();
            return;
        }
        int i2 = this.g;
        if (i2 == -3) {
            this.n = true;
            this.smartRefreshLayout.A(false);
            this.smartRefreshLayout.z(false);
            this.m.clear();
            List<DownloadedSceneEntity> e2 = glide.r_.a.n.g.f.b().e();
            if (e2 != null && e2.size() != 0) {
                Gson gson = new Gson();
                this.m.addAll((ArrayList) gson.fromJson(gson.toJson(e2), new e(this).getType()));
            }
            this.l.setList(this.m);
            return;
        }
        if (i2 == 0) {
            I();
            return;
        }
        if (i2 == -2) {
            K();
            return;
        }
        if (this.l.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        MaterialListRequest materialListRequest = new MaterialListRequest();
        materialListRequest.setTypeId(this.g);
        materialListRequest.setPageNum(this.h);
        materialListRequest.setPageSize(this.i);
        materialListRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            materialListRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).W2(materialListRequest).f(b()), new f());
    }

    public final void K() {
        glide.w_.a.m.a.a("getNewestMaterialList");
        if (this.l.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.h);
        commonRequest.setPageSize(this.i);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).i0(commonRequest).f(b()), new h());
    }

    public final void L() {
        glide.w_.a.m.a.a("meterialByVip");
        if (this.l.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setVip(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U0(commonRequest).f(b()), new i());
    }

    public void O() {
        MaterialAdapter materialAdapter = this.l;
        if (materialAdapter != null) {
            materialAdapter.notifyDataSetChanged();
        }
    }

    public void P() {
    }

    public final void Q(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    public final void R(MaterialHotListBean.HotListBean hotListBean, boolean z) {
        AddBgBean h2;
        boolean d2 = glide.r_.a.n.g.f.b().d(hotListBean);
        String str = hotListBean.getName() + "." + hotListBean.getVideoUrl().split("\\.")[r1.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("template_material");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        String str4 = str2 + str3 + "template_material" + str3 + hotListBean.getName() + ".temp";
        if (z) {
            if (d2) {
                PreviewSceneActivity.L(e(), sb2, hotListBean.getForePic());
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = this.o;
            if (hotListBean2 == null) {
                m.j().f();
                this.o = hotListBean;
                H(str4, sb2, hotListBean);
                return;
            } else {
                if (hotListBean2.equals(hotListBean)) {
                    return;
                }
                m.j().f();
                this.o = hotListBean;
                H(str4, sb2, hotListBean);
                return;
            }
        }
        int i2 = glide.r_.a.n.c.a;
        if (i2 == 3 || i2 == 4) {
            glide.r_.a.n.c.l.clear();
        }
        if (TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
            h2 = glide.r_.a.n.c.g(hotListBean.getVideoUrl());
            if (h2 == null) {
                h2 = glide.r_.a.n.c.g(sb2);
            }
        } else {
            h2 = glide.r_.a.n.c.h(hotListBean.getVideoUrl(), hotListBean.getId());
        }
        if (h2 != null) {
            glide.r_.a.n.c.l.remove(h2);
        } else {
            TextUtils.isEmpty(hotListBean.getBgBeanJson());
            AddBgBean addBgBean = new AddBgBean();
            addBgBean.setAddBgOrQgLocalPath(sb2);
            addBgBean.setBgOrQgName(hotListBean.getName());
            addBgBean.setForePath(hotListBean.getForePic());
            addBgBean.setAddBgOrQgDownloadPath(hotListBean.getVideoUrl());
            addBgBean.setBgBeanJson(hotListBean.getBgBeanJson());
            addBgBean.setHotListBean(hotListBean);
            if (!glide.r_.a.n.c.a(addBgBean)) {
                return;
            }
        }
        q.a.a.c.c().l(new glide.r_.a.d.b());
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
        TextUtils.isEmpty(this.p);
        this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 2));
        this.l = new MaterialAdapter(R.layout.item_scene_add_bg, new ArrayList());
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.l.addChildClickViewIds(new int[]{R.id.iv_preview, R.id.iv_theme_scene_cover});
        this.l.setOnItemChildClickListener(new c());
        this.recyclerView.setAdapter(this.l);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("sceneTypeId");
        this.p = bundle.getString("title");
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
            J();
        }
        glide.w_.a.m.a.a("onResume");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
        glide.w_.a.m.a.a("onStop");
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        MaterialAdapter materialAdapter = this.l;
        if (materialAdapter != null) {
            materialAdapter.notifyDataSetChanged();
        }
    }
}
