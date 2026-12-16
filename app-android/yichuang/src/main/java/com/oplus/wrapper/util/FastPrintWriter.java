package com.oplus.wrapper.util;

import java.io.OutputStream;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FastPrintWriter {
    private final com.android.internal.util.FastPrintWriter mFastPrintWriter;

    public FastPrintWriter(OutputStream out) {
        this.mFastPrintWriter = new com.android.internal.util.FastPrintWriter(out);
    }

    public PrintWriter getFastPrintWriter() {
        return this.mFastPrintWriter;
    }
}
