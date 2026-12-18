package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScMainAdapter;
import com.luxin.yichuang.bean.TgScAllBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.luxin.yichuang.ui.act.ScTgUserActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgSonFragment extends BaseFragment {

    @BindView(R.id.edit_search_sc)
    public EditText editSearchSc;
    public int g;
    public TgScMainAdapter h;
    public NoDataView i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public String n;
    public List<TgScMainBean> o;
    public int p;
    public boolean q;
    public boolean r;

    @BindView(R.id.rv_sc)
    public RecyclerView rvSc;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.u_.a.a.b.c.e {
        public c() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.N();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.u_.a.a.b.c.g {
        public d() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            MaterialVipTgSonFragment.this.j = 1;
            MaterialVipTgSonFragment.this.h.removeAllFooterView();
            MaterialVipTgSonFragment.this.smartRefreshLayout.z(true);
            MaterialVipTgSonFragment.this.N();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {
        public e() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(MaterialVipTgSonFragment.this.e(), 3);
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) MaterialVipTgSonFragment.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131363517) {
                ScTgUserActivity.H(MaterialVipTgSonFragment.this.e(), tgScMainBean.getUserId());
            } else {
                if (id != 2131363886) {
                    return;
                }
                ScTgBuyActivity.B0(MaterialVipTgSonFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TextWatcher {
        public f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                MaterialVipTgSonFragment.this.n = "";
                MaterialVipTgSonFragment.this.h.setList(MaterialVipTgSonFragment.this.o);
                MaterialVipTgSonFragment materialVipTgSonFragment = MaterialVipTgSonFragment.this;
                materialVipTgSonFragment.j = materialVipTgSonFragment.p;
                MaterialVipTgSonFragment materialVipTgSonFragment2 = MaterialVipTgSonFragment.this;
                materialVipTgSonFragment2.l = materialVipTgSonFragment2.q;
                MaterialVipTgSonFragment.this.smartRefreshLayout.o();
                MaterialVipTgSonFragment.this.smartRefreshLayout.j();
                if (MaterialVipTgSonFragment.this.l) {
                    MaterialVipTgSonFragment.this.h.removeAllFooterView();
                    MaterialVipTgSonFragment.this.smartRefreshLayout.z(true);
                } else {
                    MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                    MaterialVipTgSonFragment.this.H();
                }
                MaterialVipTgSonFragment.this.r = false;
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements TextView.OnEditorActionListener {
        public g() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            MaterialVipTgSonFragment materialVipTgSonFragment = MaterialVipTgSonFragment.this;
            materialVipTgSonFragment.n = materialVipTgSonFragment.editSearchSc.getText().toString();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                MaterialVipTgSonFragment.this.Q();
                return true;
            }
            glide.w_.a.m.b.f("请输入搜索内容");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<TgScAllBean>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScAllBean> baseObjectResponse) {
            MaterialVipTgSonFragment.this.m = true;
            MaterialVipTgSonFragment.this.smartRefreshLayout.o();
            MaterialVipTgSonFragment.this.smartRefreshLayout.j();
            TgScAllBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                MaterialVipTgSonFragment.this.h.setList(data.getList());
                if (data.getList().size() == 0) {
                    MaterialVipTgSonFragment.this.h.getData().clear();
                    MaterialVipTgSonFragment.this.h.notifyDataSetChanged();
                }
            } else {
                MaterialVipTgSonFragment.this.h.addData(data.getList());
            }
            MaterialVipTgSonFragment.this.l = data.isHasNextPage();
            if (!MaterialVipTgSonFragment.this.l) {
                MaterialVipTgSonFragment.this.smartRefreshLayout.z(false);
                MaterialVipTgSonFragment.this.H();
            } else {
                MaterialVipTgSonFragment.this.j = data.getNextPage();
            }
            MaterialVipTgSonFragment.this.G();
            if (!TextUtils.isEmpty(MaterialVipTgSonFragment.this.n)) {
                if (MaterialVipTgSonFragment.this.i != null) {
                    MaterialVipTgSonFragment.this.i.setHint("暂无搜索到该类型投稿");
                }
            } else if (MaterialVipTgSonFragment.this.i != null) {
                MaterialVipTgSonFragment.this.i.setHint("暂无该类型投稿");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public MaterialVipTgSonFragment() {
        new ArrayList();
        this.j = 1;
        this.k = 24;
        this.l = true;
        this.o = new ArrayList();
        this.p = 1;
        this.q = true;
    }

    public static MaterialVipTgSonFragment O(int i2) {
        MaterialVipTgSonFragment materialVipTgSonFragment = new MaterialVipTgSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i2);
        materialVipTgSonFragment.setArguments(bundle);
        return materialVipTgSonFragment;
    }

    public final void G() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            this.i = noDataView;
            noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
            this.i.setHint("暂无该类型投稿");
            this.i.setMarginTop(220);
            this.h.setEmptyView(this.i);
        }
    }

    public final void H() {
        if (this.h.getData().size() <= 0 || this.h.getItemCount() > this.h.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("投稿素材每日更新，敬请期待更多数据~");
        this.h.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void I() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).k0(tgScRequest).f(b()), new j());
    }

    public final void J() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        tgScRequest.setType(3);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C1(tgScRequest).f(b()), new b());
    }

    public final void K() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        tgScRequest.setType(1);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C1(tgScRequest).f(b()), new k());
    }

    public final void L() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        tgScRequest.setType(2);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C1(tgScRequest).f(b()), new a());
    }

    public final void M() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).v0(tgScRequest).f(b()), new i());
    }

    public final void N() {
        int i2 = this.g;
        if (i2 == 0) {
            P();
            return;
        }
        if (i2 == 1) {
            I();
            return;
        }
        if (i2 == 2) {
            M();
            return;
        }
        if (i2 == 3) {
            K();
        } else if (i2 == 4) {
            L();
        } else {
            if (i2 != 5) {
                return;
            }
            J();
        }
    }

    public final void P() {
        n("正在加载请稍后...");
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setPageNum(this.j);
        tgScRequest.setPageSize(this.k);
        if (!TextUtils.isEmpty(this.n)) {
            tgScRequest.setName(this.n);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p2(tgScRequest).f(b()), new h());
    }

    public final void Q() {
        if (!this.r) {
            this.o.clear();
            this.o.addAll(this.h.getData());
            this.p = this.j;
            this.q = this.l;
            this.r = true;
        }
        this.j = 1;
        this.l = true;
        N();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new c());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new d());
        this.rvSc.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScMainAdapter tgScMainAdapter = new TgScMainAdapter(new ArrayList());
        this.h = tgScMainAdapter;
        tgScMainAdapter.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.ll_user_head_name});
        this.h.setOnItemChildClickListener(new e());
        this.rvSc.setAdapter(this.h);
        this.editSearchSc.addTextChangedListener(new f());
        this.editSearchSc.setOnEditorActionListener(new g());
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
    }

    @OnClick({R.id.tv_search})
    public void onClick(View view) {
        if (view.getId() != 2131365308) {
            return;
        }
        String obj = this.editSearchSc.getText().toString();
        this.n = obj;
        if (TextUtils.isEmpty(obj)) {
            glide.w_.a.m.b.f("请输入搜索内容");
        } else {
            Q();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.m) {
            return;
        }
        N();
    }
}
