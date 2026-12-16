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
public class HbCjActivity_ViewBinding implements Unbinder {
    public HbCjActivity a;

    @UiThread
    public HbCjActivity_ViewBinding(HbCjActivity hbCjActivity, View view) {
        this.a = hbCjActivity;
        hbCjActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        hbCjActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        HbCjActivity hbCjActivity = this.a;
        if (hbCjActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        hbCjActivity.tabLayout = null;
        hbCjActivity.viewPager = null;
    }
}
