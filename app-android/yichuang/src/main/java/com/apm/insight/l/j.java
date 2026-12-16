package com.apm.insight.l;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<String> f724a;

    static {
        HashSet hashSet = new HashSet();
        f724a = hashSet;
        hashSet.add("HeapTaskDaemon");
        hashSet.add("ThreadPlus");
        hashSet.add("ApiDispatcher");
        hashSet.add("ApiLocalDispatcher");
        hashSet.add("AsyncLoader");
        hashSet.add("AsyncTask");
        hashSet.add("Binder");
        hashSet.add("PackageProcessor");
        hashSet.add("SettingsObserver");
        hashSet.add("WifiManager");
        hashSet.add("JavaBridge");
        hashSet.add("Compiler");
        hashSet.add("Signal Catcher");
        hashSet.add("GC");
        hashSet.add("ReferenceQueueDaemon");
        hashSet.add("FinalizerDaemon");
        hashSet.add("FinalizerWatchdogDaemon");
        hashSet.add("CookieSyncManager");
        hashSet.add("RefQueueWorker");
        hashSet.add("CleanupReference");
        hashSet.add("VideoManager");
        hashSet.add("DBHelper-AsyncOp");
        hashSet.add("InstalledAppTracker2");
        hashSet.add("AppData-AsyncOp");
        hashSet.add("IdleConnectionMonitor");
        hashSet.add("LogReaper");
        hashSet.add("ActionReaper");
        hashSet.add("Okio Watchdog");
        hashSet.add("CheckWaitingQueue");
        hashSet.add("NPTH-CrashTimer");
        hashSet.add("NPTH-JavaCallback");
        hashSet.add("NPTH-LocalParser");
        hashSet.add("ANR_FILE_MODIFY");
    }

    public static Set<String> a() {
        return f724a;
    }

    public static boolean a(Throwable th) {
        if (th == null) {
            return true;
        }
        try {
            if (ZeusTransformUtils.instanceOf(th, ConnectTimeoutException.class) || ZeusTransformUtils.instanceOf(th, SocketTimeoutException.class) || ZeusTransformUtils.instanceOf(th, BindException.class) || ZeusTransformUtils.instanceOf(th, ConnectException.class) || ZeusTransformUtils.instanceOf(th, NoRouteToHostException.class) || ZeusTransformUtils.instanceOf(th, PortUnreachableException.class) || ZeusTransformUtils.instanceOf(th, SocketException.class) || ZeusTransformUtils.instanceOf(th, UnknownHostException.class) || ZeusTransformUtils.instanceOf(th, ProtocolException.class)) {
                return true;
            }
            return ZeusTransformUtils.instanceOf(th, SSLException.class);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
