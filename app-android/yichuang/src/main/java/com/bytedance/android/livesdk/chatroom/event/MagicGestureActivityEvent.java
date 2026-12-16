package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MagicGestureActivityEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/MagicGestureActivityEvent;", "", "status", "", "effectId", "", "actionType", "actionSchema", "bizId", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getActionSchema", "()Ljava/lang/String;", "getActionType", "()I", "getBizId", "getEffectId", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.event.ad, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class MagicGestureActivityEvent {

    /* renamed from: a, reason: from toString */
    private final int status;

    /* renamed from: b, reason: from toString */
    private final String effectId;

    /* renamed from: c, reason: from toString */
    private final int actionType;

    /* renamed from: d, reason: from toString */
    private final String actionSchema;

    /* renamed from: e, reason: from toString */
    private final String bizId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, MagicGestureActivityEvent.class)) {
            return false;
        }
        MagicGestureActivityEvent magicGestureActivityEvent = (MagicGestureActivityEvent) ZeusTransformUtils.preCheckCast(other, MagicGestureActivityEvent.class, "com.byted.broadcast.lite");
        return this.status == magicGestureActivityEvent.status && kotlin.jvm.internal.l.a(this.effectId, magicGestureActivityEvent.effectId) && this.actionType == magicGestureActivityEvent.actionType && kotlin.jvm.internal.l.a(this.actionSchema, magicGestureActivityEvent.actionSchema) && kotlin.jvm.internal.l.a(this.bizId, magicGestureActivityEvent.bizId);
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.effectId;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.actionType) * 31;
        String str2 = this.actionSchema;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.bizId;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MagicGestureActivityEvent(status=" + this.status + ", effectId=" + this.effectId + ", actionType=" + this.actionType + ", actionSchema=" + this.actionSchema + ", bizId=" + this.bizId + ")";
    }

    public MagicGestureActivityEvent(int i, String str, int i2, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "effectId");
        kotlin.jvm.internal.l.d(str3, "bizId");
        this.status = i;
        this.effectId = str;
        this.actionType = i2;
        this.actionSchema = str2;
        this.bizId = str3;
    }
}
