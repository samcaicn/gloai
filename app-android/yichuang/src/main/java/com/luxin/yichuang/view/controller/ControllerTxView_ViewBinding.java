package com.luxin.yichuang.view.controller;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTxView_ViewBinding implements Unbinder {
    public ControllerTxView a;

    @UiThread
    public ControllerTxView_ViewBinding(ControllerTxView controllerTxView, View view) {
        this.a = controllerTxView;
        controllerTxView.rvTx = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tx, "field 'rvTx'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ControllerTxView controllerTxView = this.a;
        if (controllerTxView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerTxView.rvTx = null;
    }
}
