package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.jsbridge.JsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetCurrentStateMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.bp;
import com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.state.BaseState;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget;
import dagger.Subcomponent;
import kotlin.Metadata;

/* compiled from: JsBridgeSubComponent.kt */
@Subcomponent
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/di/JsBridgeSubComponent;", "", "inject", "", "manager", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "method", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/BroadcastMethod;", "getCurrentStateMethod", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetCurrentStateMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/TransformWidgetOperationMethod;", "processor", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor;", "state", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState;", "observer", "Lcom/bytedance/android/live/browser/jsbridge/state/NewStateObserver;", "Lcom/bytedance/android/live/browser/jsbridge/state/StateObserver;", "supportWidget", "Lcom/bytedance/android/live/browser/jsbridge/widget/BridgeSupportWidget;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.di.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface JsBridgeSubComponent {
    void a(LivePrefetchProcessor livePrefetchProcessor);

    void a(BaseState<Object> baseState);

    void a(StateObserver stateObserver);

    void a(JsBridgeManager jsBridgeManager);

    void a(GetCurrentStateMethod getCurrentStateMethod);

    void a(bp bpVar);

    void a(com.bytedance.android.live.browser.jsbridge.newmethods.g gVar);

    void a(BridgeSupportWidget bridgeSupportWidget);
}
