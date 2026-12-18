package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.ui.fragment.MaterialTgMeFragment;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.g0;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.c;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgMeTgActivity extends BaseActivity {
    public boolean g = false;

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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgMeTgActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (ScTgMeTgActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + tab.getPosition());
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = ScTgMeTgActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgMeTgActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = ScTgMeTgActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
        }
    }

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ScTgMeTgActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        super.finish();
        if (this.g) {
            g0 g0Var = new g0();
            g0Var.j(true);
            c.c().l(g0Var);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_me_tg;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099969);
        this.e.f(0);
        this.e.setTitle("我的投稿");
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialTgMeFragment.H(1));
        arrayList.add(MaterialTgMeFragment.H(2));
        arrayList.add(MaterialTgMeFragment.H(3));
        arrayList.add(MaterialTgMeFragment.H(4));
        arrayList.add(MaterialTgMeFragment.H(5));
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, new String[]{"场景组", "场景", "视频挂件", "图片挂件", "SVGA特效"}));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.addOnTabSelectedListener(new a());
        TabLayout.Tab tabAt = this.tabLayout.getTabAt(0);
        if (tabAt.getCustomView() == null) {
            tabAt.setCustomView(R.layout.tab_text_layout);
        }
        TextView textView = (TextView) tabAt.getCustomView().findViewById(android.R.id.text1);
        l();
        textView.setTextAppearance(this, R.style.TabSel2);
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshTgEvent(g0 g0Var) {
        this.g = true;
    }
}
