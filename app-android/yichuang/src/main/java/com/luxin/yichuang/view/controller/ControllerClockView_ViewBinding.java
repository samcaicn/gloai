package com.luxin.yichuang.view.controller;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerClockView_ViewBinding implements Unbinder {
    public ControllerClockView a;

    @UiThread
    public ControllerClockView_ViewBinding(ControllerClockView controllerClockView, View view) {
        this.a = controllerClockView;
        controllerClockView.rvClock = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_fen_shen, "field 'rvClock'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ControllerClockView controllerClockView = this.a;
        if (controllerClockView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerClockView.rvClock = null;
    }
}
