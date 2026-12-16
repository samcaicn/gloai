package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsPreviewActivity_ViewBinding implements Unbinder {
    public PromotionalMaterialsPreviewActivity a;

    @UiThread
    public PromotionalMaterialsPreviewActivity_ViewBinding(PromotionalMaterialsPreviewActivity promotionalMaterialsPreviewActivity, View view) {
        this.a = promotionalMaterialsPreviewActivity;
        promotionalMaterialsPreviewActivity.viewPager = (ViewPager2) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager2.class);
        promotionalMaterialsPreviewActivity.tvRight = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_right, "field 'tvRight'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        PromotionalMaterialsPreviewActivity promotionalMaterialsPreviewActivity = this.a;
        if (promotionalMaterialsPreviewActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        promotionalMaterialsPreviewActivity.viewPager = null;
        promotionalMaterialsPreviewActivity.tvRight = null;
    }
}
