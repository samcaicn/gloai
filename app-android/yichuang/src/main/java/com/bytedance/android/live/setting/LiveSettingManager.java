package com.bytedance.android.live.setting;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveSettingManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ$\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0004J,\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010\u001d\u001a\u00020\bJ\u0010\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\u0016\u0010 \u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/setting/LiveSettingManager;", "", "()V", "isLocalTest", "", "mLiveSettingDepend", "Lcom/bytedance/android/live/setting/ILiveSettingDepend;", "mOptConfig", "Lcom/bytedance/android/live/core/setting/v2/helper/SettingOptConfig$NewOptConfig;", "e", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "ensureNotReachHere", "logType", "getContext", "Landroid/content/Context;", "i", "isSettingDebug", "isUseNewApi", "monitorEvent", "serviceName", "category", "Lorg/json/JSONObject;", "metric", "extraLog", "optConfig", "setLiveSettingDepend", "liveSettingDepend", "w", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.k.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSettingManager {

    /* renamed from: b, reason: collision with root package name */
    private static ILiveSettingDepend f4306b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f4307c;

    /* renamed from: a, reason: collision with root package name */
    public static final LiveSettingManager f4305a = new LiveSettingManager();
    private static SettingOptConfig.a d = new SettingOptConfig.a(false, false, false, false, false, 31, null);

    private LiveSettingManager() {
    }

    public final void a(ILiveSettingDepend iLiveSettingDepend) {
        SettingOptConfig.a aVar;
        ILiveSettingDepend iLiveSettingDepend2 = (ILiveSettingDepend) ZeusTransformUtils.wrapperContextForParams(iLiveSettingDepend, ILiveSettingDepend.class, "com.byted.broadcast.lite");
        f4306b = iLiveSettingDepend2;
        f4307c = iLiveSettingDepend2 != null ? iLiveSettingDepend2.a() : false;
        ILiveSettingDepend iLiveSettingDepend3 = f4306b;
        if (iLiveSettingDepend3 == null || (aVar = iLiveSettingDepend3.b()) == null) {
            aVar = new SettingOptConfig.a(false, false, false, false, false, 31, null);
        }
        d = aVar;
    }

    public final Context getContext() {
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iLiveSettingDepend.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final boolean a() {
        return f4307c;
    }

    public final SettingOptConfig.a b() {
        return d;
    }

    public final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        l.d(str, "serviceName");
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.a(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public final void a(String str, String str2) {
        l.d(str, "tag");
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.a(str, str2);
        }
    }

    public final void b(String str, String str2) {
        l.d(str, "tag");
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.b(str, str2);
        }
    }

    public final void a(String str, Throwable th) {
        l.d(str, "tag");
        l.d(th, "throwable");
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.a(str, th);
        }
    }

    public final void a(String str, String str2, Throwable th) {
        l.d(str, "tag");
        l.d(th, "throwable");
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.a(str, str2, th);
        }
    }

    public final void c(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.c(str, str2);
        }
    }

    public final boolean c() {
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            return iLiveSettingDepend.c();
        }
        return false;
    }

    public final void a(String str, Throwable th, String str2) {
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            iLiveSettingDepend.a(str, th, str2);
        }
    }

    public final boolean d() {
        ILiveSettingDepend iLiveSettingDepend = f4306b;
        if (iLiveSettingDepend != null) {
            return iLiveSettingDepend.d();
        }
        return false;
    }
}
