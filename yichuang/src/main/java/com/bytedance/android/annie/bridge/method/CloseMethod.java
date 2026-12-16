package com.bytedance.android.annie.bridge.method;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.bridge.method.CloseResModel;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.annie.c.fragment.AnnieFragmentManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CloseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0019\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0094\u0002J\b\u0010\u0011\u001a\u00020\rH\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/CloseMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "fragment", "Landroidx/fragment/app/DialogFragment;", "(Landroid/support/v4/app/DialogFragment;)V", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "mActivity", "mDialogFragment", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CloseMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private Activity f1125a;

    /* renamed from: b, reason: collision with root package name */
    private DialogFragment f1126b;

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public CloseMethod(DialogFragment dialogFragment) {
        kotlin.jvm.internal.l.d(dialogFragment, "fragment");
        this.f1126b = dialogFragment;
    }

    public CloseMethod(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        this.f1125a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        FragmentActivity fragmentActivity;
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("containerID");
        JSONArray optJSONArray = jSONObject.optJSONArray("containerIDs");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || kotlin.e.n.a(charSequence)) && (optJSONArray == null || optJSONArray.length() == 0)) {
            Activity activity = this.f1125a;
            if (activity != null) {
                activity.finish();
                CloseResModel closeResModel = new CloseResModel();
                closeResModel.a(CloseResModel.a.Success);
                closeResModel.a("Success");
                finishWithResult(closeResModel);
                return;
            }
            DialogFragment dialogFragment = this.f1126b;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
                CloseResModel closeResModel2 = new CloseResModel();
                closeResModel2.a(CloseResModel.a.Success);
                closeResModel2.a("Success");
                finishWithResult(closeResModel2);
                return;
            }
        }
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = optJSONArray.getString(i);
                if (!AnnieFragmentManager.a(string)) {
                    kotlin.jvm.internal.l.b(string, "containerId");
                    list.add(string);
                } else {
                    kotlin.jvm.internal.l.b(string, "containerId");
                    WeakReference<AnnieFragment> b2 = AnnieFragmentManager.b(string);
                    AnnieFragment annieFragment = b2 != null ? (AnnieFragment) ZeusTransformUtils.preCheckCast(b2.get(), AnnieFragment.class, "com.byted.broadcast.lite") : null;
                    if (annieFragment != null && (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(annieFragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                        fragmentActivity.finish();
                    }
                }
                if (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                    CloseResModel closeResModel3 = new CloseResModel();
                    closeResModel3.a(CloseResModel.a.Failed);
                    closeResModel3.a("multi ContainerId " + list + " is not matched");
                    finishWithResult(closeResModel3);
                    return;
                }
            }
        } else if (!AnnieFragmentManager.a(optString)) {
            CloseResModel closeResModel4 = new CloseResModel();
            closeResModel4.a(CloseResModel.a.Failed);
            closeResModel4.a("single ContainerId " + optString + " is not matched");
            finishWithResult(closeResModel4);
            return;
        }
        CloseResModel closeResModel5 = new CloseResModel();
        closeResModel5.a(CloseResModel.a.Success);
        closeResModel5.a("Success");
        finishWithResult(closeResModel5);
    }
}
