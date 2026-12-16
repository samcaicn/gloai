package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: GetUserWaitingRankResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/interact/GetUserWaitingRankResult;", "", "rank", "", "prompt", "", "displayText", "Lcom/bytedance/android/livesdkapi/message/Text;", "totalCount", "waitingUsers", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "(JLjava/lang/String;Lcom/bytedance/android/livesdkapi/message/Text;JLjava/util/List;)V", "getDisplayText", "()Lcom/bytedance/android/livesdkapi/message/Text;", "getPrompt", "()Ljava/lang/String;", "getRank", "()J", "getTotalCount", "getWaitingUsers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.interact.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class GetUserWaitingRankResult {

    /* renamed from: a, reason: from toString */
    @SerializedName("offset")
    private final long rank;

    /* renamed from: b, reason: from toString */
    @SerializedName("prompt")
    private final String prompt;

    /* renamed from: c, reason: from toString */
    @SerializedName("display_text")
    private final Text displayText;

    /* renamed from: d, reason: from toString */
    @SerializedName("total_count")
    private final long totalCount;

    /* renamed from: e, reason: from toString */
    @SerializedName("waiting_users")
    private final List<com.bytedance.android.live.liveinteract.multianchor.g.e> waitingUsers;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GetUserWaitingRankResult.class)) {
            return false;
        }
        GetUserWaitingRankResult getUserWaitingRankResult = (GetUserWaitingRankResult) ZeusTransformUtils.preCheckCast(other, GetUserWaitingRankResult.class, "com.byted.broadcast.lite");
        return this.rank == getUserWaitingRankResult.rank && kotlin.jvm.internal.l.a(this.prompt, getUserWaitingRankResult.prompt) && kotlin.jvm.internal.l.a(this.displayText, getUserWaitingRankResult.displayText) && this.totalCount == getUserWaitingRankResult.totalCount && kotlin.jvm.internal.l.a(this.waitingUsers, getUserWaitingRankResult.waitingUsers);
    }

    public int hashCode() {
        int hashCode = hashCode.hashCode(this.rank) * 31;
        String str = this.prompt;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        Text text = this.displayText;
        int hashCode3 = (((hashCode2 + (text != null ? text.hashCode() : 0)) * 31) + hashCode.hashCode(this.totalCount)) * 31;
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> list = this.waitingUsers;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetUserWaitingRankResult(rank=" + this.rank + ", prompt=" + this.prompt + ", displayText=" + this.displayText + ", totalCount=" + this.totalCount + ", waitingUsers=" + this.waitingUsers + ")";
    }

    /* renamed from: a, reason: from getter */
    public final Text getDisplayText() {
        return this.displayText;
    }

    /* renamed from: b, reason: from getter */
    public final long getTotalCount() {
        return this.totalCount;
    }

    public final List<com.bytedance.android.live.liveinteract.multianchor.g.e> c() {
        return this.waitingUsers;
    }
}
