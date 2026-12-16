package com.bytedance.android.livesdkapi.roomplayer;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$sceneChangeObserver$2;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LivePlayerShareController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$attachStateListener$2$1", "invoke", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$attachStateListener$2$1;"}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerShareController$attachStateListener$2 extends m implements Function0<AnonymousClass1> {
    final /* synthetic */ LivePlayerShareController this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerShareController$attachStateListener$2(LivePlayerShareController livePlayerShareController) {
        super(0);
        this.this$0 = livePlayerShareController;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$attachStateListener$2$1] */
    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final AnonymousClass1 m41invoke() {
        return new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$attachStateListener$2.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                LivePlayerShareController$sceneChangeObserver$2.AnonymousClass1 sceneChangeObserver;
                MutableLiveData<ILivePlayerScene> sceneChange = LivePlayerShareController$attachStateListener$2.this.this$0.getLivePlayerView().getClient().getEventHub().getSceneChange();
                sceneChangeObserver = LivePlayerShareController$attachStateListener$2.this.this$0.getSceneChangeObserver();
                sceneChange.observeForever((Observer) ZeusTransformUtils.preCheckCast(sceneChangeObserver, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                LivePlayerShareController$sceneChangeObserver$2.AnonymousClass1 sceneChangeObserver;
                MutableLiveData<ILivePlayerScene> sceneChange = LivePlayerShareController$attachStateListener$2.this.this$0.getLivePlayerView().getClient().getEventHub().getSceneChange();
                sceneChangeObserver = LivePlayerShareController$attachStateListener$2.this.this$0.getSceneChangeObserver();
                sceneChange.removeObserver((Observer) ZeusTransformUtils.preCheckCast(sceneChangeObserver, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        };
    }
}
