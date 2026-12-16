package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CloseOpenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0096\u0002J\u001a\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CloseOpenMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "", "activity", "Landroid/app/Activity;", "fragment", "Landroidx/fragment/app/DialogFragment;", "(Landroid/app/Activity;Landroid/support/v4/app/DialogFragment;)V", "closeByContext", "", "closeContainerById", "", "closeContainerId", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "openNewSchema", "schema", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CloseOpenMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private DialogFragment f3026a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f3027b;

    /* JADX WARN: Multi-variable type inference failed */
    public CloseOpenMethod() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CloseOpenMethod(Activity activity, DialogFragment dialogFragment) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.f3026a = dialogFragment;
        this.f3027b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
    }

    public /* synthetic */ CloseOpenMethod(Activity activity, DialogFragment dialogFragment, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Activity) ZeusTransformUtils.preCheckCast((Object) null, Activity.class, "com.byted.broadcast.lite") : (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite") : dialogFragment);
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("containerID");
        String optString2 = jSONObject.optString("schema");
        if (!b(optString)) {
            b();
        }
        a(gVar, optString2);
        return null;
    }

    private final void b() {
        DialogFragment dialogFragment = this.f3026a;
        if (dialogFragment != null) {
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        Activity activity = this.f3027b;
        if (activity == null) {
            com.bytedance.ies.web.jsbridge2.f.terminate();
        } else if (activity != null) {
            activity.finish();
        }
    }

    private final boolean b(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        HybridContainerManager hybridContainerManager = HybridContainerManager.f2404a;
        if (str == null) {
            kotlin.jvm.internal.l.a();
        }
        if (hybridContainerManager.b(str)) {
            return true;
        }
        com.bytedance.ies.web.jsbridge2.f.terminate("containerID is invalid");
        return true;
    }

    private final void a(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
        ILiveService liveService;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            com.bytedance.ies.web.jsbridge2.f.terminate("schema is null");
        }
        if (str == null || (liveService = TTLiveService.getLiveService()) == null) {
            return;
        }
        liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(str));
    }
}
