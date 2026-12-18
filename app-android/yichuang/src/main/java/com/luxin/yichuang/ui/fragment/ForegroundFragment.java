package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.ForegroundBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundFragment extends BaseFragment {
    public ThemeSceneTypeAdapter i;
    public boolean j;

    @BindView(R.id.ll_material_center)
    public LinearLayout llMaterialCenter;

    @BindView(R.id.rv_scene_type)
    public RecyclerView rvSceneType;

    @BindView(R.id.view_pager_center)
    public ViewPager viewPagerCenter;
    public final List<ForegroundBean.ForesDTO> g = new ArrayList();
    public final List<MaterialHotListBean.MaterialTypesBean> h = new ArrayList();
    public final List<Fragment> k = new ArrayList();
    public final List<Integer> l = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (ForegroundFragment.this.i.b() != i) {
                ForegroundFragment.this.i.c(i);
                ForegroundFragment.this.i.notifyDataSetChanged();
                ForegroundFragment.this.viewPagerCenter.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<ForegroundBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ForegroundBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            ForegroundFragment foregroundFragment = ForegroundFragment.this;
            if (foregroundFragment.rvSceneType == null) {
                return;
            }
            foregroundFragment.j = true;
            ForegroundBean data = baseObjectResponse.getData();
            ForegroundFragment.this.g.clear();
            ForegroundFragment.this.g.addAll(data.getFores());
            ForegroundFragment.this.h.clear();
            ForegroundFragment.this.l.clear();
            MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean.setName("全部前景");
            materialTypesBean.setId(-2);
            ForegroundFragment.this.h.add(materialTypesBean);
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName("热门推荐");
            ForegroundFragment.this.h.add(materialTypesBean2);
            for (ForegroundBean.ForeTypesDTO foreTypesDTO : data.getForeTypes()) {
                MaterialHotListBean.MaterialTypesBean materialTypesBean3 = new MaterialHotListBean.MaterialTypesBean();
                materialTypesBean3.setName(foreTypesDTO.getName());
                materialTypesBean3.setId(foreTypesDTO.getId());
                ForegroundFragment.this.h.add(materialTypesBean3);
            }
            ForegroundFragment.this.i.setList(ForegroundFragment.this.h);
            ForegroundFragment.this.v();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_qg;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.llMaterialCenter.setVisibility(0);
        this.rvSceneType.setLayoutManager(new LinearLayoutManager(getContext()));
        ThemeSceneTypeAdapter themeSceneTypeAdapter = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
        this.i = themeSceneTypeAdapter;
        themeSceneTypeAdapter.setOnItemClickListener(new a());
        this.rvSceneType.setAdapter(this.i);
    }

    @OnClick({R.id.ll_search})
    public void onClick(View view) {
        if (view.getId() != 2131363403) {
            return;
        }
        AddBgMaterialSearchActivity.W(e(), 2);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.j) {
            return;
        }
        u();
    }

    public final void u() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t().f(b()), new b());
    }

    public final void v() {
        try {
            this.k.clear();
            for (MaterialHotListBean.MaterialTypesBean materialTypesBean : new ArrayList(this.h)) {
                this.l.add(Integer.valueOf(materialTypesBean.getId()));
                this.k.add(ForegroundSonFragment.H(materialTypesBean.getId(), this.g));
            }
            this.viewPagerCenter.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.k, this.h));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void w() {
        Iterator<Fragment> it = this.k.iterator();
        while (it.hasNext()) {
            ((ForegroundSonFragment) it.next()).I();
        }
    }
}
