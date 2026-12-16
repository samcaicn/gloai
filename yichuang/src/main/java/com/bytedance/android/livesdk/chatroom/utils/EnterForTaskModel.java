package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EnterForTaskModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/EnterForTaskModel;", "", "channelId", "", "coinTaskStatus", "Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;)V", "getChannelId", "()Ljava/lang/String;", "getCoinTaskStatus", "()Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class EnterForTaskModel {
    public static final a a = new a(null);

    /* renamed from: b, reason: from toString */
    private final String channelId;

    /* renamed from: c, reason: from toString */
    private final CoinTaskStatus coinTaskStatus;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, EnterForTaskModel.class)) {
            return false;
        }
        EnterForTaskModel enterForTaskModel = (EnterForTaskModel) ZeusTransformUtils.preCheckCast(other, EnterForTaskModel.class, "com.byted.broadcast.lite");
        return l.a(this.channelId, enterForTaskModel.channelId) && l.a(this.coinTaskStatus, enterForTaskModel.coinTaskStatus);
    }

    public int hashCode() {
        String str = this.channelId;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        CoinTaskStatus coinTaskStatus = this.coinTaskStatus;
        return hashCode + (coinTaskStatus != null ? coinTaskStatus.hashCode() : 0);
    }

    public String toString() {
        return "EnterForTaskModel(channelId=" + this.channelId + ", coinTaskStatus=" + this.coinTaskStatus + ")";
    }

    /* compiled from: EnterForTaskModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/EnterForTaskModel$Companion;", "", "()V", "DRAWER_CHANNEL_ID", "", "TASK_CHANNEL_ID", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.n.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public EnterForTaskModel(String str, CoinTaskStatus coinTaskStatus) {
        l.d(str, "channelId");
        l.d(coinTaskStatus, "coinTaskStatus");
        this.channelId = str;
        this.coinTaskStatus = coinTaskStatus;
    }

    /* renamed from: a, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* renamed from: b, reason: from getter */
    public final CoinTaskStatus getCoinTaskStatus() {
        return this.coinTaskStatus;
    }
}
