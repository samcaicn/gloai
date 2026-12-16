package com.bytedance.android.livesdk.player;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LoggerObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\nJ\u0017\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/player/LoggerObserver;", "T", "Landroidx/lifecycle/Observer;", "logger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "liveData", "Landroidx/lifecycle/LiveData;", "eventName", "", "wrapperObserver", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;Landroid/arch/lifecycle/LiveData;Ljava/lang/String;Landroid/arch/lifecycle/Observer;)V", "getWrapperObserver", "()Landroid/arch/lifecycle/Observer;", "onChanged", "", "t", "(Ljava/lang/Object;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LoggerObserver<T> implements Observer<T> {
    private final ILivePlayerSpmLogger a;
    private final LiveData<T> b;
    private final String c;
    private final Observer<T> d;

    public LoggerObserver(ILivePlayerSpmLogger iLivePlayerSpmLogger, LiveData<T> liveData, String str, Observer<T> observer) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerSpmLogger2, "logger");
        kotlin.jvm.internal.l.e(liveData, "liveData");
        kotlin.jvm.internal.l.e(str, "eventName");
        kotlin.jvm.internal.l.e(observer2, "wrapperObserver");
        this.a = iLivePlayerSpmLogger2;
        this.b = liveData;
        this.c = str;
        this.d = observer2;
    }

    public void onChanged(T t) {
        String name = this.d.getClass().getName();
        try {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClientEventHub$default(this.a, this.c + '(' + this.b.getValue() + ") value change ; notify " + name + ' ', null, true, 2, null);
            this.d.onChanged(t);
        } catch (Exception e) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClientEventHub$default(this.a, "LoggerObserver onChanged exception : " + e.getMessage(), null, false, 6, null);
            e.printStackTrace();
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
