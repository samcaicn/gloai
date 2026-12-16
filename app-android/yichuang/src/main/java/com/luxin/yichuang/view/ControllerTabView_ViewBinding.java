package com.luxin.yichuang.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTabView_ViewBinding implements Unbinder {
    public ControllerTabView a;

    @UiThread
    public ControllerTabView_ViewBinding(ControllerTabView controllerTabView, View view) {
        this.a = controllerTabView;
        controllerTabView.ivIcon = (ImageView) Utils.findRequiredViewAsType(view, 2131362537, "field 'ivIcon'", ImageView.class);
        controllerTabView.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        controllerTabView.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        ControllerTabView controllerTabView = this.a;
        if (controllerTabView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerTabView.ivIcon = null;
        controllerTabView.tvTitle = null;
        controllerTabView.llRootView = null;
    }
}
