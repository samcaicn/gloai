package com.oplus.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.oplus.internal.telephony.RadioMessengerConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class ClientMessengerHelper {
    private static final boolean DEBUG = true;
    private static final String TAG = "ClientMessengerHelper";
    private HashMap<String, SubsysServiceInfo> mServiceInfoMap = new HashMap<>();
    private SubsysDeathRecipient mSubsysDeathRecipient;

    public ClientMessengerHelper(String serviceName) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            IBinder serviceBinder = ServiceManager.getService(serviceName);
            this.mServiceInfoMap.put(serviceName, new SubsysServiceInfo(serviceBinder, new ArrayList(), new ArrayList(), false, false, false));
            this.mSubsysDeathRecipient = new SubsysDeathRecipient(serviceName);
        }
    }

    public void registerSubsysServiceDownNotification(String serviceName, Handler handler, int what) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("registerSubsysServiceDownNotification check service info error");
            return;
        }
        synchronized (this.mServiceInfoMap.get(serviceName).getServiceDownList()) {
            Iterator<Message> iterator = this.mServiceInfoMap.get(serviceName).getServiceDownList().iterator();
            while (iterator.hasNext()) {
                Message msg = iterator.next();
                if (msg.getTarget() == handler) {
                    logd("registerSubsysServiceDownNotification duplicate");
                    return;
                }
            }
            Message msg2 = handler.obtainMessage(what);
            this.mServiceInfoMap.get(serviceName).getServiceDownList().add(msg2);
            registerSubsysServiceDown(serviceName);
        }
    }

    public void unregisterSubsysServiceDownNotification(String serviceName, Handler handler) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("unregisterSubsysServiceDownNotification check service info error");
            return;
        }
        synchronized (this.mServiceInfoMap.get(serviceName).getServiceDownList()) {
            Iterator<Message> iterator = this.mServiceInfoMap.get(serviceName).getServiceDownList().iterator();
            while (iterator.hasNext()) {
                Message msg = iterator.next();
                if (msg.getTarget() == handler) {
                    iterator.remove();
                }
            }
            if (this.mServiceInfoMap.get(serviceName).getServiceDownList().size() == 0 && this.mServiceInfoMap.get(serviceName).isDeathRecipientRegister()) {
                unregisterDeathRecipient(serviceName);
                this.mServiceInfoMap.get(serviceName).setDeathRecipientRegister(false);
            }
        }
    }

    public void registerSubsysServiceUpNotification(String serviceName, Handler handler, int what) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("registerSubsysServiceUpNotification check service info error");
            return;
        }
        synchronized (this.mServiceInfoMap.get(serviceName).getServiceUpList()) {
            if (handler == null) {
                loge("registerSubsysServiceUpNotification check parameter error");
                return;
            }
            Iterator<Message> iterator = this.mServiceInfoMap.get(serviceName).getServiceUpList().iterator();
            while (iterator.hasNext()) {
                if (iterator.next().getTarget() == handler) {
                    logd("registerSubsysServiceUpNotification duplicate");
                    return;
                }
            }
            Message msg = handler.obtainMessage(what);
            this.mServiceInfoMap.get(serviceName).getServiceUpList().add(msg);
            if (this.mServiceInfoMap.get(serviceName).isSeviceReady()) {
                try {
                    Message reply = Message.obtain(msg);
                    reply.sendToTarget();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (!this.mServiceInfoMap.get(serviceName).isUpRecipientRegister()) {
                listenServiceUp(serviceName);
                this.mServiceInfoMap.get(serviceName).setUpRecipientRegister(DEBUG);
            }
        }
    }

    public void unregisterSubsysServiceUpNotification(String serviceName, Handler handler) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("unregisterSubsysServiceUpNotification check service info error");
            return;
        }
        synchronized (this.mServiceInfoMap.get(serviceName).getServiceUpList()) {
            if (handler == null) {
                loge("unregisterSubsysServiceUpNotification check parameter error");
                return;
            }
            Iterator<Message> iterator = this.mServiceInfoMap.get(serviceName).getServiceUpList().iterator();
            while (iterator.hasNext()) {
                Message msg = iterator.next();
                if (msg.getTarget() == handler) {
                    iterator.remove();
                }
            }
            if (this.mServiceInfoMap.get(serviceName).getServiceUpList().size() == 0 && this.mServiceInfoMap.get(serviceName).isUpRecipientRegister()) {
                this.mServiceInfoMap.get(serviceName).setUpRecipientRegister(false);
            }
        }
    }

    private boolean registerDeathRecipient(String serviceName) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("registerDeathRecipient check service info error");
            return false;
        }
        this.mServiceInfoMap.get(serviceName).setSeviceBinder(ServiceManager.getService(serviceName));
        if (this.mServiceInfoMap.get(serviceName).getSeviceBinder() != null) {
            try {
                logd("registerDeathRecipient linkToDeath");
                this.mServiceInfoMap.get(serviceName).getSeviceBinder().linkToDeath(this.mSubsysDeathRecipient, 0);
                return DEBUG;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private void unregisterDeathRecipient(String serviceName) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("unregisterDeathRecipient check service info error");
            return;
        }
        this.mServiceInfoMap.get(serviceName).setSeviceBinder(ServiceManager.getService(serviceName));
        if (this.mServiceInfoMap.get(serviceName).getSeviceBinder() != null) {
            try {
                logd("unregisterDeathRecipient unlinkToDeath");
                this.mServiceInfoMap.get(serviceName).getSeviceBinder().unlinkToDeath(this.mSubsysDeathRecipient, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerSubsysServiceDown(String serviceName) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("registerSubsysServiceDown check service info error");
            return;
        }
        synchronized (this.mServiceInfoMap.get(serviceName).getServiceDownList()) {
            if (!this.mServiceInfoMap.get(serviceName).isDeathRecipientRegister() && registerDeathRecipient(serviceName)) {
                this.mServiceInfoMap.get(serviceName).setDeathRecipientRegister(DEBUG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void listenServiceUp(final String serviceName) {
        if (!this.mServiceInfoMap.containsKey(serviceName)) {
            loge("listenServiceUp check service info error");
        } else {
            new Thread(new Runnable() { // from class: com.oplus.internal.ClientMessengerHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    ServiceManager.waitForService(serviceName);
                    synchronized (((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(serviceName)).getServiceUpList()) {
                        ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(serviceName)).setSeviceReady(ClientMessengerHelper.DEBUG);
                        for (int i = 0; i < ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(serviceName)).getServiceUpList().size(); i++) {
                            Message msg = Message.obtain((Message) ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(serviceName)).getServiceUpList().get(i));
                            try {
                                msg.sendToTarget();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    ClientMessengerHelper.this.registerSubsysServiceDown(serviceName);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public final class SubsysDeathRecipient implements IBinder.DeathRecipient {
        private String mServiceName;

        SubsysDeathRecipient(String serviceName) {
            this.mServiceName = serviceName;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            ClientMessengerHelper.logd("binderDied for " + this.mServiceName);
            if (!ClientMessengerHelper.this.mServiceInfoMap.containsKey(this.mServiceName)) {
                ClientMessengerHelper.loge("binderDied check service info error");
                return;
            }
            if (((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getSeviceBinder() != null) {
                ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getSeviceBinder().unlinkToDeath(ClientMessengerHelper.this.mSubsysDeathRecipient, 0);
                ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).setSeviceBinder(null);
                synchronized (((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getServiceDownList()) {
                    ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).setDeathRecipientRegister(false);
                    for (int i = 0; i < ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getServiceDownList().size(); i++) {
                        Message msg = Message.obtain((Message) ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getServiceDownList().get(i));
                        try {
                            msg.sendToTarget();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                synchronized (((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).getServiceUpList()) {
                    ((SubsysServiceInfo) ClientMessengerHelper.this.mServiceInfoMap.get(this.mServiceName)).setSeviceReady(false);
                    ClientMessengerHelper.this.listenServiceUp(this.mServiceName);
                }
            }
        }
    }

    private static String getParametersKey(HashMap<String, Integer> hashMap, String key) {
        if (hashMap.containsKey(key)) {
            hashMap.put(key, Integer.valueOf(hashMap.get(key).intValue() + 1));
            String parametersKey = key + hashMap.get(key);
            return parametersKey;
        }
        hashMap.put(key, 0);
        return key;
    }

    private static void putParameters(Bundle bundle, Object... params) {
        HashMap<String, Integer> hashMap = new HashMap<>();
        for (Object para : params) {
            if (para instanceof Boolean) {
                bundle.putBoolean(getParametersKey(hashMap, "keyBoolean"), ((Boolean) para).booleanValue());
            } else if (para instanceof Byte) {
                bundle.putByte(getParametersKey(hashMap, "keyByte"), ((Byte) para).byteValue());
            } else if (para instanceof Short) {
                bundle.putShort(getParametersKey(hashMap, "keyShort"), ((Short) para).shortValue());
            } else if (para instanceof Integer) {
                bundle.putInt(getParametersKey(hashMap, "keyInt"), ((Integer) para).intValue());
            } else if (para instanceof Long) {
                bundle.putLong(getParametersKey(hashMap, "keyLong"), ((Long) para).longValue());
            } else if (para instanceof String) {
                bundle.putString(getParametersKey(hashMap, "keyString"), (String) para);
            } else if (para instanceof boolean[]) {
                bundle.putBooleanArray(getParametersKey(hashMap, "keyBooleanArray"), (boolean[]) para);
            } else if (para instanceof byte[]) {
                bundle.putByteArray(getParametersKey(hashMap, "keyByteArray"), (byte[]) para);
            } else if (para instanceof int[]) {
                bundle.putIntArray(getParametersKey(hashMap, "keyIntArray"), (int[]) para);
            } else if (para instanceof long[]) {
                bundle.putLongArray(getParametersKey(hashMap, "keyLongArray"), (long[]) para);
            } else if (para instanceof String[]) {
                bundle.putStringArray(getParametersKey(hashMap, "keyStringArray"), (String[]) para);
            } else if (para instanceof Parcelable) {
                bundle.putParcelable(getParametersKey(hashMap, "keyObject"), (Parcelable) para);
            } else if (para instanceof Parcelable[]) {
                bundle.putParcelableArray(getParametersKey(hashMap, "keyObjectArray"), (Parcelable[]) para);
            } else {
                loge("putParameters with Object... error,not support parameter.");
            }
        }
    }

    public static void sendMessengerRequest(int eventId, Message msg, int subId, int slotId, Messenger server) {
        sendMessengerRequest(null, eventId, msg, subId, slotId, server);
    }

    public static void sendMessengerRequest(Object para, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                if (para != null) {
                    if (para instanceof Boolean) {
                        bundle.putBoolean("keyBoolean", ((Boolean) para).booleanValue());
                    } else if (para instanceof Byte) {
                        bundle.putByte("keyByte", ((Byte) para).byteValue());
                    } else if (para instanceof Short) {
                        bundle.putShort("keyShort", ((Short) para).shortValue());
                    } else if (para instanceof Integer) {
                        bundle.putInt("keyInt", ((Integer) para).intValue());
                    } else if (para instanceof Long) {
                        bundle.putLong("keyLong", ((Long) para).longValue());
                    } else if (para instanceof String) {
                        bundle.putString("keyString", (String) para);
                    } else if (para instanceof boolean[]) {
                        bundle.putBooleanArray("keyBooleanArray", (boolean[]) para);
                    } else if (para instanceof byte[]) {
                        bundle.putByteArray("keyByteArray", (byte[]) para);
                    } else if (para instanceof int[]) {
                        bundle.putIntArray("keyIntArray", (int[]) para);
                    } else if (para instanceof long[]) {
                        bundle.putLongArray("keyLongArray", (long[]) para);
                    } else if (para instanceof String[]) {
                        bundle.putStringArray("keyStringArray", (String[]) para);
                    } else if (para instanceof Parcelable) {
                        bundle.putParcelable("keyObject", (Parcelable) para);
                    } else if (para instanceof Parcelable[]) {
                        bundle.putParcelableArray("keyObjectArray", (Parcelable[]) para);
                    } else if (para instanceof Bundle) {
                        bundle.putBundle("keyBundle", (Bundle) para);
                    } else {
                        loge("sendMessengerRequest error,not support parameter.");
                    }
                }
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
                return;
            }
            loge("getServerMessenger with para error.");
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                putParameters(bundle, para1, para2);
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger with para2 error.");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, Object para3, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                putParameters(bundle, para1, para2, para3);
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger with para3 error.");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                putParameters(bundle, para1, para2, para3, para4);
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger with para4 error.");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                putParameters(bundle, para1, para2, para3, para4, para5);
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger with para5 error.");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, Object para6, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", msg.what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                putParameters(bundle, para1, para2, para3, para4, para5, para6);
                Message remoteMsg = target.obtainMessage(eventId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger with para6 error.");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessengerRequest(Object para1, Object para2, Object para3, Object para4, Object para5, Object para6, Object para7, int eventId, Message msg, int subId, int slotId, Messenger server) {
        Bundle bundle;
        Handler target = msg.getTarget();
        Messenger client = new Messenger(target);
        try {
            if (server != null) {
                try {
                    bundle = new Bundle();
                } catch (RemoteException e) {
                    e = e;
                }
                try {
                    bundle.putInt("what", msg.what);
                } catch (RemoteException e2) {
                    e = e2;
                    e.printStackTrace();
                }
                try {
                    bundle.putInt("subId", subId);
                } catch (RemoteException e3) {
                    e = e3;
                    e.printStackTrace();
                }
                try {
                    bundle.putInt("slotId", slotId);
                    putParameters(bundle, para1, para2, para3, para4, para5, para6, para7);
                    Message remoteMsg = target.obtainMessage(eventId);
                    remoteMsg.arg1 = Binder.getCallingPid();
                    remoteMsg.setData(bundle);
                    remoteMsg.replyTo = client;
                    server.send(remoteMsg);
                } catch (RemoteException e4) {
                    e = e4;
                    e.printStackTrace();
                }
            } else {
                loge("getServerMessenger with para7 error.");
            }
        } catch (RemoteException e5) {
            e = e5;
        }
    }

    public static void registerRadioEvent(int sceneId, int regId, Handler handler, int what, int subId, int slotId, Messenger server) {
        Messenger client = new Messenger(handler);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                bundle.putInt("regId", regId);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_SCENEID, sceneId);
                Message remoteMsg = handler.obtainMessage(regId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger error");
            }
        } catch (RemoteException e) {
            loge("getServerMessenger error " + e);
        }
    }

    public static void registerRadioEvent(int regId, Handler handler, int what, int subId, int slotId, Messenger server) {
        Messenger client = new Messenger(handler);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("what", what);
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                bundle.putInt("regId", regId);
                Message remoteMsg = handler.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_REGISTER_EVENT);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger error");
            }
        } catch (RemoteException e) {
            loge("getServerMessenger error " + e);
        }
    }

    public static void unregisterRadioEvent(int sceneId, int regId, Handler handler, int subId, int slotId, Messenger server) {
        Messenger client = new Messenger(handler);
        try {
            Log.d("unregisterRadioEvent", "server:" + server);
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                bundle.putInt("regId", regId);
                bundle.putInt(MessengerConstants.PARAMETER_KEY_SCENEID, sceneId);
                Message remoteMsg = handler.obtainMessage(regId);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger error");
            }
        } catch (RemoteException e) {
            loge("getServerMessenger error " + e);
        }
    }

    public static void unregisterRadioEvent(int regId, Handler handler, int subId, int slotId, Messenger server) {
        Messenger client = new Messenger(handler);
        try {
            if (server != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("subId", subId);
                bundle.putInt("slotId", slotId);
                bundle.putInt("regId", regId);
                Message remoteMsg = handler.obtainMessage(RadioMessengerConstants.RADIO_MESSENGER_MSG_ID_UNREGISTER_EVENT);
                remoteMsg.arg1 = Binder.getCallingPid();
                remoteMsg.setData(bundle);
                remoteMsg.replyTo = client;
                server.send(remoteMsg);
            } else {
                loge("getServerMessenger error");
            }
        } catch (RemoteException e) {
            loge("getServerMessenger error " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(String str) {
        Log.d(TAG, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(String str) {
        Log.e(TAG, str);
    }
}
