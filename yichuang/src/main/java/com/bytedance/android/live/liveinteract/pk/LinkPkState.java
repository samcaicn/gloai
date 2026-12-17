package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/LinkPkState;", "", "state", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkState;", "linkInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "now", "", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkState;Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;J)V", "getLinkInfo", "()Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "setLinkInfo", "(Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;)V", "getNow", "()J", "setNow", "(J)V", "getState", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkState;", "setState", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkState;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.LinkPkState, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LinkPkState {

    /* renamed from: a, reason: from toString */
    private c.f state;

    /* renamed from: b, reason: from toString */
    private RoomLinkInfo linkInfo;

    /* renamed from: c, reason: from toString */
    private long now;

    public LinkPkState() {
        this(null, null, 0L, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LinkPkState.class)) {
            return false;
        }
        LinkPkState linkPkState = (LinkPkState) ZeusTransformUtils.preCheckCast(other, LinkPkState.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.state, linkPkState.state) && kotlin.jvm.internal.l.a(this.linkInfo, linkPkState.linkInfo) && this.now == linkPkState.now;
    }

    public int hashCode() {
        c.f fVar = this.state;
        int hashCode = (fVar != null ? fVar.hashCode() : 0) * 31;
        RoomLinkInfo roomLinkInfo = this.linkInfo;
        return ((hashCode + (roomLinkInfo != null ? roomLinkInfo.hashCode() : 0)) * 31) + hashCode.hashCode(this.now);
    }

    public String toString() {
        return "LinkPkState(state=" + this.state + ", linkInfo=" + this.linkInfo + ", now=" + this.now + ")";
    }

    public LinkPkState(c.f fVar, RoomLinkInfo roomLinkInfo, long j) {
        kotlin.jvm.internal.l.d(fVar, "state");
        this.state = fVar;
        this.linkInfo = roomLinkInfo;
        this.now = j;
    }

    public /* synthetic */ LinkPkState(c.f fVar, RoomLinkInfo roomLinkInfo, long j, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? c.f.a : fVar, (i & 2) != 0 ? (RoomLinkInfo) ZeusTransformUtils.preCheckCast((Object) null, RoomLinkInfo.class, "com.byted.broadcast.lite") : roomLinkInfo, (i & 4) != 0 ? 0L : j);
    }

    /* renamed from: a, reason: from getter */
    public final c.f getState() {
        return this.state;
    }

    public final void a(long j) {
        this.now = j;
    }

    public final void a(c.f fVar) {
        kotlin.jvm.internal.l.d(fVar, "<set-?>");
        this.state = fVar;
    }

    public final void a(RoomLinkInfo roomLinkInfo) {
        this.linkInfo = roomLinkInfo;
    }

    /* renamed from: b, reason: from getter */
    public final long getNow() {
        return this.now;
    }
}
