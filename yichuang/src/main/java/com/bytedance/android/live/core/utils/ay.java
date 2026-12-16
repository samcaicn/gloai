package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: UtilityKotlinExtentions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¸\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u000e\b\u0004\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0086\b\u001a=\u0010\"\u001a\u00020#\"\u0004\b\u0000\u0010$2*\u0010%\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002H$0'0&\"\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002H$0'¢\u0006\u0002\u0010)\u001a%\u0010*\u001a\u00020 \"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H+0\u001fH\u0086\b\u001a4\u0010-\u001a\u00020 2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0007\u001a$\u00103\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u00104\u001a\u00020/2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u001a6\u00103\u001a\u000e\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u00020 05\"\u0004\b\u0000\u0010+2\b\b\u0002\u00104\u001a\u00020/2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u00020 05\u001aH\u00103\u001a\u0014\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020 06\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u001082\b\b\u0002\u00104\u001a\u00020/2\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020 06\u001a$\u00109\u001a\u00020:*\u00020:2\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'0;\u001a\u001e\u00109\u001a\u00020:*\u00020:2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0=\u001a\u0012\u0010>\u001a\u00020:*\u00020:2\u0006\u0010?\u001a\u00020@\u001a\u0012\u0010>\u001a\u00020:*\u00020:2\u0006\u0010A\u001a\u00020(\u001a4\u0010B\u001a\u00020 \"\u0004\b\u0000\u0010+*\u0002H+2\u001d\u0010C\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H+0D\u0012\u0004\u0012\u00020 05¢\u0006\u0002\bE¢\u0006\u0002\u0010F\u001a+\u0010G\u001a\u00020 \"\u0004\b\u0000\u0010H*\b\u0012\u0004\u0012\u0002HH0I2\u0006\u0010J\u001a\u0002HH2\u0006\u0010K\u001a\u00020\u001b¢\u0006\u0002\u0010L\u001a\u0012\u0010M\u001a\u00020 *\u00020\u00042\u0006\u0010N\u001a\u00020/\u001a\u0012\u0010O\u001a\u00020 *\u00020\u00042\u0006\u0010N\u001a\u00020/\u001a\u0016\u0010P\u001a\u0004\u0018\u00010Q*\u00020R2\b\b\u0001\u0010S\u001a\u00020\f\u001a\u001c\u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'0U*\u00020@\u001a#\u0010V\u001a\u00020\u001b*\u00020W2\u0012\u0010X\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0&\"\u00020W¢\u0006\u0002\u0010Y\u001a3\u0010\"\u001a\u0004\u0018\u0001H+\"\u0004\b\u0000\u0010+*\u00020(2\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u0002H+05¢\u0006\u0002\bEH\u0086\b¢\u0006\u0002\u0010Z\u001a\f\u0010[\u001a\u0004\u0018\u00010\u0005*\u00020\u0004\u001a;\u0010\\\u001a\u00020:*\u00020:2*\u0010%\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'0&\"\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\u0010]\u001a$\u0010\\\u001a\u00020:*\u00020:2\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'0U\u001a\u001e\u0010\\\u001a\u00020:*\u00020:2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0=\u001a\n\u0010^\u001a\u00020 *\u00020\u0004\u001a\n\u0010_\u001a\u00020 *\u00020\u0004\u001a\u0012\u0010`\u001a\u00020 *\u00020\u00042\u0006\u0010a\u001a\u00020\u001b\u001a\n\u0010b\u001a\u00020 *\u00020\u0004\u001a\f\u0010c\u001a\u00020 *\u0004\u0018\u00010\u0004\u001a\n\u0010d\u001a\u00020(*\u00020\u001b\u001a*\u0010e\u001a\u00020\u001b\"\u0004\b\u0000\u0010+*\b\u0012\u0004\u0012\u0002H+0D2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u00020 05\u001a\u0012\u0010f\u001a\u00020 *\u00020\u00042\u0006\u0010g\u001a\u00020\u001b\u001a\u0012\u0010h\u001a\u00020 *\u00020\u00042\u0006\u0010g\u001a\u00020\u001b\u001a\u001b\u0010i\u001a\b\u0012\u0004\u0012\u0002H+0j\"\u0004\b\u0000\u0010+*\u0002H+¢\u0006\u0002\u0010k\"\u0010\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0002\n\u0000\"\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\b\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\b\u001a\u00020\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\n\u0010\r\"\u0015\u0010\u000e\u001a\u00020\f*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u000e\u001a\u00020\f*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011\"\u0015\u0010\u0012\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000b\"\u0015\u0010\u0012\u001a\u00020\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r\"\u0015\u0010\u0014\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b\"\u0015\u0010\u0014\u001a\u00020\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r\"\u0015\u0010\u0016\u001a\u00020\f*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010\"\u0015\u0010\u0016\u001a\u00020\f*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011\"\u0015\u0010\u0018\u001a\u00020\f*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011\"\u0015\u0010\u001a\u001a\u00020\f*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006l"}, d2 = {"uiHandler", "Landroid/os/Handler;", "children", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", "Landroid/view/ViewGroup;", "getChildren", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "dp", "", "getDp", "(F)F", "", "(I)F", "dpInt", "getDpInt", "(F)I", "(I)I", "px", "getPx", "sp", "getSp", "spInt", "getSpInt", "toColor", "getToColor", "toInt", "", "getToInt", "(Z)I", "callOnce", "Lkotlin/Function0;", "", "block", "json", "Lorg/json/JSONObject;", "V", "pairs", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Lorg/json/JSONObject;", "logConsumeTime", "T", "info", "runOnUIThread", "delayMs", "", "atFrontOfQueue", "post", "action", "throttle", "minInterval", "Lkotlin/Function1;", "Lkotlin/Function2;", "T1", "T2", "appendQueriesOf", "Landroid/net/Uri$Builder;", "", "map", "", "copyFrom", "uri", "Landroid/net/Uri;", "url", "doAsync", "task", "Lcom/bytedance/android/live/core/utils/AsyncContext;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "ensureItemExistence", "E", "", "item", "shouldExist", "(Ljava/util/Collection;Ljava/lang/Object;Z)V", "fadeIn", "duration", "fadeOut", "getDrawableCompat", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "id", "getQueriesList", "", "isAnyOf", "", "args", "(Ljava/lang/Object;[Ljava/lang/Object;)Z", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "parentView", "setQueriesOf", "(Landroid/net/Uri$Builder;[Lkotlin/Pair;)Landroid/net/Uri$Builder;", "setVisibilityGone", "setVisibilityInVisible", "setVisibilitySimple", "show", "setVisibilityVisible", "setVisibilityVisibleNullable", "toIntString", "uiThread", "visibleOrGone", "visible", "visibleOrInvisible", "weakRef", "Ljava/lang/ref/WeakReference;", "(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;", "livecore_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ay {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f3633a = new Handler(Looper.getMainLooper());

    public static final int a(boolean z) {
        return z ? 1 : 0;
    }

    public static final void a(Function0<kotlin.ab> function0) {
        a(0L, false, false, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), 7, null);
    }

    public static final float a(float f) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "TTLiveSDK.getContext()");
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "TTLiveSDK.getContext().applicationContext");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "TTLiveSDK.getContext().a…licationContext.resources");
        return (resources.getDisplayMetrics().density * f) + 0.5f;
    }

    public static final int b(float f) {
        return (int) a(f);
    }

    public static final float c(float f) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "TTLiveSDK.getContext()");
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "TTLiveSDK.getContext().applicationContext");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "TTLiveSDK.getContext().a…licationContext.resources");
        return (f / resources.getDisplayMetrics().density) + 0.5f;
    }

    public static final float a(int i) {
        return a(i);
    }

    public static final int b(int i) {
        return (int) a(i);
    }

    public static final void a(View view, boolean z) {
        kotlin.jvm.internal.l.d(view, "$this$visibleOrGone");
        view.setVisibility(z ? 0 : 8);
    }

    public static final void a(View view) {
        kotlin.jvm.internal.l.d(view, "$this$setVisibilityGone");
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void b(View view) {
        kotlin.jvm.internal.l.d(view, "$this$setVisibilityInVisible");
        UIUtils.setViewVisibility(view, 4);
    }

    public static final void c(View view) {
        kotlin.jvm.internal.l.d(view, "$this$setVisibilityVisible");
        UIUtils.setViewVisibility(view, 0);
    }

    public static final Drawable a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "$this$getDrawableCompat");
        return ContextCompat.getDrawable(context2, i);
    }

    public static /* synthetic */ void a(long j, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        a(j, z, z2, function02);
    }

    public static final void a(long j, boolean z, boolean z2, Function0<kotlin.ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "action");
        if (j <= 0) {
            if (kotlin.jvm.internal.l.a(Looper.myLooper(), Looper.getMainLooper()) && !z2) {
                function02.invoke();
                return;
            } else if (z) {
                f3633a.postAtTime((Runnable) ZeusTransformUtils.preCheckCast(new az(function02), Runnable.class, "com.byted.broadcast.lite"), 2L);
                return;
            } else {
                f3633a.post((Runnable) ZeusTransformUtils.preCheckCast(new az(function02), Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        f3633a.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new az(function02), Runnable.class, "com.byted.broadcast.lite"), j);
    }

    public static final boolean a(Object obj, Object... objArr) {
        kotlin.jvm.internal.l.d(obj, "$this$isAnyOf");
        kotlin.jvm.internal.l.d(objArr, "args");
        for (Object obj2 : objArr) {
            if (kotlin.jvm.internal.l.a(obj2, obj)) {
                return true;
            }
        }
        return false;
    }
}
