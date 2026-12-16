package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantControlFragment_ViewBinding implements Unbinder {
    public PendantControlFragment a;

    @UiThread
    public PendantControlFragment_ViewBinding(PendantControlFragment pendantControlFragment, View view) {
        this.a = pendantControlFragment;
        pendantControlFragment.tvCurrentBgName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_current_bg_name, "field 'tvCurrentBgName'", TextView.class);
        pendantControlFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        PendantControlFragment pendantControlFragment = this.a;
        if (pendantControlFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantControlFragment.tvCurrentBgName = null;
        pendantControlFragment.recyclerView = null;
    }
}
