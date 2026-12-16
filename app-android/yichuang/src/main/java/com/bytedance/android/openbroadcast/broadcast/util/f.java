package com.bytedance.android.openbroadcast.broadcast.util;

import android.app.Activity;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.activity.GenerateProxyActivity;
import com.volcengine.zeus.wrapper.GenerateActivityWrapper;
import com.volcengine.zeus.wrapper.GenerateFragmentActivityWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ZeusPluginUtils.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0003¨\u0006\u0004"}, d2 = {"unWrapActivity", "Landroid/app/Activity;", "unWrapContext", "Landroid/content/Context;", "ds_broadcast_plugin_release"}, k = 2, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class f {
    public static final Activity a(Activity activity) {
        Activity activity2;
        l.e(activity, "<this>");
        if (activity instanceof GenerateFragmentActivityWrapper) {
            activity2 = (Activity) ((GenerateFragmentActivityWrapper) activity).mOriginActivity;
        } else if (activity instanceof GenerateActivityWrapper) {
            activity2 = ((GenerateActivityWrapper) activity).mOriginActivity;
        } else {
            if (!(activity instanceof GenerateProxyActivity)) {
                return activity;
            }
            activity2 = ((GenerateProxyActivity) activity).mTargetActivity;
        }
        return activity2 == null ? activity : activity2;
    }
}
