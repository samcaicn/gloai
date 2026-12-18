package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TaibenAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.luxin.yichuang.pop.LiveTaibenRemovePop;
import com.luxin.yichuang.pop.SelTcTypePop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.ui.act.TaibenEditActivity;
import com.luxin.yichuang.ui.act.TaibenManagerActivity;
import com.luxin.yichuang.ui.act.TaibenTcActivity;
import com.luxin.yichuang.view.CSwipeRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.i_.a.a.a.g.h;
import glide.r_.a.d.p0;
import glide.r_.a.p.p;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenFragment extends BaseFragment implements SwipeRefreshLayout.OnRefreshListener {
    public int g;
    public TaibenAdapter j;
    public int k;
    public LiveTaibenRemovePop l;

    @BindView(R.id.cswipeRefreshLayout)
    public CSwipeRefreshLayout mCSwipeRefreshLayout;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_add_taiben)
    public RelativeLayout rlAddTaiben;
    public int h = 1;
    public List<LiveTaibenBean> i = new ArrayList();
    public LiveTaibenRemovePop.a m = new c();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.TaibenFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0118a implements glide.w_.a.i.b.a {
            public final /* synthetic */ LiveTaibenBean a;

            public C0118a(LiveTaibenBean liveTaibenBean) {
                this.a = liveTaibenBean;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TaibenFragment.this.G(this.a);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TaibenFragment.this.k = i;
            LiveTaibenBean liveTaibenBean = (LiveTaibenBean) baseQuickAdapter.getItem(i);
            switch (view.getId()) {
                case R.id.iv_taiben_unselect /* 2131362771 */:
                    if (((LiveTaibenBean) TaibenFragment.this.i.get(i)).getStatus() == 3) {
                        glide.w_.a.m.b.f("范例台词不能删除！");
                        return;
                    } else {
                        TaibenManagerActivity.k0(TaibenFragment.this.e(), ((LiveTaibenBean) TaibenFragment.this.i.get(i)).getId());
                        return;
                    }
                case R.id.rl_more_set /* 2131363877 */:
                    if (TaibenFragment.this.l == null) {
                        TaibenFragment.this.l = new LiveTaibenRemovePop(TaibenFragment.this.e());
                        TaibenFragment.this.l.e0(TaibenFragment.this.m);
                    }
                    TaibenFragment.this.l.a0();
                    return;
                case R.id.tv_check /* 2131364599 */:
                case R.id.tv_content /* 2131364633 */:
                    TaibenTcActivity.m0(TaibenFragment.this.e(), liveTaibenBean);
                    return;
                case R.id.tv_del_tc /* 2131364685 */:
                    if (liveTaibenBean.getStatus() == 3) {
                        glide.w_.a.m.b.f("范例台词不能删除！");
                        return;
                    }
                    TipPop tipPop = new TipPop(TaibenFragment.this.e());
                    tipPop.l0("是否删除这个提词？");
                    tipPop.i0("删除");
                    tipPop.p0(new C0118a(liveTaibenBean));
                    tipPop.a0();
                    return;
                case R.id.tv_edt_tc /* 2131364768 */:
                    if (liveTaibenBean.getStatus() == 3) {
                        glide.w_.a.m.b.f("范例台词不能编辑！");
                        return;
                    } else {
                        TaibenEditActivity.P(TaibenFragment.this.e(), TaibenFragment.this.g, liveTaibenBean.getType(), liveTaibenBean);
                        return;
                    }
                case R.id.tv_start_tc /* 2131365414 */:
                    SelTcTypePop selTcTypePop = new SelTcTypePop(TaibenFragment.this.e());
                    selTcTypePop.g0(liveTaibenBean);
                    selTcTypePop.a0();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements h {
        public b() {
        }

        public void a() {
            TaibenFragment.this.M();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements LiveTaibenRemovePop.a {
        public c() {
        }

        @Override // com.luxin.yichuang.pop.LiveTaibenRemovePop.a
        public void a() {
            if (((LiveTaibenBean) TaibenFragment.this.i.get(TaibenFragment.this.k)).getStatus() == 3) {
                glide.w_.a.m.b.f("范例台词不能删除！");
            } else {
                TaibenFragment taibenFragment = TaibenFragment.this;
                taibenFragment.G((LiveTaibenBean) taibenFragment.i.get(TaibenFragment.this.k));
            }
        }

        @Override // com.luxin.yichuang.pop.LiveTaibenRemovePop.a
        public void b() {
            if (((LiveTaibenBean) TaibenFragment.this.i.get(TaibenFragment.this.k)).getStatus() == 3) {
                glide.w_.a.m.b.f("范例台词不能编辑！");
            } else {
                TaibenEditActivity.P(TaibenFragment.this.e(), TaibenFragment.this.g, ((LiveTaibenBean) TaibenFragment.this.i.get(TaibenFragment.this.k)).getType(), (LiveTaibenBean) TaibenFragment.this.i.get(TaibenFragment.this.k));
                TaibenFragment.this.k = -1;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ LiveTaibenBean d;

        public d(LiveTaibenBean liveTaibenBean) {
            this.d = liveTaibenBean;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("删除失败！");
            glide.w_.a.m.a.c("onError:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            glide.w_.a.m.a.c("onSuccessHaveData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.c("onSuccessNoData:" + str);
            TaibenFragment.this.j.getData().remove(this.d);
            TaibenFragment.this.j.notifyDataSetChanged();
            TaibenFragment.this.N(-1);
            p.m().r();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TaibenFragment taibenFragment = TaibenFragment.this;
            if (taibenFragment.mCSwipeRefreshLayout == null) {
                return;
            }
            taibenFragment.f();
            glide.w_.a.m.a.c("onError:" + str);
            if (TaibenFragment.this.isAdded()) {
                TaibenFragment.this.mCSwipeRefreshLayout.setRefreshing(false);
                TaibenFragment.this.j.getLoadMoreModule().x(true);
                TaibenFragment.this.j.getLoadMoreModule().t();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            TaibenFragment taibenFragment = TaibenFragment.this;
            if (taibenFragment.mCSwipeRefreshLayout == null) {
                return;
            }
            taibenFragment.f();
            TaibenFragment.this.mCSwipeRefreshLayout.setRefreshing(false);
            if (TaibenFragment.this.isAdded()) {
                if (baseObjectResponse.getData() == null) {
                    glide.w_.a.m.b.f("数据获取失败！");
                    return;
                }
                LiveTaibenListBean data = baseObjectResponse.getData();
                if (data.isIsFirstPage()) {
                    TaibenFragment.this.j.setList(data.getList());
                } else {
                    TaibenFragment.this.j.addData(data.getList());
                }
                if (!data.isHasNextPage()) {
                    TaibenFragment.this.j.getLoadMoreModule().q();
                    return;
                }
                TaibenFragment.this.j.getLoadMoreModule().p();
                TaibenFragment.this.h = data.getNextPage();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TaibenFragment taibenFragment = TaibenFragment.this;
            if (taibenFragment.mCSwipeRefreshLayout == null) {
                return;
            }
            taibenFragment.f();
            glide.w_.a.m.a.c("onError:" + str);
            if (TaibenFragment.this.isAdded()) {
                TaibenFragment.this.mCSwipeRefreshLayout.setRefreshing(false);
                TaibenFragment.this.j.getLoadMoreModule().x(true);
                TaibenFragment.this.j.getLoadMoreModule().t();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            TaibenFragment taibenFragment = TaibenFragment.this;
            if (taibenFragment.mCSwipeRefreshLayout == null) {
                return;
            }
            taibenFragment.f();
            TaibenFragment.this.mCSwipeRefreshLayout.setRefreshing(false);
            if (TaibenFragment.this.isAdded()) {
                if (baseObjectResponse.getData() == null) {
                    glide.w_.a.m.b.f("数据获取失败！");
                    return;
                }
                LiveTaibenListBean data = baseObjectResponse.getData();
                if (data.isIsFirstPage()) {
                    TaibenFragment.this.j.setList(data.getList());
                } else {
                    TaibenFragment.this.j.addData(data.getList());
                }
                if (!data.isHasNextPage()) {
                    TaibenFragment.this.j.getLoadMoreModule().q();
                    return;
                }
                TaibenFragment.this.j.getLoadMoreModule().p();
                TaibenFragment.this.h = data.getNextPage();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.c("onSuccessNoData");
        }
    }

    public static TaibenFragment L(int i) {
        TaibenFragment taibenFragment = new TaibenFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("taibenType", i);
        taibenFragment.setArguments(bundle);
        return taibenFragment;
    }

    public final void G(LiveTaibenBean liveTaibenBean) {
        if (liveTaibenBean == null) {
            return;
        }
        glide.w_.a.m.a.c("id:" + liveTaibenBean.getId());
        if (liveTaibenBean.getId() == i.d("taiben_recently_edit_id", 1)) {
            i.k("taiben_recently_edit_id", 1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Y0(liveTaibenBean.getId()), new d(liveTaibenBean));
    }

    public final void H() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setPageNum(this.h);
        liveTaibenRequest.setPageSize(20);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Y1(liveTaibenRequest), new e());
    }

    public final void I() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        liveTaibenRequest.setPageNum(this.h);
        liveTaibenRequest.setPageSize(20);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new f());
    }

    public final void J() {
        this.j = new TaibenAdapter(this.g, this.i);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(e()));
        this.recyclerView.setAdapter(this.j);
        this.j.addChildClickViewIds(new int[]{R.id.tv_check, R.id.tv_content, R.id.iv_taiben_unselect, R.id.rl_more_set, R.id.tv_edt_tc, R.id.tv_set_tc, R.id.tv_del_tc, R.id.tv_start_tc});
        this.j.setOnItemChildClickListener(new a());
        if (this.j.getEmptyLayout() == null) {
            this.j.setEmptyView(new NoDataView(e()));
        }
        this.mCSwipeRefreshLayout.setOnRefreshListener(this);
    }

    public final void K() {
        this.j.getLoadMoreModule().z(new b());
        this.j.getLoadMoreModule().w(true);
        this.j.getLoadMoreModule().y(false);
    }

    public final void M() {
        if (this.g == 1) {
            I();
        } else {
            H();
        }
    }

    public void N(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D("Z16" + i);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_taiben_library;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        J();
        K();
        this.mCSwipeRefreshLayout.setRefreshing(true);
        M();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.g == 1) {
            this.rlAddTaiben.setVisibility(0);
        } else {
            this.rlAddTaiben.setVisibility(8);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("taibenType");
        glide.w_.a.m.a.c("taibenType:" + this.g);
    }

    @OnClick({R.id.rl_add_taiben})
    public void onClick(View view) {
        if (view.getId() != 2131363842) {
            return;
        }
        if (!glide.w_.a.b.b.s()) {
            boolean z = true;
            if (!glide.w_.a.b.b.o() ? this.i.size() >= 2 : this.i.size() >= 3) {
                z = false;
            }
            if (!z) {
                glide.r_.a.g.e.f(glide.r_.a.g.e.T);
                return;
            }
        }
        TaibenEditActivity.P(e(), this.g, 0, null);
    }

    public void onRefresh() {
        this.h = 1;
        M();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void taibenUpdataSuccess(p0 p0Var) {
        N(-1);
        p.m().r();
        this.h = 1;
        M();
    }
}
