package com.bytedance.android.sodecompress;

import java.io.PrintStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TimeRecorder {
    private PrintStream mPrintStream;
    private long mStartTime;

    public TimeRecorder(PrintStream printStream) {
        this.mPrintStream = printStream;
    }

    public void start() {
        this.mStartTime = System.currentTimeMillis();
    }

    public void record(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        this.mPrintStream.println("time recorder: " + str + ", current time = " + currentTimeMillis + ", through time = " + (currentTimeMillis - this.mStartTime));
    }
}
