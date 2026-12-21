package com.android.internal.telephony.metrics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.os.SystemClock;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.nano.PersistAtomsProto;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataNetworkValidationStats {

    @NonNull
    private final PersistAtomsStorage mAtomsStorage = PhoneFactory.getMetricsCollector().getAtomsStorage();

    @Nullable
    private PersistAtomsProto.DataNetworkValidation mDataNetworkValidation;

    @NonNull
    private final Phone mPhone;
    private long mRequestedTimeInMillis;

    public DataNetworkValidationStats(@NonNull Phone phone) {
        this.mPhone = phone;
    }

    public void onRequestNetworkValidation(int i) {
        if (this.mDataNetworkValidation == null) {
            this.mDataNetworkValidation = getDefaultProto(i);
            this.mRequestedTimeInMillis = getTimeMillis();
        }
    }

    public void onHandoverAttempted() {
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation = this.mDataNetworkValidation;
        if (dataNetworkValidation != null) {
            dataNetworkValidation.handoverAttempted = true;
        }
    }

    public void onDataNetworkDisconnected(int i) {
        if (this.mDataNetworkValidation == null) {
            return;
        }
        calcElapsedTime();
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation = this.mDataNetworkValidation;
        dataNetworkValidation.networkType = i;
        dataNetworkValidation.signalStrength = this.mPhone.getSignalStrength().getLevel();
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation2 = this.mDataNetworkValidation;
        dataNetworkValidation2.validationResult = 0;
        this.mAtomsStorage.addDataNetworkValidation(dataNetworkValidation2);
        clear();
    }

    public void onUpdateNetworkValidationState(int i, int i2) {
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation = this.mDataNetworkValidation;
        if (dataNetworkValidation == null) {
            return;
        }
        if (i == 0) {
            dataNetworkValidation.validationResult = 1;
        } else {
            if (i == 1 || i == 2) {
                return;
            }
            if (i == 3 || i == 4) {
                dataNetworkValidation.validationResult = i;
            }
        }
        calcElapsedTime();
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation2 = this.mDataNetworkValidation;
        dataNetworkValidation2.networkType = i2;
        dataNetworkValidation2.signalStrength = this.mPhone.getSignalStrength().getLevel();
        this.mAtomsStorage.addDataNetworkValidation(this.mDataNetworkValidation);
        clear();
    }

    private void calcElapsedTime() {
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation = this.mDataNetworkValidation;
        if (dataNetworkValidation == null || this.mRequestedTimeInMillis == 0) {
            return;
        }
        dataNetworkValidation.elapsedTimeInMillis = getTimeMillis() - this.mRequestedTimeInMillis;
    }

    @VisibleForTesting
    protected long getTimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    private void clear() {
        this.mDataNetworkValidation = null;
        this.mRequestedTimeInMillis = 0L;
    }

    @NonNull
    private PersistAtomsProto.DataNetworkValidation getDefaultProto(int i) {
        PersistAtomsProto.DataNetworkValidation dataNetworkValidation = new PersistAtomsProto.DataNetworkValidation();
        dataNetworkValidation.networkType = 0;
        dataNetworkValidation.apnTypeBitmask = i;
        dataNetworkValidation.signalStrength = 0;
        dataNetworkValidation.validationResult = 0;
        dataNetworkValidation.elapsedTimeInMillis = 0L;
        dataNetworkValidation.handoverAttempted = false;
        dataNetworkValidation.networkValidationCount = 1;
        return dataNetworkValidation;
    }
}
