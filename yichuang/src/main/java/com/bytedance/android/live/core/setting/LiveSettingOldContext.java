package com.bytedance.android.live.core.setting;

import android.app.Application;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.setting.LiveAppContextHelper;
import com.bytedance.android.live.setting.LiveSettingManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* compiled from: LiveSettingOldContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007J&\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0012H\u0007J.\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0007J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/core/setting/LiveSettingOldContext;", "", "()V", "liveInitOldDepend", "Lcom/bytedance/android/live/core/setting/ILiveSettingInitOldDepend;", "e", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "ensureNotReachHere", "logType", "getApplication", "Landroid/app/Application;", "i", "isLocalTest", "", "isSettingDebug", "monitorEvent", "serviceName", "category", "Lorg/json/JSONObject;", "metric", "extraLog", "setInitDepend", "depend", "w", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSettingOldContext {

    /* renamed from: a, reason: collision with root package name */
    public static ILiveSettingInitOldDepend f3567a;

    /* renamed from: b, reason: collision with root package name */
    public static final LiveSettingOldContext f3568b = new LiveSettingOldContext();

    private LiveSettingOldContext() {
    }

    @JvmStatic
    public static final boolean a() {
        if (LiveSettingManager.f4305a.c()) {
            return LiveSettingManager.f4305a.d();
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            return iLiveSettingInitOldDepend.b();
        }
        return false;
    }

    @JvmStatic
    public static final void a(String str, Throwable th) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(th, "e");
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.a(str, th);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.a(str, th);
        }
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.b(str, str2);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.a(str, str2);
        }
    }

    @JvmStatic
    public static final void a(String str, String str2, Throwable th) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(th, "throwable");
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.a(str, str2, th);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.a(str, str2, th);
        }
    }

    @JvmStatic
    public static final void b(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.a(str, str2);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.b(str, str2);
        }
    }

    @JvmStatic
    public static final boolean b() {
        if (LiveSettingManager.f4305a.c()) {
            return LiveSettingManager.f4305a.a();
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        return iLiveSettingInitOldDepend != null && iLiveSettingInitOldDepend.c();
    }

    @JvmStatic
    public static final Application c() {
        if (LiveSettingManager.f4305a.c()) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveAppContextHelper.f4302a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, Application.class) ? context : null, Application.class, "com.byted.broadcast.lite");
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iLiveSettingInitOldDepend.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @JvmStatic
    public static final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        kotlin.jvm.internal.l.d(str, "serviceName");
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.a(str, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.a(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    @JvmStatic
    public static final void c(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.c(str, str2);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.c(str, str2);
        }
    }

    @JvmStatic
    public static final void a(String str, Throwable th, String str2) {
        if (LiveSettingManager.f4305a.c()) {
            LiveSettingManager.f4305a.a(str, th, str2);
            return;
        }
        ILiveSettingInitOldDepend iLiveSettingInitOldDepend = f3567a;
        if (iLiveSettingInitOldDepend != null) {
            iLiveSettingInitOldDepend.a(str, th, str2);
        }
    }
}
