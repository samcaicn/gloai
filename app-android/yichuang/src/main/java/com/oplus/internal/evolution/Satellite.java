package com.oplus.internal.evolution;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.OutcomeReceiver;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.telephony.BinderCacheManager;
import android.telephony.Rlog;
import com.oplus.evolution.EvolutionException;
import com.oplus.evolution.RsmcAllowQueryResult;
import com.oplus.evolution.RsmcKeyAuthResult;
import com.oplus.evolution.RsmcMessage;
import com.oplus.evolution.RsmcProductCapability;
import com.oplus.evolution.SatelliteProxy;
import com.oplus.evolution.SatelliteServiceState;
import com.oplus.evolution.SatelliteSignalStrength;
import com.oplus.internal.evolution.Satellite;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.ToIntFunction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class Satellite extends SatelliteProxy {
    private static final String TAG = "Satellite";
    private final Context mContext;
    private BinderCacheManager<IEvolution> mEvolutionCache;
    private SatelliteCallbackStub mSatelliteCallback;
    private SatelliteReadyCallBackStub mSatelliteReadyCallback;
    private SatelliteRsmcClientCallbackStub mSatelliteRsmcClientCallback;

    public Satellite(Context context) {
        this.mContext = context;
        Rlog.d(TAG, "Created Satellite");
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void updateWhileReConnected(BinderCacheManager<IEvolution> cache) {
        this.mEvolutionCache = cache;
        if (this.mSatelliteCallback != null) {
            Rlog.d(TAG, "register satellite callback while re-connect");
            try {
                IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
                if (binder != null) {
                    binder.registerStatelliteCallback(this.mContext.getPackageName(), this.mSatelliteCallback.getEvents().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.internal.evolution.Satellite$$ExternalSyntheticLambda0
                        @Override // java.util.function.ToIntFunction
                        public final int applyAsInt(Object obj) {
                            int intValue;
                            intValue = ((Integer) obj).intValue();
                            return intValue;
                        }
                    }).toArray(), this.mSatelliteCallback);
                }
            } catch (RemoteException e) {
                Rlog.d(TAG, "updateWhileReConnected ex = " + e.getMessage());
            }
        }
        if (this.mSatelliteReadyCallback != null) {
            Rlog.d(TAG, "register satellite enable callback while re-connect");
            try {
                IEvolution binder2 = (IEvolution) this.mEvolutionCache.getBinder();
                if (binder2 != null) {
                    binder2.setSatelliteReadyCallback(this.mContext.getPackageName(), this.mSatelliteReadyCallback);
                }
            } catch (RemoteException e2) {
                Rlog.d(TAG, "updateWhileReConnected ex = " + e2.getMessage());
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void sendSatelliteRequestRaw(byte[] data, Message result) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("sendSatelliteRequestRaw server not avalible", 4);
        }
        try {
            result.replyTo = new Messenger(result.getTarget());
            binder.sendSatelliteRequestRaw(this.mContext.getPackageName(), data, result);
        } catch (RemoteException e) {
            Rlog.d(TAG, "sendSatelliteRequestRaw e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void sendFactoryRequestRaw(byte[] data, Message result) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("sendFactoryRequestRaw server not avalible", 4);
        }
        try {
            result.replyTo = new Messenger(result.getTarget());
            binder.sendFactoryRequestRaw(this.mContext.getPackageName(), data, result);
        } catch (RemoteException e) {
            Rlog.d(TAG, "sendFactoryRequestRaw e = " + e.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009a, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "registerStatelliteCallback ret = " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if (0 != 0) goto L23;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean registerStatelliteCallback(java.util.concurrent.Executor r9, com.oplus.evolution.SatelliteCallback r10) throws com.oplus.evolution.EvolutionException {
        /*
            r8 = this;
            com.android.internal.util.Preconditions.checkNotNull(r9)
            com.android.internal.util.Preconditions.checkNotNull(r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "registerStatelliteCallback package = "
            java.lang.StringBuilder r0 = r0.append(r1)
            android.content.Context r1 = r8.mContext
            java.lang.String r1 = r1.getPackageName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r0 = r8.mEvolutionCache
            android.os.IInterface r0 = r0.getBinder()
            com.oplus.internal.evolution.IEvolution r0 = (com.oplus.internal.evolution.IEvolution) r0
            if (r0 == 0) goto Lb7
            r2 = 0
            com.oplus.internal.evolution.SatelliteCallbackStub r3 = r8.mSatelliteCallback
            if (r3 != 0) goto L3b
            com.oplus.internal.evolution.SatelliteCallbackStub r3 = new com.oplus.internal.evolution.SatelliteCallbackStub
            r3.<init>()
            r8.mSatelliteCallback = r3
        L3b:
            com.oplus.internal.evolution.SatelliteCallbackStub r3 = r8.mSatelliteCallback
            r3.setExecutorAndCallback(r9, r10)
            com.oplus.internal.evolution.SatelliteCallbackStub r3 = r8.mSatelliteCallback
            java.util.Set r3 = r3.getEvents()
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L54
            java.lang.String r4 = "registerStatelliteCallback invalid satellite callback"
            android.telephony.Rlog.d(r1, r4)
            r1 = 0
            return r1
        L54:
            r4 = 0
            android.content.Context r5 = r8.mContext     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            java.util.stream.Stream r6 = r3.stream()     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            com.oplus.internal.evolution.Satellite$$ExternalSyntheticLambda1 r7 = new com.oplus.internal.evolution.Satellite$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            r7.<init>()     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            java.util.stream.IntStream r6 = r6.mapToInt(r7)     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            int[] r6 = r6.toArray()     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            com.oplus.internal.evolution.SatelliteCallbackStub r7 = r8.mSatelliteCallback     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            boolean r5 = r0.registerStatelliteCallback(r5, r6, r7)     // Catch: java.lang.Throwable -> L78 android.os.RemoteException -> L7a
            r2 = r5
            if (r2 != 0) goto L9a
        L75:
            r8.mSatelliteCallback = r4
            goto L9a
        L78:
            r1 = move-exception
            goto Lb2
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r6.<init>()     // Catch: java.lang.Throwable -> L78
            java.lang.String r7 = "registerStatelliteCallback ex = "
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L78
            java.lang.String r7 = r5.getMessage()     // Catch: java.lang.Throwable -> L78
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L78
            android.telephony.Rlog.d(r1, r6)     // Catch: java.lang.Throwable -> L78
            r2 = 0
            if (r2 != 0) goto L9a
            goto L75
        L9a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "registerStatelliteCallback ret = "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            android.telephony.Rlog.d(r1, r4)
            return r2
        Lb2:
            if (r2 != 0) goto Lb6
            r8.mSatelliteCallback = r4
        Lb6:
            throw r1
        Lb7:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r2 = "setSatelliteEnable server not avalible"
            r3 = 4
            r1.<init>(r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.registerStatelliteCallback(java.util.concurrent.Executor, com.oplus.evolution.SatelliteCallback):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "unregisterSatelliteCallback ret = " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0082, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (0 == 0) goto L20;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean unregisterSatelliteCallback() throws com.oplus.evolution.EvolutionException {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unregisterSatelliteCallback package = "
            java.lang.StringBuilder r0 = r0.append(r1)
            android.content.Context r1 = r7.mContext
            java.lang.String r1 = r1.getPackageName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            com.oplus.internal.evolution.SatelliteCallbackStub r0 = r7.mSatelliteCallback
            if (r0 != 0) goto L2b
            java.lang.String r0 = "unregisterSatelliteCallback callback not register"
            android.telephony.Rlog.d(r1, r0)
            r0 = 0
            return r0
        L2b:
            r0 = 0
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r2 = r7.mEvolutionCache
            android.os.IInterface r2 = r2.getBinder()
            com.oplus.internal.evolution.IEvolution r2 = (com.oplus.internal.evolution.IEvolution) r2
            if (r2 == 0) goto L88
            r3 = 0
            android.content.Context r4 = r7.mContext     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            com.oplus.internal.evolution.SatelliteCallbackStub r5 = r7.mSatelliteCallback     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            boolean r4 = r2.unregisterStatelliteCallback(r4, r5)     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            r0 = r4
            if (r0 == 0) goto L6b
        L46:
            r7.mSatelliteCallback = r3
            goto L6b
        L49:
            r1 = move-exception
            goto L83
        L4b:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r5.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "unregisterSatelliteCallback ex = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L49
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L49
            android.telephony.Rlog.d(r1, r5)     // Catch: java.lang.Throwable -> L49
            r0 = 0
            if (r0 == 0) goto L6b
            goto L46
        L6b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "unregisterSatelliteCallback ret = "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            android.telephony.Rlog.d(r1, r3)
            return r0
        L83:
            if (r0 == 0) goto L87
            r7.mSatelliteCallback = r3
        L87:
            throw r1
        L88:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r3 = "unregisterSatelliteCallback server not avalible"
            r4 = 4
            r1.<init>(r3, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.unregisterSatelliteCallback():boolean");
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public int getSatelliteMode() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("getSatelliteMode server not avalible", 4);
        }
        try {
            return binder.getSatelliteMode(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "getSatelliteMode e = " + e.getMessage());
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0072, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "setSatelliteReadyCallback ret = " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0089, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (0 != 0) goto L20;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean setSatelliteReadyCallback(com.oplus.evolution.SatelliteReadyCallback r8) throws com.oplus.evolution.EvolutionException {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "setSatelliteReadyCallback package = "
            java.lang.StringBuilder r0 = r0.append(r1)
            android.content.Context r1 = r7.mContext
            java.lang.String r1 = r1.getPackageName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r0 = r7.mEvolutionCache
            android.os.IInterface r0 = r0.getBinder()
            com.oplus.internal.evolution.IEvolution r0 = (com.oplus.internal.evolution.IEvolution) r0
            if (r0 == 0) goto L8f
            r2 = 0
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r3 = r7.mSatelliteReadyCallback
            if (r3 != 0) goto L38
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r3 = new com.oplus.internal.evolution.SatelliteReadyCallBackStub
            android.content.Context r4 = r7.mContext
            r3.<init>(r4, r8)
            r7.mSatelliteReadyCallback = r3
            goto L3d
        L38:
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r3 = r7.mSatelliteReadyCallback
            r3.setCallback(r8)
        L3d:
            r3 = 0
            android.content.Context r4 = r7.mContext     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r5 = r7.mSatelliteReadyCallback     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            boolean r4 = r0.setSatelliteReadyCallback(r4, r5)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            r2 = r4
            if (r2 != 0) goto L72
        L4d:
            r7.mSatelliteReadyCallback = r3
            goto L72
        L50:
            r1 = move-exception
            goto L8a
        L52:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r5.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = "setSatelliteReadyCallback ex = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L50
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L50
            android.telephony.Rlog.d(r1, r5)     // Catch: java.lang.Throwable -> L50
            r2 = 0
            if (r2 != 0) goto L72
            goto L4d
        L72:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "setSatelliteReadyCallback ret = "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r3 = r3.toString()
            android.telephony.Rlog.d(r1, r3)
            return r2
        L8a:
            if (r2 != 0) goto L8e
            r7.mSatelliteReadyCallback = r3
        L8e:
            throw r1
        L8f:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r2 = "setSatelliteReadyCallback server not avalible"
            r3 = 4
            r1.<init>(r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.setSatelliteReadyCallback(com.oplus.evolution.SatelliteReadyCallback):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "removeSatelliteReadyCallback ret = " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0082, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (0 == 0) goto L20;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean removeSatelliteReadyCallback() throws com.oplus.evolution.EvolutionException {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "removeSatelliteReadyCallback package = "
            java.lang.StringBuilder r0 = r0.append(r1)
            android.content.Context r1 = r7.mContext
            java.lang.String r1 = r1.getPackageName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r0 = r7.mSatelliteReadyCallback
            if (r0 != 0) goto L2b
            java.lang.String r0 = "removeSatelliteReadyCallback callback not register"
            android.telephony.Rlog.d(r1, r0)
            r0 = 0
            return r0
        L2b:
            r0 = 0
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r2 = r7.mEvolutionCache
            android.os.IInterface r2 = r2.getBinder()
            com.oplus.internal.evolution.IEvolution r2 = (com.oplus.internal.evolution.IEvolution) r2
            if (r2 == 0) goto L88
            r3 = 0
            android.content.Context r4 = r7.mContext     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            com.oplus.internal.evolution.SatelliteReadyCallBackStub r5 = r7.mSatelliteReadyCallback     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            boolean r4 = r2.removeSatelliteReadyCallback(r4, r5)     // Catch: java.lang.Throwable -> L49 android.os.RemoteException -> L4b
            r0 = r4
            if (r0 == 0) goto L6b
        L46:
            r7.mSatelliteReadyCallback = r3
            goto L6b
        L49:
            r1 = move-exception
            goto L83
        L4b:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r5.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "removeSatelliteReadyCallback ex = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L49
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L49
            android.telephony.Rlog.d(r1, r5)     // Catch: java.lang.Throwable -> L49
            r0 = 0
            if (r0 == 0) goto L6b
            goto L46
        L6b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "removeSatelliteReadyCallback ret = "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            android.telephony.Rlog.d(r1, r3)
            return r0
        L83:
            if (r0 == 0) goto L87
            r7.mSatelliteReadyCallback = r3
        L87:
            throw r1
        L88:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r3 = "removeSatelliteReadyCallback server not avalible"
            r4 = 4
            r1.<init>(r3, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.removeSatelliteReadyCallback():boolean");
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void setSatelliteEnable(int satellite, boolean enable) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("setSatelliteEnable server not avalible", 4);
        }
        try {
            binder.setSatelliteEnable(this.mContext.getPackageName(), satellite, enable);
        } catch (RemoteException e) {
            Rlog.d(TAG, "setSatelliteEnable e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean isSatelliteSupport() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("isSatelliteSupportOnDevice server not avalible", 4);
        }
        try {
            return binder.isSatelliteSupportOnDevice(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "isSatelliteSupportOnDevice e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean isSatelliteEnable() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("isSatelliteEnable server not avalible", 4);
        }
        try {
            return binder.isSatelliteEnable(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "isSatelliteEnable e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void setSatelliteActiveSlotId(int slotId) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("setSatelliteActiveSlotId server not avalible", 4);
        }
        try {
            binder.setSatelliteActiveSlotId(this.mContext.getPackageName(), slotId);
        } catch (RemoteException e) {
            Rlog.d(TAG, "setSatelliteActiveSlotId e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void resetSatelliteLocation() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("resetSatelliteLocation server not avalible", 4);
        }
        try {
            binder.resetSatelliteLocation(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "resetSatelliteLocation e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void setSatellitePower(boolean on) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("setSatellitePower server not avalible", 4);
        }
        try {
            binder.setSatellitePower(this.mContext.getPackageName(), on);
        } catch (RemoteException e) {
            Rlog.d(TAG, "setSatellitePower e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void requestSatelliteSearchNetwork() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("requestSatelliteSearchNetwork server not avalible", 4);
        }
        try {
            binder.requestSatelliteSearchNetwork(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "requestSatelliteSearchNetwork e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void stopSatelliteSearchNetwork() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("stopSatelliteSearchNetwork server not avalible", 4);
        }
        try {
            binder.stopSatelliteSearchNetwork(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "stopSatelliteSearchNetwork e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean isSatelliteInCall() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("isSatelliteInCall server not avalible", 4);
        }
        try {
            return binder.isSatelliteInCall(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "isSatelliteInCall e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean isSatelliteInSms() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("isSatelliteInSms server not avalible", 4);
        }
        try {
            return binder.isSatelliteInSms(this.mContext.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "isSatelliteInSms e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public SatelliteSignalStrength getSatelliteSignalStrength() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("getSatelliteSignalStrength server not avalible", 4);
        }
        try {
            return binder.getSatelliteSignalStrength();
        } catch (RemoteException e) {
            Rlog.d(TAG, "getSatelliteSignalStrength e = " + e.getMessage());
            return new SatelliteSignalStrength();
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public SatelliteServiceState getSatelliteServiceState() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("getSatelliteServiceState server not avalible", 4);
        }
        try {
            return binder.getSatelliteServiceState();
        } catch (RemoteException e) {
            Rlog.d(TAG, "getSatelliteServiceState e = " + e.getMessage());
            return new SatelliteServiceState();
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public int getAudioAntennaType() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("getAudioAntennaType server not avalible", 4);
        }
        try {
            return binder.getAudioAntennaType();
        } catch (RemoteException e) {
            Rlog.d(TAG, "getAudioAntennaType e = " + e.getMessage());
            return 1;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void setAudioAntennaType(int type) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder != null) {
            try {
                Rlog.d(TAG, "setAudioAntennaType type = " + type);
                binder.setAudioAntennaType(type);
                return;
            } catch (RemoteException e) {
                Rlog.d(TAG, "setAudioAntennaType e = " + e.getMessage());
                return;
            }
        }
        throw new EvolutionException("setAudioAntennaType server not avalible", 4);
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void requestSetPriorArfcns(String arfcns, Message result) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder != null) {
            try {
                Rlog.d(TAG, "requestSetPriorArfcns arfcns = " + arfcns);
                result.replyTo = new Messenger(result.getTarget());
                binder.requestSetPriorArfcns(this.mContext.getPackageName(), arfcns, result);
                return;
            } catch (RemoteException e) {
                Rlog.d(TAG, "requestSetPriorArfcns e = " + e.getMessage());
                return;
            }
        }
        throw new EvolutionException("requestSetPriorArfcns server not avalible", 4);
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean isRsmcEnabled() {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return false;
        }
        try {
            return binder.isRsmcEnabled();
        } catch (RemoteException e) {
            Rlog.d(TAG, "isRsmcEnabled e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public boolean setRsmcEnabled(boolean enabled) {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return false;
        }
        try {
            return binder.setRsmcEnabled(enabled);
        } catch (RemoteException e) {
            Rlog.d(TAG, "setRsmcEnabled e = " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public int getRsmcOperator() {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return 0;
        }
        try {
            return binder.getRsmcOperator();
        } catch (RemoteException e) {
            Rlog.d(TAG, "getRsmcOperator e = " + e.getMessage());
            return 0;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void setRsmcOperator(int opr) {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return;
        }
        try {
            binder.setRsmcOperator(opr);
        } catch (RemoteException e) {
            Rlog.d(TAG, "setRsmcOperator e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void requestRsmcUpdateEphemeris() {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return;
        }
        try {
            binder.requestRsmcUpdateEphemeris();
        } catch (RemoteException e) {
            Rlog.d(TAG, "requestRsmcUpdateEphemeris e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void requestRsmcKeyAuthResult(int operator, int param, Executor executor, OutcomeReceiver<RsmcKeyAuthResult, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("requestKeyAndAuthResult server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass1(null, executor, callback);
        try {
            binder.requestKeyAndAuthResult(operator, param, receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "requestRsmcKeyAuthResult e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass1 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass1.lambda$onReceiveResult$0(resultCode, outcomeReceiver, resultData);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, OutcomeReceiver callback, Bundle resultData) {
            if (resultCode == -1) {
                callback.onResult((RsmcKeyAuthResult) resultData.getParcelable("result"));
            } else {
                callback.onError(new EvolutionException("requestKeyAndAuthResult err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void startRsmcService(Executor executor, OutcomeReceiver<Boolean, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("startSmcService server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass2(null, executor, callback);
        try {
            binder.startRsmcService(receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "startSmcService e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass2 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass2.lambda$onReceiveResult$0(resultCode, resultData, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, Bundle resultData, OutcomeReceiver callback) {
            if (resultCode == -1) {
                int result = resultData.getInt("result");
                callback.onResult(Boolean.valueOf(result == 0));
            } else {
                callback.onError(new EvolutionException("startSmcService err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void stopRsmcService(Executor executor, OutcomeReceiver<Boolean, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("stopSmcService server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass3(null, executor, callback);
        try {
            binder.stopRsmcService(receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "stopSmcService e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass3 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass3.lambda$onReceiveResult$0(resultCode, resultData, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, Bundle resultData, OutcomeReceiver callback) {
            if (resultCode == -1) {
                int result = resultData.getInt("result");
                callback.onResult(Boolean.valueOf(result == 0));
            } else {
                callback.onError(new EvolutionException("stopSmcService err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public RsmcProductCapability queryRsmcProductCapability() {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return null;
        }
        try {
            return binder.queryRsmcProductCapability();
        } catch (RemoteException e) {
            Rlog.d(TAG, "queryProductCapability e = " + e.getMessage());
            return null;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public RsmcAllowQueryResult queryRsmcAllowedSendState(int operator, int param) {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return null;
        }
        try {
            return binder.queryRsmcAllowedSendState(operator, param);
        } catch (RemoteException e) {
            Rlog.d(TAG, "queryNextAllowedSendTime e = " + e.getMessage());
            return null;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public RsmcAllowQueryResult queryRsmcAllowedReceiveState(int operator, int param) {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            return null;
        }
        try {
            return binder.queryRsmcAllowedReceiveState(operator, param);
        } catch (RemoteException e) {
            Rlog.d(TAG, "queryNextAllowedReceiveTime e = " + e.getMessage());
            return null;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void sendRsmcMessage(int operator, RsmcMessage message, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("sendSmcMessage server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass4(null, executor, callback);
        try {
            binder.sendRsmcMessage(operator, message, receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "sendSmcMessage e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass4 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass4.lambda$onReceiveResult$0(resultCode, resultData, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, Bundle resultData, OutcomeReceiver callback) {
            if (resultCode == -1) {
                int result = resultData.getInt("result");
                callback.onResult(Integer.valueOf(result));
            } else {
                callback.onError(new EvolutionException("sendSmcMessage err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void receiveRsmcMessage(int operator, int idx, int param, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("receiveRsmcMessage server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass5(null, executor, callback);
        try {
            binder.receiveRsmcMessage(operator, idx, param, receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "receiveRsmcMessage e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass5 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass5.lambda$onReceiveResult$0(resultCode, resultData, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, Bundle resultData, OutcomeReceiver callback) {
            if (resultCode == -1) {
                int result = resultData.getInt("result");
                callback.onResult(Integer.valueOf(result));
            } else {
                callback.onError(new EvolutionException("receiveRsmcMessage err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void syncRsmcMessageWhenOnline(int operator, int param, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("syncRsmcMessageWhenOnline server not avalible", 4);
        }
        ResultReceiver receiver = new AnonymousClass6(null, executor, callback);
        try {
            binder.syncRsmcMessageWhenOnline(operator, param, receiver);
        } catch (RemoteException e) {
            Rlog.d(TAG, "syncRsmcMessageWhenOnline e = " + e.getMessage());
        }
    }

    /* renamed from: com.oplus.internal.evolution.Satellite$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class AnonymousClass6 extends ResultReceiver {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(Handler handler, Executor executor, OutcomeReceiver outcomeReceiver) {
            super(handler);
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, final Bundle resultData) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: com.oplus.internal.evolution.Satellite$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Satellite.AnonymousClass6.lambda$onReceiveResult$0(resultCode, resultData, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onReceiveResult$0(int resultCode, Bundle resultData, OutcomeReceiver callback) {
            if (resultCode == -1) {
                int result = resultData.getInt("result");
                callback.onResult(Integer.valueOf(result));
            } else {
                callback.onError(new EvolutionException("sendSmcMessage err", resultCode));
            }
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public int getCurrentTemperature(int type) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("getCurrentTemperature server not avalible", 4);
        }
        try {
            return binder.getCurrentTemperature(this.mContext.getPackageName(), type);
        } catch (RemoteException e) {
            Rlog.d(TAG, "getCurrentTemperature e = " + e.getMessage());
            return Integer.MAX_VALUE;
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void notifyOperateStatus(int operator) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("notifyOperateStatus server not avalible", 4);
        }
        try {
            binder.notifyOperateStatus(operator);
        } catch (RemoteException e) {
            Rlog.d(TAG, "getCurrentTemperature e = " + e.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "setSmcCallback ret = " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (0 != 0) goto L20;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean setSmcCallback(com.oplus.evolution.SatelliteRsmcClientCallback r8) throws com.oplus.evolution.EvolutionException {
        /*
            r7 = this;
            java.lang.String r0 = "setSmcCallback"
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r0 = r7.mEvolutionCache
            android.os.IInterface r0 = r0.getBinder()
            com.oplus.internal.evolution.IEvolution r0 = (com.oplus.internal.evolution.IEvolution) r0
            if (r0 == 0) goto L71
            r2 = 0
            com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub r3 = r7.mSatelliteRsmcClientCallback
            if (r3 != 0) goto L21
            com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub r3 = new com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub
            android.content.Context r4 = r7.mContext
            r3.<init>(r4, r8)
            r7.mSatelliteRsmcClientCallback = r3
            goto L26
        L21:
            com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub r3 = r7.mSatelliteRsmcClientCallback
            r3.setCallback(r8)
        L26:
            r3 = 0
            com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub r4 = r7.mSatelliteRsmcClientCallback     // Catch: java.lang.Throwable -> L32 android.os.RemoteException -> L34
            r0.setSmcCallback(r4)     // Catch: java.lang.Throwable -> L32 android.os.RemoteException -> L34
            r2 = 1
            if (r2 != 0) goto L54
        L2f:
            r7.mSatelliteRsmcClientCallback = r3
            goto L54
        L32:
            r1 = move-exception
            goto L6c
        L34:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r5.<init>()     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = "setSmcCallback ex = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L32
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L32
            android.telephony.Rlog.d(r1, r5)     // Catch: java.lang.Throwable -> L32
            r2 = 0
            if (r2 != 0) goto L54
            goto L2f
        L54:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "setSmcCallback ret = "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r3 = r3.toString()
            android.telephony.Rlog.d(r1, r3)
            return r2
        L6c:
            if (r2 != 0) goto L70
            r7.mSatelliteRsmcClientCallback = r3
        L70:
            throw r1
        L71:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r2 = "setSmcCallback server not avalible"
            r3 = 4
            r1.<init>(r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.setSmcCallback(com.oplus.evolution.SatelliteRsmcClientCallback):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        android.telephony.Rlog.d(com.oplus.internal.evolution.Satellite.TAG, "removeSmcCallback ret = " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (0 == 0) goto L20;
     */
    @Override // com.oplus.evolution.SatelliteProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean removeSmcCallback() throws com.oplus.evolution.EvolutionException {
        /*
            r7 = this;
            java.lang.String r0 = "removeSmcCallback"
            java.lang.String r1 = "Satellite"
            android.telephony.Rlog.d(r1, r0)
            com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub r0 = r7.mSatelliteRsmcClientCallback
            if (r0 != 0) goto L14
            java.lang.String r0 = "removeSmcCallback callback not register"
            android.telephony.Rlog.d(r1, r0)
            r0 = 0
            return r0
        L14:
            r0 = 0
            android.telephony.BinderCacheManager<com.oplus.internal.evolution.IEvolution> r2 = r7.mEvolutionCache
            android.os.IInterface r2 = r2.getBinder()
            com.oplus.internal.evolution.IEvolution r2 = (com.oplus.internal.evolution.IEvolution) r2
            if (r2 == 0) goto L68
            r3 = 0
            r2.removeSmcCallback()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r0 = 1
            if (r0 == 0) goto L4b
        L26:
            r7.mSatelliteRsmcClientCallback = r3
            goto L4b
        L29:
            r1 = move-exception
            goto L63
        L2b:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r5.<init>()     // Catch: java.lang.Throwable -> L29
            java.lang.String r6 = "removeSmcCallback ex = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L29
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L29
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L29
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L29
            android.telephony.Rlog.d(r1, r5)     // Catch: java.lang.Throwable -> L29
            r0 = 0
            if (r0 == 0) goto L4b
            goto L26
        L4b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "removeSmcCallback ret = "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            android.telephony.Rlog.d(r1, r3)
            return r0
        L63:
            if (r0 == 0) goto L67
            r7.mSatelliteRsmcClientCallback = r3
        L67:
            throw r1
        L68:
            com.oplus.evolution.EvolutionException r1 = new com.oplus.evolution.EvolutionException
            java.lang.String r3 = "removeSmcCallback server not avalible"
            r4 = 4
            r1.<init>(r3, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.internal.evolution.Satellite.removeSmcCallback():boolean");
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void querySmcState() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("querySmcState server not avalible", 4);
        }
        try {
            binder.querySmcState();
        } catch (RemoteException e) {
            Rlog.d(TAG, "querySmcState e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void writeRsmcFile(int pathType, int len, byte[] data) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("writeRsmcFile server not avalible", 4);
        }
        try {
            binder.writeRsmcFile(pathType, len, data);
        } catch (RemoteException e) {
            Rlog.d(TAG, "writeRsmcFile e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void readRsmcFile(int pathType) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("readRsmcFile server not avalible", 4);
        }
        try {
            binder.readRsmcFile(pathType);
        } catch (RemoteException e) {
            Rlog.d(TAG, "readRsmcFile e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public void sendSmcData(int type, int len, byte[] val) throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("sendSmcData server not avalible", 4);
        }
        try {
            binder.sendSmcData(type, len, val);
        } catch (RemoteException e) {
            Rlog.d(TAG, "sendSmcData e = " + e.getMessage());
        }
    }

    @Override // com.oplus.evolution.SatelliteProxy
    public PersistableBundle getSatelliteConfig() throws EvolutionException {
        IEvolution binder = (IEvolution) this.mEvolutionCache.getBinder();
        if (binder == null) {
            throw new EvolutionException("sendSmcData server not avalible", 4);
        }
        try {
            return binder.getSatelliteConfig();
        } catch (RemoteException e) {
            Rlog.d(TAG, "getSatelliteConfig e = " + e.getMessage());
            return null;
        }
    }
}
