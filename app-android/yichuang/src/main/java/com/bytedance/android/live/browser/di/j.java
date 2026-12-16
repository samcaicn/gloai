package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.HybridDebugFragment;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.webview.fragment.WebDialogBuilder;
import com.bytedance.android.live.innertool.di.LiveInnerToolModule;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _HybridComponent.java */
@Component(modules = {com.bytedance.android.live.lynx.di.a.class, LiveInnerToolModule.class, H5Module.class, JsBridgeModule.class, HybridBaseModule.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface j {
    void a(BrowserServiceImpl browserServiceImpl);

    void a(LiveWebViewMonitorInnerHelper liveWebViewMonitorInnerHelper);

    void a(HybridDebugFragment hybridDebugFragment);

    void a(WebDialogBuilder webDialogBuilder);

    com.bytedance.android.live.lynx.di.b b();

    H5SubComponent c();

    JsBridgeSubComponent d();
}
