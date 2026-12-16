package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.o;
import org.json.JSONObject;

/* compiled from: CallPhoneMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0014J\u001c\u0010\u000e\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CallPhoneMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "isAirModeOn", "", "Landroid/content/Context;", "onTerminate", "startPhoneScreen", "num", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CallPhoneMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            finishWithFailure();
            return;
        }
        Object systemService = activity.getSystemService("phone");
        if (!ZeusTransformUtils.instanceOf(systemService, TelephonyManager.class)) {
            systemService = null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(systemService, TelephonyManager.class, "com.byted.broadcast.lite");
        if (telephonyManager != null && 1 == telephonyManager.getSimState()) {
            finishWithFailure();
            return;
        }
        if (a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"))) {
            finishWithFailure();
            return;
        }
        String string = jSONObject.getString("phone_number");
        try {
            o.a aVar = kotlin.o.a;
            a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), string);
            finishWithSuccess();
            kotlin.o.f(kotlin.ab.a);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            kotlin.o.f(kotlin.p.a(th));
        }
    }

    private final void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
            if (!ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                intent.setFlags(268435456);
            }
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean a(Context context) {
        return Settings.System.getInt(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getContentResolver(), "airplane_mode_on", 0) == 1;
    }
}
