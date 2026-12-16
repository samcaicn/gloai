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
public class SceneSonFragment_ViewBinding implements Unbinder {
    public SceneSonFragment a;

    @UiThread
    public SceneSonFragment_ViewBinding(SceneSonFragment sceneSonFragment, View view) {
        this.a = sceneSonFragment;
        sceneSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        sceneSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        sceneSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
    }

    @CallSuper
    public void unbind() {
        SceneSonFragment sceneSonFragment = this.a;
        if (sceneSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sceneSonFragment.ivLoading = null;
        sceneSonFragment.recyclerView = null;
        sceneSonFragment.smartRefreshLayout = null;
    }
}
