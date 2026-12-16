package com.luxin.yichuang.view;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatTaibenView_ViewBinding implements Unbinder {
    public FloatTaibenView a;

    @UiThread
    public FloatTaibenView_ViewBinding(FloatTaibenView floatTaibenView, View view) {
        this.a = floatTaibenView;
        floatTaibenView.mCSwipeRefreshLayout = (CSwipeRefreshLayout) Utils.findRequiredViewAsType(view, R.id.cswipeRefreshLayout, "field 'mCSwipeRefreshLayout'", CSwipeRefreshLayout.class);
        floatTaibenView.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        FloatTaibenView floatTaibenView = this.a;
        if (floatTaibenView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        floatTaibenView.mCSwipeRefreshLayout = null;
        floatTaibenView.recyclerView = null;
    }
}
