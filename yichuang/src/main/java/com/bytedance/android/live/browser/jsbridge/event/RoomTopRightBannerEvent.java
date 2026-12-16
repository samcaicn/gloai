package com.bytedance.android.live.browser.jsbridge.event;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomTopRightBannerEvent {
    public static final int BANNER_STATUS_COLLAPSE = 1;
    public static final int BANNER_STATUS_EXPAND = 0;
    private long animationTime;
    private int status;

    public long getAnimationTime() {
        return this.animationTime;
    }

    public void setAnimationTime(long j) {
        this.animationTime = j;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String toString() {
        return "RoomTopRightBannerEvent{animationTime=" + this.animationTime + ", status=" + this.status + '}';
    }
}
