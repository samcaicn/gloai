package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: LiveActivityHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016R(\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LiveActivityHelper;", "", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "enterFromToB", "", "getEnterFromToB", "()Ljava/lang/String;", "setEnterFromToB", "(Ljava/lang/String;)V", "liveRoomFragmentCount", "", "mActivity", "Ljava/lang/ref/WeakReference;", "updateLiveRoomFragmentCount", "", "isDestroy", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.LiveActivityHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveActivityHelper {
    private static WeakReference<Activity> b;
    private static int c;
    public static final LiveActivityHelper a = new LiveActivityHelper();
    private static String d = "";

    private LiveActivityHelper() {
    }

    public final Activity getActivity() {
        WeakReference<Activity> weakReference = b;
        if (weakReference != null) {
            return (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public final void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null) {
            b = new WeakReference<>(activity2);
        }
    }

    public final String a() {
        return d;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        d = str;
    }

    public final void a(boolean z) {
        if (z) {
            c--;
        } else {
            c++;
        }
        if (z && c == 0) {
            d = "";
        }
    }
}
