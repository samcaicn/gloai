package com.android.internal.telephony.imsphone;

import android.R;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import android.content.res.Resources;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.ResultReceiver;
import android.telephony.CarrierConfigManager;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.telephony.gsm.SmsMessage;
import android.telephony.ims.ImsCallForwardInfo;
import android.telephony.ims.ImsSsData;
import android.telephony.ims.ImsSsInfo;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.android.ims.ImsException;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CallForwardInfo;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.IOplusMmi;
import com.android.internal.telephony.IOplusPhone;
import com.android.internal.telephony.MmiCode;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.OplusTelephonyUtils;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.gsm.GsmMmiCode;
import com.android.internal.telephony.gsm.IOplusGsmMmiCode;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.util.ArrayUtils;
import com.android.telephony.Rlog;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final class ImsPhoneMmiCode extends Handler implements MmiCode {
    protected static final String SC_CF_NOT_REGISTER = "68";

    @Deprecated
    public static final String UT_BUNDLE_KEY_CLIR = "queryClir";

    @Deprecated
    public static final String UT_BUNDLE_KEY_SSINFO = "imsSsInfo";
    private static Pattern sPatternSuppService = Pattern.compile("((\\*|#|\\*#|\\*\\*|##)(\\d{2,3})(\\*([^*#]*)(\\*([^*#]*)(\\*([^*#]*)(\\*([^*#]*))?)?)?)?#)(.*)");
    private String mAction;
    private ResultReceiver mCallbackReceiver;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private Context mContext;
    private String mDialingNumber;
    private IccRecords mIccRecords;
    protected IOplusMmi mInterfaceImpl;
    private boolean mIsCallFwdReg;
    private boolean mIsNetworkInitiatedUSSD;
    private boolean mIsPendingUSSD;
    private boolean mIsSsInfo;
    private boolean mIsUssdRequest;
    private CharSequence mMessage;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ImsPhone mPhone;
    private String mPoundString;
    private String mPwd;
    private String mSc;
    private String mSia;
    private String mSib;
    private String mSic;
    private MmiCode.State mState;

    private boolean isServiceClassVoiceVideoOrNone(int i) {
        return i == 0 || i == 1 || i == 80 || i == 512;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    @VisibleForTesting
    public static ImsPhoneMmiCode newFromDialString(String str, ImsPhone imsPhone) {
        return newFromDialString(str, imsPhone, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImsPhoneMmiCode newFromDialString(String str, ImsPhone imsPhone, ResultReceiver resultReceiver) {
        if (!str.startsWith("*") && !str.startsWith("#") && !str.endsWith("#") && str.length() > 2) {
            Rlog.d("ImsPhoneMmiCode", "Not belong to MMI format.");
            return null;
        }
        if ((imsPhone.getDefaultPhone().getServiceState().getVoiceRoaming() && imsPhone.getDefaultPhone().supportsConversionOfCdmaCallerIdMmiCodesWhileRoaming()) || (isEmergencyNumber(imsPhone, str) && isCarrierSupportCallerIdVerticalServiceCodes(imsPhone))) {
            str = convertCdmaMmiCodesTo3gppMmiCodes(str);
        }
        Matcher matcher = sPatternSuppService.matcher(str);
        if (matcher.matches()) {
            ImsPhoneMmiCode imsPhoneMmiCode = new ImsPhoneMmiCode(imsPhone);
            imsPhoneMmiCode.mPoundString = makeEmptyNull(matcher.group(1));
            imsPhoneMmiCode.mAction = makeEmptyNull(matcher.group(2));
            imsPhoneMmiCode.mSc = makeEmptyNull(matcher.group(3));
            imsPhoneMmiCode.mSia = makeEmptyNull(matcher.group(5));
            imsPhoneMmiCode.mSib = makeEmptyNull(matcher.group(7));
            imsPhoneMmiCode.mSic = makeEmptyNull(matcher.group(9));
            imsPhoneMmiCode.mPwd = makeEmptyNull(matcher.group(11));
            String makeEmptyNull = makeEmptyNull(matcher.group(12));
            imsPhoneMmiCode.mDialingNumber = makeEmptyNull;
            imsPhoneMmiCode.mCallbackReceiver = resultReceiver;
            if (makeEmptyNull != null && makeEmptyNull.endsWith("#") && str.endsWith("#")) {
                ImsPhoneMmiCode imsPhoneMmiCode2 = new ImsPhoneMmiCode(imsPhone);
                imsPhoneMmiCode2.mPoundString = str;
                return imsPhoneMmiCode2;
            }
            if (imsPhoneMmiCode.isFacToDial()) {
                return null;
            }
            return imsPhoneMmiCode;
        }
        if (str.endsWith("#")) {
            ImsPhoneMmiCode imsPhoneMmiCode3 = new ImsPhoneMmiCode(imsPhone);
            imsPhoneMmiCode3.mPoundString = str;
            return imsPhoneMmiCode3;
        }
        if (GsmMmiCode.isTwoDigitShortCode(imsPhone.getContext(), imsPhone.getSubId(), str) || !isShortCode(str, imsPhone)) {
            return null;
        }
        ImsPhoneMmiCode imsPhoneMmiCode4 = new ImsPhoneMmiCode(imsPhone);
        imsPhoneMmiCode4.mDialingNumber = str;
        return imsPhoneMmiCode4;
    }

    private static String convertCdmaMmiCodesTo3gppMmiCodes(String str) {
        Matcher matcher = MmiCode.sPatternCdmaMmiCodeWhileRoaming.matcher(str);
        if (!matcher.matches()) {
            return str;
        }
        String makeEmptyNull = makeEmptyNull(matcher.group(1));
        String group = matcher.group(2);
        String makeEmptyNull2 = makeEmptyNull(matcher.group(3));
        if (makeEmptyNull.equals("67") && makeEmptyNull2 != null) {
            return "#31#" + group + makeEmptyNull2;
        }
        if (!makeEmptyNull.equals("82") || makeEmptyNull2 == null) {
            return str;
        }
        return "*31#" + group + makeEmptyNull2;
    }

    public static ImsPhoneMmiCode newNetworkInitiatedUssd(String str, boolean z, ImsPhone imsPhone) {
        ImsPhoneMmiCode imsPhoneMmiCode = new ImsPhoneMmiCode(imsPhone);
        imsPhoneMmiCode.mMessage = str;
        imsPhoneMmiCode.mIsUssdRequest = z;
        imsPhoneMmiCode.mIsNetworkInitiatedUSSD = true;
        if (z) {
            imsPhoneMmiCode.mIsPendingUSSD = true;
            imsPhoneMmiCode.mState = MmiCode.State.PENDING;
        } else {
            imsPhoneMmiCode.mState = MmiCode.State.COMPLETE;
        }
        return imsPhoneMmiCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImsPhoneMmiCode newFromUssdUserInput(String str, ImsPhone imsPhone) {
        ImsPhoneMmiCode imsPhoneMmiCode = new ImsPhoneMmiCode(imsPhone);
        imsPhoneMmiCode.mMessage = str;
        imsPhoneMmiCode.mState = MmiCode.State.PENDING;
        imsPhoneMmiCode.mIsPendingUSSD = true;
        return imsPhoneMmiCode;
    }

    private static String makeEmptyNull(String str) {
        if (str == null || str.length() != 0) {
            return str;
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private static boolean isEmptyOrNull(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    private static int scToCallForwardReason(String str) {
        if (str == null) {
            throw new RuntimeException("invalid call forward sc");
        }
        if (str.equals("002")) {
            return 4;
        }
        if (str.equals("21")) {
            return 0;
        }
        if (str.equals("67")) {
            return 1;
        }
        if (str.equals("62")) {
            return 3;
        }
        if (str.equals("61")) {
            return 2;
        }
        if (str.equals("004")) {
            return 5;
        }
        if (str.equals(SC_CF_NOT_REGISTER)) {
            return 6;
        }
        throw new RuntimeException("invalid call forward sc");
    }

    private static int siToServiceClass(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int parseInt = Integer.parseInt(str, 10);
        if (parseInt == 16) {
            return 8;
        }
        if (parseInt == 99) {
            return 64;
        }
        switch (parseInt) {
            case 10:
                return 13;
            case 11:
                return 1;
            case 12:
                return 12;
            case 13:
                return 4;
            default:
                switch (parseInt) {
                    case 19:
                        return 5;
                    case 20:
                        return 48;
                    case 21:
                        return SmsMessage.MAX_USER_DATA_SEPTETS;
                    case 22:
                        return 80;
                    default:
                        switch (parseInt) {
                            case 24:
                                return OplusTelephonyUtils.isMTKPlatform() ? 528 : 16;
                            case 25:
                                return 32;
                            case 26:
                                return 17;
                            default:
                                throw new RuntimeException("unsupported MMI service code " + str);
                        }
                }
        }
    }

    private static int siToTime(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        return Integer.parseInt(str, 10);
    }

    static boolean isServiceCodeCallForwarding(String str) {
        return str != null && (str.equals("21") || str.equals("67") || str.equals("61") || str.equals("62") || str.equals("002") || str.equals("004") || str.equals(SC_CF_NOT_REGISTER));
    }

    static boolean isServiceCodeCallBarring(String str) {
        String[] stringArray;
        Resources system = Resources.getSystem();
        if (str != null && (stringArray = system.getStringArray(R.array.config_default_vm_number)) != null) {
            for (String str2 : stringArray) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean isPinPukCommand(String str) {
        return str != null && (str.equals("04") || str.equals("042") || str.equals("05") || str.equals("052"));
    }

    public static boolean isSuppServiceCodes(String str, Phone phone) {
        if (phone != null && phone.getServiceState().getVoiceRoaming() && phone.getDefaultPhone().supportsConversionOfCdmaCallerIdMmiCodesWhileRoaming()) {
            str = convertCdmaMmiCodesTo3gppMmiCodes(str);
        }
        Matcher matcher = sPatternSuppService.matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        String makeEmptyNull = makeEmptyNull(matcher.group(3));
        if (isServiceCodeCallForwarding(makeEmptyNull) || isServiceCodeCallBarring(makeEmptyNull)) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals("22")) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals("30")) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals("31")) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals(IOplusGsmMmiCode.SC_COLP)) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals(IOplusGsmMmiCode.SC_COLR)) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals(IOplusGsmMmiCode.SC_CNAP)) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals("156")) {
            return true;
        }
        if (makeEmptyNull != null && makeEmptyNull.equals("157")) {
            return true;
        }
        if (makeEmptyNull == null || !makeEmptyNull.equals("03")) {
            return (makeEmptyNull != null && makeEmptyNull.equals("43")) || isPinPukCommand(makeEmptyNull);
        }
        return true;
    }

    static String scToBarringFacility(String str) {
        if (str == null) {
            throw new RuntimeException("invalid call barring sc");
        }
        if (str.equals("33")) {
            return CommandsInterface.CB_FACILITY_BAOC;
        }
        if (str.equals("331")) {
            return CommandsInterface.CB_FACILITY_BAOIC;
        }
        if (str.equals("332")) {
            return CommandsInterface.CB_FACILITY_BAOICxH;
        }
        if (str.equals("35")) {
            return CommandsInterface.CB_FACILITY_BAIC;
        }
        if (str.equals("351")) {
            return CommandsInterface.CB_FACILITY_BAICr;
        }
        if (str.equals("330")) {
            return CommandsInterface.CB_FACILITY_BA_ALL;
        }
        if (str.equals("333")) {
            return CommandsInterface.CB_FACILITY_BA_MO;
        }
        if (str.equals("353")) {
            return CommandsInterface.CB_FACILITY_BA_MT;
        }
        throw new RuntimeException("invalid call barring sc");
    }

    public ImsPhoneMmiCode(ImsPhone imsPhone) {
        super(imsPhone.getHandler().getLooper());
        this.mState = MmiCode.State.PENDING;
        this.mIsSsInfo = false;
        this.mPhone = imsPhone;
        this.mContext = imsPhone.getContext();
        this.mIccRecords = this.mPhone.mDefaultPhone.getIccRecords();
        this.mInterfaceImpl = (IOplusMmi) OplusTelephonyFactory.getInstance().getFeature(IOplusMmi.DEFAULT, imsPhone.getDefaultPhone());
    }

    @Override // com.android.internal.telephony.MmiCode
    public MmiCode.State getState() {
        return this.mState;
    }

    @Override // com.android.internal.telephony.MmiCode
    public CharSequence getMessage() {
        return this.mMessage;
    }

    @Override // com.android.internal.telephony.MmiCode
    public Phone getPhone() {
        return this.mPhone;
    }

    @Override // com.android.internal.telephony.MmiCode
    public void cancel() {
        MmiCode.State state = this.mState;
        if (state == MmiCode.State.COMPLETE || state == MmiCode.State.FAILED) {
            return;
        }
        this.mState = MmiCode.State.CANCELLED;
        if (this.mIsPendingUSSD) {
            this.mPhone.cancelUSSD(obtainMessage(5, this));
        } else {
            this.mPhone.onMMIDone(this);
        }
    }

    @Override // com.android.internal.telephony.MmiCode
    public boolean isCancelable() {
        return this.mIsPendingUSSD;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getDialingNumber() {
        return this.mDialingNumber;
    }

    boolean isShortCode() {
        String str;
        return this.mPoundString == null && (str = this.mDialingNumber) != null && str.length() <= 2;
    }

    @Override // com.android.internal.telephony.MmiCode
    public String getDialString() {
        return this.mPoundString;
    }

    private static boolean isShortCode(String str, ImsPhone imsPhone) {
        if (str == null || str.length() == 0 || isEmergencyNumber(imsPhone, str)) {
            return false;
        }
        return isShortCodeUSSD(str, imsPhone);
    }

    private static boolean isShortCodeUSSD(String str, ImsPhone imsPhone) {
        return (str == null || str.length() > 2 || (!imsPhone.isInCall() && str.length() == 2 && str.charAt(0) == '1')) ? false : true;
    }

    @Override // com.android.internal.telephony.MmiCode
    public boolean isPinPukCommand() {
        return isPinPukCommand(this.mSc);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    @VisibleForTesting
    public boolean isTemporaryModeCLIR() {
        String str = this.mSc;
        return str != null && str.equals("31") && this.mDialingNumber != null && (isActivate() || isDeactivate());
    }

    @VisibleForTesting
    public static boolean isEmergencyNumber(Phone phone, String str) {
        try {
            return ((TelephonyManager) phone.getContext().getSystemService(TelephonyManager.class)).isEmergencyNumber(str);
        } catch (RuntimeException unused) {
            return false;
        }
    }

    @VisibleForTesting
    public static boolean isCarrierSupportCallerIdVerticalServiceCodes(Phone phone) {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) phone.getContext().getSystemService(CarrierConfigManager.class);
        PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(phone.getSubId()) : null;
        if (configForSubId != null) {
            return configForSubId.getBoolean("carrier_supports_caller_id_vertical_service_codes_bool");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getCLIRMode() {
        String str = this.mSc;
        if (str == null || !str.equals("31")) {
            return 0;
        }
        if (isActivate()) {
            return 2;
        }
        return isDeactivate() ? 1 : 0;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    boolean isActivate() {
        String str = this.mAction;
        return str != null && str.equals("*");
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    boolean isDeactivate() {
        String str = this.mAction;
        return str != null && str.equals("#");
    }

    boolean isInterrogate() {
        String str = this.mAction;
        return str != null && str.equals("*#");
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    boolean isRegister() {
        String str = this.mAction;
        return str != null && str.equals("**");
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    boolean isErasure() {
        String str = this.mAction;
        return str != null && str.equals("##");
    }

    public boolean isPendingUSSD() {
        return this.mIsPendingUSSD;
    }

    @Override // com.android.internal.telephony.MmiCode
    public boolean isUssdRequest() {
        return this.mIsUssdRequest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isSupportedOverImsPhone() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (isShortCode()) {
            return true;
        }
        if (isServiceCodeCallForwarding(this.mSc) || isServiceCodeCallBarring(this.mSc) || (((str = this.mSc) != null && str.equals("43")) || (((str2 = this.mSc) != null && str2.equals("31")) || (((str3 = this.mSc) != null && str3.equals("30")) || (((str4 = this.mSc) != null && str4.equals(IOplusGsmMmiCode.SC_COLR)) || (((str5 = this.mSc) != null && str5.equals(IOplusGsmMmiCode.SC_COLP)) || (((str6 = this.mSc) != null && str6.equals("156")) || ((str7 = this.mSc) != null && str7.equals("157"))))))))) {
            try {
                int siToServiceClass = siToServiceClass(this.mSib);
                return siToServiceClass == 0 || siToServiceClass == 1 || siToServiceClass == 80;
            } catch (RuntimeException e) {
                Rlog.d("ImsPhoneMmiCode", "Invalid service class " + e);
            }
        } else if (!isPinPukCommand() && (((str8 = this.mSc) == null || (!str8.equals("03") && !this.mSc.equals("30") && !this.mSc.equals("31"))) && this.mPoundString != null)) {
            return true;
        }
        return false;
    }

    public int callBarAction(String str) {
        if (isActivate()) {
            return 1;
        }
        if (isDeactivate()) {
            return 0;
        }
        if (isRegister()) {
            if (isEmptyOrNull(str)) {
                throw new RuntimeException("invalid action");
            }
            return 3;
        }
        if (isErasure()) {
            return 4;
        }
        throw new RuntimeException("invalid action");
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x03fd, code lost:
    
        if ((r0 & 1) != 1) goto L202;
     */
    @Override // com.android.internal.telephony.MmiCode
    @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void processCode() throws com.android.internal.telephony.CallStateException {
        /*
            Method dump skipped, instructions count: 1421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.imsphone.ImsPhoneMmiCode.processCode():void");
    }

    private boolean isUssdOverImsAllowed() {
        if (this.mContext.getResources().getBoolean(R.bool.config_batterySaverStickyBehaviourDisabled)) {
            int intCarrierConfig = getIntCarrierConfig("carrier_ussd_method_int");
            if (intCarrierConfig == 0) {
                if (this.mPhone.getDefaultPhone().getServiceStateTracker().mSS.getState() == 0) {
                    return false;
                }
                Rlog.i("ImsPhoneMmiCode", "isUssdOverImsAllowed: CS is out of service");
                return true;
            }
            if (intCarrierConfig != 1) {
                if (intCarrierConfig != 2) {
                    if (intCarrierConfig != 3) {
                        Rlog.i("ImsPhoneMmiCode", "isUssdOverImsAllowed: Unsupported method");
                    }
                }
                return false;
            }
            return true;
        }
        Rlog.i("ImsPhoneMmiCode", "isUssdOverImsAllowed: USSD over IMS pipe is not supported.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onUssdFinished(String str, boolean z) {
        if (this.mState == MmiCode.State.PENDING) {
            if (TextUtils.isEmpty(str)) {
                this.mMessage = this.mContext.getText(R.string.permlab_uninstall_shortcut);
                Rlog.v("ImsPhoneMmiCode", "onUssdFinished: no message; using: " + ((Object) this.mMessage));
            } else {
                Rlog.v("ImsPhoneMmiCode", "onUssdFinished: message: " + str);
                this.mMessage = str;
            }
            this.mIsUssdRequest = z;
            if (!z) {
                this.mState = MmiCode.State.COMPLETE;
            }
            this.mPhone.onMMIDone(this);
        }
    }

    public void onUssdFinishedError() {
        if (this.mState == MmiCode.State.PENDING) {
            this.mState = MmiCode.State.FAILED;
            if (TextUtils.isEmpty(this.mMessage)) {
                this.mMessage = this.mContext.getText(R.string.permlab_useBiometric);
            }
            Rlog.d("ImsPhoneMmiCode", "onUssdFinishedError: mmi=" + this);
            this.mPhone.onMMIDone(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendUssd(String str) {
        this.mIsPendingUSSD = true;
        this.mPhone.sendUSSD(str, obtainMessage(2, this));
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != 10) {
            switch (i) {
                case 0:
                    onSetComplete(message, (AsyncResult) message.obj);
                    return;
                case 1:
                    onQueryCfComplete((AsyncResult) message.obj);
                    return;
                case 2:
                    AsyncResult asyncResult = (AsyncResult) message.obj;
                    if (asyncResult.exception != null) {
                        this.mState = MmiCode.State.FAILED;
                        this.mMessage = getErrorMessage(asyncResult);
                        this.mPhone.onUssdComplete(this, (CommandException) asyncResult.exception);
                        return;
                    }
                    return;
                case 3:
                    onQueryComplete((AsyncResult) message.obj);
                    return;
                case 4:
                    AsyncResult asyncResult2 = (AsyncResult) message.obj;
                    if (asyncResult2.exception == null && message.arg1 == 1) {
                        boolean z = message.arg2 == 1;
                        if (siToServiceClass(this.mSib) == 80) {
                            this.mPhone.setVideoCallForwardingPreference(z);
                            this.mPhone.notifyCallForwardingIndicator();
                        } else if (this.mIccRecords != null && !this.mInterfaceImpl.handleSetCFFDone(this.mPhone.mDefaultPhone, siToServiceClass(this.mSib), z, this.mDialingNumber)) {
                            this.mPhone.setVoiceCallForwardingFlag(this.mIccRecords, 1, z, this.mDialingNumber);
                        }
                    }
                    onSetComplete(message, asyncResult2);
                    return;
                case 5:
                    this.mPhone.onMMIDone(this);
                    return;
                case 6:
                    onQueryClirComplete((AsyncResult) message.obj);
                    return;
                case 7:
                    onSuppSvcQueryComplete((AsyncResult) message.obj);
                    return;
                default:
                    return;
            }
        }
        onIcbQueryComplete((AsyncResult) message.obj);
    }

    private void processIcbMmiCodeForUpdate() {
        String str = this.mSia;
        try {
            this.mPhone.mCT.getUtInterface().updateCallBarring(10, callBarAction(str), obtainMessage(0, this), str != null ? str.split("\\$") : null);
        } catch (ImsException unused) {
            Rlog.d("ImsPhoneMmiCode", "processIcbMmiCodeForUpdate:Could not get UT handle for updating ICB.");
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private CharSequence getErrorMessage(AsyncResult asyncResult) {
        CharSequence mmiErrorMessage = getMmiErrorMessage(asyncResult);
        return mmiErrorMessage != null ? mmiErrorMessage : this.mContext.getText(R.string.permlab_useBiometric);
    }

    @VisibleForTesting
    public CharSequence getMmiErrorMessage(AsyncResult asyncResult) {
        ImsException imsException = asyncResult.exception;
        if (imsException instanceof ImsException) {
            int code = imsException.getCode();
            if (code == 241) {
                return this.mContext.getText(R.string.permlab_useFingerprint);
            }
            switch (code) {
                case 822:
                    return this.mContext.getText(17041883);
                case 823:
                    return this.mContext.getText(17041886);
                case 824:
                    return this.mContext.getText(17041885);
                case 825:
                    return this.mContext.getText(17041884);
                default:
                    return null;
            }
        }
        if (imsException instanceof CommandException) {
            CommandException commandException = (CommandException) imsException;
            if (commandException.getCommandError() == CommandException.Error.FDN_CHECK_FAILURE) {
                return this.mContext.getText(R.string.permlab_useFingerprint);
            }
            if (commandException.getCommandError() == CommandException.Error.SS_MODIFIED_TO_DIAL) {
                return this.mContext.getText(17041883);
            }
            if (commandException.getCommandError() == CommandException.Error.SS_MODIFIED_TO_USSD) {
                return this.mContext.getText(17041886);
            }
            if (commandException.getCommandError() == CommandException.Error.SS_MODIFIED_TO_SS) {
                return this.mContext.getText(17041885);
            }
            if (commandException.getCommandError() == CommandException.Error.SS_MODIFIED_TO_DIAL_VIDEO) {
                return this.mContext.getText(17041884);
            }
            if (commandException.getCommandError() == CommandException.Error.INTERNAL_ERR) {
                return this.mContext.getText(R.string.permlab_useBiometric);
            }
            if (commandException.getCommandError() == CommandException.Error.REQUEST_NOT_SUPPORTED || commandException.getCommandError() == CommandException.Error.OPERATION_NOT_ALLOWED) {
                return this.mContext.getResources().getText(R.string.permlab_useDataInBackground);
            }
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private CharSequence getScString() {
        String str = this.mSc;
        if (str != null) {
            if (isServiceCodeCallBarring(str)) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_HRPD_PUK_ERROR);
            }
            if (isServiceCodeCallForwarding(this.mSc)) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_IN_PROGRESS);
            }
            if (this.mSc.equals("03")) {
                return this.mContext.getText(R.string.accessibility_shortcut_menu_item_status_off);
            }
            if (this.mSc.equals("43")) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK2_IN_PROGRESS);
            }
            if (this.mSc.equals("30")) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_PUK_ENTRY);
            }
            if (this.mSc.equals("31")) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_PUK_ERROR);
            }
            if (this.mSc.equals(IOplusGsmMmiCode.SC_COLP)) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK2_ENTRY);
            }
            if (this.mSc.equals(IOplusGsmMmiCode.SC_COLR)) {
                return this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK2_ERROR);
            }
            if (this.mSc.equals("156")) {
                return "Specific Incoming Call Barring";
            }
            if (this.mSc.equals("157")) {
                return "Anonymous Incoming Call Barring";
            }
            return PhoneConfigurationManager.SSSS;
        }
        return PhoneConfigurationManager.SSSS;
    }

    private void onSetComplete(Message message, AsyncResult asyncResult) {
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        Throwable th = asyncResult.exception;
        if (th != null) {
            this.mState = MmiCode.State.FAILED;
            if (th instanceof CommandException) {
                CommandException commandException = (CommandException) th;
                if (commandException.getCommandError() == CommandException.Error.PASSWORD_INCORRECT) {
                    sb.append(this.mContext.getText(R.string.resolver_cant_share_with_work_apps));
                } else {
                    CharSequence mmiErrorMessage = getMmiErrorMessage(asyncResult);
                    if (mmiErrorMessage != null) {
                        sb.append(mmiErrorMessage);
                    } else if (commandException.getMessage() != null) {
                        sb.append(commandException.getMessage());
                    } else {
                        sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                    }
                }
            } else if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            }
        } else {
            Object obj = asyncResult.result;
            if (obj != null && (obj instanceof Integer) && ((Integer) obj).intValue() == 255) {
                this.mState = MmiCode.State.FAILED;
                sb = null;
            } else if (isActivate()) {
                this.mState = MmiCode.State.COMPLETE;
                if (this.mIsCallFwdReg) {
                    sb.append(this.mContext.getText(17041779));
                } else {
                    sb.append(this.mContext.getText(17041775));
                }
                if (this.mSc.equals("31")) {
                    this.mPhone.saveClirSetting(1);
                }
            } else if (isDeactivate()) {
                this.mState = MmiCode.State.COMPLETE;
                sb.append(this.mContext.getText(17041774));
                if (this.mSc.equals("31")) {
                    this.mPhone.saveClirSetting(2);
                }
            } else if (isRegister()) {
                this.mState = MmiCode.State.COMPLETE;
                sb.append(this.mContext.getText(17041779));
            } else if (isErasure()) {
                this.mState = MmiCode.State.COMPLETE;
                sb.append(this.mContext.getText(17041777));
            } else {
                this.mState = MmiCode.State.FAILED;
                sb.append(this.mContext.getText(R.string.permlab_useBiometric));
            }
        }
        this.mInterfaceImpl.onSetCbComplete(message, this.mSc, this.mSia, this.mSib, this.mAction, this);
        this.mMessage = sb;
        Rlog.d("ImsPhoneMmiCode", "onSetComplete: mmi=" + this);
        this.mPhone.onMMIDone(this);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private CharSequence serviceClassToCFString(int i) {
        if (i == 1) {
            return this.mContext.getText(17041773);
        }
        if (i == 2) {
            return this.mContext.getText(17041766);
        }
        if (i == 4) {
            return this.mContext.getText(17041769);
        }
        if (i == 8) {
            return this.mContext.getText(17041772);
        }
        if (i == 16) {
            return this.mContext.getText(17041768);
        }
        if (i == 32) {
            return this.mContext.getText(17041767);
        }
        if (i == 64) {
            return this.mContext.getText(17041771);
        }
        if (i == 128) {
            return this.mContext.getText(17041770);
        }
        if (i == 256) {
            return this.mContext.getText(R.string.permlab_recordAudio);
        }
        if (i != 512) {
            return null;
        }
        return this.mContext.getText(R.string.permlab_recordAudio);
    }

    private CharSequence makeCFQueryResultMessage(CallForwardInfo callForwardInfo, int i) {
        CharSequence text;
        String[] strArr = {"{0}", "{1}", "{2}"};
        CharSequence[] charSequenceArr = new CharSequence[3];
        boolean z = callForwardInfo.reason == 2 && callForwardInfo.timeSeconds > 0;
        int i2 = callForwardInfo.status;
        if (i2 == 1) {
            if (z) {
                text = this.mContext.getText(R.string.config_customSessionPolicyProvider);
            } else {
                text = this.mContext.getText(R.string.config_customResolverActivity);
            }
        } else if (i2 == 0 && isEmptyOrNull(callForwardInfo.number)) {
            text = this.mContext.getText(R.string.config_customVpnAlwaysOnDisconnectedDialogComponent);
        } else if (z) {
            text = this.mContext.getText(R.string.config_dataUsageSummaryComponent);
        } else {
            text = this.mContext.getText(R.string.config_customVpnConfirmDialogComponent);
        }
        charSequenceArr[0] = serviceClassToCFString(callForwardInfo.serviceClass & i);
        charSequenceArr[1] = PhoneNumberUtils.stringFromStringAndTOA(callForwardInfo.number, callForwardInfo.toa);
        charSequenceArr[2] = Integer.toString(callForwardInfo.timeSeconds);
        if (callForwardInfo.reason == 0 && (i & callForwardInfo.serviceClass) == 1) {
            this.mPhone.setVoiceCallForwardingFlag(this.mIccRecords, 1, callForwardInfo.status == 1, callForwardInfo.number);
        }
        return TextUtils.replace(text, strArr, charSequenceArr);
    }

    private void onQueryCfComplete(AsyncResult asyncResult) {
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        Throwable th = asyncResult.exception;
        if (th != null) {
            this.mState = MmiCode.State.FAILED;
            if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            } else {
                sb.append(getErrorMessage(asyncResult));
            }
        } else {
            Object obj = asyncResult.result;
            if ((obj instanceof CallForwardInfo[]) && ((CallForwardInfo[]) obj)[0].status == 255) {
                this.mState = MmiCode.State.FAILED;
                sb = null;
            } else {
                CallForwardInfo[] callForwardInfoArr = (CallForwardInfo[]) obj;
                if (callForwardInfoArr == null || callForwardInfoArr.length == 0) {
                    sb.append(this.mContext.getText(17041774));
                    this.mPhone.setVoiceCallForwardingFlag(this.mIccRecords, 1, false, null);
                    ((IOplusPhone) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusPhone.DEFAULT)).setVideoCallForwardingFlag(false);
                } else {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    for (int i = 1; i <= 512; i <<= 1) {
                        for (CallForwardInfo callForwardInfo : callForwardInfoArr) {
                            if ((callForwardInfo.serviceClass & i) != 0) {
                                spannableStringBuilder.append(makeCFQueryResultMessage(callForwardInfo, i));
                                spannableStringBuilder.append((CharSequence) "\n");
                            }
                        }
                    }
                    sb.append((CharSequence) spannableStringBuilder);
                }
                this.mState = MmiCode.State.COMPLETE;
            }
        }
        this.mMessage = sb;
        Rlog.d("ImsPhoneMmiCode", "onQueryCfComplete: mmi=" + this);
        this.mPhone.onMMIDone(this);
    }

    private void onSuppSvcQueryComplete(AsyncResult asyncResult) {
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        this.mState = MmiCode.State.FAILED;
        Throwable th = asyncResult.exception;
        if (th != null) {
            if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            } else {
                sb.append(getErrorMessage(asyncResult));
            }
        } else if (asyncResult.result instanceof ImsSsInfo) {
            Rlog.d("ImsPhoneMmiCode", "onSuppSvcQueryComplete: Received CLIP/COLP/COLR Response.");
            ImsSsInfo imsSsInfo = (ImsSsInfo) asyncResult.result;
            if (imsSsInfo != null) {
                Rlog.d("ImsPhoneMmiCode", "onSuppSvcQueryComplete: ImsSsInfo mStatus = " + imsSsInfo.getStatus());
                if (imsSsInfo.getProvisionStatus() == 0) {
                    sb.append(this.mContext.getText(17041778));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (imsSsInfo.getStatus() == 0) {
                    sb.append(this.mContext.getText(17041774));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (imsSsInfo.getStatus() == 1) {
                    sb.append(this.mContext.getText(17041775));
                    this.mState = MmiCode.State.COMPLETE;
                } else {
                    sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                }
            } else {
                sb.append(this.mContext.getText(R.string.permlab_useBiometric));
            }
        } else {
            Rlog.d("ImsPhoneMmiCode", "onSuppSvcQueryComplete: Received Call Barring/CSFB CLIP Response.");
            int[] iArr = (int[]) asyncResult.result;
            if (iArr == null || iArr.length == 0) {
                sb.append(this.mContext.getText(R.string.permlab_useBiometric));
            } else if (iArr[0] != 0) {
                sb.append(this.mContext.getText(17041775));
                this.mState = MmiCode.State.COMPLETE;
            } else {
                sb.append(this.mContext.getText(17041774));
                this.mState = MmiCode.State.COMPLETE;
            }
        }
        this.mMessage = sb;
        Rlog.d("ImsPhoneMmiCode", "onSuppSvcQueryComplete mmi=" + this);
        this.mPhone.onMMIDone(this);
    }

    private void onIcbQueryComplete(AsyncResult asyncResult) {
        List asList;
        Rlog.d("ImsPhoneMmiCode", "onIcbQueryComplete mmi=" + this);
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        Throwable th = asyncResult.exception;
        if (th != null) {
            this.mState = MmiCode.State.FAILED;
            if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            } else {
                sb.append(getErrorMessage(asyncResult));
            }
        } else {
            try {
                asList = (List) asyncResult.result;
            } catch (ClassCastException unused) {
                asList = Arrays.asList((ImsSsInfo[]) asyncResult.result);
            }
            if (asList == null || asList.size() == 0) {
                sb.append(this.mContext.getText(17041774));
            } else {
                int size = asList.size();
                for (int i = 0; i < size; i++) {
                    ImsSsInfo imsSsInfo = (ImsSsInfo) asList.get(i);
                    if (imsSsInfo.getIncomingCommunicationBarringNumber() != null) {
                        sb.append("Num: " + imsSsInfo.getIncomingCommunicationBarringNumber() + " status: " + imsSsInfo.getStatus() + "\n");
                    } else if (imsSsInfo.getStatus() == 1) {
                        sb.append(this.mContext.getText(17041775));
                    } else {
                        sb.append(this.mContext.getText(17041774));
                    }
                }
            }
            this.mState = MmiCode.State.COMPLETE;
        }
        this.mMessage = sb;
        this.mPhone.onMMIDone(this);
    }

    private void onQueryClirComplete(AsyncResult asyncResult) {
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        MmiCode.State state = MmiCode.State.FAILED;
        this.mState = state;
        Throwable th = asyncResult.exception;
        if (th != null) {
            if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            } else {
                sb.append(getErrorMessage(asyncResult));
            }
        } else {
            int[] iArr = (int[]) asyncResult.result;
            Rlog.d("ImsPhoneMmiCode", "onQueryClirComplete: CLIR param n=" + iArr[0] + " m=" + iArr[1]);
            int i = iArr[1];
            if (i == 0) {
                sb.append(this.mContext.getText(17041778));
                this.mState = MmiCode.State.COMPLETE;
            } else if (i == 1) {
                sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_ERROR));
                this.mState = MmiCode.State.COMPLETE;
            } else if (i == 3) {
                int i2 = iArr[0];
                if (i2 == 0) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_ENTRY));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (i2 == 1) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_NETWORK1_ENTRY));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (i2 == 2) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_HRPD_SUCCESS));
                    this.mState = MmiCode.State.COMPLETE;
                } else {
                    sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                    this.mState = state;
                }
            } else if (i == 4) {
                int i3 = iArr[0];
                if (i3 == 0) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_HRPD_PUK_IN_PROGRESS));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (i3 == 1) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_HRPD_PUK_SUCCESS));
                    this.mState = MmiCode.State.COMPLETE;
                } else if (i3 == 2) {
                    sb.append(this.mContext.getText(R.string.PERSOSUBSTATE_RUIM_HRPD_PUK_IN_PROGRESS));
                    this.mState = MmiCode.State.COMPLETE;
                } else {
                    sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                    this.mState = state;
                }
            } else {
                sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                this.mState = state;
            }
        }
        this.mMessage = sb;
        Rlog.d("ImsPhoneMmiCode", "onQueryClirComplete mmi=" + this);
        this.mPhone.onMMIDone(this);
    }

    private void onQueryComplete(AsyncResult asyncResult) {
        StringBuilder sb = new StringBuilder(getScString());
        sb.append("\n");
        this.mState = MmiCode.State.FAILED;
        Throwable th = asyncResult.exception;
        if (th != null) {
            if (th instanceof ImsException) {
                sb.append(getImsErrorMessage(asyncResult));
            } else {
                sb.append(getErrorMessage(asyncResult));
            }
        } else {
            Object obj = asyncResult.result;
            if ((obj instanceof int[]) && ((int[]) obj)[0] == 255) {
                sb = null;
            } else {
                int[] iArr = (int[]) obj;
                if (iArr != null && iArr.length != 0) {
                    if (iArr[0] == 0) {
                        sb.append(this.mContext.getText(17041774));
                        this.mState = MmiCode.State.COMPLETE;
                    } else if (this.mSc.equals("43")) {
                        sb.append(createQueryCallWaitingResultMessage(iArr[1]));
                        this.mState = MmiCode.State.COMPLETE;
                    } else if (iArr[0] == 1) {
                        sb.append(this.mContext.getText(17041775));
                        this.mState = MmiCode.State.COMPLETE;
                    } else {
                        sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                    }
                } else {
                    sb.append(this.mContext.getText(R.string.permlab_useBiometric));
                }
            }
        }
        this.mMessage = sb;
        Rlog.d("ImsPhoneMmiCode", "onQueryComplete mmi=" + this);
        this.mPhone.onMMIDone(this);
    }

    private CharSequence createQueryCallWaitingResultMessage(int i) {
        StringBuilder sb = new StringBuilder(this.mContext.getText(17041776));
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = i2 & i;
            if (i3 != 0) {
                sb.append("\n");
                sb.append(serviceClassToCFString(i3));
            }
        }
        return sb;
    }

    private CharSequence getImsErrorMessage(AsyncResult asyncResult) {
        ImsException imsException = asyncResult.exception;
        CharSequence mmiErrorMessage = getMmiErrorMessage(asyncResult);
        if (mmiErrorMessage != null) {
            return mmiErrorMessage;
        }
        if (imsException.getMessage() != null) {
            return imsException.getMessage();
        }
        return getErrorMessage(asyncResult);
    }

    private int getIntCarrierConfig(String str) {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(this.mPhone.getSubId()) : null;
        if (configForSubId != null) {
            return configForSubId.getInt(str);
        }
        return CarrierConfigManager.getDefaultConfig().getInt(str);
    }

    @Override // com.android.internal.telephony.MmiCode
    public ResultReceiver getUssdCallbackReceiver() {
        return this.mCallbackReceiver;
    }

    public void processImsSsData(AsyncResult asyncResult) throws ImsException {
        try {
            parseSsData((ImsSsData) asyncResult.result);
        } catch (ClassCastException | NullPointerException unused) {
            throw new ImsException("Exception in parsing SS Data", 0);
        }
    }

    void parseSsData(ImsSsData imsSsData) {
        ImsException imsException = imsSsData.getResult() != 0 ? new ImsException((String) null, imsSsData.getResult()) : null;
        this.mSc = getScStringFromScType(imsSsData.getServiceType());
        this.mAction = getActionStringFromReqType(imsSsData.getRequestType());
        Rlog.d("ImsPhoneMmiCode", "parseSsData msc = " + this.mSc + ", action = " + this.mAction + ", ex = " + imsException);
        int requestType = imsSsData.getRequestType();
        boolean z = false;
        if (requestType != 0 && requestType != 1) {
            if (requestType == 2) {
                if (imsSsData.isTypeClir()) {
                    Rlog.d("ImsPhoneMmiCode", "CLIR INTERROGATION");
                    onQueryClirComplete(new AsyncResult((Object) null, imsSsData.getSuppServiceInfoCompat(), imsException));
                    return;
                }
                if (imsSsData.isTypeCF()) {
                    Rlog.d("ImsPhoneMmiCode", "CALL FORWARD INTERROGATION");
                    List callForwardInfo = imsSsData.getCallForwardInfo();
                    onQueryCfComplete(new AsyncResult((Object) null, this.mPhone.handleCfQueryResult(callForwardInfo != null ? (ImsCallForwardInfo[]) callForwardInfo.toArray(new ImsCallForwardInfo[callForwardInfo.size()]) : null), imsException));
                    return;
                } else {
                    if (imsSsData.isTypeBarring()) {
                        onSuppSvcQueryComplete(new AsyncResult((Object) null, imsSsData.getSuppServiceInfoCompat(), imsException));
                        return;
                    }
                    if (imsSsData.isTypeColr() || imsSsData.isTypeClip() || imsSsData.isTypeColp()) {
                        onSuppSvcQueryComplete(new AsyncResult((Object) null, imsSsData.getSuppServiceInfo().get(0), imsException));
                        return;
                    } else if (imsSsData.isTypeIcb()) {
                        onIcbQueryComplete(new AsyncResult((Object) null, imsSsData.getSuppServiceInfo(), imsException));
                        return;
                    } else {
                        onQueryComplete(new AsyncResult((Object) null, imsSsData.getSuppServiceInfoCompat(), imsException));
                        return;
                    }
                }
            }
            if (requestType != 3 && requestType != 4) {
                Rlog.e("ImsPhoneMmiCode", "Invaid requestType in SSData : " + imsSsData.getRequestType());
                return;
            }
        }
        if (imsSsData.getResult() == 0 && imsSsData.isTypeUnConditional()) {
            if ((imsSsData.getRequestType() == 0 || imsSsData.getRequestType() == 3) && isServiceClassVoiceVideoOrNone(imsSsData.getServiceClass())) {
                z = true;
            }
            Rlog.d("ImsPhoneMmiCode", "setCallForwardingFlag cffEnabled: " + z);
            if (this.mIccRecords != null) {
                Rlog.d("ImsPhoneMmiCode", "setVoiceCallForwardingFlag done from SS Info.");
                if (imsSsData.serviceClass == 80) {
                    Rlog.d("ImsPhoneMmiCode", "setVideoCallForwardingFlag done from SS Info.");
                    this.mPhone.setVideoCallForwardingPreference(z);
                    this.mPhone.notifyCallForwardingIndicator();
                } else {
                    Rlog.d("ImsPhoneMmiCode", "setVoiceCallForwardingFlag done from SS Info.");
                    this.mPhone.setVoiceCallForwardingFlag(1, z, null);
                }
            } else {
                Rlog.e("ImsPhoneMmiCode", "setCallForwardingFlag aborted. sim records is null.");
            }
        }
        onSetComplete(null, new AsyncResult((Object) null, imsSsData.getCallForwardInfo(), imsException));
    }

    private String getScStringFromScType(int i) {
        switch (i) {
            case 0:
                return "21";
            case 1:
                return "67";
            case 2:
                return "61";
            case 3:
                return "62";
            case 4:
                return "002";
            case 5:
                return "004";
            case 6:
            default:
                return null;
            case 7:
                return "30";
            case 8:
                return "31";
            case 9:
                return IOplusGsmMmiCode.SC_COLP;
            case 10:
                return IOplusGsmMmiCode.SC_COLR;
            case 11:
                return IOplusGsmMmiCode.SC_CNAP;
            case 12:
                return "43";
            case 13:
                return "33";
            case 14:
                return "331";
            case 15:
                return "332";
            case 16:
                return "35";
            case 17:
                return "351";
            case 18:
                return "330";
            case 19:
                return "333";
            case 20:
                return "353";
            case 21:
                return "156";
            case 22:
                return "157";
        }
    }

    private String getActionStringFromReqType(int i) {
        if (i == 0) {
            return "*";
        }
        if (i == 1) {
            return "#";
        }
        if (i == 2) {
            return "*#";
        }
        if (i == 3) {
            return "**";
        }
        if (i != 4) {
            return null;
        }
        return "##";
    }

    public boolean isSsInfo() {
        return this.mIsSsInfo;
    }

    public void setIsSsInfo(boolean z) {
        this.mIsSsInfo = z;
    }

    private boolean isFacToDial() {
        String str = this.mDialingNumber;
        if (str == null || !str.endsWith("*")) {
            Rlog.d("ImsPhoneMmiCode", "isFacToDial false due to mDialingNumber");
            return false;
        }
        PersistableBundle configForSubId = ((CarrierConfigManager) this.mPhone.getContext().getSystemService("carrier_config")).getConfigForSubId(this.mPhone.getSubId());
        if (configForSubId != null) {
            String[] stringArray = configForSubId.getStringArray("feature_access_codes_string_array");
            if (!ArrayUtils.isEmpty(stringArray)) {
                for (String str2 : stringArray) {
                    if (str2.equals(this.mSc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.os.Handler
    public String toString() {
        StringBuilder sb = new StringBuilder("ImsPhoneMmiCode {");
        sb.append("State=" + getState());
        if (this.mAction != null) {
            sb.append(" action=" + this.mAction);
        }
        if (this.mSc != null) {
            sb.append(" sc=" + this.mSc);
        }
        if (this.mSia != null) {
            sb.append(" sia=" + this.mSia);
        }
        if (this.mSib != null) {
            sb.append(" sib=" + this.mSib);
        }
        if (this.mSic != null) {
            sb.append(" sic=" + this.mSic);
        }
        if (this.mPoundString != null) {
            sb.append(" poundString=" + Rlog.pii("ImsPhoneMmiCode", this.mPoundString));
        }
        if (this.mDialingNumber != null) {
            sb.append(" dialingNumber=" + Rlog.pii("ImsPhoneMmiCode", this.mDialingNumber));
        }
        if (this.mPwd != null) {
            sb.append(" pwd=" + Rlog.pii("ImsPhoneMmiCode", this.mPwd));
        }
        if (this.mCallbackReceiver != null) {
            sb.append(" hasReceiver");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.android.internal.telephony.MmiCode
    public boolean isNetworkInitiatedUssd() {
        return this.mIsNetworkInitiatedUSSD;
    }
}
