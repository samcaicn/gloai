package java.nio;

import android.annotation.SystemApi;
import android.system.OsConstants;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.nio.channels.FileChannel;
import sun.nio.ch.FileChannelImpl;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class NioUtils {
    private NioUtils() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void freeDirectBuffer(ByteBuffer buffer) {
        if (buffer == null) {
            return;
        }
        DirectByteBuffer dbb = (DirectByteBuffer) buffer;
        if (dbb.cleaner != null) {
            dbb.cleaner.clean();
        }
        dbb.memoryRef.free();
    }

    public static FileDescriptor getFD(FileChannel fc) {
        return ((FileChannelImpl) fc).fd;
    }

    public static FileChannel newFileChannel(Closeable ioObject, FileDescriptor fd, int mode) {
        boolean readable = (OsConstants.O_ACCMODE & mode) != OsConstants.O_WRONLY;
        boolean writable = (OsConstants.O_ACCMODE & mode) != OsConstants.O_RDONLY;
        return FileChannelImpl.open(fd, (String) null, readable, writable, ioObject);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] unsafeArray(ByteBuffer b) {
        return b.array();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int unsafeArrayOffset(ByteBuffer b) {
        return b.arrayOffset();
    }
}
