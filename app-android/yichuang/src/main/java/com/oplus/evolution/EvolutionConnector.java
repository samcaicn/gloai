package com.oplus.evolution;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.ServiceManager;
import android.telephony.BinderCacheManager;
import android.telephony.Rlog;
import com.oplus.internal.evolution.EvolutionConstant;
import com.oplus.internal.evolution.IEvolution;
import com.oplus.internal.evolution.Satellite;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class EvolutionConnector extends Handler {
    private static final int RETRY_MAX_COUNTER = 5;
    private static final String TAG = "EvolutionConnector";
    private final Context mContext;
    private BinderCacheManager<IEvolution> mEvolutionBinder;
    private int mRetryCount;
    private SatelliteProxy mSatellite;
    private ISatelliteConnectCallback mSatelliteCb;
    private Function<Integer, Integer> mTimeOut;
    private Runnable reConnect;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Integer lambda$new$0(Integer couter) {
        if (couter.intValue() <= 5) {
            couter = Integer.valueOf(couter.intValue() + 1);
        }
        return Integer.valueOf((1 << couter.intValue()) * 500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        try {
            connect(this.mSatelliteCb);
        } catch (EvolutionException e) {
            Rlog.d(TAG, " reConnect EvolutionException = " + e.getMessage());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ISatelliteConnectCallback {
        void onSatelliteConnected(SatelliteProxy satelliteProxy);

        default void onSatelliteDisConnected() {
        }

        default void onSatelliteConnectFail() {
        }
    }

    public EvolutionConnector(Context context) {
        super(context.getMainLooper());
        this.mRetryCount = 0;
        this.mTimeOut = new Function() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return EvolutionConnector.lambda$new$0((Integer) obj);
            }
        };
        this.reConnect = new Runnable() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EvolutionConnector.this.lambda$new$1();
            }
        };
        this.mContext = context;
        Rlog.d(TAG, "Create EvolutionConnector for " + this.mContext.getPackageName());
    }

    public EvolutionConnector(Context context, Looper loop) {
        super(loop);
        this.mRetryCount = 0;
        this.mTimeOut = new Function() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return EvolutionConnector.lambda$new$0((Integer) obj);
            }
        };
        this.reConnect = new Runnable() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EvolutionConnector.this.lambda$new$1();
            }
        };
        this.mContext = context;
        Rlog.d(TAG, "Create EvolutionConnector for " + this.mContext.getPackageName());
    }

    public void connect(ISatelliteConnectCallback callback) throws EvolutionException {
        if (this.mSatelliteCb == null) {
            Rlog.d(TAG, "connect : update EvolutonStateCallback");
            this.mSatelliteCb = callback;
        }
        if (this.mSatellite == null) {
            this.mSatellite = new Satellite(this.mContext);
        }
        IEvolution evolution = IEvolution.Stub.asInterface(ServiceManager.getService(EvolutionConstant.SERVICE_NAME));
        if (evolution == null) {
            int i = this.mRetryCount;
            this.mRetryCount = i + 1;
            if (i < 5) {
                Rlog.d(TAG, "connect mRetryCount = " + this.mRetryCount);
                postDelayed(this.reConnect, this.mTimeOut.apply(Integer.valueOf(this.mRetryCount)).intValue());
                return;
            } else {
                Rlog.d(TAG, "connect failure");
                this.mSatelliteCb.onSatelliteConnectFail();
                return;
            }
        }
        this.mEvolutionBinder = new BinderCacheManager<>(new BinderCacheManager.BinderInterfaceFactory() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda2
            public final Object create() {
                IEvolution asInterface;
                asInterface = IEvolution.Stub.asInterface(ServiceManager.getService(EvolutionConstant.SERVICE_NAME));
                return asInterface;
            }
        });
        this.mSatellite.updateWhileReConnected(this.mEvolutionBinder);
        this.mSatelliteCb.onSatelliteConnected(this.mSatellite);
        this.mRetryCount = 0;
        this.mEvolutionBinder.listenOnBinder(Integer.valueOf(System.identityHashCode(this)), new Runnable() { // from class: com.oplus.evolution.EvolutionConnector$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EvolutionConnector.this.lambda$connect$3();
            }
        });
        Rlog.d(TAG, "connect success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$3() {
        Rlog.d(TAG, "dectect server death in package " + this.mContext.getPackageName());
        this.mSatelliteCb.onSatelliteDisConnected();
        post(this.reConnect);
    }
}
