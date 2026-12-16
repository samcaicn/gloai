package com.bytedance.ies.tools.prefetch;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LogUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u001a\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u001a\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/LogUtil;", "", "()V", "LOG_TAG", "", "logger", "Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;", "getLogger", "()Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;", "setLogger", "(Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;)V", "d", "", "message", "e", "throwable", "", "i", "w", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LogUtil {
    public static final LogUtil a = new LogUtil();
    private static IPrefetchLogger b = (IPrefetchLogger) ZeusTransformUtils.preCheckCast(new a(), IPrefetchLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private LogUtil() {
    }

    /* compiled from: LogUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/ies/tools/prefetch/LogUtil$logger$1", "Lcom/bytedance/ies/tools/prefetch/IPrefetchLogger;", "onLog", "", "level", "", "message", "", "throwable", "", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IPrefetchLogger {
        a() {
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
        public void a(int i, String str) {
            l.d(str, "message");
            if (i == 0) {
                Log.d("IESPrefetch", str);
                return;
            }
            if (i == 1) {
                Log.i("IESPrefetch", str);
            } else if (i == 2) {
                Log.w("IESPrefetch", str);
            } else {
                if (i != 3) {
                    return;
                }
                Log.e("IESPrefetch", str);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
        public void a(int i, String str, Throwable th) {
            l.d(str, "message");
            l.d(th, "throwable");
            if (i == 2) {
                Log.w("IESPrefetch", str, th);
            } else if (i == 3) {
                Log.e("IESPrefetch", str, th);
            }
            th.printStackTrace();
        }
    }

    public final void a(IPrefetchLogger iPrefetchLogger) {
        IPrefetchLogger iPrefetchLogger2 = (IPrefetchLogger) ZeusTransformUtils.wrapperContextForParams(iPrefetchLogger, IPrefetchLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iPrefetchLogger2, "<set-?>");
        b = iPrefetchLogger2;
    }

    public final void a(String str) {
        l.d(str, "message");
        b.a(1, str);
    }

    public final void b(String str) {
        l.d(str, "message");
        b.a(0, str);
    }

    public static /* synthetic */ void a(LogUtil logUtil, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        logUtil.a(str, th);
    }

    public final void a(String str, Throwable th) {
        l.d(str, "message");
        if (th == null) {
            b.a(2, str);
        } else {
            b.a(2, str, th);
        }
    }

    public static /* synthetic */ void b(LogUtil logUtil, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        logUtil.b(str, th);
    }

    public final void b(String str, Throwable th) {
        l.d(str, "message");
        if (th == null) {
            b.a(3, str);
        } else {
            b.a(3, str, th);
        }
    }
}
