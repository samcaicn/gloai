package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationActivity_ViewBinding implements Unbinder {
    public ZbReservationActivity a;

    @UiThread
    public ZbReservationActivity_ViewBinding(ZbReservationActivity zbReservationActivity, View view) {
        this.a = zbReservationActivity;
        zbReservationActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ZbReservationActivity zbReservationActivity = this.a;
        if (zbReservationActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        zbReservationActivity.recyclerView = null;
    }
}
