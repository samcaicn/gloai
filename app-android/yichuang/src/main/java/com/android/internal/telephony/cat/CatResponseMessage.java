package com.android.internal.telephony.cat;

import android.compat.annotation.UnsupportedAppUsage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CatResponseMessage {
    CommandDetails mCmdDet;
    ResultCode mResCode = ResultCode.OK;
    int mUsersMenuSelection = 0;
    String mUsersInput = null;
    boolean mUsersYesNoSelection = false;
    boolean mUsersConfirm = false;
    boolean mIncludeAdditionalInfo = false;
    int mAdditionalInfo = 0;
    int mEventValue = -1;
    byte[] mAddedInfo = null;
    private ICatResponseMessageWrapper mWrapper = new CatResponseMessageWrapper();

    public CatResponseMessage(CatCmdMessage catCmdMessage) {
        this.mCmdDet = null;
        this.mCmdDet = catCmdMessage.mCmdDet;
    }

    public void setResultCode(ResultCode resultCode) {
        this.mResCode = resultCode;
    }

    public void setMenuSelection(int i) {
        this.mUsersMenuSelection = i;
    }

    public void setInput(String str) {
        this.mUsersInput = str;
    }

    @UnsupportedAppUsage
    public void setEventDownload(int i, byte[] bArr) {
        this.mEventValue = i;
        this.mAddedInfo = bArr;
    }

    public void setYesNo(boolean z) {
        this.mUsersYesNoSelection = z;
    }

    public void setConfirmation(boolean z) {
        this.mUsersConfirm = z;
    }

    public void setAdditionalInfo(int i) {
        this.mIncludeAdditionalInfo = true;
        this.mAdditionalInfo = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommandDetails getCmdDetails() {
        return this.mCmdDet;
    }

    public ICatResponseMessageWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class CatResponseMessageWrapper implements ICatResponseMessageWrapper {
        private CatResponseMessageWrapper() {
        }

        @Override // com.android.internal.telephony.cat.ICatResponseMessageWrapper
        public CommandDetails getCmdDetails() {
            return CatResponseMessage.this.getCmdDetails();
        }

        @Override // com.android.internal.telephony.cat.ICatResponseMessageWrapper
        public ResultCode getResultCode() {
            return CatResponseMessage.this.mResCode;
        }

        @Override // com.android.internal.telephony.cat.ICatResponseMessageWrapper
        public boolean getConfirmation() {
            return CatResponseMessage.this.mUsersConfirm;
        }
    }
}
