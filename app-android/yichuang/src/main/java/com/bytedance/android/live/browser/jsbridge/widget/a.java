package com.bytedance.android.live.browser.jsbridge.widget;

import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.google.gson.Gson;
import dagger.b;

/* compiled from: BridgeSupportWidget_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a implements b<BridgeSupportWidget> {
    public static void a(BridgeSupportWidget bridgeSupportWidget, JsBridgeService jsBridgeService) {
        bridgeSupportWidget.a(jsBridgeService);
    }

    public static void a(BridgeSupportWidget bridgeSupportWidget, StateObservingService stateObservingService) {
        bridgeSupportWidget.a(stateObservingService);
    }

    public static void a(BridgeSupportWidget bridgeSupportWidget, Gson gson) {
        bridgeSupportWidget.a(gson);
    }
}
