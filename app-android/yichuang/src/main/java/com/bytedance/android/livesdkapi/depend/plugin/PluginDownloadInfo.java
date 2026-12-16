package com.bytedance.android.livesdkapi.depend.plugin;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PluginDownloadInfo {
    private long bytesPerSecond;
    private String downloadDir;
    private DownloadRequest downloadRequest;
    private Exception exception;
    private PluginInfo info;
    private Status status;
    private long totalLength = -1;
    private long received = 0;
    private ActivationType activationType = ActivationType.Direct;
    private long startTime = -1;
    private long endTime = -1;
    private int failedCount = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ActivationType {
        Direct("direct"),
        SwitchToFullNet("data"),
        Entrance("entrance"),
        Retry("retry"),
        Pause("pause"),
        Resume("resume"),
        NetworkChangeRetry("network");

        private final String mType;

        public static ActivationType valueOf(String str) {
            return (ActivationType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ActivationType.class, str), ActivationType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        ActivationType(String str) {
            this.mType = str;
        }

        public String getType() {
            return this.mType;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Status {
        SUCCESS(0),
        ALREADY_DOWNLOADED(0),
        FAILED(1),
        DELETED(2),
        CANCELED(3),
        PENDING(4),
        PAUSED_BY_APP(5),
        PAUSED_BY_NETWORK(5),
        PAUSED_BY_HIGH_PRIORITY(5),
        PAUSED_BY_OTHERS(5),
        CREATED(6),
        DOWNLOADING(7),
        FIRST_DOWNLOAD(8),
        VERIFY_FAILED(9),
        INSUFFICIENT_STORAGE_FAILED(10);

        private final int status;

        public static Status valueOf(String str) {
            return (Status) ZeusTransformUtils.preCheckCast(Enum.valueOf(Status.class, str), Status.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        Status(int i) {
            this.status = i;
        }

        public int getStatus() {
            return this.status;
        }

        public boolean isPaused() {
            return this.status == 5;
        }

        public boolean isComplete() {
            return this.status <= CANCELED.status || this == VERIFY_FAILED;
        }

        public boolean isFailed() {
            return this == FAILED || this == VERIFY_FAILED || this == INSUFFICIENT_STORAGE_FAILED;
        }

        public boolean isInSufficientStorage() {
            return this == INSUFFICIENT_STORAGE_FAILED;
        }

        public boolean isCreated() {
            return this == CREATED;
        }

        public boolean isDownloading() {
            return this == DOWNLOADING;
        }

        public boolean isSucceed() {
            return this.status == 0;
        }

        public boolean isCanceled() {
            return this == CANCELED;
        }

        public boolean isPending() {
            return this == PENDING;
        }
    }

    public long getTotalLength() {
        return this.totalLength;
    }

    public void setTotalLength(long j) {
        this.totalLength = j;
    }

    public long getReceived() {
        return this.received;
    }

    public void setReceived(long j) {
        this.received = j;
    }

    public long getBytesPerSecond() {
        return this.bytesPerSecond;
    }

    public void setBytesPerSecond(long j) {
        this.bytesPerSecond = j;
    }

    public long getAvgSpeed() {
        if (this.received <= 0 || this.startTime < 0) {
            return 0L;
        }
        long j = this.endTime;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        return (long) Math.ceil(this.received / Math.ceil((j - this.startTime) / 1000));
    }

    public PluginInfo getInfo() {
        return this.info;
    }

    public void setInfo(PluginInfo pluginInfo) {
        this.info = pluginInfo;
    }

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status status) {
        this.status = status;
        if (status.isFailed() || status.isSucceed() || status.isComplete()) {
            this.endTime = System.currentTimeMillis();
        }
    }

    public DownloadRequest getDownloadRequest() {
        return this.downloadRequest;
    }

    public void setDownloadRequest(DownloadRequest downloadRequest) {
        this.downloadRequest = downloadRequest;
    }

    public Exception getException() {
        return this.exception;
    }

    public void setException(Exception exc) {
        this.exception = exc;
    }

    public ActivationType getActivationType() {
        return this.activationType;
    }

    public void setActivationType(ActivationType activationType) {
        this.activationType = activationType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public String getDownloadDir() {
        return this.downloadDir;
    }

    public void setDownloadDir(String str) {
        this.downloadDir = str;
    }

    public int getFailedCount() {
        return this.failedCount;
    }

    public void setFailedCount(int i) {
        this.failedCount = i;
    }
}
