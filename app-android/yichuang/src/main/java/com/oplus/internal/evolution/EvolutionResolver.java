package com.oplus.internal.evolution;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.telephony.Rlog;
import android.util.ArraySet;
import android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda3;
import com.android.internal.util.Preconditions;
import com.oplus.internal.evolution.EvolutionResolver;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class EvolutionResolver extends Handler {
    private IBinder mBinder;
    protected ComponentName mComponent;
    protected Context mContext;
    private ServiceConnection mServiceConnection;
    private ServiceDeathRecipient mServiceDeathRecipient;
    protected final String TAG = getClass().getSimpleName();
    protected final Object mLock = new Object();
    private final Set<ResolverBindCallback> mBinderCallbacks = new ArraySet();
    private final Set<Runnable> mBinderDisconnecCbs = Collections.newSetFromMap(new ConcurrentHashMap(8, 0.9f, 1));
    public final Executor mExcutor = new Executor() { // from class: com.oplus.internal.evolution.EvolutionResolver$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            EvolutionResolver.this.post(runnable);
        }
    };
    public final BindResolver mResolver = new BindResolver();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ResolverBindCallback {
        void onFailure();

        void onSuccess();
    }

    protected abstract Intent getIntent();

    protected abstract void removeServiceInterface();

    protected abstract void setServiceInterface(IBinder iBinder);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public final class ServiceDeathRecipient implements IBinder.DeathRecipient {
        private ComponentName mComponentName;

        ServiceDeathRecipient(ComponentName name) {
            this.mComponentName = name;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            EvolutionResolver.this.logd("binderDied: ConnectionService ComponentName = " + this.mComponentName);
            EvolutionResolver.this.handleServiceDisconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public final class ServiceBinderConnection implements ServiceConnection {
        private ServiceBinderConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder binder) {
            EvolutionResolver.this.logd("onServiceConnected componentName = " + componentName + " binder = " + binder);
            synchronized (EvolutionResolver.this.mLock) {
                if (binder != null) {
                    EvolutionResolver.this.mServiceDeathRecipient = new ServiceDeathRecipient(componentName);
                    EvolutionResolver.this.mServiceConnection = this;
                    EvolutionResolver.this.setResolverBinder(binder);
                    EvolutionResolver.this.handleSuccessfulConnected();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            EvolutionResolver.this.logd("onServiceDisconnected componentName = " + componentName);
            synchronized (EvolutionResolver.this.mLock) {
                EvolutionResolver.this.handleServiceDisconnect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleServiceDisconnect() {
        logd("handleServiceDisconnect : " + this.mComponent);
        this.mServiceConnection = null;
        setResolverBinder(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccessfulConnected() {
        this.mBinderCallbacks.forEach(new Consumer() { // from class: com.oplus.internal.evolution.EvolutionResolver$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((EvolutionResolver.ResolverBindCallback) obj).onSuccess();
            }
        });
        this.mBinderCallbacks.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFailureConnected() {
        logd("handleFailureConnected : " + this.mComponent);
        this.mBinderCallbacks.forEach(new Consumer() { // from class: com.oplus.internal.evolution.EvolutionResolver$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((EvolutionResolver.ResolverBindCallback) obj).onFailure();
            }
        });
        this.mBinderCallbacks.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResolverBinder(IBinder binder) {
        logd("setResolverBinder old = " + this.mBinder + " new = " + binder);
        if (this.mBinder != binder) {
            if (binder == null) {
                removeServiceInterface();
                if (this.mBinder != null) {
                    this.mBinder.unlinkToDeath(this.mServiceDeathRecipient, 0);
                    this.mBinder = null;
                }
                this.mBinderDisconnecCbs.forEach(new OplusRenderNodeAnimator$$ExternalSyntheticLambda3());
                return;
            }
            try {
                this.mBinder = binder;
                this.mBinder.linkToDeath(this.mServiceDeathRecipient, 0);
                setServiceInterface(binder);
            } catch (RemoteException e) {
                logd("setResolverBinder: e." + e.getMessage());
                if (this.mServiceDeathRecipient != null) {
                    this.mServiceDeathRecipient.binderDied();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public final class BindResolver {
        public BindResolver() {
        }

        public void bind(ResolverBindCallback callback) {
            if (!EvolutionResolver.this.mBinderCallbacks.isEmpty()) {
                EvolutionResolver.this.logd("Binding already in progress, append to the list of callbacks and bail out.");
                EvolutionResolver.this.mBinderCallbacks.add(callback);
                return;
            }
            EvolutionResolver.this.mBinderCallbacks.add(callback);
            if (EvolutionResolver.this.mServiceConnection == null) {
                Intent serviceIntent = EvolutionResolver.this.getIntent();
                EvolutionResolver.this.logd("Binding to " + serviceIntent + " begin");
                ServiceConnection connection = new ServiceBinderConnection();
                boolean isBound = EvolutionResolver.this.mContext.bindService(serviceIntent, connection, 67108865);
                EvolutionResolver.this.logd("BindResolver isBound = " + isBound);
                if (!isBound) {
                    EvolutionResolver.this.handleFailureConnected();
                    return;
                }
                return;
            }
            Preconditions.checkNotNull(EvolutionResolver.this.mBinder);
            EvolutionResolver.this.handleSuccessfulConnected();
        }
    }

    protected final void runWithBindService(final Runnable success, final Runnable failure) {
        this.mExcutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.EvolutionResolver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EvolutionResolver.this.lambda$runWithBindService$2(success, failure);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runWithBindService$2(final Runnable success, final Runnable failure) {
        ResolverBindCallback callback = new ResolverBindCallback() { // from class: com.oplus.internal.evolution.EvolutionResolver.1
            @Override // com.oplus.internal.evolution.EvolutionResolver.ResolverBindCallback
            public void onSuccess() {
                success.run();
            }

            @Override // com.oplus.internal.evolution.EvolutionResolver.ResolverBindCallback
            public void onFailure() {
                failure.run();
            }
        };
        this.mResolver.bind(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runWithBindService$3() {
        Rlog.d(this.TAG, "bind service failure");
    }

    protected final void runWithBindService(Runnable success) {
        runWithBindService(success, new Runnable() { // from class: com.oplus.internal.evolution.EvolutionResolver$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                EvolutionResolver.this.lambda$runWithBindService$3();
            }
        });
    }

    public final boolean isServiceValid() {
        return this.mBinder != null;
    }

    public EvolutionResolver(Context context, ComponentName component) {
        this.mContext = context;
        this.mComponent = component;
        Rlog.d(this.TAG, "Create component = " + this.mComponent);
    }

    protected final void addServiceDeathListener(Runnable listener) {
        this.mBinderDisconnecCbs.add(listener);
    }

    protected final void removeServiceDeathListener(Runnable listener) {
        if (listener != null) {
            this.mBinderDisconnecCbs.remove(listener);
        }
    }

    protected void logd(String msg) {
        Rlog.d(this.TAG, msg);
    }
}
