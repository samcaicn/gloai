package com.bytedance.android.live.profit.redpacket;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RedPacketModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005\u0012\n\u0010\u0006\u001a\u00060\u0003j\u0002`\u0007\u0012\n\u0010\b\u001a\u00060\u0003j\u0002`\u0005\u0012\n\u0010\t\u001a\u00060\u0003j\u0002`\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0014HÆ\u0003J\t\u00100\u001a\u00020\u0016HÆ\u0003J\t\u00101\u001a\u00020\u0018HÆ\u0003J\r\u00102\u001a\u00060\u0003j\u0002`\u0005HÆ\u0003J\r\u00103\u001a\u00060\u0003j\u0002`\u0007HÆ\u0003J\r\u00104\u001a\u00060\u0003j\u0002`\u0005HÆ\u0003J\r\u00105\u001a\u00060\u0003j\u0002`\u0005HÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\rHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J¡\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0003j\u0002`\u00052\f\b\u0002\u0010\u0006\u001a\u00060\u0003j\u0002`\u00072\f\b\u0002\u0010\b\u001a\u00060\u0003j\u0002`\u00052\f\b\u0002\u0010\t\u001a\u00060\u0003j\u0002`\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010;\u001a\u00020\u00182\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\rHÖ\u0001J\t\u0010>\u001a\u00020?HÖ\u0001R\u0015\u0010\b\u001a\u00060\u0003j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\t\u001a\u00060\u0003j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010$R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0015\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0015\u0010\u0006\u001a\u00060\u0003j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001b¨\u0006@"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "", "id", "", "remoteCreatedAt", "Lcom/bytedance/android/livesdk/utils/TimestampMs;", "waitDuration", "Lcom/bytedance/android/livesdk/utils/TimeSpanSec;", "availableAt", "expireAt", "sender", "Lcom/bytedance/android/live/base/model/user/User;", "priority", "", "type", "coinCount", "description", "", "Lcom/bytedance/android/live/profit/redpacket/RedPacketDescription;", "skin", "Lcom/bytedance/android/live/profit/redpacket/RedPacketSkin;", "dataSource", "Lcom/bytedance/android/live/profit/redpacket/RedPacketDataSource;", "isRiskSender", "", "(JJJJJLcom/bytedance/android/live/base/model/user/User;IIILjava/util/List;Lcom/bytedance/android/live/profit/redpacket/RedPacketSkin;Lcom/bytedance/android/live/profit/redpacket/RedPacketDataSource;Z)V", "getAvailableAt", "()J", "getCoinCount", "()I", "getDataSource", "()Lcom/bytedance/android/live/profit/redpacket/RedPacketDataSource;", "getDescription", "()Ljava/util/List;", "getExpireAt", "getId", "()Z", "getPriority", "getRemoteCreatedAt", "getSender", "()Lcom/bytedance/android/live/base/model/user/User;", "getSkin", "()Lcom/bytedance/android/live/profit/redpacket/RedPacketSkin;", "getType", "getWaitDuration", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.redpacket.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class RedPacketInfo {

    /* renamed from: a, reason: from toString */
    private final long id;

    /* renamed from: b, reason: from toString */
    private final long remoteCreatedAt;

    /* renamed from: c, reason: from toString */
    private final long waitDuration;

    /* renamed from: d, reason: from toString */
    private final long availableAt;

    /* renamed from: e, reason: from toString */
    private final long expireAt;

    /* renamed from: f, reason: from toString */
    private final User sender;

    /* renamed from: g, reason: from toString */
    private final int priority;

    /* renamed from: h, reason: from toString */
    private final int type;

    /* renamed from: i, reason: from toString */
    private final int coinCount;

    /* renamed from: j, reason: from toString */
    private final List<Object> description;

    /* renamed from: k, reason: from toString */
    private final RedPacketSkin skin;

    /* renamed from: l, reason: from toString */
    private final RedPacketDataSource dataSource;

    /* renamed from: m, reason: from toString */
    private final boolean isRiskSender;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RedPacketInfo.class)) {
            return false;
        }
        RedPacketInfo redPacketInfo = (RedPacketInfo) ZeusTransformUtils.preCheckCast(other, RedPacketInfo.class, "com.byted.broadcast.lite");
        return this.id == redPacketInfo.id && this.remoteCreatedAt == redPacketInfo.remoteCreatedAt && this.waitDuration == redPacketInfo.waitDuration && this.availableAt == redPacketInfo.availableAt && this.expireAt == redPacketInfo.expireAt && l.a(this.sender, redPacketInfo.sender) && this.priority == redPacketInfo.priority && this.type == redPacketInfo.type && this.coinCount == redPacketInfo.coinCount && l.a(this.description, redPacketInfo.description) && l.a(this.skin, redPacketInfo.skin) && l.a(this.dataSource, redPacketInfo.dataSource) && this.isRiskSender == redPacketInfo.isRiskSender;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((hashCode.hashCode(this.id) * 31) + hashCode.hashCode(this.remoteCreatedAt)) * 31) + hashCode.hashCode(this.waitDuration)) * 31) + hashCode.hashCode(this.availableAt)) * 31) + hashCode.hashCode(this.expireAt)) * 31;
        User user = this.sender;
        int hashCode2 = (((((((hashCode + (user != null ? user.hashCode() : 0)) * 31) + this.priority) * 31) + this.type) * 31) + this.coinCount) * 31;
        List<Object> list = this.description;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        RedPacketSkin redPacketSkin = this.skin;
        int hashCode4 = (hashCode3 + (redPacketSkin != null ? redPacketSkin.hashCode() : 0)) * 31;
        RedPacketDataSource redPacketDataSource = this.dataSource;
        int hashCode5 = (hashCode4 + (redPacketDataSource != null ? redPacketDataSource.hashCode() : 0)) * 31;
        boolean z = this.isRiskSender;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode5 + i;
    }

    public String toString() {
        return "RedPacketInfo(id=" + this.id + ", remoteCreatedAt=" + this.remoteCreatedAt + ", waitDuration=" + this.waitDuration + ", availableAt=" + this.availableAt + ", expireAt=" + this.expireAt + ", sender=" + this.sender + ", priority=" + this.priority + ", type=" + this.type + ", coinCount=" + this.coinCount + ", description=" + this.description + ", skin=" + this.skin + ", dataSource=" + this.dataSource + ", isRiskSender=" + this.isRiskSender + ")";
    }

    public final int getType() {
        return this.type;
    }
}
