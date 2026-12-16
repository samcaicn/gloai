package com.luxin.yichuang.view;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideGestureHelpView_ViewBinding implements Unbinder {
    public GuideGestureHelpView a;

    @UiThread
    public GuideGestureHelpView_ViewBinding(GuideGestureHelpView guideGestureHelpView, View view) {
        this.a = guideGestureHelpView;
        guideGestureHelpView.llLeft = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_left, "field 'llLeft'", LinearLayout.class);
        guideGestureHelpView.llRight = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_right, "field 'llRight'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        GuideGestureHelpView guideGestureHelpView = this.a;
        if (guideGestureHelpView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guideGestureHelpView.llLeft = null;
        guideGestureHelpView.llRight = null;
    }
}
