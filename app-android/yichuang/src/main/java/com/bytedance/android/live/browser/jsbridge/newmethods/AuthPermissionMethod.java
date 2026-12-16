package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: AuthPermissionMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0094\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod$Params;", "Lorg/json/JSONObject;", "()V", "PERMISSION_TYPE", "", "", "buildResult", "code", "", NotificationCompat.CATEGORY_STATUS, "", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "requestPermission", "permission", "Params", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AuthPermissionMethod extends com.bytedance.ies.web.jsbridge2.e<Params, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, String> f2983a = kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("location", "android.permission.ACCESS_FINE_LOCATION"), kotlin.t.a("writeStorage", "android.permission.WRITE_EXTERNAL_STORAGE")});

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String str = (String) ZeusTransformUtils.preCheckCast(this.f2983a.get(params.getType()), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Unsupported permission type"), Throwable.class, "com.byted.broadcast.lite"));
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(params.a().get("method"), String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(params.a().get("value"), String.class, "com.byted.broadcast.lite");
        if (str2 != null) {
            int hashCode = str2.hashCode();
            if (hashCode == 102230) {
                if (str2.equals("get")) {
                    finishWithResult(a(1, com.bytedance.android.livesdk.ad.d.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new String[]{str})));
                    return;
                }
            } else if (hashCode == 113762 && str2.equals("set")) {
                if (kotlin.jvm.internal.l.a(str3, "open")) {
                    a(gVar, str);
                    return;
                }
                return;
            }
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Unsupported permission operation"), Throwable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AuthPermissionMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"com/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod$requestPermission$1", "Lcom/bytedance/android/livesdk/permission/interfaces/IPermissionRequestListener;", "onPermissionDenied", "", "permissions", "", "", "([Ljava/lang/String;)V", "onPermissionGrant", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements com.bytedance.android.livesdk.ad.b.f {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f2987b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2988c;

        b(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
            this.f2987b = gVar;
            this.f2988c = str;
        }

        public void a(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
            this.f2987b.a("H5_authorizationChange", kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("code", 1), kotlin.t.a("type", this.f2988c), kotlin.t.a("isAuthorization", true)}));
            AuthPermissionMethod authPermissionMethod = AuthPermissionMethod.this;
            authPermissionMethod.finishWithResult(authPermissionMethod.a(1, true));
        }

        public void b(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
            this.f2987b.a("H5_authorizationChange", kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("code", 1), kotlin.t.a("type", this.f2988c), kotlin.t.a("isAuthorization", false)}));
            AuthPermissionMethod authPermissionMethod = AuthPermissionMethod.this;
            authPermissionMethod.finishWithResult(authPermissionMethod.a(1, false));
        }
    }

    private final void a(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
        }
        com.bytedance.android.livesdk.ad.f.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.ad.b.f) ZeusTransformUtils.preCheckCast(new b(gVar, str), com.bytedance.android.livesdk.ad.b.f.class, "com.byted.broadcast.lite"), new String[]{str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject a(int i, boolean z) {
        return new JSONObject(kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("code", Integer.valueOf(i)), kotlin.t.a("isAuthorization", Integer.valueOf(z ? 1 : 0))}));
    }

    /* compiled from: AuthPermissionMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod$Params;", "", "type", "", "args", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getArgs", "()Ljava/util/Map;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.d$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("args")
        private final Map<String, String> args;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.type, params.type) && kotlin.jvm.internal.l.a(this.args, params.args);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            Map<String, String> map = this.args;
            return hashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Params(type=" + this.type + ", args=" + this.args + ")";
        }

        public final String getType() {
            return this.type;
        }

        public final Map<String, String> a() {
            return this.args;
        }
    }
}
