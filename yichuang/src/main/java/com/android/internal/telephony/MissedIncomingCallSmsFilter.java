package com.android.internal.telephony;

import androidx.annotation.Nullable;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.CarrierConfigManager;
import android.telephony.Rlog;
import android.telephony.SmsMessage;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class MissedIncomingCallSmsFilter {
    private static final ComponentName PSTN_CONNECTION_SERVICE_COMPONENT = new ComponentName("com.android.phone", "com.android.services.telephony.TelephonyConnectionService");
    private static final String TAG = "MissedIncomingCallSmsFilter";
    private PersistableBundle mCarrierConfig;
    private final Phone mPhone;

    public MissedIncomingCallSmsFilter(Phone phone) {
        this.mPhone = phone;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) phone.getContext().getSystemService("carrier_config");
        if (carrierConfigManager != null) {
            this.mCarrierConfig = carrierConfigManager.getConfigForSubId(phone.getSubId());
        }
    }

    public boolean filter(byte[][] bArr, String str) {
        PersistableBundle persistableBundle;
        String[] stringArray;
        SmsMessage createFromPdu;
        if (bArr.length != 1 || (persistableBundle = this.mCarrierConfig) == null || (stringArray = persistableBundle.getStringArray("missed_incoming_call_sms_originator_string_array")) == null || (createFromPdu = SmsMessage.createFromPdu(bArr[0], str)) == null || TextUtils.isEmpty(createFromPdu.getOriginatingAddress()) || !Arrays.asList(stringArray).contains(createFromPdu.getOriginatingAddress())) {
            return false;
        }
        return processSms(createFromPdu);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.time.ZonedDateTime] */
    private long getEpochTime(String str, String str2, String str3, String str4, String str5) {
        LocalDateTime parse;
        LocalDateTime now = LocalDateTime.now();
        if (TextUtils.isEmpty(str)) {
            str = Integer.toString(now.getYear());
        }
        do {
            parse = LocalDateTime.parse(str + str2 + str3 + str4 + str5, DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
            str = Integer.toString(Integer.parseInt(str) + (-1));
        } while (parse.isAfter(now));
        return parse.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:18|19|(2:20|21)|(4:23|24|25|26)|(3:28|29|30)|(3:31|32|33)|34|(4:36|37|38|(1:40))|43|44|45|46|47) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        android.telephony.Rlog.d(com.android.internal.telephony.MissedIncomingCallSmsFilter.TAG, "Caller id is not provided or can't be parsed.");
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean processSms(@androidx.annotation.NonNull android.telephony.SmsMessage r19) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.MissedIncomingCallSmsFilter.processSms(android.telephony.SmsMessage):boolean");
    }

    private String[] splitCalls(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.split("(\\n|\\s\\n)(\\n|\\s\\n)");
        String str2 = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("splitTheMultipleCalls no of calls = ");
        sb.append(split != null ? split.length : 0);
        Rlog.d(str2, sb.toString());
        return split;
    }

    private void createMissedIncomingCallEvent(long j, @Nullable String str) {
        TelecomManager telecomManager = (TelecomManager) this.mPhone.getContext().getSystemService("telecom");
        if (telecomManager != null) {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putParcelable("android.telecom.extra.INCOMING_CALL_ADDRESS", Uri.fromParts("tel", str, null));
            }
            bundle.putLong("android.telecom.extra.CALL_CREATED_EPOCH_TIME_MILLIS", j);
            telecomManager.addNewIncomingCall(makePstnPhoneAccountHandle(this.mPhone), bundle);
        }
    }

    private PhoneAccountHandle makePstnPhoneAccountHandle(Phone phone) {
        UserHandle subscriptionUserHandle = ((SubscriptionManager) phone.getContext().getSystemService("telephony_subscription_service")).getSubscriptionUserHandle(phone.getSubId());
        if (subscriptionUserHandle != null) {
            return new PhoneAccountHandle(PSTN_CONNECTION_SERVICE_COMPONENT, String.valueOf(phone.getSubId()), subscriptionUserHandle);
        }
        return new PhoneAccountHandle(PSTN_CONNECTION_SERVICE_COMPONENT, String.valueOf(phone.getSubId()));
    }
}
