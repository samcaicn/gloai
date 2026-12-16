package com.bytedance.android.livesdk.rank.entrance.utils;

import com.bytedance.android.live.liveinteract.api.a.a.a;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: RankEntranceLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/utils/RankEntranceLogger;", "", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "mReportedRankShowType", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "mRoomContext", "contentTypeToString", "", "contentType", "reportEntranceClick", "", "type", "isVertical", "", "reportEntranceShow", "transformTypeToLogType", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankEntranceLogger {
    private final i a;
    private final HashSet<Integer> b = new HashSet<>();

    public RankEntranceLogger(i iVar) {
        this.a = iVar;
    }

    public final void a(int i, int i2, boolean z) {
        String str;
        IConstantNonNull h;
        if (this.b.contains(Integer.valueOf(i))) {
            return;
        }
        this.b.add(Integer.valueOf(i));
        i iVar = this.a;
        boolean z2 = (iVar == null || (h = iVar.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? false : true;
        n[] nVarArr = new n[5];
        nVarArr[0] = t.a(IPerformanceManager.Params.is_anchor, z2 ? "1" : Room.USER_FROM_TIMELINE);
        nVarArr[1] = t.a("message", b(i2));
        nVarArr[2] = t.a("rank_level1", z ? "classical" : "global");
        nVarArr[3] = t.a("rank_level2", a(i));
        if (z2) {
            str = "anchor";
        } else {
            a a = a.a();
            l.b(a, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.q(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            str = (num != null && num.intValue() == 0) ? "user" : "guest";
        }
        nVarArr[4] = t.a(Api.KEY_USER_TYPE, str);
        h.a().a("livesdk_rank_entrance_show", ak.a(nVarArr), new s(), Room.class);
    }

    public final void b(int i, int i2, boolean z) {
        String str;
        IConstantNonNull h;
        i iVar = this.a;
        boolean z2 = (iVar == null || (h = iVar.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? false : true;
        n[] nVarArr = new n[5];
        nVarArr[0] = t.a(IPerformanceManager.Params.is_anchor, z2 ? "1" : Room.USER_FROM_TIMELINE);
        nVarArr[1] = t.a("message", b(i2));
        nVarArr[2] = t.a("rank_level1", z ? "classical" : "global");
        nVarArr[3] = t.a("rank_level2", a(i));
        if (z2) {
            str = "anchor";
        } else {
            a a = a.a();
            l.b(a, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.q(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            str = (num != null && num.intValue() == 0) ? "user" : "guest";
        }
        nVarArr[4] = t.a(Api.KEY_USER_TYPE, str);
        h.a().a("livesdk_rank_entrance_click", ak.a(nVarArr), new s(), Room.class);
    }

    private final String a(int i) {
        switch (i) {
            case 0:
                return "hour";
            case 1:
                return "region";
            case 2:
                return "sales";
            case 3:
                return "pop";
            case 4:
                return "KTV";
            case 5:
                return LiveMode.SCENE_GAME;
            case 6:
                return "fresh";
            default:
                return String.valueOf(i);
        }
    }

    private final String b(int i) {
        return i != 0 ? i != 1 ? i != 2 ? String.valueOf(i) : "gap" : "rank" : "name";
    }
}
