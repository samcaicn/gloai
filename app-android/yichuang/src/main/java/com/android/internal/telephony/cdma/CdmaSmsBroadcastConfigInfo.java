package com.android.internal.telephony.cdma;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CdmaSmsBroadcastConfigInfo {
    private int mFromServiceCategory;
    private int mLanguage;
    private boolean mSelected;
    private int mToServiceCategory;

    public CdmaSmsBroadcastConfigInfo(int i, int i2, int i3, boolean z) {
        this.mFromServiceCategory = i;
        this.mToServiceCategory = i2;
        this.mLanguage = i3;
        this.mSelected = z;
    }

    public int getFromServiceCategory() {
        return this.mFromServiceCategory;
    }

    public int getToServiceCategory() {
        return this.mToServiceCategory;
    }

    public int getLanguage() {
        return this.mLanguage;
    }

    public boolean isSelected() {
        return this.mSelected;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CdmaSmsBroadcastConfigInfo: Id [");
        sb.append(this.mFromServiceCategory);
        sb.append(", ");
        sb.append(this.mToServiceCategory);
        sb.append("] ");
        sb.append(isSelected() ? "ENABLED" : "DISABLED");
        return sb.toString();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mFromServiceCategory), Integer.valueOf(this.mToServiceCategory), Integer.valueOf(this.mLanguage), Boolean.valueOf(this.mSelected));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CdmaSmsBroadcastConfigInfo)) {
            return false;
        }
        CdmaSmsBroadcastConfigInfo cdmaSmsBroadcastConfigInfo = (CdmaSmsBroadcastConfigInfo) obj;
        return this.mFromServiceCategory == cdmaSmsBroadcastConfigInfo.mFromServiceCategory && this.mToServiceCategory == cdmaSmsBroadcastConfigInfo.mToServiceCategory && this.mLanguage == cdmaSmsBroadcastConfigInfo.mLanguage && this.mSelected == cdmaSmsBroadcastConfigInfo.mSelected;
    }
}
