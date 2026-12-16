package com.bytedance.android.live.browser.di;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.prefetch.LocalPrefetchConfig;
import com.bytedance.android.live.browser.jsbridge.prefetch.OnlinePrefetchConfig;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: JsBridgeModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/di/JsBridgeModule;", "", "()V", "provideJsBridgeInternalService", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "provideJsBridgeService", "Lcom/bytedance/android/live/browser/IJsBridgeService;", NotificationCompat.CATEGORY_SERVICE, "provideLocalPrefetchConfig", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchConfigProvider;", "providePrefetchConfig", "provideStateObserver", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "provideStateObservingService", "Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "provideStateObservingServiceInterface", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService;", "stateObservingService", "provideWebPrefetchProcessor", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.live.browser.di.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeModule {
    @Provides
    @Singleton
    public final IPrefetchProcessor a() {
        return (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(new LivePrefetchProcessor(), IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    public final IStateObservingService a(StateObservingService stateObservingService) {
        l.d(stateObservingService, "stateObservingService");
        return (IStateObservingService) ZeusTransformUtils.preCheckCast(stateObservingService, IStateObservingService.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    public final StateObservingService b() {
        return new StateObservingService();
    }

    @Provides
    public final IStateObservingService.c c() {
        return (IStateObservingService.c) ZeusTransformUtils.preCheckCast(new StateObserver(), IStateObservingService.c.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    public final IJsBridgeService a(JsBridgeService jsBridgeService) {
        l.d(jsBridgeService, NotificationCompat.CATEGORY_SERVICE);
        return (IJsBridgeService) ZeusTransformUtils.preCheckCast(jsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    public final JsBridgeService d() {
        return new JsBridgeService();
    }

    @Provides
    @Singleton
    @IntoSet
    public final IPrefetchConfigProvider e() {
        return (IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(new OnlinePrefetchConfig(), IPrefetchConfigProvider.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    @IntoSet
    public final IPrefetchConfigProvider f() {
        return (IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(new LocalPrefetchConfig(), IPrefetchConfigProvider.class, "com.byted.broadcast.lite");
    }
}
