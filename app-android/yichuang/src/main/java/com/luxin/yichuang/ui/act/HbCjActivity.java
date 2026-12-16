package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.ui.fragment.HbCjSonFragment;
import com.six.common.base.BaseActivity;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjActivity extends BaseActivity {
    public String[] g;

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
            HbCjActivity.this.G();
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
            HbCjActivity.this.G();
            TabLayout.Tab tabAt = HbCjActivity.this.tabLayout.getTabAt(this.a);
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    public static void H(Context context) {
        context.startActivity(new Intent(context, (Class<?>) HbCjActivity.class));
    }

    public final void G() {
        for (int i = 0; i < this.g.length; i++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_hb_cj_tab_sel);
                    textView.setTextColor(Color.parseColor("#E17526"));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_hb_cj_tab_sel_un);
                    textView.setTextColor(Color.parseColor("#7B7B7B"));
                }
                textView.setText(this.g[i]);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_hb_cj;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.g = new String[]{"全部场景", "金牌会员专属", "SVIP会员专属"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.g.length; i++) {
            arrayList.add(HbCjSonFragment.r());
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, this.g));
        this.tabLayout.setupWithViewPager(this.viewPager);
        for (int i2 = 0; i2 < this.g.length; i2++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.tab_hb_cj);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new a());
        m().post(new b(0));
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("最新爆火场景搭建", 2131099696);
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }
}
