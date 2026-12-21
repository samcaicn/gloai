package com.android.internal.telephony.uicc;

import android.compat.annotation.UnsupportedAppUsage;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.IOplusAdnRecord;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.telephony.Rlog;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class AdnRecordLoader extends Handler {
    protected static final int EVENT_ADN_LOAD_ALL_DONE = 3;
    protected static final int EVENT_ADN_LOAD_DONE = 1;
    protected static final int EVENT_EF_LINEAR_RECORD_SIZE_DONE = 4;
    protected static final int EVENT_EXT_RECORD_LOAD_DONE = 2;
    protected static final int EVENT_UPDATE_RECORD_DONE = 5;
    protected static final boolean VDBG = false;
    protected ArrayList<AdnRecord> mAdns;
    protected int mEf;
    protected int mExtensionEF;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected IccFileHandler mFh;
    private IOplusAdnRecordLoaderExt mOplusAdnRecordLoaderExt;
    protected int mPendingExtLoads;
    private int mPhoneId;
    protected String mPin2;
    protected int mRecordNumber;
    protected Object mResult;
    protected Message mUserResponse;
    private AdnRecordLoaderWrapper mWrapper;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public AdnRecordLoader(IccFileHandler iccFileHandler) {
        super(Looper.getMainLooper());
        this.mWrapper = new AdnRecordLoaderWrapper();
        this.mFh = iccFileHandler;
        this.mPhoneId = iccFileHandler.getWrapper().getPhoneId();
        this.mOplusAdnRecordLoaderExt = (IOplusAdnRecordLoaderExt) OplusTelephonyFactory.getInstance().getFeature(IOplusAdnRecordLoaderExt.DEFAULT, iccFileHandler, this, Integer.valueOf(this.mPhoneId));
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected String getEFPath(int i) {
        if (i == 28474) {
            return "3F007F10";
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void loadFromEF(int i, int i2, int i3, Message message) {
        this.mEf = i;
        this.mExtensionEF = i2;
        this.mRecordNumber = i3;
        this.mUserResponse = message;
        IOplusAdnRecordLoaderExt iOplusAdnRecordLoaderExt = this.mOplusAdnRecordLoaderExt;
        if (iOplusAdnRecordLoaderExt == null || !iOplusAdnRecordLoaderExt.loadFromEFExt(i, i3)) {
            this.mFh.loadEFLinearFixed(i, getEFPath(i), i3, obtainMessage(1));
        }
    }

    public void loadAllFromEF(int i, int i2, Message message) {
        this.mEf = i;
        this.mExtensionEF = i2;
        this.mUserResponse = message;
        IOplusAdnRecordLoaderExt iOplusAdnRecordLoaderExt = this.mOplusAdnRecordLoaderExt;
        if (iOplusAdnRecordLoaderExt == null || !iOplusAdnRecordLoaderExt.loadAllFromEFExt(i)) {
            this.mFh.loadEFLinearFixedAll(i, getEFPath(i), obtainMessage(3));
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void updateEF(AdnRecord adnRecord, int i, int i2, int i3, String str, Message message) {
        this.mEf = i;
        this.mExtensionEF = i2;
        this.mRecordNumber = i3;
        this.mUserResponse = message;
        this.mPin2 = str;
        IOplusAdnRecordLoaderExt iOplusAdnRecordLoaderExt = this.mOplusAdnRecordLoaderExt;
        if (iOplusAdnRecordLoaderExt == null || !iOplusAdnRecordLoaderExt.updateEFExt(adnRecord, i, i3, str)) {
            this.mFh.getEFLinearRecordSize(i, getEFPath(i), obtainMessage(4, adnRecord));
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 1) {
                AsyncResult asyncResult = (AsyncResult) message.obj;
                byte[] bArr = (byte[]) asyncResult.result;
                if (asyncResult.exception != null) {
                    throw new RuntimeException("load failed", asyncResult.exception);
                }
                AdnRecord adnRecord = new AdnRecord(this.mEf, this.mRecordNumber, bArr);
                this.mResult = adnRecord;
                if (adnRecord.hasExtendedRecord()) {
                    this.mPendingExtLoads = 1;
                    this.mFh.loadEFLinearFixed(this.mExtensionEF, adnRecord.mExtRecord, obtainMessage(2, adnRecord));
                }
            } else if (i != 2) {
                int i2 = 0;
                if (i == 3) {
                    AsyncResult asyncResult2 = (AsyncResult) message.obj;
                    ArrayList arrayList = (ArrayList) asyncResult2.result;
                    if (asyncResult2.exception != null) {
                        throw new RuntimeException("load failed", asyncResult2.exception);
                    }
                    ArrayList<AdnRecord> arrayList2 = new ArrayList<>(arrayList.size());
                    this.mAdns = arrayList2;
                    this.mResult = arrayList2;
                    this.mPendingExtLoads = 0;
                    int size = arrayList.size();
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        AdnRecord adnRecord2 = new AdnRecord(this.mEf, i3, (byte[]) arrayList.get(i2));
                        this.mAdns.add(adnRecord2);
                        if (adnRecord2.hasExtendedRecord()) {
                            this.mPendingExtLoads++;
                            this.mFh.loadEFLinearFixed(this.mExtensionEF, adnRecord2.mExtRecord, obtainMessage(2, adnRecord2));
                        }
                        i2 = i3;
                    }
                } else if (i == 4) {
                    AsyncResult asyncResult3 = (AsyncResult) message.obj;
                    AdnRecord adnRecord3 = (AdnRecord) asyncResult3.userObj;
                    if (asyncResult3.exception != null) {
                        throw new RuntimeException("get EF record size failed", asyncResult3.exception);
                    }
                    int[] iArr = (int[]) asyncResult3.result;
                    int i4 = this.mRecordNumber;
                    IOplusAdnRecordLoaderExt iOplusAdnRecordLoaderExt = this.mOplusAdnRecordLoaderExt;
                    if (iOplusAdnRecordLoaderExt != null) {
                        i4 = iOplusAdnRecordLoaderExt.getRecordIndex(i4);
                    }
                    if (iArr.length != 3 || i4 > iArr[2]) {
                        throw new RuntimeException("get wrong EF record size format", asyncResult3.exception);
                    }
                    byte[] oembuildAdn = ((IOplusAdnRecord) OplusTelephonyFactory.getInstance().getFeature(IOplusAdnRecord.DEFAULT, new Object[0])).oembuildAdn(iArr[0], adnRecord3.getAlphaTag(), adnRecord3.getNumber());
                    if (oembuildAdn == null) {
                        if (this.mUserResponse.arg1 == 1) {
                            adnRecord3.mAlphaTag = null;
                            oembuildAdn = adnRecord3.buildAdnString(iArr[0]);
                        }
                        if (oembuildAdn == null) {
                            throw new RuntimeException("wrong ADN format", asyncResult3.exception);
                        }
                    }
                    byte[] bArr2 = oembuildAdn;
                    if (this.mUserResponse.arg1 == 1) {
                        IccFileHandler iccFileHandler = this.mFh;
                        int i5 = this.mEf;
                        iccFileHandler.updateEFLinearFixed(i5, getEFPath(i5), i4, bArr2, this.mPin2, obtainMessage(5, adnRecord3));
                    } else {
                        IccFileHandler iccFileHandler2 = this.mFh;
                        int i6 = this.mEf;
                        iccFileHandler2.updateEFLinearFixed(i6, getEFPath(i6), i4, bArr2, this.mPin2, obtainMessage(5));
                    }
                    this.mPendingExtLoads = 1;
                } else if (i == 5) {
                    AsyncResult asyncResult4 = (AsyncResult) message.obj;
                    if (asyncResult4.exception != null) {
                        throw new RuntimeException("update EF adn record failed", asyncResult4.exception);
                    }
                    this.mPendingExtLoads = 0;
                    if (this.mUserResponse.arg1 == 1) {
                        this.mResult = asyncResult4.userObj;
                    } else {
                        this.mResult = null;
                    }
                }
            } else {
                AsyncResult asyncResult5 = (AsyncResult) message.obj;
                byte[] bArr3 = (byte[]) asyncResult5.result;
                AdnRecord adnRecord4 = (AdnRecord) asyncResult5.userObj;
                if (asyncResult5.exception == null) {
                    Rlog.d("AdnRecordLoader", "ADN extension EF: 0x" + Integer.toHexString(this.mExtensionEF) + ":" + adnRecord4.mExtRecord + "\n" + IccUtils.bytesToHexString(bArr3));
                    adnRecord4.appendExtRecord(bArr3);
                } else {
                    Rlog.e("AdnRecordLoader", "Failed to read ext record. Clear the number now.");
                    adnRecord4.setNumber(PhoneConfigurationManager.SSSS);
                }
                this.mPendingExtLoads--;
            }
            Message message2 = this.mUserResponse;
            if (message2 == null || this.mPendingExtLoads != 0) {
                return;
            }
            AsyncResult.forMessage(message2).result = this.mResult;
            this.mUserResponse.sendToTarget();
            this.mUserResponse = null;
        } catch (RuntimeException e) {
            Message message3 = this.mUserResponse;
            if (message3 != null) {
                AsyncResult.forMessage(message3).exception = e;
                this.mUserResponse.sendToTarget();
                this.mUserResponse = null;
            }
        }
    }

    public IAdnRecordLoaderWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class AdnRecordLoaderWrapper implements IAdnRecordLoaderWrapper {
        private AdnRecordLoaderWrapper() {
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordLoaderWrapper
        public void notifyException(Exception exc) {
            Message message = AdnRecordLoader.this.mUserResponse;
            if (message == null || message.getTarget() == null) {
                return;
            }
            Rlog.w("AdnRecordLoader", "handleMessage RuntimeException: " + exc.getMessage());
            Rlog.w("AdnRecordLoader", "handleMessage RuntimeException: " + exc.getCause());
            if (exc.getCause() == null) {
                Rlog.d("AdnRecordLoader", "handleMessage Null RuntimeException");
                AsyncResult.forMessage(AdnRecordLoader.this.mUserResponse).exception = new CommandException(CommandException.Error.GENERIC_FAILURE);
            } else {
                AsyncResult.forMessage(AdnRecordLoader.this.mUserResponse).exception = exc.getCause();
            }
            AdnRecordLoader.this.mUserResponse.sendToTarget();
            AdnRecordLoader.this.mUserResponse = null;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordLoaderWrapper
        public void notifyResponse(Object obj) {
            AdnRecordLoader adnRecordLoader = AdnRecordLoader.this;
            Message message = adnRecordLoader.mUserResponse;
            if (message == null || adnRecordLoader.mPendingExtLoads != 0) {
                return;
            }
            AsyncResult.forMessage(message).result = obj;
            AdnRecordLoader.this.mUserResponse.sendToTarget();
            AdnRecordLoader.this.mUserResponse = null;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordLoaderWrapper
        public void setPendingExtLoads(int i) {
            AdnRecordLoader.this.mPendingExtLoads = i;
        }
    }
}
