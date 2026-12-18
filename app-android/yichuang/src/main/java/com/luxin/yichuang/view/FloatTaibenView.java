package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatTaibenAdapter;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.TaibenEditActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.h;
import glide.r_.a.p.p;
import glide.r_.a.p.r;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatTaibenView extends FrameLayout implements SwipeRefreshLayout.OnRefreshListener {
    public FloatTaibenAdapter a;
    public final List<LiveTaibenBean> b;
    public int c;
    public LiveTaibenBean d;
    public int e;

    @BindView(R.id.cswipeRefreshLayout)
    public CSwipeRefreshLayout mCSwipeRefreshLayout;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.view.FloatTaibenView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0131a implements Runnable {
            public RunnableC0131a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p.m().s();
                r.s().I();
                TaibenEditActivity.P(FloatTaibenView.this.getBaseAct(), 1, FloatTaibenView.this.d.getType(), FloatTaibenView.this.d);
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            FloatTaibenView floatTaibenView = FloatTaibenView.this;
            floatTaibenView.d = (LiveTaibenBean) floatTaibenView.a.getItem(i);
            int id = view.getId();
            if (id == 2131362461 || id == 2131364767) {
                long j = 100;
                if (glide.w_.a.b.c.k(CommonApp.e())) {
                    if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                        MainActivity.C1(FloatTaibenView.this.getBaseAct());
                    }
                    j = 800;
                }
                FloatTaibenView.this.postDelayed(new RunnableC0131a(), j);
                return;
            }
            if (id != 2131365424) {
                return;
            }
            int id2 = FloatTaibenView.this.d.getId();
            if (FloatTaibenView.this.a.b() == id2) {
                r.s().K("台本已经是选择状态");
                return;
            }
            r.s().P();
            if (FloatTaibenView.this.a.b() != ((LiveTaibenBean) FloatTaibenView.this.b.get(i)).getId() && r.s().C()) {
                r.s().v(id2, false);
                p.m().s();
            }
            FloatTaibenView.this.e = id2;
            FloatTaibenView.this.a.c(id2);
            FloatTaibenView.this.a.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements h {
        public b() {
        }

        public void a() {
            FloatTaibenView.this.l();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            FloatTaibenView.this.mCSwipeRefreshLayout.setRefreshing(false);
            FloatTaibenView.this.a.getLoadMoreModule().x(true);
            FloatTaibenView.this.a.getLoadMoreModule().t();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            FloatTaibenView.this.mCSwipeRefreshLayout.setRefreshing(false);
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            LiveTaibenListBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                FloatTaibenView.this.a.setList(data.getList());
            } else {
                FloatTaibenView.this.a.addData(data.getList());
            }
            if (!data.isHasNextPage()) {
                FloatTaibenView.this.a.getLoadMoreModule().q();
                return;
            }
            FloatTaibenView.this.a.getLoadMoreModule().p();
            FloatTaibenView.this.c = data.getNextPage();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public FloatTaibenView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseActivity getBaseAct() {
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        return baseActivity == null ? (BaseActivity) glide.w_.a.b.c.i().h(MainActivity.class) : baseActivity;
    }

    private void getUserScript() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        liveTaibenRequest.setPageNum(this.c);
        liveTaibenRequest.setPageSize(20);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new c());
    }

    public final void h() {
        k();
        j();
        i();
        this.mCSwipeRefreshLayout.setRefreshing(true);
        l();
    }

    public final void i() {
        this.a.getLoadMoreModule().z(new b());
        this.a.getLoadMoreModule().w(true);
        this.a.getLoadMoreModule().y(false);
    }

    public void j() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        FloatTaibenAdapter floatTaibenAdapter = new FloatTaibenAdapter(this.b);
        this.a = floatTaibenAdapter;
        this.recyclerView.setAdapter(floatTaibenAdapter);
        this.a.addChildClickViewIds(new int[]{R.id.tv_switch, R.id.iv_edite, R.id.tv_edite});
        this.a.setOnItemChildClickListener(new a());
        this.mCSwipeRefreshLayout.setOnRefreshListener(this);
    }

    public final void k() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_taiben_view, (ViewGroup) this, true));
    }

    public void l() {
        this.a.getLoadMoreModule().x(false);
        this.a.c(this.e);
        getUserScript();
    }

    public void onRefresh() {
        this.c = 1;
        l();
    }

    public void setSelTcId(int i) {
        this.e = i;
        FloatTaibenAdapter floatTaibenAdapter = this.a;
        if (floatTaibenAdapter == null || floatTaibenAdapter.b() == i) {
            return;
        }
        this.a.c(i);
        this.a.notifyDataSetChanged();
    }

    public FloatTaibenView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatTaibenView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new ArrayList();
        this.c = 1;
        h();
    }
}
