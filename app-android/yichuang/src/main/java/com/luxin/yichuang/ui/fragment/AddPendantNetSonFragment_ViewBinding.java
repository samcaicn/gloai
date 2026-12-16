package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantNetSonFragment_ViewBinding implements Unbinder {
    public AddPendantNetSonFragment a;

    @UiThread
    public AddPendantNetSonFragment_ViewBinding(AddPendantNetSonFragment addPendantNetSonFragment, View view) {
        this.a = addPendantNetSonFragment;
        addPendantNetSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        addPendantNetSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        addPendantNetSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        AddPendantNetSonFragment addPendantNetSonFragment = this.a;
        if (addPendantNetSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addPendantNetSonFragment.ivLoading = null;
        addPendantNetSonFragment.smartRefreshLayout = null;
        addPendantNetSonFragment.recyclerView = null;
    }
}
