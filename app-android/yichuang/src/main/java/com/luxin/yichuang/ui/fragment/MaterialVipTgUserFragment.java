package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScMainAdapter;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgUserFragment extends BaseFragment {

    @BindView(R.id.edit_search_sc)
    public EditText editSearchSc;
    public int g;
    public TgScMainAdapter h;
    public NoDataView j;
    public String l;

    @BindView(R.id.rv_sc)
    public RecyclerView rvSc;
    public final List<TgScMainBean> i = new ArrayList();
    public boolean k = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TgScMainBean tgScMainBean = (TgScMainBean) MaterialVipTgUserFragment.this.h.getItem(i);
            if (view.getId() != 2131363886) {
                return;
            }
            if (glide.w_.a.b.b.n()) {
                ScTgBuyActivity.B0(MaterialVipTgUserFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType());
            } else {
                LoginActivity.i0(MaterialVipTgUserFragment.this.e(), 3);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                MaterialVipTgUserFragment.this.h.setList(new ArrayList(MaterialVipTgUserFragment.this.i));
                if (MaterialVipTgUserFragment.this.j != null) {
                    MaterialVipTgUserFragment.this.j.setHint("未购买该类型素材");
                    return;
                }
                return;
            }
            String obj = editable.toString();
            ArrayList arrayList = new ArrayList();
            for (TgScMainBean tgScMainBean : MaterialVipTgUserFragment.this.i) {
                if (!TextUtils.isEmpty(tgScMainBean.getName()) && tgScMainBean.getName().contains(obj)) {
                    arrayList.add(tgScMainBean);
                }
                if (!TextUtils.isEmpty(tgScMainBean.getUserName()) && tgScMainBean.getUserName().contains(obj)) {
                    arrayList.add(tgScMainBean);
                }
            }
            if (MaterialVipTgUserFragment.this.j != null) {
                MaterialVipTgUserFragment.this.j.setHint("未搜索到购买的该类型素材");
            }
            MaterialVipTgUserFragment.this.h.setList(arrayList);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialVipTgUserFragment.this.k = true;
            MaterialVipTgUserFragment.this.z(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialVipTgUserFragment.this.k = true;
            MaterialVipTgUserFragment.this.z(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialVipTgUserFragment.this.k = true;
            MaterialVipTgUserFragment.this.z(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialVipTgUserFragment.this.k = true;
            ArrayList arrayList = new ArrayList();
            for (TgScMainBean tgScMainBean : baseObjectResponse.getData()) {
                if (tgScMainBean.isSvga()) {
                    if (MaterialVipTgUserFragment.this.g == 5) {
                        arrayList.add(tgScMainBean);
                    }
                } else if (MaterialVipTgUserFragment.this.g == 3) {
                    if (glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                        arrayList.add(tgScMainBean);
                    }
                } else if (MaterialVipTgUserFragment.this.g == 4 && !glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                    arrayList.add(tgScMainBean);
                }
            }
            MaterialVipTgUserFragment.this.z(arrayList);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MaterialVipTgUserFragment y(int i, String str) {
        MaterialVipTgUserFragment materialVipTgUserFragment = new MaterialVipTgUserFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        bundle.putString("userId", str);
        materialVipTgUserFragment.setArguments(bundle);
        return materialVipTgUserFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg_user;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        int i = this.g;
        if (i == 0) {
            this.editSearchSc.setHint("请输入素材名称搜索");
            return;
        }
        if (i == 1) {
            this.editSearchSc.setHint("请输入场景组名称搜索");
            return;
        }
        if (i == 2) {
            this.editSearchSc.setHint("请输入场景名称搜索");
        } else if (i == 3 || i == 4 || i == 5) {
            this.editSearchSc.setHint("请输入挂件名称搜索");
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvSc.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScMainAdapter tgScMainAdapter = new TgScMainAdapter(new ArrayList());
        this.h = tgScMainAdapter;
        tgScMainAdapter.b(this.g);
        this.rvSc.setAdapter(this.h);
        this.h.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.iv_preview});
        this.h.setOnItemChildClickListener(new a());
        this.editSearchSc.addTextChangedListener(new b());
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
        this.l = bundle.getString("userId");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.k) {
            return;
        }
        x();
    }

    public final void w() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            this.j = noDataView;
            noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
            this.j.setHint("暂无该类型投稿");
            this.j.setMarginTop(220);
            this.h.setEmptyView(this.j);
        }
    }

    public final void x() {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setUserId(this.l);
        int i = this.g;
        if (i == 0) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).I1(tgScRequest).f(b()), new c());
            return;
        }
        if (i == 1) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).r0(tgScRequest).f(b()), new d());
            return;
        }
        if (i == 2) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).z2(tgScRequest).f(b()), new e());
        } else if (i == 3 || i == 4 || i == 5) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).A1(tgScRequest).f(b()), new f());
        }
    }

    public final void z(List<TgScMainBean> list) {
        this.h.setList(list);
        this.i.clear();
        this.i.addAll(list);
        w();
    }
}
