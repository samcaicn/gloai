package com.ttnet.org.chromium.net.impl;

import android.net.TrafficStats;
import android.os.Build;
import android.util.Log;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.InlineExecutionProhibitedException;
import com.ttnet.org.chromium.net.ThreadStatsUid;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UploadDataSink;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.UrlResponseInfo;
import com.ttnet.org.chromium.net.impl.VersionSafeCallbacks;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class JavaUrlRequest extends UrlRequestBase {
    private static final int DEFAULT_CHUNK_LENGTH = 8192;
    private static final int DEFAULT_UPLOAD_BUFFER_SIZE = 8192;
    private static final String TAG = "JavaUrlRequest";
    private static final String USER_AGENT = "User-Agent";
    private static final String X_ANDROID = "X-Android";
    private static final String X_ANDROID_SELECTED_TRANSPORT = "X-Android-Selected-Transport";
    private volatile int mAdditionalStatusDetails;
    private final boolean mAllowDirectExecutor;
    private final AsyncUrlRequestCallback mCallbackAsync;
    private String mCurrentUrl;
    private HttpURLConnection mCurrentUrlConnection;
    private final Executor mExecutor;
    private String mInitialMethod;
    private OutputStreamDataSink mOutputStreamDataSink;
    private String mPendingRedirectUrl;
    private final Map<String, String> mRequestHeaders;
    private ReadableByteChannel mResponseChannel;
    private final AtomicReference<Integer> mState;
    private VersionSafeCallbacks.UploadDataProviderWrapper mUploadDataProvider;
    private Executor mUploadExecutor;
    private final AtomicBoolean mUploadProviderClosed;
    private final List<String> mUrlChain;
    private UrlResponseInfoImpl mUrlResponseInfo;
    private final String mUserAgent;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class AsyncUrlRequestCallback {
        final VersionSafeCallbacks.UrlRequestCallback mCallback;
        final Executor mFallbackExecutor;
        final Executor mUserExecutor;
        final /* synthetic */ JavaUrlRequest this$0;

        AsyncUrlRequestCallback(JavaUrlRequest javaUrlRequest, UrlRequest.Callback callback, Executor executor) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            this.this$0 = javaUrlRequest;
            this.mCallback = new VersionSafeCallbacks.UrlRequestCallback(callback);
            if (javaUrlRequest.mAllowDirectExecutor) {
                this.mUserExecutor = executor2;
                this.mFallbackExecutor = null;
            } else {
                this.mUserExecutor = new DirectPreventingExecutor(executor2);
                this.mFallbackExecutor = executor2;
            }
        }

        void execute(CheckedRunnable checkedRunnable) {
            try {
                this.mUserExecutor.execute(JavaUrlRequest.access$3400(this.this$0, (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite")));
            } catch (RejectedExecutionException e2) {
                this.this$0.enterErrorState(new CronetExceptionImpl("Exception posting task to executor", e2));
            }
        }

        void onCanceled(final UrlResponseInfo urlResponseInfo) {
            this.this$0.closeResponseChannel();
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback.this.mCallback.onCanceled(AsyncUrlRequestCallback.this.this$0, urlResponseInfo);
                    } catch (Exception e2) {
                        Log.e(JavaUrlRequest.TAG, "Exception in onCanceled method", e2);
                    }
                }
            });
        }

        void onFailed(final UrlResponseInfo urlResponseInfo, final CronetException cronetException) {
            this.this$0.closeResponseChannel();
            Runnable runnable = new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback.this.mCallback.onFailed(AsyncUrlRequestCallback.this.this$0, urlResponseInfo, cronetException);
                    } catch (Exception e2) {
                        Log.e(JavaUrlRequest.TAG, "Exception in onFailed method", e2);
                    }
                }
            };
            try {
                this.mUserExecutor.execute(runnable);
            } catch (InlineExecutionProhibitedException unused) {
                Executor executor = this.mFallbackExecutor;
                if (executor != null) {
                    executor.execute(runnable);
                }
            }
        }

        void onReadCompleted(final UrlResponseInfo urlResponseInfo, final ByteBuffer byteBuffer) {
            execute(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.4
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    if (AsyncUrlRequestCallback.this.this$0.mState.compareAndSet(5, 4)) {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        asyncUrlRequestCallback.mCallback.onReadCompleted(asyncUrlRequestCallback.this$0, urlResponseInfo, byteBuffer);
                    }
                }
            });
        }

        void onRedirectReceived(final UrlResponseInfo urlResponseInfo, final String str) {
            execute(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.2
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                    asyncUrlRequestCallback.mCallback.onRedirectReceived(asyncUrlRequestCallback.this$0, urlResponseInfo, str);
                }
            });
        }

        void onResponseStarted(UrlResponseInfo urlResponseInfo) {
            execute(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.3
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    if (AsyncUrlRequestCallback.this.this$0.mState.compareAndSet(1, 4)) {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = asyncUrlRequestCallback.mCallback;
                        JavaUrlRequest javaUrlRequest = asyncUrlRequestCallback.this$0;
                        urlRequestCallback.onResponseStarted(javaUrlRequest, javaUrlRequest.mUrlResponseInfo, "");
                    }
                }
            });
        }

        void onSucceeded(final UrlResponseInfo urlResponseInfo) {
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback.this.mCallback.onSucceeded(AsyncUrlRequestCallback.this.this$0, urlResponseInfo);
                    } catch (Exception e2) {
                        Log.e(JavaUrlRequest.TAG, "Exception in onSucceeded method", e2);
                    }
                }
            });
        }

        void sendStatus(final VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, final int i) {
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    urlRequestStatusListener.onStatus(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface CheckedRunnable {
        void run() throws Exception;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class DirectPreventingExecutor implements Executor {
        private final Executor mDelegate;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        private static final class InlineCheckingRunnable implements Runnable {
            private Thread mCallingThread;
            private final Runnable mCommand;
            private InlineExecutionProhibitedException mExecutedInline;

            private InlineCheckingRunnable(Runnable runnable, Thread thread) {
                this.mCommand = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
                this.mCallingThread = thread;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Thread.currentThread() == this.mCallingThread) {
                    this.mExecutedInline = new InlineExecutionProhibitedException();
                } else {
                    this.mCommand.run();
                }
            }
        }

        DirectPreventingExecutor(Executor executor) {
            this.mDelegate = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            InlineCheckingRunnable inlineCheckingRunnable = new InlineCheckingRunnable((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), Thread.currentThread());
            this.mDelegate.execute(inlineCheckingRunnable);
            if (inlineCheckingRunnable.mExecutedInline != null) {
                throw inlineCheckingRunnable.mExecutedInline;
            }
            inlineCheckingRunnable.mCallingThread = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private final class OutputStreamDataSink extends UploadDataSink {
        ByteBuffer mBuffer;
        final Executor mExecutor;
        WritableByteChannel mOutputChannel;
        final AtomicBoolean mOutputChannelClosed;
        final AtomicReference<Integer> mSinkState;
        long mTotalBytes;
        final VersionSafeCallbacks.UploadDataProviderWrapper mUploadProvider;
        final HttpURLConnection mUrlConnection;
        OutputStream mUrlConnectionOutputStream;
        final Executor mUserUploadExecutor;
        long mWrittenBytes;
        final /* synthetic */ JavaUrlRequest this$0;

        OutputStreamDataSink(JavaUrlRequest javaUrlRequest, Executor executor, Executor executor2, HttpURLConnection httpURLConnection, VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper) {
            Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite");
            this.this$0 = javaUrlRequest;
            this.mSinkState = new AtomicReference<>(3);
            this.mOutputChannelClosed = new AtomicBoolean(false);
            this.mUserUploadExecutor = new Executor(this, javaUrlRequest, executor3) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.1
                final /* synthetic */ OutputStreamDataSink this$1;
                final /* synthetic */ JavaUrlRequest val$this$0;
                final /* synthetic */ Executor val$userExecutor;

                {
                    Executor executor5 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor3, Executor.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$userExecutor = executor5;
                }

                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    try {
                        this.val$userExecutor.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
                    } catch (RejectedExecutionException e2) {
                        this.this$1.this$0.enterUploadErrorState(e2);
                    }
                }
            };
            this.mExecutor = executor4;
            this.mUrlConnection = httpURLConnection;
            this.mUploadProvider = uploadDataProviderWrapper;
        }

        static /* synthetic */ void access$500(OutputStreamDataSink outputStreamDataSink, CheckedRunnable checkedRunnable) {
            outputStreamDataSink.executeOnUploadExecutor((CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite"));
        }

        private void executeOnUploadExecutor(CheckedRunnable checkedRunnable) {
            try {
                this.mUserUploadExecutor.execute(JavaUrlRequest.access$800(this.this$0, (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite")));
            } catch (RejectedExecutionException e2) {
                this.this$0.enterUploadErrorState(e2);
            }
        }

        void closeOutputChannel() throws IOException {
            if (this.mOutputChannel == null || !this.mOutputChannelClosed.compareAndSet(false, true)) {
                return;
            }
            this.mOutputChannel.close();
        }

        void finish() throws IOException {
            closeOutputChannel();
            this.this$0.fireGetHeaders();
        }

        @Override // com.ttnet.org.chromium.net.UploadDataSink
        public void onReadError(Exception exc) {
            this.this$0.enterUploadErrorState(exc);
        }

        @Override // com.ttnet.org.chromium.net.UploadDataSink
        public void onReadSucceeded(final boolean z) {
            if (this.mSinkState.compareAndSet(0, 2)) {
                this.mExecutor.execute(JavaUrlRequest.access$600(this.this$0, new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.2
                    @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                    public void run() throws Exception {
                        OutputStreamDataSink.this.mBuffer.flip();
                        OutputStreamDataSink outputStreamDataSink = OutputStreamDataSink.this;
                        long j = outputStreamDataSink.mTotalBytes;
                        if (j != -1 && j - outputStreamDataSink.mWrittenBytes < outputStreamDataSink.mBuffer.remaining()) {
                            OutputStreamDataSink outputStreamDataSink2 = OutputStreamDataSink.this;
                            outputStreamDataSink2.this$0.enterUploadErrorState(new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", Long.valueOf(outputStreamDataSink2.mWrittenBytes + outputStreamDataSink2.mBuffer.remaining()), Long.valueOf(OutputStreamDataSink.this.mTotalBytes))));
                            return;
                        }
                        while (OutputStreamDataSink.this.mBuffer.hasRemaining()) {
                            OutputStreamDataSink.this.mWrittenBytes += r0.mOutputChannel.write(r0.mBuffer);
                        }
                        OutputStreamDataSink.this.mUrlConnectionOutputStream.flush();
                        OutputStreamDataSink outputStreamDataSink3 = OutputStreamDataSink.this;
                        long j2 = outputStreamDataSink3.mWrittenBytes;
                        long j3 = outputStreamDataSink3.mTotalBytes;
                        if (j2 < j3 || (j3 == -1 && !z)) {
                            OutputStreamDataSink.this.mBuffer.clear();
                            OutputStreamDataSink.this.mSinkState.set(0);
                            OutputStreamDataSink.access$500(OutputStreamDataSink.this, new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.2.1
                                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                                public void run() throws Exception {
                                    OutputStreamDataSink outputStreamDataSink4 = OutputStreamDataSink.this;
                                    outputStreamDataSink4.mUploadProvider.read(outputStreamDataSink4, outputStreamDataSink4.mBuffer);
                                }
                            });
                            return;
                        }
                        OutputStreamDataSink outputStreamDataSink4 = OutputStreamDataSink.this;
                        long j4 = outputStreamDataSink4.mTotalBytes;
                        if (j4 != -1) {
                            long j5 = outputStreamDataSink4.mWrittenBytes;
                            if (j4 != j5) {
                                outputStreamDataSink4.this$0.enterUploadErrorState(new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", Long.valueOf(j5), Long.valueOf(OutputStreamDataSink.this.mTotalBytes))));
                                return;
                            }
                        }
                        outputStreamDataSink4.finish();
                    }
                }));
                return;
            }
            throw new IllegalStateException("Not expecting a read result, expecting: " + this.mSinkState.get());
        }

        @Override // com.ttnet.org.chromium.net.UploadDataSink
        public void onRewindError(Exception exc) {
            this.this$0.enterUploadErrorState(exc);
        }

        @Override // com.ttnet.org.chromium.net.UploadDataSink
        public void onRewindSucceeded() {
            if (!this.mSinkState.compareAndSet(1, 2)) {
                throw new IllegalStateException("Not expecting a read result");
            }
            startRead();
        }

        void start(final boolean z) {
            executeOnUploadExecutor(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.4
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    ByteBuffer allocateDirect;
                    OutputStreamDataSink outputStreamDataSink = OutputStreamDataSink.this;
                    outputStreamDataSink.mTotalBytes = outputStreamDataSink.mUploadProvider.getLength();
                    OutputStreamDataSink outputStreamDataSink2 = OutputStreamDataSink.this;
                    long j = outputStreamDataSink2.mTotalBytes;
                    if (j == 0) {
                        outputStreamDataSink2.finish();
                        return;
                    }
                    if (j <= 0 || j >= 8192) {
                        outputStreamDataSink2 = OutputStreamDataSink.this;
                        allocateDirect = ByteBuffer.allocateDirect(8192);
                    } else {
                        allocateDirect = ByteBuffer.allocateDirect(((int) j) + 1);
                    }
                    outputStreamDataSink2.mBuffer = allocateDirect;
                    OutputStreamDataSink outputStreamDataSink3 = OutputStreamDataSink.this;
                    long j2 = outputStreamDataSink3.mTotalBytes;
                    if (j2 <= 0 || j2 > 2147483647L) {
                        OutputStreamDataSink outputStreamDataSink4 = OutputStreamDataSink.this;
                        long j3 = outputStreamDataSink4.mTotalBytes;
                        if (j3 <= 2147483647L || Build.VERSION.SDK_INT < 19) {
                            OutputStreamDataSink.this.mUrlConnection.setChunkedStreamingMode(8192);
                        } else {
                            outputStreamDataSink4.mUrlConnection.setFixedLengthStreamingMode(j3);
                        }
                    } else {
                        outputStreamDataSink3.mUrlConnection.setFixedLengthStreamingMode((int) j2);
                    }
                    if (z) {
                        OutputStreamDataSink.this.startRead();
                        return;
                    }
                    OutputStreamDataSink.this.mSinkState.set(1);
                    OutputStreamDataSink outputStreamDataSink5 = OutputStreamDataSink.this;
                    outputStreamDataSink5.mUploadProvider.rewind(outputStreamDataSink5);
                }
            });
        }

        void startRead() {
            this.mExecutor.execute(JavaUrlRequest.access$600(this.this$0, new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.3
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    OutputStreamDataSink outputStreamDataSink = OutputStreamDataSink.this;
                    if (outputStreamDataSink.mOutputChannel == null) {
                        outputStreamDataSink.this$0.mAdditionalStatusDetails = 10;
                        OutputStreamDataSink.this.mUrlConnection.setDoOutput(true);
                        OutputStreamDataSink.this.mUrlConnection.connect();
                        OutputStreamDataSink.this.this$0.mAdditionalStatusDetails = 12;
                        OutputStreamDataSink outputStreamDataSink2 = OutputStreamDataSink.this;
                        outputStreamDataSink2.mUrlConnectionOutputStream = outputStreamDataSink2.mUrlConnection.getOutputStream();
                        OutputStreamDataSink outputStreamDataSink3 = OutputStreamDataSink.this;
                        outputStreamDataSink3.mOutputChannel = Channels.newChannel(outputStreamDataSink3.mUrlConnectionOutputStream);
                    }
                    OutputStreamDataSink.this.mSinkState.set(0);
                    OutputStreamDataSink.access$500(OutputStreamDataSink.this, new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.OutputStreamDataSink.3.1
                        @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                        public void run() throws Exception {
                            OutputStreamDataSink outputStreamDataSink4 = OutputStreamDataSink.this;
                            outputStreamDataSink4.mUploadProvider.read(outputStreamDataSink4, outputStreamDataSink4.mBuffer);
                        }
                    });
                }
            }));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class SerializingExecutor implements Executor {
        private final Runnable mRunTasks;
        private boolean mRunning;
        private final ArrayDeque<Runnable> mTaskQueue;
        private final Executor mUnderlyingExecutor;

        SerializingExecutor(Executor executor) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            this.mRunTasks = new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.SerializingExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (SerializingExecutor.this.mTaskQueue) {
                        if (SerializingExecutor.this.mRunning) {
                            return;
                        }
                        Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(SerializingExecutor.this.mTaskQueue.pollFirst(), Runnable.class, "com.byted.broadcast.lite");
                        SerializingExecutor.this.mRunning = runnable != null;
                        while (runnable != null) {
                            try {
                                runnable.run();
                                synchronized (SerializingExecutor.this.mTaskQueue) {
                                    runnable = (Runnable) ZeusTransformUtils.preCheckCast(SerializingExecutor.this.mTaskQueue.pollFirst(), Runnable.class, "com.byted.broadcast.lite");
                                    SerializingExecutor.this.mRunning = runnable != null;
                                }
                            } catch (Throwable th) {
                                synchronized (SerializingExecutor.this.mTaskQueue) {
                                    SerializingExecutor.this.mRunning = false;
                                    try {
                                        SerializingExecutor.this.mUnderlyingExecutor.execute(SerializingExecutor.this.mRunTasks);
                                    } catch (RejectedExecutionException unused) {
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                }
            };
            this.mTaskQueue = new ArrayDeque<>();
            this.mUnderlyingExecutor = executor2;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            synchronized (this.mTaskQueue) {
                this.mTaskQueue.addLast(runnable2);
                try {
                    this.mUnderlyingExecutor.execute(this.mRunTasks);
                } catch (RejectedExecutionException unused) {
                    this.mTaskQueue.removeLast();
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private @interface SinkState {
        public static final int AWAITING_READ_RESULT = 0;
        public static final int AWAITING_REWIND_RESULT = 1;
        public static final int NOT_STARTED = 3;
        public static final int UPLOADING = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private @interface State {
        public static final int AWAITING_FOLLOW_REDIRECT = 3;
        public static final int AWAITING_READ = 4;
        public static final int CANCELLED = 8;
        public static final int COMPLETE = 7;
        public static final int ERROR = 6;
        public static final int NOT_STARTED = 0;
        public static final int READING = 5;
        public static final int REDIRECT_RECEIVED = 2;
        public static final int STARTED = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JavaUrlRequest(UrlRequest.Callback callback, Executor executor, Executor executor2, String str, String str2, boolean z, boolean z2, int i, boolean z3, int i2) {
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite");
        this.mRequestHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.mUrlChain = new ArrayList();
        this.mState = new AtomicReference<>(0);
        this.mUploadProviderClosed = new AtomicBoolean(false);
        this.mAdditionalStatusDetails = -1;
        Objects.requireNonNull(str, "URL is required");
        Objects.requireNonNull(callback, "Listener is required");
        Objects.requireNonNull(executor3, "Executor is required");
        Objects.requireNonNull(executor4, "userExecutor is required");
        this.mAllowDirectExecutor = z;
        this.mCallbackAsync = new AsyncUrlRequestCallback(this, callback, executor4);
        this.mExecutor = new SerializingExecutor(new Executor(this, executor3, z2 ? i : TrafficStats.getThreadStatsTag(), z3, i2) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.1
            final /* synthetic */ JavaUrlRequest this$0;
            final /* synthetic */ Executor val$executor;
            final /* synthetic */ int val$trafficStatsTagToUse;
            final /* synthetic */ int val$trafficStatsUid;
            final /* synthetic */ boolean val$trafficStatsUidSet;

            {
                Executor executor5 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor3, Executor.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$executor = executor5;
                this.val$trafficStatsTagToUse = r5;
                this.val$trafficStatsUidSet = z3;
                this.val$trafficStatsUid = i2;
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.val$executor.execute(new Runnable(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.1.1
                    final /* synthetic */ AnonymousClass1 this$1;
                    final /* synthetic */ Runnable val$command;

                    {
                        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(r4, Runnable.class, "com.byted.broadcast.lite");
                        this.this$1 = this;
                        this.val$command = runnable2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        int threadStatsTag = TrafficStats.getThreadStatsTag();
                        TrafficStats.setThreadStatsTag(this.this$1.val$trafficStatsTagToUse);
                        AnonymousClass1 anonymousClass1 = this.this$1;
                        if (anonymousClass1.val$trafficStatsUidSet) {
                            ThreadStatsUid.set(anonymousClass1.val$trafficStatsUid);
                        }
                        try {
                            this.val$command.run();
                        } finally {
                            if (this.this$1.val$trafficStatsUidSet) {
                                ThreadStatsUid.clear();
                            }
                            TrafficStats.setThreadStatsTag(threadStatsTag);
                        }
                    }
                });
            }
        });
        this.mCurrentUrl = str;
        this.mUserAgent = str2;
    }

    static /* synthetic */ void access$1600(JavaUrlRequest javaUrlRequest, Map map) {
        javaUrlRequest.fireRedirectReceived((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ ReadableByteChannel access$1802(JavaUrlRequest javaUrlRequest, ReadableByteChannel readableByteChannel) {
        ReadableByteChannel readableByteChannel2 = (ReadableByteChannel) ZeusTransformUtils.wrapperContextForParams(readableByteChannel, ReadableByteChannel.class, "com.byted.broadcast.lite");
        javaUrlRequest.mResponseChannel = readableByteChannel2;
        return readableByteChannel2;
    }

    static /* synthetic */ void access$2100(JavaUrlRequest javaUrlRequest, int i, int i2, Runnable runnable) {
        javaUrlRequest.transitionStates(i, i2, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ Runnable access$3400(JavaUrlRequest javaUrlRequest, CheckedRunnable checkedRunnable) {
        return javaUrlRequest.userErrorSetting((CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ Runnable access$600(JavaUrlRequest javaUrlRequest, CheckedRunnable checkedRunnable) {
        return javaUrlRequest.errorSetting((CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ Runnable access$800(JavaUrlRequest javaUrlRequest, CheckedRunnable checkedRunnable) {
        return javaUrlRequest.uploadErrorSetting((CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite"));
    }

    private void checkNotStarted() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0) {
            return;
        }
        throw new IllegalStateException("Request is already started. State is: " + intValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeResponseChannel() {
        this.mExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.13
            @Override // java.lang.Runnable
            public void run() {
                if (JavaUrlRequest.this.mResponseChannel != null) {
                    try {
                        JavaUrlRequest.this.mResponseChannel.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    JavaUrlRequest.access$1802(JavaUrlRequest.this, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterCronetErrorState(Throwable th) {
        enterErrorState(new CronetExceptionImpl("System error", th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterErrorState(CronetException cronetException) {
        if (setTerminalState(6)) {
            fireDisconnect();
            fireCloseUploadDataProvider();
            this.mCallbackAsync.onFailed(this.mUrlResponseInfo, cronetException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterUploadErrorState(Throwable th) {
        enterErrorState(new CallbackExceptionImpl("Exception received from UploadDataProvider", th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterUserErrorState(Throwable th) {
        enterErrorState(new CallbackExceptionImpl("Exception received from UrlRequest.Callback", th));
    }

    private Runnable errorSetting(CheckedRunnable checkedRunnable) {
        return new Runnable(this, (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.8
            final /* synthetic */ JavaUrlRequest this$0;
            final /* synthetic */ CheckedRunnable val$delegate;

            {
                CheckedRunnable checkedRunnable2 = (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(r4, CheckedRunnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$delegate = checkedRunnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$delegate.run();
                } catch (Throwable th) {
                    this.this$0.enterCronetErrorState(th);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireCloseUploadDataProvider() {
        if (this.mUploadDataProvider == null || !this.mUploadProviderClosed.compareAndSet(false, true)) {
            return;
        }
        try {
            this.mUploadExecutor.execute(uploadErrorSetting(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.5
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                public void run() throws Exception {
                    JavaUrlRequest.this.mUploadDataProvider.close();
                }
            }));
        } catch (RejectedExecutionException e2) {
            Log.e(TAG, "Exception when closing uploadDataProvider", e2);
        }
    }

    private void fireDisconnect() {
        this.mExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.12
            @Override // java.lang.Runnable
            public void run() {
                if (JavaUrlRequest.this.mOutputStreamDataSink != null) {
                    try {
                        JavaUrlRequest.this.mOutputStreamDataSink.closeOutputChannel();
                    } catch (IOException e2) {
                        Log.e(JavaUrlRequest.TAG, "Exception when closing OutputChannel", e2);
                    }
                }
                if (JavaUrlRequest.this.mCurrentUrlConnection != null) {
                    JavaUrlRequest.this.mCurrentUrlConnection.disconnect();
                    JavaUrlRequest.this.mCurrentUrlConnection = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireGetHeaders() {
        this.mAdditionalStatusDetails = 13;
        this.mExecutor.execute(errorSetting(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.4
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
            public void run() throws Exception {
                if (JavaUrlRequest.this.mCurrentUrlConnection == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                String str = "http/1.1";
                while (true) {
                    String headerFieldKey = JavaUrlRequest.this.mCurrentUrlConnection.getHeaderFieldKey(i);
                    if (headerFieldKey == null) {
                        break;
                    }
                    if (JavaUrlRequest.X_ANDROID_SELECTED_TRANSPORT.equalsIgnoreCase(headerFieldKey)) {
                        str = JavaUrlRequest.this.mCurrentUrlConnection.getHeaderField(i);
                    }
                    if (!headerFieldKey.startsWith(JavaUrlRequest.X_ANDROID)) {
                        arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, JavaUrlRequest.this.mCurrentUrlConnection.getHeaderField(i)));
                    }
                    i++;
                }
                int responseCode = JavaUrlRequest.this.mCurrentUrlConnection.getResponseCode();
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mUrlResponseInfo = new UrlResponseInfoImpl(new ArrayList(javaUrlRequest.mUrlChain), responseCode, JavaUrlRequest.this.mCurrentUrlConnection.getResponseMessage(), Collections.unmodifiableList(arrayList), false, str, "", 0L);
                if (responseCode >= 300 && responseCode < 400) {
                    JavaUrlRequest javaUrlRequest2 = JavaUrlRequest.this;
                    JavaUrlRequest.access$1600(javaUrlRequest2, javaUrlRequest2.mUrlResponseInfo.getAllHeaders());
                    return;
                }
                JavaUrlRequest.this.fireCloseUploadDataProvider();
                JavaUrlRequest javaUrlRequest3 = JavaUrlRequest.this;
                if (responseCode >= 400) {
                    InputStream errorStream = javaUrlRequest3.mCurrentUrlConnection.getErrorStream();
                    JavaUrlRequest.access$1802(JavaUrlRequest.this, errorStream == null ? null : InputStreamChannel.wrap(errorStream));
                } else {
                    JavaUrlRequest.access$1802(javaUrlRequest3, InputStreamChannel.wrap(javaUrlRequest3.mCurrentUrlConnection.getInputStream()));
                }
                JavaUrlRequest.this.mCallbackAsync.onResponseStarted(JavaUrlRequest.this.mUrlResponseInfo);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireOpenConnection() {
        this.mExecutor.execute(errorSetting(new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.7
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
            public void run() throws Exception {
                if (((Integer) ZeusTransformUtils.preCheckCast(JavaUrlRequest.this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue() == 8) {
                    return;
                }
                URL url = new URL(JavaUrlRequest.this.mCurrentUrl);
                if (JavaUrlRequest.this.mCurrentUrlConnection != null) {
                    JavaUrlRequest.this.mCurrentUrlConnection.disconnect();
                    JavaUrlRequest.this.mCurrentUrlConnection = null;
                }
                JavaUrlRequest.this.mCurrentUrlConnection = (HttpURLConnection) ZeusTransformUtils.preCheckCast(url.openConnection(), HttpURLConnection.class, "com.byted.broadcast.lite");
                JavaUrlRequest.this.mCurrentUrlConnection.setInstanceFollowRedirects(false);
                if (!JavaUrlRequest.this.mRequestHeaders.containsKey("User-Agent")) {
                    JavaUrlRequest.this.mRequestHeaders.put("User-Agent", JavaUrlRequest.this.mUserAgent);
                }
                Iterator it = JavaUrlRequest.this.mRequestHeaders.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    JavaUrlRequest.this.mCurrentUrlConnection.setRequestProperty((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
                if (JavaUrlRequest.this.mInitialMethod == null) {
                    JavaUrlRequest.this.mInitialMethod = "GET";
                }
                JavaUrlRequest.this.mCurrentUrlConnection.setRequestMethod(JavaUrlRequest.this.mInitialMethod);
                if (JavaUrlRequest.this.mUploadDataProvider != null) {
                    JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                    javaUrlRequest.mOutputStreamDataSink = new OutputStreamDataSink(javaUrlRequest, javaUrlRequest.mUploadExecutor, JavaUrlRequest.this.mExecutor, JavaUrlRequest.this.mCurrentUrlConnection, JavaUrlRequest.this.mUploadDataProvider);
                    JavaUrlRequest.this.mOutputStreamDataSink.start(JavaUrlRequest.this.mUrlChain.size() == 1);
                } else {
                    JavaUrlRequest.this.mAdditionalStatusDetails = 10;
                    JavaUrlRequest.this.mCurrentUrlConnection.connect();
                    JavaUrlRequest.this.fireGetHeaders();
                }
            }
        }));
    }

    private void fireRedirectReceived(Map<String, List<String>> map) {
        transitionStates(1, 2, new Runnable(this, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.6
            final /* synthetic */ JavaUrlRequest this$0;
            final /* synthetic */ Map val$headerFields;

            {
                Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(r4, Map.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$headerFields = map2;
            }

            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = this.this$0;
                javaUrlRequest.mPendingRedirectUrl = URI.create(javaUrlRequest.mCurrentUrl).resolve((String) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(this.val$headerFields.get("location"), List.class, "com.byted.broadcast.lite")).get(0), String.class, "com.byted.broadcast.lite")).toString();
                this.this$0.mUrlChain.add(this.this$0.mPendingRedirectUrl);
                JavaUrlRequest.access$2100(this.this$0, 2, 3, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass6.this.this$0.mCallbackAsync.onRedirectReceived(AnonymousClass6.this.this$0.mUrlResponseInfo, AnonymousClass6.this.this$0.mPendingRedirectUrl);
                    }
                });
            }
        });
    }

    private boolean isValidHeaderName(String str) {
        int i;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}') {
                switch (charAt) {
                    case '\'':
                    case '(':
                    case MediaPlayer.MEDIA_PLAYER_OPTION_HOST_CACHE_MILLSEC /* 41 */:
                        break;
                    default:
                        switch (charAt) {
                            case MediaPlayer.MEDIA_PLAYER_SAVE_FILE_MODE_TYPE /* 58 */:
                            case ';':
                            case '<':
                            case MediaPlayer.MEDIA_PLAYER_AUDIO_TRACK_ENABLE_OPTION /* 61 */:
                            case MediaPlayer.MEDIA_PLAYER_VIDEO_TRACK_ENABLE_OPTION /* 62 */:
                            case '?':
                            case '@':
                                break;
                            default:
                                switch (charAt) {
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_AUTO_RECOVERY /* 91 */:
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_DROP_FRAME_TYPE /* 92 */:
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME /* 93 */:
                                        break;
                                    default:
                                        i = (Character.isISOControl(charAt) || Character.isWhitespace(charAt)) ? 0 : i + 1;
                                        break;
                                }
                        }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processReadResult(int i, ByteBuffer byteBuffer) throws IOException {
        if (i != -1) {
            this.mCallbackAsync.onReadCompleted(this.mUrlResponseInfo, byteBuffer);
            return;
        }
        ReadableByteChannel readableByteChannel = this.mResponseChannel;
        if (readableByteChannel != null) {
            readableByteChannel.close();
        }
        if (this.mState.compareAndSet(5, 7)) {
            fireDisconnect();
            this.mCallbackAsync.onSucceeded(this.mUrlResponseInfo);
        }
    }

    private boolean setTerminalState(int i) {
        int intValue;
        do {
            intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue == 0) {
                throw new IllegalStateException("Can't enter error state before start");
            }
            if (intValue == 6 || intValue == 7 || intValue == 8) {
                return false;
            }
        } while (!this.mState.compareAndSet(Integer.valueOf(intValue), Integer.valueOf(i)));
        return true;
    }

    private void transitionStates(int i, int i2, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.mState.compareAndSet(Integer.valueOf(i), Integer.valueOf(i2))) {
            runnable2.run();
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 8 || intValue == 6) {
            return;
        }
        throw new IllegalStateException("Invalid state transition - expected " + i + " but was " + intValue);
    }

    private Runnable uploadErrorSetting(CheckedRunnable checkedRunnable) {
        return new Runnable(this, (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.10
            final /* synthetic */ JavaUrlRequest this$0;
            final /* synthetic */ CheckedRunnable val$delegate;

            {
                CheckedRunnable checkedRunnable2 = (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(r4, CheckedRunnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$delegate = checkedRunnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$delegate.run();
                } catch (Throwable th) {
                    this.this$0.enterUploadErrorState(th);
                }
            }
        };
    }

    private Runnable userErrorSetting(CheckedRunnable checkedRunnable) {
        return new Runnable(this, (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(checkedRunnable, CheckedRunnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.9
            final /* synthetic */ JavaUrlRequest this$0;
            final /* synthetic */ CheckedRunnable val$delegate;

            {
                CheckedRunnable checkedRunnable2 = (CheckedRunnable) ZeusTransformUtils.wrapperContextForParams(r4, CheckedRunnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$delegate = checkedRunnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$delegate.run();
                } catch (Throwable th) {
                    this.this$0.enterUserErrorState(th);
                }
            }
        };
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void AddRequestCookieHeader(String str, String str2) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void RemoveRequestCookieHeader() {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void addHeader(String str, String str2) {
        checkNotStarted();
        if (isValidHeaderName(str) && !str2.contains("\r\n")) {
            if (this.mRequestHeaders.containsKey(str)) {
                this.mRequestHeaders.remove(str);
            }
            this.mRequestHeaders.put(str, str2);
        } else {
            throw new IllegalArgumentException("Invalid header " + str + "=" + str2);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void cancel() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.getAndSet(8), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 1 || intValue == 2 || intValue == 3 || intValue == 4 || intValue == 5) {
            fireDisconnect();
            fireCloseUploadDataProvider();
            this.mCallbackAsync.onCanceled(this.mUrlResponseInfo);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void followRedirect() {
        transitionStates(3, 1, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.3
            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mCurrentUrl = javaUrlRequest.mPendingRedirectUrl;
                JavaUrlRequest.this.mPendingRedirectUrl = null;
                JavaUrlRequest.this.fireOpenConnection();
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public String getRequestLog() {
        return "";
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue();
        int i = this.mAdditionalStatusDetails;
        switch (intValue) {
            case 0:
            case 6:
            case 7:
            case 8:
                i = -1;
                break;
            case 1:
                break;
            case 2:
            case 3:
            case 4:
                i = 0;
                break;
            case 5:
                i = 14;
                break;
            default:
                throw new IllegalStateException("Switch is exhaustive: " + intValue);
        }
        this.mCallbackAsync.sendStatus(new VersionSafeCallbacks.UrlRequestStatusListener(statusListener), i);
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public boolean isDone() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.mState.get(), Integer.class, "com.byted.broadcast.lite")).intValue();
        return intValue == 7 || intValue == 6 || intValue == 8;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void read(final ByteBuffer byteBuffer) {
        Preconditions.checkDirect(byteBuffer);
        Preconditions.checkHasRemaining(byteBuffer);
        transitionStates(4, 5, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.11
            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest.this.mExecutor.execute(JavaUrlRequest.access$600(JavaUrlRequest.this, new CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.11.1
                    @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequest.CheckedRunnable
                    public void run() throws Exception {
                        int read = JavaUrlRequest.this.mResponseChannel == null ? -1 : JavaUrlRequest.this.mResponseChannel.read(byteBuffer);
                        AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                        JavaUrlRequest.this.processReadResult(read, byteBuffer);
                    }
                }));
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setHttpMethod(String str) {
        checkNotStarted();
        Objects.requireNonNull(str, "Method is required.");
        if ("OPTIONS".equalsIgnoreCase(str) || "GET".equalsIgnoreCase(str) || "HEAD".equalsIgnoreCase(str) || "POST".equalsIgnoreCase(str) || "PUT".equalsIgnoreCase(str) || "DELETE".equalsIgnoreCase(str) || "TRACE".equalsIgnoreCase(str) || "PATCH".equalsIgnoreCase(str)) {
            this.mInitialMethod = str;
            return;
        }
        throw new IllegalArgumentException("Invalid http method " + str);
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setRequestTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketConnectTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketReadTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketWriteTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setThrottleNetSpeed(long j) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(uploadDataProvider, "Invalid UploadDataProvider.");
        if (!this.mRequestHeaders.containsKey(DownloadUtils.CONTENT_TYPE)) {
            throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
        }
        checkNotStarted();
        if (this.mInitialMethod == null) {
            this.mInitialMethod = "POST";
        }
        this.mUploadDataProvider = new VersionSafeCallbacks.UploadDataProviderWrapper(uploadDataProvider);
        if (this.mAllowDirectExecutor) {
            this.mUploadExecutor = executor2;
        } else {
            this.mUploadExecutor = new DirectPreventingExecutor(executor2);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void start() {
        this.mAdditionalStatusDetails = 10;
        transitionStates(0, 1, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.2
            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest.this.mUrlChain.add(JavaUrlRequest.this.mCurrentUrl);
                JavaUrlRequest.this.fireOpenConnection();
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void stopRedirect() {
    }
}
