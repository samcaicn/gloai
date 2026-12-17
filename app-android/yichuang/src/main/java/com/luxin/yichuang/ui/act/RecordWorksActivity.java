package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.ui.fragment.RecordWorksFragment;
import com.luxin.yichuang.view.INAToRightViewPager;
import com.six.common.base.BaseActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksActivity extends BaseActivity {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public final String[] g = {"全部", "视频", "图片"};
    public final List<Fragment> h = new ArrayList();

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.view_pager)
    public INAToRightViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordWorksActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (RecordWorksActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                tab.getPosition();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = RecordWorksActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordWorksActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = RecordWorksActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            Iterator it = RecordWorksActivity.this.h.iterator();
            while (it.hasNext()) {
                ((RecordWorksFragment) ((Fragment) it.next())).B(obj);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextView.OnEditorActionListener {
        public c(RecordWorksActivity recordWorksActivity) {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return i == 3;
        }
    }

    public static void G(Context context) {
        context.startActivity(new Intent(context, (Class<?>) RecordWorksActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_record_works;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("我的作品");
        this.e.f(0);
        this.e.setIvBg(2131099969);
        this.e.a();
        this.viewPager.setNoScroll(false);
        for (int i = 0; i < this.g.length; i++) {
            this.h.add(RecordWorksFragment.z(i));
        }
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), this.h, this.g));
        this.viewPager.setOffscreenPageLimit(this.h.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.addOnTabSelectedListener(new a());
        TabLayout.Tab tabAt = this.tabLayout.getTabAt(0);
        if (tabAt.getCustomView() == null) {
            tabAt.setCustomView(R.layout.tab_text_layout);
        }
        TextView textView = (TextView) tabAt.getCustomView().findViewById(android.R.id.text1);
        l();
        textView.setTextAppearance(this, R.style.TabSel2);
        this.editSearch.addTextChangedListener(new b());
        this.editSearch.setOnEditorActionListener(new c(this));
    }
}
