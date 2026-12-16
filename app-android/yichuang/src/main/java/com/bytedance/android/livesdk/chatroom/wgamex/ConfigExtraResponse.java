package com.bytedance.android.livesdk.chatroom.wgamex;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WGameXModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/wgamex/ConfigExtraResponse;", "", "gameId", "", "gameKind", "", "configExtra", "", "(JILjava/lang/String;)V", "getConfigExtra", "()Ljava/lang/String;", "getGameId", "()J", "getGameKind", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.wgamex.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class ConfigExtraResponse {

    /* renamed from: a, reason: from toString */
    @SerializedName("game_id")
    private final long gameId;

    /* renamed from: b, reason: from toString */
    @SerializedName("game_kind")
    private final int gameKind;

    /* renamed from: c, reason: from toString */
    @SerializedName("config_extra")
    private final String configExtra;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ConfigExtraResponse.class)) {
            return false;
        }
        ConfigExtraResponse configExtraResponse = (ConfigExtraResponse) ZeusTransformUtils.preCheckCast(other, ConfigExtraResponse.class, "com.byted.broadcast.lite");
        return this.gameId == configExtraResponse.gameId && this.gameKind == configExtraResponse.gameKind && l.a(this.configExtra, configExtraResponse.configExtra);
    }

    public int hashCode() {
        int hashCode = ((hashCode.hashCode(this.gameId) * 31) + this.gameKind) * 31;
        String str = this.configExtra;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ConfigExtraResponse(gameId=" + this.gameId + ", gameKind=" + this.gameKind + ", configExtra=" + this.configExtra + ")";
    }

    /* renamed from: a, reason: from getter */
    public final String getConfigExtra() {
        return this.configExtra;
    }
}
