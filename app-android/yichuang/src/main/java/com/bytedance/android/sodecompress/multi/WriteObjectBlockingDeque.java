package com.bytedance.android.sodecompress.multi;

import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WriteObjectBlockingDeque<T> extends LinkedBlockingDeque<T> {
    private boolean mCanShutdown = false;

    public void setCanShutdown(boolean z) {
        this.mCanShutdown = z;
    }

    public boolean getCanShutdown() {
        return this.mCanShutdown;
    }
}
