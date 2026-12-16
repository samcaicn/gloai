package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.live.player.api.LivePlayer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: LivePlayerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "invoke"}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class LivePlayerView$livePlayerService$2 extends m implements Function0<ILivePlayerService> {
    public static final LivePlayerView$livePlayerService$2 INSTANCE = new LivePlayerView$livePlayerService$2();

    LivePlayerView$livePlayerService$2() {
        super(0);
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final ILivePlayerService m44invoke() {
        return LivePlayer.playerService();
    }
}
