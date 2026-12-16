package android.media.tv.tuner.filter;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class ScramblingStatusEvent extends FilterEvent {
    private final int mScramblingStatus;

    private ScramblingStatusEvent(int scramblingStatus) {
        this.mScramblingStatus = scramblingStatus;
    }

    public int getScramblingStatus() {
        return this.mScramblingStatus;
    }
}
