package java.util.zip;

import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.CloseGuard;
import java.lang.ref.Cleaner;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.util.Objects;
import jdk.internal.ref.CleanerFactory;
import sun.nio.ch.DirectBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Inflater {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long bytesRead;
    private long bytesWritten;
    private boolean finished;

    @ReachabilitySensitive
    private final CloseGuard guard;
    private ByteBuffer input;
    private byte[] inputArray;
    private int inputConsumed;
    private int inputLim;
    private int inputPos;
    private boolean needDict;
    private int outputConsumed;
    private final InflaterZStreamRef zsRef;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void end(long j);

    private static native int getAdler(long j);

    private native long inflateBufferBuffer(long j, long j2, int i, long j3, int i2) throws DataFormatException;

    private native long inflateBufferBytes(long j, long j2, int i, byte[] bArr, int i2, int i3) throws DataFormatException;

    private native long inflateBytesBuffer(long j, byte[] bArr, int i, int i2, long j2, int i3) throws DataFormatException;

    private native long inflateBytesBytes(long j, byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) throws DataFormatException;

    private static native long init(boolean z);

    private static native void reset(long j);

    private static native void setDictionary(long j, byte[] bArr, int i, int i2);

    private static native void setDictionaryBuffer(long j, long j2, int i);

    public Inflater(boolean nowrap) {
        this.input = ZipUtils.defaultBuf;
        this.guard = CloseGuard.get();
        this.zsRef = new InflaterZStreamRef(init(nowrap));
        this.guard.open("end");
    }

    public Inflater() {
        this(false);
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
            this.needDict = false;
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
            this.needDict = false;
        }
    }

    public int getRemaining() {
        int remaining;
        synchronized (this.zsRef) {
            ByteBuffer input = this.input;
            remaining = input == null ? this.inputLim - this.inputPos : input.remaining();
        }
        return remaining;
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
            java.util.zip.Inflater$InflaterZStreamRef r0 = r6.zsRef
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
        throw new UnsupportedOperationException("Method not decompiled: java.util.zip.Inflater.needsInput():boolean");
    }

    public boolean needsDictionary() {
        boolean z;
        synchronized (this.zsRef) {
            z = this.needDict;
        }
        return z;
    }

    public boolean finished() {
        boolean z;
        synchronized (this.zsRef) {
            z = this.finished;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int inflate(byte[] output, int off, int len) throws DataFormatException {
        int i;
        Inflater inflater;
        int inputPos;
        ByteBuffer input;
        long result;
        InflaterZStreamRef inflaterZStreamRef;
        int inputPos2;
        byte[] inputArray;
        int inputOffset;
        if (off < 0 || len < 0 || off > output.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        InflaterZStreamRef inflaterZStreamRef2 = this.zsRef;
        synchronized (inflaterZStreamRef2) {
            try {
                try {
                    ensureOpen();
                    ByteBuffer byteBuffer = this.input;
                    if (byteBuffer == 0) {
                        try {
                            inputPos2 = this.inputPos;
                            try {
                                result = inflateBytesBytes(this.zsRef.address(), this.inputArray, inputPos2, this.inputLim - inputPos2, output, off, len);
                                input = byteBuffer;
                                inflaterZStreamRef = inflaterZStreamRef2;
                                inflater = this;
                            } catch (DataFormatException e) {
                                this.inputPos = inputPos2 + this.inputConsumed;
                                throw e;
                            }
                        } catch (DataFormatException e2) {
                            e = e2;
                            i = 0;
                            inflater = this;
                            inflater.bytesRead += inflater.inputConsumed;
                            inflater.inputConsumed = i;
                            inflater.bytesWritten += inflater.outputConsumed;
                            inflater.outputConsumed = i;
                            throw e;
                        }
                    } else {
                        try {
                            int inputPos3 = byteBuffer.position();
                            try {
                                int inputRem = Math.max(byteBuffer.limit() - inputPos3, 0);
                                try {
                                    if (byteBuffer.isDirect()) {
                                        try {
                                            long inputAddress = ((DirectBuffer) byteBuffer).address();
                                            inputPos = inputPos3;
                                            try {
                                                result = inflateBufferBytes(this.zsRef.address(), inputAddress + inputPos3, inputRem, output, off, len);
                                                Reference.reachabilityFence(byteBuffer);
                                                input = byteBuffer;
                                                inflaterZStreamRef = inflaterZStreamRef2;
                                                inflater = this;
                                            } catch (Throwable th) {
                                                th = th;
                                                Reference.reachabilityFence(byteBuffer);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } else {
                                        inputPos = inputPos3;
                                        try {
                                            inputArray = ZipUtils.getBufferArray(byteBuffer);
                                            i = 0;
                                            try {
                                                inputOffset = ZipUtils.getBufferOffset(byteBuffer);
                                                input = byteBuffer;
                                                inflaterZStreamRef = inflaterZStreamRef2;
                                                inflater = this;
                                            } catch (DataFormatException e3) {
                                                e = e3;
                                                input = byteBuffer;
                                                inflater = this;
                                                try {
                                                    input.position(inputPos + inflater.inputConsumed);
                                                    throw e;
                                                } catch (DataFormatException e4) {
                                                    e = e4;
                                                    inflater.bytesRead += inflater.inputConsumed;
                                                    inflater.inputConsumed = i;
                                                    inflater.bytesWritten += inflater.outputConsumed;
                                                    inflater.outputConsumed = i;
                                                    throw e;
                                                }
                                            }
                                        } catch (DataFormatException e5) {
                                            e = e5;
                                            i = 0;
                                        }
                                        try {
                                            result = inflateBytesBytes(this.zsRef.address(), inputArray, inputOffset + inputPos, inputRem, output, off, len);
                                        } catch (DataFormatException e6) {
                                            e = e6;
                                            input.position(inputPos + inflater.inputConsumed);
                                            throw e;
                                        }
                                    }
                                    inputPos2 = inputPos;
                                } catch (DataFormatException e7) {
                                    e = e7;
                                    i = 0;
                                    input = byteBuffer;
                                    inflater = this;
                                }
                            } catch (DataFormatException e8) {
                                e = e8;
                                inputPos = inputPos3;
                                i = 0;
                                input = byteBuffer;
                                inflater = this;
                            }
                        } catch (DataFormatException e9) {
                            e = e9;
                            i = 0;
                            inflater = this;
                        }
                    }
                    int read = (int) (result & ZipUtils.UPPER_UNIXTIME_BOUND);
                    int written = (int) (ZipUtils.UPPER_UNIXTIME_BOUND & (result >>> 31));
                    if (((result >>> 62) & 1) != 0) {
                        inflater.finished = true;
                    }
                    if (((result >>> 63) & 1) != 0) {
                        inflater.needDict = true;
                    }
                    if (input != null) {
                        input.position(inputPos2 + read);
                    } else {
                        inflater.inputPos = inputPos2 + read;
                    }
                    inflater.bytesWritten += written;
                    inflater.bytesRead += read;
                    return written;
                } catch (Throwable th3) {
                    e = th3;
                    throw e;
                }
            } catch (Throwable th4) {
                e = th4;
                throw e;
            }
        }
        throw e;
    }

    public int inflate(byte[] output) throws DataFormatException {
        return inflate(output, 0, output.length);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public int inflate(java.nio.ByteBuffer r30) throws java.util.zip.DataFormatException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.zip.Inflater.inflate(java.nio.ByteBuffer):int");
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
            this.guard.close();
            this.input = ZipUtils.defaultBuf;
            this.inputArray = null;
            this.finished = false;
            this.needDict = false;
            this.bytesWritten = 0L;
            this.bytesRead = 0L;
        }
    }

    public void end() {
        synchronized (this.zsRef) {
            this.zsRef.clean();
            this.guard.close();
            this.input = ZipUtils.defaultBuf;
            this.inputArray = null;
        }
    }

    private void ensureOpen() {
        if (this.zsRef.address() == 0) {
            throw new NullPointerException("Inflater has been closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class InflaterZStreamRef implements Runnable {
        private long address;
        private final Cleaner.Cleanable cleanable;

        private InflaterZStreamRef(Inflater owner, long addr) {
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
                Inflater.end(addr);
            }
        }
    }
}
