package android.net.http;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
class UploadDataSinkWrapper extends UploadDataSink {
    private final android.net.connectivity.org.chromium.net.UploadDataSink backend;

    public UploadDataSinkWrapper(android.net.connectivity.org.chromium.net.UploadDataSink backend) {
        this.backend = backend;
    }

    @Override // android.net.http.UploadDataSink
    public void onReadSucceeded(boolean finalChunk) {
        this.backend.onReadSucceeded(finalChunk);
    }

    @Override // android.net.http.UploadDataSink
    public void onReadError(Exception exception) {
        this.backend.onReadError(exception);
    }

    @Override // android.net.http.UploadDataSink
    public void onRewindSucceeded() {
        this.backend.onRewindSucceeded();
    }

    @Override // android.net.http.UploadDataSink
    public void onRewindError(Exception exception) {
        this.backend.onRewindError(exception);
    }
}
