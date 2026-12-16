package sun.nio.ch;

import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class IOUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int IOV_MAX = iovMax();

    public static native void configureBlocking(FileDescriptor fileDescriptor, boolean z) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native boolean drain(int i) throws IOException;

    static native int fdLimit();

    public static native int fdVal(FileDescriptor fileDescriptor);

    static native int iovMax();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long makePipe(boolean z);

    static native boolean randomBytes(byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setfdVal(FileDescriptor fileDescriptor, int i);

    private IOUtil() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int write(FileDescriptor fd, ByteBuffer src, long position, NativeDispatcher nd) throws IOException {
        if (src instanceof DirectBuffer) {
            return writeFromNativeBuffer(fd, src, position, nd);
        }
        int pos = src.position();
        int lim = src.limit();
        int rem = pos <= lim ? lim - pos : 0;
        ByteBuffer bb = Util.getTemporaryDirectBuffer(rem);
        try {
            bb.put(src);
            bb.flip();
            src.position(pos);
            int n = writeFromNativeBuffer(fd, bb, position, nd);
            if (n > 0) {
                src.position(pos + n);
            }
            return n;
        } finally {
            Util.offerFirstTemporaryDirectBuffer(bb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int writeFromNativeBuffer(FileDescriptor fd, ByteBuffer byteBuffer, long position, NativeDispatcher nd) throws IOException {
        int written;
        int pos = byteBuffer.position();
        int lim = byteBuffer.limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (rem == 0) {
            return 0;
        }
        if (position != -1) {
            written = nd.pwrite(fd, pos + ((DirectBuffer) byteBuffer).address(), rem, position);
        } else {
            written = nd.write(fd, ((DirectBuffer) byteBuffer).address() + pos, rem);
        }
        if (written > 0) {
            byteBuffer.position(pos + written);
        }
        return written;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long write(FileDescriptor fd, ByteBuffer[] bufs, NativeDispatcher nd) throws IOException {
        return write(fd, bufs, 0, bufs.length, nd);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long write(FileDescriptor fd, ByteBuffer[] bufs, int offset, int length, NativeDispatcher nd) throws IOException {
        IOVecWrapper vec = IOVecWrapper.get(length);
        int count = offset + length;
        int iov_len = 0;
        for (int iov_len2 = offset; iov_len2 < count; iov_len2++) {
            try {
                if (iov_len >= IOV_MAX) {
                    break;
                }
                ByteBuffer buf = bufs[iov_len2];
                int pos = buf.position();
                int lim = buf.limit();
                int rem = pos <= lim ? lim - pos : 0;
                if (rem > 0) {
                    vec.setBuffer(iov_len, buf, pos, rem);
                    if (!(buf instanceof DirectBuffer)) {
                        ByteBuffer shadow = Util.getTemporaryDirectBuffer(rem);
                        shadow.put(buf);
                        shadow.flip();
                        vec.setShadow(iov_len, shadow);
                        buf.position(pos);
                        buf = shadow;
                        pos = shadow.position();
                    }
                    vec.putBase(iov_len, ((DirectBuffer) buf).address() + pos);
                    vec.putLen(iov_len, rem);
                    iov_len++;
                }
            } finally {
                if (0 == 0) {
                    for (int j = 0; j < iov_len; j++) {
                        ByteBuffer shadow2 = vec.getShadow(j);
                        if (shadow2 != null) {
                            Util.offerLastTemporaryDirectBuffer(shadow2);
                        }
                        vec.clearRefs(j);
                    }
                }
            }
        }
        long j2 = 0;
        if (iov_len == 0) {
            return 0L;
        }
        long bytesWritten = nd.writev(fd, vec.address, iov_len);
        long left = bytesWritten;
        int j3 = 0;
        while (j3 < iov_len) {
            if (left > j2) {
                ByteBuffer buf2 = vec.getBuffer(j3);
                int pos2 = vec.getPosition(j3);
                int rem2 = vec.getRemaining(j3);
                int n = left > ((long) rem2) ? rem2 : (int) left;
                buf2.position(pos2 + n);
                left -= n;
            }
            ByteBuffer shadow3 = vec.getShadow(j3);
            if (shadow3 != null) {
                Util.offerLastTemporaryDirectBuffer(shadow3);
            }
            vec.clearRefs(j3);
            j3++;
            j2 = 0;
        }
        if (1 == 0) {
            for (int j4 = 0; j4 < iov_len; j4++) {
                ByteBuffer shadow4 = vec.getShadow(j4);
                if (shadow4 != null) {
                    Util.offerLastTemporaryDirectBuffer(shadow4);
                }
                vec.clearRefs(j4);
            }
        }
        return bytesWritten;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int read(FileDescriptor fd, ByteBuffer dst, long position, NativeDispatcher nd) throws IOException {
        if (dst.isReadOnly()) {
            throw new IllegalArgumentException("Read-only buffer");
        }
        if (dst instanceof DirectBuffer) {
            return readIntoNativeBuffer(fd, dst, position, nd);
        }
        ByteBuffer bb = Util.getTemporaryDirectBuffer(dst.remaining());
        try {
            int n = readIntoNativeBuffer(fd, bb, position, nd);
            bb.flip();
            if (n > 0) {
                dst.put(bb);
            }
            return n;
        } finally {
            Util.offerFirstTemporaryDirectBuffer(bb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int readIntoNativeBuffer(FileDescriptor fd, ByteBuffer byteBuffer, long position, NativeDispatcher nd) throws IOException {
        int n;
        int pos = byteBuffer.position();
        int lim = byteBuffer.limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (rem == 0) {
            return 0;
        }
        if (position != -1) {
            n = nd.pread(fd, pos + ((DirectBuffer) byteBuffer).address(), rem, position);
        } else {
            n = nd.read(fd, ((DirectBuffer) byteBuffer).address() + pos, rem);
        }
        if (n > 0) {
            byteBuffer.position(pos + n);
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long read(FileDescriptor fd, ByteBuffer[] bufs, NativeDispatcher nd) throws IOException {
        return read(fd, bufs, 0, bufs.length, nd);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long read(FileDescriptor fd, ByteBuffer[] bufs, int offset, int length, NativeDispatcher nd) throws IOException {
        IOVecWrapper vec = IOVecWrapper.get(length);
        int count = offset + length;
        int iov_len = 0;
        for (int iov_len2 = offset; iov_len2 < count; iov_len2++) {
            try {
                if (iov_len >= IOV_MAX) {
                    break;
                }
                ByteBuffer buf = bufs[iov_len2];
                if (buf.isReadOnly()) {
                    throw new IllegalArgumentException("Read-only buffer");
                }
                int pos = buf.position();
                int lim = buf.limit();
                int rem = pos <= lim ? lim - pos : 0;
                if (rem > 0) {
                    vec.setBuffer(iov_len, buf, pos, rem);
                    if (!(buf instanceof DirectBuffer)) {
                        ByteBuffer shadow = Util.getTemporaryDirectBuffer(rem);
                        vec.setShadow(iov_len, shadow);
                        buf = shadow;
                        pos = shadow.position();
                    }
                    vec.putBase(iov_len, ((DirectBuffer) buf).address() + pos);
                    vec.putLen(iov_len, rem);
                    iov_len++;
                }
            } finally {
                if (0 == 0) {
                    for (int j = 0; j < iov_len; j++) {
                        ByteBuffer shadow2 = vec.getShadow(j);
                        if (shadow2 != null) {
                            Util.offerLastTemporaryDirectBuffer(shadow2);
                        }
                        vec.clearRefs(j);
                    }
                }
            }
        }
        long j2 = 0;
        if (iov_len == 0) {
            return 0L;
        }
        long bytesRead = nd.readv(fd, vec.address, iov_len);
        long left = bytesRead;
        int j3 = 0;
        while (j3 < iov_len) {
            ByteBuffer shadow3 = vec.getShadow(j3);
            if (left > j2) {
                ByteBuffer buf2 = vec.getBuffer(j3);
                int rem2 = vec.getRemaining(j3);
                int n = left > ((long) rem2) ? rem2 : (int) left;
                if (shadow3 == null) {
                    buf2.position(vec.getPosition(j3) + n);
                } else {
                    shadow3.limit(shadow3.position() + n);
                    buf2.put(shadow3);
                }
                left -= n;
            }
            if (shadow3 != null) {
                Util.offerLastTemporaryDirectBuffer(shadow3);
            }
            vec.clearRefs(j3);
            j3++;
            j2 = 0;
        }
        if (1 == 0) {
            for (int j4 = 0; j4 < iov_len; j4++) {
                ByteBuffer shadow4 = vec.getShadow(j4);
                if (shadow4 != null) {
                    Util.offerLastTemporaryDirectBuffer(shadow4);
                }
                vec.clearRefs(j4);
            }
        }
        return bytesRead;
    }

    public static FileDescriptor newFD(int i) {
        FileDescriptor fd = new FileDescriptor();
        setfdVal(fd, i);
        return fd;
    }
}
