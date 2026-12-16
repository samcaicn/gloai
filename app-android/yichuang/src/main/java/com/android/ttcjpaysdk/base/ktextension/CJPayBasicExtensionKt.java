package com.android.ttcjpaysdk.base.ktextension;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CJPayBasicExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0007"}, d2 = {"dip2px", "", "", "context", "Landroid/content/Context;", "dip2pxF", "px2dip", "base-context_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayBasicExtensionKt {
    public static final int dip2px(float f, Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 0;
        }
        return (int) ((f * displayMetrics.density) + 0.5f);
    }

    public static final float dip2pxF(float f, Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 0.0f;
        }
        return (f * displayMetrics.density) + 0.5f;
    }

    public static final int px2dip(float f, Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 0;
        }
        return (int) ((f / displayMetrics.density) + 0.5f);
    }
}
