package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgDownloadFragment_ViewBinding implements Unbinder {
    public AddBgDownloadFragment a;

    @UiThread
    public AddBgDownloadFragment_ViewBinding(AddBgDownloadFragment addBgDownloadFragment, View view) {
        this.a = addBgDownloadFragment;
        addBgDownloadFragment.rvPhotos = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'rvPhotos'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        AddBgDownloadFragment addBgDownloadFragment = this.a;
        if (addBgDownloadFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addBgDownloadFragment.rvPhotos = null;
    }
}
