package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.GuidePageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop_ViewBinding implements Unbinder {
    public GuideShowPop a;

    @UiThread
    public GuideShowPop_ViewBinding(GuideShowPop guideShowPop, View view) {
        this.a = guideShowPop;
        guideShowPop.guidePageView = (GuidePageView) Utils.findRequiredViewAsType(view, R.id.guidePageView, "field 'guidePageView'", GuidePageView.class);
    }

    @CallSuper
    public void unbind() {
        GuideShowPop guideShowPop = this.a;
        if (guideShowPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guideShowPop.guidePageView = null;
    }
}
