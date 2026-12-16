package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ZbReservationAdapter;
import com.luxin.yichuang.bean.ZbReservationBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import f.w.a.f.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationActivity extends BaseActivity {
    public ZbReservationAdapter g;
    public boolean h;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements f.i.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ZbReservationActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131363381) {
                return;
            }
            ?? r1 = ZbReservationActivity.this;
            r1.l();
            ZbReservationDetailsActivity.X(r1, (ZbReservationBean) ZbReservationActivity.this.g.getItem(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<ZbReservationBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<ZbReservationBean>> baseObjectResponse) {
            ArrayList arrayList = new ArrayList();
            for (ZbReservationBean zbReservationBean : baseObjectResponse.getData()) {
                if (zbReservationBean != null) {
                    arrayList.add(zbReservationBean);
                }
            }
            ZbReservationActivity.this.g.setList(arrayList);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G() {
        if (this.g.getEmptyLayout() == null) {
            l();
            NoDataView noDataView = new NoDataView(this);
            noDataView.setHint("暂无培训预约~");
            noDataView.setHintColor(2131099969);
            noDataView.setIvNoDataImg(R.drawable.img_no_yy);
            noDataView.setMarginTop(150);
            this.g.setEmptyView(noDataView);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_zb_reservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ZbReservationAdapter zbReservationAdapter = new ZbReservationAdapter(new ArrayList());
        this.g = zbReservationAdapter;
        zbReservationAdapter.addChildClickViewIds(new int[]{R.id.ll_root_view});
        this.g.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.g);
        G();
        if (this.h) {
            f.w.a.m.a.b("aaae", "当前用户需要显示直播预约");
            f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).K().f(k()), new b());
        } else {
            f.w.a.m.a.b("aaae", "当前用户不需要显示直播预约");
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("培训预约", 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        A();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.h = intent.getBooleanExtra("isShowZbYy", false);
    }
}
