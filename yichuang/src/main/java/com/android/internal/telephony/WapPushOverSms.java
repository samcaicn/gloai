package com.android.internal.telephony;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.BroadcastOptions;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerWhitelistManager;
import android.os.RemoteException;
import android.os.UserHandle;
import android.telephony.SmsManager;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.android.internal.telephony.IWapPushManager;
import com.android.internal.telephony.InboundSmsHandler;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.telephony.Rlog;
import com.google.android.mms.pdu.GenericPdu;
import com.google.android.mms.pdu.NotificationInd;
import com.google.android.mms.pdu.PduParser;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class WapPushOverSms implements ServiceConnection {

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final Context mContext;
    public IOplusWapPushOverSms mImpl;
    PowerWhitelistManager mPowerWhitelistManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private volatile IWapPushManager mWapPushManager;
    private String mWapPushManagerPackage;
    public String mScAddress = PhoneConfigurationManager.SSSS;
    private IWapPushOverSmsWrapper mWrapper = new WapPushOverSmsWrapper();

    private void bindWapPushManagerService(Context context) {
        Intent intent = new Intent(IWapPushManager.class.getName());
        ComponentName resolveSystemService = resolveSystemService(context.getPackageManager(), intent);
        intent.setComponent(resolveSystemService);
        if (resolveSystemService == null || !context.bindService(intent, this, 1)) {
            Rlog.e("WAP PUSH", "bindService() for wappush manager failed");
        } else {
            synchronized (this) {
                this.mWapPushManagerPackage = resolveSystemService.getPackageName();
            }
        }
    }

    @Nullable
    private static ComponentName resolveSystemService(@NonNull PackageManager packageManager, @NonNull Intent intent) {
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 1048576);
        ComponentName componentName = null;
        if (queryIntentServices == null) {
            return null;
        }
        int i = 0;
        while (i < queryIntentServices.size()) {
            ServiceInfo serviceInfo = queryIntentServices.get(i).serviceInfo;
            ComponentName componentName2 = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
            if (componentName != null) {
                throw new IllegalStateException("Multiple system services handle " + intent + ": " + componentName + ", " + componentName2);
            }
            i++;
            componentName = componentName2;
        }
        return componentName;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.mWapPushManager = IWapPushManager.Stub.asInterface(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.mWapPushManager = null;
    }

    public WapPushOverSms(Context context) {
        this.mImpl = null;
        this.mContext = context;
        this.mPowerWhitelistManager = (PowerWhitelistManager) context.getSystemService(PowerWhitelistManager.class);
        this.mImpl = (IOplusWapPushOverSms) OplusTelephonyFactory.getInstance().getFeature(IOplusWapPushOverSms.DEFAULT, this, context);
        bindWapPushManagerService(context);
    }

    public void dispose() {
        if (this.mWapPushManager != null) {
            this.mContext.unbindService(this);
        } else {
            Rlog.e("WAP PUSH", "dispose: not bound to a wappush manager");
        }
    }

    private DecodedResult decodeWapPdu(byte[] bArr, InboundSmsHandler inboundSmsHandler) {
        String str;
        int i;
        int phoneId;
        int i2;
        int i3;
        WspTypeDecoder makeWspTypeDecoder;
        byte[] bArr2;
        GenericPdu genericPdu;
        int i4;
        byte[] bArr3;
        int i5;
        DecodedResult decodedResult = new DecodedResult();
        try {
            int i6 = bArr[0] & 255;
            i = bArr[1] & 255;
            phoneId = inboundSmsHandler.getPhone().getPhoneId();
            if (i == 6 || i == 7) {
                i2 = i6;
                i3 = 2;
            } else {
                int integer = this.mContext.getResources().getInteger(17695031);
                IOplusWapPushOverSms iOplusWapPushOverSms = this.mImpl;
                if (iOplusWapPushOverSms != null) {
                    integer = iOplusWapPushOverSms.getValidWapPushIndex(bArr, integer);
                }
                if (integer != -1) {
                    int i7 = integer + 1;
                    i2 = bArr[integer] & 255;
                    i3 = integer + 2;
                    i = bArr[i7] & 255;
                    if (i != 6 && i != 7) {
                        decodedResult.statusCode = 1;
                        return decodedResult;
                    }
                } else {
                    decodedResult.statusCode = 1;
                    return decodedResult;
                }
            }
            makeWspTypeDecoder = TelephonyComponentFactory.getInstance().inject(WspTypeDecoder.class.getName()).makeWspTypeDecoder(bArr);
        } catch (ArrayIndexOutOfBoundsException e) {
            e = e;
            str = "WAP PUSH";
            Rlog.e(str, "ignoring dispatchWapPdu() array index exception: " + e);
            decodedResult.statusCode = 2;
            return decodedResult;
        }
        if (!makeWspTypeDecoder.decodeUintvarInteger(i3)) {
            decodedResult.statusCode = 2;
            return decodedResult;
        }
        int i8 = i;
        int value32 = (int) makeWspTypeDecoder.getValue32();
        int decodedDataLength = i3 + makeWspTypeDecoder.getDecodedDataLength();
        if (!makeWspTypeDecoder.decodeContentType(decodedDataLength)) {
            decodedResult.statusCode = 2;
            return decodedResult;
        }
        String valueString = makeWspTypeDecoder.getValueString();
        long value322 = makeWspTypeDecoder.getValue32();
        int decodedDataLength2 = decodedDataLength + makeWspTypeDecoder.getDecodedDataLength();
        byte[] bArr4 = new byte[value32];
        System.arraycopy(bArr, decodedDataLength, bArr4, 0, value32);
        if (valueString == null || !valueString.equals(WspTypeDecoder.CONTENT_TYPE_B_PUSH_CO)) {
            int i9 = decodedDataLength + value32;
            int length = bArr.length - i9;
            bArr2 = new byte[length];
            System.arraycopy(bArr, i9, bArr2, 0, length);
        } else {
            bArr2 = bArr;
        }
        int subscriptionId = SubscriptionManager.getSubscriptionId(phoneId);
        if (!SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
            subscriptionId = SmsManager.getDefaultSmsSubscriptionId();
        }
        int i10 = subscriptionId;
        try {
            genericPdu = new PduParser(bArr2, shouldParseContentDisposition(i10)).parse();
        } catch (Exception e2) {
            Rlog.e("WAP PUSH", "Unable to parse PDU: " + e2.toString());
            genericPdu = null;
        }
        if (genericPdu == null || genericPdu.getMessageType() != 130) {
            str = "WAP PUSH";
            i4 = phoneId;
            bArr3 = bArr4;
            i5 = i8;
        } else {
            NotificationInd notificationInd = (NotificationInd) genericPdu;
            Phone phone = inboundSmsHandler.getPhone();
            if (phone != null) {
                i5 = i8;
                IOplusInboundSmsHandler iOplusInboundSmsHandler = (IOplusInboundSmsHandler) OplusTelephonyFactory.getFeatureFromCache(phone.getPhoneId(), IOplusInboundSmsHandler.DEFAULT);
                if (iOplusInboundSmsHandler != null && iOplusInboundSmsHandler.isMmsBlockByPolicy()) {
                    decodedResult.statusCode = 2;
                    return decodedResult;
                }
                if (iOplusInboundSmsHandler != null && notificationInd.getFrom() != null && iOplusInboundSmsHandler.isMmsBlockByList(notificationInd.getFrom().getString())) {
                    decodedResult.statusCode = 2;
                    return decodedResult;
                }
            } else {
                i5 = i8;
            }
            str = "WAP PUSH";
            try {
                IOplusSmsManager iOplusSmsManager = (IOplusSmsManager) OplusTelephonyFactory.getInstance().getFeature(IOplusSmsManager.DEFAULT, new Object[0]);
                i4 = phoneId;
                bArr3 = bArr4;
                WapPushCache.putWapMessageSize(notificationInd.getContentLocation(), notificationInd.getTransactionId(), notificationInd.getMessageSize());
                if (notificationInd.getFrom() != null && (BlockChecker.isBlocked(this.mContext, notificationInd.getFrom().getString(), null) || (iOplusSmsManager != null && iOplusSmsManager.oemIsMtSmsBlockByVirtualRemote(notificationInd.getFrom().getString())))) {
                    decodedResult.statusCode = 1;
                    if (!IOplusInboundSmsHandler.checkMmsApkInstalled(this.mContext)) {
                        return decodedResult;
                    }
                    decodedResult.isBlock = true;
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                e = e3;
                Rlog.e(str, "ignoring dispatchWapPdu() array index exception: " + e);
                decodedResult.statusCode = 2;
                return decodedResult;
            }
        }
        if (makeWspTypeDecoder.seekXWapApplicationId(decodedDataLength2, (value32 + decodedDataLength2) - 1)) {
            makeWspTypeDecoder.decodeXWapApplicationId((int) makeWspTypeDecoder.getValue32());
            String valueString2 = makeWspTypeDecoder.getValueString();
            if (valueString2 == null) {
                valueString2 = Integer.toString((int) makeWspTypeDecoder.getValue32());
            }
            decodedResult.wapAppId = valueString2;
            decodedResult.contentType = valueString == null ? Long.toString(value322) : valueString;
        }
        decodedResult.subId = i10;
        decodedResult.phoneId = i4;
        decodedResult.parsedPdu = genericPdu;
        decodedResult.mimeType = valueString;
        decodedResult.transactionId = i2;
        decodedResult.pduType = i5;
        decodedResult.header = bArr3;
        decodedResult.intentData = bArr2;
        decodedResult.contentTypeParameters = makeWspTypeDecoder.getContentParameters();
        decodedResult.statusCode = -1;
        return decodedResult;
    }

    public int dispatchWapPdu(byte[] bArr, InboundSmsHandler.SmsBroadcastReceiver smsBroadcastReceiver, InboundSmsHandler inboundSmsHandler, String str, int i, long j) {
        Bundle bundle;
        IOplusWapPushOverSms iOplusWapPushOverSms;
        DecodedResult decodeWapPdu = decodeWapPdu(bArr, inboundSmsHandler);
        int i2 = decodeWapPdu.statusCode;
        if (i2 != -1) {
            return i2;
        }
        Phone phone = inboundSmsHandler.getPhone();
        if (phone != null) {
        }
        if (decodeWapPdu.wapAppId != null) {
            try {
                IWapPushManager iWapPushManager = this.mWapPushManager;
                if (iWapPushManager != null) {
                    synchronized (this) {
                        this.mPowerWhitelistManager.whitelistAppTemporarilyForEvent(this.mWapPushManagerPackage, 2, 315, "mms-mgr");
                    }
                    Intent intent = new Intent();
                    intent.putExtra("transactionId", decodeWapPdu.transactionId);
                    intent.putExtra("pduType", decodeWapPdu.pduType);
                    intent.putExtra("header", decodeWapPdu.header);
                    intent.putExtra("data", decodeWapPdu.intentData);
                    intent.putExtra("contentTypeParameters", decodeWapPdu.contentTypeParameters);
                    SubscriptionManager.putPhoneIdAndSubIdExtra(intent, decodeWapPdu.phoneId);
                    if (!TextUtils.isEmpty(str)) {
                        intent.putExtra("address", str);
                    }
                    IOplusWapPushOverSms iOplusWapPushOverSms2 = this.mImpl;
                    if (iOplusWapPushOverSms2 != null) {
                        iOplusWapPushOverSms2.oemSetScAddress(intent, this.mScAddress);
                    }
                    int processMessage = iWapPushManager.processMessage(decodeWapPdu.wapAppId, decodeWapPdu.contentType, intent);
                    if ((processMessage & 1) > 0 && (processMessage & 32768) == 0) {
                        return 1;
                    }
                }
            } catch (RemoteException unused) {
            }
        }
        if (decodeWapPdu.mimeType == null) {
            return 2;
        }
        Intent intent2 = new Intent("android.provider.Telephony.WAP_PUSH_DELIVER");
        intent2.setType(decodeWapPdu.mimeType);
        intent2.putExtra("transactionId", decodeWapPdu.transactionId);
        intent2.putExtra("pduType", decodeWapPdu.pduType);
        intent2.putExtra("header", decodeWapPdu.header);
        intent2.putExtra("data", decodeWapPdu.intentData);
        intent2.putExtra("contentTypeParameters", decodeWapPdu.contentTypeParameters);
        if (!TextUtils.isEmpty(str)) {
            intent2.putExtra("address", str);
        }
        if (j != 0) {
            intent2.putExtra("messageId", j);
        }
        IOplusWapPushOverSms iOplusWapPushOverSms3 = this.mImpl;
        if (iOplusWapPushOverSms3 != null) {
            iOplusWapPushOverSms3.oemSetScAddress(intent2, this.mScAddress);
        }
        UserHandle subscriptionUserHandle = TelephonyUtils.getSubscriptionUserHandle(this.mContext, i);
        ComponentName defaultMmsApplicationAsUser = SmsApplication.getDefaultMmsApplicationAsUser(this.mContext, true, subscriptionUserHandle);
        if (phone != null) {
            defaultMmsApplicationAsUser = ((IOplusInboundSmsHandler) OplusTelephonyFactory.getFeatureFromCache(phone.getPhoneId(), IOplusInboundSmsHandler.DEFAULT)).romDealWithMtMms(decodeWapPdu.isBlock, intent2, defaultMmsApplicationAsUser);
        }
        if (defaultMmsApplicationAsUser != null) {
            intent2.setComponent(defaultMmsApplicationAsUser);
            long whitelistAppTemporarilyForEvent = this.mPowerWhitelistManager.whitelistAppTemporarilyForEvent(defaultMmsApplicationAsUser.getPackageName(), 2, 315, "mms-app");
            BroadcastOptions makeBasic = BroadcastOptions.makeBasic();
            makeBasic.setTemporaryAppAllowlist(whitelistAppTemporarilyForEvent, 0, 315, PhoneConfigurationManager.SSSS);
            bundle = makeBasic.toBundle();
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if (phone != null && (iOplusWapPushOverSms = this.mImpl) != null) {
            iOplusWapPushOverSms.recordDispatchedWapPushId(j, phone, true, defaultMmsApplicationAsUser != null ? defaultMmsApplicationAsUser.getPackageName() : "none sms app");
        }
        if (subscriptionUserHandle == null) {
            subscriptionUserHandle = UserHandle.SYSTEM;
        }
        inboundSmsHandler.dispatchIntent(intent2, getPermissionForType(decodeWapPdu.mimeType), getAppOpsStringPermissionForIntent(decodeWapPdu.mimeType), bundle2, smsBroadcastReceiver, subscriptionUserHandle, i);
        return -1;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isWapPushForMms(byte[] bArr, InboundSmsHandler inboundSmsHandler) {
        DecodedResult decodeWapPdu = decodeWapPdu(bArr, inboundSmsHandler);
        return decodeWapPdu.statusCode == -1 && WspTypeDecoder.CONTENT_TYPE_B_MMS.equals(decodeWapPdu.mimeType);
    }

    private static boolean shouldParseContentDisposition(int i) {
        return SmsManager.getSmsManagerForSubscriptionId(i).getCarrierConfigValues().getBoolean("supportMmsContentDisposition", true);
    }

    public static String getPermissionForType(String str) {
        if (WspTypeDecoder.CONTENT_TYPE_B_MMS.equals(str)) {
            return "android.permission.RECEIVE_MMS";
        }
        return "android.permission.RECEIVE_WAP_PUSH";
    }

    public static String getAppOpsStringPermissionForIntent(String str) {
        if (WspTypeDecoder.CONTENT_TYPE_B_MMS.equals(str)) {
            return "android:receive_mms";
        }
        return "android:receive_wap_push";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DecodedResult {
        String contentType;
        HashMap<String, String> contentTypeParameters;
        byte[] header;
        byte[] intentData;
        boolean isBlock;
        String mimeType;
        GenericPdu parsedPdu;
        int pduType;
        int phoneId;
        int statusCode;
        int subId;
        int transactionId;
        String wapAppId;

        private DecodedResult() {
            this.isBlock = false;
        }
    }

    public IWapPushOverSmsWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class WapPushOverSmsWrapper implements IWapPushOverSmsWrapper {
        public WapPushOverSmsWrapper() {
        }

        @Override // com.android.internal.telephony.IWapPushOverSmsWrapper
        public void oemSetScAddress(String str) {
            WapPushOverSms.this.mScAddress = str;
        }
    }
}
