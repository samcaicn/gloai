package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.NoticeNewAdapter;
import com.luxin.yichuang.bean.MainNoticeBean;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.VipActivity;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoticeFragment extends BaseFragment {
    public List<MainNoticeBean> g;
    public NoticeNewAdapter h;
    public int i;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MainNoticeBean mainNoticeBean = (MainNoticeBean) NoticeFragment.this.h.getItem(i);
            int to_type = mainNoticeBean.getTo_type();
            MainActivity mainActivity = NoticeFragment.this.e() instanceof MainActivity ? (MainActivity) NoticeFragment.this.e() : null;
            if (to_type == 1) {
                if (mainActivity != null) {
                    mainActivity.v1();
                    return;
                }
                return;
            }
            if (to_type == 2) {
                if (mainActivity == null) {
                    VipActivity.W0(NoticeFragment.this.e());
                    return;
                } else if (glide.w_.a.b.b.n()) {
                    VipActivity.W0(NoticeFragment.this.e());
                    return;
                } else {
                    LoginActivity.i0(NoticeFragment.this.e(), 3);
                    return;
                }
            }
            if (to_type == 4) {
                if (mainActivity == null) {
                    WebViewActivity.d0(NoticeFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                    return;
                } else if (glide.w_.a.b.b.n()) {
                    WebViewActivity.d0(NoticeFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                    return;
                } else {
                    LoginActivity.i0(NoticeFragment.this.e(), 3);
                    return;
                }
            }
            if (to_type == 6) {
                if (mainActivity != null) {
                    mainActivity.B1();
                }
            } else if (to_type == 7) {
                if (TextUtils.isEmpty(mainNoticeBean.getTo_where())) {
                    return;
                }
                NoticeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(mainNoticeBean.getTo_where())));
            } else {
                if (to_type != 8 || TextUtils.isEmpty(mainNoticeBean.getTitle()) || TextUtils.isEmpty(mainNoticeBean.getTo_where())) {
                    return;
                }
                WebViewActivity.d0(NoticeFragment.this.e(), mainNoticeBean.getTitle(), mainNoticeBean.getTo_where(), false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<MainNoticeBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("getBannerData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MainNoticeBean>> baseObjectResponse) {
            NoticeFragment noticeFragment = NoticeFragment.this;
            if (noticeFragment.recyclerView == null) {
                return;
            }
            noticeFragment.g.clear();
            if (NoticeFragment.this.i == 1) {
                for (MainNoticeBean mainNoticeBean : baseObjectResponse.getData()) {
                    if (mainNoticeBean.getShow() == 1) {
                        NoticeFragment.this.g.add(mainNoticeBean);
                    }
                }
            } else {
                NoticeFragment.this.g.addAll(baseObjectResponse.getData());
            }
            NoticeFragment.this.h.notifyDataSetChanged();
            glide.w_.a.m.a.b("aaat", "notifyDataSetChanged:");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static NoticeFragment B(int i) {
        NoticeFragment noticeFragment = new NoticeFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        noticeFragment.setArguments(bundle);
        return noticeFragment;
    }

    public final void A() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).d().f(b()), new b());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.layout_recycler_view;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(e()));
        this.g = new ArrayList();
        NoticeNewAdapter noticeNewAdapter = new NoticeNewAdapter(this.g, this.i);
        this.h = noticeNewAdapter;
        noticeNewAdapter.setOnItemClickListener(new a());
        this.recyclerView.setAdapter(this.h);
        A();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.i = bundle.getInt("type");
    }
}
