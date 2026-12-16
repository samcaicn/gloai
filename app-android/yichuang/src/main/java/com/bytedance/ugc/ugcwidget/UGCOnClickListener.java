package com.bytedance.ugc.ugcwidget;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class UGCOnClickListener implements View.OnClickListener {
    private static final long DEFAULT_INTERVAL = 500;
    private long interval;
    private long timeMillis;

    public abstract void doClick(View view);

    public UGCOnClickListener() {
        this(DEFAULT_INTERVAL);
    }

    public UGCOnClickListener(long j) {
        this.interval = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.timeMillis < currentTimeMillis) {
            this.timeMillis = currentTimeMillis + this.interval;
            doClick(view);
        }
    }

    public long getInterval() {
        return this.interval;
    }

    public void setInterval(long j) {
        this.interval = j;
    }
}
