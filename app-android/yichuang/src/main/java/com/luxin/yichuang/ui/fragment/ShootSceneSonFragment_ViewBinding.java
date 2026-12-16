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
public class ShootSceneSonFragment_ViewBinding implements Unbinder {
    public ShootSceneSonFragment a;

    @UiThread
    public ShootSceneSonFragment_ViewBinding(ShootSceneSonFragment shootSceneSonFragment, View view) {
        this.a = shootSceneSonFragment;
        shootSceneSonFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        shootSceneSonFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        shootSceneSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
    }

    @CallSuper
    public void unbind() {
        ShootSceneSonFragment shootSceneSonFragment = this.a;
        if (shootSceneSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shootSceneSonFragment.ivLoading = null;
        shootSceneSonFragment.recyclerView = null;
        shootSceneSonFragment.smartRefreshLayout = null;
    }
}
