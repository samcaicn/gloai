package com.oplus.oms.split.core.splitinstall;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSplitInstallException extends RuntimeException {
    private final int mErrorCode;

    public OplusSplitInstallException(int errorCode) {
        super("Split Install Error: " + errorCode);
        this.mErrorCode = errorCode;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
