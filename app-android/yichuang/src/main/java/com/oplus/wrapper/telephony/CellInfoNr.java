package com.oplus.wrapper.telephony;

import android.telephony.CellIdentityNr;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CellInfoNr {
    private final android.telephony.CellInfoNr mCellInfoNr = new android.telephony.CellInfoNr();

    public android.telephony.CellInfoNr getCellInfoNr() {
        return this.mCellInfoNr;
    }

    public void setCellIdentity(CellIdentityNr cid) {
        this.mCellInfoNr.setCellIdentity(cid);
    }
}
