package android.media.tv.tuner.filter;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class Settings {
    private final int mType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Settings(int type) {
        this.mType = type;
    }

    public int getType() {
        return this.mType;
    }
}
