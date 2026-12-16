package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LotteryTypeModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "", "()V", "ALL", "Fans", "VIP", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$ALL;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$Fans;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$VIP;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.b.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class MemberType {

    /* compiled from: LotteryTypeModels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$ALL;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "()V", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.b.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends MemberType {
        public static final a a = new a();

        public String toString() {
            return "MemberType.ALL";
        }

        private a() {
            super(null);
        }
    }

    private MemberType() {
    }

    public /* synthetic */ MemberType(g gVar) {
        this();
    }

    /* compiled from: LotteryTypeModels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$Fans;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "level", "", "(I)V", "getLevel", "()I", "equals", "", "other", "", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.b.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends MemberType {

        /* renamed from: a, reason: from toString */
        private final int level;

        public b(int i) {
            super(null);
            this.level = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public int hashCode() {
            return this.level;
        }

        public boolean equals(Object other) {
            if (((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")) == other) {
                return true;
            }
            if (!l.a(getClass(), other != null ? other.getClass() : null)) {
                return false;
            }
            if (other != null) {
                return this.level == ((b) ZeusTransformUtils.preCheckCast(other, b.class, "com.byted.broadcast.lite")).level;
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.lottery.model.MemberType.Fans");
        }

        public String toString() {
            return "MemberType.Fans(level=" + this.level + ')';
        }
    }

    /* compiled from: LotteryTypeModels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$VIP;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "()V", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.b.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends MemberType {
        public static final c a = new c();

        public String toString() {
            return "MemberType.VIP";
        }

        private c() {
            super(null);
        }
    }
}
