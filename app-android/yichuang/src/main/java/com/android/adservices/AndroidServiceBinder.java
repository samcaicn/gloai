package com.android.adservices;

import android.adservices.common.AdServicesStatusUtils;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.android.adservices.shared.common.exception.ServiceUnavailableException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AndroidServiceBinder<T> extends ServiceBinder<T> {
    private static final int BIND_FLAGS = 65;
    private static final int DEFAULT_BINDER_CONNECTION_TIMEOUT_MS = 5000;
    private static final boolean IS_DEBUGGABLE = computeIsDebuggable();
    private final Function<IBinder, T> mBinderConverter;
    private final int mBinderTimeout;
    private CountDownLatch mConnectionCountDownLatch;
    private final Context mContext;
    private final Object mLock = new Object();
    private T mService;
    private ServiceConnection mServiceConnection;
    private final String mServiceIntentAction;
    private final boolean mSimulatingLowRamDevice;

    /* JADX INFO: Access modifiers changed from: protected */
    public AndroidServiceBinder(Context context, String serviceIntentAction, Function<IBinder, T> converter) {
        this.mServiceIntentAction = serviceIntentAction;
        this.mContext = context;
        this.mBinderConverter = converter;
        boolean z = false;
        if (!isDebuggable()) {
            this.mSimulatingLowRamDevice = false;
        } else {
            String propValue = SystemProperties.get(AdServicesCommon.SYSTEM_PROPERTY_FOR_DEBUGGING_FEATURE_RAM_LOW);
            if (!TextUtils.isEmpty(propValue) && Boolean.valueOf(propValue).booleanValue()) {
                z = true;
            }
            this.mSimulatingLowRamDevice = z;
        }
        if (this.mSimulatingLowRamDevice) {
            LogUtil.w("Service %s disabled because of system property %s", serviceIntentAction, AdServicesCommon.SYSTEM_PROPERTY_FOR_DEBUGGING_FEATURE_RAM_LOW);
        }
        this.mBinderTimeout = SystemProperties.getInt(AdServicesCommon.SYSTEM_PROPERTY_FOR_DEBUGGING_BINDER_TIMEOUT, DEFAULT_BINDER_CONNECTION_TIMEOUT_MS);
    }

    @Override // com.android.adservices.ServiceBinder
    public T getService() {
        T t;
        if (this.mSimulatingLowRamDevice) {
            throw new ServiceUnavailableException("Service is not bound (because of SystemProperty debug.adservices.low_ram_device)");
        }
        synchronized (this.mLock) {
            if (this.mService != null) {
                return this.mService;
            }
            if (this.mServiceConnection == null) {
                ComponentName componentName = getServiceComponentName();
                if (componentName == null) {
                    LogUtil.e("Failed to find AdServices service");
                    return null;
                }
                Intent intent = new Intent(this.mServiceIntentAction).setComponent(componentName);
                LogUtil.d("bindService: " + this.mServiceIntentAction);
                this.mConnectionCountDownLatch = new CountDownLatch(1);
                this.mServiceConnection = new AdServicesServiceConnection();
                try {
                    boolean success = this.mContext.bindService(intent, BIND_FLAGS, new Executor() { // from class: com.android.adservices.AndroidServiceBinder$$ExternalSyntheticLambda0
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            runnable.run();
                        }
                    }, this.mServiceConnection);
                    if (!success) {
                        LogUtil.e("Failed to bindService: " + intent);
                        this.mServiceConnection = null;
                        return null;
                    }
                    LogUtil.d("bindService() started on user %d...", Integer.valueOf(Process.myUserHandle().getIdentifier()));
                } catch (Exception e) {
                    LogUtil.e("Caught unexpected exception during service binding: " + e.getMessage());
                    this.mServiceConnection = null;
                    return null;
                }
            } else {
                LogUtil.d("There is already a pending connection!");
            }
            try {
                LogUtil.v("Binder Timeout is: %d", Integer.valueOf(this.mBinderTimeout));
                this.mConnectionCountDownLatch.await(this.mBinderTimeout, TimeUnit.MILLISECONDS);
                synchronized (this.mLock) {
                    if (this.mService == null) {
                        throw new ServiceUnavailableException(AdServicesStatusUtils.SERVICE_UNAVAILABLE_ERROR_MESSAGE);
                    }
                    t = this.mService;
                }
                return t;
            } catch (InterruptedException e2) {
                throw new RuntimeException("Thread interrupted");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    private class AdServicesServiceConnection implements ServiceConnection {
        private AdServicesServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            LogUtil.d("onServiceConnected " + AndroidServiceBinder.this.mServiceIntentAction);
            synchronized (AndroidServiceBinder.this.mLock) {
                AndroidServiceBinder.this.mService = AndroidServiceBinder.this.mBinderConverter.apply(service);
            }
            AndroidServiceBinder.this.mConnectionCountDownLatch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            LogUtil.d("onServiceDisconnected " + AndroidServiceBinder.this.mServiceIntentAction);
            AndroidServiceBinder.this.unbindFromService();
            AndroidServiceBinder.this.mConnectionCountDownLatch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName name) {
            LogUtil.d("onBindingDied " + AndroidServiceBinder.this.mServiceIntentAction);
            AndroidServiceBinder.this.unbindFromService();
            AndroidServiceBinder.this.mConnectionCountDownLatch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            LogUtil.e("onNullBinding " + AndroidServiceBinder.this.mServiceIntentAction);
            AndroidServiceBinder.this.unbindFromService();
            AndroidServiceBinder.this.mConnectionCountDownLatch.countDown();
        }
    }

    private ComponentName getServiceComponentName() {
        if (!this.mServiceIntentAction.equals(AdServicesCommon.ACTION_TOPICS_SERVICE) && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_MEASUREMENT_SERVICE) && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_CUSTOM_AUDIENCE_SERVICE) && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_AD_SELECTION_SERVICE) && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_ADID_SERVICE) && !this.mServiceIntentAction.equals("android.adservices.adid.AdIdProviderService") && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_APPSETID_SERVICE) && !this.mServiceIntentAction.equals("android.adservices.appsetid.AppSetIdProviderService") && !this.mServiceIntentAction.equals("android.adservices.cobalt.AdServicesCobaltUploadService") && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_AD_SERVICES_COMMON_SERVICE) && !this.mServiceIntentAction.equals("android.adservices.extdata.AdServicesExtDataStorageService") && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_SHELL_COMMAND_SERVICE) && !this.mServiceIntentAction.equals(AdServicesCommon.ACTION_PROTECTED_SIGNALS_SERVICE)) {
            LogUtil.e("Bad service intent action: " + this.mServiceIntentAction);
            return null;
        }
        Intent intent = new Intent(this.mServiceIntentAction);
        List<ResolveInfo> resolveInfos = this.mContext.getPackageManager().queryIntentServices(intent, 1048576);
        ServiceInfo serviceInfo = AdServicesCommon.resolveAdServicesService(resolveInfos, this.mServiceIntentAction);
        if (serviceInfo == null) {
            LogUtil.e("Failed to find serviceInfo for adServices service");
            return null;
        }
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // com.android.adservices.ServiceBinder
    public void unbindFromService() {
        if (this.mSimulatingLowRamDevice) {
            LogUtil.d("unbindFromService(): ignored because it's disabled by system property %s", AdServicesCommon.SYSTEM_PROPERTY_FOR_DEBUGGING_FEATURE_RAM_LOW);
            return;
        }
        synchronized (this.mLock) {
            if (this.mServiceConnection != null) {
                LogUtil.d("unbinding...");
                this.mContext.unbindService(this.mServiceConnection);
            }
            this.mServiceConnection = null;
            this.mService = null;
        }
    }

    private static boolean isDebuggable() {
        return IS_DEBUGGABLE;
    }

    private static boolean computeIsDebuggable() {
        if (Build.VERSION.SDK_INT >= 31) {
            return Build.isDebuggable();
        }
        return SystemProperties.getInt("ro.debuggable", 0) == 1;
    }
}
