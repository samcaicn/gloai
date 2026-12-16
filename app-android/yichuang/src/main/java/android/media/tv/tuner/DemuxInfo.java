package android.media.tv.tuner;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class DemuxInfo {
    private int mFilterTypes;

    public DemuxInfo(int filterTypes) {
        setFilterTypes(filterTypes);
    }

    public int getFilterTypes() {
        return this.mFilterTypes;
    }

    public void setFilterTypes(int filterTypes) {
        this.mFilterTypes = filterTypes;
    }
}
