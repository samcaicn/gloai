package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PhotoNetBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.photos.PhotosAdapter;
import com.six.common.view.NoDataView;
import f.u.a.a.b.a.f;
import f.u.a.a.b.c.e;
import f.u.a.a.b.c.g;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosNetFragment extends BaseFragment {
    public int g;
    public PhotosAdapter h;
    public boolean i;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public int j = 1;
    public int k = 20;
    public boolean l = true;
    public boolean m;
    public f.r.a.f.d n;

    @BindView(R.id.recycler_view)
    public RecyclerView rvPhotos;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements e {
        public a() {
        }

        @Override // f.u.a.a.b.c.e
        public void c(f fVar) {
            if (PhotosNetFragment.this.l) {
                PhotosNetFragment.this.B(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements g {
        public b() {
        }

        @Override // f.u.a.a.b.c.g
        public void a(@NonNull f fVar) {
            f.w.a.m.a.a("onRefresh");
            PhotosNetFragment.this.j = 1;
            PhotosNetFragment.this.h.removeAllFooterView();
            PhotosNetFragment.this.smartRefreshLayout.z(true);
            PhotosNetFragment.this.B(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements PhotosAdapter.c {
        public c() {
        }

        @Override // com.six.common.photos.PhotosAdapter.c
        public void a(int i) {
            if (PhotosNetFragment.this.n != null) {
                PhotosNetFragment.this.n.a(i);
            }
        }

        @Override // com.six.common.photos.PhotosAdapter.c
        public void b(String str) {
            if (PhotosNetFragment.this.n != null) {
                PhotosNetFragment.this.n.b();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PhotoNetBean>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = PhotosNetFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            PhotosNetFragment.this.smartRefreshLayout.o();
            PhotosNetFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PhotoNetBean> baseObjectResponse) {
            ImageView imageView = PhotosNetFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            PhotosNetFragment.this.i = true;
            PhotosNetFragment.this.smartRefreshLayout.o();
            PhotosNetFragment.this.smartRefreshLayout.j();
            PhotoNetBean data = baseObjectResponse.getData();
            ArrayList arrayList = new ArrayList();
            for (PhotoNetBean.ListDTO listDTO : data.getList()) {
                String[] split = listDTO.getUrl().split("\\.");
                String str2 = listDTO.getId() + "_" + listDTO.getFileName().split("\\.")[0] + "." + split[split.length - 1];
                String str3 = PhotosNetFragment.this.e().getExternalFilesDir("netmaterial").getAbsolutePath() + File.separator + str2;
                f.w.a.m.a.a("savePath:" + str3);
                arrayList.add(new PhotoBean(str2, new File(str3).exists() ? str3 : listDTO.getUrl(), listDTO.getUpdateDate(), 0, 0, 0L, 0L, PhotosNetFragment.this.g == 1 ? "image" : "video"));
            }
            if (data.isIsFirstPage()) {
                PhotosNetFragment.this.h.setList(arrayList);
            } else {
                PhotosNetFragment.this.h.addData(arrayList);
            }
            PhotosNetFragment.this.l = data.isHasNextPage();
            if (PhotosNetFragment.this.l) {
                PhotosNetFragment.this.j = data.getNextPage();
            } else {
                PhotosNetFragment.this.smartRefreshLayout.z(false);
                PhotosNetFragment.this.A();
            }
            PhotosNetFragment.this.z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public final void A() {
        if (this.h.getData().size() <= 0 || this.h.getItemCount() > this.h.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("未发现更多数据~");
        this.h.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void B(boolean z) {
        f.w.a.m.a.a("getMaterialList");
        if (z) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setType(this.g);
        commonRequest.setPageNum(this.j);
        commonRequest.setPageSize(this.k);
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).n1(commonRequest).f(b()), new d());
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
        int i = f.w.a.h.c.d;
        if (this.m) {
            return;
        }
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(f.u.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new a());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new b());
        this.rvPhotos.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.rvPhotos.setLayoutManager(new GridLayoutManager(e(), 3));
        PhotosAdapter photosAdapter = new PhotosAdapter(new ArrayList(), e(), i, false);
        this.h = photosAdapter;
        photosAdapter.e(new c());
        this.rvPhotos.setAdapter(this.h);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("type");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        f.w.a.m.a.a("onDestroy");
        this.i = false;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        f.w.a.m.a.a("onDestroyView");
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
        if (!this.i) {
            this.j = 1;
            B(true);
        }
        f.w.a.m.a.a("onResume");
    }

    public final void z() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setMarginTop(50);
            this.h.setEmptyView(noDataView);
        }
    }
}
