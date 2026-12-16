package com.bytedance.android.livesdk.widget.recyclerview;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RecyclerViewAccessibilityDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p extends AccessibilityDelegateCompat {
    final LiveOuterRecyclerView a;
    final AccessibilityDelegateCompat b = new a(this);

    public p(LiveOuterRecyclerView liveOuterRecyclerView) {
        this.a = liveOuterRecyclerView;
    }

    boolean a() {
        return this.a.v();
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (a() || this.a.getLayoutManager() == null) {
            return false;
        }
        return this.a.getLayoutManager().a(i, bundle);
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setClassName(LiveOuterRecyclerView.class.getName());
        if (a() || this.a.getLayoutManager() == null) {
            return;
        }
        this.a.getLayoutManager().a(accessibilityNodeInfoCompat);
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(LiveOuterRecyclerView.class.getName());
        if (!ZeusTransformUtils.instanceOf(view, LiveOuterRecyclerView.class) || a()) {
            return;
        }
        LiveOuterRecyclerView liveOuterRecyclerView = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(view, LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveOuterRecyclerView.getLayoutManager() != null) {
            liveOuterRecyclerView.getLayoutManager().a(accessibilityEvent);
        }
    }

    public AccessibilityDelegateCompat b() {
        return this.b;
    }

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends AccessibilityDelegateCompat {
        final p a;

        public a(p pVar) {
            this.a = pVar;
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (this.a.a() || this.a.a.getLayoutManager() == null) {
                return;
            }
            this.a.a.getLayoutManager().a(view, accessibilityNodeInfoCompat);
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (this.a.a() || this.a.a.getLayoutManager() == null) {
                return false;
            }
            return this.a.a.getLayoutManager().a(view, i, bundle);
        }
    }
}
