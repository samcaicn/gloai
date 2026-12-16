package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfMyBfActivity_ViewBinding implements Unbinder {
    public ZtBfMyBfActivity a;

    @UiThread
    public ZtBfMyBfActivity_ViewBinding(ZtBfMyBfActivity ztBfMyBfActivity, View view) {
        this.a = ztBfMyBfActivity;
        ztBfMyBfActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ZtBfMyBfActivity ztBfMyBfActivity = this.a;
        if (ztBfMyBfActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ztBfMyBfActivity.recyclerView = null;
    }
}
