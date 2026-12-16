package com.mediatek.boostfwk.info;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.ServiceSpecificException;
import android.util.Slog;
import com.mediatek.boostfwk.utils.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import vendor.mediatek.hardware.mbrain.IMBrain;
import vendor.mediatek.hardware.mbrain.IMBrainCallbacks;
import vendor.mediatek.hardware.mbrain.MBrain_CallbackConfigData;
import vendor.mediatek.hardware.mbrain.MBrain_CallbackDataType;
import vendor.mediatek.hardware.mbrain.MBrain_CallbackRegisterData;
import vendor.mediatek.hardware.mbrain.MBrain_Event;
import vendor.mediatek.hardware.mbrain.MBrain_Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollMbrainSync {
    private static final int DATA_SEND_THRESHOLD = 10;
    private static final int MSG_SEND_INFO = 1;
    private static final String TAG = "ScrollMbrainSync";
    private IMBrain mBrain;
    private IMBrainCallbacks mCallback;
    private MBrain_CallbackConfigData mConfig;
    private MBrain_Parcelable mData;
    private Handler mHandler;
    private static final String SERVICE_NAME = IMBrain.DESCRIPTOR + "/default";
    private static final Object LOCK = new Object();
    private static ScrollMbrainSync sInstance = null;
    private boolean mServiceEnable = false;
    private boolean mStartHandler = false;
    private HandlerThread mHandlerThread = new HandlerThread("DebugT3SBE");
    private ArrayList<T3Data> mT3Datas = new ArrayList<>();

    public static ScrollMbrainSync getInstance() {
        if (sInstance == null) {
            synchronized (LOCK) {
                if (sInstance == null) {
                    sInstance = new ScrollMbrainSync();
                }
            }
        }
        return sInstance;
    }

    public ScrollMbrainSync() {
        initMBrainHook();
    }

    private void initMBrainHook() {
        IMBrain mbrain = getService();
        if (mbrain != null) {
            this.mServiceEnable = getServiceAvaliable(mbrain);
        }
        if (this.mServiceEnable && this.mBrain != null) {
            Slog.d(TAG, "Init MbrainDebugManagerImpl");
            this.mData = new MBrain_Parcelable();
            registerCallbackByHashID();
        }
    }

    private void registerCallbackByHashID() {
        int registerToken = -1;
        try {
            MBrain_CallbackRegisterData data = new MBrain_CallbackRegisterData();
            data.registerEvent = MBrain_Event.MB_UX_SET_INFO;
            data.registerSubType = Process.myPid();
            data.registerData = "";
            registerToken = this.mBrain.GetRegisterToken(data);
        } catch (RemoteException e) {
            Slog.d(TAG, "GetRegisterToken failed");
        }
        if (registerToken == -1) {
            return;
        }
        try {
            IMBrainCallbacks callback = new MBrainCallback();
            MBrain_CallbackConfigData config = new MBrain_CallbackConfigData();
            config.configToken = registerToken;
            config.configSubToken = Process.myPid();
            config.configData = "";
            this.mBrain.RegisterCallbackByHashID(config, callback);
            Slog.d(TAG, "RegisterCallbackByHashID  success");
            this.mCallback = callback;
            this.mConfig = config;
        } catch (RemoteException e2) {
            Slog.d(TAG, "RegisterCallbackByHashID failed");
        }
    }

    public static void tryunRegisterCallback() {
        if (sInstance != null) {
            sInstance.unRegisterCallback();
        }
    }

    public void unRegisterCallback() {
        if (this.mConfig == null || this.mCallback == null || this.mBrain == null) {
            return;
        }
        Slog.d(TAG, "MBrainCallback unRegisterCallback");
        try {
            this.mBrain.UnRegisterCallbackByHashID(this.mConfig, this.mCallback);
            this.mConfig = null;
            this.mCallback = null;
        } catch (RemoteException e) {
            Slog.d(TAG, "UnRegisterCallbackByHashID failed");
        }
    }

    private IMBrain getService() {
        IMBrain newService = IMBrain.Stub.asInterface(ServiceManager.checkService(SERVICE_NAME));
        if (newService == null) {
            LogUtil.mLoge(TAG, "getService failed");
        } else {
            LogUtil.mLogd(TAG, "getService success");
        }
        this.mBrain = newService;
        return newService;
    }

    private boolean getServiceAvaliable(IMBrain service) {
        if (service == null) {
            return false;
        }
        try {
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "IsMBrainSupport=" + (service.IsMBrainSupport() == 1));
            }
            return service.IsMBrainSupport() == 1;
        } catch (RemoteException | ServiceSpecificException ex) {
            Slog.i(TAG, "Cannot call update on mbrain AIDL", ex);
            return false;
        } catch (Exception ex2) {
            Slog.i(TAG, "unknown mbrain AIDL exception", ex2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class MBrainCallback extends IMBrainCallbacks.Stub {
        private MBrainCallback() {
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean notifyToClient(String callbackData) throws RemoteException {
            try {
                JSONObject callbackObj = new JSONObject(callbackData);
                int touchDebugInfo = callbackObj.optInt("touchdebug", -1);
                Slog.d(ScrollMbrainSync.TAG, "MBrainCallback notifyToClient , touchDebugInfo = " + touchDebugInfo);
                return true;
            } catch (JSONException e) {
                Slog.d(ScrollMbrainSync.TAG, "invlaid callback data: " + e.toString());
                return true;
            }
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean getMessgeFromClient(MBrain_Parcelable inputData) throws RemoteException {
            return true;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean getDataFromClient(MBrain_CallbackDataType cbData) throws RemoteException {
            return true;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public String getInterfaceHash() {
            return "6ba3a936d1c97cf8997a1a05ac24b5efc8f8fa4b";
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public int getInterfaceVersion() {
            return 2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class T3Data {
        public long mScrollStartTime = 0;
        public long mScrollEndTime = 0;
        public long mRenderTid = 0;
        public int mScrollType = 0;

        public StringBuilder getMBrainData() {
            StringBuilder data = new StringBuilder("[");
            data.append(this.mScrollStartTime);
            data.append(",");
            data.append(this.mScrollEndTime);
            data.append(",");
            data.append(this.mRenderTid);
            data.append(",");
            data.append(this.mScrollType);
            data.append("]");
            return data;
        }

        public T3Data getCopy() {
            T3Data t = new T3Data();
            t.mScrollStartTime = this.mScrollStartTime;
            t.mScrollEndTime = this.mScrollEndTime;
            t.mRenderTid = this.mRenderTid;
            t.mScrollType = this.mScrollType;
            return t;
        }

        public void clear() {
            this.mScrollStartTime = 0L;
            this.mScrollEndTime = 0L;
            this.mRenderTid = 0L;
            this.mScrollType = 0;
        }
    }

    public void onSendToMbrain(T3Data data) {
        if (data != null) {
            this.mT3Datas.add(data);
        }
        checkSendDataOrNot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMBrain(IMBrain brain) {
        if (brain == null) {
            LogUtil.mLogi(TAG, "mbrain is null, cancel this send");
            this.mT3Datas.clear();
            return;
        }
        int pid = Process.myPid();
        StringBuilder stb = new StringBuilder("{\"timestamp\": " + System.currentTimeMillis() + ", \"SBE\": {\"" + pid + "\":[");
        if (!this.mT3Datas.isEmpty()) {
            Iterator<T3Data> it = this.mT3Datas.iterator();
            while (it.hasNext()) {
                T3Data data = it.next();
                stb.append(((Object) data.getMBrainData()) + ",");
            }
            stb.deleteCharAt(stb.length() - 1);
            stb.append("]}}");
        }
        try {
            if (this.mData != null) {
                this.mData.eventHint = 0;
                this.mData.privData = stb.toString();
                if (LogUtil.DEBUG) {
                    Slog.d(TAG, "sent data at last: " + this.mData.privData);
                }
                brain.Notify(MBrain_Event.MB_UX_SET_INFO, this.mData);
                this.mT3Datas.clear();
            }
        } catch (RemoteException | ServiceSpecificException ex) {
            initMBrainHook();
            if (LogUtil.DEBUG) {
                Slog.e(TAG, "Cannot call update on AIDL", ex);
            }
        } catch (Exception ex2) {
            if (LogUtil.DEBUG) {
                Slog.e(TAG, "unknown AIDL exception", ex2);
            }
        }
    }

    private void checkSendDataOrNot() {
        int size = this.mT3Datas.size();
        if (LogUtil.DEBUG) {
            Slog.d(TAG, "current data SIZE = " + size);
        }
        if (size >= 10) {
            startHandler();
            this.mHandler.sendEmptyMessage(1);
        }
    }

    private void startHandler() {
        if (this.mStartHandler) {
            return;
        }
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.mediatek.boostfwk.info.ScrollMbrainSync.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 1:
                        if (LogUtil.DEBUG) {
                            Slog.d(ScrollMbrainSync.TAG, "still MSG_SEND_INFO ,less than THRESHOLD");
                        }
                        ScrollMbrainSync.this.notifyMBrain(ScrollMbrainSync.this.mBrain);
                        return;
                    default:
                        return;
                }
            }
        };
        this.mStartHandler = true;
    }
}
