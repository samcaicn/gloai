package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.six.common.base.BaseFragment;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgYetBuyFragment extends BaseFragment {

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_line_margin)
    public View viewLineMargin;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            tab.getPosition();
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (MaterialVipTgYetBuyFragment.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + tab.getPosition());
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(MaterialVipTgYetBuyFragment.this.e(), R.style.TabSel2);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(MaterialVipTgYetBuyFragment.this.e(), R.style.TabSelUn2);
        }
    }

    public static MaterialVipTgYetBuyFragment q() {
        return new MaterialVipTgYetBuyFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg_yet_buy;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialVipTgYetBuySonFragment.N(0));
        arrayList.add(MaterialVipTgYetBuySonFragment.N(1));
        arrayList.add(MaterialVipTgYetBuySonFragment.N(2));
        arrayList.add(MaterialVipTgYetBuySonFragment.N(3));
        this.viewPager.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, new String[]{"全部", "场景组", "场景", "挂件"}));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.addOnTabSelectedListener(new a());
        TabLayout.Tab tabAt = this.tabLayout.getTabAt(0);
        if (tabAt.getCustomView() == null) {
            tabAt.setCustomView(R.layout.tab_text_layout);
        }
        ((TextView) tabAt.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(e(), R.style.TabSel2);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }
}
