package com.bytedance.android.livesdk.user;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

/* compiled from: LiveEmptyObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g<T> implements Observer<T>, SingleObserver<T> {
    public void onComplete() {
    }

    public void onNext(T t) {
    }

    public void onSubscribe(Disposable disposable) {
    }

    public void onSuccess(T t) {
    }

    public void onError(Throwable th) {
        com.bytedance.android.live.core.b_.a.b("LiveEmptyObserver", th);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
            com.bytedance.android.live.core.b_.a.e("LiveEmptyObserver", "ApiServerException thrown, url: " + ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g());
        }
    }
}
