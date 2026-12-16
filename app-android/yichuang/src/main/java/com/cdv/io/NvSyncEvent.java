package com.cdv.io;

import android.os.SystemClock;
import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvSyncEvent {
    private boolean m_manualReset;
    private volatile boolean m_signaled = false;

    public NvSyncEvent(boolean z) {
        this.m_manualReset = false;
        this.m_manualReset = z;
    }

    private boolean waitEventWithTimeout(long j) {
        try {
            synchronized (this) {
                if (this.m_signaled) {
                    if (!this.m_manualReset) {
                        this.m_signaled = false;
                    }
                    return true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                while (!this.m_signaled) {
                    wait(j);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime2 - elapsedRealtime;
                    if (j2 >= j) {
                        return false;
                    }
                    j -= j2;
                    elapsedRealtime = elapsedRealtime2;
                }
                if (!this.m_manualReset) {
                    this.m_signaled = false;
                }
                return true;
            }
        } catch (Exception e2) {
            Log.e("SyncEvent", BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public void resetEvent() {
        synchronized (this) {
            this.m_signaled = false;
        }
    }

    public void setEvent() {
        synchronized (this) {
            if (!this.m_signaled) {
                this.m_signaled = true;
                notifyAll();
            }
        }
    }

    public boolean waitEvent(long j) {
        boolean z;
        if (j == 0) {
            synchronized (this) {
                z = this.m_signaled;
            }
            return z;
        }
        if (j > 0) {
            return waitEventWithTimeout(j);
        }
        try {
            synchronized (this) {
                while (!this.m_signaled) {
                    wait();
                }
                if (!this.m_manualReset) {
                    this.m_signaled = false;
                }
            }
            return true;
        } catch (Exception e2) {
            Log.e("SyncEvent", BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }
}
