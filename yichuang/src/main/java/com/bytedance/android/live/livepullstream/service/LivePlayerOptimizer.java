package com.bytedance.android.live.livepullstream.service;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.livepullstream.api.ILivePlayerOptimizer;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.ah;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerOptimizer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/livepullstream/service/LivePlayerOptimizer;", "Lcom/bytedance/android/live/livepullstream/api/ILivePlayerOptimizer;", "()V", "enableMultiPlayer", "", "getEnableMultiPlayer", "()Z", "isMultiPlayerEnabledByHost", "preCreateSurface", "context", "Landroid/content/Context;", "roomId", "", "bundle", "Landroid/os/Bundle;", "prePullStream", "livepullstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.livepullstream.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerOptimizer implements ILivePlayerOptimizer {
    public static final LivePlayerOptimizer a;
    private static final boolean b;

    static {
        LivePlayerOptimizer livePlayerOptimizer = new LivePlayerOptimizer();
        a = livePlayerOptimizer;
        b = livePlayerOptimizer.a();
    }

    private LivePlayerOptimizer() {
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerOptimizer
    public boolean getEnableMultiPlayer() {
        return b;
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerOptimizer
    public boolean prePullStream(long roomId, Bundle bundle) {
        return ah.a(roomId, bundle);
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerOptimizer
    public boolean preCreateSurface(Context context, long roomId, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (bundle == null) {
            return false;
        }
        ILivePlayerClient player = LiveRoomPlayer.curRoomPlayer$default(roomId, false, 2, (Object) null).player();
        if (player == null) {
            player = LiveRoomPlayer.curRoomPlayer$default(roomId, false, 2, (Object) null).createPlayer();
        }
        if (!l.a("type_with_feed", bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE")) && !l.a("type_no_feed", bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE"))) {
            return false;
        }
        boolean preCreateSurface = player.preCreateSurface(context2);
        if (!bundle.getBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM")) {
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM", preCreateSurface);
        }
        return preCreateSurface;
    }

    private final boolean a() {
        boolean z = false;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(n.a("TT_APP_SETTING", "allow_multi_player", (Type) ZeusTransformUtils.preCheckCast(Integer.TYPE, Type.class, "com.byted.broadcast.lite"), 0), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        a.c("chh_multi", "isMultiPlayerEnabledByHost() called result:" + z);
        return z;
    }
}
