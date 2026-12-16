package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkStartAction;", "Lcom/bytedance/android/live/liveinteract/pk/IPkAction;", "linkInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "linkMicBattleMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicBattleMessage;", "serverTime", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;Lcom/bytedance/android/livesdk/message/model/LinkMicBattleMessage;J)V", "getLinkInfo", "()Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "setLinkInfo", "(Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;)V", "getLinkMicBattleMessage", "()Lcom/bytedance/android/livesdk/message/model/LinkMicBattleMessage;", "setLinkMicBattleMessage", "(Lcom/bytedance/android/livesdk/message/model/LinkMicBattleMessage;)V", "getServerTime", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.m, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PkStartAction implements IPkAction {

    /* renamed from: a, reason: from toString */
    private RoomLinkInfo linkInfo;

    /* renamed from: b, reason: from toString */
    private br linkMicBattleMessage;

    /* renamed from: c, reason: from toString */
    private final long serverTime;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PkStartAction.class)) {
            return false;
        }
        PkStartAction pkStartAction = (PkStartAction) ZeusTransformUtils.preCheckCast(other, PkStartAction.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.linkInfo, pkStartAction.linkInfo) && kotlin.jvm.internal.l.a(this.linkMicBattleMessage, pkStartAction.linkMicBattleMessage) && this.serverTime == pkStartAction.serverTime;
    }

    public int hashCode() {
        RoomLinkInfo roomLinkInfo = this.linkInfo;
        int hashCode = (roomLinkInfo != null ? roomLinkInfo.hashCode() : 0) * 31;
        br brVar = this.linkMicBattleMessage;
        return ((hashCode + (brVar != null ? brVar.hashCode() : 0)) * 31) + hashCode.hashCode(this.serverTime);
    }

    public String toString() {
        return "PkStartAction(linkInfo=" + this.linkInfo + ", linkMicBattleMessage=" + this.linkMicBattleMessage + ", serverTime=" + this.serverTime + ")";
    }

    public PkStartAction(RoomLinkInfo roomLinkInfo, br brVar, long j) {
        this.linkInfo = roomLinkInfo;
        this.linkMicBattleMessage = brVar;
        this.serverTime = j;
    }

    /* renamed from: a, reason: from getter */
    public final RoomLinkInfo getLinkInfo() {
        return this.linkInfo;
    }

    /* renamed from: b, reason: from getter */
    public final br getLinkMicBattleMessage() {
        return this.linkMicBattleMessage;
    }

    /* renamed from: c, reason: from getter */
    public final long getServerTime() {
        return this.serverTime;
    }
}
