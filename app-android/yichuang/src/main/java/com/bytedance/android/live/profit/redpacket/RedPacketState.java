package com.bytedance.android.live.profit.redpacket;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IRedPacket.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "getInfo", "()Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "toString", "", "Available", "Disposed", "Empty", "Expired", "Rushed", "Rushing", "Waiting", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Waiting;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Available;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Rushing;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Rushed;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Empty;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Expired;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Disposed;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class RedPacketState {
    private final RedPacketInfo info;

    private RedPacketState(RedPacketInfo redPacketInfo) {
        this.info = redPacketInfo;
    }

    public /* synthetic */ RedPacketState(RedPacketInfo redPacketInfo, g gVar) {
        this(redPacketInfo);
    }

    public final RedPacketInfo getInfo() {
        return this.info;
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Waiting;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Waiting extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Waiting(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Available;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Available extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Rushing;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Rushing extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rushing(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Rushed;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "result", "Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;)V", "getResult", "()Lcom/bytedance/android/live/profit/redpacket/RedPacketRushResult;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Rushed extends RedPacketState {
        private final RedPacketRushResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rushed(RedPacketInfo redPacketInfo, RedPacketRushResult redPacketRushResult) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
            l.d(redPacketRushResult, "result");
            this.result = redPacketRushResult;
        }

        public final RedPacketRushResult getResult() {
            return this.result;
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Empty;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Empty extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Empty(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Expired;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Expired extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Expired(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    /* compiled from: IRedPacket.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketState$Disposed;", "Lcom/bytedance/android/live/profit/redpacket/RedPacketState;", "info", "Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;", "(Lcom/bytedance/android/live/profit/redpacket/RedPacketInfo;)V", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Disposed extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disposed(RedPacketInfo redPacketInfo) {
            super(redPacketInfo, null);
            l.d(redPacketInfo, "info");
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.info + ')';
    }
}
