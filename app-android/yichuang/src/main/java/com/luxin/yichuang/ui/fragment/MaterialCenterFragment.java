package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.six.common.base.BaseFragment;
import glide.w_.a.b.c;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialCenterFragment extends BaseFragment {
    public int g;

    @BindView(R.id.tab_cj)
    public TextView tabCj;

    @BindView(R.id.tab_cjz)
    public TextView tabCjz;

    @BindView(R.id.tab_gj)
    public TextView tabGj;

    @BindView(R.id.view_pager_gf)
    public ViewPager viewPagerGf;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            MaterialCenterFragment.this.r();
            if (i == 0) {
                MaterialCenterFragment.this.g = 1;
                MaterialCenterFragment materialCenterFragment = MaterialCenterFragment.this;
                materialCenterFragment.t(materialCenterFragment.tabCj);
            } else if (i == 1) {
                MaterialCenterFragment.this.g = 0;
                MaterialCenterFragment materialCenterFragment2 = MaterialCenterFragment.this;
                materialCenterFragment2.t(materialCenterFragment2.tabCjz);
            } else {
                if (i != 2) {
                    return;
                }
                MaterialCenterFragment.this.g = 2;
                MaterialCenterFragment materialCenterFragment3 = MaterialCenterFragment.this;
                materialCenterFragment3.t(materialCenterFragment3.tabGj);
            }
        }
    }

    public static MaterialCenterFragment s() {
        return new MaterialCenterFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_center;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        glide.w_.a.m.a.b("aaat", "MaterialCenterFragment_initData");
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        glide.w_.a.m.a.b("aaat", "MaterialCenterFragment_initView");
        ArrayList arrayList = new ArrayList();
        int i = c.i().h(LmZbActivity.class) != null ? 3 : 2;
        arrayList.add(SceneFragment.D(1));
        arrayList.add(ThemeFragment.D(i));
        arrayList.add(PendantNetFragment.v());
        this.viewPagerGf.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, new String[0]));
        this.viewPagerGf.setOffscreenPageLimit(arrayList.size());
        this.viewPagerGf.addOnPageChangeListener(new a());
        r();
        t(this.tabCj);
    }

    @OnClick({R.id.tab_cj, R.id.tab_cjz, R.id.tab_gj})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tab_cj /* 2131364207 */:
                r();
                t(this.tabCj);
                this.viewPagerGf.setCurrentItem(0, false);
                return;
            case R.id.tab_cjz /* 2131364208 */:
                r();
                t(this.tabCjz);
                this.viewPagerGf.setCurrentItem(1, false);
                return;
            case R.id.tab_gf_sc /* 2131364209 */:
            default:
                return;
            case R.id.tab_gj /* 2131364210 */:
                r();
                t(this.tabGj);
                this.viewPagerGf.setCurrentItem(2, false);
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        glide.w_.a.m.a.b("aaat", "MaterialCenterFragment_onResume");
    }

    public final void r() {
        this.tabCj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabCj.setTextColor(glide.w_.a.m.c.p(2131099800));
        this.tabCjz.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabCjz.setTextColor(glide.w_.a.m.c.p(2131099800));
        this.tabGj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabGj.setTextColor(glide.w_.a.m.c.p(2131099800));
    }

    public final void t(TextView textView) {
        textView.setBackgroundResource(R.drawable.shape_319afe_r4);
        textView.setTextColor(glide.w_.a.m.c.p(2131099969));
    }
}
