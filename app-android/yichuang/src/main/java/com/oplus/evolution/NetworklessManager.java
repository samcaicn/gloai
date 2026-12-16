package com.oplus.evolution;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.telephony.BinderCacheManager;
import android.telephony.OplusTelephonyManager;
import android.telephony.Rlog;
import android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda3;
import com.android.internal.telephony.IIntegerConsumer;
import com.android.internal.telephony.IOplusTelephonyExt;
import com.android.internal.util.FunctionalUtils;
import com.oplus.internal.evolution.INetworkless;
import com.oplus.internal.evolution.NetworklessCallbackStub;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworklessManager {
    public static final int CALL_FAILURE_ANOTHER_CALL_PROCESSING = 1;
    public static final int CALL_FAILURE_CONNECT_FAILURE = 3;
    public static final int CALL_FAILURE_GENERIC = 6;
    public static final int CALL_FAILURE_NONE = 0;
    public static final int CALL_FAILURE_NO_DEVICE_FOUND = 2;
    public static final int CALL_FAILURE_REMOTE_IN_CALL = 7;
    public static final int CALL_FAILURE_REMOTE_REJECT = 5;
    public static final int CALL_FAILURE_REMOTE_REJECT_NO_SIM = 4;
    public static final int CALL_STATE_IDLE = 1;
    public static final int CALL_STATE_OFFHOOK = 3;
    public static final int CALL_STATE_RINGING = 2;
    public static final int OPERATING_MODE_ALL = 2;
    public static final int OPERATING_MODE_CONTACT_ONLY = 1;
    public static final int OPERATING_MODE_UNKNOW = 0;
    private static final int RETRY_MAX_COUNTER = 5;
    public static final String SERVICE_NAME = "networkless";
    private static final String TAG = "NetworklessManager";
    private NetworklessCallbackStub mCallbackStub;
    private final Context mContext;
    private final HandlerExecutor mExecutor;
    private final Handler mHandler;
    private final List<Runnable> mListeners;
    private BinderCacheManager<INetworkless> mNetworklessBinder;
    private int mRetryCount;
    private Function<Integer, Integer> mTimeOut;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Integer lambda$new$0(Integer couter) {
        if (couter.intValue() <= 5) {
            couter = Integer.valueOf(couter.intValue() + 1);
        }
        return Integer.valueOf((1 << couter.intValue()) * 500);
    }

    public NetworklessManager(Context context) {
        this(context, context.getMainLooper());
    }

    public NetworklessManager(Context context, Looper looper) {
        this.mListeners = new LinkedList();
        this.mRetryCount = 0;
        this.mTimeOut = new Function() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return NetworklessManager.lambda$new$0((Integer) obj);
            }
        };
        this.mContext = context;
        this.mHandler = new Handler(looper);
        this.mExecutor = new HandlerExecutor(this.mHandler);
        lambda$getOrCreateNetworkless$5();
        Rlog.d(TAG, "Create NetworklessManager for " + context.getPackageName() + " " + hashCode());
    }

    public synchronized void listenForServiceDeath(Runnable runable) {
        if (this.mListeners.contains(runable)) {
            Rlog.d(TAG, "add allready");
        } else {
            this.mListeners.add(runable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$removeListenForServiceDeath$1(Runnable runable, Runnable r) {
        return r == runable;
    }

    public synchronized void removeListenForServiceDeath(final Runnable runable) {
        this.mListeners.removeIf(new Predicate() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NetworklessManager.lambda$removeListenForServiceDeath$1(runable, (Runnable) obj);
            }
        });
    }

    public boolean setNetworklessEnable(boolean enable) {
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.setNetworklessEnable(this.mContext.getPackageName(), enable);
            }
            return false;
        } catch (RemoteException e) {
            Rlog.d(TAG, "setNetworklessEnable e = " + e.getMessage());
            return false;
        }
    }

    public boolean isNetworklessEnable() {
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.isNetworklessEnable(this.mContext.getPackageName());
            }
            return false;
        } catch (RemoteException e) {
            Rlog.d(TAG, "isNetworklessEnable e = " + e.getMessage());
            return false;
        }
    }

    public boolean registerNetworklessCallback(NetworklessCallback callback) {
        Rlog.d(TAG, "registerNetworklessCallback callback = " + callback);
        INetworkless binder = lambda$getOrCreateNetworkless$5();
        if (binder == null) {
            Rlog.d(TAG, "registerNetworklessCallback binder unavalible");
            return false;
        }
        if (this.mCallbackStub == null) {
            this.mCallbackStub = new NetworklessCallbackStub();
        }
        this.mCallbackStub.setExecutorAndCallback(this.mExecutor, callback);
        Set<Integer> event = this.mCallbackStub.getEvents();
        if (event.isEmpty()) {
            Rlog.d(TAG, "registerNetworklessCallback callback without any interface implemente");
            return false;
        }
        try {
            return binder.registerNetworklessCallback(this.mContext.getPackageName(), event.stream().mapToInt(new ToIntFunction() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda3
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    int intValue;
                    intValue = ((Integer) obj).intValue();
                    return intValue;
                }
            }).toArray(), this.mCallbackStub);
        } catch (RemoteException ex) {
            Rlog.d(TAG, "registerNetworklessCallback ex = " + ex.getMessage());
            return false;
        }
    }

    public boolean unregisterNetworklessCallback(NetworklessCallback callback) {
        Rlog.d(TAG, "unregisterNetworklessCallback callback = " + callback);
        if (this.mCallbackStub == null) {
            Rlog.d(TAG, "unregisterNetworklessCallback not register");
            return false;
        }
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.unregisterNetworklessCallback(this.mContext.getPackageName(), this.mCallbackStub);
            }
        } catch (RemoteException ex) {
            Rlog.d(TAG, "unregisterNetworklessCallback ex = " + ex.getMessage());
        }
        return false;
    }

    public boolean startScanDevices() {
        Rlog.d(TAG, "startScanDevices = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.startScanDevices(this.mContext.getPackageName());
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "startScanDevices ex = " + ex.getMessage());
            return false;
        }
    }

    public boolean stopScanDevices() {
        Rlog.d(TAG, "stopScanDevices = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.stopScanDevices(this.mContext.getPackageName());
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "stopScanDevices ex = " + ex.getMessage());
            return false;
        }
    }

    public boolean setCommunictionForSub(int subId, boolean state) {
        Rlog.d(TAG, "setCommunictionForSub = " + this.mContext.getPackageName() + " subId = " + subId + " state = " + state);
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.setCommunictionForSub(this.mContext.getPackageName(), subId, state);
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "setCommunictionForSub ex = " + ex.getMessage());
            return false;
        }
    }

    public boolean getCommunictionForSub(int subId) {
        Rlog.d(TAG, "getCommunictionForSub = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.getCommunictionForSub(this.mContext.getPackageName(), subId);
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "getCommunictionForSub ex = " + ex.getMessage());
            return false;
        }
    }

    public boolean setNickName(String name) {
        Rlog.d(TAG, "setNickName = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.setNickName(this.mContext.getPackageName(), name);
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "setNickName ex = " + ex.getMessage());
            return false;
        }
    }

    public String getNickName() {
        Rlog.d(TAG, "setNickName = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.getNickName(this.mContext.getPackageName());
            }
            return "";
        } catch (RemoteException ex) {
            Rlog.d(TAG, "getNickName ex = " + ex.getMessage());
            return "";
        }
    }

    public boolean setOperatingMode(int mode) {
        Rlog.d(TAG, "setOperatingMode = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.setOperatingMode(this.mContext.getPackageName(), mode);
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "setOperatingMode ex = " + ex.getMessage());
            return false;
        }
    }

    public int getOperatingMode() {
        Rlog.d(TAG, "getOperatingMode = " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.getOperatingMode(this.mContext.getPackageName());
            }
            return 0;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "setOperatingMode ex = " + ex.getMessage());
            return 0;
        }
    }

    public boolean isNetworklessSupported() {
        Rlog.d(TAG, "isNetworkSupported from " + this.mContext.getPackageName());
        try {
            IOplusTelephonyExt telephony = IOplusTelephonyExt.Stub.asInterface(ServiceManager.getService(OplusTelephonyManager.SERVICE_NAME));
            if (telephony != null) {
                return telephony.isNetworklessSupported();
            }
            return false;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "isNetworkSupported ex = " + ex.getMessage());
            return false;
        }
    }

    public List<NetworklessDevice> getCurrentScanDevice() {
        Rlog.d(TAG, "getCurrentScanDevice from " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.getCurrentScanDevice(this.mContext.getPackageName());
            }
        } catch (RemoteException ex) {
            Rlog.d(TAG, "getMsisdnHash ex = " + ex.getMessage());
        }
        return new ArrayList();
    }

    public void placeNetworklessCall(String device, String address, String hash, String account, Consumer<Integer> resultCallback) {
        Rlog.d(TAG, "placeNetworklessCall from " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                binder.placeNetworklessCall(this.mContext.getPackageName(), device, address, hash, account, new AnonymousClass1(resultCallback));
            }
        } catch (RemoteException ex) {
            Rlog.d(TAG, "placeNetworklessCall ex = " + ex.getMessage());
        }
    }

    /* renamed from: com.oplus.evolution.NetworklessManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass1 extends IIntegerConsumer.Stub {
        final /* synthetic */ Consumer val$resultCallback;

        AnonymousClass1(Consumer consumer) {
            this.val$resultCallback = consumer;
        }

        public void accept(final int result) throws RemoteException {
            Rlog.d(NetworklessManager.TAG, "placeNetworklessCall result " + result);
            HandlerExecutor handlerExecutor = NetworklessManager.this.mExecutor;
            final Consumer consumer = this.val$resultCallback;
            handlerExecutor.execute(new Runnable() { // from class: com.oplus.evolution.NetworklessManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.evolution.NetworklessManager$1$$ExternalSyntheticLambda1
                        public final void runOrThrow() {
                            r1.accept(Integer.valueOf(r2));
                        }
                    });
                }
            });
        }
    }

    public int getNetworklessCallState() {
        Rlog.d(TAG, "getNetworklessCallState from " + this.mContext.getPackageName());
        try {
            INetworkless binder = lambda$getOrCreateNetworkless$5();
            if (binder != null) {
                return binder.getCallState(this.mContext.getPackageName());
            }
            return 1;
        } catch (RemoteException ex) {
            Rlog.d(TAG, "getNetworklessCallState ex = " + ex.getMessage());
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getOrCreateNetworkless, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public synchronized INetworkless lambda$getOrCreateNetworkless$5() {
        if (this.mNetworklessBinder != null) {
            return (INetworkless) this.mNetworklessBinder.getBinder();
        }
        final INetworkless binder = INetworkless.Stub.asInterface(ServiceManager.getService(SERVICE_NAME));
        if (binder == null) {
            int i = this.mRetryCount;
            this.mRetryCount = i + 1;
            if (i < 5) {
                Rlog.d(TAG, "connect mRetryCount = " + this.mRetryCount);
                this.mHandler.postDelayed(new Runnable() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        NetworklessManager.this.lambda$getOrCreateNetworkless$3();
                    }
                }, this.mTimeOut.apply(Integer.valueOf(this.mRetryCount)).intValue());
            }
            return null;
        }
        this.mNetworklessBinder = new BinderCacheManager<>(new BinderCacheManager.BinderInterfaceFactory() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda5
            public final Object create() {
                return NetworklessManager.lambda$getOrCreateNetworkless$4(INetworkless.this);
            }
        });
        this.mNetworklessBinder.listenOnBinder(Integer.valueOf(System.identityHashCode(binder)), new Runnable() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessManager.this.lambda$getOrCreateNetworkless$6();
            }
        });
        if (this.mCallbackStub != null) {
            try {
                if (this.mNetworklessBinder.getBinder() != null) {
                    ((INetworkless) this.mNetworklessBinder.getBinder()).registerNetworklessCallback(this.mContext.getPackageName(), this.mCallbackStub.getEvents().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda7
                        @Override // java.util.function.ToIntFunction
                        public final int applyAsInt(Object obj) {
                            int intValue;
                            intValue = ((Integer) obj).intValue();
                            return intValue;
                        }
                    }).toArray(), this.mCallbackStub);
                }
            } catch (RemoteException ex) {
                Rlog.d(TAG, "getOrCreateNetworkless ex = " + ex.getMessage());
            }
        }
        this.mRetryCount = 0;
        return (INetworkless) this.mNetworklessBinder.getBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ INetworkless lambda$getOrCreateNetworkless$4(INetworkless binder) {
        return binder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getOrCreateNetworkless$6() {
        synchronized (this) {
            this.mNetworklessBinder = null;
            this.mListeners.forEach(new OplusRenderNodeAnimator$$ExternalSyntheticLambda3());
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.oplus.evolution.NetworklessManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessManager.this.lambda$getOrCreateNetworkless$5();
            }
        }, 5000L);
    }
}
