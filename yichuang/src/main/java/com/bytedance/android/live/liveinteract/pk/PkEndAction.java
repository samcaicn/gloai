package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import kotlin.Metadata;

/* compiled from: PkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkEndAction;", "Lcom/bytedance/android/live/liveinteract/pk/IPkAction;", "linkInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "finishInfo", "Lcom/bytedance/android/livesdk/message/model/BattleFinishResultInfo;", "linkMicBattleFinishMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicBattleFinishMessage;", "serverTime", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;Lcom/bytedance/android/livesdk/message/model/BattleFinishResultInfo;Lcom/bytedance/android/livesdk/message/model/LinkMicBattleFinishMessage;J)V", "getFinishInfo", "()Lcom/bytedance/android/livesdk/message/model/BattleFinishResultInfo;", "setFinishInfo", "(Lcom/bytedance/android/livesdk/message/model/BattleFinishResultInfo;)V", "getLinkInfo", "()Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "setLinkInfo", "(Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;)V", "getLinkMicBattleFinishMessage", "()Lcom/bytedance/android/livesdk/message/model/LinkMicBattleFinishMessage;", "setLinkMicBattleFinishMessage", "(Lcom/bytedance/android/livesdk/message/model/LinkMicBattleFinishMessage;)V", "getServerTime", "()J", "setServerTime", "(J)V", "liveinteract-impl_release"}, PkEndAction = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.PkEndAction, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkEndAction implements IPkAction {
    private RoomLinkInfo a;
    private com.bytedance.android.livesdk.message.model.j b;
    private bo c;
    private long d;

    public PkEndAction(RoomLinkInfo roomLinkInfo, com.bytedance.android.livesdk.message.model.j jVar, bo boVar, long j) {
        this.a = roomLinkInfo;
        this.b = jVar;
        this.c = boVar;
        this.d = j;
    }

    /* renamed from: a, reason: from getter */
    public final RoomLinkInfo getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.livesdk.message.model.j getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final bo getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final long getD() {
        return this.d;
    }
}
