package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjSonFragment_ViewBinding implements Unbinder {
    public HbCjSonFragment a;

    @UiThread
    public HbCjSonFragment_ViewBinding(HbCjSonFragment hbCjSonFragment, View view) {
        this.a = hbCjSonFragment;
        hbCjSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        HbCjSonFragment hbCjSonFragment = this.a;
        if (hbCjSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        hbCjSonFragment.recyclerView = null;
    }
}
