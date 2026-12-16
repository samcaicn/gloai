package com.bytedance.android.livesdk.wgamex.gameinvite;

import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GameInviteModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameUserStatusResponse;", "", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "candidate", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/CandidateItem;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;Lcom/bytedance/android/livesdk/wgamex/gameinvite/CandidateItem;Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;)V", "getCandidate", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/CandidateItem;", "getInviteItem", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.h, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class GameUserStatusResponse {

    /* renamed from: a, reason: from toString */
    @SerializedName("invite_item")
    private final au.a inviteItem;

    /* renamed from: b, reason: from toString */
    @SerializedName("candidate")
    private final CandidateItem candidate;

    @SerializedName("switch")
    private final au.b c;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GameUserStatusResponse.class)) {
            return false;
        }
        GameUserStatusResponse gameUserStatusResponse = (GameUserStatusResponse) ZeusTransformUtils.preCheckCast(other, GameUserStatusResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return kotlin.jvm.internal.l.a(this.inviteItem, gameUserStatusResponse.inviteItem) && kotlin.jvm.internal.l.a(this.candidate, gameUserStatusResponse.candidate) && kotlin.jvm.internal.l.a(this.c, gameUserStatusResponse.c);
    }

    public int hashCode() {
        au.a aVar = this.inviteItem;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        CandidateItem candidateItem = this.candidate;
        int hashCode2 = (hashCode + (candidateItem != null ? candidateItem.hashCode() : 0)) * 31;
        au.b bVar = this.c;
        return hashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "GameUserStatusResponse(inviteItem=" + this.inviteItem + ", candidate=" + this.candidate + ", switch=" + this.c + ")";
    }

    /* renamed from: a, reason: from getter */
    public final au.a getInviteItem() {
        return this.inviteItem;
    }

    /* renamed from: b, reason: from getter */
    public final CandidateItem getCandidate() {
        return this.candidate;
    }

    /* renamed from: c, reason: from getter */
    public final au.b getC() {
        return this.c;
    }
}
