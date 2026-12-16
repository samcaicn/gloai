package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.NetworkException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkExceptionImpl extends NetworkException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final int mCronetInternalErrorCode;
    protected final int mErrorCode;

    public NetworkExceptionImpl(String message, int errorCode, int cronetInternalErrorCode) {
        super(message, null);
        this.mErrorCode = errorCode;
        this.mCronetInternalErrorCode = cronetInternalErrorCode;
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public int getCronetInternalErrorCode() {
        return this.mCronetInternalErrorCode;
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        switch (this.mErrorCode) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
                return true;
            case 7:
            default:
                return false;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder b = new StringBuilder(super.getMessage());
        b.append(", ErrorCode=").append(this.mErrorCode);
        if (this.mCronetInternalErrorCode != 0) {
            b.append(", InternalErrorCode=").append(this.mCronetInternalErrorCode);
        }
        b.append(", Retryable=").append(immediatelyRetryable());
        return b.toString();
    }
}
