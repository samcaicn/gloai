package com.android.internal.telephony.cdma;

import com.android.internal.telephony.SmsAddress;
import com.android.internal.telephony.cdma.sms.CdmaSmsAddress;
import com.android.internal.telephony.cdma.sms.SmsEnvelope;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ICdmaSmsMessageExt {
    default void setAddrOEM(SmsEnvelope env, int parameterId, SmsAddress originatingAddress, SmsAddress recipientAddress, CdmaSmsAddress addr) {
    }
}
