package com.luxin.yichuang.view.controller;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerFenShenView_ViewBinding implements Unbinder {
    public ControllerFenShenView a;

    @UiThread
    public ControllerFenShenView_ViewBinding(ControllerFenShenView controllerFenShenView, View view) {
        this.a = controllerFenShenView;
        controllerFenShenView.rvFenShen = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_fen_shen, "field 'rvFenShen'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ControllerFenShenView controllerFenShenView = this.a;
        if (controllerFenShenView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerFenShenView.rvFenShen = null;
    }
}
