package android.net.http;

import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class UploadDataProviderWrapper extends android.net.connectivity.org.chromium.net.UploadDataProvider {
    private final UploadDataProvider backend;

    public UploadDataProviderWrapper(UploadDataProvider backend) {
        this.backend = backend;
    }

    @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
    public long getLength() throws IOException {
        return this.backend.getLength();
    }

    @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
    public void read(android.net.connectivity.org.chromium.net.UploadDataSink sink, ByteBuffer buffer) throws IOException {
        UploadDataSinkWrapper wrappedSink = new UploadDataSinkWrapper(sink);
        this.backend.read(wrappedSink, buffer);
    }

    @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
    public void rewind(android.net.connectivity.org.chromium.net.UploadDataSink sink) throws IOException {
        UploadDataSinkWrapper wrappedSink = new UploadDataSinkWrapper(sink);
        this.backend.rewind(wrappedSink);
    }

    @Override // android.net.connectivity.org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.backend.close();
    }
}
