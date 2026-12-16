package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksFragment_ViewBinding implements Unbinder {
    public RecordWorksFragment a;

    @UiThread
    public RecordWorksFragment_ViewBinding(RecordWorksFragment recordWorksFragment, View view) {
        this.a = recordWorksFragment;
        recordWorksFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        RecordWorksFragment recordWorksFragment = this.a;
        if (recordWorksFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        recordWorksFragment.recyclerView = null;
    }
}
