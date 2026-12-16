package com.google.android.material.b;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ExpandableWidgetHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    private final View a;
    private boolean b;
    private int c;

    public boolean a() {
        return this.b;
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.b);
        bundle.putInt("expandedComponentIdHint", this.c);
        return bundle;
    }

    public void a(Bundle bundle) {
        this.b = bundle.getBoolean("expanded", false);
        this.c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.b) {
            d();
        }
    }

    public void a(int i) {
        this.c = i;
    }

    public int c() {
        return this.c;
    }

    private void d() {
        ViewParent parent = this.a.getParent();
        if (ZeusTransformUtils.instanceOf(parent, CoordinatorLayout.class)) {
            ((CoordinatorLayout) ZeusTransformUtils.preCheckCast(parent, CoordinatorLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dispatchDependentViewsChanged(this.a);
        }
    }
}
