package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgMeTgActivity_ViewBinding implements Unbinder {
    public ScTgMeTgActivity a;

    @UiThread
    public ScTgMeTgActivity_ViewBinding(ScTgMeTgActivity scTgMeTgActivity, View view) {
        this.a = scTgMeTgActivity;
        scTgMeTgActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        scTgMeTgActivity.viewLineMargin = Utils.findRequiredView(view, R.id.view_line_margin, "field 'viewLineMargin'");
        scTgMeTgActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        ScTgMeTgActivity scTgMeTgActivity = this.a;
        if (scTgMeTgActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgMeTgActivity.tabLayout = null;
        scTgMeTgActivity.viewLineMargin = null;
        scTgMeTgActivity.viewPager = null;
    }
}
