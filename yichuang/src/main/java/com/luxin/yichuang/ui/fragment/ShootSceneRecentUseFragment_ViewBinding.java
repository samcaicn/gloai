package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneRecentUseFragment_ViewBinding implements Unbinder {
    public ShootSceneRecentUseFragment a;

    @UiThread
    public ShootSceneRecentUseFragment_ViewBinding(ShootSceneRecentUseFragment shootSceneRecentUseFragment, View view) {
        this.a = shootSceneRecentUseFragment;
        shootSceneRecentUseFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ShootSceneRecentUseFragment shootSceneRecentUseFragment = this.a;
        if (shootSceneRecentUseFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shootSceneRecentUseFragment.recyclerView = null;
    }
}
