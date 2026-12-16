package com.bytedance.android.livesdk.player.utils;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerKotlinExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0&H\u0007\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"(\u0010\u0006\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\"(\u0010\f\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b\"(\u0010\u000f\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b\"(\u0010\u0012\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b\"(\u0010\u0015\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000b\"(\u0010\u0018\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b\"(\u0010\u001b\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000b¨\u0006'"}, d2 = {"uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "value", "", "layoutGravity", "Landroid/view/View;", "getLayoutGravity", "(Landroid/view/View;)I", "setLayoutGravity", "(Landroid/view/View;I)V", "layoutHeight", "getLayoutHeight", "setLayoutHeight", "layoutMarginBottom", "getLayoutMarginBottom", "setLayoutMarginBottom", "layoutMarginLeft", "getLayoutMarginLeft", "setLayoutMarginLeft", "layoutMarginRight", "getLayoutMarginRight", "setLayoutMarginRight", "layoutMarginTop", "getLayoutMarginTop", "setLayoutMarginTop", "layoutWidth", "getLayoutWidth", "setLayoutWidth", "runOnUIThread", "", "delayMs", "", "atFrontOfQueue", "", UGCMonitor.TYPE_POST, "action", "Lkotlin/Function0;", "live-player-impl_saasCnRelease"}, k = 2, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    private static final Handler a = new Handler(Looper.getMainLooper());

    public static final Handler a() {
        return a;
    }

    public static /* synthetic */ void a(long j, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        a(j, z, z2, function02);
    }

    public static final void a(long j, boolean z, boolean z2, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(function02, "action");
        if (j <= 0) {
            if (l.a(Looper.myLooper(), Looper.getMainLooper()) && !z2) {
                function02.invoke();
                return;
            } else if (z) {
                a.postAtTime((Runnable) ZeusTransformUtils.preCheckCast(new d(function02), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 2L);
                return;
            } else {
                a.post((Runnable) ZeusTransformUtils.preCheckCast(new d(function02), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
        }
        a.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new d(function02), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j);
    }

    public static final void a(View view, int i) {
        l.e(view, "$this$layoutWidth");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void b(View view, int i) {
        l.e(view, "$this$layoutHeight");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void c(View view, int i) {
        l.e(view, "$this$layoutGravity");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).gravity = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void d(View view, int i) {
        l.e(view, "$this$layoutMarginTop");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin = i;
            view.setLayoutParams(layoutParams);
        }
    }
}
