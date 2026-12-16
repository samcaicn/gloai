package com.oplus.telephony;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.oplus.internal.ClientMessengerHelper;
import com.oplus.internal.MessengerConstants;
import com.oplus.internal.telephony.RadioMessengerConstants;
import com.oplus.telephony.ISubsysRadio;
import com.tmobile.echolocate.DlCarrierLog;
import com.tmobile.echolocate.NetworkLog;
import com.tmobile.echolocate.RrcLog;
import com.tmobile.echolocate.SettingsLog;
import com.tmobile.echolocate.UiLog;
import com.tmobile.echolocate.UlCarrierLog;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioManager {
    private static final String LOG_TAG = "RadioManager";
    public static final int NR5G_FULL_VOICE_SUPPORT_ERROR_CODE = -1;
    public static final String PARAMETER_KEY_ARRAY_LIST_OBJECT = "keyObjectArrayList";
    public static final String PARAMETER_KEY_ARRAY_OBJECT = "keyObjectArray";
    public static final String PARAMETER_KEY_BOOLEAN = "keyBoolean";
    public static final String PARAMETER_KEY_BOOLEAN_ARRAY = "keyBooleanArray";
    public static final String PARAMETER_KEY_BUNDLE = "keyBundle";
    public static final String PARAMETER_KEY_BYTE = "keyByte";
    public static final String PARAMETER_KEY_BYTE_ARRAY = "keyByteArray";
    public static final String PARAMETER_KEY_INT = "keyInt";
    public static final String PARAMETER_KEY_INT_ARRAY = "keyIntArray";
    public static final String PARAMETER_KEY_LONG = "keyLong";
    public static final String PARAMETER_KEY_LONG_ARRAY = "keyLongArray";
    public static final String PARAMETER_KEY_OBJECT = "keyObject";
    public static final String PARAMETER_KEY_REGID = "regId";
    public static final String PARAMETER_KEY_SHORT = "keyShort";
    public static final String PARAMETER_KEY_SHORT_ARRAY = "keyShortArray";
    public static final String PARAMETER_KEY_SLOTID = "slotId";
    public static final String PARAMETER_KEY_STRING = "keyString";
    public static final String PARAMETER_KEY_STRING_ARRAY = "keyStringArray";
    public static final String PARAMETER_KEY_SUBID = "subId";
    public static final String RADIO_CLIENT_MSG_WHAT = "what";
    public static final String RADIO_MANAGER_RESULT = "result";
    public static final int RADIO_MANAGER_RESULT_EFS_FILE_NOT_FOUND = 3;
    public static final int RADIO_MANAGER_RESULT_ERROR = 1;
    public static final int RADIO_MANAGER_RESULT_INTERNAL_ERROR = 11;
    public static final int RADIO_MANAGER_RESULT_NOT_SUPPORT = 2;
    public static final int RADIO_MANAGER_RESULT_NO_PERMISSION = 4;
    public static final int RADIO_MANAGER_RESULT_OK = 0;
    public static final int RADIO_MANAGER_RESULT_SIM_ABSENT = 6;
    public static final int RADIO_MANAGER_RESULT_SIM_ERROR = 7;
    public static final int RADIO_MANAGER_RESULT_SIM_INVALID_STATE = 9;
    public static final int RADIO_MANAGER_RESULT_SIM_NO_ELEMENT = 8;
    public static final int RADIO_MANAGER_RESULT_SVC_NOT_AVAILABLE = 5;
    public static final int RADIO_MANAGER_RESULT_TIMEOUT = 10;
    public static final int SAR_EVENT_2P4G_WIFI = 3;
    public static final int SAR_EVENT_5G_WIFI = 2;
    public static final int SAR_EVENT_BLUETOOTH = 6;
    public static final int SAR_EVENT_FCC_ROMING = 7;
    public static final int SAR_EVENT_HEAD_NEAR = 1;
    public static final int SAR_EVENT_HOTSPOT = 5;
    public static final int SAR_EVENT_SWTP_OTA = 4;
    public static final int SAR_EVENT_TEST_CARD = 0;
    public static final String SERVICE_NAME = "ISubsysRadio";
    public static final int SIMLOCK_RESULT_ERROR = -1;
    public static final int SIMLOCK_RESULT_OK = 0;
    public static final int SUB_POLICY_DUAL = 1;
    public static final int SUB_POLICY_MAIN = 0;
    public static final int TEST_MODE_SMART_5G = 1;
    public static final int UI_RAT_CDMA = 4;
    public static final int UI_RAT_GSM = 3;
    public static final int UI_RAT_LTE = 2;
    public static final int UI_RAT_LTE_HB = 5;
    public static final int UI_RAT_NR5G = 6;
    public static final int UI_RAT_NR5G_HB = 7;
    public static final int UI_RAT_TDSCDMA = 1;
    public static final int UI_RAT_UNKONW = -1;
    public static final int UI_RAT_WCDMA = 0;
    private static RadioManager sInstance = null;
    private ClientMessengerHelper mClientMessengerHelper;
    private Context mContext;
    private int mSlotId;
    private int mSubId;

    private RadioManager(Context context) {
        this(context, -1, -1);
    }

    private RadioManager(Context context, int subId) {
        this.mContext = context;
        this.mSubId = subId;
        this.mSlotId = -1;
        this.mClientMessengerHelper = new ClientMessengerHelper(SERVICE_NAME);
    }

    private RadioManager(Context context, int subId, int slotId) {
        this.mContext = context;
        this.mSubId = subId;
        this.mSlotId = slotId;
        this.mClientMessengerHelper = new ClientMessengerHelper(SERVICE_NAME);
    }

    public static RadioManager createForSubscriptionId(int subId) {
        return createForSubscriptionId(null, subId);
    }

    public static RadioManager createForSubscriptionId(Context context, int subId) {
        return new RadioManager(context, subId, -1);
    }

    public static RadioManager createForSlotId(Context context, int slotId) {
        return new RadioManager(context, -1, slotId);
    }

    public static RadioManager getInstance() {
        return getInstance(null);
    }

    public static RadioManager getInstance(Context context) {
        RadioManager radioManager;
        synchronized (RadioManager.class) {
            if (sInstance == null) {
                sInstance = new RadioManager(context);
            }
            radioManager = sInstance;
        }
        return radioManager;
    }

    public static RadioManager getInstance(Context context, int subId) {
        if (sInstance == null) {
            sInstance = new RadioManager(context, subId);
        }
        return sInstance;
    }

    private ISubsysRadio getRadioService() {
        IBinder b = ServiceManager.getService(SERVICE_NAME);
        return ISubsysRadio.Stub.asInterface(b);
    }

    private Messenger getServerMessenger() {
        ISubsysRadio radioService = getRadioService();
        if (radioService != null) {
            try {
                return new Messenger(radioService.getMessenger());
            } catch (RemoteException e) {
                e.printStackTrace();
                return null;
            }
        }
        Log.d(LOG_TAG, "getServerMessenger radioService is null");
        return null;
    }

    public void registerSubsysServiceDownNotification(Handler handler, int what) {
        this.mClientMessengerHelper.registerSubsysServiceDownNotification(SERVICE_NAME, handler, what);
    }

    public void unregisterSubsysServiceDownNotification(Handler handler) {
        this.mClientMessengerHelper.unregisterSubsysServiceDownNotification(SERVICE_NAME, handler);
    }

    public void registerSubsysServiceUpNotification(Handler handler, int what) {
        this.mClientMessengerHelper.registerSubsysServiceUpNotification(SERVICE_NAME, handler, what);
    }

    public void unregisterSubsysServiceUpNotification(Handler handler) {
        this.mClientMessengerHelper.unregisterSubsysServiceUpNotification(SERVICE_NAME, handler);
    }

    private void sendMessengerRequest(int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(null, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, Object para3, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, para3, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, para3, para4, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, para3, para4, para5, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, Object para6, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, para3, para4, para5, para6, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, Object para6, Object para7, int id, Message msg) {
        ClientMessengerHelper.sendMessengerRequest(para1, para2, para3, para4, para5, para6, para7, id, msg, this.mSubId, this.mSlotId, getServerMessenger());
    }

    public void registerCyberSenseDataChanged(Handler handler, int what) {
        registerRadioEvent(14, handler, what);
    }

    public void unregisterCyberSenseDataChanged(Handler handler) {
        unregisterRadioEvent(14, handler);
    }

    public void registerCyberSenseEventChanged(Handler handler, int what) {
        registerRadioEvent(15, handler, what);
    }

    public void unregisterCyberSenseEventChanged(Handler handler) {
        unregisterRadioEvent(15, handler);
    }

    public void registerForNrCapNotify(Handler handler, int what) {
        registerRadioEvent(17, handler, what);
    }

    public void unregisterForNrCapNotify(Handler handler) {
        unregisterRadioEvent(17, handler);
    }

    public void registerForNonddsNullPagingNotify(Handler handler, int what) {
        registerRadioEvent(18, handler, what);
    }

    public void unregisterForNonddsNullPagingNotify(Handler handler) {
        unregisterRadioEvent(18, handler);
    }

    public void registerForCssnfNumNotify(Handler handler, int what) {
        registerRadioEvent(19, handler, what);
    }

    public void unregisterForCssnfNumNotify(Handler handler) {
        unregisterRadioEvent(19, handler);
    }

    public void registerForNecIndNotify(Handler handler, int what) {
        registerRadioEvent(21, handler, what);
    }

    public void unregisterForNecIndNotify(Handler handler) {
        unregisterRadioEvent(21, handler);
    }

    public void registerSimOverdueChanged(Handler handler, int what) {
        registerRadioEvent(22, handler, what);
    }

    public void unregisterSimOverdueChanged(Handler handler, int what) {
        unregisterRadioEvent(22, handler);
    }

    public void registerMccChanged(Handler handler, int what) {
        registerRadioEvent(28, handler, what);
    }

    public void unregisterMccChanged(Handler handler, int what) {
        unregisterRadioEvent(28, handler);
    }

    public void registerNasAccessBarringStatusChanged(Handler handler, int what) {
        Log.d(LOG_TAG, "registerNasAccessBarringStatusChanged enter");
        registerRadioEvent(33, handler, what);
    }

    public void unregisterNasAccessBarringStatusChanged(Handler handler) {
        Log.d(LOG_TAG, "unregisterNasAccessBarringStatusChanged enter");
        unregisterRadioEvent(33, handler);
    }

    public void registerForQosPeriodIndNotify(Handler handler, int what) {
        registerRadioEvent(25, handler, what);
    }

    public void unregisterForQosPeriodIndNotify(Handler handler, int what) {
        unregisterRadioEvent(25, handler);
    }

    public void registerForQosEventIndNotify(Handler handler, int what) {
        registerRadioEvent(26, handler, what);
    }

    public void unregisterForQosEventIndNotify(Handler handler, int what) {
        unregisterRadioEvent(26, handler);
    }

    public void registerLteCellInfoChanged(Handler handler, int what) {
        registerRadioEvent(27, handler, what);
    }

    public void unregisterLteCellInfoChanged(Handler handler) {
        unregisterRadioEvent(27, handler);
    }

    public void registerHyperUplinkStateChanged(Handler handler, int what) {
        registerRadioEvent(1, handler, what);
    }

    public void unregisterHyperUplinkStateChanged(Handler handler) {
        unregisterRadioEvent(1, handler);
    }

    public void registerIsLandCellDataChanged(Handler handler, int what) {
        registerRadioEvent(2, handler, what);
    }

    public void unregisterIsLandCellDataChanged(Handler handler) {
        unregisterRadioEvent(2, handler);
    }

    public void registerForHstModeChanged(Handler handler, int what) {
        registerRadioEvent(29, handler, what);
    }

    public void unregisterForHstModeChanged(Handler handler) {
        unregisterRadioEvent(29, handler);
    }

    public void registerForServingCellInfoChanged(Handler handler, int what) {
        registerRadioEvent(30, handler, what);
    }

    public void unregisterForServingCellInfoChanged(Handler handler) {
        unregisterRadioEvent(30, handler);
    }

    public void registerNrcaInfoChanged(Handler handler, int what) {
        registerRadioEvent(34, handler, what);
    }

    public void unregisterNrcaInfoChanged(Handler handler, int what) {
        unregisterRadioEvent(34, handler);
    }

    public void registerVonrBackoffInfoChanged(Handler handler, int what) {
        registerRadioEvent(35, handler, what);
    }

    public void unregisterVonrBackoffInfoChanged(Handler handler, int what) {
        unregisterRadioEvent(35, handler);
    }

    public void registerVonrRollbackInfoChanged(Handler handler, int what) {
        registerRadioEvent(36, handler, what);
    }

    public void unregisterVonrRollbackInfoChanged(Handler handler, int what) {
        unregisterRadioEvent(36, handler);
    }

    public int updateSimlockBlob(byte[] data) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.updateSimlockBlob(data);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int updateKddiSimlockBlob(byte[] data) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.updateKddiSimlockBlob(data);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int unlockSimlock(byte[] data) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.unlockSimlock(data);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public byte getSimlockOperatorId() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getSimlockOperatorId();
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public byte getDeviceLockStatus() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getDeviceLockStatus();
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public byte getSimlockFeeState() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getSimlockFeeState();
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public int setSimlockFeeState(byte state) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.setSimlockFeeState(state);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public byte getSimlockDelayLockState() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getSimlockDelayLockState();
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public byte getSimlockUnlockState(int subId) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getSimlockUnlockState(subId);
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public byte getSimlockFeature() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return (byte) -1;
            }
            return radio.getSimlockFeature();
        } catch (RemoteException e) {
            return (byte) -1;
        }
    }

    public long getSimlockFactoryResetTime() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1L;
            }
            return radio.getSimlockFactoryResetTime();
        } catch (RemoteException e) {
            return -1L;
        }
    }

    public int setSimlockFactoryResetTime(long time) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.setSimlockFactoryResetTime(time);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public long getSimlockActivateTime() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1L;
            }
            return radio.getSimlockActivateTime();
        } catch (RemoteException e) {
            return -1L;
        }
    }

    public int setSimlockActivateTime(long time) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.setSimlockActivateTime(time);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public byte[] getSimlockVersion() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getSimlockVersion();
        } catch (RemoteException e) {
            return null;
        }
    }

    public byte[] getSimlockLockmark() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getSimlockLockmark();
        } catch (RemoteException e) {
            return null;
        }
    }

    public byte[] getDeviceLockinfo() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getDeviceLockinfo();
        } catch (RemoteException e) {
            return null;
        }
    }

    public int getSimlockSimState(int slotId) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockSimState(slotId);
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int getSimlockLockType() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockLockType();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int getSimlockComboType() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockComboType();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int getSimlockMaxRetry() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockMaxRetry();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int getSimlockCurrentRetry() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockCurrentRetry();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public int getSimlockIsRegionVietnam() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSimlockIsRegionVietnam();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public void setSimlockAccumulatedTime(long time) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return;
            }
            radio.setSimlockAccumulatedTime(time);
        } catch (RemoteException e) {
        }
    }

    public long getTestModeMask() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return 0L;
            }
            return radio.getTestModeMask();
        } catch (RemoteException e) {
            return 0L;
        }
    }

    public boolean isSimlockEnabled() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return false;
            }
            return radio.isSimlockEnabled();
        } catch (RemoteException e) {
            return false;
        }
    }

    private void registerRadioEvent(int sceneId, int regId, Handler handler, int what) {
        ClientMessengerHelper.registerRadioEvent(sceneId, regId, handler, what, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void registerRadioEvent(int regId, Handler handler, int what) {
        ClientMessengerHelper.registerRadioEvent(regId, handler, what, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void unregisterRadioEvent(int sceneId, int regId, Handler handler) {
        ClientMessengerHelper.unregisterRadioEvent(sceneId, regId, handler, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void unregisterRadioEvent(int regId, Handler handler) {
        ClientMessengerHelper.unregisterRadioEvent(regId, handler, this.mSubId, this.mSlotId, getServerMessenger());
    }

    public void registerSimlockStateChanged(Handler handler, int what) {
        registerRadioEvent(0, handler, what);
    }

    public void unregisterSimlockStateChanged(Handler handler) {
        unregisterRadioEvent(0, handler);
    }

    public void registerNrIconTypeChanged(Handler handler, int what) {
    }

    public void unregisterNrIconTypeChanged(Handler handler) {
    }

    public void registerLteCaInfoChanged(Handler handler, int what) {
        registerRadioEvent(8, handler, what);
    }

    public void unregisterLteCaInfoChanged(Handler handler) {
        unregisterRadioEvent(8, handler);
    }

    public void registerNr5gDrxChanged(Handler handler, int what) {
        registerRadioEvent(9, handler, what);
    }

    public void unregisterNr5gDrxChanged(Handler handler) {
        unregisterRadioEvent(9, handler);
    }

    public void registerNr5gFreqTypeChanged(Handler handler, int what) {
        registerRadioEvent(10, handler, what);
    }

    public void unregisterNr5gFreqTypeChanged(Handler handler) {
        unregisterRadioEvent(10, handler);
    }

    public void registerLteRegDomainChanged(Handler handler, int what) {
        registerRadioEvent(11, handler, what);
    }

    public void unregisterLteRegDomainChanged(Handler handler) {
        unregisterRadioEvent(11, handler);
    }

    public void registerModemDumpTypeMessage(Handler handler, int what) {
        Log.d(LOG_TAG, "registerModemDumpTypeMessage enter");
        registerRadioEvent(16, handler, what);
    }

    public void unregisterModemDumpTypeMessage(Handler handler) {
        Log.d(LOG_TAG, "unregisterModemDumpTypeMessage enter");
        unregisterRadioEvent(16, handler);
    }

    public void setTestModeMask(long mask, Message msg) {
        sendMessengerRequest(Long.valueOf(mask), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_TEST_MODE_MASK, msg);
    }

    public void getPreferNrMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_PREFER_NR_MODE, msg);
    }

    public void setAutoAnswerStatus(boolean status, Message msg) {
        sendMessengerRequest(Boolean.valueOf(status), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_AUTO_ANSWER_STATUS, msg);
    }

    public void getAutoAnswerStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_AUTO_ANSWER_STATUS, msg);
    }

    public void setPreferNrMode(byte mode, Message msg) {
        sendMessengerRequest(Byte.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_PREFER_NR_MODE, msg);
    }

    public void updateSimlockBlob(byte[] data, Message msg) {
        sendMessengerRequest(data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UPDATE_SIMLOCK_BLOB, msg);
    }

    public void updateKddiSimlockBlob(byte[] data, Message msg) {
        sendMessengerRequest(data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UPDATE_KDDI_SIMLOCK_BLOB, msg);
    }

    public void unlockSimlock(byte[] data, Message msg) {
        sendMessengerRequest(data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UNLOCK_SIMLOCK, msg);
    }

    public void getSimlockOperatorId(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_OPERATOR_ID, msg);
    }

    public void getSimlockUnlockState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_UNLOCK_STATE, msg);
    }

    public void getDeviceLockStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_DEVICE_LOCK_STATUS, msg);
    }

    public void getSimlockFeeState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_FEE_STATE, msg);
    }

    public void setSimlockFeeState(byte state, Message msg) {
        sendMessengerRequest(Byte.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIMLOCK_FEE_STATE, msg);
    }

    public void getSimlockLockmark(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_LOCKMARK, msg);
    }

    public void getDeviceLockinfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_DEVICE_LOCKINFO, msg);
    }

    public void getSimlockDelayLockState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_DELAY_LOCK_STATE, msg);
    }

    public void getSimlockFeature(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_FEATURE, msg);
    }

    public void getSimlockFactoryResetTime(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_FACTORY_RESET_TIME, msg);
    }

    public void setSimlockFactoryResetTime(long time, Message msg) {
        sendMessengerRequest(Long.valueOf(time), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIMLOCK_FACTORY_RESET_TIME, msg);
    }

    public void getSimlockActivateTime(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_ACTIVATE_TIME, msg);
    }

    public void setSimlockActivateTime(long time, Message msg) {
        sendMessengerRequest(Long.valueOf(time), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIMLOCK_ACTIVATE_TIME, msg);
    }

    public void getSimlockVersion(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_VERSION, msg);
    }

    public void setFiveGSaNsaMode(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_FIVE_G_SA_NSA_MODE, msg);
    }

    public void getFiveGSaNsaMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_FIVE_G_SA_NSA_MODE, msg);
    }

    public void setBandMode(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_BAND_MODE, msg);
    }

    public void getAvailableBandModes(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_AVAILABLE_BAND_MODES, msg);
    }

    public void setGpioStatus(int id, byte value, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), Byte.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_GPIO_STATUS, msg);
    }

    public void readNv(int id, byte index, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), Byte.valueOf(index), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_READ_NV, msg);
    }

    public void readNv(int id, Message msg) {
        readNv(id, (byte) -1, msg);
    }

    public void writeNv(int id, byte[] data, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_WRITE_NV, msg);
    }

    public void setCarrierOmacpFqdn(String fqdn, Message msg) {
        sendMessengerRequest(fqdn, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CARRIER_OMACP_FQDN, msg);
    }

    public void readEfsItem(int id, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_READ_EFS_ITEM, msg);
    }

    public void writeEfsItem(int id, byte[] data, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_WRITE_EFS_ITEM, msg);
    }

    public void deleteEfsItem(int id, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_DELETE_EFS_ITEM, msg);
    }

    public void getServingCellInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SERVING_CELL_INFO, msg);
    }

    public void setAsdivFixPosition(int rat, int position, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(position), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ASDIV_FIX_POSITION, msg);
    }

    public void getAsdivFixPosition(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ASDIV_FIX_POSITION, msg);
    }

    public void getAsdivStates(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ASDIV_STATES, msg);
    }

    public void setAclState(byte state, Message msg) {
        sendMessengerRequest(Byte.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ACL_STATE, msg);
    }

    public void getNrSupport(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR_SUPPORT, msg);
    }

    public void setGsmPclPwr(int band, int pcl, Message msg) {
        sendMessengerRequest(Integer.valueOf(band), Integer.valueOf(pcl), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_GSM_PCL_PWR, msg);
    }

    public void getGsmPclPwr(int band, Message msg) {
        sendMessengerRequest(Integer.valueOf(band), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_GSM_PCL_PWR, msg);
    }

    public void getOperationMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_OPERATION_MODE, msg);
    }

    public void restoreNvBackup(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_RESTORE_NV_BACKUP, msg);
    }

    public void backupNvBackup(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_BACKUP_NV_BACKUP, msg);
    }

    public void getNvBackupStat(byte type, Message msg) {
        sendMessengerRequest(Byte.valueOf(type), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NV_BACKUP_STAT, msg);
    }

    public void setNvRestoreState(byte value, Message msg) {
        sendMessengerRequest(Byte.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NV_RESOTRE_STATE, msg);
    }

    public void restoreNvBackupAllowed(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_RESTORE_NV_BACKUP_ALLOWED, msg);
    }

    public void setSarEvent(int eventId, boolean state, Message msg) {
        sendMessengerRequest(Integer.valueOf(eventId), Boolean.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_EVENT, msg);
    }

    public void getSarEvent(int eventId, Message msg) {
        sendMessengerRequest(Integer.valueOf(eventId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SAR_EVENT, msg);
    }

    public void getTxAdc(RfTxAdcInfo s, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", s.radioTech);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, s.band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, s.bandwidth);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, s.ulChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, s.dlChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, s.dbm);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, s.ant);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, s.subband);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, s.paIndex);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_TX_ADC);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void getBand(int nwType, Message msg) {
        sendMessengerRequest(Integer.valueOf(nwType), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_BAND, msg);
    }

    public void getAntId(int pathId, int nwType, Message msg) {
        sendMessengerRequest(Integer.valueOf(pathId), Integer.valueOf(nwType), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ANT_ID, msg);
    }

    public void testQlinkBler(int proc, Message msg) {
        sendMessengerRequest(Integer.valueOf(proc), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TEST_QLINK_BLER, msg);
    }

    public void testQlinkPing(int proc, Message msg) {
        sendMessengerRequest(Integer.valueOf(proc), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TEST_QLINK_PING, msg);
    }

    public void testQlinkSlaveId(int proc, Message msg) {
        sendMessengerRequest(Integer.valueOf(proc), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TEST_QLINK_SLAVE_ID, msg);
    }

    public void setOperationMode(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_OPERATION_MODE, msg);
    }

    public void setAtcTableInit(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ATC_TABLE_INIT, msg);
    }

    public void setRfTxInfo(SubsysRadioTxInfo sTxInfo, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", sTxInfo.radioTech);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, sTxInfo.band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, sTxInfo.bandwidth);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, sTxInfo.ulChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, sTxInfo.dlChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, sTxInfo.dbm);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, sTxInfo.onOff);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, sTxInfo.ant);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, sTxInfo.startRb);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT9, sTxInfo.rbNumber);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT10, sTxInfo.subband);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT11, sTxInfo.paIndex);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT12, sTxInfo.dutycycle);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT13, sTxInfo.waveform);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT14, sTxInfo.modulation);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT15, sTxInfo.scs);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RF_TX_INFO);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setRfTxInfo2(SubsysRadioTxInfo2 sTxInfo, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", sTxInfo.radioTech);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, sTxInfo.band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, sTxInfo.bandwidth);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, sTxInfo.ulChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, sTxInfo.dlChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, sTxInfo.dbm);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, sTxInfo.onOff);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, sTxInfo.ant);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, sTxInfo.startRb);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT9, sTxInfo.rbNumber);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT10, sTxInfo.subband);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT11, sTxInfo.paIndex);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT12, sTxInfo.dutycycle);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT13, sTxInfo.waveform);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT14, sTxInfo.modulation);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT15, sTxInfo.scs);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT16, sTxInfo.txRoute);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT17, sTxInfo.txState);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT18, sTxInfo.rxState);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT19, sTxInfo.txParam1);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT20, sTxInfo.txParam2);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT21, sTxInfo.txParam3);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT22, sTxInfo.txParam4);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT23, sTxInfo.txParam5);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RF_TX_INFO_2);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void configPaIcqData(RfCfgPaInfo sCfgPaInfo, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", sCfgPaInfo.onOff);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, sCfgPaInfo.techType);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, sCfgPaInfo.band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, sCfgPaInfo.rfMode);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, sCfgPaInfo.regAddr0);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, sCfgPaInfo.regAddr1);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, sCfgPaInfo.regAddr2);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, sCfgPaInfo.addr0Range0);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, sCfgPaInfo.addr0Range1);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT9, sCfgPaInfo.addr0Range2);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT10, sCfgPaInfo.addr0Range3);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT11, sCfgPaInfo.addr1Range0);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT12, sCfgPaInfo.addr1Range1);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT13, sCfgPaInfo.addr1Range2);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT14, sCfgPaInfo.addr1Range3);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT15, sCfgPaInfo.addr2Range0);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT16, sCfgPaInfo.addr2Range1);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT17, sCfgPaInfo.addr2Range2);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT18, sCfgPaInfo.addr2Range3);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CONFIG_PA_ICQ_DATA);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void triggerModemCrash(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TRIGGER_MODEM_CRASH, msg);
    }

    public void setRfDebugMask(int mask, Message msg) {
        sendMessengerRequest(Integer.valueOf(mask), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RF_DEBUG_MASK, msg);
    }

    public void setRxChainsNumber(int num, Message msg) {
        sendMessengerRequest(Integer.valueOf(num), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RX_CHAINS_NUMBER, msg);
    }

    public void sendDciSyncReqAndRsp(byte[] reqBuf, int reqLen, int rspLen, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putByteArray("keyByteArray", reqBuf);
                bundle.putInt("keyInt", reqLen);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, rspLen);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SEND_DCI_SYNC_REQ_AND_RSP);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void getBandsTxNum(int rfPathTech, int uiBand, int subband, Message msg) {
        sendMessengerRequest(Integer.valueOf(rfPathTech), Integer.valueOf(uiBand), Integer.valueOf(subband), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_BANDS_TX_NUM, msg);
    }

    public void configGsmTimingData(int band, int isTx, int[] rfcStart, int[] rfcStop, int[] nvData, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, isTx);
                bundle.putIntArray("keyIntArray", rfcStart);
                bundle.putIntArray(MessengerConstants.PARAMETER_KEY_INT_ARRAY1, rfcStop);
                bundle.putIntArray(MessengerConstants.PARAMETER_KEY_INT_ARRAY2, nvData);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CONFIG_GSM_TIMING_DATA);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "getServerMessenger error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setCalibrationState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CALIBRATION_STATE, msg);
    }

    public void initRfPath(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_INIT_RF_PATH, msg);
    }

    public void lockCellAndBand(int rat, int arfcn, int pci, int scs, int band, int enableGsm1900, int lockMode, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(arfcn), Integer.valueOf(pci), Integer.valueOf(scs), Integer.valueOf(band), Integer.valueOf(enableGsm1900), Integer.valueOf(lockMode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_LOCK_CELL_AND_BAND, msg);
    }

    public void unlockCellAndBand(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UNLOCK_CELL_AND_BAND, msg);
    }

    public void unlockAllCellAndBand(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UNLOCK_ALL_CELL_AND_BAND, msg);
    }

    public void setTasForceIdxByRat(int mode, int rat, int antennaIdx, int nvramWrite, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), Integer.valueOf(rat), Integer.valueOf(antennaIdx), Integer.valueOf(nvramWrite), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_TAS_FORCE_IDX_BY_RAT, msg);
    }

    public void setMaxTxPower(int rat, int band, int offset, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(band), Integer.valueOf(offset), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MAX_TX_POWER, msg);
    }

    public void initPaAgingTest(int mask, Message msg) {
        sendMessengerRequest(Integer.valueOf(mask), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_INIT_PA_AGING_TEST, msg);
    }

    public void requireModemReboot(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_REQUIRE_MODEM_REBOOT, msg);
    }

    public void setFilterArfcn(short arfcn, Message msg) {
        sendMessengerRequest(Short.valueOf(arfcn), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_FILTER_ARFCN, msg);
    }

    public void clearFilterArfcn(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CLEAR_FILTER_ARFCN, msg);
    }

    public void setSarState(int source, int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(source), Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_STATE, msg);
    }

    public void setSarControlState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_CONTROL_STATE, msg);
    }

    public void setSarDsiState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_DSI_STATE, msg);
    }

    public void getSarDsiState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SAR_DSI_STATE, msg);
    }

    public void setSarRegionCode(int code, Message msg) {
        sendMessengerRequest(Integer.valueOf(code), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_REGION_CODE, msg);
    }

    public void getSarRegionCode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SAR_REGION_CODE, msg);
    }

    public void setRtSarMode(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RT_SAR_MODE, msg);
    }

    public void getSarSnsData(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SAR_SNS_DATA, msg);
    }

    public void getNr5gBler(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR5G_BLER, msg);
    }

    public void setDiagnoseConfig(int type, int[] config, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), config, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DIAGNOSE_CONFIG, msg);
    }

    public void registerNr5gStatsEvent(byte on, Message msg) {
        sendMessengerRequest(Byte.valueOf(on), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_REGISTER_NR5G_STATS_EVENT, msg);
    }

    public void setAntForceStateByRat(int rat, int enable, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ANT_FORCE_STATE_BY_RAT, msg);
    }

    public void getAntForceStateByRat(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ANT_FORCE_STATE_BY_RAT, msg);
    }

    public void setAntMaxPower(byte antId, Message msg) {
        sendMessengerRequest(Byte.valueOf(antId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ANT_MAX_POWER, msg);
    }

    public void getPhySlotState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_PHY_SLOT_STATE, msg);
    }

    public void setRxChainConfig(byte ccIndex, Message msg) {
        sendMessengerRequest(Byte.valueOf(ccIndex), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RX_CHAIN_CONFIG, msg);
    }

    public void cleanRxChainConfig(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CLEAN_RX_CHAIN_CONFIG, msg);
    }

    public void getTxRxInfo(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_TX_RX_INFO, msg);
    }

    public void connectSarSensor(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CONNECT_SAR_SENSOR, msg);
    }

    public void disconnectSarSensor(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_DISCONNECT_SAR_SENSOR, msg);
    }

    public void setSarSensorChannel(int channel, Message msg) {
        sendMessengerRequest(Integer.valueOf(channel), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SAR_SENSOR_CHANNEL, msg);
    }

    public void getSimTrayStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIM_TRAY_STATUS, msg);
    }

    public void getGpioStatus(int id, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_GPIO_STATUS, msg);
    }

    public void setUimPowerStatus(byte value, Message msg) {
        sendMessengerRequest(Byte.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_UIM_POWER_STATUS, msg);
    }

    public void getSimCardType(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIM_CARD_TYPE, msg);
    }

    public void setSimPath(int value, Message msg) {
        sendMessengerRequest(Integer.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIM_PATH, msg);
    }

    public void getSimPath(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIM_PATH, msg);
    }

    public void setBarCell(int[] params, Message msg) {
        sendMessengerRequest(params, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_BAR_CELL, msg);
    }

    public void setCapability(byte value, Message msg) {
        sendMessengerRequest(Byte.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CAPABILITY, msg);
    }

    public void getCapability(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CAPABILITY, msg);
    }

    public void setNrBandPrefer(int bandPreferType, byte[] preferredBands, Message msg) {
        sendMessengerRequest(Integer.valueOf(bandPreferType), preferredBands, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NR_BAND_PREFER, msg);
    }

    public void getNrBandPrefer(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR_BAND_PREFER, msg);
    }

    public void getNrBandPrefer(int bandType, Message msg) {
        sendMessengerRequest(Integer.valueOf(bandType), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR_NSA_SA_BAND_PREFER, msg);
    }

    public void setRxDiversity(int rat, byte mask, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Byte.valueOf(mask), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RX_DIVERSITY, msg);
    }

    public List<DlCarrierLog> getEchoLocateDlCarrierLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getEchoLocateDlCarrierLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public void setWfcMDN(String wfcMDN, Message msg) {
        sendMessengerRequest(wfcMDN, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_WFC_MDN, msg);
    }

    public void getSimlockFuseStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_FUSE_STATUS, msg);
    }

    public void getSimlockRsuMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_RSU_MODE, msg);
    }

    public void getSimlockLockStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_LOCK_STATUS, msg);
    }

    public void getSimlockCategoryData(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIMLOCK_CATEGORY_DATA, msg);
    }

    public List<UlCarrierLog> getEchoLocateUlCarrierLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getEchoLocateUlCarrierLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public RrcLog getRrcLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getRrcLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public NetworkLog getEchoLocateNetworkLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getEchoLocateNetworkLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public SettingsLog getEchoLocateSettingsLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getEchoLocateSettingsLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public UiLog getEchoLocateUiLog() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getEchoLocateUiLog();
        } catch (RemoteException e) {
            return null;
        }
    }

    public void getLtePowerClass(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_LTE_POWER_CLASS, msg);
    }

    public void getCABandCombo(int plmn, Message msg) {
        sendMessengerRequest(Integer.valueOf(plmn), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CA_BAND_COMBO, msg);
    }

    public void getNasSysInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NAS_SYS_INFO, msg);
    }

    public void setCABandCombo(int plmn, byte caVaild, byte[] caInfo, Message msg) {
        sendMessengerRequest(Integer.valueOf(plmn), Byte.valueOf(caVaild), caInfo, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CA_BAND_COMBO, msg);
    }

    public void getSystemSelectionPreference(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SYSTEM_SELECTION_PREFERENCE, msg);
    }

    public void getRfBandInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_RF_BAND_INFO, msg);
    }

    public void getVoiceConfig(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_VOICE_CONFIG, msg);
    }

    public void getCallInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CALL_INFO, msg);
    }

    public void setUltimateFiveGExperienceMode(byte mode, Message msg) {
        sendMessengerRequest(Byte.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ULTIMATE_FIVE_G_EXPERIENCE_MODE, msg);
    }

    public void enableEndc(byte enable, Message msg) {
        sendMessengerRequest(Byte.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_ENABLE_ENDC, msg);
    }

    public void deprioritizeNr(byte deprioritization, Message msg) {
        sendMessengerRequest(Byte.valueOf(deprioritization), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_DEPRIORITIZE_NR, msg);
    }

    public void setOosLpmCfg(byte[] data, Message msg) {
        sendMessengerRequest(data, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_OOS_LPM_CFG, msg);
    }

    public void setVoiceRoaming(byte domestic, byte international, Message msg) {
        sendMessengerRequest(Byte.valueOf(domestic), Byte.valueOf(international), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_VOICE_ROAMING, msg);
    }

    public void getNr5gFullVoiceSupport(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR5G_FULL_VOICE_SUPPORT, msg);
    }

    public int getSyncNr5gFullVoiceSupport() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return -1;
            }
            return radio.getSyncNr5gFullVoiceSupport();
        } catch (RemoteException e) {
            return -1;
        }
    }

    public void setNr5gFullVoiceSupport(byte voiceSupport, Message msg) {
        sendMessengerRequest(Byte.valueOf(voiceSupport), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NR5G_FULL_VOICE_SUPPORT, msg);
    }

    public void setRatAcqOrder(int order, Message msg) {
        sendMessengerRequest(Integer.valueOf(order), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RAT_ACQ_ORDER, msg);
    }

    public void registerImsRtpStateNotification(Handler handler, int what) {
        registerRadioEvent(12, handler, what);
    }

    public void unregisterImsRtpStateNotification(Handler handler) {
        unregisterRadioEvent(12, handler);
    }

    public void registerImsMessageNotification(Handler handler, int what) {
        registerRadioEvent(13, handler, what);
    }

    public void unregisterImsMessageNotification(Handler handler) {
        unregisterRadioEvent(13, handler);
    }

    public void resetModemConfig(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_RESET_MODEM_CONFIG, msg);
    }

    public void setPdcDeactivate(int subId, Message msg) {
        sendMessengerRequest(Integer.valueOf(subId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_PDC_DEACTIVATE, msg);
    }

    public void setPdcActivate(int subId, Message msg) {
        sendMessengerRequest(Integer.valueOf(subId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_PDC_ACTIVATE, msg);
    }

    public void getImsPolMgrApn(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_IMS_POL_MGR_APN, msg);
    }

    public void getImsProfileList(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_IMS_PROFILE_LIST, msg);
    }

    public void getImsProfileApn(byte profileIndex, Message msg) {
        sendMessengerRequest(Byte.valueOf(profileIndex), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_IMS_PROFILE_APN, msg);
    }

    public boolean isImsUssdEnabled(int slotId) {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return false;
            }
            return radio.isImsUssdEnabled(slotId);
        } catch (RemoteException e) {
            return false;
        }
    }

    public void getModemHeapList(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_HEAP_LIST, msg);
    }

    public void getModemHeapInfo(String heapName, Message msg) {
        sendMessengerRequest(heapName, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_HEAP_INFO, msg);
    }

    public void setMotionConfig(int[] params, Message msg) {
        sendMessengerRequest(params, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MOTION_CONFIG, msg);
    }

    public void getMotionState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MOTION_STATE, msg);
    }

    public void getDiagPktVersionMismatchDb(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_DIAG_PKT_VERSION_MISMATCH_DB, msg);
    }

    public void getNrServingCellInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NR_SERVING_CELL_INFO, msg);
    }

    public void getModemBasebandVersion(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_BASEBAND_VERSION, msg);
    }

    public void getModemdumpType(byte type, Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_DUMP_TYPE, msg);
    }

    public void setComboRfTxInfo(SubsysRadioTxInfo[] combo, Message msg) {
        sendMessengerRequest(combo, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_COMBO_RF_TX_INFO, msg);
    }

    public void configCollectionDataPolicy(int[] params, Message msg) {
        sendMessengerRequest(params, RadioMessengerConstants.RADIO_MESSENGER_REG_ID_CYBERSENSE_CONFIG_POLICY, msg);
    }

    public void getRRCStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_RRC_STATUS, msg);
    }

    public void setCaStatus(int rat, boolean state, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Boolean.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CA_STATUS, msg);
    }

    public void getCaStatus(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CA_STATUS, msg);
    }

    public void deactiveDataControl(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_DEACITVE_DATA_CALL_CONTROL, msg);
    }

    public void setServiceMode(int mode_type, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode_type), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SERVICE_MODE, msg);
    }

    public void getServiceMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SERVICE_MODE, msg);
    }

    public void setCentricMode(int centric_type, Message msg) {
        sendMessengerRequest(Integer.valueOf(centric_type), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CENTRIC_MODE, msg);
    }

    public void getCentricMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CENTRIC_MODE, msg);
    }

    public void setRadioMode(int newMode, Message msg) {
        sendMessengerRequest(Integer.valueOf(newMode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RADIO_MODE, msg);
    }

    public void getRadioMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_RADIO_MODE, msg);
    }

    public void setGCFState(int newState, Message msg) {
        sendMessengerRequest(Integer.valueOf(newState), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_G_C_F_STATE, msg);
    }

    public void getGCFState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_G_C_F_STATE, msg);
    }

    public void setBandPrefer(int rat, byte[] preferredBands, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), preferredBands, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_BAND_PREFER, msg);
    }

    public void getBandPrefer(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_BAND_PREFER, msg);
    }

    public void clearStoredFrequency(int rat, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_CLEAR_STORED_FREQUENCY, msg);
    }

    public void getVolteState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_VOLTE_STATE, msg);
    }

    public void setVolteState(boolean status, Message msg) {
        sendMessengerRequest(Boolean.valueOf(status), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_VOLTE_STATE, msg);
    }

    public String getCarrierConfigVersion() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getCarrierConfigVersion();
        } catch (RemoteException e) {
            return null;
        }
    }

    public Map<String, String> getCarrierSa5gBandConfig() {
        try {
            ISubsysRadio radio = getRadioService();
            if (radio == null) {
                return null;
            }
            return radio.getCarrierSa5gBandConfig();
        } catch (RemoteException e) {
            return null;
        }
    }

    public void setDeviceIdleMode(byte mode, Message msg) {
        sendMessengerRequest(Byte.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DEVICE_IDLE_MODE, msg);
    }

    public void setDeviceDeepSleep(byte state, Message msg) {
        sendMessengerRequest(Byte.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DEVICE_DEEP_SLEEP, msg);
    }

    public void setGameSpaceMode(byte mode, Message msg) {
        sendMessengerRequest(Byte.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_GAME_SPACE_MODE, msg);
    }

    public void setIgnorePsPaging(byte enable, Message msg) {
        sendMessengerRequest(Byte.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_IGNORE_PS_PAGING, msg);
    }

    public void getEfsSpaceInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_EFS_SPACE_INFO, msg);
    }

    public void getSimHotswapStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SIM_HOTSWAP_STATUS, msg);
    }

    public void getRfBandwidthInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_RF_BANDWIDTH_INFO, msg);
    }

    public void setMipiOscFreqHopState(int state, int displayMappingIdx, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), Integer.valueOf(displayMappingIdx), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MIPI_OSC_FREQ_HOP_STATE, msg);
    }

    public void setFastDormancyTimer(int index, int timer, Message msg) {
        sendMessengerRequest(Integer.valueOf(index), Integer.valueOf(timer), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_FAST_DORMANCY_TIMER, msg);
    }

    public void sendFastDormancy(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SEND_FAST_DORMANCY, msg);
    }

    public void queryFastDormancyMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_QUERY_FAST_DORMANCY_MODE, msg);
    }

    public void queryLegacyFastDormancyMode(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_QUERY_LEGACY_FAST_DORMANCY_MODE, msg);
    }

    public void setPSConformanceMode(int mode, int fdState, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), Integer.valueOf(fdState), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_P_S_CONFORMANCE_MODE, msg);
    }

    public void setMdmFeature(byte[] mdmFeature, Message msg) {
        sendMessengerRequest(mdmFeature, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MDM_FEATURE, msg);
    }

    public void setHSTConfig(int modeType, int rsrpThreshold, int sinrThreshold, Message msg) {
        sendMessengerRequest(Integer.valueOf(modeType), Integer.valueOf(rsrpThreshold), Integer.valueOf(sinrThreshold), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_HST_CONFIG, msg);
    }

    public void triggerNetworkSearch(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TRIGGER_NETWORK_SEARCH, msg);
    }

    public void readSingleSimArray(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_READ_SINGLE_SIM_ARRAY, msg);
    }

    public void setNecReportPeriod(long period, Message msg) {
        sendMessengerRequest(Long.valueOf(period), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NEC_REPORT_PERIOD, msg);
    }

    public void setNecConfig(int moduleId, byte[] evtId, byte enabled, Message msg) {
        sendMessengerRequest(Integer.valueOf(moduleId), evtId, Byte.valueOf(enabled), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NEC_CONFIG, msg);
    }

    public void getNecData(int moduleId, byte[] evtId, Message msg) {
        sendMessengerRequest(Integer.valueOf(moduleId), evtId, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NEC_DATA, msg);
    }

    public void getCalibrationStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_CALIBRATION_STATUS, msg);
    }

    public void trigerMbnUpdate(int isTestFlag, Message msg) {
        sendMessengerRequest(Integer.valueOf(isTestFlag), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_TRIGER_MBN_UPDATE, msg);
    }

    public void getModemRadioLinkInfo(int slotId, Message msg) {
        sendMessengerRequest(Integer.valueOf(slotId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_RADIO_LINK_INFO, msg);
    }

    public void setSyncWithAp(int syncFlag, Message msg) {
        sendMessengerRequest(Integer.valueOf(syncFlag), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SYNC_WITH_AP, msg);
    }

    public void setBarCellOpt(int rat, int pci, int earfcn, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("slotId", this.mSlotId);
                bundle.putInt("keyInt", rat);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, pci);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, earfcn);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_BAR_CELL_OPT);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "setBarCellOpt error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void getTxAntenna(int rfPathTech, int uiBand, int subband, int paIndex, Message msg) {
        sendMessengerRequest(Integer.valueOf(rfPathTech), Integer.valueOf(uiBand), Integer.valueOf(subband), Integer.valueOf(paIndex), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_TX_ANTENNA, msg);
    }

    public void getTxCarkit(int rfPathTech, int uiBand, int subband, int paIndex, Message msg) {
        sendMessengerRequest(Integer.valueOf(rfPathTech), Integer.valueOf(uiBand), Integer.valueOf(subband), Integer.valueOf(paIndex), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_TX_CARKIT, msg);
    }

    public void getHwid(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_HWID, msg);
    }

    public void setRfTxPower(SubsysRadioTxInfo sTxInfo, Message msg) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("keyInt", sTxInfo.radioTech);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, sTxInfo.band);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, sTxInfo.bandwidth);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, sTxInfo.ulChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, sTxInfo.dlChannel);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, sTxInfo.dbm);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, sTxInfo.onOff);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, sTxInfo.ant);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, sTxInfo.startRb);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT9, sTxInfo.rbNumber);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT10, sTxInfo.subband);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT11, sTxInfo.paIndex);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT12, sTxInfo.dutycycle);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT13, sTxInfo.waveform);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT14, sTxInfo.modulation);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT15, sTxInfo.scs);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_RF_TX_POWER);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "setRfTxPower error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void performPlmnUnblock(RadioPlmnBlockInfo unblockInfo, Message msg) {
        sendMessengerRequest(unblockInfo, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_PLMN_UNBLOCK, msg);
    }

    public void performPlmnBlock(RadioPlmnBlockInfo blockInfo, Message msg) {
        sendMessengerRequest(blockInfo, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_PLMN_BLOCK, msg);
    }

    public void setSidoIndConfig(int[] params, Message msg) {
        sendMessengerRequest(params, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIDO_CONFIG, msg);
    }

    public void registerSidoInd(Handler h, int what) {
        registerRadioEvent(23, h, what);
    }

    public void unregisterSidoInd(Handler h) {
        unregisterRadioEvent(23, h);
    }

    public void registerLinkLatencyInfoIndNotify(Handler handler, int what) {
        Log.d(LOG_TAG, "registerLinkLatencyInfoIndNotify enter");
        registerRadioEvent(31, handler, what);
    }

    public void unregisterLinkLatencyInfoIndNotify(Handler handler) {
        Log.d(LOG_TAG, "unregisterLinkLatencyInfoIndNotify enter");
        unregisterRadioEvent(31, handler);
    }

    public void performLteAcqScanDuringLte(byte value, Message msg) {
        Log.d(LOG_TAG, "performLteAcqScanDuringLte " + ((int) value));
        sendMessengerRequest(Byte.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_LTE_ACQ_SCAN_DURING_LTE, msg);
    }

    public void setSaPriority(boolean state, boolean fastRedirection, Message msg) {
        sendMessengerRequest(Boolean.valueOf(state), Boolean.valueOf(fastRedirection), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SA_PRIORITY, msg);
    }

    public void triggerElevRevovery(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_ELEV_RECOVERY, msg);
    }

    public void setPowerSavingState(RadioPowerSavingInfo stateInfo, Message msg) {
        Log.d(LOG_TAG, "setPowerSavingState");
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            Messenger server = getServerMessenger();
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", this.mSubId);
                bundle.putInt("keyInt", stateInfo.cgType);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT1, stateInfo.uaiType);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT2, stateInfo.op);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT3, stateInfo.uaiDl);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT4, stateInfo.uaiUl);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT5, stateInfo.delay);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT6, stateInfo.prohibitTimer);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT7, stateInfo.uaiCount);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT8, stateInfo.uaiGap);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_INT9, stateInfo.joinGap);
                Message remoteMsg = target.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_POWER_SAVING_STATE);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                Log.e(LOG_TAG, "setRfTxPower error");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setSimPower(boolean state, Message msg) {
        sendMessengerRequest(Boolean.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIM_POWER, msg);
    }

    public void setDataStallParam(QmsDataStallParam param, Message msg) {
        sendMessengerRequest(param, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DATA_STALL_PARAM, msg);
    }

    public void setNfList(int size, QmsNfList list, Message msg) {
        sendMessengerRequest(Integer.valueOf(size), list, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NF_LIST, msg);
    }

    public void getNfList(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NF_LIST, msg);
    }

    public void setL2nrSelection(boolean state, Message msg) {
        sendMessengerRequest(Boolean.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_L_SELECTION, msg);
    }

    public void setLteDubiousCell(int size, QmsDubCellInfo[] cell, Message msg) {
        sendMessengerRequest(Integer.valueOf(size), cell, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_LTE_DUBIOUS_CELL, msg);
    }

    public void setNrDubiousCell(int size, int[] scs, QmsDubCellInfo[] cell, Message msg) {
        sendMessengerRequest(Integer.valueOf(size), scs, cell, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NR_DUBIOUS_CELL, msg);
    }

    public void performLteAcqScan(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_LTE_ACQ_SCAN, msg);
    }

    public void plmnRatSelection(RadioPlmnRatInfo sPlmnRatInfo, int[] ratOrder, Message msg) {
        sendMessengerRequest(sPlmnRatInfo, ratOrder, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PLMN_RAT_SELECTION, msg);
    }

    public void setImsRegTimer(int timer, Message msg) {
        sendMessengerRequest(Integer.valueOf(timer), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_IMS_REG_TIMER, msg);
    }

    public void performBgSearch(int cmdType, int searchType, Message msg) {
        sendMessengerRequest(Integer.valueOf(cmdType), Integer.valueOf(searchType), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_BG_SEARCH, msg);
    }

    public void clearForbiddenTai(RadioForbiddenTaiInfo taiInfo, Message msg) {
        sendMessengerRequest(taiInfo, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_LTE_CLEAR_FORBIDDEN_TAI, msg);
    }

    public void setMsimSubModePref(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MSIM_SUB_MODE_PREF, msg);
    }

    public void getMsimSubModeState(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MSIM_SUB_MODE_STATE, msg);
    }

    public void setSimTag(byte simTag, Message msg) {
        sendMessengerRequest(Byte.valueOf(simTag), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SIM_TAG, msg);
    }

    public void setQosReportPeriod(long period, Message msg) {
        sendMessengerRequest(Long.valueOf(period), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_QOS_REPORT_PERIOD, msg);
    }

    public void setQosConfig(byte enabled, byte[] config, Message msg) {
        sendMessengerRequest(Byte.valueOf(enabled), config, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_QOS_CONFIG, msg);
    }

    public void getQosData(int qosEvtId, Message msg) {
        sendMessengerRequest(Integer.valueOf(qosEvtId), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_QOS_DATA, msg);
    }

    public void setHyperUplinkMode(int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_HYPER_UPLINK_MODE, msg);
    }

    public void enableDsdaPrefer(boolean enable, Message msg) {
        sendMessengerRequest(Boolean.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_ENABLE_DSDA_PREFERE, msg);
    }

    public void getNvramData(int index, int size, Message msg) {
        sendMessengerRequest(Integer.valueOf(index), Integer.valueOf(size), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NVRAMDATA, msg);
    }

    public void getSwtpStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SWTP_STATUS, msg);
    }

    public void setDsdaPreferCustThresh(int rat, int rsrpTh, int rsrqTh, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(rsrpTh), Integer.valueOf(rsrqTh), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DSDA_PREFER_CONFIG, msg);
    }

    public void enableIdc(int rat, boolean enable, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Boolean.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_ENABLE_IDC, msg);
    }

    public void setIdcOffset(int rat, int srvRsrpTh, RadioIdcOffsetConfig[] idcOffsetCfgs, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(srvRsrpTh), idcOffsetCfgs, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_IDC_OFFSET, msg);
    }

    public void setNrLtePreferRatRsrpThresh(int nrGoodRsrpTh, int nrBadRsrpTh, int lteRsrpTh, Message msg) {
        sendMessengerRequest(Integer.valueOf(nrGoodRsrpTh), Integer.valueOf(nrBadRsrpTh), Integer.valueOf(lteRsrpTh), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_NR_LTE_PREFER_RAT_RSRP_THRESH, msg);
    }

    public void setIratPingpongBarSetting(int cellBarTime, int cellMonitorPeriod, int hitCountTh, Message msg) {
        sendMessengerRequest(Integer.valueOf(cellBarTime), Integer.valueOf(cellMonitorPeriod), Integer.valueOf(hitCountTh), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_IRAT_PINGPONG_BAR_SETTING, msg);
    }

    public void set4g5PingpongDetectThresh(int rrcState, RadioPingpong4g5DetectConfig detectCfg, Message msg) {
        sendMessengerRequest(Integer.valueOf(rrcState), detectCfg, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_4G5_PINGPONG_DETECT_THRESH, msg);
    }

    public void getLteCellInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_LTE_CELL_INFO, msg);
    }

    public void getNrcaInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NRCA_INFO, msg);
    }

    public void updateDcdcSleepState(int id, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UPDATE_DCDC_SLEEP_STATE, msg);
    }

    public void setMicroMotionState(int microMotionState, int multiplier, Message msg) {
        sendMessengerRequest(Integer.valueOf(microMotionState), Integer.valueOf(multiplier), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MICRO_MOTION_STATE, msg);
    }

    public void setOosCfg(RadioOosCfgInfo oosCfg, Message msg) {
        sendMessengerRequest(oosCfg, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_OOS_CFG, msg);
    }

    public void setQrxlvminCfg(RadioQrxlvminCfgInfo qrxlvminCfg, Message msg) {
        sendMessengerRequest(qrxlvminCfg, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_QRXLEVMIN_CFG, msg);
    }

    public void setArrearageCfg(RadioArrearageCfgInfo info, Message msg) {
        sendMessengerRequest(info, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ARREARAGE_CFG, msg);
    }

    public void setBackgroundSearch(int rat, boolean sibEnable, boolean ratEnable, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Boolean.valueOf(sibEnable), Boolean.valueOf(ratEnable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_BACKGROUND_SEARCH, msg);
    }

    public void sendDeviceStateExt(int deviceStateExt, Message msg) {
        sendMessengerRequest(Integer.valueOf(deviceStateExt), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DEVICE_STATE_EXT, msg);
    }

    public void getServingCellularCellInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SERVING_CELLULAR_CELL_INFO, msg);
    }

    public void startMetricsCollect(int id, int[] mask, int[] bitMask, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), mask, bitMask, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_START_METRICS_COLLECT, msg);
    }

    public void stopMetricsCollect(int id, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_STOP_METRICS_COLLECT, msg);
    }

    public void getMetricsData(int id, int subPolicy, int[] mask, int[] bitMask, Message msg) {
        sendMessengerRequest(Integer.valueOf(id), Integer.valueOf(subPolicy), mask, bitMask, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_METRICS_DATA, msg);
    }

    public void setRedirectOptSetting(int fromRat, int toRat, int state, int cnt, int period, int reserve, Message msg) {
        sendMessengerRequest(Integer.valueOf(fromRat), Integer.valueOf(toRat), Integer.valueOf(state), Integer.valueOf(cnt), Integer.valueOf(period), Integer.valueOf(reserve), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_REDIRECT_OPT_SETTING, msg);
    }

    public void setAttachPriority(int dds, int rat, int state, int priority, int reserve, Message msg) {
        sendMessengerRequest(Integer.valueOf(dds), Integer.valueOf(rat), Integer.valueOf(state), Integer.valueOf(priority), Integer.valueOf(reserve), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ATTACH_PRIORITY, msg);
    }

    public void setPingpongBarSetting(int type, int barTime, int period, int hitCnt, int reserve, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), Integer.valueOf(barTime), Integer.valueOf(period), Integer.valueOf(hitCnt), Integer.valueOf(reserve), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_PINGPONG_BAR_SETTING, msg);
    }

    public void performRetHighRat(int rat, int reserve, Message msg) {
        sendMessengerRequest(Integer.valueOf(rat), Integer.valueOf(reserve), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_PERFORM_RET_HIGH_RAT, msg);
    }

    public void setSceneMode(int scene, int mode, Message msg) {
        sendMessengerRequest(Integer.valueOf(scene), Integer.valueOf(mode), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_SCENE_MODE, msg);
    }

    public void setModemIndicationPolicy(RadioPolicyConfig[] policy, Message msg) {
        sendMessengerRequest(policy, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MODEM_INDICATION_PLOICY, msg);
    }

    public void getModemIndicationPolicy(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_MODEM_INDICATION_PLOICY, msg);
    }

    public void getIndicationReportRecords(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_INDICATION_REPORT_RECORDS, msg);
    }

    public void setPowerBoostState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_POWER_BOOST_STATE, msg);
    }

    public void setCiwlanUiSwitch(boolean enable, Message msg) {
        sendMessengerRequest(Boolean.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_CIWLAN_UI_SWITCH, msg);
    }

    public void getAtomData(int appId, int subPolicy, int[] mask, int[] bitMask, Message msg) {
        sendMessengerRequest(Integer.valueOf(appId), Integer.valueOf(subPolicy), mask, bitMask, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ATOM_DATA, msg);
    }

    public void getATCIStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ATCI_STATUS, msg);
    }

    public void enableATCIPort(boolean enable, Message msg) {
        sendMessengerRequest(Boolean.valueOf(enable), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_ENABLE_ATCI, msg);
    }

    public void registerForSceneChanged(int scene, Handler h, int what) {
        registerRadioEvent(scene, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_REGISTER_SCENE_EVENT, h, what);
    }

    public void unregisterForSceneChanged(int scene, Handler h) {
        unregisterRadioEvent(scene, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UNREGISTER_SCENE_EVENT, h);
    }

    public void getSceneState(int scene, Message msg) {
        sendMessengerRequest(Integer.valueOf(scene), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_SCENE_STATE, msg);
    }

    public void setAolState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_AOL_STATE, msg);
    }

    public void setMtplLimitState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_MTPL_LIMIT_STATE, msg);
    }

    public void setAntFixState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ANT_FIX_STATE, msg);
    }

    public void setAntBlockState(int state, Message msg) {
        sendMessengerRequest(Integer.valueOf(state), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_ANT_BLOCK_STATE, msg);
    }

    public void setVonrRollbackCfg(RadioVonrRollbackCfg info, Message msg) {
        sendMessengerRequest(info, RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_VONR_ROLLBACK_CFG, msg);
    }

    public void satelliteFirmwareDownLoad(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_START_RPC_AGE_DOWN_LOAD, msg);
    }

    public void getAllCellularCellInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_ALL_CELLULAR_CELL_INFO, msg);
    }
}
