package com.android.ttcjpaysdk.base.ui.Utils;

import android.app.Activity;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: KtExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a#\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u000f\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\u0002H\u0086\b¨\u0006\b"}, d2 = {"ifAlive", "", "Landroid/content/Context;", "action", "Lkotlin/Function1;", "Landroid/app/Activity;", "isAlive", "", "base-ui_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class KtExtensionKt {
    public static final boolean isAlive(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return ZeusTransformUtils.instanceOf(context2, Activity.class) && !((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).isFinishing();
    }

    public static final void ifAlive(Context context, Function1<? super Activity, ab> function1) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "action");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
            return;
        }
        function12.invoke(context2);
    }
}
