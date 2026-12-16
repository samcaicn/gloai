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
public class AddBgSceneSonFragment_ViewBinding implements Unbinder {
    public AddBgSceneSonFragment a;

    @UiThread
    public AddBgSceneSonFragment_ViewBinding(AddBgSceneSonFragment addBgSceneSonFragment, View view) {
        this.a = addBgSceneSonFragment;
        addBgSceneSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        addBgSceneSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        addBgSceneSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
    }

    @CallSuper
    public void unbind() {
        AddBgSceneSonFragment addBgSceneSonFragment = this.a;
        if (addBgSceneSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addBgSceneSonFragment.ivLoading = null;
        addBgSceneSonFragment.recyclerView = null;
        addBgSceneSonFragment.smartRefreshLayout = null;
    }
}
