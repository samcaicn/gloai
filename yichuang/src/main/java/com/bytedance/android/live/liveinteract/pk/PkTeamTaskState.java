package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: PkTeamTaskState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkTeamTaskState;", "", "state", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkTeamTaskState;", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkTeamTaskState;)V", "getState", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkTeamTaskState;", "setState", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.PkTeamTaskState, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkTeamTaskState {
    private c.h a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkTeamTaskState() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.pk.PkTeamTaskState.<init>():void");
    }

    public PkTeamTaskState(c.h hVar) {
        kotlin.jvm.internal.l.d(hVar, "state");
        this.a = hVar;
    }

    public /* synthetic */ PkTeamTaskState(c.h hVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? c.h.a : hVar);
    }

    /* renamed from: a, reason: from getter */
    public final c.h getA() {
        return this.a;
    }

    public final void a(c.h hVar) {
        kotlin.jvm.internal.l.d(hVar, "<set-?>");
        this.a = hVar;
    }
}
