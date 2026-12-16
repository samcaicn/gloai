package android.adservices.common;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import com.android.adservices.LoggerFactory;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AssetFileDescriptorUtil {
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getFledgeLogger();

    private AssetFileDescriptorUtil() {
    }

    public static AssetFileDescriptor setupAssetFileDescriptorResponse(final byte[] buffer, ExecutorService executorService) throws IOException {
        Objects.requireNonNull(buffer);
        Objects.requireNonNull(executorService);
        ParcelFileDescriptor[] descriptors = ParcelFileDescriptor.createPipe();
        final ParcelFileDescriptor writeDescriptor = descriptors[1];
        executorService.execute(new Runnable() { // from class: android.adservices.common.AssetFileDescriptorUtil$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AssetFileDescriptorUtil.lambda$setupAssetFileDescriptorResponse$0(writeDescriptor, buffer);
            }
        });
        return new AssetFileDescriptor(descriptors[0], 0L, buffer.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setupAssetFileDescriptorResponse$0(ParcelFileDescriptor writeDescriptor, byte[] buffer) {
        try {
            FileOutputStream outputStream = new FileOutputStream(writeDescriptor.getFileDescriptor());
            try {
                outputStream.write(buffer);
                outputStream.close();
            } finally {
            }
        } catch (IOException e) {
            sLogger.e(e, "Encountered IO Exception while writing byte array to stream.");
        }
    }

    public static byte[] readAssetFileDescriptorIntoBuffer(AssetFileDescriptor assetFileDescriptor) throws IOException {
        Objects.requireNonNull(assetFileDescriptor);
        byte[] result = new byte[(int) assetFileDescriptor.getLength()];
        DataInputStream inputStream = new DataInputStream(assetFileDescriptor.createInputStream());
        try {
            inputStream.readFully(result);
            inputStream.close();
            return result;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
