package android.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IMediaHTTPConnectionExt {
    public static final int CONNECT_TIMEOUT_MS_OPLUS = 8000;
    public static final int READ_TIMEOUT_MS_OPLUS = 8000;

    default boolean isNeedSetTimeout() {
        return false;
    }

    default boolean asyncSeekTo(long offset) {
        return false;
    }

    default int readAt(long offset, byte[] data, int size) {
        return -1;
    }
}
