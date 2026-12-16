package com.ss.android.ugc.effectmanager.common.logger;

import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: EPLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0007J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0007J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0007J$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0007J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\nH\u0007J\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/ss/android/ugc/effectmanager/common/logger/EPLog;", "", "()V", "sEnableLog", "", "getSEnableLog", "()Z", "setSEnableLog", "(Z)V", "sLogger", "Lcom/ss/android/ugc/effectmanager/common/logger/ILogger;", "sdkTag", "", "addSDKTagString", "", "tagStr", "d", "tag", "msg", "e", "t", "", "getSDKTag", "i", "setEnableLog", "enable", "setLogger", "logger", DownloadFileUtils.MODE_WRITE, "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.common.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EPLog {
    public static final EPLog a = new EPLog();
    private static ILogger b = (ILogger) ZeusTransformUtils.preCheckCast(DefaultLogger.a, ILogger.class, "com.byted.broadcast.lite");
    private static boolean c = true;

    /* renamed from: d, reason: collision with root package name */
    private static String f315d = "EffectPlatform";

    private EPLog() {
    }

    public final boolean a() {
        return c;
    }

    @JvmStatic
    public static final void a(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        b.a(a.a(tag) + "  " + msg);
    }

    @JvmStatic
    public static final void b(String tag, String str) {
        l.d(tag, "tag");
        b.a(a.a(tag) + "  " + str, null);
    }

    @JvmStatic
    public static final void a(String tag, String str, Throwable th) {
        l.d(tag, "tag");
        b.a(a.a(tag) + "  " + str, th);
    }

    private final String a(String str) {
        return '[' + f315d + '#' + str + "]:";
    }
}
