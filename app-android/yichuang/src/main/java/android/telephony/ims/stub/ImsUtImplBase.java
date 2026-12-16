package android.telephony.ims.stub;

import android.annotation.SystemApi;
import android.app.PendingIntent$;
import android.os.Bundle;
import android.os.RemoteException;
import android.telephony.ims.ImsUtListener;
import android.telephony.ims.stub.ImsUtImplBase;
import android.util.Log;
import com.android.ims.internal.IImsUt;
import com.android.ims.internal.IImsUtListener;
import com.android.internal.telephony.util.TelephonyUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ImsUtImplBase {
    public static final int CALL_BARRING_ALL = 7;
    public static final int CALL_BARRING_ALL_INCOMING = 1;
    public static final int CALL_BARRING_ALL_OUTGOING = 2;
    public static final int CALL_BARRING_ANONYMOUS_INCOMING = 6;
    public static final int CALL_BARRING_INCOMING_ALL_SERVICES = 9;
    public static final int CALL_BARRING_OUTGOING_ALL_SERVICES = 8;
    public static final int CALL_BARRING_OUTGOING_INTL = 3;
    public static final int CALL_BARRING_OUTGOING_INTL_EXCL_HOME = 4;
    public static final int CALL_BARRING_SPECIFIC_INCOMING_CALLS = 10;
    public static final int CALL_BLOCKING_INCOMING_WHEN_ROAMING = 5;
    public static final int INVALID_RESULT = -1;
    private static final String TAG = "ImsUtImplBase";
    private Executor mExecutor = new PendingIntent$.ExternalSyntheticLambda0();
    private final IImsUt.Stub mServiceImpl = new AnonymousClass1();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public @interface CallBarringMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.telephony.ims.stub.ImsUtImplBase$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public class AnonymousClass1 extends IImsUt.Stub {
        private final Object mLock = new Object();
        private ImsUtListener mUtListener;

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$close$0() {
            ImsUtImplBase.this.close();
        }

        @Override // com.android.ims.internal.IImsUt
        public void close() throws RemoteException {
            executeMethodAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    ImsUtImplBase.AnonymousClass1.this.lambda$close$0();
                }
            }, "close");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallBarring$1(int cbType) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallBarring(cbType));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallBarring(final int cbType) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda9
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCallBarring$1;
                    lambda$queryCallBarring$1 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCallBarring$1(cbType);
                    return lambda$queryCallBarring$1;
                }
            }, "queryCallBarring")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallForward$2(int condition, String number) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallForward(condition, number));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallForward(final int condition, final String number) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda5
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCallForward$2;
                    lambda$queryCallForward$2 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCallForward$2(condition, number);
                    return lambda$queryCallForward$2;
                }
            }, "queryCallForward")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCFForServiceClass$3(int condition, String number, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.queryCFForServiceClass(condition, number, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCFForServiceClass(final int condition, final String number, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda11
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCFForServiceClass$3;
                    lambda$queryCFForServiceClass$3 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCFForServiceClass$3(condition, number, serviceClass);
                    return lambda$queryCFForServiceClass$3;
                }
            }, "queryCFForServiceClass")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallWaiting$4() {
            return Integer.valueOf(ImsUtImplBase.this.queryCallWaiting());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallWaiting() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCallWaiting$4;
                    lambda$queryCallWaiting$4 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCallWaiting$4();
                    return lambda$queryCallWaiting$4;
                }
            }, "queryCallWaiting")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCLIR$5() {
            return Integer.valueOf(ImsUtImplBase.this.queryCLIR());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCLIR() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda3
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCLIR$5;
                    lambda$queryCLIR$5 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCLIR$5();
                    return lambda$queryCLIR$5;
                }
            }, "queryCLIR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCLIP$6() {
            return Integer.valueOf(ImsUtImplBase.this.queryCLIP());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCLIP() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda2
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCLIP$6;
                    lambda$queryCLIP$6 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCLIP$6();
                    return lambda$queryCLIP$6;
                }
            }, "queryCLIP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCOLR$7() {
            return Integer.valueOf(ImsUtImplBase.this.queryCOLR());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCOLR() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda10
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCOLR$7;
                    lambda$queryCOLR$7 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCOLR$7();
                    return lambda$queryCOLR$7;
                }
            }, "queryCOLR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCOLP$8() {
            return Integer.valueOf(ImsUtImplBase.this.queryCOLP());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCOLP() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCOLP$8;
                    lambda$queryCOLP$8 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCOLP$8();
                    return lambda$queryCOLP$8;
                }
            }, "queryCOLP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$transact$9(Bundle ssInfo) {
            return Integer.valueOf(ImsUtImplBase.this.transact(ssInfo));
        }

        @Override // com.android.ims.internal.IImsUt
        public int transact(final Bundle ssInfo) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda15
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$transact$9;
                    lambda$transact$9 = ImsUtImplBase.AnonymousClass1.this.lambda$transact$9(ssInfo);
                    return lambda$transact$9;
                }
            }, "transact")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarring$10(int cbType, int action, String[] barrList) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarring(cbType, action, barrList));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarring(final int cbType, final int action, final String[] barrList) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda8
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCallBarring$10;
                    lambda$updateCallBarring$10 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCallBarring$10(cbType, action, barrList);
                    return lambda$updateCallBarring$10;
                }
            }, "updateCallBarring")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallForward$11(int action, int condition, String number, int serviceClass, int timeSeconds) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallForward(action, condition, number, serviceClass, timeSeconds));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallForward(final int action, final int condition, final String number, final int serviceClass, final int timeSeconds) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda16
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCallForward$11;
                    lambda$updateCallForward$11 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCallForward$11(action, condition, number, serviceClass, timeSeconds);
                    return lambda$updateCallForward$11;
                }
            }, "updateCallForward")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallWaiting$12(boolean enable, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallWaiting(enable, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallWaiting(final boolean enable, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda17
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCallWaiting$12;
                    lambda$updateCallWaiting$12 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCallWaiting$12(enable, serviceClass);
                    return lambda$updateCallWaiting$12;
                }
            }, "updateCallWaiting")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCLIR$13(int clirMode) {
            return Integer.valueOf(ImsUtImplBase.this.updateCLIR(clirMode));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCLIR(final int clirMode) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCLIR$13;
                    lambda$updateCLIR$13 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCLIR$13(clirMode);
                    return lambda$updateCLIR$13;
                }
            }, "updateCLIR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCLIP$14(boolean enable) {
            return Integer.valueOf(ImsUtImplBase.this.updateCLIP(enable));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCLIP(final boolean enable) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda22
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCLIP$14;
                    lambda$updateCLIP$14 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCLIP$14(enable);
                    return lambda$updateCLIP$14;
                }
            }, "updateCLIP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCOLR$15(int presentation) {
            return Integer.valueOf(ImsUtImplBase.this.updateCOLR(presentation));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCOLR(final int presentation) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda12
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCOLR$15;
                    lambda$updateCOLR$15 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCOLR$15(presentation);
                    return lambda$updateCOLR$15;
                }
            }, "updateCOLR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCOLP$16(boolean enable) {
            return Integer.valueOf(ImsUtImplBase.this.updateCOLP(enable));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCOLP(final boolean enable) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda13
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCOLP$16;
                    lambda$updateCOLP$16 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCOLP$16(enable);
                    return lambda$updateCOLP$16;
                }
            }, "updateCOLP")).intValue();
        }

        @Override // com.android.ims.internal.IImsUt
        public void setListener(final IImsUtListener listener) throws RemoteException {
            executeMethodAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ImsUtImplBase.AnonymousClass1.this.lambda$setListener$17(listener);
                }
            }, "setListener");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setListener$17(IImsUtListener listener) {
            if (this.mUtListener != null && !this.mUtListener.getListenerInterface().asBinder().isBinderAlive()) {
                Log.w(ImsUtImplBase.TAG, "setListener: discarding dead Binder");
                this.mUtListener = null;
            }
            if (this.mUtListener != null && listener != null && Objects.equals(this.mUtListener.getListenerInterface().asBinder(), listener.asBinder())) {
                return;
            }
            if (listener == null) {
                this.mUtListener = null;
            } else if (listener != null && this.mUtListener == null) {
                this.mUtListener = new ImsUtListener(listener);
            } else {
                Log.w(ImsUtImplBase.TAG, "setListener is being called when there is already an active listener");
                this.mUtListener = new ImsUtListener(listener);
            }
            ImsUtImplBase.this.setListener(this.mUtListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallBarringForServiceClass$18(int cbType, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallBarringForServiceClass(cbType, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallBarringForServiceClass(final int cbType, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda21
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$queryCallBarringForServiceClass$18;
                    lambda$queryCallBarringForServiceClass$18 = ImsUtImplBase.AnonymousClass1.this.lambda$queryCallBarringForServiceClass$18(cbType, serviceClass);
                    return lambda$queryCallBarringForServiceClass$18;
                }
            }, "queryCallBarringForServiceClass")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarringForServiceClass$19(int cbType, int action, String[] barrList, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarringForServiceClass(cbType, action, barrList, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarringForServiceClass(final int cbType, final int action, final String[] barrList, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda18
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCallBarringForServiceClass$19;
                    lambda$updateCallBarringForServiceClass$19 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCallBarringForServiceClass$19(cbType, action, barrList, serviceClass);
                    return lambda$updateCallBarringForServiceClass$19;
                }
            }, "updateCallBarringForServiceClass")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarringWithPassword$20(int cbType, int action, String[] barrList, int serviceClass, String password) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarringWithPassword(cbType, action, barrList, serviceClass, password));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarringWithPassword(final int cbType, final int action, final String[] barrList, final int serviceClass, final String password) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    Integer lambda$updateCallBarringWithPassword$20;
                    lambda$updateCallBarringWithPassword$20 = ImsUtImplBase.AnonymousClass1.this.lambda$updateCallBarringWithPassword$20(cbType, action, barrList, serviceClass, password);
                    return lambda$updateCallBarringWithPassword$20;
                }
            }, "updateCallBarringWithPassword")).intValue();
        }

        private void executeMethodAsync(final Runnable r, String errorLogName) throws RemoteException {
            try {
                CompletableFuture.runAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda19
                    @Override // java.lang.Runnable
                    public final void run() {
                        TelephonyUtils.runWithCleanCallingIdentity(r);
                    }
                }, ImsUtImplBase.this.mExecutor).join();
            } catch (CancellationException | CompletionException e) {
                Log.w(ImsUtImplBase.TAG, "ImsUtImplBase Binder - " + errorLogName + " exception: " + e.getMessage());
                throw new RemoteException(e.getMessage());
            }
        }

        private <T> T executeMethodAsyncForResult(final Supplier<T> r, String errorLogName) throws RemoteException {
            CompletableFuture<T> future = CompletableFuture.supplyAsync(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda20
                @Override // java.util.function.Supplier
                public final Object get() {
                    Object runWithCleanCallingIdentity;
                    runWithCleanCallingIdentity = TelephonyUtils.runWithCleanCallingIdentity(r);
                    return runWithCleanCallingIdentity;
                }
            }, ImsUtImplBase.this.mExecutor);
            try {
                return future.get();
            } catch (InterruptedException | ExecutionException e) {
                Log.w(ImsUtImplBase.TAG, "ImsUtImplBase Binder - " + errorLogName + " exception: " + e.getMessage());
                throw new RemoteException(e.getMessage());
            }
        }
    }

    public void close() {
    }

    public int queryCallBarring(int cbType) {
        return -1;
    }

    public int queryCallBarringForServiceClass(int cbType, int serviceClass) {
        return -1;
    }

    public int queryCallForward(int condition, String number) {
        return -1;
    }

    public int queryCFForServiceClass(int condition, String number, int serviceClass) {
        return -1;
    }

    public int queryCallWaiting() {
        return -1;
    }

    public int queryCLIR() {
        return queryClir();
    }

    public int queryCLIP() {
        return queryClip();
    }

    public int queryCOLR() {
        return queryColr();
    }

    public int queryCOLP() {
        return queryColp();
    }

    public int queryClir() {
        return -1;
    }

    public int queryClip() {
        return -1;
    }

    public int queryColr() {
        return -1;
    }

    public int queryColp() {
        return -1;
    }

    public int transact(Bundle ssInfo) {
        return -1;
    }

    public int updateCallBarring(int cbType, int action, String[] barrList) {
        return -1;
    }

    public int updateCallBarringForServiceClass(int cbType, int action, String[] barrList, int serviceClass) {
        return -1;
    }

    public int updateCallBarringWithPassword(int cbType, int action, String[] barrList, int serviceClass, String password) {
        return -1;
    }

    public int updateCallForward(int action, int condition, String number, int serviceClass, int timeSeconds) {
        return 0;
    }

    public int updateCallWaiting(boolean enable, int serviceClass) {
        return -1;
    }

    public int updateCLIR(int clirMode) {
        return updateClir(clirMode);
    }

    public int updateCLIP(boolean enable) {
        return updateClip(enable);
    }

    public int updateCOLR(int presentation) {
        return updateColr(presentation);
    }

    public int updateCOLP(boolean enable) {
        return updateColp(enable);
    }

    public int updateClir(int clirMode) {
        return -1;
    }

    public int updateClip(boolean enable) {
        return -1;
    }

    public int updateColr(int presentation) {
        return -1;
    }

    public int updateColp(boolean enable) {
        return -1;
    }

    public void setListener(ImsUtListener listener) {
    }

    public IImsUt getInterface() {
        return this.mServiceImpl;
    }

    public final void setDefaultExecutor(Executor executor) {
        this.mExecutor = executor;
    }
}
