package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: FansGroupChatMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0094\u0002J\b\u0010\u0010\u001a\u00020\fH\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod$Params;", "Lorg/json/JSONObject;", "method", "", "(Ljava/lang/String;)V", "callBack", "Lcom/bytedance/android/livehostapi/platform/IHostAction$IMConversationCallback;", "getMethod", "()Ljava/lang/String;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "Companion", "Params", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FansGroupChatMethod extends com.bytedance.ies.web.jsbridge2.e<Params, JSONObject> {
    public static final a a = new a(null);
    private final IHostAction.IMConversationCallback b;
    private final String c;

    public void onTerminate() {
    }

    public FansGroupChatMethod(String str) {
        kotlin.jvm.internal.l.d(str, "method");
        this.c = str;
        this.b = (IHostAction.IMConversationCallback) ZeusTransformUtils.preCheckCast(new c(), IHostAction.IMConversationCallback.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String groupOwnerId = params.getGroupOwnerId();
        Long valueOf = groupOwnerId != null ? Long.valueOf(Long.parseLong(groupOwnerId)) : null;
        String userId = params.getUserId();
        Long valueOf2 = userId != null ? Long.valueOf(Long.parseLong(userId)) : null;
        String conversationId = params.getConversationId();
        String conversationShortId = params.getConversationShortId();
        Integer sourceType = params.getSourceType();
        int intValue = sourceType != null ? sourceType.intValue() : 7;
        String str = this.c;
        int hashCode = str.hashCode();
        if (hashCode == -1946912619) {
            if (str.equals("joinFansGroup")) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).addGroupMemberListForFans(conversationId, conversationShortId, valueOf, valueOf2, intValue, this.b);
            }
        } else if (hashCode == -1685397245) {
            if (str.equals("createFansGroup")) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).createGroupConversationForFans((List) ZeusTransformUtils.preCheckCast(kotlin.collections.s.d(new Long[]{valueOf}), List.class, "com.byted.broadcast.lite"), this.b);
            }
        } else if (hashCode == 1835314847 && str.equals("enterFansGroupChat")) {
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).startChat((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), conversationId, this.b);
        }
    }

    /* compiled from: FansGroupChatMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod$callBack$1", "Lcom/bytedance/android/livehostapi/platform/IHostAction$IMConversationCallback;", "onFailure", "", "result", "Lorg/json/JSONObject;", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements IHostAction.IMConversationCallback {
        c() {
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostAction.IMConversationCallback
        public void onSuccess(JSONObject result) {
            FansGroupChatMethod.this.finishWithResult(result);
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostAction.IMConversationCallback
        public void onFailure(JSONObject result) {
            FansGroupChatMethod.this.finishWithResult(result);
        }
    }

    /* compiled from: FansGroupChatMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod$Companion;", "", "()V", "CREATE_FANS_GROUP", "", "DEFAULT_SOURCE_TYPE", "", "ENTER_FANS_GROUP", "JOIN_FANS_GROUP", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: FansGroupChatMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000fJJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod$Params;", "", "groupOwnerId", "", "userId", "conversationId", "conversationShortId", "sourceType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getConversationId", "()Ljava/lang/String;", "getConversationShortId", "getGroupOwnerId", "getSourceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod$Params;", "equals", "", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.i$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: from toString */
        @SerializedName("group_owner_id")
        private final String groupOwnerId;

        /* renamed from: b, reason: from toString */
        @SerializedName("user_id")
        private final String userId;

        /* renamed from: c, reason: from toString */
        @SerializedName("conversation_id")
        private final String conversationId;

        /* renamed from: d, reason: from toString */
        @SerializedName("conversation_short_id")
        private final String conversationShortId;

        /* renamed from: e, reason: from toString */
        @SerializedName("source_type")
        private final Integer sourceType;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.groupOwnerId, params.groupOwnerId) && kotlin.jvm.internal.l.a(this.userId, params.userId) && kotlin.jvm.internal.l.a(this.conversationId, params.conversationId) && kotlin.jvm.internal.l.a(this.conversationShortId, params.conversationShortId) && kotlin.jvm.internal.l.a(this.sourceType, params.sourceType);
        }

        public int hashCode() {
            String str = this.groupOwnerId;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.userId;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.conversationId;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.conversationShortId;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            Integer num = this.sourceType;
            return hashCode4 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Params(groupOwnerId=" + this.groupOwnerId + ", userId=" + this.userId + ", conversationId=" + this.conversationId + ", conversationShortId=" + this.conversationShortId + ", sourceType=" + this.sourceType + ")";
        }

        /* renamed from: a, reason: from getter */
        public final String getGroupOwnerId() {
            return this.groupOwnerId;
        }

        /* renamed from: b, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* renamed from: c, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* renamed from: d, reason: from getter */
        public final String getConversationShortId() {
            return this.conversationShortId;
        }

        /* renamed from: e, reason: from getter */
        public final Integer getSourceType() {
            return this.sourceType;
        }
    }
}
