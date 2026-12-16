package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgHelpActivity_ViewBinding implements Unbinder {
    public ScTgHelpActivity a;

    @UiThread
    public ScTgHelpActivity_ViewBinding(ScTgHelpActivity scTgHelpActivity, View view) {
        this.a = scTgHelpActivity;
        scTgHelpActivity.nestedScrollView = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.nestedScrollView, "field 'nestedScrollView'", NestedScrollView.class);
        scTgHelpActivity.flVideoRoot = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_video_root, "field 'flVideoRoot'", FrameLayout.class);
    }

    @CallSuper
    public void unbind() {
        ScTgHelpActivity scTgHelpActivity = this.a;
        if (scTgHelpActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgHelpActivity.nestedScrollView = null;
        scTgHelpActivity.flVideoRoot = null;
    }
}
