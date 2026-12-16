package android.net.http;

import android.net.connectivity.org.chromium.net.BidirectionalStream;
import android.net.connectivity.org.chromium.net.CronetException;
import android.net.connectivity.org.chromium.net.UrlResponseInfo;
import android.net.http.BidirectionalStream;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BidirectionalStreamCallbackWrapper extends BidirectionalStream.Callback {
    private final BidirectionalStream.Callback backend;

    public BidirectionalStreamCallbackWrapper(BidirectionalStream.Callback backend) {
        this.backend = backend;
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onStreamReady(android.net.connectivity.org.chromium.net.BidirectionalStream stream) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        this.backend.onStreamReady(wrappedStream);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onResponseHeadersReceived(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onResponseHeadersReceived(wrappedStream, wrappedInfo);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onReadCompleted(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info, ByteBuffer byteBuffer, boolean endOfStream) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onReadCompleted(wrappedStream, wrappedInfo, byteBuffer, endOfStream);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onWriteCompleted(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info, ByteBuffer byteBuffer, boolean endOfStream) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onWriteCompleted(wrappedStream, wrappedInfo, byteBuffer, endOfStream);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onResponseTrailersReceived(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info, UrlResponseInfo.HeaderBlock headers) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        HeaderBlockWrapper wrappedHeaders = new HeaderBlockWrapper(headers);
        this.backend.onResponseTrailersReceived(wrappedStream, wrappedInfo, wrappedHeaders);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onSucceeded(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onSucceeded(wrappedStream, wrappedInfo);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onFailed(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info, CronetException e) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        HttpException wrappedException = CronetExceptionTranslationUtils.translateException(e);
        this.backend.onFailed(wrappedStream, wrappedInfo, wrappedException);
    }

    @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Callback
    public void onCanceled(android.net.connectivity.org.chromium.net.BidirectionalStream stream, android.net.connectivity.org.chromium.net.UrlResponseInfo info) {
        BidirectionalStreamWrapper wrappedStream = new BidirectionalStreamWrapper(stream);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onCanceled(wrappedStream, wrappedInfo);
    }
}
