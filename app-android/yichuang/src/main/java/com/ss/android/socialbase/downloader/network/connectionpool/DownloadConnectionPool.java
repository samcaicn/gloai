package com.ss.android.socialbase.downloader.network.connectionpool;

import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadConnectionPool {
    public static final int MAX_HOLD_CONNECTION = 3;
    private static final String TAG = "DownloadConnectionPool";
    private final Map<String, FakeDownloadHttpConnection> mCachedDownloadConnections;
    private final Map<String, FakeDownloadHeadHttpConnection> mCachedHeadConnections;
    protected int maxCacheSize;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putCachedHeadConnections(String str, FakeDownloadHeadHttpConnection fakeDownloadHeadHttpConnection) {
        synchronized (this.mCachedHeadConnections) {
            this.mCachedHeadConnections.put(str, fakeDownloadHeadHttpConnection);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMaxCachedDownloadConnectionSize(int i) {
        this.maxCacheSize = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putCachedDownloadConnections(String str, FakeDownloadHttpConnection fakeDownloadHttpConnection) {
        FakeDownloadHttpConnection fakeDownloadHttpConnection2;
        Map.Entry entry;
        synchronized (this.mCachedDownloadConnections) {
            if (this.mCachedDownloadConnections.size() == this.maxCacheSize) {
                Iterator<Map.Entry<String, FakeDownloadHttpConnection>> it = this.mCachedDownloadConnections.entrySet().iterator();
                if (it.hasNext() && (entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")) != null) {
                    fakeDownloadHttpConnection2 = (FakeDownloadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedDownloadConnections.remove(entry.getKey()), FakeDownloadHttpConnection.class, "com.byted.broadcast.lite");
                    this.mCachedDownloadConnections.put(str, fakeDownloadHttpConnection);
                }
            }
            fakeDownloadHttpConnection2 = null;
            this.mCachedDownloadConnections.put(str, fakeDownloadHttpConnection);
        }
        if (fakeDownloadHttpConnection2 != null) {
            try {
                fakeDownloadHttpConnection2.end();
            } catch (Throwable unused) {
            }
        }
        Logger.i(TAG, "mCachedConnections size = " + this.mCachedDownloadConnections.size() + ", max size = " + this.maxCacheSize);
    }

    public void releaseDownloadConnection(String str) {
        IDownloadHttpConnection iDownloadHttpConnection;
        synchronized (this.mCachedDownloadConnections) {
            iDownloadHttpConnection = (IDownloadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedDownloadConnections.remove(str), IDownloadHttpConnection.class, "com.byted.broadcast.lite");
        }
        if (iDownloadHttpConnection != null) {
            try {
                iDownloadHttpConnection.end();
            } catch (Throwable unused) {
            }
        }
    }

    public void releaseHeadConnection(String str) {
        FakeDownloadHeadHttpConnection fakeDownloadHeadHttpConnection;
        synchronized (this.mCachedHeadConnections) {
            fakeDownloadHeadHttpConnection = (FakeDownloadHeadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedHeadConnections.remove(str), FakeDownloadHeadHttpConnection.class, "com.byted.broadcast.lite");
        }
        if (fakeDownloadHeadHttpConnection != null) {
            fakeDownloadHeadHttpConnection.cancel();
        }
    }

    public FakeDownloadHeadHttpConnection getCachedHeadConnection(String str, List<HttpHeader> list) {
        FakeDownloadHeadHttpConnection fakeDownloadHeadHttpConnection;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        synchronized (this.mCachedHeadConnections) {
            fakeDownloadHeadHttpConnection = (FakeDownloadHeadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedHeadConnections.remove(str), FakeDownloadHeadHttpConnection.class, "com.byted.broadcast.lite");
        }
        if (fakeDownloadHeadHttpConnection == null) {
            return null;
        }
        if (DownloadUtils.isHeaderEqual(fakeDownloadHeadHttpConnection.getRequestHeaders(), list2)) {
            try {
                fakeDownloadHeadHttpConnection.joinExecute();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            if (fakeDownloadHeadHttpConnection.isValid() && fakeDownloadHeadHttpConnection.isSuccessful()) {
                return fakeDownloadHeadHttpConnection;
            }
        }
        try {
            fakeDownloadHeadHttpConnection.cancel();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean isHeadConnectionExist(String str) {
        FakeDownloadHeadHttpConnection fakeDownloadHeadHttpConnection = (FakeDownloadHeadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedHeadConnections.get(str), FakeDownloadHeadHttpConnection.class, "com.byted.broadcast.lite");
        if (fakeDownloadHeadHttpConnection == null) {
            return false;
        }
        if (fakeDownloadHeadHttpConnection.isRequesting()) {
            return true;
        }
        return fakeDownloadHeadHttpConnection.isValid() && fakeDownloadHeadHttpConnection.isSuccessful();
    }

    public FakeDownloadHttpConnection getCachedDownloadConnection(String str, List<HttpHeader> list) {
        FakeDownloadHttpConnection fakeDownloadHttpConnection;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        synchronized (this.mCachedDownloadConnections) {
            fakeDownloadHttpConnection = (FakeDownloadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedDownloadConnections.remove(str), FakeDownloadHttpConnection.class, "com.byted.broadcast.lite");
        }
        if (fakeDownloadHttpConnection == null) {
            return null;
        }
        if (DownloadUtils.isHeaderEqual(fakeDownloadHttpConnection.getRequestHeaders(), list2)) {
            try {
                fakeDownloadHttpConnection.joinExecute();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            if (fakeDownloadHttpConnection.isValid() && fakeDownloadHttpConnection.isSuccessful()) {
                return fakeDownloadHttpConnection;
            }
        }
        try {
            fakeDownloadHttpConnection.end();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean isDownloadConnectionExist(String str) {
        FakeDownloadHttpConnection fakeDownloadHttpConnection = (FakeDownloadHttpConnection) ZeusTransformUtils.preCheckCast(this.mCachedDownloadConnections.get(str), FakeDownloadHttpConnection.class, "com.byted.broadcast.lite");
        if (fakeDownloadHttpConnection == null) {
            return false;
        }
        if (fakeDownloadHttpConnection.isRequesting()) {
            return true;
        }
        return fakeDownloadHttpConnection.isValid() && fakeDownloadHttpConnection.isSuccessful();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class InstanceHolder {
        private static final DownloadConnectionPool INSTANCE = new DownloadConnectionPool();

        private InstanceHolder() {
        }
    }

    public static DownloadConnectionPool getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private DownloadConnectionPool() {
        this.mCachedHeadConnections = new HashMap();
        this.mCachedDownloadConnections = new LinkedHashMap(3);
        this.maxCacheSize = 3;
    }
}
