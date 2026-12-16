package java.util.zip;

import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.CloseGuard;
import java.lang.ref.Cleaner;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.util.Objects;
import jdk.internal.ref.CleanerFactory;
import sun.nio.ch.DirectBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Deflater {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int BEST_COMPRESSION = 9;
    public static final int BEST_SPEED = 1;
    public static final int DEFAULT_COMPRESSION = -1;
    public static final int DEFAULT_STRATEGY = 0;
    public static final int DEFLATED = 8;
    public static final int FILTERED = 1;
    private static final int FINISH = 4;
    public static final int FULL_FLUSH = 3;
    public static final int HUFFMAN_ONLY = 2;
    public static final int NO_COMPRESSION = 0;
    public static final int NO_FLUSH = 0;
    public static final int SYNC_FLUSH = 2;
    private long bytesRead;
    private long bytesWritten;
    private boolean finish;
    private boolean finished;

    @ReachabilitySensitive
    private final CloseGuard guard;
    private ByteBuffer input;
    private byte[] inputArray;
    private int inputLim;
    private int inputPos;
    private int level;
    private boolean setParams;
    private int strategy;
    private final DeflaterZStreamRef zsRef;

    private native long deflateBufferBuffer(long j, long j2, int i, long j3, int i2, int i3, int i4);

    private native long deflateBufferBytes(long j, long j2, int i, byte[] bArr, int i2, int i3, int i4, int i5);

    private native long deflateBytesBuffer(long j, byte[] bArr, int i, int i2, long j2, int i3, int i4, int i5);

    private native long deflateBytesBytes(long j, byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5, int i6);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void end(long j);

    private static native int getAdler(long j);

    private static native long init(int i, int i2, boolean z);

    private static native void reset(long j);

    private static native void setDictionary(long j, byte[] bArr, int i, int i2);

    private static native void setDictionaryBuffer(long j, long j2, int i);

    public Deflater(int level, boolean nowrap) {
        this.input = ZipUtils.defaultBuf;
        this.guard = CloseGuard.get();
        this.level = level;
        this.strategy = 0;
        this.zsRef = new DeflaterZStreamRef(init(level, 0, nowrap));
        this.guard.open("end");
    }

    public Deflater(int level) {
        this(level, $assertionsDisabled);
    }

    public Deflater() {
        this(-1, $assertionsDisabled);
    }

    public void setInput(byte[] input, int off, int len) {
        if (off < 0 || len < 0 || off > input.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        synchronized (this.zsRef) {
            this.input = null;
            this.inputArray = input;
            this.inputPos = off;
            this.inputLim = off + len;
        }
    }

    public void setInput(byte[] input) {
        setInput(input, 0, input.length);
    }

    public void setInput(ByteBuffer input) {
        Objects.requireNonNull(input);
        synchronized (this.zsRef) {
            this.input = input;
            this.inputArray = null;
        }
    }

    public void setDictionary(byte[] dictionary, int off, int len) {
        if (off < 0 || len < 0 || off > dictionary.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        synchronized (this.zsRef) {
            ensureOpen();
            setDictionary(this.zsRef.address(), dictionary, off, len);
        }
    }

    public void setDictionary(byte[] dictionary) {
        setDictionary(dictionary, 0, dictionary.length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDictionary(ByteBuffer byteBuffer) {
        synchronized (this.zsRef) {
            int position = byteBuffer.position();
            int remaining = Math.max(byteBuffer.limit() - position, 0);
            ensureOpen();
            if (byteBuffer.isDirect()) {
                long address = ((DirectBuffer) byteBuffer).address();
                try {
                    setDictionaryBuffer(this.zsRef.address(), position + address, remaining);
                    Reference.reachabilityFence(byteBuffer);
                } catch (Throwable th) {
                    Reference.reachabilityFence(byteBuffer);
                    throw th;
                }
            } else {
                byte[] array = ZipUtils.getBufferArray(byteBuffer);
                int offset = ZipUtils.getBufferOffset(byteBuffer);
                setDictionary(this.zsRef.address(), array, offset + position, remaining);
            }
            byteBuffer.position(position + remaining);
        }
    }

    public void setStrategy(int strategy) {
        switch (strategy) {
            case 0:
            case 1:
            case 2:
                synchronized (this.zsRef) {
                    if (this.strategy != strategy) {
                        this.strategy = strategy;
                        this.setParams = true;
                    }
                }
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    public void setLevel(int level) {
        if ((level < 0 || level > 9) && level != -1) {
            throw new IllegalArgumentException("invalid compression level");
        }
        synchronized (this.zsRef) {
            if (this.level != level) {
                this.level = level;
                this.setParams = true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0014, code lost:
    
        if (r1.hasRemaining() == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean needsInput() {
        /*
            r6 = this;
            java.util.zip.Deflater$DeflaterZStreamRef r0 = r6.zsRef
            monitor-enter(r0)
            java.nio.ByteBuffer r1 = r6.input     // Catch: java.lang.Throwable -> L1a
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            int r4 = r6.inputLim     // Catch: java.lang.Throwable -> L1a
            int r5 = r6.inputPos     // Catch: java.lang.Throwable -> L1a
            if (r4 != r5) goto L17
            goto L16
        L10:
            boolean r4 = r1.hasRemaining()     // Catch: java.lang.Throwable -> L1a
            if (r4 != 0) goto L17
        L16:
            goto L18
        L17:
            r2 = r3
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r2
        L1a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.zip.Deflater.needsInput():boolean");
    }

    public void finish() {
        synchronized (this.zsRef) {
            this.finish = true;
        }
    }

    public boolean finished() {
        boolean z;
        synchronized (this.zsRef) {
            z = this.finished;
        }
        return z;
    }

    public int deflate(byte[] output, int off, int len) {
        return deflate(output, off, len, 0);
    }

    public int deflate(byte[] output) {
        return deflate(output, 0, output.length, 0);
    }

    public int deflate(ByteBuffer output) {
        return deflate(output, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int deflate(byte[] bArr, int i, int i2, int i3) {
        ?? r2;
        int i4;
        int i5;
        DeflaterZStreamRef deflaterZStreamRef;
        Deflater deflater;
        long deflateBytesBytes;
        int i6;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (i3 != 0) {
            r2 = 2;
            if (i3 != 2 && i3 != 3) {
                throw new IllegalArgumentException();
            }
        }
        DeflaterZStreamRef deflaterZStreamRef2 = this.zsRef;
        synchronized (deflaterZStreamRef2) {
            try {
                try {
                    ensureOpen();
                    ByteBuffer byteBuffer3 = this.input;
                    if (!this.finish) {
                        i4 = i3;
                    } else {
                        i4 = 4;
                    }
                    try {
                        if (this.setParams) {
                            i5 = (this.level << 3) | (this.strategy << 1) | 1;
                        } else {
                            i5 = 0;
                        }
                        if (byteBuffer3 == null) {
                            i6 = this.inputPos;
                            byteBuffer2 = byteBuffer3;
                            deflateBytesBytes = deflateBytesBytes(this.zsRef.address(), this.inputArray, i6, this.inputLim - i6, bArr, i, i2, i4, i5);
                            deflaterZStreamRef = deflaterZStreamRef2;
                            deflater = this;
                        } else {
                            ?? r25 = byteBuffer3;
                            int position = r25.position();
                            int max = Math.max(r25.limit() - position, 0);
                            if (r25.isDirect()) {
                                try {
                                    long address = ((DirectBuffer) r25).address();
                                    ByteBuffer byteBuffer4 = r25;
                                    try {
                                        long deflateBufferBytes = deflateBufferBytes(this.zsRef.address(), address + position, max, bArr, i, i2, i4, i5);
                                        Reference.reachabilityFence(byteBuffer4);
                                        deflateBytesBytes = deflateBufferBytes;
                                        deflaterZStreamRef = deflaterZStreamRef2;
                                        deflater = this;
                                        i6 = position;
                                        byteBuffer2 = byteBuffer4;
                                    } catch (Throwable th) {
                                        th = th;
                                        byteBuffer = byteBuffer4;
                                        Reference.reachabilityFence(byteBuffer);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    byteBuffer = r25;
                                }
                            } else {
                                deflaterZStreamRef = deflaterZStreamRef2;
                                deflater = this;
                                deflateBytesBytes = deflateBytesBytes(this.zsRef.address(), ZipUtils.getBufferArray(r25), ZipUtils.getBufferOffset(r25) + position, max, bArr, i, i2, i4, i5);
                                i6 = position;
                                byteBuffer2 = r25;
                            }
                        }
                        int i7 = (int) (deflateBytesBytes & ZipUtils.UPPER_UNIXTIME_BOUND);
                        int i8 = (int) (ZipUtils.UPPER_UNIXTIME_BOUND & (deflateBytesBytes >>> 31));
                        if (((deflateBytesBytes >>> 62) & 1) != 0) {
                            deflater.finished = true;
                        }
                        if (i5 != 0 && ((deflateBytesBytes >>> 63) & 1) == 0) {
                            deflater.setParams = $assertionsDisabled;
                        }
                        ByteBuffer byteBuffer5 = byteBuffer2;
                        if (byteBuffer5 != null) {
                            byteBuffer5.position(i6 + i7);
                        } else {
                            deflater.inputPos = i6 + i7;
                        }
                        deflater.bytesWritten += i8;
                        deflater.bytesRead += i7;
                        return i8;
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = deflaterZStreamRef2;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r2 = deflaterZStreamRef2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r34v0, types: [java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.nio.ByteBuffer] */
    public int deflate(ByteBuffer byteBuffer, int i) {
        ?? r2;
        int i2;
        int i3;
        boolean z;
        int i4;
        Deflater deflater;
        long deflateBytesBytes;
        int i5;
        ByteBuffer byteBuffer2;
        ?? r3;
        DeflaterZStreamRef deflaterZStreamRef;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (i != 0) {
            r2 = 2;
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException();
            }
        }
        DeflaterZStreamRef deflaterZStreamRef2 = this.zsRef;
        synchronized (deflaterZStreamRef2) {
            try {
                try {
                    ensureOpen();
                    ByteBuffer byteBuffer3 = this.input;
                    if (!this.finish) {
                        i2 = i;
                    } else {
                        i2 = 4;
                    }
                    try {
                        if (this.setParams) {
                            i3 = (this.level << 3) | (this.strategy << 1) | 1;
                        } else {
                            i3 = 0;
                        }
                        int position = byteBuffer.position();
                        int max = Math.max(byteBuffer.limit() - position, 0);
                        if (byteBuffer3 == null) {
                            i5 = this.inputPos;
                            try {
                                if (byteBuffer.isDirect()) {
                                    try {
                                        long address = ((DirectBuffer) byteBuffer).address() + position;
                                        z = false;
                                        try {
                                            long deflateBytesBuffer = deflateBytesBuffer(this.zsRef.address(), this.inputArray, i5, this.inputLim - i5, address, max, i2, i3);
                                            Reference.reachabilityFence(byteBuffer);
                                            r3 = byteBuffer;
                                            deflateBytesBytes = deflateBytesBuffer;
                                            byteBuffer2 = byteBuffer3;
                                            deflaterZStreamRef = deflaterZStreamRef2;
                                            i4 = position;
                                            deflater = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } else {
                                    z = false;
                                    byteBuffer2 = byteBuffer3;
                                    deflaterZStreamRef = deflaterZStreamRef2;
                                    r3 = byteBuffer;
                                    i4 = position;
                                    deflater = this;
                                    deflateBytesBytes = deflateBytesBytes(this.zsRef.address(), this.inputArray, i5, this.inputLim - i5, ZipUtils.getBufferArray(byteBuffer), ZipUtils.getBufferOffset(byteBuffer) + position, max, i2, i3);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r2 = deflaterZStreamRef2;
                                throw th;
                            }
                        } else {
                            z = false;
                            i4 = position;
                            ?? r6 = byteBuffer3;
                            r2 = deflaterZStreamRef2;
                            DirectBuffer directBuffer = byteBuffer;
                            deflater = this;
                            int position2 = r6.position();
                            int max2 = Math.max(r6.limit() - position2, 0);
                            if (r6.isDirect()) {
                                long address2 = ((DirectBuffer) r6).address();
                                try {
                                    if (byteBuffer.isDirect()) {
                                        try {
                                            deflateBytesBytes = deflateBufferBuffer(deflater.zsRef.address(), address2 + position2, max2, i4 + directBuffer.address(), max, i2, i3);
                                            Reference.reachabilityFence(byteBuffer);
                                        } finally {
                                        }
                                    } else {
                                        deflateBytesBytes = deflateBufferBytes(deflater.zsRef.address(), address2 + position2, max2, ZipUtils.getBufferArray(byteBuffer), ZipUtils.getBufferOffset(byteBuffer) + i4, max, i2, i3);
                                    }
                                    Reference.reachabilityFence(r6);
                                    i5 = position2;
                                    deflaterZStreamRef = r2;
                                    r3 = directBuffer;
                                    byteBuffer2 = r6;
                                } catch (Throwable th4) {
                                    Reference.reachabilityFence(r6);
                                    throw th4;
                                }
                            } else {
                                byte[] bufferArray = ZipUtils.getBufferArray(r6);
                                int bufferOffset = ZipUtils.getBufferOffset(r6);
                                if (byteBuffer.isDirect()) {
                                    try {
                                        long deflateBytesBuffer2 = deflateBytesBuffer(deflater.zsRef.address(), bufferArray, bufferOffset + position2, max2, directBuffer.address() + i4, max, i2, i3);
                                        Reference.reachabilityFence(byteBuffer);
                                        i5 = position2;
                                        deflateBytesBytes = deflateBytesBuffer2;
                                        deflaterZStreamRef = r2;
                                        r3 = directBuffer;
                                        byteBuffer2 = r6;
                                    } finally {
                                    }
                                } else {
                                    deflateBytesBytes = deflateBytesBytes(deflater.zsRef.address(), bufferArray, bufferOffset + position2, max2, ZipUtils.getBufferArray(byteBuffer), ZipUtils.getBufferOffset(byteBuffer) + i4, max, i2, i3);
                                    i5 = position2;
                                    deflaterZStreamRef = r2;
                                    r3 = directBuffer;
                                    byteBuffer2 = r6;
                                }
                            }
                        }
                        int i6 = (int) (deflateBytesBytes & ZipUtils.UPPER_UNIXTIME_BOUND);
                        int i7 = (int) (ZipUtils.UPPER_UNIXTIME_BOUND & (deflateBytesBytes >>> 31));
                        if (((deflateBytesBytes >>> 62) & 1) != 0) {
                            deflater.finished = true;
                        }
                        if (i3 != 0 && ((deflateBytesBytes >>> 63) & 1) == 0) {
                            deflater.setParams = z;
                        }
                        if (byteBuffer2 != null) {
                            byteBuffer2.position(i5 + i6);
                        } else {
                            deflater.inputPos = i5 + i6;
                        }
                        r3.position(i4 + i7);
                        deflater.bytesWritten += i7;
                        deflater.bytesRead += i6;
                        return i7;
                    } catch (Throwable th5) {
                        th = th5;
                        r2 = deflaterZStreamRef2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r2 = deflaterZStreamRef2;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public int getAdler() {
        int adler;
        synchronized (this.zsRef) {
            ensureOpen();
            adler = getAdler(this.zsRef.address());
        }
        return adler;
    }

    public int getTotalIn() {
        return (int) getBytesRead();
    }

    public long getBytesRead() {
        long j;
        synchronized (this.zsRef) {
            ensureOpen();
            j = this.bytesRead;
        }
        return j;
    }

    public int getTotalOut() {
        return (int) getBytesWritten();
    }

    public long getBytesWritten() {
        long j;
        synchronized (this.zsRef) {
            ensureOpen();
            j = this.bytesWritten;
        }
        return j;
    }

    public void reset() {
        synchronized (this.zsRef) {
            ensureOpen();
            reset(this.zsRef.address());
            this.finish = $assertionsDisabled;
            this.finished = $assertionsDisabled;
            this.input = ZipUtils.defaultBuf;
            this.inputArray = null;
            this.bytesWritten = 0L;
            this.bytesRead = 0L;
        }
    }

    public void end() {
        synchronized (this.zsRef) {
            this.zsRef.clean();
            if (this.guard != null) {
                this.guard.close();
            }
            this.input = ZipUtils.defaultBuf;
        }
    }

    private void ensureOpen() {
        if (this.zsRef.address() == 0) {
            throw new NullPointerException("Deflater has been closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean shouldFinish() {
        boolean z;
        synchronized (this.zsRef) {
            z = this.finish;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class DeflaterZStreamRef implements Runnable {
        private long address;
        private final Cleaner.Cleanable cleanable;

        private DeflaterZStreamRef(Deflater owner, long addr) {
            this.cleanable = owner != null ? CleanerFactory.cleaner().register(owner, this) : null;
            this.address = addr;
        }

        long address() {
            return this.address;
        }

        void clean() {
            this.cleanable.clean();
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            long addr = this.address;
            this.address = 0L;
            if (addr != 0) {
                Deflater.end(addr);
            }
        }
    }
}
