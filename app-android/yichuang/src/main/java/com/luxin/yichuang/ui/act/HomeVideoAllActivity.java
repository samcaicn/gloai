package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HomeHelpVideoAdapter;
import com.luxin.yichuang.adapter.HomeHelpVideoAdapter2;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoAllActivity extends BaseActivity {
    public String g;
    public HomeHelpVideoAdapter h;
    public HomeHelpVideoAdapter2 i;
    public boolean j;
    public boolean k;

    @BindView(R.id.rv_video)
    public RecyclerView rvVideo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.luxin.yichuang.ui.act.HomeVideoAllActivity, android.content.Context, com.six.common.base.BaseActivity] */
        /* JADX WARN: Type inference failed for: r0v4, types: [com.luxin.yichuang.ui.act.HomeVideoAllActivity, android.content.Context, com.six.common.base.BaseActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            HomeVideoBean homeVideoBean = (HomeVideoBean) HomeVideoAllActivity.this.i.getItem(i);
            String title = homeVideoBean.getTitle();
            String video = homeVideoBean.getVideo();
            if (TextUtils.isEmpty(homeVideoBean.getTxt()) || glide.r_.a.n.d.t) {
                var r0 = HomeVideoAllActivity.this;
                r0.l();
                HomeVideoPlayActivity.j0(r0, title, video, homeVideoBean.getId());
            } else {
                var r02 = HomeVideoAllActivity.this;
                r02.l();
                HomeVideoPlayActivity2.R0(r02, title, video, homeVideoBean.getId(), homeVideoBean.getTxt());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.luxin.yichuang.ui.act.HomeVideoAllActivity, android.content.Context, com.six.common.base.BaseActivity] */
        /* JADX WARN: Type inference failed for: r0v4, types: [com.luxin.yichuang.ui.act.HomeVideoAllActivity, android.content.Context, com.six.common.base.BaseActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            HomeVideoBean homeVideoBean = (HomeVideoBean) HomeVideoAllActivity.this.h.getItem(i);
            String title = homeVideoBean.getTitle();
            String video = homeVideoBean.getVideo();
            if (TextUtils.isEmpty(homeVideoBean.getTxt()) || glide.r_.a.n.d.t) {
                var r0 = HomeVideoAllActivity.this;
                r0.l();
                HomeVideoPlayActivity.j0(r0, title, video, homeVideoBean.getId());
            } else {
                var r02 = HomeVideoAllActivity.this;
                r02.l();
                HomeVideoPlayActivity2.R0(r02, title, video, homeVideoBean.getId(), homeVideoBean.getTxt());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<HomeVideoBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<HomeVideoBean>> baseObjectResponse) {
            HomeVideoAllActivity.this.j = true;
            if (HomeVideoAllActivity.this.k) {
                HomeVideoAllActivity.this.i.setList(baseObjectResponse.getData());
            } else {
                HomeVideoAllActivity.this.h.setList(baseObjectResponse.getData());
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void K(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) HomeVideoAllActivity.class);
        intent.putExtra("title", str);
        context.startActivity(intent);
    }

    public static void L(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) HomeVideoAllActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("isSp", true);
        context.startActivity(intent);
    }

    public final void J() {
        if (glide.w_.a.b.b.n()) {
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H1().f(k()), new c());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_home_video_all;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        if (this.j) {
            return;
        }
        J();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle(this.g);
        this.e.f(8);
        RecyclerView recyclerView = this.rvVideo;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        if (this.k) {
            HomeHelpVideoAdapter2 homeHelpVideoAdapter2 = new HomeHelpVideoAdapter2(new ArrayList());
            this.i = homeHelpVideoAdapter2;
            homeHelpVideoAdapter2.setOnItemClickListener(new a());
            this.rvVideo.setAdapter(this.i);
            return;
        }
        HomeHelpVideoAdapter homeHelpVideoAdapter = new HomeHelpVideoAdapter(R.layout.item_home_help_video2, new ArrayList());
        this.h = homeHelpVideoAdapter;
        homeHelpVideoAdapter.setOnItemClickListener(new b());
        this.rvVideo.setAdapter(this.h);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("title");
        this.k = intent.getBooleanExtra("isSp", false);
    }
}
