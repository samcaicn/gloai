package com.ss.android.socialbase.downloader.segment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IBufferPool {
    Buffer obtain() throws StreamClosedException, InterruptedException;

    void recycle(Buffer buffer);
}
