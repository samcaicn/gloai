package com.luxin.yichuang.view.controller;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerYunJinView2_ViewBinding implements Unbinder {
    public ControllerYunJinView2 a;

    @UiThread
    public ControllerYunJinView2_ViewBinding(ControllerYunJinView2 controllerYunJinView2, View view) {
        this.a = controllerYunJinView2;
        controllerYunJinView2.rvYunJin = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_yun_jin, "field 'rvYunJin'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ControllerYunJinView2 controllerYunJinView2 = this.a;
        if (controllerYunJinView2 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerYunJinView2.rvYunJin = null;
    }
}
