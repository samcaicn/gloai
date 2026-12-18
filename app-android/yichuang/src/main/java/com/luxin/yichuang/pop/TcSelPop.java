package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatTaibenAdapter;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcSelPop extends BasePopupWindow {
    public final FloatTaibenAdapter k;
    public List<LiveTaibenBean> l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;
    public int m;
    public int n;
    public c o;

    @BindView(R.id.rv_tc)
    public RecyclerView rvTc;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            LiveTaibenBean liveTaibenBean = (LiveTaibenBean) TcSelPop.this.k.getItem(i);
            if (view.getId() != 2131365424) {
                return;
            }
            int id = liveTaibenBean.getId();
            if (TcSelPop.this.k.b() == id) {
                glide.w_.a.m.b.f("台词已经是选择状态");
                return;
            }
            TcSelPop.this.n = id;
            TcSelPop.this.k.c(id);
            TcSelPop.this.k.notifyDataSetChanged();
            if (TcSelPop.this.o != null) {
                TcSelPop.this.o.a(liveTaibenBean);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TcSelPop.this.k.getLoadMoreModule().x(true);
            TcSelPop.this.k.getLoadMoreModule().t();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            LiveTaibenListBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                TcSelPop.this.k.setList(data.getList());
            } else {
                TcSelPop.this.k.addData(data.getList());
            }
            if (!data.isHasNextPage()) {
                TcSelPop.this.k.getLoadMoreModule().q();
                return;
            }
            TcSelPop.this.k.getLoadMoreModule().p();
            TcSelPop.this.m = data.getNextPage();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(LiveTaibenBean liveTaibenBean);
    }

    public TcSelPop(Context context) {
        super(context);
        this.l = new ArrayList();
        this.m = 1;
        W(80);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099961));
        this.rvTc.setLayoutManager(new LinearLayoutManager(i()));
        FloatTaibenAdapter floatTaibenAdapter = new FloatTaibenAdapter(this.l);
        this.k = floatTaibenAdapter;
        floatTaibenAdapter.d(true);
        this.rvTc.setAdapter(floatTaibenAdapter);
        floatTaibenAdapter.addChildClickViewIds(new int[]{R.id.tv_switch, R.id.iv_edite, R.id.tv_edite});
        floatTaibenAdapter.setOnItemChildClickListener(new a());
    }

    public void a0() {
        super.a0();
        i0();
    }

    public View b() {
        View e = e(R.layout.pop_tc_sel);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void i0() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        liveTaibenRequest.setPageNum(this.m);
        liveTaibenRequest.setPageSize(200);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new b());
    }

    public void j0(int i) {
        if (i == 0) {
            this.llRootView.getLayoutParams().width = -1;
            this.llRootView.getLayoutParams().height = -1;
            this.llRootView.requestLayout();
        } else if (i == 1) {
            this.llRootView.getLayoutParams().width = glide.w_.a.m.c.y();
            this.llRootView.getLayoutParams().height = glide.w_.a.m.c.y();
            this.llRootView.requestLayout();
        }
    }

    public void k0(c cVar) {
        this.o = cVar;
    }

    public void l0(int i) {
        FloatTaibenAdapter floatTaibenAdapter = this.k;
        if (floatTaibenAdapter == null || floatTaibenAdapter.b() == i) {
            return;
        }
        this.k.c(i);
        this.k.notifyDataSetChanged();
    }

    @OnClick({R.id.tv_close})
    public void onClick(View view) {
        if (view.getId() != 2131364615) {
            return;
        }
        f();
    }
}
