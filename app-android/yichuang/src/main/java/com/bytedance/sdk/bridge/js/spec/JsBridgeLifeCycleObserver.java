package com.bytedance.sdk.bridge.js.spec;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.sdk.bridge.AbsBridgeLifeCycleModule;
import com.bytedance.sdk.bridge.js.JsBridgeRegistry;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: JsBridgeLifeCycleObserver.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0007J\r\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0002\b\nJ\b\u0010\u000b\u001a\u00020\bH\u0007J\b\u0010\f\u001a\u00020\bH\u0007J\b\u0010\r\u001a\u00020\bH\u0007J\b\u0010\u000e\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/sdk/bridge/js/spec/JsBridgeLifeCycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "module", "", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Ljava/lang/Object;Landroid/arch/lifecycle/Lifecycle;)V", "onAny", "", "onDestory", "onDestory$js_bridge_release", LynxVideoManagerLite.EVENT_ON_PAUSE, "onResume", "onStart", "onStop", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsBridgeLifeCycleObserver implements LifecycleObserver {
    private final Object a;
    private final Lifecycle b;

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        JsBridgeRegistry.a.c(this.a, this.b);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
        JsBridgeRegistry.a.b(this.a, this.b);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestory$js_bridge_release() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
        }
        JsBridgeRegistry.a.a(this.a, this.b);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public final void onAny() {
        if (ZeusTransformUtils.instanceOf(this.a, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(this.a, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
        }
    }
}
