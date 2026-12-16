package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.six.common.base.BaseFragment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialCenterSonFragment extends BaseFragment {
    public boolean g;
    public String[] h;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            MaterialCenterSonFragment.this.q();
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCenterSonFragment.this.q();
            TabLayout.Tab tabAt = MaterialCenterSonFragment.this.tabLayout.getTabAt(this.a);
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_center_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.g) {
            return;
        }
        p();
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
        this.g = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            r13 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            f.w.a.b.c r1 = f.w.a.b.c.i()
            java.lang.Class<com.luxin.yichuang.ui.act.LmZbActivity> r2 = com.luxin.yichuang.ui.act.LmZbActivity.class
            android.app.Activity r1 = r1.h(r2)
            r2 = 2
            r3 = 3
            if (r1 == 0) goto L15
            r1 = 3
            goto L16
        L15:
            r1 = 2
        L16:
            com.luxin.yichuang.ui.fragment.ThemeFragment r4 = com.luxin.yichuang.ui.fragment.ThemeFragment.D(r1)
            r0.add(r4)
            boolean r4 = f.w.a.b.b.s()
            java.lang.String r5 = "免费场景组"
            r6 = 4
            java.lang.String r7 = "特惠会员专属"
            java.lang.String r8 = "特供会员专属"
            r9 = 0
            java.lang.String r10 = "特邀会员专属"
            java.lang.String r11 = "SVIP会员专属"
            r12 = 1
            if (r4 == 0) goto L4a
            java.lang.String[] r4 = new java.lang.String[]{r11, r8, r7, r10}
            r13.h = r4
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r4 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r6, r8)
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r3 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r3, r7)
            r0.add(r4)
            r0.add(r3)
            r3 = 0
        L48:
            r12 = 0
            goto L87
        L4a:
            boolean r4 = f.w.a.b.b.q()
            if (r4 == 0) goto L5f
            java.lang.String[] r3 = new java.lang.String[]{r11, r8, r10}
            r13.h = r3
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r3 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r6, r8)
            r0.add(r3)
        L5d:
            r3 = 1
            goto L48
        L5f:
            boolean r4 = f.w.a.b.b.p()
            if (r4 == 0) goto L73
            java.lang.String[] r4 = new java.lang.String[]{r11, r7, r10}
            r13.h = r4
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r3 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r3, r7)
            r0.add(r3)
            goto L5d
        L73:
            boolean r3 = f.w.a.b.b.r()
            if (r3 == 0) goto L80
            java.lang.String[] r3 = new java.lang.String[]{r11, r10}
            r13.h = r3
            goto L5d
        L80:
            java.lang.String[] r3 = new java.lang.String[]{r11, r5}
            r13.h = r3
            r3 = 1
        L87:
            if (r12 != 0) goto L90
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r2 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r2, r10)
            r0.add(r2)
        L90:
            if (r12 == 0) goto L99
            com.luxin.yichuang.ui.fragment.ThemeSonFragment r1 = com.luxin.yichuang.ui.fragment.ThemeSonFragment.E(r1, r9, r5)
            r0.add(r1)
        L99:
            com.luxin.yichuang.adapter.TabFragmentAdapter r1 = new com.luxin.yichuang.adapter.TabFragmentAdapter
            androidx.fragment.app.FragmentManager r2 = r13.getChildFragmentManager()
            java.lang.String[] r4 = r13.h
            r1.<init>(r2, r0, r4)
            androidx.viewpager.widget.ViewPager r0 = r13.viewPager
            r0.setAdapter(r1)
            com.google.android.material.tabs.TabLayout r0 = r13.tabLayout
            androidx.viewpager.widget.ViewPager r1 = r13.viewPager
            r0.setupWithViewPager(r1)
        Lb0:
            java.lang.String[] r0 = r13.h
            int r0 = r0.length
            if (r9 >= r0) goto Lc6
            com.google.android.material.tabs.TabLayout r0 = r13.tabLayout
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.getTabAt(r9)
            if (r0 == 0) goto Lc3
            r1 = 2131559019(0x7f0d026b, float:1.874337E38)
            r0.setCustomView(r1)
        Lc3:
            int r9 = r9 + 1
            goto Lb0
        Lc6:
            com.google.android.material.tabs.TabLayout r0 = r13.tabLayout
            com.luxin.yichuang.ui.fragment.MaterialCenterSonFragment$a r1 = new com.luxin.yichuang.ui.fragment.MaterialCenterSonFragment$a
            r1.<init>()
            r0.addOnTabSelectedListener(r1)
            android.os.Handler r0 = r13.c()
            com.luxin.yichuang.ui.fragment.MaterialCenterSonFragment$b r1 = new com.luxin.yichuang.ui.fragment.MaterialCenterSonFragment$b
            r1.<init>(r3)
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.MaterialCenterSonFragment.p():void");
    }

    public final void q() {
        for (int i = 0; i < this.h.length; i++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_main_tab);
                } else {
                    textView.setBackgroundColor(0);
                }
                textView.setText(this.h[i]);
            }
        }
    }
}
