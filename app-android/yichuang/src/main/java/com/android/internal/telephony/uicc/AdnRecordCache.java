package com.android.internal.telephony.uicc;

import android.compat.annotation.UnsupportedAppUsage;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.telephony.Rlog;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.IOplusAdnRecordCache;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.gsm.UsimPhoneBookManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class AdnRecordCache extends Handler implements IccConstants {
    protected static final int EVENT_LOAD_ALL_ADN_LIKE_DONE = 1;
    protected static final int EVENT_UPDATE_ADN_DONE = 2;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected IccFileHandler mFh;
    protected IOplusAdnRecordCache mInterfaceImpl;
    private int mPhoneId;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private UsimPhoneBookManager mUsimPhoneBookManager;
    SparseArray<ArrayList<AdnRecord>> mAdnLikeFiles = new SparseArray<>();

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected SparseArray<ArrayList<Message>> mAdnLikeWaiters = new SparseArray<>();

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected SparseArray<Message> mUserWriteResponse = new SparseArray<>();
    private final Object mLock = new Object();
    private boolean mSuccess = false;
    private AdnRecordCacheWrapper mWrapper = new AdnRecordCacheWrapper();

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int extensionEfForEf(int i) {
        if (i != 20272) {
            return i != 28480 ? i != 28489 ? i != 28615 ? i != 28474 ? i != 28475 ? (i & 20479) == i ? 0 : -1 : IccConstants.EF_EXT2 : IccConstants.EF_EXT1 : IccConstants.EF_EXT6 : IccConstants.EF_EXT3 : IccConstants.EF_EXT1;
        }
        return 0;
    }

    public AdnRecordCache(IccFileHandler iccFileHandler) {
        this.mFh = iccFileHandler;
        this.mUsimPhoneBookManager = new UsimPhoneBookManager(iccFileHandler, this);
        this.mPhoneId = iccFileHandler.getWrapper().getPhoneId();
    }

    public AdnRecordCache(IccFileHandler iccFileHandler, UsimPhoneBookManager usimPhoneBookManager) {
        this.mFh = iccFileHandler;
        this.mUsimPhoneBookManager = usimPhoneBookManager;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void reset() {
        this.mAdnLikeFiles.clear();
        this.mUsimPhoneBookManager.reset();
        clearWaiters();
        clearUserWriters();
        OplusTelephonyFactory.getInstance();
        IOplusAdnRecordCache iOplusAdnRecordCache = (IOplusAdnRecordCache) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusAdnRecordCache.DEFAULT);
        this.mInterfaceImpl = iOplusAdnRecordCache;
        if (iOplusAdnRecordCache != null) {
            iOplusAdnRecordCache.reset();
        }
    }

    protected void clearWaiters() {
        int size = this.mAdnLikeWaiters.size();
        for (int i = 0; i < size; i++) {
            notifyWaiters(this.mAdnLikeWaiters.valueAt(i), new AsyncResult((Object) null, (Object) null, new RuntimeException("AdnCache reset")));
        }
        this.mAdnLikeWaiters.clear();
    }

    private void clearUserWriters() {
        int size = this.mUserWriteResponse.size();
        for (int i = 0; i < size; i++) {
            sendErrorResponse(this.mUserWriteResponse.valueAt(i), "AdnCace reset");
        }
        this.mUserWriteResponse.clear();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ArrayList<AdnRecord> getRecordsIfLoaded(int i) {
        return this.mAdnLikeFiles.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void sendErrorResponse(Message message, String str) {
        if (message != null) {
            AsyncResult.forMessage(message).exception = new RuntimeException(str);
            message.sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendErrorResponse(Message message, String str, int i) {
        CommandException fromRilErrno = CommandException.fromRilErrno(i);
        if (message != null) {
            AsyncResult.forMessage(message).exception = fromRilErrno;
            message.sendToTarget();
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void updateAdnByIndex(int i, AdnRecord adnRecord, int i2, String str, Message message) {
        AdnRecord adnRecord2;
        int extensionEfForEf = extensionEfForEf(i);
        if (extensionEfForEf < 0) {
            sendErrorResponse(message, "EF is not known ADN-like EF:0x" + Integer.toHexString(i).toUpperCase(Locale.ROOT));
            return;
        }
        if (this.mUserWriteResponse.get(i) != null) {
            sendErrorResponse(message, "Have pending update for EF:0x" + Integer.toHexString(i).toUpperCase(Locale.ROOT));
            return;
        }
        this.mUserWriteResponse.put(i, message);
        OplusTelephonyFactory.getInstance();
        IOplusAdnRecordCache iOplusAdnRecordCache = (IOplusAdnRecordCache) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusAdnRecordCache.DEFAULT);
        this.mInterfaceImpl = iOplusAdnRecordCache;
        if (iOplusAdnRecordCache != null) {
            if (i == 20272) {
                ArrayList<AdnRecord> adnList = iOplusAdnRecordCache.getAdnList();
                if (adnList == null) {
                    sendErrorResponse(message, "Adn list not exist for EF:" + i, 507);
                    return;
                }
                AdnRecord adnRecord3 = adnList.get(i2 - 1);
                int i3 = adnRecord3.mEfid;
                int i4 = adnRecord3.mExtRecord;
                adnRecord.mEfid = i3;
                adnRecord2 = adnRecord3;
                i = i3;
                extensionEfForEf = i4;
            } else {
                adnRecord2 = null;
            }
            if (this.mInterfaceImpl.checkAdnInfoError(i, adnRecord, i2, str, message, adnRecord2)) {
                return;
            }
        }
        int i5 = i;
        new AdnRecordLoader(this.mFh).updateEF(adnRecord, i5, extensionEfForEf, i2, str, obtainMessage(2, i5, i2, adnRecord));
    }

    public void updateAdnBySearch(int i, AdnRecord adnRecord, AdnRecord adnRecord2, String str, Message message) {
        ArrayList<AdnRecord> recordsIfLoaded;
        AdnRecord adnRecord3;
        int i2;
        int i3;
        int i4;
        IOplusAdnRecordCache iOplusAdnRecordCache;
        int extensionEfForEf = extensionEfForEf(i);
        if (extensionEfForEf < 0) {
            sendErrorResponse(message, "EF is not known ADN-like EF:0x" + Integer.toHexString(i).toUpperCase(Locale.ROOT));
            return;
        }
        int i5 = i;
        if (i5 == 20272) {
            recordsIfLoaded = this.mUsimPhoneBookManager.loadEfFilesFromUsim();
            if (recordsIfLoaded == null) {
                ArrayList<AdnRecord> recordsIfLoaded2 = getRecordsIfLoaded(28474);
                Rlog.d("AdnRecordCache", "updateAdnBySearch modify PBR to ADN");
                if (recordsIfLoaded2 != null) {
                    extensionEfForEf = extensionEfForEf(28474);
                    i5 = 28474;
                }
                recordsIfLoaded = recordsIfLoaded2;
            }
        } else {
            recordsIfLoaded = getRecordsIfLoaded(i);
        }
        if (recordsIfLoaded == null) {
            sendErrorResponse(message, "Adn list not exist for EF:0x" + Integer.toHexString(i5).toUpperCase(Locale.ROOT));
            return;
        }
        Iterator<AdnRecord> it = recordsIfLoaded.iterator();
        int i6 = 1;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (adnRecord.isEqual(it.next())) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            sendErrorResponse(message, "Adn record don't exist for " + adnRecord);
            return;
        }
        logd("index = " + i6);
        logd("efid = " + i5);
        if (i5 == 20272) {
            AdnRecord adnRecord4 = recordsIfLoaded.get(i6 - 1);
            int i7 = adnRecord4.mEfid;
            int i8 = adnRecord4.mExtRecord;
            int i9 = adnRecord4.mRecordNumber;
            adnRecord2.mEfid = i7;
            adnRecord2.mExtRecord = i8;
            adnRecord2.mRecordNumber = i9;
            adnRecord3 = adnRecord4;
            i3 = i7;
            i2 = i8;
            i4 = i9;
        } else {
            adnRecord3 = null;
            i2 = extensionEfForEf;
            i3 = i5;
            i4 = i6;
        }
        logd("found efid = " + i3);
        if (this.mUserWriteResponse.get(i3) != null) {
            sendErrorResponse(message, "Have pending update for EF:0x" + Integer.toHexString(i3).toUpperCase(Locale.ROOT));
            return;
        }
        OplusTelephonyFactory.getInstance();
        IOplusAdnRecordCache iOplusAdnRecordCache2 = (IOplusAdnRecordCache) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusAdnRecordCache.DEFAULT);
        this.mInterfaceImpl = iOplusAdnRecordCache2;
        if (iOplusAdnRecordCache2 != null && iOplusAdnRecordCache2.checkAdnInfoError(i3, adnRecord2, i4, str, message, adnRecord3)) {
            sendErrorResponse(message, "check adn info error");
            return;
        }
        this.mUserWriteResponse.put(i3, message);
        synchronized (this.mLock) {
            this.mSuccess = false;
            new AdnRecordLoader(this.mFh).updateEF(adnRecord2, i3, i2, i4, str, obtainMessage(2, i3, i4, adnRecord2));
            try {
                this.mLock.wait();
            } catch (InterruptedException unused) {
                sendErrorResponse(message, "wait error");
                return;
            }
        }
        logd("mSuccess = " + this.mSuccess);
        if (this.mSuccess && (iOplusAdnRecordCache = this.mInterfaceImpl) != null) {
            iOplusAdnRecordCache.updateAnrAndEmailsIfNeeded(i3, adnRecord2, i4, adnRecord3, message);
        }
    }

    public void requestLoadAllAdnLike(int i, int i2, Message message) {
        ArrayList<AdnRecord> recordsIfLoaded;
        if (i == 20272) {
            recordsIfLoaded = this.mUsimPhoneBookManager.loadEfFilesFromUsim();
            if (recordsIfLoaded == null) {
                Rlog.d("AdnRecordCache", "requestLoadAllAdnLike modify PBR to ADN");
                i = 28474;
                i2 = extensionEfForEf(28474);
                recordsIfLoaded = getRecordsIfLoaded(28474);
            }
        } else {
            recordsIfLoaded = getRecordsIfLoaded(i);
        }
        if (recordsIfLoaded != null) {
            if (message != null) {
                AsyncResult.forMessage(message).result = recordsIfLoaded;
                message.sendToTarget();
                return;
            }
            return;
        }
        ArrayList<Message> arrayList = this.mAdnLikeWaiters.get(i);
        if (arrayList != null) {
            arrayList.add(message);
            return;
        }
        ArrayList<Message> arrayList2 = new ArrayList<>();
        arrayList2.add(message);
        this.mAdnLikeWaiters.put(i, arrayList2);
        if (i2 >= 0) {
            new AdnRecordLoader(this.mFh).loadAllFromEF(i, i2, obtainMessage(1, i, 0));
            return;
        }
        if (message != null) {
            AsyncResult.forMessage(message).exception = new RuntimeException("EF is not known ADN-like EF:0x" + Integer.toHexString(i).toUpperCase(Locale.ROOT));
            message.sendToTarget();
        }
    }

    private void notifyWaiters(ArrayList<Message> arrayList, AsyncResult asyncResult) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Message message = arrayList.get(i);
            AsyncResult.forMessage(message, asyncResult.result, asyncResult.exception);
            message.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ArrayList<Message> arrayList;
        int i = message.what;
        if (i == 1) {
            AsyncResult asyncResult = (AsyncResult) message.obj;
            int i2 = message.arg1;
            synchronized (this.mAdnLikeWaiters) {
                arrayList = this.mAdnLikeWaiters.get(i2);
                this.mAdnLikeWaiters.delete(i2);
            }
            if (asyncResult.exception == null) {
                this.mAdnLikeFiles.put(i2, (ArrayList) asyncResult.result);
            }
            notifyWaiters(arrayList, asyncResult);
            return;
        }
        if (i != 2) {
            return;
        }
        AsyncResult asyncResult2 = (AsyncResult) message.obj;
        int i3 = message.arg1;
        int i4 = message.arg2;
        AdnRecord adnRecord = (AdnRecord) asyncResult2.userObj;
        OplusTelephonyFactory.getInstance();
        IOplusAdnRecordCache iOplusAdnRecordCache = (IOplusAdnRecordCache) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusAdnRecordCache.DEFAULT);
        this.mInterfaceImpl = iOplusAdnRecordCache;
        if (iOplusAdnRecordCache != null && Build.isMtkPlatform()) {
            i4 = this.mInterfaceImpl.getIndexFromEFAdn1(this.mFh, i3, i4);
            Rlog.d("AdnRecordCache", "EVENT_UPDATE_ADN_DONE index:" + i4);
        }
        if (asyncResult2.exception == null) {
            SparseArray<ArrayList<AdnRecord>> sparseArray = this.mAdnLikeFiles;
            if (sparseArray != null && i4 > 0) {
                sparseArray.get(i3).set(i4 - 1, adnRecord);
            }
            this.mUsimPhoneBookManager.invalidateCache();
            IOplusAdnRecordCache iOplusAdnRecordCache2 = this.mInterfaceImpl;
            if (iOplusAdnRecordCache2 != null) {
                iOplusAdnRecordCache2.updateRecordsExt(i3, i4, adnRecord);
            }
        }
        Message message2 = this.mUserWriteResponse.get(i3);
        this.mUserWriteResponse.delete(i3);
        this.mSuccess = asyncResult2.exception == null;
        synchronized (this.mLock) {
            this.mLock.notifyAll();
        }
        if (asyncResult2.exception == null || message2 == null) {
            return;
        }
        AsyncResult.forMessage(message2, new Integer(i4), asyncResult2.exception);
        message2.sendToTarget();
    }

    @VisibleForTesting
    protected void setAdnLikeWriters(int i, ArrayList<Message> arrayList) {
        this.mAdnLikeWaiters.put(IccConstants.EF_MBDN, arrayList);
    }

    @VisibleForTesting
    protected void setAdnLikeFiles(int i, ArrayList<AdnRecord> arrayList) {
        this.mAdnLikeFiles.put(IccConstants.EF_MBDN, arrayList);
    }

    @VisibleForTesting
    protected void setUserWriteResponse(int i, Message message) {
        this.mUserWriteResponse.put(IccConstants.EF_MBDN, message);
    }

    @VisibleForTesting
    protected UsimPhoneBookManager getUsimPhoneBookManager() {
        return this.mUsimPhoneBookManager;
    }

    public IAdnRecordCacheWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class AdnRecordCacheWrapper implements IAdnRecordCacheWrapper {
        private AdnRecordCacheWrapper() {
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public UsimPhoneBookManager getUsimPhoneBookManager() {
            return AdnRecordCache.this.mUsimPhoneBookManager;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public void sendErrorResponse(Message message, String str) {
            AdnRecordCache.this.sendErrorResponse(message, str);
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public void sendErrorResponse(Message message, String str, int i) {
            AdnRecordCache.this.sendErrorResponse(message, str, i);
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public SparseArray<Message> getUserWriteResponse() {
            return AdnRecordCache.this.mUserWriteResponse;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public SparseArray<ArrayList<AdnRecord>> getAdnLikeFiles() {
            return AdnRecordCache.this.mAdnLikeFiles;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public SparseArray<ArrayList<Message>> getAdnLikeWaiters() {
            return AdnRecordCache.this.mAdnLikeWaiters;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public IccFileHandler getIccFileHandler() {
            return AdnRecordCache.this.mFh;
        }

        @Override // com.android.internal.telephony.uicc.IAdnRecordCacheWrapper
        public int getPhoneId() {
            return AdnRecordCache.this.mPhoneId;
        }
    }

    private void logd(String str) {
        Rlog.d("AdnRecordCache", str);
    }
}
