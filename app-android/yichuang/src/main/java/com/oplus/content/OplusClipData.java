package com.oplus.content;

import android.content.ClipData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusClipData {
    private ClipData mClipData;

    public OplusClipData(ClipData clipData) {
        this.mClipData = clipData;
    }

    public void setIsWriteByUser(boolean isWriteByUser) {
        if (this.mClipData == null) {
            return;
        }
        this.mClipData.getClipDataWrapper().getExtImpl().setIsWriteByUser(isWriteByUser);
    }

    public boolean isWriteByUser() {
        if (this.mClipData == null) {
            return true;
        }
        return this.mClipData.getClipDataWrapper().getExtImpl().isWriteByUser();
    }

    public void setPrimaryClipPackage(String mPrimaryClipPackage) {
        if (this.mClipData == null) {
            return;
        }
        this.mClipData.getClipDataWrapper().getExtImpl().setPrimaryClipPackage(mPrimaryClipPackage);
    }

    public String getPrimaryClipPackage() {
        if (this.mClipData == null) {
            return null;
        }
        return this.mClipData.getClipDataWrapper().getExtImpl().getPrimaryClipPackage();
    }
}
