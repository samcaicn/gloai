package com.oplus.telephony;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.oplus.internal.ClientMessengerHelper;
import com.oplus.internal.telephony.RadioMessengerConstants;
import com.oplus.telephony.ISubsysRadio;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class TelecomAIManager {
    private static final String LOG_TAG = "TelecomAIManager";
    private static final String SERVICE_NAME = "ISubsysRadio";
    public static final int TAI_TYPE_BANDWIDTH = 3;
    public static final int TAI_TYPE_EXAMPLE = 1;
    public static final int TAI_TYPE_STUCK = 2;
    private static TelecomAIManager sInstance;
    private ClientMessengerHelper mClientMessengerHelper;
    private Context mContext;
    private int mSlotId;
    private int mSubId;

    private TelecomAIManager(Context context) {
        this.mContext = context;
        this.mClientMessengerHelper = new ClientMessengerHelper("ISubsysRadio");
        this.mSubId = -1;
        this.mSlotId = -1;
    }

    private TelecomAIManager(Context context, int subId, int slotId) {
        this.mContext = context;
        this.mClientMessengerHelper = new ClientMessengerHelper("ISubsysRadio");
        this.mSubId = subId;
        this.mSlotId = slotId;
    }

    public static TelecomAIManager getInstance(Context context) {
        TelecomAIManager telecomAIManager;
        synchronized (TelecomAIManager.class) {
            if (sInstance == null) {
                sInstance = new TelecomAIManager(context);
            }
            telecomAIManager = sInstance;
        }
        return telecomAIManager;
    }

    public static TelecomAIManager createForSubscriptionId(Context context, int subId) {
        return new TelecomAIManager(context, subId, -1);
    }

    public static TelecomAIManager createForSlotId(Context context, int slotId) {
        return new TelecomAIManager(context, -1, slotId);
    }

    private ISubsysRadio getRadioService() {
        IBinder b = ServiceManager.getService("ISubsysRadio");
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
        this.mClientMessengerHelper.registerSubsysServiceDownNotification("ISubsysRadio", handler, what);
    }

    public void unregisterSubsysServiceDownNotification(Handler handler) {
        this.mClientMessengerHelper.unregisterSubsysServiceDownNotification("ISubsysRadio", handler);
    }

    public void registerSubsysServiceUpNotification(Handler handler, int what) {
        this.mClientMessengerHelper.registerSubsysServiceUpNotification("ISubsysRadio", handler, what);
    }

    public void unregisterSubsysServiceUpNotification(Handler handler) {
        this.mClientMessengerHelper.unregisterSubsysServiceUpNotification("ISubsysRadio", handler);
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

    private void registerRadioEvent(int regId, Handler handler, int what) {
        ClientMessengerHelper.registerRadioEvent(regId, handler, what, this.mSubId, this.mSlotId, getServerMessenger());
    }

    private void unregisterRadioEvent(int regId, Handler handler) {
        ClientMessengerHelper.unregisterRadioEvent(regId, handler, this.mSubId, this.mSlotId, getServerMessenger());
    }

    public void registerWifiQoeChanged(Handler handler, int what) {
        registerRadioEvent(32, handler, what);
    }

    public void unregisterWifiQoeChanged(Handler handler, int what) {
        unregisterRadioEvent(32, handler);
    }

    public void getDataStuckStatus(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_DATA_STUCK_STATUS, msg);
    }

    public void setLabelStatus(int type, boolean status, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), Boolean.valueOf(status), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_LABEL_STATUS, msg);
    }

    public void setLabelDimension(int type, int count, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), Integer.valueOf(count), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_LABEL_DIMENSION, msg);
    }

    public void getLabelInfo(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_LABEL_INFO, msg);
    }

    public void setDataLabel(int type, int value, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), Integer.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_DATA_LABEL, msg);
    }

    public void submitDataLabel(int serialNo, boolean status, Message msg) {
        sendMessengerRequest(Integer.valueOf(serialNo), Boolean.valueOf(status), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SUBMIT_DATA_LABEL, msg);
    }

    public void getAutoLabelStatus(int type, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_AUTO_LABEL_STATUS, msg);
    }

    public void setAutoLabelStatus(int type, boolean value, Message msg) {
        sendMessengerRequest(Integer.valueOf(type), Boolean.valueOf(value), RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_SET_AUTO_LABEL_STATUS, msg);
    }

    public void getExampleInferenceResult(Message msg) {
        sendMessengerRequest("ExampleModel", RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_RUN_MODEL, msg);
    }

    public void getNetQoePredict(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NET_QOE_PREDICT, msg);
    }

    public void getNetQoePredictStat(Message msg) {
        sendMessengerRequest(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_GET_NET_QOE_PREDICT_STAT, msg);
    }
}
