package com.bytedance.android.annie.c.dialog;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: DialogManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0007R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/container/dialog/DialogManager;", "", "()V", "mShowingDialog", "", "", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "dismissAllShowingDialog", "", "activity", "Landroid/app/Activity;", "registerShowDialog", "scheme", "dialog", "unregisterShowingDialog", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DialogManager {

    /* renamed from: a, reason: collision with root package name */
    public static final DialogManager f1273a = new DialogManager();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, HybridDialog> f1274b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private DialogManager() {
    }

    @JvmStatic
    public static final void a(String str, HybridDialog hybridDialog) {
        l.d(str, "scheme");
        l.d(hybridDialog, "dialog");
        Map<String, HybridDialog> map = f1274b;
        if (((HybridDialog) ZeusTransformUtils.preCheckCast(map.get(str), HybridDialog.class, "com.byted.broadcast.lite")) == null) {
            map.put(str, hybridDialog);
        } else {
            hybridDialog.dismissAllowingStateLoss();
        }
    }

    @JvmStatic
    public static final void a(HybridDialog hybridDialog) {
        l.d(hybridDialog, "dialog");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f1274b.keySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (l.a((HybridDialog) ZeusTransformUtils.preCheckCast(f1274b.get(str2), HybridDialog.class, "com.byted.broadcast.lite"), hybridDialog)) {
                str = str2;
            }
        }
        f1274b.remove(str);
    }

    @JvmStatic
    public static final void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f1274b.keySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            HybridDialog hybridDialog = (HybridDialog) ZeusTransformUtils.preCheckCast(f1274b.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), HybridDialog.class, "com.byted.broadcast.lite");
            if (activity2 != null) {
                if (l.a(hybridDialog != null ? (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hybridDialog.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite") : null, activity2)) {
                }
            }
            if (hybridDialog != null) {
                hybridDialog.dismissAllowingStateLoss();
            }
        }
        f1274b.clear();
    }
}
