package com.bytedance.android.annie.bridge.method;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.c.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.service.scheme.AnnieSchemeHandlerService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CloseAndOpenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0096\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/CloseAndOpenMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "", "fragment", "Landroidx/fragment/app/DialogFragment;", "(Landroid/support/v4/app/DialogFragment;)V", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "mActivity", "mFragment", "closeContainerById", "", "closeContainerId", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "openNewSchema", "", "schema", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CloseAndOpenMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private Activity f1123a;

    /* renamed from: b, reason: collision with root package name */
    private DialogFragment f1124b;

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public CloseAndOpenMethod(DialogFragment dialogFragment) {
        kotlin.jvm.internal.l.d(dialogFragment, "fragment");
        this.f1124b = dialogFragment;
    }

    public CloseAndOpenMethod(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        this.f1123a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("containerID");
        String optString2 = jSONObject.optString("schema");
        if (!b(optString)) {
            Activity activity = this.f1123a;
            if (activity == null) {
                DialogFragment dialogFragment = this.f1124b;
                if (dialogFragment == null) {
                    com.bytedance.ies.web.jsbridge2.f.terminate();
                } else if (dialogFragment != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
            } else if (activity != null) {
                activity.finish();
            }
        }
        a(gVar, optString2);
        return null;
    }

    private final boolean b(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return false;
        }
        if (!AnnieFragmentManager.a(str)) {
            com.bytedance.ies.web.jsbridge2.f.terminate("containerID is invalid");
        }
        return true;
    }

    private final void a(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
        Boolean bool;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            com.bytedance.ies.web.jsbridge2.f.terminate("schema is null");
        }
        if (str != null) {
            AnnieSchemeHandlerService annieSchemeHandlerService = AnnieSchemeHandlerService.f1876a;
            if (annieSchemeHandlerService != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context.context");
                Uri parse = Uri.parse(str);
                kotlin.jvm.internal.l.b(parse, "Uri.parse(schema)");
                bool = Boolean.valueOf(annieSchemeHandlerService.a(context, parse));
            } else {
                bool = null;
            }
            bool.booleanValue();
        }
    }
}
