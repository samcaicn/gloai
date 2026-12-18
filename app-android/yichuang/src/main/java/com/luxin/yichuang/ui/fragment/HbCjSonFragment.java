package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HbCjListAdapter;
import com.luxin.yichuang.bean.HbCjBean;
import com.luxin.yichuang.ui.act.HbCjDetailsActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjSonFragment extends BaseFragment {
    public HbCjListAdapter g;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131364847) {
                return;
            }
            HbCjDetailsActivity.N(HbCjSonFragment.this.e(), ((HbCjBean) HbCjSonFragment.this.g.getItem(i)).getId(), ((HbCjBean) HbCjSonFragment.this.g.getItem(i)).getTitle());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<HbCjBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HbCjBean>> baseObjectResponse) {
            HbCjSonFragment.this.g.setList(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static HbCjSonFragment r() {
        return new HbCjSonFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_hb_cj_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(e()));
        HbCjListAdapter hbCjListAdapter = new HbCjListAdapter(new ArrayList());
        this.g = hbCjListAdapter;
        hbCjListAdapter.addChildClickViewIds(new int[]{R.id.tv_go_details});
        this.g.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.g);
        q();
        glide.w_.a.m.a.b("aaae", "当前用户需要显示直播预约");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).u1().f(b()), new b());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    public final void q() {
        if (this.g.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setHint("暂无数据~");
            noDataView.setHintColor(2131099969);
            noDataView.setIvNoDataImg(R.drawable.img_no_yy);
            noDataView.setMarginTop(150);
            this.g.setEmptyView(noDataView);
        }
    }
}
