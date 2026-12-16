package com.bytedance.android.logsdk.report;

import com.bytedance.android.logsdk.report.api.ITTLog;
import com.bytedance.android.logsdk.report.impl.DefaultLogImp;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: TTLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\"\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u001a\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/logsdk/report/TTLog;", "", "()V", "isDebug", "", "isLocalTest", "logImp", "Lcom/bytedance/android/logsdk/report/api/ITTLog;", "d", "", "tag", "", "msg", "e", "throwable", "", "i", "setDebug", "value", "setLocalTest", "setLogImp", "imp", "v", "w", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TTLog {
    public static final TTLog a = new TTLog();
    private static ITTLog b = (ITTLog) ZeusTransformUtils.preCheckCast(new DefaultLogImp(), ITTLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static boolean c;

    private TTLog() {
    }

    @JvmStatic
    public static final boolean a() {
        return c;
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        l.d(str, "tag");
        ITTLog iTTLog = b;
        if (iTTLog != null) {
            if (str2 == null) {
                str2 = "";
            }
            iTTLog.a(str, str2);
        }
    }

    @JvmStatic
    public static final void b(String str, String str2) {
        l.d(str, "tag");
        ITTLog iTTLog = b;
        if (iTTLog != null) {
            if (str2 == null) {
                str2 = "";
            }
            iTTLog.b(str, str2);
        }
    }

    @JvmStatic
    public static final void c(String str, String str2) {
        l.d(str, "tag");
        ITTLog iTTLog = b;
        if (iTTLog != null) {
            if (str2 == null) {
                str2 = "";
            }
            iTTLog.c(str, str2);
        }
    }

    @JvmStatic
    public static final void d(String tag, String msg) {
        l.d(tag, "tag");
        ITTLog iTTLog = b;
        if (iTTLog != null) {
            if (msg == null) {
                msg = "";
            }
            iTTLog.d(tag, msg);
        }
    }

    @JvmStatic
    public static final void e(String tag, String msg) {
        l.d(tag, "tag");
        ITTLog iTTLog = b;
        if (iTTLog != null) {
            if (msg == null) {
                msg = "";
            }
            iTTLog.e(tag, msg);
        }
    }
}
