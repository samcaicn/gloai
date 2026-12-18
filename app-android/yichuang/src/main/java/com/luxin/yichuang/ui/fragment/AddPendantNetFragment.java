package com.luxin.yichuang.ui.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddPendantAdapter;
import com.luxin.yichuang.adapter.AddPendantNetTypeAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.bean.PendantBeanTitle;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantNetFragment extends BaseFragment {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public boolean g;
    public AddPendantNetTypeAdapter h;
    public final List<Fragment> i = new ArrayList();
    public List<AddPendantBean> j = new ArrayList();
    public AddPendantAdapter k;

    @BindView(R.id.ll_search)
    public LinearLayout llSearch;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rv_type)
    public RecyclerView rvType;

    @BindView(R.id.view_pager_son)
    public ViewPager viewPagerSon;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0) {
                AddPendantNetFragment.this.y();
                return;
            }
            AddPendantNetFragment.this.j.clear();
            AddPendantNetFragment.this.k.notifyDataSetChanged();
            AddPendantNetFragment.this.recyclerView.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<PendantBean.ListDTO>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PendantBean.ListDTO>> baseObjectResponse) {
            if (AddPendantNetFragment.this.recyclerView == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (PendantBean.ListDTO listDTO : baseObjectResponse.getData()) {
                AddPendantBean addPendantBean = new AddPendantBean();
                addPendantBean.setPendantBeanName(listDTO.getPendantName());
                addPendantBean.setListDTO(listDTO);
                arrayList.add(addPendantBean);
            }
            AddPendantNetFragment.this.k.setList(arrayList);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (AddPendantNetFragment.this.h.b() != i) {
                AddPendantNetFragment.this.h.c(i);
                AddPendantNetFragment.this.h.notifyDataSetChanged();
                AddPendantNetFragment.this.viewPagerSon.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.d {
        public d() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            AddPendantBean addPendantBean = (AddPendantBean) AddPendantNetFragment.this.k.getItem(i);
            PendantBean.ListDTO listDTO = addPendantBean.getListDTO();
            if (listDTO != null && listDTO.getVip() == 1 && !glide.w_.a.b.b.s()) {
                glide.r_.a.g.e.d(glide.r_.a.g.e.l0);
                return;
            }
            if (listDTO != null && listDTO.getVip() == 5 && !glide.w_.a.b.b.t()) {
                glide.r_.a.g.e.d(glide.r_.a.g.e.m0);
                return;
            }
            if (glide.r_.a.n.b.d(addPendantBean)) {
                glide.r_.a.n.b.g(addPendantBean);
            } else {
                glide.r_.a.n.b.a(addPendantBean);
            }
            q.a.a.c.c().l(new f());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<PendantBeanTitle>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PendantBeanTitle>> baseObjectResponse) {
            AddPendantNetFragment.this.g = true;
            AddPendantNetFragment.this.v(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static AddPendantNetFragment w() {
        return new AddPendantNetFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_pendant_net;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.rvType.setLayoutManager(new LinearLayoutManager(getContext()));
        AddPendantNetTypeAdapter addPendantNetTypeAdapter = new AddPendantNetTypeAdapter(new ArrayList());
        this.h = addPendantNetTypeAdapter;
        addPendantNetTypeAdapter.setOnItemClickListener(new c());
        this.rvType.setAdapter(this.h);
        this.recyclerView.setLayoutManager(new GridLayoutManager(e(), 3));
        this.k = new AddPendantAdapter(new ArrayList());
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("未搜索到相关挂件");
        noDataView.setMarginTop(50);
        this.k.setEmptyView(noDataView);
        this.k.setOnItemClickListener(new d());
        this.recyclerView.setAdapter(this.k);
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.recyclerView.setVisibility(8);
        this.editSearch.addTextChangedListener(new a());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.g) {
            return;
        }
        u();
    }

    public final void u() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C2().f(b()), new e());
    }

    public final void v(List<PendantBeanTitle> list) {
        ArrayList arrayList = new ArrayList();
        PendantBeanTitle pendantBeanTitle = new PendantBeanTitle();
        pendantBeanTitle.setName("金牌挂件");
        pendantBeanTitle.setId(0);
        list.add(0, pendantBeanTitle);
        PendantBeanTitle pendantBeanTitle2 = new PendantBeanTitle();
        pendantBeanTitle2.setName("免费挂件");
        pendantBeanTitle2.setId(-1);
        list.add(0, pendantBeanTitle2);
        PendantBeanTitle pendantBeanTitle3 = new PendantBeanTitle();
        pendantBeanTitle3.setName("全部挂件\n(最近更新)");
        pendantBeanTitle3.setId(-3);
        list.add(0, pendantBeanTitle3);
        for (PendantBeanTitle pendantBeanTitle4 : list) {
            arrayList.add(pendantBeanTitle4.getName());
            this.i.add(AddPendantNetSonFragment.A(pendantBeanTitle4.getId()));
        }
        this.h.setList(arrayList);
        this.viewPagerSon.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.i, (String[]) arrayList.toArray(new String[0])));
    }

    public void x() {
        for (Fragment fragment : this.i) {
            if (fragment instanceof AddPendantNetSonFragment) {
                ((AddPendantNetSonFragment) fragment).B();
            }
        }
    }

    public final void y() {
        this.recyclerView.setVisibility(0);
        String obj = this.editSearch.getText().toString();
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setName(obj);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C(commonRequest).f(b()), new b());
    }
}
