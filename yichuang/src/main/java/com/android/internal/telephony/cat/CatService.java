package com.android.internal.telephony.cat;

import android.R;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.backup.BackupManager;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.ProxyController;
import com.android.internal.telephony.cat.AppInterface;
import com.android.internal.telephony.cat.Duration;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.flags.FeatureFlagsImpl;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.uicc.IccCardStatus;
import com.android.internal.telephony.uicc.IccFileHandler;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.IccRefreshResponse;
import com.android.internal.telephony.uicc.IccUtils;
import com.android.internal.telephony.uicc.UiccCard;
import com.android.internal.telephony.uicc.UiccCardApplication;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccProfile;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CatService extends Handler implements AppInterface {
    protected static final int MSG_ID_ALPHA_NOTIFY = 9;
    protected static final int MSG_ID_CALL_SETUP = 4;
    protected static final int MSG_ID_EVENT_NOTIFY = 3;
    protected static final int MSG_ID_ICC_CHANGED = 8;
    protected static final int MSG_ID_PROACTIVE_COMMAND = 2;
    protected static final int MSG_ID_SESSION_END = 1;
    private static IccRecords mIccRecords;
    private static UiccCardApplication mUiccApplication;
    private static HandlerThread sCatServiceThread;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private static CatService[] sInstance;
    private IccCardStatus.CardState mCardState;

    @UnsupportedAppUsage
    private CommandsInterface mCmdIf;

    @UnsupportedAppUsage
    private Context mContext;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private CatCmdMessage mCurrntCmd;
    private IOplusCatService mInterfaceImpl;
    protected boolean mIsProactiveCmdResponsed;

    @UnsupportedAppUsage
    private CatCmdMessage mMenuCmd;

    @UnsupportedAppUsage
    private RilMessageDecoder mMsgDecoder;
    private int mPhoneType;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private int mSlotId;

    @VisibleForTesting
    public final BroadcastReceiver mSmsBroadcastReceiver;

    @UnsupportedAppUsage
    private boolean mStkAppInstalled;

    @UnsupportedAppUsage
    private UiccController mUiccController;
    private CatServiceWrapper mWrapper;

    @UnsupportedAppUsage
    private static final Object sInstanceLock = new Object();

    @UnsupportedAppUsage
    private static final FeatureFlags sFlags = new FeatureFlagsImpl();

    private CatService(CommandsInterface commandsInterface, UiccCardApplication uiccCardApplication, IccRecords iccRecords, Context context, IccFileHandler iccFileHandler, UiccProfile uiccProfile, int i, Looper looper) {
        super(looper);
        this.mCurrntCmd = null;
        this.mMenuCmd = null;
        this.mMsgDecoder = null;
        this.mStkAppInstalled = false;
        this.mCardState = IccCardStatus.CardState.CARDSTATE_ABSENT;
        this.mPhoneType = 0;
        this.mIsProactiveCmdResponsed = false;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.cat.CatService.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ResultCode resultCode;
                int intValue;
                CommandDetails commandDetails = (CommandDetails) intent.getExtra("cmdDetails");
                if (intent.getAction().equals("com.android.internal.telephony.cat.SMS_SENT_ACTION")) {
                    int resultCode2 = getResultCode();
                    ResultCode resultCode3 = ResultCode.NETWORK_CRNTLY_UNABLE_TO_PROCESS;
                    CatLog.d(this, "STK SMS errorCode : " + resultCode2);
                    if (resultCode2 != -1) {
                        if (intent.hasExtra("ims") && intent.getBooleanExtra("ims", false)) {
                            ResultCode resultCode4 = ResultCode.SMS_RP_ERROR;
                            if (intent.hasExtra("errorCode")) {
                                int intValue2 = ((Integer) intent.getExtra("errorCode")).intValue();
                                if ((intValue2 & 128) == 0) {
                                    resultCode = resultCode4;
                                    intValue = intValue2;
                                    CatLog.d(this, "Error delivering STK SMS errorCode : " + intValue + " terminalResponseResultCode = " + resultCode);
                                    CatService.this.sendTerminalResponse(commandDetails, resultCode, true, intValue, null);
                                }
                            }
                            resultCode = resultCode4;
                            intValue = 0;
                            CatLog.d(this, "Error delivering STK SMS errorCode : " + intValue + " terminalResponseResultCode = " + resultCode);
                            CatService.this.sendTerminalResponse(commandDetails, resultCode, true, intValue, null);
                        } else if (intent.hasExtra("errorCode")) {
                            intValue = ((Integer) intent.getExtra("errorCode")).intValue() | 128;
                            resultCode = resultCode3;
                            CatLog.d(this, "Error delivering STK SMS errorCode : " + intValue + " terminalResponseResultCode = " + resultCode);
                            CatService.this.sendTerminalResponse(commandDetails, resultCode, true, intValue, null);
                        } else {
                            resultCode = resultCode3;
                            intValue = 0;
                            CatLog.d(this, "Error delivering STK SMS errorCode : " + intValue + " terminalResponseResultCode = " + resultCode);
                            CatService.this.sendTerminalResponse(commandDetails, resultCode, true, intValue, null);
                        }
                    } else {
                        CatLog.d(this, " STK SMS sent successfully ");
                    }
                }
                if (intent.getAction().equals("com.android.internal.telephony.cat.SMS_DELIVERY_ACTION")) {
                    int resultCode5 = getResultCode();
                    if (resultCode5 == -1) {
                        CatService.this.sendTerminalResponse(commandDetails, ResultCode.OK, false, 0, null);
                        CatLog.d(this, " STK SMS delivered successfully ");
                        return;
                    }
                    CatLog.d(this, "Error delivering STK SMS : " + resultCode5);
                    CatService.this.sendTerminalResponse(commandDetails, ResultCode.TERMINAL_CRNTLY_UNABLE_TO_PROCESS, false, 0, null);
                }
            }
        };
        this.mSmsBroadcastReceiver = broadcastReceiver;
        this.mWrapper = new CatServiceWrapper();
        if (commandsInterface == null || uiccCardApplication == null || iccRecords == null || context == null || iccFileHandler == null || uiccProfile == null) {
            throw new NullPointerException("Service: Input parameters must not be null");
        }
        this.mCmdIf = commandsInterface;
        this.mContext = context;
        this.mSlotId = i;
        RilMessageDecoder rilMessageDecoder = RilMessageDecoder.getInstance(this, iccFileHandler, context, i);
        this.mMsgDecoder = rilMessageDecoder;
        if (rilMessageDecoder == null) {
            CatLog.d(this, "Null RilMessageDecoder instance");
            return;
        }
        rilMessageDecoder.start();
        this.mCmdIf.setOnCatSessionEnd(this, 1, null);
        this.mCmdIf.setOnCatProactiveCmd(this, 2, null);
        this.mCmdIf.setOnCatEvent(this, 3, null);
        this.mCmdIf.setOnCatCallSetUp(this, 4, null);
        this.mCmdIf.registerForIccRefresh(this, 30, null);
        this.mCmdIf.setOnCatCcAlphaNotify(this, 9, null);
        mIccRecords = iccRecords;
        mUiccApplication = uiccCardApplication;
        iccRecords.registerForRecordsLoaded(this, 20, null);
        CatLog.d(this, "registerForRecordsLoaded slotid=" + this.mSlotId + " instance:" + this);
        UiccController uiccController = UiccController.getInstance();
        this.mUiccController = uiccController;
        uiccController.registerForIccChanged(this, 8, null);
        this.mStkAppInstalled = isStkAppInstalled();
        CatLog.d(this, "Running CAT service on Slotid: " + this.mSlotId + ". STK app installed:" + this.mStkAppInstalled);
        this.mContext.registerReceiver(broadcastReceiver, new IntentFilter("com.android.internal.telephony.cat.SMS_DELIVERY_ACTION"));
        this.mContext.registerReceiver(broadcastReceiver, new IntentFilter("com.android.internal.telephony.cat.SMS_SENT_ACTION"));
        this.mInterfaceImpl = (IOplusCatService) OplusTelephonyFactory.getInstance().getFeature(IOplusCatService.DEFAULT, this, Integer.valueOf(this.mSlotId), this.mContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.internal.telephony.cat.CatService getInstance(com.android.internal.telephony.CommandsInterface r14, android.content.Context r15, com.android.internal.telephony.uicc.UiccProfile r16, int r17) {
        /*
            r0 = r16
            r10 = r17
            android.os.HandlerThread r1 = com.android.internal.telephony.cat.CatService.sCatServiceThread
            if (r1 != 0) goto L14
            android.os.HandlerThread r1 = new android.os.HandlerThread
            java.lang.String r2 = "CatServiceThread"
            r1.<init>(r2)
            com.android.internal.telephony.cat.CatService.sCatServiceThread = r1
            r1.start()
        L14:
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L2c
            com.android.internal.telephony.uicc.UiccCardApplication r3 = r0.getApplicationIndex(r1)
            if (r3 == 0) goto L29
            com.android.internal.telephony.uicc.IccFileHandler r4 = r3.getIccFileHandler()
            com.android.internal.telephony.uicc.IccRecords r5 = r3.getIccRecords()
            r6 = r4
            r4 = r5
            goto L2f
        L29:
            r4 = r2
        L2a:
            r6 = r4
            goto L2f
        L2c:
            r3 = r2
            r4 = r3
            goto L2a
        L2f:
            java.lang.Object r11 = com.android.internal.telephony.cat.CatService.sInstanceLock
            monitor-enter(r11)
            com.android.internal.telephony.cat.CatService[] r5 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L4e
            android.telephony.TelephonyManager r5 = android.telephony.TelephonyManager.getDefault()     // Catch: java.lang.Throwable -> L4b
            int r5 = r5.getSupportedModemCount()     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService[] r7 = new com.android.internal.telephony.cat.CatService[r5]     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService.sInstance = r7     // Catch: java.lang.Throwable -> L4b
        L42:
            if (r1 >= r5) goto L4e
            com.android.internal.telephony.cat.CatService[] r7 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r7[r1] = r2     // Catch: java.lang.Throwable -> L4b
            int r1 = r1 + 1
            goto L42
        L4b:
            r0 = move-exception
            goto Lba
        L4e:
            com.android.internal.telephony.cat.CatService[] r12 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r1 = r12[r10]     // Catch: java.lang.Throwable -> L4b
            if (r1 != 0) goto L78
            if (r14 == 0) goto L76
            if (r3 == 0) goto L76
            if (r4 == 0) goto L76
            if (r15 == 0) goto L76
            if (r6 == 0) goto L76
            if (r0 != 0) goto L61
            goto L76
        L61:
            com.android.internal.telephony.cat.CatService r13 = new com.android.internal.telephony.cat.CatService     // Catch: java.lang.Throwable -> L4b
            android.os.HandlerThread r1 = com.android.internal.telephony.cat.CatService.sCatServiceThread     // Catch: java.lang.Throwable -> L4b
            android.os.Looper r9 = r1.getLooper()     // Catch: java.lang.Throwable -> L4b
            r1 = r13
            r2 = r14
            r5 = r15
            r7 = r16
            r8 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4b
            r12[r10] = r13     // Catch: java.lang.Throwable -> L4b
            goto Lb4
        L76:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4b
            return r2
        L78:
            if (r4 == 0) goto Lb4
            com.android.internal.telephony.uicc.IccRecords r0 = com.android.internal.telephony.cat.CatService.mIccRecords     // Catch: java.lang.Throwable -> L4b
            if (r0 == r4) goto Lb4
            if (r0 == 0) goto L83
            r0.unregisterForRecordsLoaded(r1)     // Catch: java.lang.Throwable -> L4b
        L83:
            com.android.internal.telephony.cat.CatService.mIccRecords = r4     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService.mUiccApplication = r3     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService[] r0 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r0 = r0[r10]     // Catch: java.lang.Throwable -> L4b
            r1 = 20
            r4.registerForRecordsLoaded(r0, r1, r2)     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService[] r0 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r0 = r0[r10]     // Catch: java.lang.Throwable -> L4b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r1.<init>()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "registerForRecordsLoaded slotid="
            r1.append(r2)     // Catch: java.lang.Throwable -> L4b
            r1.append(r10)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = " instance:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatService[] r2 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r2 = r2[r10]     // Catch: java.lang.Throwable -> L4b
            r1.append(r2)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4b
            com.android.internal.telephony.cat.CatLog.d(r0, r1)     // Catch: java.lang.Throwable -> L4b
        Lb4:
            com.android.internal.telephony.cat.CatService[] r0 = com.android.internal.telephony.cat.CatService.sInstance     // Catch: java.lang.Throwable -> L4b
            r0 = r0[r10]     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4b
            return r0
        Lba:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.cat.CatService.getInstance(com.android.internal.telephony.CommandsInterface, android.content.Context, com.android.internal.telephony.uicc.UiccProfile, int):com.android.internal.telephony.cat.CatService");
    }

    @Override // com.android.internal.telephony.cat.AppInterface
    @UnsupportedAppUsage
    public void dispose() {
        synchronized (sInstanceLock) {
            try {
                CatLog.d(this, "Disposing CatService object");
                if (!this.mIsProactiveCmdResponsed && this.mCurrntCmd != null) {
                    CatLog.d(this, "Send TR for the last pending commands.");
                    sendTerminalResponseByCurrentCmd(this.mCurrntCmd);
                }
                mIccRecords.unregisterForRecordsLoaded(this);
                if (sFlags.unregisterSmsBroadcastReceiverFromCatService()) {
                    try {
                        this.mContext.unregisterReceiver(this.mSmsBroadcastReceiver);
                    } catch (IllegalArgumentException e) {
                        CatLog.e(this, "mSmsBroadcastReceiver: was not registered" + e);
                    }
                } else {
                    this.mContext.unregisterReceiver(this.mSmsBroadcastReceiver);
                }
                broadcastCardStateAndIccRefreshResp(IccCardStatus.CardState.CARDSTATE_ABSENT, null);
                this.mCmdIf.unSetOnCatSessionEnd(this);
                this.mCmdIf.unSetOnCatProactiveCmd(this);
                this.mCmdIf.unSetOnCatEvent(this);
                this.mCmdIf.unSetOnCatCallSetUp(this);
                this.mCmdIf.unSetOnCatCcAlphaNotify(this);
                this.mCmdIf.unregisterForIccRefresh(this);
                UiccController uiccController = this.mUiccController;
                if (uiccController != null) {
                    uiccController.unregisterForIccChanged(this);
                    this.mUiccController = null;
                }
                RilMessageDecoder rilMessageDecoder = this.mMsgDecoder;
                if (rilMessageDecoder != null) {
                    rilMessageDecoder.dispose();
                    this.mMsgDecoder = null;
                }
                removeCallbacksAndMessages(null);
                CatService[] catServiceArr = sInstance;
                if (catServiceArr != null) {
                    int i = this.mSlotId;
                    if (i >= 0 && i < catServiceArr.length) {
                        catServiceArr[i] = null;
                    } else {
                        CatLog.d(this, "error: invaild slot id: " + this.mSlotId);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void finalize() {
        CatLog.d(this, "Service finalized");
    }

    private void handleRilMsg(RilMessage rilMessage) {
        CommandParams commandParams;
        CommandParams commandParams2;
        if (rilMessage == null) {
            return;
        }
        IOplusCatService iOplusCatService = this.mInterfaceImpl;
        if (iOplusCatService == null || !iOplusCatService.handleRilMsg(rilMessage)) {
            int i = rilMessage.mId;
            if (i == 1) {
                handleSessionEnd();
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    if (i == 5 && (commandParams2 = (CommandParams) rilMessage.mData) != null) {
                        handleCommand(commandParams2, false);
                        return;
                    }
                    return;
                }
                if (rilMessage.mResCode != ResultCode.OK || (commandParams = (CommandParams) rilMessage.mData) == null) {
                    return;
                }
                handleCommand(commandParams, false);
                return;
            }
            this.mIsProactiveCmdResponsed = false;
            try {
                CommandParams commandParams3 = (CommandParams) rilMessage.mData;
                if (commandParams3 != null) {
                    ResultCode resultCode = rilMessage.mResCode;
                    if (resultCode == ResultCode.OK || resultCode == ResultCode.PRFRMD_ICON_NOT_DISPLAYED) {
                        handleCommand(commandParams3, true);
                    } else {
                        sendTerminalResponse(commandParams3.mCmdDet, resultCode, false, 0, null);
                    }
                }
            } catch (ClassCastException unused) {
                CatLog.d(this, "Fail to parse proactive command");
                CatCmdMessage catCmdMessage = this.mCurrntCmd;
                if (catCmdMessage != null) {
                    sendTerminalResponse(catCmdMessage.mCmdDet, ResultCode.CMD_DATA_NOT_UNDERSTOOD, false, 0, null);
                }
            }
        }
    }

    private boolean isSupportedSetupEventCommand(CatCmdMessage catCmdMessage) {
        boolean z = true;
        for (int i : catCmdMessage.getSetEventList().eventList) {
            CatLog.d(this, "Event: " + i);
            if (i != 4 && i != 5 && i != 7) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCommand(CommandParams commandParams, boolean z) {
        ResultCode resultCode;
        boolean z2;
        CatLog.d(this, commandParams.getCommandType().name());
        if (z) {
            UiccController.addLocalLog("CatService[" + this.mSlotId + "]: ProactiveCommand  cmdParams=" + commandParams);
        }
        IOplusCatService iOplusCatService = this.mInterfaceImpl;
        if (iOplusCatService == null || !iOplusCatService.handleCommand(commandParams, z)) {
            CatCmdMessage catCmdMessage = new CatCmdMessage(commandParams);
            switch (AnonymousClass2.$SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[commandParams.getCommandType().ordinal()]) {
                case 1:
                    if (removeMenu(catCmdMessage.getMenu())) {
                        this.mMenuCmd = null;
                    } else {
                        this.mMenuCmd = catCmdMessage;
                    }
                    sendTerminalResponse(commandParams.mCmdDet, commandParams.mLoadIconFailed ? ResultCode.PRFRMD_ICON_NOT_DISPLAYED : ResultCode.OK, false, 0, null);
                    break;
                case 2:
                case 7:
                case 8:
                case 9:
                    break;
                case 3:
                    sendTerminalResponse(commandParams.mCmdDet, commandParams.mLoadIconFailed ? ResultCode.PRFRMD_ICON_NOT_DISPLAYED : ResultCode.OK, false, 0, null);
                    break;
                case 4:
                    if (isSupportedSetupEventCommand(catCmdMessage)) {
                        sendTerminalResponse(commandParams.mCmdDet, ResultCode.OK, false, 0, null);
                        break;
                    } else {
                        sendTerminalResponse(commandParams.mCmdDet, ResultCode.BEYOND_TERMINAL_CAPABILITY, false, 0, null);
                        break;
                    }
                case 5:
                    CommandDetails commandDetails = commandParams.mCmdDet;
                    int i = commandDetails.commandQualifier;
                    if (i == 3) {
                        sendTerminalResponse(commandParams.mCmdDet, ResultCode.OK, false, 0, new DTTZResponseData(null));
                        return;
                    } else if (i == 4) {
                        sendTerminalResponse(commandParams.mCmdDet, ResultCode.OK, false, 0, new LanguageResponseData(Locale.getDefault().getLanguage()));
                        return;
                    } else {
                        sendTerminalResponse(commandDetails, ResultCode.OK, false, 0, null);
                        return;
                    }
                case 6:
                    LaunchBrowserParams launchBrowserParams = (LaunchBrowserParams) commandParams;
                    String str = launchBrowserParams.mConfirmMsg.text;
                    if (str != null && str.equals("Default Message")) {
                        launchBrowserParams.mConfirmMsg.text = this.mContext.getText(R.string.permdesc_accessWifiState).toString();
                        break;
                    }
                    break;
                case 10:
                case 11:
                    DisplayTextParams displayTextParams = (DisplayTextParams) commandParams;
                    if ("Default Message".equals(displayTextParams.mTextMsg.text)) {
                        displayTextParams.mTextMsg.text = null;
                    }
                    this.mIsProactiveCmdResponsed = true;
                    break;
                case 12:
                    if (commandParams instanceof SendSMSParams) {
                        SendSMSParams sendSMSParams = (SendSMSParams) commandParams;
                        TextMessage textMessage = sendSMSParams.mTextSmsMsg;
                        String str2 = textMessage != null ? textMessage.text : null;
                        TextMessage textMessage2 = sendSMSParams.mDestAddress;
                        String str3 = textMessage2 != null ? textMessage2.text : null;
                        if (str2 != null && str3 != null) {
                            ProxyController proxyController = ProxyController.getInstance(this.mContext, sFlags);
                            SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = ((SubscriptionManager) this.mContext.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoForSimSlotIndex(this.mSlotId);
                            if (activeSubscriptionInfoForSimSlotIndex != null) {
                                sendStkSms(str2, str3, activeSubscriptionInfoForSimSlotIndex.getSubscriptionId(), commandParams, proxyController);
                            } else {
                                sendTerminalResponse(commandParams.mCmdDet, ResultCode.CMD_DATA_NOT_UNDERSTOOD, false, 0, null);
                                CatLog.d(this, "Subscription info is null");
                            }
                        } else {
                            sendTerminalResponse(commandParams.mCmdDet, ResultCode.CMD_DATA_NOT_UNDERSTOOD, false, 0, null);
                            CatLog.d(this, "Sms text or Destination Address is null");
                        }
                    } else {
                        DisplayTextParams displayTextParams2 = (DisplayTextParams) commandParams;
                        String str4 = displayTextParams2.mTextMsg.text;
                        if (str4 != null && str4.equals("Default Message")) {
                            displayTextParams2.mTextMsg.text = this.mContext.getText(17041758).toString();
                        }
                    }
                    this.mIsProactiveCmdResponsed = true;
                    break;
                case 13:
                case 14:
                case 15:
                    this.mIsProactiveCmdResponsed = true;
                    DisplayTextParams displayTextParams3 = (DisplayTextParams) commandParams;
                    String str5 = displayTextParams3.mTextMsg.text;
                    if (str5 != null && str5.equals("Default Message")) {
                        displayTextParams3.mTextMsg.text = this.mContext.getText(17041758).toString();
                        break;
                    }
                    break;
                case 16:
                    this.mIsProactiveCmdResponsed = true;
                    break;
                case 17:
                    CallSetupParams callSetupParams = (CallSetupParams) commandParams;
                    String str6 = callSetupParams.mConfirmMsg.text;
                    if (str6 != null && str6.equals("Default Message")) {
                        callSetupParams.mConfirmMsg.text = this.mContext.getText(R.string.accessibility_shortcut_single_service_warning_title).toString();
                        break;
                    }
                    break;
                case 18:
                    String str7 = ((LanguageParams) commandParams).mLanguage;
                    ResultCode resultCode2 = ResultCode.OK;
                    if (str7 != null && str7.length() > 0) {
                        try {
                            changeLanguage(str7);
                        } catch (RemoteException unused) {
                            resultCode = ResultCode.TERMINAL_CRNTLY_UNABLE_TO_PROCESS;
                        }
                    }
                    resultCode = resultCode2;
                    sendTerminalResponse(commandParams.mCmdDet, resultCode, false, 0, null);
                    return;
                case 19:
                case 20:
                case 21:
                case 22:
                    BIPClientParams bIPClientParams = (BIPClientParams) commandParams;
                    try {
                        z2 = this.mContext.getResources().getBoolean(17891895);
                    } catch (Resources.NotFoundException unused2) {
                        z2 = false;
                    }
                    if (bIPClientParams.mTextMsg.text == null && (bIPClientParams.mHasAlphaId || z2)) {
                        CatLog.d(this, "cmd " + commandParams.getCommandType() + " with null alpha id");
                        if (z) {
                            sendTerminalResponse(commandParams.mCmdDet, ResultCode.OK, false, 0, null);
                            return;
                        } else {
                            if (commandParams.getCommandType() == AppInterface.CommandType.OPEN_CHANNEL) {
                                this.mCmdIf.handleCallSetupRequestFromSim(true, null);
                                return;
                            }
                            return;
                        }
                    }
                    if (!this.mStkAppInstalled) {
                        CatLog.d(this, "No STK application found.");
                        if (z) {
                            sendTerminalResponse(commandParams.mCmdDet, ResultCode.BEYOND_TERMINAL_CAPABILITY, false, 0, null);
                            return;
                        }
                    }
                    if (z && (commandParams.getCommandType() == AppInterface.CommandType.CLOSE_CHANNEL || commandParams.getCommandType() == AppInterface.CommandType.RECEIVE_DATA || commandParams.getCommandType() == AppInterface.CommandType.SEND_DATA)) {
                        sendTerminalResponse(commandParams.mCmdDet, ResultCode.OK, false, 0, null);
                        break;
                    }
                    break;
                default:
                    CatLog.d(this, "Unsupported command");
                    return;
            }
            this.mCurrntCmd = catCmdMessage;
            broadcastCatCmdIntent(catCmdMessage);
        }
    }

    public void sendStkSms(String str, String str2, int i, CommandParams commandParams, ProxyController proxyController) {
        proxyController.getSmsController().sendTextForSubscriber(i, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), str2, null, str, PendingIntent.getBroadcast(this.mContext, 0, new Intent("com.android.internal.telephony.cat.SMS_SENT_ACTION").putExtra("cmdDetails", commandParams.mCmdDet).setPackage(this.mContext.getPackageName()), 33554432), PendingIntent.getBroadcast(this.mContext, 0, new Intent("com.android.internal.telephony.cat.SMS_DELIVERY_ACTION").putExtra("cmdDetails", commandParams.mCmdDet).setPackage(this.mContext.getPackageName()), 33554432), false, 0L, true, true);
    }

    private void broadcastCatCmdIntent(CatCmdMessage catCmdMessage) {
        Intent intent = new Intent(AppInterface.CAT_CMD_ACTION);
        intent.addFlags(268435456);
        intent.putExtra("STK CMD", catCmdMessage);
        intent.putExtra("SLOT_ID", this.mSlotId);
        intent.setComponent(AppInterface.getDefaultSTKApplication());
        CatLog.d(this, "Sending CmdMsg: " + catCmdMessage + " on slotid:" + this.mSlotId);
        this.mContext.sendBroadcast(intent, AppInterface.STK_PERMISSION);
    }

    private void handleSessionEnd() {
        CatLog.d(this, "SESSION END on " + this.mSlotId);
        this.mCurrntCmd = this.mMenuCmd;
        Intent intent = new Intent(AppInterface.CAT_SESSION_END_ACTION);
        intent.putExtra("SLOT_ID", this.mSlotId);
        intent.setComponent(AppInterface.getDefaultSTKApplication());
        intent.addFlags(268435456);
        this.mContext.sendBroadcast(intent, AppInterface.STK_PERMISSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void sendTerminalResponse(CommandDetails commandDetails, ResultCode resultCode, boolean z, int i, ResponseData responseData) {
        if (commandDetails == null) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CatCmdMessage catCmdMessage = this.mCurrntCmd;
        Input geInput = catCmdMessage != null ? catCmdMessage.geInput() : null;
        int value = ComprehensionTlvTag.COMMAND_DETAILS.value();
        if (commandDetails.compRequired) {
            value |= 128;
        }
        byteArrayOutputStream.write(value);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(commandDetails.commandNumber);
        byteArrayOutputStream.write(commandDetails.typeOfCommand);
        byteArrayOutputStream.write(commandDetails.commandQualifier);
        byteArrayOutputStream.write(ComprehensionTlvTag.DEVICE_IDENTITIES.value());
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.write(130);
        byteArrayOutputStream.write(129);
        int value2 = ComprehensionTlvTag.RESULT.value();
        if (commandDetails.compRequired) {
            value2 |= 128;
        }
        byteArrayOutputStream.write(value2);
        byteArrayOutputStream.write(z ? 2 : 1);
        byteArrayOutputStream.write(resultCode.value());
        if (z) {
            byteArrayOutputStream.write(i);
        }
        if (responseData != null) {
            responseData.format(byteArrayOutputStream);
        } else {
            encodeOptionalTags(commandDetails, resultCode, geInput, byteArrayOutputStream);
        }
        this.mCmdIf.sendTerminalResponse(IccUtils.bytesToHexString(byteArrayOutputStream.toByteArray()), null);
        this.mIsProactiveCmdResponsed = true;
    }

    private void encodeOptionalTags(CommandDetails commandDetails, ResultCode resultCode, Input input, ByteArrayOutputStream byteArrayOutputStream) {
        AppInterface.CommandType fromInt = AppInterface.CommandType.fromInt(commandDetails.typeOfCommand);
        if (fromInt != null) {
            int i = AnonymousClass2.$SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[fromInt.ordinal()];
            if (i == 5) {
                if (commandDetails.commandQualifier == 4 && resultCode.value() == ResultCode.OK.value()) {
                    getPliResponse(byteArrayOutputStream);
                    return;
                }
                return;
            }
            if (i == 8 || i == 9) {
                if (resultCode.value() != ResultCode.NO_RESPONSE_FROM_USER.value() || input == null || input.duration == null) {
                    return;
                }
                getInKeyResponse(byteArrayOutputStream, input);
                return;
            }
            CatLog.d(this, "encodeOptionalTags() Unsupported Cmd details=" + commandDetails);
            return;
        }
        CatLog.d(this, "encodeOptionalTags() bad Cmd details=" + commandDetails);
    }

    private void getInKeyResponse(ByteArrayOutputStream byteArrayOutputStream, Input input) {
        byteArrayOutputStream.write(ComprehensionTlvTag.DURATION.value());
        byteArrayOutputStream.write(2);
        Duration.TimeUnit timeUnit = input.duration.timeUnit;
        byteArrayOutputStream.write(Duration.TimeUnit.SECOND.value());
        byteArrayOutputStream.write(input.duration.timeInterval);
    }

    private void getPliResponse(ByteArrayOutputStream byteArrayOutputStream) {
        String language = Locale.getDefault().getLanguage();
        if (language != null) {
            byteArrayOutputStream.write(ComprehensionTlvTag.LANGUAGE.value());
            ResponseData.writeLength(byteArrayOutputStream, language.length());
            byteArrayOutputStream.write(language.getBytes(), 0, language.length());
        }
    }

    private void sendMenuSelection(int i, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(211);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(ComprehensionTlvTag.DEVICE_IDENTITIES.value() | 128);
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(129);
        byteArrayOutputStream.write(ComprehensionTlvTag.ITEM_ID.value() | 128);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(i);
        if (z) {
            byteArrayOutputStream.write(ComprehensionTlvTag.HELP_REQUEST.value());
            byteArrayOutputStream.write(0);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray[1] = (byte) (byteArray.length - 2);
        this.mCmdIf.sendEnvelope(IccUtils.bytesToHexString(byteArray), null);
    }

    private void eventDownload(int i, int i2, int i3, byte[] bArr, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(BerTlv.BER_EVENT_DOWNLOAD_TAG);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(ComprehensionTlvTag.EVENT_LIST.value() | 128);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(i);
        byteArrayOutputStream.write(ComprehensionTlvTag.DEVICE_IDENTITIES.value() | 128);
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.write(i2);
        byteArrayOutputStream.write(i3);
        if (i == 5) {
            CatLog.d(sInstance, " Sending Idle Screen Available event download to ICC");
        } else if (i == 7) {
            CatLog.d(sInstance, " Sending Language Selection event download to ICC");
            byteArrayOutputStream.write(ComprehensionTlvTag.LANGUAGE.value() | 128);
            byteArrayOutputStream.write(2);
        }
        if (bArr != null) {
            for (byte b : bArr) {
                byteArrayOutputStream.write(b);
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray[1] = (byte) (byteArray.length - 2);
        String bytesToHexString = IccUtils.bytesToHexString(byteArray);
        CatLog.d(this, "ENVELOPE COMMAND: " + bytesToHexString);
        this.mCmdIf.sendEnvelope(bytesToHexString, null);
    }

    public static AppInterface getInstance() {
        return getInstance(null, null, null, SubscriptionManagerService.getInstance() != null ? SubscriptionManagerService.getInstance().getSlotIndex(SubscriptionManagerService.getInstance().getDefaultSubId()) : 0);
    }

    public static AppInterface getInstance(int i) {
        return getInstance(null, null, null, i);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        AsyncResult asyncResult;
        Object obj2;
        Object obj3;
        CatLog.d(this, "handleMessage[" + message.what + "]");
        int i = message.what;
        if (i != 20) {
            if (i != 30) {
                String str = null;
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                        CatLog.d(this, "ril message arrived,slotid:" + this.mSlotId);
                        Object obj4 = message.obj;
                        if (obj4 != null && (asyncResult = (AsyncResult) obj4) != null && (obj2 = asyncResult.result) != null) {
                            try {
                                str = (String) obj2;
                            } catch (ClassCastException unused) {
                                return;
                            }
                        }
                        RilMessageDecoder rilMessageDecoder = this.mMsgDecoder;
                        if (rilMessageDecoder != null) {
                            rilMessageDecoder.sendStartDecodingMessageParams(new RilMessage(message.what, str));
                            return;
                        }
                        CatLog.e(this, "Error in handleMessage (" + message.what + ") mMsgDecoder is NULL");
                        return;
                    case 4:
                        this.mMsgDecoder.sendStartDecodingMessageParams(new RilMessage(i, null));
                        return;
                    case 6:
                        handleCmdResponse((CatResponseMessage) message.obj);
                        return;
                    default:
                        switch (i) {
                            case 8:
                                CatLog.d(this, "MSG_ID_ICC_CHANGED");
                                updateIccAvailability();
                                return;
                            case 9:
                                CatLog.d(this, "Received CAT CC Alpha message from card");
                                Object obj5 = message.obj;
                                if (obj5 != null) {
                                    AsyncResult asyncResult2 = (AsyncResult) obj5;
                                    if (asyncResult2 != null && (obj3 = asyncResult2.result) != null) {
                                        broadcastAlphaMessage((String) obj3);
                                        return;
                                    } else {
                                        CatLog.d(this, "CAT Alpha message: ar.result is null");
                                        return;
                                    }
                                }
                                CatLog.d(this, "CAT Alpha message: msg.obj is null");
                                return;
                            case 10:
                                handleRilMsg((RilMessage) message.obj);
                                return;
                            default:
                                throw new AssertionError("Unrecognized CAT command: " + message.what);
                        }
                }
            }
            Object obj6 = message.obj;
            if (obj6 != null) {
                AsyncResult asyncResult3 = (AsyncResult) obj6;
                if (asyncResult3 != null && (obj = asyncResult3.result) != null) {
                    broadcastCardStateAndIccRefreshResp(IccCardStatus.CardState.CARDSTATE_PRESENT, (IccRefreshResponse) obj);
                    return;
                }
                CatLog.d(this, "Icc REFRESH with exception: " + asyncResult3.exception);
                return;
            }
            CatLog.d(this, "IccRefresh Message is null");
        }
    }

    private void broadcastCardStateAndIccRefreshResp(IccCardStatus.CardState cardState, IccRefreshResponse iccRefreshResponse) {
        Intent intent = new Intent(AppInterface.CAT_ICC_STATUS_CHANGE);
        intent.addFlags(268435456);
        boolean z = cardState == IccCardStatus.CardState.CARDSTATE_PRESENT;
        if (iccRefreshResponse != null) {
            intent.putExtra(AppInterface.REFRESH_RESULT, iccRefreshResponse.refreshResult);
            intent.putExtra(AppInterface.AID, iccRefreshResponse.aid);
            CatLog.d(this, "Sending IccResult with Result: " + iccRefreshResponse.refreshResult + " aid: " + iccRefreshResponse.aid);
        }
        intent.putExtra(AppInterface.CARD_STATUS, z);
        intent.setComponent(AppInterface.getDefaultSTKApplication());
        intent.putExtra("SLOT_ID", this.mSlotId);
        CatLog.d(this, "Sending Card Status: " + cardState + " cardPresent: " + z + "SLOT_ID: " + this.mSlotId);
        this.mContext.sendBroadcast(intent, AppInterface.STK_PERMISSION);
    }

    private void broadcastAlphaMessage(String str) {
        CatLog.d(this, "Broadcasting CAT Alpha message from card: " + str);
        Intent intent = new Intent(AppInterface.CAT_ALPHA_NOTIFY_ACTION);
        intent.addFlags(268435456);
        intent.putExtra(AppInterface.ALPHA_STRING, str);
        intent.putExtra("SLOT_ID", this.mSlotId);
        intent.setComponent(AppInterface.getDefaultSTKApplication());
        this.mContext.sendBroadcast(intent, AppInterface.STK_PERMISSION);
    }

    @Override // com.android.internal.telephony.cat.AppInterface
    public synchronized void onCmdResponse(CatResponseMessage catResponseMessage) {
        if (catResponseMessage == null) {
            return;
        }
        obtainMessage(6, catResponseMessage).sendToTarget();
    }

    private boolean validateResponse(CatResponseMessage catResponseMessage) {
        if (catResponseMessage.mCmdDet.typeOfCommand == AppInterface.CommandType.SET_UP_EVENT_LIST.value() || catResponseMessage.mCmdDet.typeOfCommand == AppInterface.CommandType.SET_UP_MENU.value()) {
            CatLog.d(this, "CmdType: " + catResponseMessage.mCmdDet.typeOfCommand);
            return true;
        }
        CatCmdMessage catCmdMessage = this.mCurrntCmd;
        if (catCmdMessage == null) {
            return false;
        }
        boolean compareTo = catResponseMessage.mCmdDet.compareTo(catCmdMessage.mCmdDet);
        CatLog.d(this, "isResponse for last valid cmd: " + compareTo);
        return compareTo;
    }

    private boolean removeMenu(Menu menu) {
        try {
            if (menu.items.size() == 1) {
                if (menu.items.get(0) == null) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException unused) {
            CatLog.d(this, "Unable to get Menu's items size");
            return true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleCmdResponse(com.android.internal.telephony.cat.CatResponseMessage r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.cat.CatService.handleCmdResponse(com.android.internal.telephony.cat.CatResponseMessage):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.cat.CatService$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType;
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$cat$ResultCode;

        static {
            int[] iArr = new int[ResultCode.values().length];
            $SwitchMap$com$android$internal$telephony$cat$ResultCode = iArr;
            try {
                iArr[ResultCode.HELP_INFO_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_WITH_PARTIAL_COMPREHENSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_WITH_MISSING_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_WITH_ADDITIONAL_EFS_READ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_ICON_NOT_DISPLAYED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_MODIFIED_BY_NAA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_LIMITED_SERVICE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_WITH_MODIFICATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_NAA_NOT_ACTIVE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.PRFRMD_TONE_NOT_PLAYED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.LAUNCH_BROWSER_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.TERMINAL_CRNTLY_UNABLE_TO_PROCESS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.BACKWARD_MOVE_BY_USER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.USER_NOT_ACCEPT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.NO_RESPONSE_FROM_USER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$ResultCode[ResultCode.UICC_SESSION_TERM_BY_USER.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            int[] iArr2 = new int[AppInterface.CommandType.values().length];
            $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType = iArr2;
            try {
                iArr2[AppInterface.CommandType.SET_UP_MENU.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.DISPLAY_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_IDLE_MODE_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_EVENT_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.PROVIDE_LOCAL_INFORMATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.LAUNCH_BROWSER.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SELECT_ITEM.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.GET_INPUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.GET_INKEY.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.REFRESH.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.RUN_AT.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_SMS.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_DTMF.ordinal()] = 13;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_SS.ordinal()] = 14;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_USSD.ordinal()] = 15;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.PLAY_TONE.ordinal()] = 16;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_CALL.ordinal()] = 17;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.LANGUAGE_NOTIFICATION.ordinal()] = 18;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.OPEN_CHANNEL.ordinal()] = 19;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.CLOSE_CHANNEL.ordinal()] = 20;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.RECEIVE_DATA.ordinal()] = 21;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_DATA.ordinal()] = 22;
            } catch (NoSuchFieldError unused39) {
            }
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isStkAppInstalled() {
        List<ResolveInfo> queryBroadcastReceivers = this.mContext.getPackageManager().queryBroadcastReceivers(new Intent(AppInterface.CAT_CMD_ACTION), 128);
        return (queryBroadcastReceivers == null ? 0 : queryBroadcastReceivers.size()) > 0;
    }

    public void update(CommandsInterface commandsInterface, Context context, UiccProfile uiccProfile) {
        UiccCardApplication uiccCardApplication;
        IccRecords iccRecords;
        if (uiccProfile != null) {
            IOplusCatService iOplusCatService = this.mInterfaceImpl;
            if (iOplusCatService != null) {
                iOplusCatService.updatePhoneType();
                if (this.mInterfaceImpl.getPhoneType() == 2) {
                    uiccCardApplication = uiccProfile.getApplication(2);
                } else {
                    uiccCardApplication = uiccProfile.getApplicationIndex(0);
                }
            } else {
                uiccCardApplication = uiccProfile.getApplicationIndex(0);
            }
            iccRecords = uiccCardApplication != null ? uiccCardApplication.getIccRecords() : null;
        } else {
            uiccCardApplication = null;
            iccRecords = null;
        }
        synchronized (sInstanceLock) {
            if (iccRecords != null) {
                try {
                    IccRecords iccRecords2 = mIccRecords;
                    if (iccRecords2 != iccRecords) {
                        if (iccRecords2 != null) {
                            iccRecords2.unregisterForRecordsLoaded(this);
                        }
                        CatLog.d(this, "Reinitialize the Service with SIMRecords and UiccCardApplication");
                        mIccRecords = iccRecords;
                        mUiccApplication = uiccCardApplication;
                        iccRecords.registerForRecordsLoaded(this, 20, null);
                        CatLog.d(this, "registerForRecordsLoaded slotid=" + this.mSlotId + " instance:" + this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void updateIccAvailability() {
        UiccController uiccController = this.mUiccController;
        if (uiccController == null) {
            return;
        }
        IccCardStatus.CardState cardState = IccCardStatus.CardState.CARDSTATE_ABSENT;
        UiccCard uiccCard = uiccController.getUiccCard(this.mSlotId);
        if (uiccCard != null) {
            cardState = uiccCard.getCardState();
        }
        IccCardStatus.CardState cardState2 = this.mCardState;
        this.mCardState = cardState;
        CatLog.d(this, "New Card State = " + cardState + " Old Card State = " + cardState2);
        IccCardStatus.CardState cardState3 = IccCardStatus.CardState.CARDSTATE_PRESENT;
        if (cardState2 == cardState3 && cardState != cardState3) {
            broadcastCardStateAndIccRefreshResp(cardState, null);
            return;
        }
        if (cardState2 == cardState3 || cardState != cardState3) {
            return;
        }
        if (this.mCmdIf.getRadioState() == 2) {
            CatLog.d(this, "updateIccAvailability(): Radio unavailable");
            this.mCardState = cardState2;
        } else {
            CatLog.d(this, "SIM present. Reporting STK service running now...");
            this.mCmdIf.reportStkServiceIsRunning(null);
        }
    }

    private void changeLanguage(String str) throws RemoteException {
        LocaleList localeList = LocaleList.getDefault();
        Locale[] localeArr = new Locale[localeList.size() + 1];
        Locale locale = new Locale(str);
        int i = 0;
        localeArr[0] = locale;
        while (i < localeList.size()) {
            int i2 = i + 1;
            localeArr[i2] = localeList.get(i);
            i = i2;
        }
        ((ActivityManager) this.mContext.getSystemService(ActivityManager.class)).setDeviceLocales(new LocaleList(localeArr));
        BackupManager.dataChanged("com.android.providers.settings");
    }

    private void sendTerminalResponseByCurrentCmd(CatCmdMessage catCmdMessage) {
        if (catCmdMessage == null) {
            CatLog.e(this, "catCmd is null.");
            return;
        }
        AppInterface.CommandType fromInt = AppInterface.CommandType.fromInt(catCmdMessage.mCmdDet.typeOfCommand);
        CatLog.d(this, "Send TR for cmd: " + fromInt);
        int i = AnonymousClass2.$SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[fromInt.ordinal()];
        if (i == 1 || i == 3) {
            sendTerminalResponse(catCmdMessage.mCmdDet, ResultCode.OK, false, 0, null);
        } else if (i == 17) {
            this.mCmdIf.handleCallSetupRequestFromSim(false, null);
        } else {
            sendTerminalResponse(catCmdMessage.mCmdDet, ResultCode.UICC_SESSION_TERM_BY_USER, false, 0, null);
        }
    }

    public ICatServiceWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class CatServiceWrapper implements ICatServiceWrapper {
        private CatServiceWrapper() {
        }

        @Override // com.android.internal.telephony.cat.ICatServiceWrapper
        public void sendTerminalResponse(CommandDetails commandDetails, ResultCode resultCode, boolean z, int i, ResponseData responseData) {
            CatService.this.sendTerminalResponse(commandDetails, resultCode, z, i, responseData);
        }

        @Override // com.android.internal.telephony.cat.ICatServiceWrapper
        public void updateCardState(IccCardStatus.CardState cardState) {
            CatService.this.mCardState = cardState;
        }

        @Override // com.android.internal.telephony.cat.ICatServiceWrapper
        public void handleCommand(CommandParams commandParams, boolean z) {
            CatService.this.handleCommand(commandParams, z);
        }

        @Override // com.android.internal.telephony.cat.ICatServiceWrapper
        public void clearCurrentCmd() {
            CatService.this.mCurrntCmd = null;
        }
    }
}
