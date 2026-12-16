package android.net.connectivity.org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class UploadDataProviders {
    public static UploadDataProvider create(File file) {
        return android.net.connectivity.org.chromium.net.apihelpers.UploadDataProviders.create(file);
    }

    public static UploadDataProvider create(ParcelFileDescriptor fd) {
        return android.net.connectivity.org.chromium.net.apihelpers.UploadDataProviders.create(fd);
    }

    public static UploadDataProvider create(ByteBuffer buffer) {
        return android.net.connectivity.org.chromium.net.apihelpers.UploadDataProviders.create(buffer);
    }

    public static UploadDataProvider create(byte[] data, int offset, int length) {
        return android.net.connectivity.org.chromium.net.apihelpers.UploadDataProviders.create(data, offset, length);
    }

    public static UploadDataProvider create(byte[] data) {
        return android.net.connectivity.org.chromium.net.apihelpers.UploadDataProviders.create(data);
    }

    private UploadDataProviders() {
    }
}
