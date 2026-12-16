package com.bytedance.android.livesdk.jsbridge.methods;

import com.bytedance.android.livesdk.chatroom.event.MagicGestureActivityEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MagicGestureActivityMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/MagicGestureActivityMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/MagicGestureActivityMethod$Params;", "Lcom/google/gson/JsonObject;", "()V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Params", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MagicGestureActivityMethod extends com.bytedance.ies.web.jsbridge2.f<Params, JsonObject> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public JsonObject a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        com.bytedance.android.livesdk.ak.a.a().a(new MagicGestureActivityEvent(params.getStatus(), params.getEffectId(), params.getActionType(), params.getActionSchema(), params.getBizId()));
        return null;
    }

    /* compiled from: MagicGestureActivityMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/MagicGestureActivityMethod$Params;", "", "status", "", "effectId", "", "actionType", "actionSchema", "bizId", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getActionSchema", "()Ljava/lang/String;", "getActionType", "()I", "getBizId", "getEffectId", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.s$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: from toString */
        @SerializedName("status")
        private final int status;

        /* renamed from: b, reason: from toString */
        @SerializedName("effect_id")
        private final String effectId;

        /* renamed from: c, reason: from toString */
        @SerializedName("action_type")
        private final int actionType;

        /* renamed from: d, reason: from toString */
        @SerializedName("action_schema")
        private final String actionSchema;

        /* renamed from: e, reason: from toString */
        @SerializedName("biz_id")
        private final String bizId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return this.status == params.status && kotlin.jvm.internal.l.a(this.effectId, params.effectId) && this.actionType == params.actionType && kotlin.jvm.internal.l.a(this.actionSchema, params.actionSchema) && kotlin.jvm.internal.l.a(this.bizId, params.bizId);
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
            return "Params(status=" + this.status + ", effectId=" + this.effectId + ", actionType=" + this.actionType + ", actionSchema=" + this.actionSchema + ", bizId=" + this.bizId + ")";
        }

        /* renamed from: a, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* renamed from: b, reason: from getter */
        public final String getEffectId() {
            return this.effectId;
        }

        /* renamed from: c, reason: from getter */
        public final int getActionType() {
            return this.actionType;
        }

        /* renamed from: d, reason: from getter */
        public final String getActionSchema() {
            return this.actionSchema;
        }

        /* renamed from: e, reason: from getter */
        public final String getBizId() {
            return this.bizId;
        }
    }
}
