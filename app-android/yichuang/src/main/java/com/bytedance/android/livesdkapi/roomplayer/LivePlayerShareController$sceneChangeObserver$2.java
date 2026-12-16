package com.bytedance.android.livesdkapi.roomplayer;

import androidx.lifecycle.Observer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LivePlayerShareController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$sceneChangeObserver$2$1", "invoke", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$sceneChangeObserver$2$1;"}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerShareController$sceneChangeObserver$2 extends m implements Function0<AnonymousClass1> {
    final /* synthetic */ LivePlayerShareController this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerShareController$sceneChangeObserver$2(LivePlayerShareController livePlayerShareController) {
        super(0);
        this.this$0 = livePlayerShareController;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$sceneChangeObserver$2$1] */
    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final AnonymousClass1 m42invoke() {
        return new Observer<ILivePlayerScene>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$sceneChangeObserver$2.1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((ILivePlayerScene) ZeusTransformUtils.preCheckCast(obj, ILivePlayerScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void onChanged(ILivePlayerScene newScene) {
                Disposable disposable;
                Disposable disposable2;
                if (newScene == null) {
                    return;
                }
                disposable = LivePlayerShareController$sceneChangeObserver$2.this.this$0.delayStopOrReleaseDisposable;
                if (disposable == null || !(!l.a(newScene, LivePlayerShareController$sceneChangeObserver$2.this.this$0.getLivePlayerView().getConfig().getScene()))) {
                    return;
                }
                LivePlayerShareController$sceneChangeObserver$2.this.this$0.log(newScene + " share player , cancel stop or release");
                disposable2 = LivePlayerShareController$sceneChangeObserver$2.this.this$0.delayStopOrReleaseDisposable;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
        };
    }
}
