package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.INAToRightViewPager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksActivity_ViewBinding implements Unbinder {
    public RecordWorksActivity a;

    @UiThread
    public RecordWorksActivity_ViewBinding(RecordWorksActivity recordWorksActivity, View view) {
        this.a = recordWorksActivity;
        recordWorksActivity.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        recordWorksActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        recordWorksActivity.viewPager = (INAToRightViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", INAToRightViewPager.class);
    }

    @CallSuper
    public void unbind() {
        RecordWorksActivity recordWorksActivity = this.a;
        if (recordWorksActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        recordWorksActivity.editSearch = null;
        recordWorksActivity.tabLayout = null;
        recordWorksActivity.viewPager = null;
    }
}
