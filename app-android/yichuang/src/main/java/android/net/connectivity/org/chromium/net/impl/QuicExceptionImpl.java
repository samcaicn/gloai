package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.QuicException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class QuicExceptionImpl extends QuicException {
    private final NetworkExceptionImpl mNetworkException;
    private final int mQuicDetailedErrorCode;

    public QuicExceptionImpl(String message, int errorCode, int netErrorCode, int quicDetailedErrorCode) {
        super(message, null);
        this.mNetworkException = new NetworkExceptionImpl(message, errorCode, netErrorCode);
        this.mQuicDetailedErrorCode = quicDetailedErrorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder b = new StringBuilder(this.mNetworkException.getMessage());
        b.append(", QuicDetailedErrorCode=").append(this.mQuicDetailedErrorCode);
        return b.toString();
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public int getErrorCode() {
        return this.mNetworkException.getErrorCode();
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public int getCronetInternalErrorCode() {
        return this.mNetworkException.getCronetInternalErrorCode();
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        return this.mNetworkException.immediatelyRetryable();
    }

    @Override // android.net.connectivity.org.chromium.net.QuicException
    public int getQuicDetailedErrorCode() {
        return this.mQuicDetailedErrorCode;
    }
}
