package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddThemeBgActivity_ViewBinding implements Unbinder {
    public AddThemeBgActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ AddThemeBgActivity a;

        public a(AddThemeBgActivity_ViewBinding addThemeBgActivity_ViewBinding, AddThemeBgActivity addThemeBgActivity) {
            this.a = addThemeBgActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public AddThemeBgActivity_ViewBinding(AddThemeBgActivity addThemeBgActivity, View view) {
        this.a = addThemeBgActivity;
        addThemeBgActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        addThemeBgActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        addThemeBgActivity.tvSelNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_num, "field 'tvSelNum'", TextView.class);
        addThemeBgActivity.ivNoSelBg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_no_sel_bg, "field 'ivNoSelBg'", ImageView.class);
        addThemeBgActivity.tvNoSelBg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_sel_bg, "field 'tvNoSelBg'", TextView.class);
        addThemeBgActivity.rvSelBg = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sel_bg, "field 'rvSelBg'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_complete, "field 'llComplete' and method 'onClick'");
        addThemeBgActivity.llComplete = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_complete, "field 'llComplete'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, addThemeBgActivity));
    }

    @CallSuper
    public void unbind() {
        AddThemeBgActivity addThemeBgActivity = this.a;
        if (addThemeBgActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addThemeBgActivity.tabLayout = null;
        addThemeBgActivity.viewPager = null;
        addThemeBgActivity.tvSelNum = null;
        addThemeBgActivity.ivNoSelBg = null;
        addThemeBgActivity.tvNoSelBg = null;
        addThemeBgActivity.rvSelBg = null;
        addThemeBgActivity.llComplete = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
