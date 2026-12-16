package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantMyFragment_ViewBinding implements Unbinder {
    public AddPendantMyFragment a;

    @UiThread
    public AddPendantMyFragment_ViewBinding(AddPendantMyFragment addPendantMyFragment, View view) {
        this.a = addPendantMyFragment;
        addPendantMyFragment.rvPendantClassify = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_pendant_classify, "field 'rvPendantClassify'", RecyclerView.class);
        addPendantMyFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        AddPendantMyFragment addPendantMyFragment = this.a;
        if (addPendantMyFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addPendantMyFragment.rvPendantClassify = null;
        addPendantMyFragment.recyclerView = null;
    }
}
