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
public class PendantDownLoadSonFragment_ViewBinding implements Unbinder {
    public PendantDownLoadSonFragment a;

    @UiThread
    public PendantDownLoadSonFragment_ViewBinding(PendantDownLoadSonFragment pendantDownLoadSonFragment, View view) {
        this.a = pendantDownLoadSonFragment;
        pendantDownLoadSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        pendantDownLoadSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        pendantDownLoadSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        PendantDownLoadSonFragment pendantDownLoadSonFragment = this.a;
        if (pendantDownLoadSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantDownLoadSonFragment.ivLoading = null;
        pendantDownLoadSonFragment.smartRefreshLayout = null;
        pendantDownLoadSonFragment.recyclerView = null;
    }
}
