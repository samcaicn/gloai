package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.bridge.method.abs.AbsGetAppInfoMethod;
import com.bytedance.android.annie.bridge.method.abs.GetAppInfoResultModel;
import com.bytedance.android.annie.config.CommonConfig;
import com.bytedance.common.utility.NetworkUtils;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.o;

/* compiled from: GetAppInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/GetAppInfoMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsGetAppInfoMethod;", "Lcom/google/gson/JsonObject;", "Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetAppInfoMethod extends AbsGetAppInfoMethod<JsonObject, GetAppInfoResultModel> {
    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        CommonConfig a2;
        CommonConfig a3;
        kotlin.jvm.internal.l.d(jsonObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        GetAppInfoResultModel getAppInfoResultModel = new GetAppInfoResultModel();
        AnnieEnv annieEnv = AnnieEnv.f1249c;
        String str = null;
        getAppInfoResultModel.setAppID(String.valueOf(((annieEnv == null || (a3 = annieEnv.a()) == null) ? null : Integer.valueOf(a3.getE())).intValue()));
        String str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        try {
            o.a aVar = kotlin.o.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context.context");
            PackageManager packageManager = context.getPackageManager();
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context2, "context.context");
            str2 = packageManager.getPackageInfo(context2.getPackageName(), 0).versionName;
            kotlin.o.f(kotlin.ab.a);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            kotlin.o.f(kotlin.p.a(th));
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            AnnieEnv annieEnv2 = AnnieEnv.f1249c;
            if (annieEnv2 != null && (a2 = annieEnv2.a()) != null) {
                str = a2.getF();
            }
            str2 = str;
        }
        getAppInfoResultModel.setAppVersion(str2);
        try {
            o.a aVar3 = kotlin.o.a;
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context3, "context.context");
            getAppInfoResultModel.setNetworkType(NetworkUtils.getNetworkAccessType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context3.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
            kotlin.o.f(kotlin.ab.a);
        } catch (Throwable th2) {
            o.a aVar4 = kotlin.o.a;
            kotlin.o.f(kotlin.p.a(th2));
        }
        getAppInfoResultModel.setMsg("SUCCESS");
        getAppInfoResultModel.setCode((Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
        finishWithResult(getAppInfoResultModel);
    }
}
