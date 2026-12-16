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
public class ForegroundSonFragment_ViewBinding implements Unbinder {
    public ForegroundSonFragment a;

    @UiThread
    public ForegroundSonFragment_ViewBinding(ForegroundSonFragment foregroundSonFragment, View view) {
        this.a = foregroundSonFragment;
        foregroundSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        foregroundSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        foregroundSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
    }

    @CallSuper
    public void unbind() {
        ForegroundSonFragment foregroundSonFragment = this.a;
        if (foregroundSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        foregroundSonFragment.ivLoading = null;
        foregroundSonFragment.recyclerView = null;
        foregroundSonFragment.smartRefreshLayout = null;
    }
}
