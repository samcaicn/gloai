package com.bytedance.android.live.core.setting.v2.tools;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: SettingReportMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004J\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/tools/SettingReportMonitor;", "", "()V", "TAG", "", "TAG_GET_ALL", "TAG_MAIN", "TAG_SLADAR", "TAG_TEST", "TAG_TYPE", "TAG_VALUE", "TAG_VERIFY", "mTimeMap", "", "", "finishTimeMonitor", "", "tag", "getTimeMonitor", "(Ljava/lang/String;)Ljava/lang/Long;", "isPrint", "", NotificationCompat.CATEGORY_MESSAGE, "printELog", "e", "", "printLog", "startCostTimeMonitor", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingReportMonitor {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingReportMonitor f3543a = new SettingReportMonitor();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, Long> f3544b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private SettingReportMonitor() {
    }

    public final void a(String str) {
        l.d(str, "tag");
        f3544b.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void b(String str) {
        l.d(str, "tag");
        Long l = (Long) ZeusTransformUtils.preCheckCast(f3544b.get(str), Long.class, "com.byted.broadcast.lite");
        if (l != null) {
            long longValue = ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue();
            f3543a.a("_MAIN", str + " 耗时计时：" + (System.currentTimeMillis() - longValue));
        }
    }

    public final Long c(String str) {
        l.d(str, "tag");
        Long l = (Long) ZeusTransformUtils.preCheckCast(f3544b.get(str), Long.class, "com.byted.broadcast.lite");
        if (l == null) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue());
    }

    public final void d(String str) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        if (a(this, null, str, 1, null)) {
            LiveSettingOldContext.b("SettingReportMonitor", str);
        }
    }

    public final void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (b(str, str2)) {
            LiveSettingOldContext.b("SettingReportMonitor" + str, str2);
        }
    }

    public final void e(String str) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        LiveSettingOldContext.a("SettingReportMonitor_MAIN", str);
    }

    public final void a(Throwable th) {
        l.d(th, "e");
        LiveSettingOldContext.a("SettingReportMonitor_MAIN", th);
    }

    static /* synthetic */ boolean a(SettingReportMonitor settingReportMonitor, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "_MAIN";
        }
        return settingReportMonitor.b(str, str2);
    }

    private final boolean b(String str, String str2) {
        if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("keva_remote_config_setting_keys", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            return false;
        }
        return (l.a(str, "_VALUE") ^ true) || LiveSettingOldContext.b();
    }
}
