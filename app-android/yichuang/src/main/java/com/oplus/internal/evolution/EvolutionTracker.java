package com.oplus.internal.evolution;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.telephony.Rlog;
import com.oplus.internal.evolution.EvolutionTracker;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class EvolutionTracker<T extends IInterface> extends Handler {
    protected final String TAG;
    protected final Context mContext;
    protected final Executor mExecutor;
    protected final CopyOnWriteArrayList<EvolutionTracker<T>.CallbackRecord> mRecords;
    protected final CopyOnWriteArrayList<IBinder> mRemoveList;

    protected abstract void notifyNow(Set<Integer> set, T t);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class CallbackRecord {
        public IBinder mBinder;
        public T mCallback;
        int mCallerPid;
        int mCallerUid;
        String mCallingPackage;
        EvolutionTracker<T>.CallbackDeathRecipient mDeathRecipient;
        Set<Integer> mEventList;

        public CallbackRecord() {
        }

        public boolean matchEvent(int event) {
            return this.mCallback != null && this.mEventList.contains(Integer.valueOf(event));
        }

        public String toString() {
            return "CallbackRecord [CallingPackage=" + this.mCallingPackage + ", Binder=" + this.mBinder + ", Callback=" + this.mCallback + ", CallerUid=" + this.mCallerUid + ", CallerPid=" + this.mCallerPid + ", EventList=" + this.mEventList + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class CallbackDeathRecipient implements IBinder.DeathRecipient {
        private final IBinder mMyBinder;
        private final String mPkName;

        public CallbackDeathRecipient(String packName, IBinder binder) {
            this.mMyBinder = binder;
            this.mPkName = packName;
            try {
                EvolutionTracker.this.logd("linkToDeath : mMyBinder = " + this.mMyBinder);
                this.mMyBinder.linkToDeath(this, 0);
            } catch (RemoteException e) {
                Rlog.d(EvolutionTracker.this.TAG, "CallbackDeathRecipient ex = " + e.getMessage());
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            EvolutionTracker.this.logd("binderDied : mMyBinder = " + this.mMyBinder + " of " + this.mPkName);
            EvolutionTracker.this.lambda$handleRemoveList$0(this.mMyBinder);
        }
    }

    public EvolutionTracker(Context context) {
        super(context.getMainLooper());
        this.TAG = getClass().getSimpleName();
        this.mRemoveList = new CopyOnWriteArrayList<>();
        this.mRecords = new CopyOnWriteArrayList<>();
        this.mContext = context;
        this.mExecutor = new Executor() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda8
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                EvolutionTracker.this.post(runnable);
            }
        };
    }

    protected void handleRemoveList() {
        this.mRemoveList.stream().forEach(new Consumer() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                EvolutionTracker.this.lambda$handleRemoveList$0((IBinder) obj);
            }
        });
        this.mRemoveList.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$remove$1(IBinder binder, CallbackRecord r) {
        return r.mBinder == binder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: remove, reason: merged with bridge method [inline-methods] */
    public void lambda$handleRemoveList$0(final IBinder binder) {
        this.mRecords.stream().filter(new Predicate() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return EvolutionTracker.lambda$remove$1(binder, (EvolutionTracker.CallbackRecord) obj);
            }
        }).findFirst().ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                r1.mBinder.unlinkToDeath(((EvolutionTracker.CallbackRecord) obj).mDeathRecipient, 0);
            }
        });
        this.mRecords.removeIf(new Predicate() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return EvolutionTracker.lambda$remove$3(binder, (EvolutionTracker.CallbackRecord) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$remove$3(IBinder binder, CallbackRecord r) {
        return r.mBinder == binder;
    }

    public boolean registerCallback(String pkName, int[] events, final T callback) {
        logd("registerStatelliteCallback from pkName = " + pkName + " with events size = " + events.length + " in callback = " + callback.asBinder());
        synchronized (this.mRecords) {
            Set<Integer> eventList = (Set) Arrays.stream(events).boxed().collect(Collectors.toSet());
            if (eventList.isEmpty()) {
                logd("registerStatelliteCallback events as empty");
                return false;
            }
            Optional<EvolutionTracker<T>.CallbackRecord> record = this.mRecords.stream().filter(new Predicate() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda7
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return EvolutionTracker.lambda$registerCallback$4(callback, (EvolutionTracker.CallbackRecord) obj);
                }
            }).findFirst();
            if (record.isPresent()) {
                logd("registerStatelliteCallback callback register already only update event list and callback");
                record.get().mEventList = eventList;
                record.get().mCallback = callback;
                notifyNow(eventList, callback);
                return true;
            }
            EvolutionTracker<T>.CallbackRecord rCb = new CallbackRecord();
            rCb.mCallingPackage = pkName;
            rCb.mBinder = callback.asBinder();
            rCb.mCallback = callback;
            rCb.mCallerUid = Binder.getCallingUid();
            rCb.mCallerPid = Binder.getCallingPid();
            rCb.mEventList = eventList;
            rCb.mDeathRecipient = new CallbackDeathRecipient(pkName, callback.asBinder());
            this.mRecords.add(rCb);
            notifyNow(eventList, callback);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$registerCallback$4(IInterface callback, CallbackRecord r) {
        return r.mBinder == callback.asBinder();
    }

    public boolean unregisterCallback(String pkName, final T callback) {
        logd("unregisterStatelliteCallback from pkName = " + pkName + " in callback = " + callback.asBinder());
        synchronized (this.mRecords) {
            Optional<EvolutionTracker<T>.CallbackRecord> record = this.mRecords.stream().filter(new Predicate() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return EvolutionTracker.lambda$unregisterCallback$5(callback, (EvolutionTracker.CallbackRecord) obj);
                }
            }).findFirst();
            if (!record.isPresent()) {
                logd("unregisterStatelliteCallback callbcak not found");
                return false;
            }
            final EvolutionTracker<T>.CallbackRecord recordCb = record.get();
            recordCb.mBinder.unlinkToDeath(recordCb.mDeathRecipient, 0);
            this.mRecords.removeIf(new Predicate() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda3
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return EvolutionTracker.lambda$unregisterCallback$6(EvolutionTracker.CallbackRecord.this, (EvolutionTracker.CallbackRecord) obj);
                }
            });
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$unregisterCallback$5(IInterface callback, CallbackRecord r) {
        return r.mBinder == callback.asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$unregisterCallback$6(CallbackRecord recordCb, CallbackRecord r) {
        return r.mBinder == recordCb.mBinder;
    }

    public void runWithRecordLocked(Runnable run) {
        synchronized (this.mRecords) {
            run.run();
        }
    }

    protected void dumpRecord() {
        logd("dumpRecord : ");
        this.mRecords.stream().forEach(new Consumer() { // from class: com.oplus.internal.evolution.EvolutionTracker$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                EvolutionTracker.this.lambda$dumpRecord$7((EvolutionTracker.CallbackRecord) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dumpRecord$7(CallbackRecord r) {
        logd(r.toString());
    }

    protected void logd(String msg) {
        Rlog.d(this.TAG, msg);
    }
}
