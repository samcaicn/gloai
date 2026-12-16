package com.bytedance.android.live.broadcast.api.game.interactgame;

import com.bytedance.android.live.broadcast.api.model.InteractGameExtra;
import com.bytedance.android.live.broadcast.api.model.InteractID;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: InteractGameUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ.\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006J\u001e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/interactgame/InteractGameUtils;", "", "()V", "DOUBLE_BALL_GAME_ID", "", "findGame", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "gameId", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getTwoAnchorGameList", "", "isClientMixStream", "", "isTwoAnchorGameUnavailable", "gameList", "isGameResourceReady", "game", "isTwoAnchorGame", "gameItem", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.game.interactgame.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractGameUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final InteractGameUtils f2335a = new InteractGameUtils();

    private InteractGameUtils() {
    }

    public final boolean a(InteractItem interactItem) {
        kotlin.jvm.internal.l.d(interactItem, "gameItem");
        if (interactItem.a() != null) {
            InteractGameExtra a2 = interactItem.a();
            if (a2 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (a2.getSupportLiveRole() == 1) {
                List<Integer> g = interactItem.g();
                if (g != null ? g.contains(2) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean a(InteractItem interactItem, boolean z, boolean z2) {
        kotlin.jvm.internal.l.d(interactItem, "gameItem");
        InteractGameExtra a2 = interactItem.a();
        if (a2 == null || a2.getSupportLiveRole() != 1) {
            return false;
        }
        List<Integer> g = interactItem.g();
        if (!(g != null ? g.contains(2) : false)) {
            return false;
        }
        if (a2.getNeed_local_mix_stream() && !z) {
            return false;
        }
        InteractGameExtra a3 = interactItem.a();
        return (a3 == null || (a3.getGame_id() > 776105L ? 1 : (a3.getGame_id() == 776105L ? 0 : -1)) != 0) && !z2;
    }

    public final InteractItem a(long j, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        List list = (List) ZeusTransformUtils.preCheckCast(aVar.b("data_broadcast_game_list", (Object) null), List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InteractItem interactItem = (InteractItem) ZeusTransformUtils.preCheckCast(it.next(), InteractItem.class, "com.byted.broadcast.lite");
                InteractGameExtra a2 = interactItem.a();
                if (a2 != null && a2.getGame_id() == j) {
                    return interactItem;
                }
            }
        }
        return null;
    }

    public final boolean b(InteractItem interactItem) {
        Sticker f2356a;
        InteractGameExtra a2;
        Sticker f2356a2;
        Sticker.EffectGameInfo gameInfo;
        kotlin.jvm.internal.l.d(interactItem, "game");
        if (interactItem.getInteractId() != InteractID.EffectGame.getO()) {
            return true;
        }
        InteractGameExtra a3 = interactItem.a();
        return (a3 == null || (f2356a = a3.getF2356a()) == null || !f2356a.isDownloaded() || (a2 = interactItem.a()) == null || (f2356a2 = a2.getF2356a()) == null || (gameInfo = f2356a2.getGameInfo()) == null || !gameInfo.isGuideDownloaded()) ? false : true;
    }
}
