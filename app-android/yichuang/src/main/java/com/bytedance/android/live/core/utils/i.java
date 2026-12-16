package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ContextUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i {
    public static Activity a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
            return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public static FragmentActivity b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
