package com.bytedance.android.live.liveinteract.multianchor.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.Window;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.b_.b;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;

/* compiled from: TransferUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u001e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005\u001a\u0006\u0010\t\u001a\u00020\n\u001a\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005¨\u0006\u0016"}, d2 = {"getAppContentHeight", "", "context", "Landroid/content/Context;", "isPortrait", "", "statusPlaceHolderH", "getAppContentHeightCompact", "inLiveRoom", "getDeviceType", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;", "getRatioHeight", "toWidth", "ratioWH", "", "(ILjava/lang/Float;)Ljava/lang/Integer;", "getRatioWidth", "toHeight", "isStatusBarShown", "needMovePlayer4StatusBar", "isStatusShown", "needMovePlayer4StatusBarCompact", "liveinteract-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class i {
    public static final int a(Context context, boolean z, boolean z2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        return a(context2, z, z2 ? aq.a() : 0);
    }

    public static final int a(Context context, boolean z, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        int a2 = an.a();
        int a3 = aq.a(context2);
        return !aq.f3611a ? a2 - a3 : (a(context2) && z) ? (i != 0 || a.b()) ? a2 - a3 : a2 : a2;
    }

    public static final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            return false;
        }
        l.b(activity, "ContextUtil.contextToAct…(context) ?: return false");
        Window window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite");
        l.b(window, "activity.window");
        return (window.getAttributes().flags & 1024) == 0;
    }

    public static final boolean a(boolean z, boolean z2, boolean z3) {
        return a(z, z2, z3 ? aq.a() : 0);
    }

    public static final boolean a(boolean z, boolean z2, int i) {
        return aq.f3611a && z2 && z && i == 0;
    }

    public static final DeviceType a() {
        Resources resources = an.getResources();
        l.b(resources, "ResUtil.getResources()");
        Configuration configuration = resources.getConfiguration();
        if (a.b()) {
            return DeviceType.PAD;
        }
        if (b.b()) {
            if (b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), configuration) == 0) {
                return DeviceType.FOLD_FULL;
            }
            int coerceAtMost = RangesKt.coerceAtMost(an.b(), an.a());
            if (RangesKt.coerceAtLeast(an.b(), an.a()) != 0 && coerceAtMost / r1 > 0.75d) {
                return DeviceType.FOLD_FULL;
            }
        }
        return DeviceType.NORMAL_MOBILE;
    }

    public static final Integer a(int i, Float f) {
        if (f == null || glide.floatValue() <= 0.0f || i == 0) {
            return null;
        }
        return Integer.valueOf((int) (i / glide.floatValue()));
    }

    public static final Integer b(int i, Float f) {
        if (f == null || glide.floatValue() <= 0.0f || i == 0) {
            return null;
        }
        return Integer.valueOf((int) (i * glide.floatValue()));
    }
}
