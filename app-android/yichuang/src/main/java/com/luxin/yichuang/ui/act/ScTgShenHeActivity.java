package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.ui.fragment.MaterialTgShenHeSonFragment;
import com.six.common.base.BaseActivity;
import glide.w_.a.m.c;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgShenHeActivity extends BaseActivity {

    @BindView(R.id.tab_tg_cj)
    public TextView tabTgCj;

    @BindView(R.id.tab_tg_cjz)
    public TextView tabTgCjz;

    @BindView(R.id.tab_tg_gj)
    public TextView tabTgGj;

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
            ScTgShenHeActivity.this.H();
            if (i == 0) {
                ScTgShenHeActivity scTgShenHeActivity = ScTgShenHeActivity.this;
                scTgShenHeActivity.I(scTgShenHeActivity.tabTgCj);
            } else if (i == 1) {
                ScTgShenHeActivity scTgShenHeActivity2 = ScTgShenHeActivity.this;
                scTgShenHeActivity2.I(scTgShenHeActivity2.tabTgCjz);
            } else {
                if (i != 2) {
                    return;
                }
                ScTgShenHeActivity scTgShenHeActivity3 = ScTgShenHeActivity.this;
                scTgShenHeActivity3.I(scTgShenHeActivity3.tabTgGj);
            }
        }
    }

    public static void J(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ScTgShenHeActivity.class));
    }

    public final void H() {
        this.tabTgCj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgCj.setTextColor(c.p(2131099800));
        this.tabTgCjz.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgCjz.setTextColor(c.p(2131099800));
        this.tabTgGj.setBackgroundResource(R.drawable.shape_cee5fc_r4);
        this.tabTgGj.setTextColor(c.p(2131099800));
    }

    public final void I(TextView textView) {
        textView.setBackgroundResource(R.drawable.shape_319afe_r4);
        textView.setTextColor(c.p(2131099969));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_sh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tab_tg_cj, R.id.tab_tg_cjz, R.id.tab_tg_gj, R.id.tv_help})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364870) {
            l();
            ScTgShenHeOkActivity.K(this);
            return;
        }
        switch (id) {
            case R.id.tab_tg_cj /* 2131364229 */:
                H();
                I(this.tabTgCj);
                this.viewPagerTg.setCurrentItem(0, false);
                return;
            case R.id.tab_tg_cjz /* 2131364230 */:
                H();
                I(this.tabTgCjz);
                this.viewPagerTg.setCurrentItem(1, false);
                return;
            case R.id.tab_tg_gj /* 2131364231 */:
                H();
                I(this.tabTgGj);
                this.viewPagerTg.setCurrentItem(2, false);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099969);
        this.e.f(0);
        this.e.setTitle("审核素材");
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialTgShenHeSonFragment.E(2));
        arrayList.add(MaterialTgShenHeSonFragment.E(1));
        arrayList.add(MaterialTgShenHeSonFragment.E(3));
        this.viewPagerTg.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, new String[0]));
        this.viewPagerTg.setOffscreenPageLimit(arrayList.size());
        this.viewPagerTg.addOnPageChangeListener(new a());
        H();
        I(this.tabTgCj);
    }
}
