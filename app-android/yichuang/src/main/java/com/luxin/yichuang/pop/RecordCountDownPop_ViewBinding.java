package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordCountDownPop_ViewBinding implements Unbinder {
    public RecordCountDownPop a;

    @UiThread
    public RecordCountDownPop_ViewBinding(RecordCountDownPop recordCountDownPop, View view) {
        this.a = recordCountDownPop;
        recordCountDownPop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        RecordCountDownPop recordCountDownPop = this.a;
        if (recordCountDownPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        recordCountDownPop.recyclerView = null;
    }
}
