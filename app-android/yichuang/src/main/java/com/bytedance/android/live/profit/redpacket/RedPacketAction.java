package com.bytedance.android.live.profit.redpacket;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IRedPacket.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "", "()V", "toString", "", "Dispose", "MarkEmpty", "MarkExpired", "MarkRushed", "Ready", "Rush", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Ready;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Rush;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkRushed;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkEmpty;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkExpired;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Dispose;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class RedPacketAction {
    private RedPacketAction() {
    }

    public /* synthetic */ RedPacketAction(g gVar) {
        this();
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Ready;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "()V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Ready extends RedPacketAction {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Rush;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "()V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Rush extends RedPacketAction {
        public static final Rush INSTANCE = new Rush();

        private Rush() {
            super(null);
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkRushed;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "result", "Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;)V", "getResult", "()Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class MarkRushed extends RedPacketAction {
        private final RedPacketRushResult result;

        public static /* synthetic */ MarkRushed copy$default(MarkRushed markRushed, RedPacketRushResult redPacketRushResult, int i, Object obj) {
            if ((i & 1) != 0) {
                redPacketRushResult = markRushed.result;
            }
            return markRushed.copy(redPacketRushResult);
        }

        /* renamed from: component1, reason: from getter */
        public final RedPacketRushResult getResult() {
            return this.result;
        }

        public final MarkRushed copy(RedPacketRushResult result) {
            l.d(result, "result");
            return new MarkRushed(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, MarkRushed.class)) {
                return l.a(this.result, ((MarkRushed) ZeusTransformUtils.preCheckCast(other, MarkRushed.class, "com.byted.broadcast.lite")).result);
            }
            return false;
        }

        public int hashCode() {
            RedPacketRushResult redPacketRushResult = this.result;
            if (redPacketRushResult != null) {
                return redPacketRushResult.hashCode();
            }
            return 0;
        }

        @Override // com.bytedance.android.live.profit.redpacket.RedPacketAction
        public String toString() {
            return "MarkRushed(result=" + this.result + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkRushed(RedPacketRushResult redPacketRushResult) {
            super(null);
            l.d(redPacketRushResult, "result");
            this.result = redPacketRushResult;
        }

        public final RedPacketRushResult getResult() {
            return this.result;
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkEmpty;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "()V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class MarkEmpty extends RedPacketAction {
        public static final MarkEmpty INSTANCE = new MarkEmpty();

        private MarkEmpty() {
            super(null);
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$MarkExpired;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "()V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class MarkExpired extends RedPacketAction {
        public static final MarkExpired INSTANCE = new MarkExpired();

        private MarkExpired() {
            super(null);
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketAction$Dispose;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketAction;", "()V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Dispose extends RedPacketAction {
        public static final Dispose INSTANCE = new Dispose();

        private Dispose() {
            super(null);
        }
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        l.b(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
