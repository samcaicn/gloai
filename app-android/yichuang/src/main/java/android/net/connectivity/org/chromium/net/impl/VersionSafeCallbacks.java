package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.BidirectionalStream;
import android.net.connectivity.org.chromium.net.CronetEngine;
import android.net.connectivity.org.chromium.net.CronetException;
import android.net.connectivity.org.chromium.net.NetworkQualityRttListener;
import android.net.connectivity.org.chromium.net.NetworkQualityThroughputListener;
import android.net.connectivity.org.chromium.net.RequestFinishedInfo;
import android.net.connectivity.org.chromium.net.UploadDataProvider;
import android.net.connectivity.org.chromium.net.UploadDataSink;
import android.net.connectivity.org.chromium.net.UrlRequest;
import android.net.connectivity.org.chromium.net.UrlResponseInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class VersionSafeCallbacks {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class UrlRequestCallback extends UrlRequest.Callback {
        private final UrlRequest.Callback mWrappedCallback;

        public UrlRequestCallback(UrlRequest.Callback callback) {
            this.mWrappedCallback = callback;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onRedirectReceived(UrlRequest request, UrlResponseInfo info, String newLocationUrl) throws Exception {
            this.mWrappedCallback.onRedirectReceived(request, info, newLocationUrl);
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onResponseStarted(UrlRequest request, UrlResponseInfo info) throws Exception {
            this.mWrappedCallback.onResponseStarted(request, info);
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onReadCompleted(UrlRequest request, UrlResponseInfo info, ByteBuffer byteBuffer) throws Exception {
            this.mWrappedCallback.onReadCompleted(request, info, byteBuffer);
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onSucceeded(UrlRequest request, UrlResponseInfo info) {
            this.mWrappedCallback.onSucceeded(request, info);
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onFailed(UrlRequest request, UrlResponseInfo info, CronetException error) {
            this.mWrappedCallback.onFailed(request, info, error);
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
        public void onCanceled(UrlRequest request, UrlResponseInfo info) {
            this.mWrappedCallback.onCanceled(request, info);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class UrlRequestStatusListener extends UrlRequest.StatusListener {
        private final UrlRequest.StatusListener mWrappedListener;

        public UrlRequestStatusListener(UrlRequest.StatusListener listener) {
            this.mWrappedListener = listener;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.StatusListener
        public void onStatus(int status) {
            this.mWrappedListener.onStatus(status);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class BidirectionalStreamCallback extends BidirectionalStream.Callback {
        private final BidirectionalStream.Callback mWrappedCallback;

        public BidirectionalStreamCallback(BidirectionalStream.Callback callback) {
            this.mWrappedCallback = callback;
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onStreamReady(BidirectionalStream stream) {
            this.mWrappedCallback.onStreamReady(stream);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onResponseHeadersReceived(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onResponseHeadersReceived(stream, info);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onReadCompleted(BidirectionalStream stream, UrlResponseInfo info, ByteBuffer buffer, boolean endOfStream) {
            this.mWrappedCallback.onReadCompleted(stream, info, buffer, endOfStream);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onWriteCompleted(BidirectionalStream stream, UrlResponseInfo info, ByteBuffer buffer, boolean endOfStream) {
            this.mWrappedCallback.onWriteCompleted(stream, info, buffer, endOfStream);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onResponseTrailersReceived(BidirectionalStream stream, UrlResponseInfo info, UrlResponseInfo.HeaderBlock trailers) {
            this.mWrappedCallback.onResponseTrailersReceived(stream, info, trailers);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onSucceeded(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onSucceeded(stream, info);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onFailed(BidirectionalStream stream, UrlResponseInfo info, CronetException error) {
            this.mWrappedCallback.onFailed(stream, info, error);
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
        public void onCanceled(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onCanceled(stream, info);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class UploadDataProviderWrapper extends UploadDataProvider {
        private final UploadDataProvider mWrappedProvider;

        public UploadDataProviderWrapper(UploadDataProvider provider) {
            this.mWrappedProvider = provider;
        }

        @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
        public long getLength() throws IOException {
            return this.mWrappedProvider.getLength();
        }

        @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            this.mWrappedProvider.read(uploadDataSink, byteBuffer);
        }

        @Override // android.net.connectivity.org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            this.mWrappedProvider.rewind(uploadDataSink);
        }

        @Override // android.net.connectivity.org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mWrappedProvider.close();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class RequestFinishedInfoListener extends RequestFinishedInfo.Listener {
        private final RequestFinishedInfo.Listener mWrappedListener;

        public RequestFinishedInfoListener(RequestFinishedInfo.Listener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.connectivity.org.chromium.net.RequestFinishedInfo.Listener
        public void onRequestFinished(RequestFinishedInfo requestInfo) {
            this.mWrappedListener.onRequestFinished(requestInfo);
        }

        @Override // android.net.connectivity.org.chromium.net.RequestFinishedInfo.Listener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class NetworkQualityRttListenerWrapper extends NetworkQualityRttListener {
        private final NetworkQualityRttListener mWrappedListener;

        public NetworkQualityRttListenerWrapper(NetworkQualityRttListener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.connectivity.org.chromium.net.NetworkQualityRttListener
        public void onRttObservation(int rttMs, long whenMs, int source) {
            this.mWrappedListener.onRttObservation(rttMs, whenMs, source);
        }

        @Override // android.net.connectivity.org.chromium.net.NetworkQualityRttListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        public boolean equals(Object o) {
            if (o == null || !(o instanceof NetworkQualityRttListenerWrapper)) {
                return false;
            }
            return this.mWrappedListener.equals(((NetworkQualityRttListenerWrapper) o).mWrappedListener);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class NetworkQualityThroughputListenerWrapper extends NetworkQualityThroughputListener {
        private final NetworkQualityThroughputListener mWrappedListener;

        public NetworkQualityThroughputListenerWrapper(NetworkQualityThroughputListener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.connectivity.org.chromium.net.NetworkQualityThroughputListener
        public void onThroughputObservation(int throughputKbps, long whenMs, int source) {
            this.mWrappedListener.onThroughputObservation(throughputKbps, whenMs, source);
        }

        @Override // android.net.connectivity.org.chromium.net.NetworkQualityThroughputListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        public boolean equals(Object o) {
            if (o == null || !(o instanceof NetworkQualityThroughputListenerWrapper)) {
                return false;
            }
            return this.mWrappedListener.equals(((NetworkQualityThroughputListenerWrapper) o).mWrappedListener);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class LibraryLoader extends CronetEngine.Builder.LibraryLoader {
        private final CronetEngine.Builder.LibraryLoader mWrappedLoader;

        public LibraryLoader(CronetEngine.Builder.LibraryLoader libraryLoader) {
            this.mWrappedLoader = libraryLoader;
        }

        @Override // android.net.connectivity.org.chromium.net.CronetEngine.Builder.LibraryLoader
        public void loadLibrary(String libName) {
            this.mWrappedLoader.loadLibrary(libName);
        }
    }
}
