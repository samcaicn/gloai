package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.six.common.base.BaseFragment;
import glide.w_.a.m.c;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgFragment extends BaseFragment {

    @BindView(R.id.tab_tg_cj)
    public TextView tabTgCj;

    @BindView(R.id.tab_tg_cjz)
    public TextView tabTgCjz;

    @BindView(R.id.tab_tg_new)
    public TextView tabTgNew;

    @BindView(R.id.tab_tg_sp_gj)
    public TextView tabTgSpGj;

    @BindView(R.id.tab_tg_svga_gj)
    public TextView tabTgSvgaGj;

    @BindView(R.id.tab_tg_tp_gj)
    public TextView tabTgTpGj;

    @BindView(R.id.view_pager_tg)
    public ViewPager viewPagerTg;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            MaterialVipTgFragment.this.r();
            if (i == 0) {
                MaterialVipTgFragment materialVipTgFragment = MaterialVipTgFragment.this;
                materialVipTgFragment.t(materialVipTgFragment.tabTgNew);
                return;
            }
            if (i == 1) {
                MaterialVipTgFragment materialVipTgFragment2 = MaterialVipTgFragment.this;
                materialVipTgFragment2.t(materialVipTgFragment2.tabTgCj);
                return;
            }
            if (i == 2) {
                MaterialVipTgFragment materialVipTgFragment3 = MaterialVipTgFragment.this;
                materialVipTgFragment3.t(materialVipTgFragment3.tabTgCjz);
                return;
            }
            if (i == 3) {
                MaterialVipTgFragment materialVipTgFragment4 = MaterialVipTgFragment.this;
                materialVipTgFragment4.t(materialVipTgFragment4.tabTgSpGj);
            } else if (i == 4) {
                MaterialVipTgFragment materialVipTgFragment5 = MaterialVipTgFragment.this;
                materialVipTgFragment5.t(materialVipTgFragment5.tabTgTpGj);
            } else {
                if (i != 5) {
                    return;
                }
                MaterialVipTgFragment materialVipTgFragment6 = MaterialVipTgFragment.this;
                materialVipTgFragment6.t(materialVipTgFragment6.tabTgSvgaGj);
            }
        }
    }

    public static MaterialVipTgFragment s() {
        return new MaterialVipTgFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        glide.w_.a.m.a.b("aaat", "MaterialCenterFragment_initView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialVipTgSonFragment.O(0));
        arrayList.add(MaterialVipTgSonFragment.O(1));
        arrayList.add(MaterialVipTgSonFragment.O(2));
        arrayList.add(MaterialVipTgSonFragment.O(3));
        arrayList.add(MaterialVipTgSonFragment.O(4));
        arrayList.add(MaterialVipTgSonFragment.O(5));
        this.viewPagerTg.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList, new String[0]));
        this.viewPagerTg.setOffscreenPageLimit(arrayList.size());
        this.viewPagerTg.addOnPageChangeListener(new a());
        r();
        t(this.tabTgNew);
    }

    @OnClick({R.id.tab_tg_new, R.id.tab_tg_cj, R.id.tab_tg_cjz, R.id.tab_tg_sp_gj, R.id.tab_tg_tp_gj, R.id.tab_tg_svga_gj})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tab_tg_cj /* 2131364229 */:
                r();
                t(this.tabTgCj);
                this.viewPagerTg.setCurrentItem(1, false);
                return;
            case R.id.tab_tg_cjz /* 2131364230 */:
                r();
                t(this.tabTgCjz);
                this.viewPagerTg.setCurrentItem(2, false);
                return;
            case R.id.tab_tg_gj /* 2131364231 */:
            default:
                return;
            case R.id.tab_tg_new /* 2131364232 */:
                r();
                t(this.tabTgNew);
                this.viewPagerTg.setCurrentItem(0, false);
                return;
            case R.id.tab_tg_sp_gj /* 2131364233 */:
                r();
                t(this.tabTgTpGj);
                this.viewPagerTg.setCurrentItem(3, false);
                return;
            case R.id.tab_tg_svga_gj /* 2131364234 */:
                r();
                t(this.tabTgSvgaGj);
                this.viewPagerTg.setCurrentItem(5, false);
                return;
            case R.id.tab_tg_tp_gj /* 2131364235 */:
                r();
                t(this.tabTgSpGj);
                this.viewPagerTg.setCurrentItem(4, false);
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    public void q(int i) {
        if (i == 0) {
            this.tabTgNew.performClick();
            return;
        }
        if (i == 1) {
            this.tabTgCj.performClick();
        } else if (i == 2) {
            this.tabTgCjz.performClick();
        } else if (i == 3) {
            this.tabTgSpGj.performClick();
        }
    }

    public final void r() {
        this.tabTgNew.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgNew.setTextColor(c.p(2131099800));
        this.tabTgCj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgCj.setTextColor(c.p(2131099800));
        this.tabTgCjz.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgCjz.setTextColor(c.p(2131099800));
        this.tabTgSpGj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgSpGj.setTextColor(c.p(2131099800));
        this.tabTgTpGj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgTpGj.setTextColor(c.p(2131099800));
        this.tabTgSvgaGj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgSvgaGj.setTextColor(c.p(2131099800));
    }

    public final void t(TextView textView) {
        textView.setBackgroundResource(R.drawable.shape_319afe_r4);
        textView.setTextColor(c.p(2131099969));
    }
}
