package com.oplus.internal.telephony;

import com.android.internal.telephony.IOplusServiceStateTracker;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.ServiceStateTracker;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ServiceStateTrackerExt {
    private IOplusServiceStateTracker mImpl;
    private Phone mPhone;
    private ServiceStateTracker mServiceStateTracker;

    public ServiceStateTrackerExt(Phone phone) {
        this.mPhone = phone;
        if (this.mPhone != null) {
            this.mImpl = OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusServiceStateTracker.DEFAULT);
            this.mServiceStateTracker = this.mPhone.getServiceStateTracker();
        }
    }

    public boolean hasPendingRadioPowerOff() {
        if (this.mServiceStateTracker != null) {
            return this.mServiceStateTracker.getWrapper().hasPendingRadioPowerOff();
        }
        return false;
    }

    public String getLocatedPlmn() {
        if (this.mImpl != null) {
            return this.mImpl.getLocatedPlmn();
        }
        return null;
    }
}
