package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LocateGiftInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B9\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bBK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0006\u0010$\u001a\u00020\u0000J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;", "", "targetPageType", "", "targetGift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "tipsWhenNotExist", "", "actionWhenNotExist", "needAnimWhenLocated", "", "(ILcom/bytedance/android/livesdk/gift/model/Gift;Ljava/lang/String;IZ)V", "stayWithCurrentPosition", "isSecondLocate", "(ILcom/bytedance/android/livesdk/gift/model/Gift;Ljava/lang/String;IZZZ)V", "getActionWhenNotExist", "()I", "()Z", "getNeedAnimWhenLocated", "getStayWithCurrentPosition", "getTargetGift", "()Lcom/bytedance/android/livesdk/gift/model/Gift;", "getTargetPageType", "getTipsWhenNotExist", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "setLocateSecond", "toString", "Companion", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LocateGiftInfo {
    public static final int ACTION_CHANGE_TAB_TO_GIFT = 3;
    public static final int ACTION_NOTHING = 0;
    public static final int ACTION_SELECT_DEFAULT_0 = 2;
    public static final int ACTION_TIPS = 1;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int actionWhenNotExist;
    private final boolean isSecondLocate;
    private final boolean needAnimWhenLocated;
    private final boolean stayWithCurrentPosition;
    private final com.bytedance.android.livesdk.gift.model.c targetGift;
    private final int targetPageType;
    private final String tipsWhenNotExist;

    public LocateGiftInfo() {
        this(0, null, null, 0, false, false, false, 127, null);
    }

    public static /* synthetic */ LocateGiftInfo copy$default(LocateGiftInfo locateGiftInfo, int i, com.bytedance.android.livesdk.gift.model.c cVar, String str, int i2, boolean z, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = locateGiftInfo.targetPageType;
        }
        if ((i3 & 2) != 0) {
            cVar = locateGiftInfo.targetGift;
        }
        com.bytedance.android.livesdk.gift.model.c cVar2 = cVar;
        if ((i3 & 4) != 0) {
            str = locateGiftInfo.tipsWhenNotExist;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            i2 = locateGiftInfo.actionWhenNotExist;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            z = locateGiftInfo.needAnimWhenLocated;
        }
        boolean z4 = z;
        if ((i3 & 32) != 0) {
            z2 = locateGiftInfo.stayWithCurrentPosition;
        }
        boolean z5 = z2;
        if ((i3 & 64) != 0) {
            z3 = locateGiftInfo.isSecondLocate;
        }
        return locateGiftInfo.copy(i, cVar2, str2, i4, z4, z5, z3);
    }

    @JvmStatic
    public static final LocateGiftInfo getDefault() {
        return Companion.a(INSTANCE, 0, 1, null);
    }

    @JvmStatic
    public static final LocateGiftInfo getDefault(int i) {
        return INSTANCE.a(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTargetPageType() {
        return this.targetPageType;
    }

    /* renamed from: component2, reason: from getter */
    public final com.bytedance.android.livesdk.gift.model.c getTargetGift() {
        return this.targetGift;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTipsWhenNotExist() {
        return this.tipsWhenNotExist;
    }

    /* renamed from: component4, reason: from getter */
    public final int getActionWhenNotExist() {
        return this.actionWhenNotExist;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getNeedAnimWhenLocated() {
        return this.needAnimWhenLocated;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getStayWithCurrentPosition() {
        return this.stayWithCurrentPosition;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsSecondLocate() {
        return this.isSecondLocate;
    }

    public final LocateGiftInfo copy(int i, com.bytedance.android.livesdk.gift.model.c cVar, String str, int i2, boolean z, boolean z2, boolean z3) {
        kotlin.jvm.internal.l.d(cVar, "targetGift");
        kotlin.jvm.internal.l.d(str, "tipsWhenNotExist");
        return new LocateGiftInfo(i, cVar, str, i2, z, z2, z3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LocateGiftInfo.class)) {
            return false;
        }
        LocateGiftInfo locateGiftInfo = (LocateGiftInfo) ZeusTransformUtils.preCheckCast(other, LocateGiftInfo.class, "com.byted.broadcast.lite");
        return this.targetPageType == locateGiftInfo.targetPageType && kotlin.jvm.internal.l.a(this.targetGift, locateGiftInfo.targetGift) && kotlin.jvm.internal.l.a(this.tipsWhenNotExist, locateGiftInfo.tipsWhenNotExist) && this.actionWhenNotExist == locateGiftInfo.actionWhenNotExist && this.needAnimWhenLocated == locateGiftInfo.needAnimWhenLocated && this.stayWithCurrentPosition == locateGiftInfo.stayWithCurrentPosition && this.isSecondLocate == locateGiftInfo.isSecondLocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.targetPageType * 31;
        com.bytedance.android.livesdk.gift.model.c cVar = this.targetGift;
        int hashCode = (i + (cVar != null ? cVar.hashCode() : 0)) * 31;
        String str = this.tipsWhenNotExist;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.actionWhenNotExist) * 31;
        boolean z = this.needAnimWhenLocated;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (hashCode2 + i2) * 31;
        boolean z2 = this.stayWithCurrentPosition;
        int i4 = z2;
        if (z2 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z3 = this.isSecondLocate;
        return i5 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public String toString() {
        return "LocateGiftInfo(targetPageType=" + this.targetPageType + ", targetGift=" + this.targetGift + ", tipsWhenNotExist=" + this.tipsWhenNotExist + ", actionWhenNotExist=" + this.actionWhenNotExist + ", needAnimWhenLocated=" + this.needAnimWhenLocated + ", stayWithCurrentPosition=" + this.stayWithCurrentPosition + ", isSecondLocate=" + this.isSecondLocate + ")";
    }

    public LocateGiftInfo(int i, com.bytedance.android.livesdk.gift.model.c cVar, String str, int i2, boolean z, boolean z2, boolean z3) {
        kotlin.jvm.internal.l.d(cVar, "targetGift");
        kotlin.jvm.internal.l.d(str, "tipsWhenNotExist");
        this.targetPageType = i;
        this.targetGift = cVar;
        this.tipsWhenNotExist = str;
        this.actionWhenNotExist = i2;
        this.needAnimWhenLocated = z;
        this.stayWithCurrentPosition = z2;
        this.isSecondLocate = z3;
    }

    public final int getTargetPageType() {
        return this.targetPageType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ LocateGiftInfo(int r7, com.bytedance.android.livesdk.gift.model.c r8, java.lang.String r9, int r10, boolean r11, boolean r12, boolean r13, int r14, kotlin.jvm.internal.g r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L7
            r15 = 0
            goto L8
        L7:
            r15 = r7
        L8:
            r7 = r14 & 2
            if (r7 == 0) goto L16
            com.bytedance.android.livesdk.gift.model.c r8 = new com.bytedance.android.livesdk.gift.model.c
            r8.<init>()
            r1 = -1
            r8.a(r1)
        L16:
            r1 = r8
            r7 = r14 & 4
            if (r7 == 0) goto L1e
            java.lang.String r9 = "寻找礼物失败啦～重新打开礼物栏试试"
        L1e:
            r2 = r9
            r7 = r14 & 8
            if (r7 == 0) goto L25
            r3 = 0
            goto L26
        L25:
            r3 = r10
        L26:
            r7 = r14 & 16
            if (r7 == 0) goto L2d
            r11 = 1
            r4 = 1
            goto L2e
        L2d:
            r4 = r11
        L2e:
            r7 = r14 & 32
            if (r7 == 0) goto L34
            r5 = 0
            goto L35
        L34:
            r5 = r12
        L35:
            r7 = r14 & 64
            if (r7 == 0) goto L3b
            r14 = 0
            goto L3c
        L3b:
            r14 = r13
        L3c:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo.<init>(int, com.bytedance.android.livesdk.gift.model.c, java.lang.String, int, boolean, boolean, boolean, int, kotlin.jvm.internal.g):void");
    }

    public final com.bytedance.android.livesdk.gift.model.c getTargetGift() {
        return this.targetGift;
    }

    public final String getTipsWhenNotExist() {
        return this.tipsWhenNotExist;
    }

    public final int getActionWhenNotExist() {
        return this.actionWhenNotExist;
    }

    public final boolean getNeedAnimWhenLocated() {
        return this.needAnimWhenLocated;
    }

    public final boolean getStayWithCurrentPosition() {
        return this.stayWithCurrentPosition;
    }

    public final boolean isSecondLocate() {
        return this.isSecondLocate;
    }

    /* compiled from: LocateGiftInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo$Companion;", "", "()V", "ACTION_CHANGE_TAB_TO_GIFT", "", "ACTION_NOTHING", "ACTION_SELECT_DEFAULT_0", "ACTION_TIPS", "getDefault", "Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;", "pageType", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ LocateGiftInfo a(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return companion.a(i);
        }

        @JvmStatic
        public final LocateGiftInfo a(int i) {
            com.bytedance.android.livesdk.gift.model.c cVar = new com.bytedance.android.livesdk.gift.model.c();
            cVar.a(-1L);
            return new LocateGiftInfo(i, cVar, "寻找礼物失败啦～重新打开礼物栏试试", i == 0 ? 2 : 0, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ LocateGiftInfo(int r4, com.bytedance.android.livesdk.gift.model.c r5, java.lang.String r6, int r7, boolean r8, int r9, kotlin.jvm.internal.g r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L7
            r10 = 0
            goto L8
        L7:
            r10 = r4
        L8:
            r4 = r9 & 2
            if (r4 == 0) goto L16
            com.bytedance.android.livesdk.gift.model.c r5 = new com.bytedance.android.livesdk.gift.model.c
            r5.<init>()
            r1 = -1
            r5.a(r1)
        L16:
            r1 = r5
            r4 = r9 & 4
            if (r4 == 0) goto L1e
            java.lang.String r6 = "寻找礼物失败啦～重新打开礼物栏试试"
        L1e:
            r2 = r6
            r4 = r9 & 8
            if (r4 == 0) goto L24
            goto L25
        L24:
            r0 = r7
        L25:
            r4 = r9 & 16
            if (r4 == 0) goto L2c
            r8 = 1
            r9 = 1
            goto L2d
        L2c:
            r9 = r8
        L2d:
            r4 = r3
            r5 = r10
            r6 = r1
            r7 = r2
            r8 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo.<init>(int, com.bytedance.android.livesdk.gift.model.c, java.lang.String, int, boolean, int, kotlin.jvm.internal.g):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocateGiftInfo(int i, com.bytedance.android.livesdk.gift.model.c cVar, String str, int i2, boolean z) {
        this(i, cVar, str, i2, z, false, false, 64, null);
        kotlin.jvm.internal.l.d(cVar, "targetGift");
        kotlin.jvm.internal.l.d(str, "tipsWhenNotExist");
    }

    public final LocateGiftInfo setLocateSecond() {
        return copy$default(this, 0, null, null, 0, false, false, true, 63, null);
    }
}
