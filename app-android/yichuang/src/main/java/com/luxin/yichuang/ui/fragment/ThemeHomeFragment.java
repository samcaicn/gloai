package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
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
import f.w.a.f.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeHomeFragment extends BaseFragment {
    public List<MainNoticeBean> g;
    public NoticeNewAdapter h;
    public boolean i;
    public boolean j;

    @BindView(R.id.rv_notice)
    public RecyclerView rvNotice;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_is_use)
    public TextView tvIsUse;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements f.i.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MainNoticeBean mainNoticeBean = (MainNoticeBean) ThemeHomeFragment.this.h.getItem(i);
            int to_type = mainNoticeBean.getTo_type();
            MainActivity mainActivity = ThemeHomeFragment.this.e() instanceof MainActivity ? (MainActivity) ThemeHomeFragment.this.e() : null;
            if (to_type == 1) {
                if (mainActivity != null) {
                    mainActivity.v1();
                    return;
                }
                return;
            }
            if (to_type == 2) {
                if (mainActivity == null) {
                    VipActivity.W0(ThemeHomeFragment.this.e());
                    return;
                } else if (!f.w.a.b.b.n()) {
                    LoginActivity.i0(ThemeHomeFragment.this.e(), 3);
                    return;
                } else {
                    VipActivity.W0(ThemeHomeFragment.this.e());
                    return;
                }
            }
            if (to_type == 4) {
                if (mainActivity == null) {
                    WebViewActivity.d0(ThemeHomeFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                    return;
                } else if (!f.w.a.b.b.n()) {
                    LoginActivity.i0(ThemeHomeFragment.this.e(), 3);
                    return;
                } else {
                    WebViewActivity.d0(ThemeHomeFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                    return;
                }
            }
            if (to_type == 6) {
                if (mainActivity != null) {
                    mainActivity.B1();
                }
            } else {
                if (to_type != 7) {
                    if (to_type != 8 || TextUtils.isEmpty(mainNoticeBean.getTitle()) || TextUtils.isEmpty(mainNoticeBean.getTo_where())) {
                        return;
                    }
                    WebViewActivity.d0(ThemeHomeFragment.this.e(), mainNoticeBean.getTitle(), mainNoticeBean.getTo_where(), false);
                    return;
                }
                if (TextUtils.isEmpty(mainNoticeBean.getTo_where())) {
                    return;
                }
                ThemeHomeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(mainNoticeBean.getTo_where())));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TabLayout.OnTabSelectedListener {
        public b() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            f.w.a.m.a.b("aaae", "onTabSelected:");
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            ThemeHomeFragment.this.G(textView.getText().toString());
            textView.setTextAppearance(ThemeHomeFragment.this.e(), R.style.TabSel1);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(ThemeHomeFragment.this.e(), R.style.TabSelUn1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            TabLayout.Tab tabAt = ThemeHomeFragment.this.tabLayout.getTabAt(this.a);
            if (tabAt != null) {
                tabAt.select();
                TextView textView = (TextView) tabAt.getCustomView().findViewById(android.R.id.text1);
                ThemeHomeFragment.this.G(textView.getText().toString());
                textView.setTextAppearance(ThemeHomeFragment.this.e(), R.style.TabSel1);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<MainNoticeBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w.a.m.a.c("getBannerData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MainNoticeBean>> baseObjectResponse) {
            ThemeHomeFragment themeHomeFragment = ThemeHomeFragment.this;
            if (themeHomeFragment.rvNotice == null) {
                return;
            }
            themeHomeFragment.i = true;
            ThemeHomeFragment.this.g.clear();
            for (MainNoticeBean mainNoticeBean : baseObjectResponse.getData()) {
                if (mainNoticeBean.getShow() == 1) {
                    ThemeHomeFragment.this.g.add(mainNoticeBean);
                }
            }
            ThemeHomeFragment.this.h.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public final void D() {
        f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).d().f(b()), new d());
    }

    public final void E() {
        if (f.w.a.b.b.m()) {
            this.rvNotice.setVisibility(8);
        }
        this.rvNotice.setLayoutManager(new LinearLayoutManager(e()));
        this.g = new ArrayList();
        NoticeNewAdapter noticeNewAdapter = new NoticeNewAdapter(this.g, 1);
        this.h = noticeNewAdapter;
        noticeNewAdapter.setOnItemClickListener(new a());
        this.rvNotice.setAdapter(this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F() {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            com.luxin.yichuang.ui.fragment.ThemeFragment r2 = com.luxin.yichuang.ui.fragment.ThemeFragment.D(r1)
            r0.add(r2)
            android.widget.TextView r2 = r11.tvIsUse
            r3 = 8
            r2.setVisibility(r3)
            boolean r2 = f.w.a.b.b.s()
            java.lang.String r3 = "免费场景组"
            r4 = 3
            r5 = 4
            java.lang.String r6 = "特惠会员专属"
            java.lang.String r7 = "特供会员专属"
            r8 = 1
            java.lang.String r9 = "特邀会员专属"
            java.lang.String r10 = "SVIP会员专属"
            if (r2 == 0) goto L46
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r8 = "您当前是VIP，可下载以下素材或从相册添加"
            r2.setText(r8)
            java.lang.String[] r2 = new java.lang.String[]{r10, r7, r6, r9}
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r5 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r5, r7)
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r4 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r4, r6)
            r0.add(r5)
            r0.add(r4)
            r4 = 0
        L44:
            r8 = 0
            goto La5
        L46:
            boolean r2 = f.w.a.b.b.q()
            if (r2 == 0) goto L60
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r4 = "您当前是特供会员，可下载以下素材或从相册添加"
            r2.setText(r4)
            java.lang.String[] r2 = new java.lang.String[]{r10, r7, r9}
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r4 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r5, r7)
            r0.add(r4)
        L5e:
            r4 = 1
            goto L44
        L60:
            boolean r2 = f.w.a.b.b.p()
            if (r2 == 0) goto L79
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r5 = "您当前是特惠会员，可下载以下素材或从相册添加"
            r2.setText(r5)
            java.lang.String[] r2 = new java.lang.String[]{r10, r6, r9}
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r4 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r4, r6)
            r0.add(r4)
            goto L5e
        L79:
            boolean r2 = f.w.a.b.b.r()
            if (r2 == 0) goto L8b
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r4 = "您当前是特邀会员，可下载以下素材或从相册添加"
            r2.setText(r4)
            java.lang.String[] r2 = new java.lang.String[]{r10, r9}
            goto L5e
        L8b:
            boolean r2 = f.w.a.b.b.n()
            if (r2 == 0) goto L99
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r4 = "您当前是普通用户，可下载以下素材或从相册添加"
            r2.setText(r4)
            goto La0
        L99:
            android.widget.TextView r2 = r11.tvIsUse
            java.lang.String r4 = "您当前未登录，请先登录账号"
            r2.setText(r4)
        La0:
            java.lang.String[] r2 = new java.lang.String[]{r10, r3}
            r4 = 1
        La5:
            if (r8 != 0) goto Laf
            r5 = 2
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r5 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r5, r9)
            r0.add(r5)
        Laf:
            if (r8 == 0) goto Lb8
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r1 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r1, r3)
            r0.add(r1)
        Lb8:
            com.luxin.yichuang.adapter.TabFragmentAdapter r1 = new com.luxin.yichuang.adapter.TabFragmentAdapter
            androidx.fragment.app.FragmentManager r3 = r11.getChildFragmentManager()
            r1.<init>(r3, r0, r2)
            androidx.viewpager.widget.ViewPager r0 = r11.viewPager
            r0.setAdapter(r1)
            com.google.android.material.tabs.TabLayout r0 = r11.tabLayout
            androidx.viewpager.widget.ViewPager r1 = r11.viewPager
            r0.setupWithViewPager(r1)
            com.google.android.material.tabs.TabLayout r0 = r11.tabLayout
            com.luxin.yichuang.ui.fragment.ThemeHomeFragment$b r1 = new com.luxin.yichuang.ui.fragment.ThemeHomeFragment$b
            r1.<init>()
            r0.addOnTabSelectedListener(r1)
            com.google.android.material.tabs.TabLayout r0 = r11.tabLayout
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.getTabAt(r4)
            if (r0 == 0) goto Lf7
            android.view.View r1 = r0.getCustomView()
            if (r1 != 0) goto Leb
            r1 = 2131559023(0x7f0d026f, float:1.8743378E38)
            r0.setCustomView(r1)
        Leb:
            android.os.Handler r0 = r11.c()
            com.luxin.yichuang.ui.fragment.ThemeHomeFragment$c r1 = new com.luxin.yichuang.ui.fragment.ThemeHomeFragment$c
            r1.<init>(r4)
            r0.post(r1)
        Lf7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.ThemeHomeFragment.F():void");
    }

    public void G(String str) {
        this.tvIsUse.setVisibility(8);
        f.w.a.m.a.b("aaae", "title:" + str);
        if (!TextUtils.equals(str, "SVIP会员专属")) {
            if (TextUtils.equals(str, "特供会员专属")) {
                if (f.w.a.b.b.x()) {
                    this.tvIsUse.setVisibility(0);
                }
            } else if (TextUtils.equals(str, "特惠会员专属")) {
                if (f.w.a.b.b.y()) {
                    this.tvIsUse.setVisibility(0);
                }
            } else if (TextUtils.equals(str, "特邀会员专属")) {
                if (f.w.a.b.b.A()) {
                    this.tvIsUse.setVisibility(0);
                }
            } else if (TextUtils.equals(str, "免费场景组") && f.w.a.b.b.n()) {
                this.tvIsUse.setVisibility(0);
            }
        }
        if (f.w.a.b.b.s()) {
            this.tvIsUse.setVisibility(8);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_them_home;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.j) {
            return;
        }
        E();
        F();
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        f.w.a.m.a.a("onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        f.w.a.m.a.a("onDestroyView");
        this.j = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.i) {
            return;
        }
        D();
    }
}
