package com.bytedance.android.livesdk.wgamex.gameinvite;

import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GameInviteModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameInviteResponse;", "", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;)V", "getInviteItem", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class GameInviteResponse {

    /* renamed from: a, reason: from toString */
    @SerializedName("invite_item")
    private final au.a inviteItem;

    @SerializedName("switch")
    private final au.b b;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GameInviteResponse.class)) {
            return false;
        }
        GameInviteResponse gameInviteResponse = (GameInviteResponse) ZeusTransformUtils.preCheckCast(other, GameInviteResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return kotlin.jvm.internal.l.a(this.inviteItem, gameInviteResponse.inviteItem) && kotlin.jvm.internal.l.a(this.b, gameInviteResponse.b);
    }

    public int hashCode() {
        au.a aVar = this.inviteItem;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        au.b bVar = this.b;
        return hashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "GameInviteResponse(inviteItem=" + this.inviteItem + ", switch=" + this.b + ")";
    }

    /* renamed from: a, reason: from getter */
    public final au.a getInviteItem() {
        return this.inviteItem;
    }

    /* renamed from: b, reason: from getter */
    public final au.b getB() {
        return this.b;
    }
}
