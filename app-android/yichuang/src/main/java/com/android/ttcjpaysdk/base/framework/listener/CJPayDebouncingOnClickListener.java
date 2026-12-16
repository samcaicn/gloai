package com.android.ttcjpaysdk.base.framework.listener;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class CJPayDebouncingOnClickListener implements View.OnClickListener {
    static final long DEFAULT_INTERVAL = 500;
    private static final Runnable ENABLE_AGAIN = new Runnable() { // from class: com.android.ttcjpaysdk.base.framework.listener.CJPayDebouncingOnClickListener.1
        @Override // java.lang.Runnable
        public void run() {
            CJPayDebouncingOnClickListener.enabled = true;
        }
    };
    static boolean enabled = true;
    private long interval;

    public abstract void doClick(View view);

    public CJPayDebouncingOnClickListener() {
        this(500L);
    }

    public CJPayDebouncingOnClickListener(long j) {
        this.interval = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (enabled) {
            enabled = false;
            view.postDelayed(ENABLE_AGAIN, this.interval);
            doClick(view);
        }
    }

    public long getInterval() {
        return this.interval;
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean z) {
        enabled = z;
    }
}
