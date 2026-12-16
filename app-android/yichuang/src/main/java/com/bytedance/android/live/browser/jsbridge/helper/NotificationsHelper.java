package com.bytedance.android.live.browser.jsbridge.helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.reflect.Reflect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: NotificationHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u001c\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/helper/NotificationsHelper;", "", "()V", "CHECK_OP_NO_THROW", "", NotificationsHelper.f, "STATE_CLOSE", "", "getSTATE_CLOSE", "()I", "STATE_OPEN", "getSTATE_OPEN", "STATE_UNKOWN", "getSTATE_UNKOWN", "areNotificationsEnabled", "context", "Landroid/content/Context;", "getOppoNotificationManagerIntent", "Landroid/content/Intent;", "getOppoNotificationManagerIntentV2", "isCallable", "", "intent", "isNotificationEnabled", "isNotificationEnabledInternal", "openNotificationSetting", "", "openPush", "showNotifyConfirm", "tryOpenAppInfo", "tryOpenNotificationSetting", "tryOpenSetting", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NotificationsHelper {

    /* renamed from: c, reason: collision with root package name */
    private static final int f2558c = 0;

    /* renamed from: a, reason: collision with root package name */
    public static final NotificationsHelper f2556a = new NotificationsHelper();

    /* renamed from: b, reason: collision with root package name */
    private static final int f2557b = -1;
    private static final int d = 1;
    private static final String e = e;
    private static final String e = e;
    private static final String f = f;
    private static final String f = f;

    private NotificationsHelper() {
    }

    public static final /* synthetic */ void a(NotificationsHelper notificationsHelper, Context context) {
        notificationsHelper.e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT <= 19) {
                if (d(context2) == d) {
                    z = true;
                }
            } else {
                z = NotificationManagerCompat.from(context2).areNotificationsEnabled();
            }
        } catch (Exception unused) {
        }
        return z;
    }

    private final int d(Context context) {
        int b2 = b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        if (b2 == 0) {
            return f2558c;
        }
        if (b2 == 1) {
            return d;
        }
        return f2557b;
    }

    public final int b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return -1;
        }
        try {
            Object systemService = context2.getSystemService("appops");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.app.AppOpsManager");
            }
            AppOpsManager appOpsManager = (AppOpsManager) ZeusTransformUtils.preCheckCast(systemService, AppOpsManager.class, "com.byted.broadcast.lite");
            ApplicationInfo applicationInfo = context2.getApplicationInfo();
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context3, "context.applicationContext");
            String packageName = context3.getPackageName();
            int i = applicationInfo.uid;
            Reflect on = Reflect.on(appOpsManager);
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(on.call(e, new Class[]{Integer.TYPE, Integer.TYPE, String.class}, new Object[]{(Integer) ZeusTransformUtils.preCheckCast(on.field(f, new Class[]{Integer.TYPE}).get(), Integer.class, "com.byted.broadcast.lite"), Integer.valueOf(i), packageName}).get(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                return 1;
            }
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    private final void e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || f(context2)) {
            return;
        }
        g(context2);
    }

    private final boolean f(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context2.getPackageName()));
            intent.addFlags(268435456);
            if (!a(intent, context2)) {
                return false;
            }
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean g(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_SETTINGS");
            intent.addFlags(268435456);
            if (!a(intent, context2)) {
                return false;
            }
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean a(Intent intent, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || intent == null) {
            return false;
        }
        List<ResolveInfo> queryIntentActivities = context2.getPackageManager().queryIntentActivities(intent, 65536);
        l.b(queryIntentActivities, "context.packageManager.q…nager.MATCH_DEFAULT_ONLY)");
        return queryIntentActivities != null && queryIntentActivities.size() > 0;
    }

    public final void c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        try {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(context2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
                new AlertDialog.Builder(context2).setTitle(ZeusTransformUtils.mapRes(R.string.ttlive_settings_push_notifications_popup, "string", "ttlive_settings_push_notifications_popup")).setMessage(ZeusTransformUtils.mapRes(R.string.ttlive_settings_push_notifications_popup_tips, "string", "ttlive_settings_push_notifications_popup_tips")).setPositiveButton(ZeusTransformUtils.mapRes(R.string.ttlive_settings_push_notifications_popup_confirm, "string", "ttlive_settings_push_notifications_popup_confirm"), onClickListener).setNegativeButton(ZeusTransformUtils.mapRes(R.string.ttlive_settings_push_notifications_popup_cancel, "string", "ttlive_settings_push_notifications_popup_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(a.f2559a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).create().show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: NotificationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2560a;

        b(Context context) {
            this.f2560a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            try {
                NotificationsHelper.a(NotificationsHelper.f2556a, this.f2560a);
            } catch (Exception unused) {
                ZeusTransformUtils.startActivity(this.f2560a, new Intent("android.settings.SETTINGS"), "com.byted.broadcast.lite");
            }
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
        }
    }

    /* compiled from: NotificationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2559a = new a();

        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }
}
