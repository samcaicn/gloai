package com.bytedance.android.livesdkapi.roomplayer;

import android.view.View;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LivePlayerShareController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$stopAndReleaseIntercept$2$1", "invoke", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$stopAndReleaseIntercept$2$1;"}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerShareController$stopAndReleaseIntercept$2 extends m implements Function0<AnonymousClass1> {
    final /* synthetic */ LivePlayerShareController this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerShareController$stopAndReleaseIntercept$2(LivePlayerShareController livePlayerShareController) {
        super(0);
        this.this$0 = livePlayerShareController;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$stopAndReleaseIntercept$2$1] */
    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final AnonymousClass1 m43invoke() {
        return new ILivePlayerClient.ISharePlayerController() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$stopAndReleaseIntercept$2.1
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient.ISharePlayerController
            public boolean interceptStopOrRelease(boolean isRelease) {
                boolean z;
                boolean innerInterceptStopOrRelease;
                View selfView;
                ILivePlayerClient client = LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.getLivePlayerView().getClient();
                if ((isRelease && ZeusTransformUtils.instanceOf(client.getCurrentState(), State.Released.class)) || (!isRelease && ZeusTransformUtils.instanceOf(client.getCurrentState(), State.Stopped.class))) {
                    return false;
                }
                LivePlayerView livePlayerView = LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.getLivePlayerView();
                IRenderView renderView = client.getRenderView();
                if ((!l.a(livePlayerView, (renderView == null || (selfView = renderView.getSelfView()) == null) ? null : selfView.getParent())) || (!l.a(client.context().getUseScene(), LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.getLivePlayerView().getConfig().getScene()))) {
                    return false;
                }
                z = LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.noNeedInterceptStopOrRelease;
                if (z) {
                    return false;
                }
                innerInterceptStopOrRelease = LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.innerInterceptStopOrRelease(isRelease);
                return innerInterceptStopOrRelease;
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient.ISharePlayerController
            public void directRunStopOrRelease() {
                LivePlayerShareController$stopAndReleaseIntercept$2.this.this$0.directRunningDelayStopOrRelease();
            }
        };
    }
}
