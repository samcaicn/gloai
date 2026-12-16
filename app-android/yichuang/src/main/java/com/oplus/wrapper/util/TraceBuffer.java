package com.oplus.wrapper.util;

import com.android.internal.util.TraceBuffer;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Queue;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TraceBuffer<P, S extends P, T extends P> {
    private final com.android.internal.util.TraceBuffer<P, S, T> mTraceBuffer;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ProtoProvider<P, S extends P, T extends P> {
        byte[] getBytes(P p);

        int getItemSize(P p);

        void write(S s, Queue<T> queue, OutputStream outputStream) throws IOException;
    }

    public TraceBuffer(int bufferCapacity, ProtoProvider<P, S, T> protoProvider, Consumer<T> protoDequeuedCallback) {
        ProtoProviderInner<P, S, T> pstProtoProviderInner = new ProtoProviderInner<>(protoProvider);
        this.mTraceBuffer = new com.android.internal.util.TraceBuffer<>(bufferCapacity, pstProtoProviderInner, protoDequeuedCallback);
    }

    public void resetBuffer() {
        this.mTraceBuffer.resetBuffer();
    }

    public int getBufferSize() {
        return this.mTraceBuffer.getBufferSize();
    }

    public void add(T proto) {
        this.mTraceBuffer.add(proto);
    }

    public void writeTraceToFile(File traceFile, S encapsulatingProto) throws IOException {
        this.mTraceBuffer.writeTraceToFile(traceFile, encapsulatingProto);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class ProtoProviderInner<P, S extends P, T extends P> implements TraceBuffer.ProtoProvider<P, S, T> {
        private final ProtoProvider<P, S, T> mProtoProvider;

        public ProtoProviderInner(ProtoProvider<P, S, T> protoProvider) {
            this.mProtoProvider = protoProvider;
        }

        public int getItemSize(P p) {
            return this.mProtoProvider.getItemSize(p);
        }

        public byte[] getBytes(P p) {
            return this.mProtoProvider.getBytes(p);
        }

        public void write(S s, Queue<T> queue, OutputStream outputStream) throws IOException {
            this.mProtoProvider.write(s, queue, outputStream);
        }
    }
}
