package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: EndLiveLocationModelMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H\u0094\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/EndLiveLocationModuleMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/EndLiveLocationModuleMethod$Params;", "Lorg/json/JSONObject;", "()V", "buildResult", "context", "Landroid/content/Context;", "code", "", "show", "", "checkIfShouldShowLocationModule", "invoke", "", "params", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "updateLocationStatus", "value", "", "Params", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EndLiveLocationModuleMethod extends com.bytedance.ies.web.jsbridge2.e<Params, JSONObject> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String type = params.getType();
        String value = params.getValue();
        int hashCode = type.hashCode();
        if (hashCode == 102230) {
            if (type.equals("get")) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context.context");
                finishWithResult(a(context, 1, a()));
                com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.Z;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…E_LOCATION_EXPOSURE_COUNT");
                cVar.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() + 1));
                return;
            }
        } else if (hashCode == 113762 && type.equals("set")) {
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context2, "context.context");
            a(context2, value);
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Invalid parameter - type"), Throwable.class, "com.byted.broadcast.lite"));
    }

    private final boolean a() {
        com.bytedance.android.livesdk.user.f user;
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.user.h a = (iUserService == null || (user = iUserService.user()) == null) ? null : user.a();
        boolean z = (ZeusTransformUtils.instanceOf(a, User.class) && a.getSecret() == 1) ? false : true;
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.U;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…EVIEW_LOCATION_SHOW_STATE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.W;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIV…_LOCATION_CLOSED_ACTIVELY");
        Boolean value = cVar2.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…ION_CLOSED_ACTIVELY.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.Z;
        kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIV…E_LOCATION_EXPOSURE_COUNT");
        if (kotlin.jvm.internal.l.a(((Number) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 3) > 0) {
            return false;
        }
        return z;
    }

    private final void a(Context context, String str) {
        int i;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.U;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…EVIEW_LOCATION_SHOW_STATE");
        int hashCode = str.hashCode();
        if (hashCode == 3417674) {
            if (str.equals("open")) {
                i = 1;
                cVar.setValue(i);
                com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.Z;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIV…E_LOCATION_EXPOSURE_COUNT");
                cVar2.setValue(0);
                finishWithResult(a(context2, 1, kotlin.jvm.internal.l.a(str, "open")));
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Invalid parameter - value"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (hashCode == 94756344 && str.equals("close")) {
            i = 0;
            cVar.setValue(i);
            com.bytedance.android.livesdk.ao.c<Integer> cVar22 = com.bytedance.android.livesdk.ao.b.Z;
            kotlin.jvm.internal.l.b(cVar22, "LivePluginProperties.LIV…E_LOCATION_EXPOSURE_COUNT");
            cVar22.setValue(0);
            finishWithResult(a(context2, 1, kotlin.jvm.internal.l.a(str, "open")));
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Invalid parameter - value"), Throwable.class, "com.byted.broadcast.lite"));
    }

    private final JSONObject a(Context context, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.U;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…EVIEW_LOCATION_SHOW_STATE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        return new JSONObject(kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("code", Integer.valueOf(i)), kotlin.t.a("show", Integer.valueOf(z ? 1 : 0)), kotlin.t.a("isAuthorization", Integer.valueOf(com.bytedance.android.livesdk.ad.d.b(context2, "android.permission.ACCESS_FINE_LOCATION") ? 1 : 0)), kotlin.t.a("status", (num != null && num.intValue() == 1) ? "open" : "close")}));
    }

    /* compiled from: EndLiveLocationModelMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/EndLiveLocationModuleMethod$Params;", "", "type", "", "value", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.h$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: b, reason: from toString */
        @SerializedName("value")
        private final String value;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.type, params.type) && kotlin.jvm.internal.l.a(this.value, params.value);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.value;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Params(type=" + this.type + ", value=" + this.value + ")";
        }

        public final String getType() {
            return this.type;
        }

        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }
}
