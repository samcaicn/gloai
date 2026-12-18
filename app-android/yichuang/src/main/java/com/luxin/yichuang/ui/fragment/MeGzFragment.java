package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MeGzAdapter;
import com.luxin.yichuang.bean.TgScGzBean;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.ui.act.ScTgUserActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeGzFragment extends BaseFragment {
    public MeGzAdapter g;
    public boolean h;

    @BindView(R.id.rv_me_gz)
    public RecyclerView rvMeGz;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.MeGzFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0111a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ TgScGzBean d;
            public final /* synthetic */ int e;

            public C0111a(TgScGzBean tgScGzBean, int i) {
                this.d = tgScGzBean;
                this.e = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (MeGzFragment.this.rvMeGz == null) {
                    return;
                }
                glide.w_.a.m.b.f("关注成功");
                this.d.setFollow(1);
                MeGzFragment.this.g.notifyItemChanged(this.e);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ TgScGzBean d;
            public final /* synthetic */ int e;

            public b(TgScGzBean tgScGzBean, int i) {
                this.d = tgScGzBean;
                this.e = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (MeGzFragment.this.rvMeGz == null) {
                    return;
                }
                glide.w_.a.m.b.f("关注已取消");
                this.d.setFollow(0);
                MeGzFragment.this.g.notifyItemChanged(this.e);
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TgScGzBean tgScGzBean = (TgScGzBean) MeGzFragment.this.g.getItem(i);
            int id = view.getId();
            if (id == 2131363157) {
                TgScRequest tgScRequest = new TgScRequest();
                tgScRequest.setUserId(tgScGzBean.getId());
                glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).r1(tgScRequest).f(MeGzFragment.this.b()), new C0111a(tgScGzBean, i));
            } else if (id == 2131363873) {
                ScTgUserActivity.H(MeGzFragment.this.e(), tgScGzBean.getId());
                MeGzFragment.this.h = false;
            } else {
                if (id != 2131365075) {
                    return;
                }
                TgScRequest tgScRequest2 = new TgScRequest();
                tgScRequest2.setUserId(tgScGzBean.getId());
                glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x2(tgScRequest2).f(MeGzFragment.this.b()), new b(tgScGzBean, i));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<TgScGzBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScGzBean>> baseObjectResponse) {
            MeGzFragment.this.h = true;
            ArrayList arrayList = new ArrayList();
            for (TgScGzBean tgScGzBean : baseObjectResponse.getData()) {
                tgScGzBean.setFollow(1);
                arrayList.add(tgScGzBean);
            }
            MeGzFragment.this.g.setList(arrayList);
            MeGzFragment.this.s();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MeGzFragment t() {
        return new MeGzFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_me_gz;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvMeGz.setLayoutManager(new LinearLayoutManager(e()));
        MeGzAdapter meGzAdapter = new MeGzAdapter(new ArrayList());
        this.g = meGzAdapter;
        meGzAdapter.addChildClickViewIds(new int[]{R.id.ll_gz, R.id.tv_no_gz, R.id.rl_item});
        this.g.setOnItemChildClickListener(new a());
        this.rvMeGz.setAdapter(this.g);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).A2().f(b()), new b());
    }

    public final void s() {
        if (this.g.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setIvNoDataImg(R.drawable.img_no_gz_user, 80);
            noDataView.setHint("暂无关注的人");
            noDataView.setMarginTop(220);
            this.g.setEmptyView(noDataView);
        }
    }
}
