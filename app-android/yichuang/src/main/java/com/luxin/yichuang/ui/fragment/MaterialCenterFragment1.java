package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.view.MyTabView;
import com.six.common.base.BaseFragment;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialCenterFragment1 extends BaseFragment {
    public MaterialTdScFragment g;
    public MaterialVipTgFragment h;

    @BindView(R.id.ll_sc_root)
    public LinearLayout llScRoot;

    @BindView(R.id.tab_gf_sc)
    public MyTabView tabGfSc;

    @BindView(R.id.tab_td_sc)
    public MyTabView tabTdSc;

    @BindView(R.id.tab_vip_tg)
    public MyTabView tabVipTg;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            MaterialCenterFragment1.this.tabGfSc.setSel(false);
            MaterialCenterFragment1.this.tabVipTg.setSel(false);
            MaterialCenterFragment1.this.tabTdSc.setSel(false);
            if (i == 0) {
                MaterialCenterFragment1.this.tabGfSc.setSel(true);
                MaterialCenterFragment1.this.llScRoot.setBackgroundResource(R.drawable.icon_home_bg);
            } else if (i == 1) {
                MaterialCenterFragment1.this.tabVipTg.setSel(true);
                MaterialCenterFragment1.this.llScRoot.setBackgroundResource(R.drawable.icon_home_bg);
            } else {
                if (i != 2) {
                    return;
                }
                MaterialCenterFragment1.this.tabTdSc.setSel(true);
                MaterialCenterFragment1.this.llScRoot.setBackgroundResource(R.color.bg_F8FCFF);
            }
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
            if (MaterialCenterFragment1.this.h != null) {
                MaterialCenterFragment1.this.h.q(this.a);
            }
        }
    }

    public static MaterialCenterFragment1 s() {
        return new MaterialCenterFragment1();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_center1;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        glide.w_.a.m.a.b("aaat", "MaterialCenterFragment_initView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialCenterFragment.s());
        MaterialVipTgFragment s = MaterialVipTgFragment.s();
        this.h = s;
        arrayList.add(s);
        MaterialTdScFragment j0 = MaterialTdScFragment.j0();
        this.g = j0;
        arrayList.add(j0);
        this.viewPager.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, new String[0]));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.viewPager.addOnPageChangeListener(new a());
        this.tabGfSc.setSel(true);
    }

    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        MaterialTdScFragment materialTdScFragment = this.g;
        if (materialTdScFragment != null) {
            materialTdScFragment.onActivityResult(i, i2, intent);
        }
    }

    @OnClick({R.id.tab_gf_sc, R.id.tab_vip_tg, R.id.tab_td_sc})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364209) {
            this.tabGfSc.setSel(true);
            this.tabVipTg.setSel(false);
            this.tabTdSc.setSel(false);
            this.viewPager.setCurrentItem(0, false);
            return;
        }
        if (id == 2131364227) {
            this.tabGfSc.setSel(false);
            this.tabVipTg.setSel(false);
            this.tabTdSc.setSel(true);
            this.viewPager.setCurrentItem(2, false);
            return;
        }
        if (id != 2131364236) {
            return;
        }
        this.tabGfSc.setSel(false);
        this.tabVipTg.setSel(true);
        this.tabTdSc.setSel(false);
        this.viewPager.setCurrentItem(1, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    public void p() {
        MyTabView myTabView = this.tabTdSc;
        if (myTabView != null) {
            myTabView.performClick();
        }
    }

    public void q() {
        MyTabView myTabView = this.tabVipTg;
        if (myTabView != null) {
            myTabView.performClick();
        }
    }

    public void r(int i) {
        MyTabView myTabView = this.tabVipTg;
        if (myTabView != null) {
            myTabView.performClick();
        }
        c().postDelayed(new b(i), 100L);
    }
}
