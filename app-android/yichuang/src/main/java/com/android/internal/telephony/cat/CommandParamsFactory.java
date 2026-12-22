package com.android.internal.telephony.cat;

import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.telephony.AnomalyReporter;
import android.telephony.SmsMessage;
import android.text.TextUtils;
import com.android.internal.telephony.GsmAlphabet;
import com.android.internal.telephony.cat.AppInterface;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.uicc.IccFileHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CommandParamsFactory extends Handler {
    public static final String NPE_WHEN_CALLED_SEND_CMD_PARAMS_ERROR_MSG = "mCaller[RilMessageDecoder] is Null when called SendCmdParams";
    public static final UUID NPE_WHEN_CALLED_SEND_CMD_PARAMS_UUID = UUID.fromString("c2b85688-516e-11ee-be56-0242ac120002");
    private static CommandParamsFactory sInstance;
    private RilMessageDecoder mCaller;
    private Context mContext;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private IconLoader mIconLoader;
    private boolean mNoAlphaUsrCnf;
    private String mRequestedLanguage;
    private String mSavedLanguage;
    private boolean mStkSmsSendViaTelephony;
    private CommandParams mCmdParams = null;
    private int mIconLoadState = 0;
    private boolean mloadIcon = false;

    public static synchronized CommandParamsFactory getInstance(RilMessageDecoder rilMessageDecoder, IccFileHandler iccFileHandler, Context context) {
        synchronized (CommandParamsFactory.class) {
            CommandParamsFactory commandParamsFactory = sInstance;
            if (commandParamsFactory != null) {
                return commandParamsFactory;
            }
            if (iccFileHandler == null) {
                return null;
            }
            return new CommandParamsFactory(rilMessageDecoder, iccFileHandler, context);
        }
    }

    private CommandParamsFactory(RilMessageDecoder rilMessageDecoder, IccFileHandler iccFileHandler, Context context) {
        this.mNoAlphaUsrCnf = false;
        this.mStkSmsSendViaTelephony = false;
        this.mCaller = rilMessageDecoder;
        this.mContext = context;
        this.mIconLoader = IconLoader.getInstance(this, iccFileHandler);
        try {
            this.mNoAlphaUsrCnf = context.getResources().getBoolean(17891895);
        } catch (Resources.NotFoundException unused) {
            this.mNoAlphaUsrCnf = false;
        }
        try {
            this.mStkSmsSendViaTelephony = context.getResources().getBoolean(17891896);
        } catch (Resources.NotFoundException unused2) {
            this.mStkSmsSendViaTelephony = false;
        }
    }

    private CommandDetails processCommandDetails(List<ComprehensionTlv> list) {
        ComprehensionTlv searchForTag;
        if (list != null && (searchForTag = searchForTag(ComprehensionTlvTag.COMMAND_DETAILS, list)) != null) {
            try {
                return ValueParser.retrieveCommandDetails(searchForTag);
            } catch (ResultException e) {
                CatLog.d(this, "processCommandDetails: Failed to procees command details e=" + e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void make(BerTlv berTlv) {
        boolean processSelectItem;
        if (berTlv == null) {
            return;
        }
        this.mCmdParams = null;
        this.mIconLoadState = 0;
        if (berTlv.getTag() != 208) {
            sendCmdParams(ResultCode.CMD_TYPE_NOT_UNDERSTOOD);
            return;
        }
        List<ComprehensionTlv> comprehensionTlvs = berTlv.getComprehensionTlvs();
        CommandDetails processCommandDetails = processCommandDetails(comprehensionTlvs);
        if (processCommandDetails == null) {
            sendCmdParams(ResultCode.CMD_TYPE_NOT_UNDERSTOOD);
            return;
        }
        AppInterface.CommandType fromInt = AppInterface.CommandType.fromInt(processCommandDetails.typeOfCommand);
        if (fromInt == null) {
            this.mCmdParams = new CommandParams(processCommandDetails);
            sendCmdParams(ResultCode.BEYOND_TERMINAL_CAPABILITY);
            return;
        }
        if (!berTlv.isLengthValid()) {
            this.mCmdParams = new CommandParams(processCommandDetails);
            sendCmdParams(ResultCode.CMD_DATA_NOT_UNDERSTOOD);
            return;
        }
        try {
            switch (AnonymousClass1.$SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[fromInt.ordinal()]) {
                case 1:
                    processSelectItem = processSelectItem(processCommandDetails, comprehensionTlvs);
                    break;
                case 2:
                    processSelectItem = processSelectItem(processCommandDetails, comprehensionTlvs);
                    break;
                case 3:
                    processSelectItem = processDisplayText(processCommandDetails, comprehensionTlvs);
                    break;
                case 4:
                    processSelectItem = processSetUpIdleModeText(processCommandDetails, comprehensionTlvs);
                    break;
                case 5:
                    processSelectItem = processGetInkey(processCommandDetails, comprehensionTlvs);
                    break;
                case 6:
                    processSelectItem = processGetInput(processCommandDetails, comprehensionTlvs);
                    break;
                case 7:
                    if (this.mStkSmsSendViaTelephony) {
                        processSelectItem = processSMSEventNotify(processCommandDetails, comprehensionTlvs);
                        break;
                    } else {
                        processSelectItem = processEventNotify(processCommandDetails, comprehensionTlvs);
                        break;
                    }
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    processSelectItem = processEventNotify(processCommandDetails, comprehensionTlvs);
                    break;
                case 13:
                case 14:
                    processSelectItem = processSetupCall(processCommandDetails, comprehensionTlvs);
                    break;
                case 15:
                    processSelectItem = processLaunchBrowser(processCommandDetails, comprehensionTlvs);
                    break;
                case 16:
                    processSelectItem = processPlayTone(processCommandDetails, comprehensionTlvs);
                    break;
                case 17:
                    processSelectItem = processSetUpEventList(processCommandDetails, comprehensionTlvs);
                    break;
                case 18:
                    processSelectItem = processProvideLocalInfo(processCommandDetails, comprehensionTlvs);
                    break;
                case 19:
                    processSelectItem = processLanguageNotification(processCommandDetails, comprehensionTlvs);
                    break;
                case 20:
                case 21:
                case 22:
                case 23:
                    processSelectItem = processBIPClient(processCommandDetails, comprehensionTlvs);
                    break;
                default:
                    this.mCmdParams = new CommandParams(processCommandDetails);
                    sendCmdParams(ResultCode.BEYOND_TERMINAL_CAPABILITY);
                    return;
            }
            if (processSelectItem) {
                return;
            }
            sendCmdParams(ResultCode.OK);
        } catch (ResultException e) {
            CatLog.d(this, "make: caught ResultException e=" + e);
            this.mCmdParams = new CommandParams(processCommandDetails);
            sendCmdParams(e.result());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.cat.CommandParamsFactory$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType;

        static {
            int[] iArr = new int[AppInterface.CommandType.values().length];
            $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType = iArr;
            try {
                iArr[AppInterface.CommandType.SET_UP_MENU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SELECT_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.DISPLAY_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_IDLE_MODE_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.GET_INKEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.GET_INPUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_SMS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_DTMF.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.REFRESH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.RUN_AT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_SS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_USSD.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.GET_CHANNEL_STATUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_CALL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.LAUNCH_BROWSER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.PLAY_TONE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SET_UP_EVENT_LIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.PROVIDE_LOCAL_INFORMATION.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.LANGUAGE_NOTIFICATION.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.OPEN_CHANNEL.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.CLOSE_CHANNEL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.RECEIVE_DATA.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$cat$AppInterface$CommandType[AppInterface.CommandType.SEND_DATA.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1 && this.mIconLoader != null) {
            sendCmdParams(setIcons(message.obj));
        }
    }

    private ResultCode setIcons(Object obj) {
        if (obj == null) {
            CatLog.d(this, "Optional Icon data is NULL");
            this.mCmdParams.mLoadIconFailed = true;
            this.mloadIcon = false;
            return ResultCode.OK;
        }
        int i = this.mIconLoadState;
        if (i == 1) {
            this.mCmdParams.setIcon((Bitmap) obj);
        } else if (i == 2) {
            for (Bitmap bitmap : (Bitmap[]) obj) {
                this.mCmdParams.setIcon(bitmap);
                if (bitmap == null && this.mloadIcon) {
                    CatLog.d(this, "Optional Icon data is NULL while loading multi icons");
                    this.mCmdParams.mLoadIconFailed = true;
                }
            }
        }
        return ResultCode.OK;
    }

    private void sendCmdParams(ResultCode resultCode) {
        RilMessageDecoder rilMessageDecoder = this.mCaller;
        if (rilMessageDecoder != null) {
            rilMessageDecoder.sendMsgParamsDecoded(resultCode, this.mCmdParams);
        } else {
            CatLog.e(this, "mCaller[RilMessageDecoder] is NULL");
            AnomalyReporter.reportAnomaly(NPE_WHEN_CALLED_SEND_CMD_PARAMS_UUID, NPE_WHEN_CALLED_SEND_CMD_PARAMS_ERROR_MSG);
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ComprehensionTlv searchForTag(ComprehensionTlvTag comprehensionTlvTag, List<ComprehensionTlv> list) {
        return searchForNextTag(comprehensionTlvTag, list.iterator());
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ComprehensionTlv searchForNextTag(ComprehensionTlvTag comprehensionTlvTag, Iterator<ComprehensionTlv> it) {
        int value = comprehensionTlvTag.value();
        while (it.hasNext()) {
            ComprehensionTlv next = it.next();
            if (next.getTag() == value) {
                return next;
            }
        }
        return null;
    }

    private boolean processDisplayText(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "process DisplayText");
        TextMessage textMessage = new TextMessage();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.TEXT_STRING, list);
        if (searchForTag != null) {
            textMessage.text = ValueParser.retrieveTextString(searchForTag);
        }
        if (textMessage.text == null) {
            throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD);
        }
        if (searchForTag(ComprehensionTlvTag.IMMEDIATE_RESPONSE, list) != null) {
            textMessage.responseNeeded = false;
        }
        ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        IconId iconId = null;
        if (searchForTag2 != null) {
            try {
                iconId = ValueParser.retrieveIconId(searchForTag2);
            } catch (ResultException e) {
                CatLog.e(this, "retrieveIconId ResultException: " + e.result());
            }
            try {
                textMessage.iconSelfExplanatory = iconId.selfExplanatory;
            } catch (NullPointerException unused) {
                CatLog.e(this, "iconId is null.");
            }
        }
        ComprehensionTlv searchForTag3 = searchForTag(ComprehensionTlvTag.DURATION, list);
        if (searchForTag3 != null) {
            try {
                textMessage.duration = ValueParser.retrieveDuration(searchForTag3);
            } catch (ResultException e2) {
                CatLog.e(this, "retrieveDuration ResultException: " + e2.result());
            }
        }
        int i = commandDetails.commandQualifier;
        textMessage.isHighPriority = (i & 1) != 0;
        textMessage.userClear = (i & 128) != 0;
        this.mCmdParams = new DisplayTextParams(commandDetails, textMessage);
        if (iconId == null) {
            return false;
        }
        this.mloadIcon = true;
        this.mIconLoadState = 1;
        this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
        return true;
    }

    private boolean processSetUpIdleModeText(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        IconId iconId;
        CatLog.d(this, "process SetUpIdleModeText");
        TextMessage textMessage = new TextMessage();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.TEXT_STRING, list);
        if (searchForTag != null) {
            textMessage.text = ValueParser.retrieveTextString(searchForTag);
        }
        ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        if (searchForTag2 != null) {
            iconId = ValueParser.retrieveIconId(searchForTag2);
            textMessage.iconSelfExplanatory = iconId.selfExplanatory;
        } else {
            iconId = null;
        }
        if (textMessage.text == null && iconId != null && !textMessage.iconSelfExplanatory) {
            throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD);
        }
        this.mCmdParams = new DisplayTextParams(commandDetails, textMessage);
        if (iconId == null) {
            return false;
        }
        this.mloadIcon = true;
        this.mIconLoadState = 1;
        this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
        return true;
    }

    private boolean processGetInkey(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "process GetInkey");
        Input input = new Input();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.TEXT_STRING, list);
        if (searchForTag != null) {
            input.text = ValueParser.retrieveTextString(searchForTag);
            ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
            IconId iconId = null;
            if (searchForTag2 != null) {
                try {
                    iconId = ValueParser.retrieveIconId(searchForTag2);
                } catch (ResultException e) {
                    CatLog.e(this, "retrieveIconId ResultException: " + e.result());
                }
                try {
                    input.iconSelfExplanatory = iconId.selfExplanatory;
                } catch (NullPointerException unused) {
                    CatLog.e(this, "iconId is null.");
                }
            }
            ComprehensionTlv searchForTag3 = searchForTag(ComprehensionTlvTag.DURATION, list);
            if (searchForTag3 != null) {
                try {
                    input.duration = ValueParser.retrieveDuration(searchForTag3);
                } catch (ResultException e2) {
                    CatLog.e(this, "retrieveDuration ResultException: " + e2.result());
                }
            }
            input.minLen = 1;
            input.maxLen = 1;
            int i = commandDetails.commandQualifier;
            input.digitOnly = (i & 1) == 0;
            input.ucs2 = (i & 2) != 0;
            input.yesNo = (i & 4) != 0;
            input.helpAvailable = (i & 128) != 0;
            input.echo = true;
            this.mCmdParams = new GetInputParams(commandDetails, input);
            if (iconId == null) {
                return false;
            }
            this.mloadIcon = true;
            this.mIconLoadState = 1;
            this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
            return true;
        }
        throw new ResultException(ResultCode.REQUIRED_VALUES_MISSING);
    }

    private boolean processGetInput(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "process GetInput");
        Input input = new Input();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.TEXT_STRING, list);
        if (searchForTag != null) {
            input.text = ValueParser.retrieveTextString(searchForTag);
            ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.RESPONSE_LENGTH, list);
            if (searchForTag2 != null) {
                try {
                    byte[] rawValue = searchForTag2.getRawValue();
                    int valueIndex = searchForTag2.getValueIndex();
                    input.minLen = rawValue[valueIndex] & 255;
                    input.maxLen = rawValue[valueIndex + 1] & 255;
                    ComprehensionTlv searchForTag3 = searchForTag(ComprehensionTlvTag.DEFAULT_TEXT, list);
                    if (searchForTag3 != null) {
                        try {
                            input.defaultText = ValueParser.retrieveTextString(searchForTag3);
                        } catch (ResultException e) {
                            CatLog.e(this, "retrieveTextString ResultException: " + e.result());
                        }
                    }
                    ComprehensionTlv searchForTag4 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
                    IconId iconId = null;
                    if (searchForTag4 != null) {
                        try {
                            iconId = ValueParser.retrieveIconId(searchForTag4);
                        } catch (ResultException e2) {
                            CatLog.e(this, "retrieveIconId ResultException: " + e2.result());
                        }
                        try {
                            input.iconSelfExplanatory = iconId.selfExplanatory;
                        } catch (NullPointerException unused) {
                            CatLog.e(this, "iconId is null.");
                        }
                    }
                    ComprehensionTlv searchForTag5 = searchForTag(ComprehensionTlvTag.DURATION, list);
                    if (searchForTag5 != null) {
                        try {
                            input.duration = ValueParser.retrieveDuration(searchForTag5);
                        } catch (ResultException e3) {
                            CatLog.e(this, "retrieveDuration ResultException: " + e3.result());
                        }
                    }
                    int i = commandDetails.commandQualifier;
                    input.digitOnly = (i & 1) == 0;
                    boolean z = (i & 2) != 0;
                    input.ucs2 = z;
                    input.echo = (i & 4) == 0;
                    boolean z2 = (i & 8) != 0;
                    input.packed = z2;
                    input.helpAvailable = (i & 128) != 0;
                    if (z && input.maxLen > 118) {
                        CatLog.d(this, "UCS2: received maxLen = " + input.maxLen + ", truncating to " + TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE);
                        input.maxLen = TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE;
                    } else if (!z2 && input.maxLen > 239) {
                        CatLog.d(this, "GSM 7Bit Default: received maxLen = " + input.maxLen + ", truncating to 239");
                        input.maxLen = 239;
                    }
                    this.mCmdParams = new GetInputParams(commandDetails, input);
                    if (iconId == null) {
                        return false;
                    }
                    this.mloadIcon = true;
                    this.mIconLoadState = 1;
                    this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
                    return true;
                } catch (IndexOutOfBoundsException unused2) {
                    throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD);
                }
            }
            throw new ResultException(ResultCode.REQUIRED_VALUES_MISSING);
        }
        throw new ResultException(ResultCode.REQUIRED_VALUES_MISSING);
    }

    private boolean processSelectItem(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        IconId iconId;
        int i;
        CatLog.d(this, "process SelectItem");
        Menu menu = new Menu();
        Iterator<ComprehensionTlv> it = list.iterator();
        AppInterface.CommandType fromInt = AppInterface.CommandType.fromInt(commandDetails.typeOfCommand);
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.ALPHA_ID, list);
        if (searchForTag != null) {
            menu.title = ValueParser.retrieveAlphaId(searchForTag, this.mNoAlphaUsrCnf);
        } else if (fromInt == AppInterface.CommandType.SET_UP_MENU) {
            throw new ResultException(ResultCode.REQUIRED_VALUES_MISSING);
        }
        while (true) {
            ComprehensionTlv searchForNextTag = searchForNextTag(ComprehensionTlvTag.ITEM, it);
            if (searchForNextTag == null) {
                break;
            }
            menu.items.add(ValueParser.retrieveItem(searchForNextTag));
        }
        if (menu.items.size() == 0) {
            throw new ResultException(ResultCode.REQUIRED_VALUES_MISSING);
        }
        ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ITEM_ID, list);
        if (searchForTag2 != null) {
            try {
                menu.defaultItem = ValueParser.retrieveItemId(searchForTag2) - 1;
            } catch (ResultException e) {
                CatLog.e(this, "retrieveItemId ResultException: " + e.result());
            }
        }
        ComprehensionTlv searchForTag3 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        ItemsIconId itemsIconId = null;
        if (searchForTag3 != null) {
            this.mIconLoadState = 1;
            try {
                iconId = ValueParser.retrieveIconId(searchForTag3);
            } catch (ResultException e2) {
                CatLog.e(this, "retrieveIconId ResultException: " + e2.result());
                iconId = null;
            }
            try {
                menu.titleIconSelfExplanatory = iconId.selfExplanatory;
            } catch (NullPointerException unused) {
                CatLog.e(this, "iconId is null.");
            }
        } else {
            iconId = null;
        }
        ComprehensionTlv searchForTag4 = searchForTag(ComprehensionTlvTag.ITEM_ICON_ID_LIST, list);
        if (searchForTag4 != null) {
            this.mIconLoadState = 2;
            itemsIconId = ValueParser.retrieveItemsIconId(searchForTag4);
            try {
                menu.itemsIconSelfExplanatory = itemsIconId.selfExplanatory;
            } catch (NullPointerException unused2) {
                CatLog.e(this, "iconId is null.");
            }
        }
        int i2 = commandDetails.commandQualifier;
        if ((i2 & 1) != 0) {
            if ((i2 & 2) == 0) {
                menu.presentationType = PresentationType.DATA_VALUES;
            } else {
                menu.presentationType = PresentationType.NAVIGATION_OPTIONS;
            }
        }
        menu.softKeyPreferred = (i2 & 4) != 0;
        menu.helpAvailable = (i2 & 128) != 0;
        this.mCmdParams = new SelectItemParams(commandDetails, menu, iconId != null);
        int i3 = this.mIconLoadState;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    if (itemsIconId == null) {
                        return false;
                    }
                    int[] iArr = itemsIconId.recordNumbers;
                    if (iconId != null) {
                        int[] iArr2 = new int[iArr.length + 1];
                        iArr2[0] = iconId.recordNumber;
                        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
                        iArr = iArr2;
                    }
                    this.mloadIcon = true;
                    this.mIconLoader.loadIcons(iArr, obtainMessage(1));
                }
            } else if (iconId != null && (i = iconId.recordNumber) > 0) {
                this.mloadIcon = true;
                this.mIconLoader.loadIcon(i, obtainMessage(1));
            }
            return true;
        }
        return false;
    }

    private boolean processEventNotify(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "process EventNotify");
        TextMessage textMessage = new TextMessage();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.ALPHA_ID, list);
        IconId iconId = null;
        if (searchForTag != null) {
            textMessage.text = ValueParser.retrieveAlphaId(searchForTag, this.mNoAlphaUsrCnf);
        } else {
            textMessage.text = null;
        }
        ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        if (searchForTag2 != null) {
            iconId = ValueParser.retrieveIconId(searchForTag2);
            textMessage.iconSelfExplanatory = iconId.selfExplanatory;
        }
        textMessage.responseNeeded = false;
        this.mCmdParams = new DisplayTextParams(commandDetails, textMessage);
        if (iconId == null) {
            return false;
        }
        this.mloadIcon = true;
        this.mIconLoadState = 1;
        this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
        return true;
    }

    public boolean processSMSEventNotify(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "processSMSEventNotify");
        TextMessage textMessage = new TextMessage();
        textMessage.text = ValueParser.retrieveAlphaId(searchForTag(ComprehensionTlvTag.ALPHA_ID, list), this.mNoAlphaUsrCnf);
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        if (searchForTag != null) {
            textMessage.iconSelfExplanatory = ValueParser.retrieveIconId(searchForTag).selfExplanatory;
        }
        textMessage.responseNeeded = false;
        DisplayTextParams displayTextParams = new DisplayTextParams(commandDetails, textMessage);
        SmsMessage retrieveTpduAsSmsMessage = ValueParser.retrieveTpduAsSmsMessage(searchForTag(ComprehensionTlvTag.SMS_TPDU, list));
        if (retrieveTpduAsSmsMessage == null) {
            return true;
        }
        TextMessage textMessage2 = new TextMessage();
        textMessage2.text = retrieveTpduAsSmsMessage.getMessageBody();
        TextMessage textMessage3 = new TextMessage();
        textMessage3.text = retrieveTpduAsSmsMessage.getRecipientAddress();
        this.mCmdParams = new SendSMSParams(commandDetails, textMessage2, textMessage3, displayTextParams);
        return false;
    }

    private boolean processSetUpEventList(CommandDetails commandDetails, List<ComprehensionTlv> list) {
        CatLog.d(this, "process SetUpEventList");
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.EVENT_LIST, list);
        if (searchForTag != null) {
            try {
                byte[] rawValue = searchForTag.getRawValue();
                int valueIndex = searchForTag.getValueIndex();
                int length = searchForTag.getLength();
                int[] iArr = new int[length];
                int i = 0;
                while (length > 0) {
                    int i2 = rawValue[valueIndex] & 255;
                    valueIndex++;
                    length--;
                    if (i2 == 4 || i2 == 5 || i2 == 7 || i2 == 8 || i2 == 15) {
                        iArr[i] = i2;
                        i++;
                    }
                }
                this.mCmdParams = new SetEventListParams(commandDetails, iArr);
            } catch (IndexOutOfBoundsException unused) {
                CatLog.e(this, " IndexOutofBoundException in processSetUpEventList");
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean processLaunchBrowser(com.android.internal.telephony.cat.CommandDetails r6, java.util.List<com.android.internal.telephony.cat.ComprehensionTlv> r7) throws com.android.internal.telephony.cat.ResultException {
        /*
            r5 = this;
            android.content.Context r0 = r5.mContext
            java.lang.Class<android.app.KeyguardManager> r1 = android.app.KeyguardManager.class
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.KeyguardManager r0 = (android.app.KeyguardManager) r0
            if (r0 == 0) goto L22
            boolean r0 = r0.isDeviceLocked()
            if (r0 != 0) goto L13
            goto L22
        L13:
            java.lang.String r6 = "The device is locked, cannot launch the Browser"
            com.android.internal.telephony.cat.CatLog.d(r5, r6)
            com.android.internal.telephony.cat.ResultException r5 = new com.android.internal.telephony.cat.ResultException
            com.android.internal.telephony.cat.ResultCode r6 = com.android.internal.telephony.cat.ResultCode.LAUNCH_BROWSER_ERROR
            java.lang.String r7 = "The device is locked, unable to process the command."
            r5.<init>(r6, r7)
            throw r5
        L22:
            java.lang.String r0 = "process LaunchBrowser"
            com.android.internal.telephony.cat.CatLog.d(r5, r0)
            com.android.internal.telephony.cat.TextMessage r0 = new com.android.internal.telephony.cat.TextMessage
            r0.<init>()
            com.android.internal.telephony.cat.ComprehensionTlvTag r1 = com.android.internal.telephony.cat.ComprehensionTlvTag.URL
            com.android.internal.telephony.cat.ComprehensionTlv r1 = r5.searchForTag(r1, r7)
            r2 = 0
            if (r1 == 0) goto L50
            byte[] r3 = r1.getRawValue()     // Catch: java.lang.IndexOutOfBoundsException -> L48
            int r4 = r1.getValueIndex()     // Catch: java.lang.IndexOutOfBoundsException -> L48
            int r1 = r1.getLength()     // Catch: java.lang.IndexOutOfBoundsException -> L48
            if (r1 <= 0) goto L50
            java.lang.String r1 = com.android.internal.telephony.GsmAlphabet.gsm8BitUnpackedToString(r3, r4, r1)     // Catch: java.lang.IndexOutOfBoundsException -> L48
            goto L51
        L48:
            com.android.internal.telephony.cat.ResultException r5 = new com.android.internal.telephony.cat.ResultException
            com.android.internal.telephony.cat.ResultCode r6 = com.android.internal.telephony.cat.ResultCode.CMD_DATA_NOT_UNDERSTOOD
            r5.<init>(r6)
            throw r5
        L50:
            r1 = r2
        L51:
            com.android.internal.telephony.cat.ComprehensionTlvTag r3 = com.android.internal.telephony.cat.ComprehensionTlvTag.ALPHA_ID
            com.android.internal.telephony.cat.ComprehensionTlv r3 = r5.searchForTag(r3, r7)
            boolean r4 = r5.mNoAlphaUsrCnf
            java.lang.String r3 = com.android.internal.telephony.cat.ValueParser.retrieveAlphaId(r3, r4)
            r0.text = r3
            com.android.internal.telephony.cat.ComprehensionTlvTag r3 = com.android.internal.telephony.cat.ComprehensionTlvTag.ICON_ID
            com.android.internal.telephony.cat.ComprehensionTlv r7 = r5.searchForTag(r3, r7)
            if (r7 == 0) goto L6f
            com.android.internal.telephony.cat.IconId r2 = com.android.internal.telephony.cat.ValueParser.retrieveIconId(r7)
            boolean r7 = r2.selfExplanatory
            r0.iconSelfExplanatory = r7
        L6f:
            int r7 = r6.commandQualifier
            r3 = 2
            if (r7 == r3) goto L7d
            r3 = 3
            if (r7 == r3) goto L7a
            com.android.internal.telephony.cat.LaunchBrowserMode r7 = com.android.internal.telephony.cat.LaunchBrowserMode.LAUNCH_IF_NOT_ALREADY_LAUNCHED
            goto L7f
        L7a:
            com.android.internal.telephony.cat.LaunchBrowserMode r7 = com.android.internal.telephony.cat.LaunchBrowserMode.LAUNCH_NEW_BROWSER
            goto L7f
        L7d:
            com.android.internal.telephony.cat.LaunchBrowserMode r7 = com.android.internal.telephony.cat.LaunchBrowserMode.USE_EXISTING_BROWSER
        L7f:
            com.android.internal.telephony.cat.LaunchBrowserParams r3 = new com.android.internal.telephony.cat.LaunchBrowserParams
            r3.<init>(r6, r0, r1, r7)
            r5.mCmdParams = r3
            if (r2 == 0) goto L97
            r6 = 1
            r5.mIconLoadState = r6
            com.android.internal.telephony.cat.IconLoader r7 = r5.mIconLoader
            int r0 = r2.recordNumber
            android.os.Message r5 = r5.obtainMessage(r6)
            r7.loadIcon(r0, r5)
            return r6
        L97:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.cat.CommandParamsFactory.processLaunchBrowser(com.android.internal.telephony.cat.CommandDetails, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean processPlayTone(com.android.internal.telephony.cat.CommandDetails r10, java.util.List<com.android.internal.telephony.cat.ComprehensionTlv> r11) throws com.android.internal.telephony.cat.ResultException {
        /*
            r9 = this;
            java.lang.String r0 = "process PlayTone"
            com.android.internal.telephony.cat.CatLog.d(r9, r0)
            com.android.internal.telephony.cat.TextMessage r3 = new com.android.internal.telephony.cat.TextMessage
            r3.<init>()
            com.android.internal.telephony.cat.ComprehensionTlvTag r0 = com.android.internal.telephony.cat.ComprehensionTlvTag.TONE
            com.android.internal.telephony.cat.ComprehensionTlv r0 = r9.searchForTag(r0, r11)
            r1 = 0
            if (r0 == 0) goto L31
            int r2 = r0.getLength()
            if (r2 <= 0) goto L31
            byte[] r2 = r0.getRawValue()     // Catch: java.lang.IndexOutOfBoundsException -> L29
            int r0 = r0.getValueIndex()     // Catch: java.lang.IndexOutOfBoundsException -> L29
            r0 = r2[r0]     // Catch: java.lang.IndexOutOfBoundsException -> L29
            com.android.internal.telephony.cat.Tone r0 = com.android.internal.telephony.cat.Tone.fromInt(r0)     // Catch: java.lang.IndexOutOfBoundsException -> L29
            r4 = r0
            goto L32
        L29:
            com.android.internal.telephony.cat.ResultException r9 = new com.android.internal.telephony.cat.ResultException
            com.android.internal.telephony.cat.ResultCode r10 = com.android.internal.telephony.cat.ResultCode.CMD_DATA_NOT_UNDERSTOOD
            r9.<init>(r10)
            throw r9
        L31:
            r4 = r1
        L32:
            com.android.internal.telephony.cat.ComprehensionTlvTag r0 = com.android.internal.telephony.cat.ComprehensionTlvTag.ALPHA_ID
            com.android.internal.telephony.cat.ComprehensionTlv r0 = r9.searchForTag(r0, r11)
            if (r0 == 0) goto L48
            boolean r2 = r9.mNoAlphaUsrCnf
            java.lang.String r0 = com.android.internal.telephony.cat.ValueParser.retrieveAlphaId(r0, r2)
            r3.text = r0
            if (r0 != 0) goto L48
            java.lang.String r0 = ""
            r3.text = r0
        L48:
            com.android.internal.telephony.cat.ComprehensionTlvTag r0 = com.android.internal.telephony.cat.ComprehensionTlvTag.DURATION
            com.android.internal.telephony.cat.ComprehensionTlv r0 = r9.searchForTag(r0, r11)
            if (r0 == 0) goto L6f
            com.android.internal.telephony.cat.Duration r0 = com.android.internal.telephony.cat.ValueParser.retrieveDuration(r0)     // Catch: com.android.internal.telephony.cat.ResultException -> L56
            r5 = r0
            goto L70
        L56:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "retrieveDuration ResultException: "
            r2.append(r5)
            com.android.internal.telephony.cat.ResultCode r0 = r0.result()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.android.internal.telephony.cat.CatLog.e(r9, r0)
        L6f:
            r5 = r1
        L70:
            com.android.internal.telephony.cat.ComprehensionTlvTag r0 = com.android.internal.telephony.cat.ComprehensionTlvTag.ICON_ID
            com.android.internal.telephony.cat.ComprehensionTlv r11 = r9.searchForTag(r0, r11)
            if (r11 == 0) goto L80
            com.android.internal.telephony.cat.IconId r1 = com.android.internal.telephony.cat.ValueParser.retrieveIconId(r11)
            boolean r11 = r1.selfExplanatory
            r3.iconSelfExplanatory = r11
        L80:
            r11 = r1
            int r0 = r10.commandQualifier
            r7 = 1
            r0 = r0 & r7
            r8 = 0
            if (r0 == 0) goto L8a
            r6 = r7
            goto L8b
        L8a:
            r6 = r8
        L8b:
            r3.responseNeeded = r8
            com.android.internal.telephony.cat.PlayToneParams r0 = new com.android.internal.telephony.cat.PlayToneParams
            r1 = r0
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r9.mCmdParams = r0
            if (r11 == 0) goto La6
            r9.mIconLoadState = r7
            com.android.internal.telephony.cat.IconLoader r10 = r9.mIconLoader
            int r11 = r11.recordNumber
            android.os.Message r9 = r9.obtainMessage(r7)
            r10.loadIcon(r11, r9)
            return r7
        La6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.cat.CommandParamsFactory.processPlayTone(com.android.internal.telephony.cat.CommandDetails, java.util.List):boolean");
    }

    private boolean processSetupCall(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        IconId iconId;
        CatLog.d(this, "process SetupCall");
        Iterator<ComprehensionTlv> it = list.iterator();
        TextMessage textMessage = new TextMessage();
        TextMessage textMessage2 = new TextMessage();
        ComprehensionTlvTag comprehensionTlvTag = ComprehensionTlvTag.ALPHA_ID;
        textMessage.text = ValueParser.retrieveAlphaId(searchForNextTag(comprehensionTlvTag, it), this.mNoAlphaUsrCnf);
        ComprehensionTlvTag comprehensionTlvTag2 = ComprehensionTlvTag.ICON_ID;
        ComprehensionTlv searchForTag = searchForTag(comprehensionTlvTag2, list);
        IconId iconId2 = null;
        if (searchForTag != null) {
            iconId = ValueParser.retrieveIconId(searchForTag);
            textMessage.iconSelfExplanatory = iconId.selfExplanatory;
        } else {
            iconId = null;
        }
        ComprehensionTlv searchForNextTag = searchForNextTag(comprehensionTlvTag, it);
        if (searchForNextTag != null) {
            textMessage2.text = ValueParser.retrieveAlphaId(searchForNextTag, this.mNoAlphaUsrCnf);
        }
        ComprehensionTlv searchForTag2 = searchForTag(comprehensionTlvTag2, list);
        if (searchForTag2 != null) {
            iconId2 = ValueParser.retrieveIconId(searchForTag2);
            textMessage2.iconSelfExplanatory = iconId2.selfExplanatory;
        }
        this.mCmdParams = new CallSetupParams(commandDetails, textMessage, textMessage2);
        if (iconId == null && iconId2 == null) {
            return false;
        }
        this.mIconLoadState = 2;
        this.mIconLoader.loadIcons(new int[]{iconId != null ? iconId.recordNumber : -1, iconId2 != null ? iconId2.recordNumber : -1}, obtainMessage(1));
        return true;
    }

    private boolean processProvideLocalInfo(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        CatLog.d(this, "process ProvideLocalInfo");
        int i = commandDetails.commandQualifier;
        if (i == 3) {
            CatLog.d(this, "PLI [DTTZ_SETTING]");
            this.mCmdParams = new CommandParams(commandDetails);
            return false;
        }
        if (i == 4) {
            CatLog.d(this, "PLI [LANGUAGE_SETTING]");
            this.mCmdParams = new CommandParams(commandDetails);
            return false;
        }
        CatLog.d(this, "PLI[" + commandDetails.commandQualifier + "] Command Not Supported");
        this.mCmdParams = new CommandParams(commandDetails);
        throw new ResultException(ResultCode.BEYOND_TERMINAL_CAPABILITY);
    }

    private boolean processLanguageNotification(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        String str;
        CatLog.d(this, "process Language Notification");
        String language = Locale.getDefault().getLanguage();
        int i = commandDetails.commandQualifier;
        String str2 = null;
        if (i == 0) {
            if (TextUtils.isEmpty(this.mSavedLanguage) || TextUtils.isEmpty(this.mRequestedLanguage) || !this.mRequestedLanguage.equals(language)) {
                str = null;
            } else {
                CatLog.d(this, "Non-specific language notification changes the language setting back to " + this.mSavedLanguage);
                str = this.mSavedLanguage;
            }
            this.mSavedLanguage = null;
            this.mRequestedLanguage = null;
            str2 = str;
        } else if (i == 1) {
            ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.LANGUAGE, list);
            if (searchForTag != null) {
                if (searchForTag.getLength() != 2) {
                    throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD);
                }
                str2 = GsmAlphabet.gsm8BitUnpackedToString(searchForTag.getRawValue(), searchForTag.getValueIndex(), 2);
                if (TextUtils.isEmpty(this.mSavedLanguage) || (!TextUtils.isEmpty(this.mRequestedLanguage) && !this.mRequestedLanguage.equals(language))) {
                    this.mSavedLanguage = language;
                }
                this.mRequestedLanguage = str2;
                CatLog.d(this, "Specific language notification changes the language setting to " + this.mRequestedLanguage);
            }
        } else {
            CatLog.d(this, "LN[" + commandDetails.commandQualifier + "] Command Not Supported");
        }
        this.mCmdParams = new LanguageParams(commandDetails, str2);
        return false;
    }

    private boolean processBIPClient(CommandDetails commandDetails, List<ComprehensionTlv> list) throws ResultException {
        boolean z;
        IconId iconId;
        AppInterface.CommandType fromInt = AppInterface.CommandType.fromInt(commandDetails.typeOfCommand);
        if (fromInt != null) {
            CatLog.d(this, "process " + fromInt.name());
        }
        TextMessage textMessage = new TextMessage();
        ComprehensionTlv searchForTag = searchForTag(ComprehensionTlvTag.ALPHA_ID, list);
        if (searchForTag != null) {
            textMessage.text = ValueParser.retrieveAlphaId(searchForTag, this.mNoAlphaUsrCnf);
            CatLog.d(this, "alpha TLV text=" + textMessage.text);
            z = true;
        } else {
            z = false;
        }
        ComprehensionTlv searchForTag2 = searchForTag(ComprehensionTlvTag.ICON_ID, list);
        if (searchForTag2 != null) {
            iconId = ValueParser.retrieveIconId(searchForTag2);
            textMessage.iconSelfExplanatory = iconId.selfExplanatory;
        } else {
            iconId = null;
        }
        textMessage.responseNeeded = false;
        this.mCmdParams = new BIPClientParams(commandDetails, textMessage, z);
        if (iconId == null) {
            return false;
        }
        this.mIconLoadState = 1;
        this.mIconLoader.loadIcon(iconId.recordNumber, obtainMessage(1));
        return true;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void dispose() {
        this.mIconLoader.dispose();
        this.mIconLoader = null;
        this.mCmdParams = null;
        this.mCaller = null;
        sInstance = null;
    }
}
