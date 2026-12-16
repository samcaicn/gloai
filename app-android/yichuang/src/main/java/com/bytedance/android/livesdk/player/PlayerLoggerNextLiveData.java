package com.bytedance.android.livesdk.player;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: PlayerLoggerNextLiveData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ:\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072(\b\u0002\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0015H\u0002J\u001e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J&\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J\u001e\u0010\u001c\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001d\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J\u001d\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00018\u00002\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0002\u0010!JA\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00018\u00002\u0006\u0010 \u001a\u00020\u00072\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0014j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002`\u0015¢\u0006\u0002\u0010\"J&\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000b\u001a*\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000 \u000e*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r0\r\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/player/PlayerLoggerNextLiveData;", "T", "", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "logger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "eventName", "", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "wrapperObserverList", "Ljava/util/AbstractMap;", "Landroidx/lifecycle/Observer;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/livesdk/player/LoggerObserver;", AppConstants.API_HOST_LOG_PREFIX, "", "msg", "extras", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "observe", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "notifyWhenObserve", "", "observeForever", "removeObserver", "setValue", "value", "contextInfo", "(Ljava/lang/Object;Ljava/lang/String;)V", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/HashMap;)V", "wrapperLoggerObserver", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.ac, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerLoggerNextLiveData<T> extends com.bytedance.ies.sdk.widgets.e<T> {
    private final AbstractMap<Observer<T>, LoggerObserver<T>> a;
    private final ILivePlayerSpmLogger b;
    private final String c;

    public PlayerLoggerNextLiveData(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(str, "eventName");
        this.b = iLivePlayerSpmLogger2;
        this.c = str;
        this.a = (AbstractMap) ZeusTransformUtils.preCheckCast(((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFixObserverMemLeak() ? new WeakHashMap() : new HashMap(), AbstractMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.sdk.widgets.e
    public void observe(LifecycleOwner owner, Observer<T> observer) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(owner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(lifecycleOwner, "owner");
        kotlin.jvm.internal.l.e(observer2, "observer");
        super.observe(lifecycleOwner, a(this.b, observer2));
    }

    @Override // com.bytedance.ies.sdk.widgets.e
    public void a(LifecycleOwner lifecycleOwner, Observer<T> observer, boolean z) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(lifecycleOwner2, "owner");
        kotlin.jvm.internal.l.e(observer2, "observer");
        super.a(lifecycleOwner2, a(this.b, observer2), z);
    }

    @Override // com.bytedance.ies.sdk.widgets.e
    public void observeForever(Observer<T> observer) {
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(observer2, "observer");
        super.observeForever(a(this.b, observer2));
    }

    @Override // com.bytedance.ies.sdk.widgets.e
    public void a(Observer<T> observer, boolean z) {
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(observer2, "observer");
        super.a(a(this.b, observer2), z);
    }

    @Override // com.bytedance.ies.sdk.widgets.e
    public void removeObserver(Observer<T> observer) {
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(observer2, "observer");
        if (this.b == null || !((PlayerSpmLoggerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class), PlayerSpmLoggerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableEventLog()) {
            super.removeObserver(observer2);
            return;
        }
        LoggerObserver loggerObserver = (LoggerObserver) ZeusTransformUtils.preCheckCast(this.a.get(observer2), LoggerObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (loggerObserver != null) {
            this.a.remove(loggerObserver);
            super.removeObserver((Observer) ZeusTransformUtils.preCheckCast(loggerObserver, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            super.removeObserver(observer2);
        }
    }

    public final void a(T t, String str) {
        kotlin.jvm.internal.l.e(str, "contextInfo");
        a(this, str + " set " + this.c + " with " + t, null, 2, null);
        setValue(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(PlayerLoggerNextLiveData playerLoggerNextLiveData, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 2) != 0) {
            hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        playerLoggerNextLiveData.a(str, (HashMap<String, Object>) hashMap);
    }

    private final void a(String str, HashMap<String, Object> hashMap) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerClientEventHub(str, hashMap, true);
        }
    }

    private final Observer<T> a(ILivePlayerSpmLogger iLivePlayerSpmLogger, Observer<T> observer) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLivePlayerSpmLogger2 == null || !((PlayerSpmLoggerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class), PlayerSpmLoggerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableEventLog()) {
            return observer2;
        }
        LoggerObserver loggerObserver = new LoggerObserver(iLivePlayerSpmLogger2, (LiveData) ZeusTransformUtils.preCheckCast(this, LiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c, observer2);
        ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(observer2, loggerObserver);
        return (Observer) ZeusTransformUtils.preCheckCast(loggerObserver, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
