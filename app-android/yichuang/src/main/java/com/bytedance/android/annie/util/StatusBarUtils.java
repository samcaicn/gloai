package com.bytedance.android.annie.util;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: StatusBarUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0006\u0010\u0018\u001a\u00020\rJ\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010!\u001a\u00020\u0004J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0006R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/bytedance/android/annie/util/StatusBarUtils;", "", "()V", "JUMP_FROM_LIVE_PLAY_ACTIVITY", "", "getJUMP_FROM_LIVE_PLAY_ACTIVITY", "()Z", "setJUMP_FROM_LIVE_PLAY_ACTIVITY", "(Z)V", "STATUS_BAR_ADAPT_ENABLE", "STATUS_BAR_ADAPT_ENABLE$annotations", "getSTATUS_BAR_ADAPT_ENABLE", "desiredTopSpaceHeight", "", "portraitStatusBarHeight", "getPortraitStatusBarHeight", "()I", "setPortraitStatusBarHeight", "(I)V", "createStatusBarView", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "color", "getDesiredTopSpaceHeight", "getStatusBarColor", "getStatusBarHeight", "context", "Landroid/content/Context;", "hideStatusBar", "", "hideStatusBarInternel", "hideStatusBarOnLollipop", "isStatusBarTransparent", "setColor", "setDesiredTopSpaceHeight", "i", "setStatusBarColor", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StatusBarUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final StatusBarUtils f1598a = new StatusBarUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f1599b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1600c;

    static {
        f1599b = Build.VERSION.SDK_INT >= 19;
    }

    private StatusBarUtils() {
    }

    public static final boolean a() {
        return f1599b;
    }

    public final void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            c(activity2);
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            l.b(window, "activity.window");
            View decorView = window.getDecorView();
            l.b(decorView, "decorView");
            decorView.setSystemUiVisibility(4);
            ActionBar actionBar = activity2.getActionBar();
            if (actionBar != null) {
                actionBar.hide();
                return;
            }
            return;
        }
        ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
    }

    private final void c(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
        b(activity2);
    }

    private final int d(Activity activity) {
        return ZeusTransformUtils.getResources((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(R.color.transparent);
    }

    public final void b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            l.b(window, "activity.window");
            window.setStatusBarColor(d(activity2));
        } else if (Build.VERSION.SDK_INT >= 19) {
            f1598a.a(activity2, d(activity2));
        }
    }

    public final int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        return resources.getDimensionPixelSize(ZeusTransformUtils.getIdentifier(resources, "status_bar_height", "dimen", "android", "com.byted.broadcast.lite"));
    }

    private final void a(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 19) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").addFlags(67108864);
            View b2 = b(activity2, i);
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            l.b(window, "activity.window");
            View decorView = window.getDecorView();
            if (decorView == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(decorView, ViewGroup.class, "com.byted.broadcast.lite")).addView(b2);
            View findViewById = activity2.findViewById(R.id.content);
            if (findViewById == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite");
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (childAt == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, "com.byted.broadcast.lite");
            viewGroup2.setFitsSystemWindows(true);
            viewGroup2.setClipToPadding(true);
        }
    }

    private final View b(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        View view = new View((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(-1, a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"))), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        view.setBackgroundColor(i);
        return view;
    }

    public final boolean b() {
        return f1600c;
    }
}
