package com.bytedance.android.livesdk.player.statehandler;

import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.utils.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PausedStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/PausedStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;)V", "handle", "", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PausedStateHandler {
    private LivePlayerContext a;

    /* compiled from: PausedStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PausedStateHandler.this.a.getC().g().a((PlayerLoggerNextLiveData<Boolean>) false, "PausedStateHandler handle()");
            PausedStateHandler.this.a.getC().h().a((PlayerLoggerNextLiveData<Boolean>) true, "PausedStateHandler handle()");
        }
    }

    public PausedStateHandler(LivePlayerContext livePlayerContext) {
        l.e(livePlayerContext, "context");
        this.a = livePlayerContext;
    }

    public void a(SideEffect sideEffect) {
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.c.class)) {
            this.a.a("PausedStateHandler handle() " + sideEffect);
            ITTLivePlayer j = this.a.getJ();
            if (j != null) {
                j.c();
            }
            c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        }
    }
}
