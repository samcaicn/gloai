package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.VoidChannelPromise;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.handler.codec.http2.Http2FrameCodec;
import io.netty.handler.codec.http2.Http2Stream;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Http2MultiplexCodec extends Http2FrameCodec {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MIN_HTTP2_FRAME_SIZE = 9;
    public volatile ChannelHandlerContext ctx;
    private DefaultHttp2StreamChannel head;
    private int idCount;
    private final ChannelHandler inboundStreamHandler;
    private int initialOutboundStreamWindow;
    private boolean parentReadInProgress;
    private DefaultHttp2StreamChannel tail;
    private final ChannelHandler upgradeStreamHandler;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2StreamChannel.class);
    private static final ChannelFutureListener CHILD_CHANNEL_REGISTRATION_LISTENER = new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.1
        @Override // io.netty.util.concurrent.GenericFutureListener
        public void operationComplete(ChannelFuture channelFuture) {
            Http2MultiplexCodec.registerDone(channelFuture);
        }
    };
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final ClosedChannelException CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) ThrowableUtil.unknownStackTrace(new ClosedChannelException(), DefaultHttp2StreamChannel.Http2ChannelUnsafe.class, "write(...)");

    /* renamed from: io.netty.handler.codec.http2.Http2MultiplexCodec$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

        static {
            int[] iArr = new int[Http2Stream.State.values().length];
            $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = iArr;
            try {
                iArr[Http2Stream.State.HALF_CLOSED_REMOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream.State.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream.State.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class DefaultHttp2StreamChannel extends DefaultAttributeMap implements Http2StreamChannel {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        private final ChannelId channelId;
        private final ChannelPromise closePromise;
        private boolean firstFrameWritten;
        private Queue<Object> inboundBuffer;
        public DefaultHttp2StreamChannel next;
        private final boolean outbound;
        private boolean outboundClosed;
        private final ChannelPipeline pipeline;
        public DefaultHttp2StreamChannel previous;
        private boolean readInProgress;
        private volatile boolean registered;
        private final Http2FrameCodec.DefaultHttp2FrameStream stream;
        private volatile boolean writable;
        private final Http2StreamChannelConfig config = new Http2StreamChannelConfig(this);
        private final Http2ChannelUnsafe unsafe = new Http2ChannelUnsafe();

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public final class Http2ChannelUnsafe implements Channel.Unsafe {
            public static final /* synthetic */ boolean $assertionsDisabled = false;
            private boolean closeInitiated;
            private boolean readEOS;
            private RecvByteBufAllocator.Handle recvHandle;
            private final VoidChannelPromise unsafeVoidPromise;
            private boolean writeDoneAndNoFlush;

            private Http2ChannelUnsafe() {
                this.unsafeVoidPromise = new VoidChannelPromise(DefaultHttp2StreamChannel.this, false);
            }

            private void fireChannelInactiveAndDeregister(final ChannelPromise channelPromise, final boolean z) {
                if (channelPromise.setUncancellable()) {
                    if (!DefaultHttp2StreamChannel.this.registered) {
                        channelPromise.setSuccess();
                    } else {
                        invokeLater(new Runnable() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (z) {
                                    DefaultHttp2StreamChannel.this.pipeline.fireChannelInactive();
                                }
                                if (DefaultHttp2StreamChannel.this.registered) {
                                    DefaultHttp2StreamChannel.this.registered = false;
                                    DefaultHttp2StreamChannel.this.pipeline.fireChannelUnregistered();
                                }
                                Http2ChannelUnsafe.this.safeSetSuccess(channelPromise);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void firstWriteComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
                Throwable cause = channelFuture.cause();
                if (cause == null) {
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                    defaultHttp2StreamChannel.writabilityChanged(Http2MultiplexCodec.this.isWritable(defaultHttp2StreamChannel.stream));
                    channelPromise.setSuccess();
                } else {
                    closeForcibly();
                    channelPromise.setFailure(wrapStreamClosedError(cause));
                }
            }

            private void invokeLater(Runnable runnable) {
                try {
                    DefaultHttp2StreamChannel.this.eventLoop().execute(runnable);
                } catch (RejectedExecutionException e) {
                    Http2MultiplexCodec.logger.warn("Can't invoke task later as EventLoop rejected it", (Throwable) e);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void safeSetSuccess(ChannelPromise channelPromise) {
                if ((channelPromise instanceof VoidChannelPromise) || channelPromise.trySuccess()) {
                    return;
                }
                Http2MultiplexCodec.logger.warn("Failed to mark a promise as success because it is done already: {}", channelPromise);
            }

            private Http2StreamFrame validateStreamFrame(Http2StreamFrame http2StreamFrame) {
                if (http2StreamFrame.stream() == null || http2StreamFrame.stream() == DefaultHttp2StreamChannel.this.stream) {
                    return http2StreamFrame;
                }
                String obj = http2StreamFrame.toString();
                ReferenceCountUtil.release(http2StreamFrame);
                throw new IllegalArgumentException("Stream " + http2StreamFrame.stream() + " must not be set on the frame: " + obj);
            }

            private Throwable wrapStreamClosedError(Throwable th) {
                return ((th instanceof Http2Exception) && ((Http2Exception) th).error() == Http2Error.STREAM_CLOSED) ? new ClosedChannelException().initCause(th) : th;
            }

            private ChannelFuture write0(Object obj) {
                ChannelPromise newPromise = Http2MultiplexCodec.this.ctx.newPromise();
                Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                http2MultiplexCodec.write(http2MultiplexCodec.ctx, obj, newPromise);
                return newPromise;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void writeComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
                Throwable cause = channelFuture.cause();
                if (cause == null) {
                    channelPromise.setSuccess();
                    return;
                }
                Throwable wrapStreamClosedError = wrapStreamClosedError(cause);
                if (wrapStreamClosedError instanceof ClosedChannelException) {
                    if (!DefaultHttp2StreamChannel.this.config.isAutoClose()) {
                        DefaultHttp2StreamChannel.this.outboundClosed = true;
                    } else {
                        closeForcibly();
                    }
                }
                channelPromise.setFailure(wrapStreamClosedError);
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void beginRead() {
                if (DefaultHttp2StreamChannel.this.readInProgress || !DefaultHttp2StreamChannel.this.isActive()) {
                    return;
                }
                DefaultHttp2StreamChannel.this.readInProgress = true;
                doBeginRead();
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    channelPromise.setFailure((Throwable) new UnsupportedOperationException());
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void close(final ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    if (this.closeInitiated) {
                        if (DefaultHttp2StreamChannel.this.closePromise.isDone()) {
                            channelPromise.setSuccess();
                            return;
                        } else {
                            if (channelPromise instanceof VoidChannelPromise) {
                                return;
                            }
                            DefaultHttp2StreamChannel.this.closePromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.1
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) {
                                    channelPromise.setSuccess();
                                }
                            });
                            return;
                        }
                    }
                    this.closeInitiated = true;
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                    Http2MultiplexCodec.this.tryRemoveChildChannelFromReadPendingQueue(defaultHttp2StreamChannel);
                    boolean isActive = DefaultHttp2StreamChannel.this.isActive();
                    if (DefaultHttp2StreamChannel.this.parent().isActive() && !this.readEOS && Http2MultiplexCodec.this.connection().streamMayHaveExisted(DefaultHttp2StreamChannel.this.stream().id())) {
                        write(new DefaultHttp2ResetFrame(Http2Error.CANCEL).stream(DefaultHttp2StreamChannel.this.stream()), DefaultHttp2StreamChannel.this.unsafe().voidPromise());
                        flush();
                    }
                    if (DefaultHttp2StreamChannel.this.inboundBuffer != null) {
                        while (true) {
                            Object poll = DefaultHttp2StreamChannel.this.inboundBuffer.poll();
                            if (poll == null) {
                                break;
                            } else {
                                ReferenceCountUtil.release(poll);
                            }
                        }
                    }
                    DefaultHttp2StreamChannel.this.outboundClosed = true;
                    DefaultHttp2StreamChannel.this.closePromise.setSuccess();
                    channelPromise.setSuccess();
                    fireChannelInactiveAndDeregister(voidPromise(), isActive);
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void closeForcibly() {
                close(DefaultHttp2StreamChannel.this.unsafe().voidPromise());
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    channelPromise.setFailure((Throwable) new UnsupportedOperationException());
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void deregister(ChannelPromise channelPromise) {
                fireChannelInactiveAndDeregister(channelPromise, false);
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void disconnect(ChannelPromise channelPromise) {
                close(channelPromise);
            }

            public void doBeginRead() {
                Object poll;
                boolean z;
                if (DefaultHttp2StreamChannel.this.inboundBuffer != null && (poll = DefaultHttp2StreamChannel.this.inboundBuffer.poll()) != null) {
                    RecvByteBufAllocator.Handle recvBufAllocHandle = recvBufAllocHandle();
                    recvBufAllocHandle.reset(DefaultHttp2StreamChannel.this.config());
                    boolean z2 = false;
                    while (true) {
                        doRead0((Http2Frame) poll, recvBufAllocHandle);
                        if (!this.readEOS) {
                            z = recvBufAllocHandle.continueReading();
                            if (!z) {
                                break;
                            } else {
                                z2 = z;
                            }
                        }
                        poll = DefaultHttp2StreamChannel.this.inboundBuffer.poll();
                        if (poll == null) {
                            z = z2;
                            break;
                        }
                    }
                    if (z && Http2MultiplexCodec.this.parentReadInProgress && !this.readEOS) {
                        DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                        Http2MultiplexCodec.this.addChildChannelToReadPendingQueue(defaultHttp2StreamChannel);
                        return;
                    } else {
                        notifyReadComplete(recvBufAllocHandle);
                        return;
                    }
                }
                if (this.readEOS) {
                    DefaultHttp2StreamChannel.this.unsafe.closeForcibly();
                }
            }

            public void doRead0(Http2Frame http2Frame, RecvByteBufAllocator.Handle handle) {
                DefaultHttp2StreamChannel.this.pipeline().fireChannelRead((Object) http2Frame);
                handle.incMessagesRead(1);
                if (http2Frame instanceof Http2DataFrame) {
                    int initialFlowControlledBytes = ((Http2DataFrame) http2Frame).initialFlowControlledBytes();
                    handle.attemptedBytesRead(initialFlowControlledBytes);
                    handle.lastBytesRead(initialFlowControlledBytes);
                    if (initialFlowControlledBytes != 0) {
                        try {
                            boolean z = this.writeDoneAndNoFlush;
                            Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                            this.writeDoneAndNoFlush = http2MultiplexCodec.onBytesConsumed(http2MultiplexCodec.ctx, DefaultHttp2StreamChannel.this.stream, initialFlowControlledBytes) | z;
                            return;
                        } catch (Http2Exception e) {
                            DefaultHttp2StreamChannel.this.pipeline().fireExceptionCaught((Throwable) e);
                            return;
                        }
                    }
                    return;
                }
                handle.attemptedBytesRead(9);
                handle.lastBytesRead(9);
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void flush() {
                if (!this.writeDoneAndNoFlush || Http2MultiplexCodec.this.parentReadInProgress) {
                    return;
                }
                try {
                    Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                    http2MultiplexCodec.flush0(http2MultiplexCodec.ctx);
                } finally {
                    this.writeDoneAndNoFlush = false;
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public SocketAddress localAddress() {
                return DefaultHttp2StreamChannel.this.parent().unsafe().localAddress();
            }

            public void notifyReadComplete(RecvByteBufAllocator.Handle handle) {
                DefaultHttp2StreamChannel.this.readInProgress = false;
                handle.readComplete();
                DefaultHttp2StreamChannel.this.pipeline().fireChannelReadComplete();
                flush();
                if (this.readEOS) {
                    DefaultHttp2StreamChannel.this.unsafe.closeForcibly();
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public ChannelOutboundBuffer outboundBuffer() {
                return null;
            }

            public void readEOS() {
                this.readEOS = true;
            }

            @Override // io.netty.channel.Channel.Unsafe
            public RecvByteBufAllocator.Handle recvBufAllocHandle() {
                if (this.recvHandle == null) {
                    RecvByteBufAllocator.Handle newHandle = DefaultHttp2StreamChannel.this.config().getRecvByteBufAllocator().newHandle();
                    this.recvHandle = newHandle;
                    newHandle.reset(DefaultHttp2StreamChannel.this.config());
                }
                return this.recvHandle;
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void register(EventLoop eventLoop, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    if (!DefaultHttp2StreamChannel.this.registered) {
                        DefaultHttp2StreamChannel.this.registered = true;
                        if (!DefaultHttp2StreamChannel.this.outbound) {
                            DefaultHttp2StreamChannel.this.pipeline().addLast(Http2MultiplexCodec.this.inboundStreamHandler);
                        }
                        channelPromise.setSuccess();
                        DefaultHttp2StreamChannel.this.pipeline().fireChannelRegistered();
                        if (DefaultHttp2StreamChannel.this.isActive()) {
                            DefaultHttp2StreamChannel.this.pipeline().fireChannelActive();
                            return;
                        }
                        return;
                    }
                    throw new UnsupportedOperationException("Re-register is not supported");
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public SocketAddress remoteAddress() {
                return DefaultHttp2StreamChannel.this.parent().unsafe().remoteAddress();
            }

            @Override // io.netty.channel.Channel.Unsafe
            public ChannelPromise voidPromise() {
                return this.unsafeVoidPromise;
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void write(Object obj, final ChannelPromise channelPromise) {
                if (!channelPromise.setUncancellable()) {
                    ReferenceCountUtil.release(obj);
                    return;
                }
                if (DefaultHttp2StreamChannel.this.isActive() && (!DefaultHttp2StreamChannel.this.outboundClosed || (!(obj instanceof Http2HeadersFrame) && !(obj instanceof Http2DataFrame)))) {
                    try {
                    } finally {
                        try {
                            return;
                        } finally {
                        }
                    }
                    if (obj instanceof Http2StreamFrame) {
                        Http2StreamFrame stream = validateStreamFrame((Http2StreamFrame) obj).stream(DefaultHttp2StreamChannel.this.stream());
                        if (!DefaultHttp2StreamChannel.this.firstFrameWritten && !Http2CodecUtil.isStreamIdValid(DefaultHttp2StreamChannel.this.stream().id())) {
                            if (stream instanceof Http2HeadersFrame) {
                                DefaultHttp2StreamChannel.this.firstFrameWritten = true;
                                ChannelFuture write0 = write0(stream);
                                if (write0.isDone()) {
                                    firstWriteComplete(write0, channelPromise);
                                } else {
                                    write0.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.3
                                        @Override // io.netty.util.concurrent.GenericFutureListener
                                        public void operationComplete(ChannelFuture channelFuture) {
                                            Http2ChannelUnsafe.this.firstWriteComplete(channelFuture, channelPromise);
                                        }
                                    });
                                }
                                return;
                            }
                            ReferenceCountUtil.release(stream);
                            channelPromise.setFailure((Throwable) new IllegalArgumentException("The first frame must be a headers frame. Was: " + stream.name()));
                            return;
                        }
                        ChannelFuture write02 = write0(obj);
                        if (write02.isDone()) {
                            writeComplete(write02, channelPromise);
                        } else {
                            write02.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.4
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) {
                                    Http2ChannelUnsafe.this.writeComplete(channelFuture, channelPromise);
                                }
                            });
                        }
                        return;
                    }
                    String obj2 = obj.toString();
                    ReferenceCountUtil.release(obj);
                    channelPromise.setFailure((Throwable) new IllegalArgumentException("Message must be an " + StringUtil.simpleClassName((Class<?>) Http2StreamFrame.class) + ": " + obj2));
                    return;
                }
                ReferenceCountUtil.release(obj);
                channelPromise.setFailure((Throwable) Http2MultiplexCodec.CLOSED_CHANNEL_EXCEPTION);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public final class Http2StreamChannelConfig extends DefaultChannelConfig {
            public Http2StreamChannelConfig(Channel channel) {
                super(channel);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public MessageSizeEstimator getMessageSizeEstimator() {
                return FlowControlledFrameSizeEstimator.INSTANCE;
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public int getWriteBufferHighWaterMark() {
                return Math.min(DefaultHttp2StreamChannel.this.parent().config().getWriteBufferHighWaterMark(), Http2MultiplexCodec.this.initialOutboundStreamWindow);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public int getWriteBufferLowWaterMark() {
                return Math.min(DefaultHttp2StreamChannel.this.parent().config().getWriteBufferLowWaterMark(), Http2MultiplexCodec.this.initialOutboundStreamWindow);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public WriteBufferWaterMark getWriteBufferWaterMark() {
                int writeBufferHighWaterMark = getWriteBufferHighWaterMark();
                return new WriteBufferWaterMark(writeBufferHighWaterMark, writeBufferHighWaterMark);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
                if (recvByteBufAllocator.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle) {
                    super.setRecvByteBufAllocator(recvByteBufAllocator);
                    return this;
                }
                throw new IllegalArgumentException("allocator.newHandle() must return an object of type: " + RecvByteBufAllocator.ExtendedHandle.class);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            @Deprecated
            public ChannelConfig setWriteBufferHighWaterMark(int i2) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            @Deprecated
            public ChannelConfig setWriteBufferLowWaterMark(int i2) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
                throw new UnsupportedOperationException();
            }
        }

        public DefaultHttp2StreamChannel(Http2FrameCodec.DefaultHttp2FrameStream defaultHttp2FrameStream, boolean z) {
            this.stream = defaultHttp2FrameStream;
            this.outbound = z;
            this.writable = Http2MultiplexCodec.this.initialWritability(defaultHttp2FrameStream);
            ((Http2MultiplexCodecStream) defaultHttp2FrameStream).channel = this;
            DefaultChannelPipeline defaultChannelPipeline = new DefaultChannelPipeline(this) { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.1
                @Override // io.netty.channel.DefaultChannelPipeline
                public void decrementPendingOutboundBytes(long j2) {
                }

                @Override // io.netty.channel.DefaultChannelPipeline
                public void incrementPendingOutboundBytes(long j2) {
                }
            };
            this.pipeline = defaultChannelPipeline;
            this.closePromise = defaultChannelPipeline.newPromise();
            this.channelId = new Http2StreamChannelId(parent().id(), Http2MultiplexCodec.access$404(Http2MultiplexCodec.this));
        }

        @Override // io.netty.channel.Channel
        public ByteBufAllocator alloc() {
            return config().getAllocator();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture bind(SocketAddress socketAddress) {
            return pipeline().bind(socketAddress);
        }

        @Override // io.netty.channel.Channel
        public long bytesBeforeUnwritable() {
            return config().getWriteBufferHighWaterMark();
        }

        @Override // io.netty.channel.Channel
        public long bytesBeforeWritable() {
            return 0L;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture close() {
            return pipeline().close();
        }

        @Override // io.netty.channel.Channel
        public ChannelFuture closeFuture() {
            return this.closePromise;
        }

        @Override // io.netty.channel.Channel
        public ChannelConfig config() {
            return this.config;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress) {
            return pipeline().connect(socketAddress);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture deregister() {
            return pipeline().deregister();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture disconnect() {
            return pipeline().disconnect();
        }

        public boolean equals(Object obj) {
            return this == obj;
        }

        @Override // io.netty.channel.Channel
        public EventLoop eventLoop() {
            return parent().eventLoop();
        }

        public void fireChildRead(Http2Frame http2Frame) {
            if (!isActive()) {
                ReferenceCountUtil.release(http2Frame);
                return;
            }
            if (this.readInProgress) {
                RecvByteBufAllocator.Handle recvBufAllocHandle = this.unsafe.recvBufAllocHandle();
                this.unsafe.doRead0(http2Frame, recvBufAllocHandle);
                if (!recvBufAllocHandle.continueReading()) {
                    Http2MultiplexCodec.this.tryRemoveChildChannelFromReadPendingQueue(this);
                    this.unsafe.notifyReadComplete(recvBufAllocHandle);
                    return;
                } else {
                    Http2MultiplexCodec.this.tryAddChildChannelToReadPendingQueue(this);
                    return;
                }
            }
            if (this.inboundBuffer == null) {
                this.inboundBuffer = new ArrayDeque(4);
            }
            this.inboundBuffer.add(http2Frame);
        }

        public void fireChildReadComplete() {
            Http2ChannelUnsafe http2ChannelUnsafe = this.unsafe;
            http2ChannelUnsafe.notifyReadComplete(http2ChannelUnsafe.recvBufAllocHandle());
        }

        public int hashCode() {
            return id().hashCode();
        }

        @Override // io.netty.channel.Channel
        public ChannelId id() {
            return this.channelId;
        }

        @Override // io.netty.channel.Channel
        public boolean isActive() {
            return isOpen();
        }

        @Override // io.netty.channel.Channel
        public boolean isOpen() {
            return !this.closePromise.isDone();
        }

        @Override // io.netty.channel.Channel
        public boolean isRegistered() {
            return this.registered;
        }

        @Override // io.netty.channel.Channel
        public boolean isWritable() {
            return this.writable;
        }

        @Override // io.netty.channel.Channel
        public SocketAddress localAddress() {
            return parent().localAddress();
        }

        @Override // io.netty.channel.Channel
        public ChannelMetadata metadata() {
            return Http2MultiplexCodec.METADATA;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture newFailedFuture(Throwable th) {
            return pipeline().newFailedFuture(th);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelProgressivePromise newProgressivePromise() {
            return pipeline().newProgressivePromise();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelPromise newPromise() {
            return pipeline().newPromise();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture newSucceededFuture() {
            return pipeline().newSucceededFuture();
        }

        @Override // io.netty.channel.Channel
        public Channel parent() {
            return Http2MultiplexCodec.this.ctx.channel();
        }

        @Override // io.netty.channel.Channel
        public ChannelPipeline pipeline() {
            return this.pipeline;
        }

        @Override // io.netty.channel.Channel
        public SocketAddress remoteAddress() {
            return parent().remoteAddress();
        }

        @Override // io.netty.handler.codec.http2.Http2StreamChannel
        public Http2FrameStream stream() {
            return this.stream;
        }

        public void streamClosed() {
            this.unsafe.readEOS();
            this.unsafe.doBeginRead();
        }

        public String toString() {
            return parent().toString() + "(H2 - " + this.stream + ')';
        }

        @Override // io.netty.channel.Channel
        public Channel.Unsafe unsafe() {
            return this.unsafe;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelPromise voidPromise() {
            return pipeline().voidPromise();
        }

        public void writabilityChanged(boolean z) {
            if (z == this.writable || !isActive()) {
                return;
            }
            this.writable = z;
            pipeline().fireChannelWritabilityChanged();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture write(Object obj) {
            return pipeline().write(obj);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
            return pipeline().writeAndFlush(obj, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return pipeline().bind(socketAddress, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture close(ChannelPromise channelPromise) {
            return pipeline().close(channelPromise);
        }

        @Override // java.lang.Comparable
        public int compareTo(Channel channel) {
            if (this == channel) {
                return 0;
            }
            return id().compareTo(channel.id());
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
            return pipeline().connect(socketAddress, socketAddress2);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture deregister(ChannelPromise channelPromise) {
            return pipeline().deregister(channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture disconnect(ChannelPromise channelPromise) {
            return pipeline().disconnect(channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public Channel flush() {
            pipeline().flush();
            return this;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public Channel read() {
            pipeline().read();
            return this;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
            return pipeline().write(obj, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture writeAndFlush(Object obj) {
            return pipeline().writeAndFlush(obj);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return pipeline().connect(socketAddress, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            return pipeline().connect(socketAddress, socketAddress2, channelPromise);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class FlowControlledFrameSizeEstimator implements MessageSizeEstimator {
        public static final FlowControlledFrameSizeEstimator INSTANCE = new FlowControlledFrameSizeEstimator();
        public static final MessageSizeEstimator.Handle HANDLE_INSTANCE = new MessageSizeEstimator.Handle() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.FlowControlledFrameSizeEstimator.1
            @Override // io.netty.channel.MessageSizeEstimator.Handle
            public int size(Object obj) {
                if (obj instanceof Http2DataFrame) {
                    return (int) Math.min(2147483647L, ((Http2DataFrame) obj).initialFlowControlledBytes() + 9);
                }
                return 9;
            }
        };

        private FlowControlledFrameSizeEstimator() {
        }

        @Override // io.netty.channel.MessageSizeEstimator
        public MessageSizeEstimator.Handle newHandle() {
            return HANDLE_INSTANCE;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Http2MultiplexCodecStream extends Http2FrameCodec.DefaultHttp2FrameStream {
        public DefaultHttp2StreamChannel channel;
    }

    public Http2MultiplexCodec(Http2ConnectionEncoder http2ConnectionEncoder, Http2ConnectionDecoder http2ConnectionDecoder, Http2Settings http2Settings, ChannelHandler channelHandler, ChannelHandler channelHandler2) {
        super(http2ConnectionEncoder, http2ConnectionDecoder, http2Settings);
        this.initialOutboundStreamWindow = 65535;
        this.inboundStreamHandler = channelHandler;
        this.upgradeStreamHandler = channelHandler2;
    }

    public static /* synthetic */ int access$404(Http2MultiplexCodec http2MultiplexCodec) {
        int i2 = http2MultiplexCodec.idCount + 1;
        http2MultiplexCodec.idCount = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initialWritability(Http2FrameCodec.DefaultHttp2FrameStream defaultHttp2FrameStream) {
        return !Http2CodecUtil.isStreamIdValid(defaultHttp2FrameStream.id()) || isWritable(defaultHttp2FrameStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isChildChannelInReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        return (defaultHttp2StreamChannel.previous == null && defaultHttp2StreamChannel.next == null && this.head != defaultHttp2StreamChannel) ? false : true;
    }

    private void onHttp2GoAwayFrame(ChannelHandlerContext channelHandlerContext, final Http2GoAwayFrame http2GoAwayFrame) {
        try {
            forEachActiveStream(new Http2FrameStreamVisitor() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.2
                @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
                public boolean visit(Http2FrameStream http2FrameStream) {
                    int id = http2FrameStream.id();
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = ((Http2MultiplexCodecStream) http2FrameStream).channel;
                    if (id <= http2GoAwayFrame.lastStreamId() || !Http2MultiplexCodec.this.connection().local().isValidStreamId(id)) {
                        return true;
                    }
                    defaultHttp2StreamChannel.pipeline().fireUserEventTriggered((Object) http2GoAwayFrame.retainedDuplicate());
                    return true;
                }
            });
        } catch (Http2Exception e) {
            channelHandlerContext.fireExceptionCaught((Throwable) e);
            channelHandlerContext.close();
        }
    }

    private void onHttp2UpgradeStreamInitialized(ChannelHandlerContext channelHandlerContext, Http2MultiplexCodecStream http2MultiplexCodecStream) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = new DefaultHttp2StreamChannel(http2MultiplexCodecStream, true);
        defaultHttp2StreamChannel.outboundClosed = true;
        defaultHttp2StreamChannel.pipeline().addLast(this.upgradeStreamHandler);
        ChannelFuture register = channelHandlerContext.channel().eventLoop().register(defaultHttp2StreamChannel);
        if (register.isDone()) {
            registerDone(register);
        } else {
            register.addListener((GenericFutureListener<? extends Future<? super Void>>) CHILD_CHANNEL_REGISTRATION_LISTENER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerDone(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            return;
        }
        Channel channel = channelFuture.channel();
        if (channel.isRegistered()) {
            channel.close();
        } else {
            channel.unsafe().closeForcibly();
        }
    }

    private void removeChildChannelFromReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = defaultHttp2StreamChannel.previous;
        DefaultHttp2StreamChannel defaultHttp2StreamChannel3 = defaultHttp2StreamChannel.next;
        if (defaultHttp2StreamChannel3 != null) {
            defaultHttp2StreamChannel3.previous = defaultHttp2StreamChannel2;
        } else {
            this.tail = this.tail.previous;
        }
        if (defaultHttp2StreamChannel2 != null) {
            defaultHttp2StreamChannel2.next = defaultHttp2StreamChannel3;
        } else {
            this.head = this.head.next;
        }
        defaultHttp2StreamChannel.previous = null;
        defaultHttp2StreamChannel.next = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryRemoveChildChannelFromReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        if (isChildChannelInReadPendingQueue(defaultHttp2StreamChannel)) {
            removeChildChannelFromReadPendingQueue(defaultHttp2StreamChannel);
        }
    }

    public final void addChildChannelToReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = this.tail;
        if (defaultHttp2StreamChannel2 == null) {
            this.head = defaultHttp2StreamChannel;
            this.tail = defaultHttp2StreamChannel;
        } else {
            defaultHttp2StreamChannel.previous = defaultHttp2StreamChannel2;
            defaultHttp2StreamChannel2.next = defaultHttp2StreamChannel;
            this.tail = defaultHttp2StreamChannel;
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        this.parentReadInProgress = true;
        super.channelRead(channelHandlerContext, obj);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelReadComplete(ChannelHandlerContext channelHandlerContext) {
        try {
            onChannelReadComplete(channelHandlerContext);
            this.parentReadInProgress = false;
            this.head = null;
            this.tail = null;
            flush0(channelHandlerContext);
            channelReadComplete0(channelHandlerContext);
        } catch (Throwable th) {
            this.parentReadInProgress = false;
            this.head = null;
            this.tail = null;
            flush0(channelHandlerContext);
            throw th;
        }
    }

    public void flush0(ChannelHandlerContext channelHandlerContext) {
        flush(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void handlerAdded0(ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext.executor() == channelHandlerContext.channel().eventLoop()) {
            this.ctx = channelHandlerContext;
            return;
        }
        throw new IllegalStateException("EventExecutor must be EventLoop of Channel");
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder
    public final void handlerRemoved0(ChannelHandlerContext channelHandlerContext) {
        super.handlerRemoved0(channelHandlerContext);
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = this.head;
        while (defaultHttp2StreamChannel != null) {
            DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = defaultHttp2StreamChannel.next;
            defaultHttp2StreamChannel.previous = null;
            defaultHttp2StreamChannel.next = null;
            defaultHttp2StreamChannel = defaultHttp2StreamChannel2;
        }
        this.tail = null;
        this.head = null;
    }

    public final Http2StreamChannel newOutboundStream() {
        return new DefaultHttp2StreamChannel(newStream(), true);
    }

    public boolean onBytesConsumed(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream, int i2) {
        return consumeBytes(http2FrameStream.id(), i2);
    }

    public final void onChannelReadComplete(ChannelHandlerContext channelHandlerContext) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = this.head;
        while (defaultHttp2StreamChannel != null) {
            DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = defaultHttp2StreamChannel.next;
            defaultHttp2StreamChannel.previous = null;
            defaultHttp2StreamChannel.next = null;
            defaultHttp2StreamChannel.fireChildReadComplete();
            defaultHttp2StreamChannel = defaultHttp2StreamChannel2;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2Frame(ChannelHandlerContext channelHandlerContext, Http2Frame http2Frame) {
        if (http2Frame instanceof Http2StreamFrame) {
            Http2StreamFrame http2StreamFrame = (Http2StreamFrame) http2Frame;
            ((Http2MultiplexCodecStream) http2StreamFrame.stream()).channel.fireChildRead(http2StreamFrame);
            return;
        }
        if (http2Frame instanceof Http2GoAwayFrame) {
            onHttp2GoAwayFrame(channelHandlerContext, (Http2GoAwayFrame) http2Frame);
            channelHandlerContext.fireChannelRead((Object) http2Frame);
        } else {
            if (http2Frame instanceof Http2SettingsFrame) {
                Http2Settings http2Settings = ((Http2SettingsFrame) http2Frame).settings();
                if (http2Settings.initialWindowSize() != null) {
                    this.initialOutboundStreamWindow = http2Settings.initialWindowSize().intValue();
                }
                channelHandlerContext.fireChannelRead((Object) http2Frame);
                return;
            }
            channelHandlerContext.fireChannelRead((Object) http2Frame);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2FrameStreamException(ChannelHandlerContext channelHandlerContext, Http2FrameStreamException http2FrameStreamException) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = ((Http2MultiplexCodecStream) http2FrameStreamException.stream()).channel;
        try {
            defaultHttp2StreamChannel.pipeline().fireExceptionCaught(http2FrameStreamException.getCause());
        } finally {
            defaultHttp2StreamChannel.unsafe().closeForcibly();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2StreamStateChanged(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel;
        Http2MultiplexCodecStream http2MultiplexCodecStream = (Http2MultiplexCodecStream) http2FrameStream;
        int i2 = AnonymousClass3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2FrameStream.state().ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && (defaultHttp2StreamChannel = http2MultiplexCodecStream.channel) != null) {
                defaultHttp2StreamChannel.streamClosed();
                return;
            }
            return;
        }
        if (http2MultiplexCodecStream.channel != null) {
            return;
        }
        ChannelFuture register = channelHandlerContext.channel().eventLoop().register(new DefaultHttp2StreamChannel(http2MultiplexCodecStream, false));
        if (register.isDone()) {
            registerDone(register);
        } else {
            register.addListener((GenericFutureListener<? extends Future<? super Void>>) CHILD_CHANNEL_REGISTRATION_LISTENER);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2StreamWritabilityChanged(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream, boolean z) {
        ((Http2MultiplexCodecStream) http2FrameStream).channel.writabilityChanged(z);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public void onHttpClientUpgrade() {
        if (this.upgradeStreamHandler != null) {
            super.onHttpClientUpgrade();
            Http2MultiplexCodecStream newStream = newStream();
            newStream.setStreamAndProperty(this.streamKey, connection().stream(1));
            onHttp2UpgradeStreamInitialized(this.ctx, newStream);
            return;
        }
        throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Client is misconfigured for upgrade requests", new Object[0]);
    }

    public final void tryAddChildChannelToReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        if (isChildChannelInReadPendingQueue(defaultHttp2StreamChannel)) {
            return;
        }
        addChildChannelToReadPendingQueue(defaultHttp2StreamChannel);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public Http2MultiplexCodecStream newStream() {
        return new Http2MultiplexCodecStream();
    }
}
