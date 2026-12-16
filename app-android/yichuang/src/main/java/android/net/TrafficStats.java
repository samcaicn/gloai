package android.net;

import android.annotation.SystemApi;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class TrafficStats {

    @Deprecated
    public static final long GB_IN_BYTES = 1073741824;

    @Deprecated
    public static final long KB_IN_BYTES = 1024;
    private static final String LOOPBACK_IFACE = "lo";

    @Deprecated
    public static final long MB_IN_BYTES = 1048576;

    @Deprecated
    public static final long PB_IN_BYTES = 1125899906842624L;
    private static final String TAG;

    @SystemApi
    public static final int TAG_NETWORK_STACK_IMPERSONATION_RANGE_END = -113;

    @SystemApi
    public static final int TAG_NETWORK_STACK_IMPERSONATION_RANGE_START = -128;

    @SystemApi
    public static final int TAG_NETWORK_STACK_RANGE_END = -257;

    @SystemApi
    public static final int TAG_NETWORK_STACK_RANGE_START = -768;
    public static final int TAG_SYSTEM_APP = -251;
    public static final int TAG_SYSTEM_BACKUP = -253;
    public static final int TAG_SYSTEM_DOWNLOAD = -255;

    @SystemApi
    public static final int TAG_SYSTEM_IMPERSONATION_RANGE_END = -241;

    @SystemApi
    public static final int TAG_SYSTEM_IMPERSONATION_RANGE_START = -256;
    public static final int TAG_SYSTEM_MEDIA = -254;
    public static final int TAG_SYSTEM_PROBE = -190;
    public static final int TAG_SYSTEM_RESTORE = -252;

    @Deprecated
    public static final long TB_IN_BYTES = 1099511627776L;
    public static final int TYPE_RX_BYTES = 0;
    public static final int TYPE_RX_PACKETS = 1;
    public static final int TYPE_TX_BYTES = 2;
    public static final int TYPE_TX_PACKETS = 3;
    public static final int UID_REMOVED = -4;
    public static final int UID_TETHERING = -5;
    public static final int UNSUPPORTED = -1;
    private static NetworkStats sActiveProfilingStart;
    private static Object sProfilingLock;
    private static INetworkStatsService sStatsService;
    private static ThreadLocal<UidTag> sThreadUidTag;

    /* JADX INFO: Access modifiers changed from: private */
    public static native int native_tagSocketFd(FileDescriptor fileDescriptor, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int native_untagSocketFd(FileDescriptor fileDescriptor);

    static {
        System.loadLibrary("framework-connectivity-tiramisu-jni");
        TAG = TrafficStats.class.getSimpleName();
        sProfilingLock = new Object();
        sThreadUidTag = new ThreadLocal<UidTag>() { // from class: android.net.TrafficStats.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public UidTag initialValue() {
                return new UidTag();
            }
        };
    }

    private static synchronized INetworkStatsService getStatsService() {
        INetworkStatsService iNetworkStatsService;
        synchronized (TrafficStats.class) {
            if (sStatsService == null) {
                throw new IllegalStateException("TrafficStats not initialized, uid=" + Binder.getCallingUid());
            }
            iNetworkStatsService = sStatsService;
        }
        return iNetworkStatsService;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static synchronized void init(Context context) {
        synchronized (TrafficStats.class) {
            if (sStatsService != null) {
                throw new IllegalStateException("TrafficStats is already initialized, uid=" + Binder.getCallingUid());
            }
            NetworkStatsManager statsManager = (NetworkStatsManager) context.getSystemService(NetworkStatsManager.class);
            if (statsManager == null) {
                Log.e(TAG, "TrafficStats not initialized, uid=" + Binder.getCallingUid());
            } else {
                sStatsService = statsManager.getBinder();
            }
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void attachSocketTagger() {
        dalvik.system.SocketTagger.set(new SocketTagger());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    private static class SocketTagger extends dalvik.system.SocketTagger {
        private static final boolean LOGD = true;

        SocketTagger() {
        }

        public void tag(FileDescriptor fd) throws SocketException {
            int errno;
            UidTag tagInfo = (UidTag) TrafficStats.sThreadUidTag.get();
            Log.d(TrafficStats.TAG, "tagSocket(" + fd.getInt$() + ") with statsTag=0x" + Integer.toHexString(tagInfo.tag) + ", statsUid=" + tagInfo.uid);
            if (tagInfo.tag == -1) {
                StrictMode.noteUntaggedSocket();
            }
            if ((tagInfo.tag != -1 || tagInfo.uid != -1) && (errno = TrafficStats.native_tagSocketFd(fd, tagInfo.tag, tagInfo.uid)) < 0) {
                Log.i(TrafficStats.TAG, "tagSocketFd(" + fd.getInt$() + ", " + tagInfo.tag + ", " + tagInfo.uid + ") failed with errno" + errno);
            }
        }

        public void untag(FileDescriptor fd) throws SocketException {
            int errno;
            Log.i(TrafficStats.TAG, "untagSocket(" + fd.getInt$() + ")");
            UidTag tagInfo = (UidTag) TrafficStats.sThreadUidTag.get();
            if ((tagInfo.tag != -1 || tagInfo.uid != -1) && (errno = TrafficStats.native_untagSocketFd(fd)) < 0) {
                Log.w(TrafficStats.TAG, "untagSocket(" + fd.getInt$() + ") failed with errno " + errno);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class UidTag {
        public int tag;
        public int uid;

        private UidTag() {
            this.tag = -1;
            this.uid = -1;
        }
    }

    public static void setThreadStatsTag(int tag) {
        getAndSetThreadStatsTag(tag);
    }

    public static int getAndSetThreadStatsTag(int tag) {
        int old = sThreadUidTag.get().tag;
        sThreadUidTag.get().tag = tag;
        return old;
    }

    @SystemApi
    public static void setThreadStatsTagBackup() {
        setThreadStatsTag(TAG_SYSTEM_BACKUP);
    }

    @SystemApi
    public static void setThreadStatsTagRestore() {
        setThreadStatsTag(TAG_SYSTEM_RESTORE);
    }

    @SystemApi
    public static void setThreadStatsTagApp() {
        setThreadStatsTag(TAG_SYSTEM_APP);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setThreadStatsTagDownload() {
        setThreadStatsTag(TAG_SYSTEM_DOWNLOAD);
    }

    public static int getThreadStatsTag() {
        return sThreadUidTag.get().tag;
    }

    public static void clearThreadStatsTag() {
        sThreadUidTag.get().tag = -1;
    }

    public static void setThreadStatsUid(int uid) {
        sThreadUidTag.get().uid = uid;
    }

    public static int getThreadStatsUid() {
        return sThreadUidTag.get().uid;
    }

    @Deprecated
    public static void setThreadStatsUidSelf() {
        setThreadStatsUid(Process.myUid());
    }

    public static void clearThreadStatsUid() {
        setThreadStatsUid(-1);
    }

    public static void tagSocket(Socket socket) throws SocketException {
        SocketTagger.get().tag(socket);
    }

    public static void untagSocket(Socket socket) throws SocketException {
        SocketTagger.get().untag(socket);
    }

    public static void tagDatagramSocket(DatagramSocket socket) throws SocketException {
        SocketTagger.get().tag(socket);
    }

    public static void untagDatagramSocket(DatagramSocket socket) throws SocketException {
        SocketTagger.get().untag(socket);
    }

    public static void tagFileDescriptor(FileDescriptor fd) throws IOException {
        SocketTagger.get().tag(fd);
    }

    public static void untagFileDescriptor(FileDescriptor fd) throws IOException {
        SocketTagger.get().untag(fd);
    }

    public static void startDataProfiling(Context context) {
        synchronized (sProfilingLock) {
            if (sActiveProfilingStart != null) {
                throw new IllegalStateException("already profiling data");
            }
            sActiveProfilingStart = getDataLayerSnapshotForUid(context);
        }
    }

    public static NetworkStats stopDataProfiling(Context context) {
        NetworkStats profilingDelta;
        synchronized (sProfilingLock) {
            if (sActiveProfilingStart == null) {
                throw new IllegalStateException("not profiling data");
            }
            NetworkStats profilingStop = getDataLayerSnapshotForUid(context);
            profilingDelta = NetworkStats.subtract(profilingStop, sActiveProfilingStart, null, null);
            sActiveProfilingStart = null;
        }
        return profilingDelta;
    }

    public static void incrementOperationCount(int operationCount) {
        int tag = getThreadStatsTag();
        incrementOperationCount(tag, operationCount);
    }

    public static void incrementOperationCount(int tag, int operationCount) {
        int uid = Process.myUid();
        try {
            getStatsService().incrementOperationCount(uid, tag, operationCount);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static void closeQuietly(INetworkStatsSession session) {
        if (session != null) {
            try {
                session.close();
            } catch (RuntimeException rethrown) {
                throw rethrown;
            } catch (Exception e) {
            }
        }
    }

    private static long addIfSupported(long stat) {
        if (stat == -1) {
            return 0L;
        }
        return stat;
    }

    public static long getMobileTxPackets() {
        long total = 0;
        for (String iface : getMobileIfaces()) {
            total += addIfSupported(getTxPackets(iface));
        }
        return total;
    }

    public static long getMobileRxPackets() {
        long total = 0;
        for (String iface : getMobileIfaces()) {
            total += addIfSupported(getRxPackets(iface));
        }
        return total;
    }

    public static long getMobileTxBytes() {
        long total = 0;
        for (String iface : getMobileIfaces()) {
            total += addIfSupported(getTxBytes(iface));
        }
        return total;
    }

    public static long getMobileRxBytes() {
        long total = 0;
        for (String iface : getMobileIfaces()) {
            total += addIfSupported(getRxBytes(iface));
        }
        return total;
    }

    public static long getMobileTcpRxPackets() {
        return -1L;
    }

    public static long getMobileTcpTxPackets() {
        return -1L;
    }

    public static void clearRateLimitCaches() {
        try {
            getStatsService().clearTrafficStatsRateLimitCaches();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTxPackets(String iface) {
        try {
            return getStatsService().getIfaceStats(iface, 3);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getRxPackets(String iface) {
        try {
            return getStatsService().getIfaceStats(iface, 1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTxBytes(String iface) {
        try {
            return getStatsService().getIfaceStats(iface, 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getRxBytes(String iface) {
        try {
            return getStatsService().getIfaceStats(iface, 0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getLoopbackTxPackets() {
        try {
            return getStatsService().getIfaceStats(LOOPBACK_IFACE, 3);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getLoopbackRxPackets() {
        try {
            return getStatsService().getIfaceStats(LOOPBACK_IFACE, 1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getLoopbackTxBytes() {
        try {
            return getStatsService().getIfaceStats(LOOPBACK_IFACE, 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getLoopbackRxBytes() {
        try {
            return getStatsService().getIfaceStats(LOOPBACK_IFACE, 0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTotalTxPackets() {
        try {
            return getStatsService().getTotalStats(3);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTotalRxPackets() {
        try {
            return getStatsService().getTotalStats(1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTotalTxBytes() {
        try {
            return getStatsService().getTotalStats(2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getTotalRxBytes() {
        try {
            return getStatsService().getTotalStats(0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getUidTxBytes(int uid) {
        try {
            return getStatsService().getUidStats(uid, 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getUidRxBytes(int uid) {
        try {
            return getStatsService().getUidStats(uid, 0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getUidTxPackets(int uid) {
        try {
            return getStatsService().getUidStats(uid, 3);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static long getUidRxPackets(int uid) {
        try {
            return getStatsService().getUidStats(uid, 1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public static long getUidTcpTxBytes(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidTcpRxBytes(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidUdpTxBytes(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidUdpRxBytes(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidTcpTxSegments(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidTcpRxSegments(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidUdpTxPackets(int uid) {
        return -1L;
    }

    @Deprecated
    public static long getUidUdpRxPackets(int uid) {
        return -1L;
    }

    private static NetworkStats getDataLayerSnapshotForUid(Context context) {
        int uid = Process.myUid();
        try {
            return getStatsService().getDataLayerSnapshotForUid(uid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private static String[] getMobileIfaces() {
        try {
            return getStatsService().getMobileIfaces();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
