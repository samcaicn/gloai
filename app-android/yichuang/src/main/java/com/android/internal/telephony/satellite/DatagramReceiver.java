package com.android.internal.telephony.satellite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Telephony;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.PersistentLogger;
import android.telephony.Rlog;
import android.telephony.satellite.ISatelliteDatagramCallback;
import android.telephony.satellite.SatelliteDatagram;
import android.telephony.satellite.SatelliteManager;
import android.util.Pair;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.IIntegerConsumer;
import com.android.internal.telephony.IVoidConsumer;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.data.AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.SatelliteStats;
import com.android.internal.telephony.satellite.DatagramReceiver;
import com.android.internal.telephony.satellite.metrics.ControllerMetricsStats;
import com.android.internal.telephony.satellite.metrics.SessionMetricsStats;
import com.android.internal.util.FunctionalUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.LongUnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DatagramReceiver extends Handler {
    private static AtomicLong mNextDatagramId = new AtomicLong(0);

    @NonNull
    private static DatagramReceiver sInstance;

    @NonNull
    private final ContentResolver mContentResolver;

    @NonNull
    private final Context mContext;

    @NonNull
    private final ControllerMetricsStats mControllerMetricsStats;

    @NonNull
    private final DatagramController mDatagramController;
    private long mDatagramTransferStartTime;

    @Nullable
    private DatagramReceiverHandlerRequest mDemoPollPendingSatelliteDatagramsRequest;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @GuardedBy({"mLock"})
    private boolean mIsAligned;
    private boolean mIsDemoMode;
    private final Object mLock;

    @NonNull
    private final Looper mLooper;
    private final ConcurrentHashMap<Long, Integer> mPendingAckCountHashMap;

    @Nullable
    private DatagramReceiverHandlerRequest mPendingPollSatelliteDatagramsRequest;

    @Nullable
    private PersistentLogger mPersistentLogger;
    private final ConcurrentHashMap<Integer, SatelliteDatagramListenerHandler> mSatelliteDatagramListenerHandlers;

    @NonNull
    private final SessionMetricsStats mSessionMetricsStats;

    @NonNull
    private SharedPreferences mSharedPreferences;

    public static DatagramReceiver make(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull DatagramController datagramController) {
        if (sInstance == null) {
            sInstance = new DatagramReceiver(context, looper, featureFlags, datagramController);
        }
        return sInstance;
    }

    @VisibleForTesting
    protected DatagramReceiver(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull DatagramController datagramController) {
        super(looper);
        this.mSharedPreferences = null;
        this.mDatagramTransferStartTime = 0L;
        this.mIsDemoMode = false;
        this.mIsAligned = false;
        this.mDemoPollPendingSatelliteDatagramsRequest = null;
        this.mPendingPollSatelliteDatagramsRequest = null;
        this.mLock = new Object();
        this.mPersistentLogger = null;
        this.mSatelliteDatagramListenerHandlers = new ConcurrentHashMap<>();
        this.mPendingAckCountHashMap = new ConcurrentHashMap<>();
        this.mContext = context;
        this.mLooper = looper;
        this.mFeatureFlags = featureFlags;
        this.mContentResolver = context.getContentResolver();
        this.mDatagramController = datagramController;
        this.mControllerMetricsStats = ControllerMetricsStats.getInstance();
        this.mSessionMetricsStats = SessionMetricsStats.getInstance();
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
        try {
            this.mSharedPreferences = context.getSharedPreferences(SatelliteController.SATELLITE_SHARED_PREF, 0);
        } catch (Exception e) {
            ploge("Cannot get default shared preferences: " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class DatagramReceiverHandlerRequest {

        @NonNull
        public Object argument;

        @NonNull
        public Phone phone;

        @Nullable
        public Object result;
        public int subId;

        DatagramReceiverHandlerRequest(Object obj, Phone phone, int i) {
            this.argument = obj;
            this.phone = phone;
            this.subId = i;
        }
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteDatagramListenerHandler extends Handler {
        public static final int EVENT_RECEIVED_ACK = 3;
        public static final int EVENT_RETRY_DELIVERING_RECEIVED_DATAGRAM = 2;
        public static final int EVENT_SATELLITE_DATAGRAM_RECEIVED = 1;

        @NonNull
        private final ConcurrentHashMap<IBinder, ISatelliteDatagramCallback> mListeners;
        private final int mSubId;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static final class DatagramRetryArgument {

            @NonNull
            public SatelliteDatagram datagram;
            public long datagramId;

            @NonNull
            public ISatelliteDatagramCallback listener;
            public int pendingCount;

            DatagramRetryArgument(long j, @NonNull SatelliteDatagram satelliteDatagram, int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
                this.datagramId = j;
                this.datagram = satelliteDatagram;
                this.pendingCount = i;
                this.listener = iSatelliteDatagramCallback;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || DatagramRetryArgument.class != obj.getClass()) {
                    return false;
                }
                DatagramRetryArgument datagramRetryArgument = (DatagramRetryArgument) obj;
                return this.datagramId == datagramRetryArgument.datagramId && this.datagram.equals(datagramRetryArgument.datagram) && this.pendingCount == datagramRetryArgument.pendingCount && this.listener.equals(datagramRetryArgument.listener);
            }
        }

        @VisibleForTesting
        public SatelliteDatagramListenerHandler(@NonNull Looper looper, int i) {
            super(looper);
            this.mSubId = i;
            this.mListeners = new ConcurrentHashMap<>();
        }

        public void addListener(@NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
            this.mListeners.put(iSatelliteDatagramCallback.asBinder(), iSatelliteDatagramCallback);
        }

        public void removeListener(@NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
            this.mListeners.remove(iSatelliteDatagramCallback.asBinder());
        }

        public boolean hasListeners() {
            return !this.mListeners.isEmpty();
        }

        public int getNumOfListeners() {
            return this.mListeners.size();
        }

        private int getTimeoutToReceiveAck() {
            return DatagramReceiver.sInstance.mContext.getResources().getInteger(17695023);
        }

        private long getDatagramId() {
            if (DatagramReceiver.sInstance.mSharedPreferences == null) {
                try {
                    DatagramReceiver.sInstance.mSharedPreferences = DatagramReceiver.sInstance.mContext.getSharedPreferences(SatelliteController.SATELLITE_SHARED_PREF, 0);
                } catch (Exception e) {
                    DatagramReceiver.loge("Cannot get default shared preferences: " + e);
                }
            }
            if (DatagramReceiver.sInstance.mSharedPreferences != null) {
                long j = (DatagramReceiver.sInstance.mSharedPreferences.getLong("satellite_datagram_id_key", DatagramReceiver.mNextDatagramId.get()) + 1) % DatagramController.MAX_DATAGRAM_ID;
                DatagramReceiver.mNextDatagramId.set(j);
                DatagramReceiver.sInstance.mSharedPreferences.edit().putLong("satellite_datagram_id_key", j).commit();
                return j;
            }
            DatagramReceiver.loge("Shared preferences is null - returning default datagramId");
            return DatagramReceiver.mNextDatagramId.getAndUpdate(new LongUnaryOperator() { // from class: com.android.internal.telephony.satellite.DatagramReceiver$SatelliteDatagramListenerHandler$$ExternalSyntheticLambda1
                @Override // java.util.function.LongUnaryOperator
                public final long applyAsLong(long j2) {
                    long lambda$getDatagramId$0;
                    lambda$getDatagramId$0 = DatagramReceiver.SatelliteDatagramListenerHandler.lambda$getDatagramId$0(j2);
                    return lambda$getDatagramId$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ long lambda$getDatagramId$0(long j) {
            return (j + 1) % DatagramController.MAX_DATAGRAM_ID;
        }

        private void insertDatagram(long j, @NonNull SatelliteDatagram satelliteDatagram) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("datagram_id", Long.valueOf(j));
            contentValues.put("datagram", satelliteDatagram.getSatelliteDatagram());
            if (DatagramReceiver.sInstance.mContentResolver.insert(Telephony.SatelliteDatagrams.CONTENT_URI, contentValues) == null) {
                DatagramReceiver.loge("Cannot insert datagram with datagramId: " + j);
                return;
            }
            DatagramReceiver.logd("Inserted datagram with datagramId: " + j);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0083 A[Catch: SQLException -> 0x0087, TRY_ENTER, TRY_LEAVE, TryCatch #1 {SQLException -> 0x0087, blocks: (B:3:0x0011, B:7:0x0083, B:14:0x0093, B:19:0x0090, B:22:0x0026, B:24:0x002d, B:26:0x003c, B:27:0x0053, B:5:0x0068, B:16:0x008b), top: B:2:0x0011, inners: #0, #2 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void deleteDatagram(long r8) {
            /*
                r7 = this;
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r0 = "datagram_id="
                r7.append(r0)
                r7.append(r8)
                java.lang.String r7 = r7.toString()
                com.android.internal.telephony.satellite.DatagramReceiver r0 = com.android.internal.telephony.satellite.DatagramReceiver.m1451$$Nest$sfgetsInstance()     // Catch: android.database.SQLException -> L87
                android.content.ContentResolver r1 = com.android.internal.telephony.satellite.DatagramReceiver.m1442$$Nest$fgetmContentResolver(r0)     // Catch: android.database.SQLException -> L87
                android.net.Uri r0 = android.provider.Telephony.SatelliteDatagrams.CONTENT_URI     // Catch: android.database.SQLException -> L87
                r5 = 0
                r6 = 0
                r3 = 0
                r2 = r0
                r4 = r7
                android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: android.database.SQLException -> L87
                if (r1 == 0) goto L68
                int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L51
                r3 = 1
                if (r2 != r3) goto L68
                com.android.internal.telephony.satellite.DatagramReceiver r2 = com.android.internal.telephony.satellite.DatagramReceiver.m1451$$Nest$sfgetsInstance()     // Catch: java.lang.Throwable -> L51
                android.content.ContentResolver r2 = com.android.internal.telephony.satellite.DatagramReceiver.m1442$$Nest$fgetmContentResolver(r2)     // Catch: java.lang.Throwable -> L51
                r3 = 0
                int r7 = r2.delete(r0, r7, r3)     // Catch: java.lang.Throwable -> L51
                if (r7 != 0) goto L53
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
                r7.<init>()     // Catch: java.lang.Throwable -> L51
                java.lang.String r0 = "Cannot delete datagram with datagramId: "
                r7.append(r0)     // Catch: java.lang.Throwable -> L51
                r7.append(r8)     // Catch: java.lang.Throwable -> L51
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L51
                com.android.internal.telephony.satellite.DatagramReceiver.m1453$$Nest$smloge(r7)     // Catch: java.lang.Throwable -> L51
                goto L81
            L51:
                r7 = move-exception
                goto L89
            L53:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
                r7.<init>()     // Catch: java.lang.Throwable -> L51
                java.lang.String r0 = "Deleted datagram with datagramId: "
                r7.append(r0)     // Catch: java.lang.Throwable -> L51
                r7.append(r8)     // Catch: java.lang.Throwable -> L51
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L51
                com.android.internal.telephony.satellite.DatagramReceiver.m1452$$Nest$smlogd(r7)     // Catch: java.lang.Throwable -> L51
                goto L81
            L68:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
                r7.<init>()     // Catch: java.lang.Throwable -> L51
                java.lang.String r0 = "Datagram with datagramId: "
                r7.append(r0)     // Catch: java.lang.Throwable -> L51
                r7.append(r8)     // Catch: java.lang.Throwable -> L51
                java.lang.String r8 = " is not present in DB."
                r7.append(r8)     // Catch: java.lang.Throwable -> L51
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L51
                com.android.internal.telephony.satellite.DatagramReceiver.m1453$$Nest$smloge(r7)     // Catch: java.lang.Throwable -> L51
            L81:
                if (r1 == 0) goto La8
                r1.close()     // Catch: android.database.SQLException -> L87
                goto La8
            L87:
                r7 = move-exception
                goto L94
            L89:
                if (r1 == 0) goto L93
                r1.close()     // Catch: java.lang.Throwable -> L8f
                goto L93
            L8f:
                r8 = move-exception
                r7.addSuppressed(r8)     // Catch: android.database.SQLException -> L87
            L93:
                throw r7     // Catch: android.database.SQLException -> L87
            L94:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "deleteDatagram SQLException e:"
                r8.append(r9)
                r8.append(r7)
                java.lang.String r7 = r8.toString()
                com.android.internal.telephony.satellite.DatagramReceiver.m1453$$Nest$smloge(r7)
            La8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.satellite.DatagramReceiver.SatelliteDatagramListenerHandler.deleteDatagram(long):void");
        }

        private void onSatelliteDatagramReceived(@NonNull final DatagramRetryArgument datagramRetryArgument) {
            try {
                datagramRetryArgument.listener.onSatelliteDatagramReceived(datagramRetryArgument.datagramId, datagramRetryArgument.datagram, datagramRetryArgument.pendingCount, new IVoidConsumer.Stub() { // from class: com.android.internal.telephony.satellite.DatagramReceiver.SatelliteDatagramListenerHandler.1
                    public void accept() {
                        DatagramReceiver.logd("acknowledgeSatelliteDatagramReceived: datagramId=" + datagramRetryArgument.datagramId);
                        SatelliteDatagramListenerHandler satelliteDatagramListenerHandler = SatelliteDatagramListenerHandler.this;
                        satelliteDatagramListenerHandler.sendMessage(satelliteDatagramListenerHandler.obtainMessage(3, datagramRetryArgument));
                    }
                });
            } catch (RemoteException e) {
                DatagramReceiver.logd("EVENT_SATELLITE_DATAGRAM_RECEIVED RemoteException: " + e);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) ((AsyncResult) message.obj).result;
                final SatelliteDatagram satelliteDatagram = (SatelliteDatagram) pair.first;
                final int intValue = ((Integer) pair.second).intValue();
                DatagramReceiver.logd("Received EVENT_SATELLITE_DATAGRAM_RECEIVED for subId=" + this.mSubId + " pendingCount:" + intValue);
                if (intValue <= 0 && satelliteDatagram == null) {
                    DatagramReceiver.sInstance.mDatagramController.updateReceiveStatus(this.mSubId, 6, intValue, 0);
                } else if (satelliteDatagram != null) {
                    DatagramReceiver.sInstance.mDatagramController.updateReceiveStatus(this.mSubId, 5, intValue, 0);
                    final long datagramId = getDatagramId();
                    DatagramReceiver.sInstance.mPendingAckCountHashMap.put(Long.valueOf(datagramId), Integer.valueOf(getNumOfListeners()));
                    insertDatagram(datagramId, satelliteDatagram);
                    this.mListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.DatagramReceiver$SatelliteDatagramListenerHandler$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            DatagramReceiver.SatelliteDatagramListenerHandler.this.lambda$handleMessage$1(datagramId, satelliteDatagram, intValue, (ISatelliteDatagramCallback) obj);
                        }
                    });
                }
                if (intValue <= 0) {
                    DatagramReceiver.sInstance.mDatagramController.updateReceiveStatus(this.mSubId, 0, intValue, 0);
                } else {
                    DatagramReceiver.sInstance.pollPendingSatelliteDatagramsInternal(this.mSubId, FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.DatagramReceiver.SatelliteDatagramListenerHandler.2
                        public void accept(int i2) {
                            DatagramReceiver.logd("pollPendingSatelliteDatagram result: " + i2);
                        }
                    })));
                }
                DatagramReceiver.sInstance.reportMetrics(satelliteDatagram, 0);
                return;
            }
            if (i == 2) {
                DatagramRetryArgument datagramRetryArgument = (DatagramRetryArgument) message.obj;
                DatagramReceiver.logd("Received EVENT_RETRY_DELIVERING_RECEIVED_DATAGRAM datagramId:" + datagramRetryArgument.datagramId);
                onSatelliteDatagramReceived(datagramRetryArgument);
                return;
            }
            if (i == 3) {
                DatagramRetryArgument datagramRetryArgument2 = (DatagramRetryArgument) message.obj;
                if (!DatagramReceiver.sInstance.mPendingAckCountHashMap.containsKey(Long.valueOf(datagramRetryArgument2.datagramId))) {
                    DatagramReceiver.logd("The datagram " + datagramRetryArgument2.datagramId + " should have been deleted.");
                    return;
                }
                int intValue2 = ((Integer) DatagramReceiver.sInstance.mPendingAckCountHashMap.get(Long.valueOf(datagramRetryArgument2.datagramId))).intValue() - 1;
                DatagramReceiver.sInstance.mPendingAckCountHashMap.put(Long.valueOf(datagramRetryArgument2.datagramId), Integer.valueOf(intValue2));
                DatagramReceiver.logd("Received EVENT_RECEIVED_ACK datagramId:" + datagramRetryArgument2.datagramId);
                removeMessages(2, datagramRetryArgument2);
                if (intValue2 <= 0) {
                    deleteDatagram(datagramRetryArgument2.datagramId);
                    DatagramReceiver.sInstance.mPendingAckCountHashMap.remove(Long.valueOf(datagramRetryArgument2.datagramId));
                    return;
                }
                return;
            }
            DatagramReceiver.loge("SatelliteDatagramListenerHandler unknown event: " + message.what);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleMessage$1(long j, SatelliteDatagram satelliteDatagram, int i, ISatelliteDatagramCallback iSatelliteDatagramCallback) {
            DatagramRetryArgument datagramRetryArgument = new DatagramRetryArgument(j, satelliteDatagram, i, iSatelliteDatagramCallback);
            onSatelliteDatagramReceived(datagramRetryArgument);
            sendMessageDelayed(obtainMessage(2, datagramRetryArgument), getTimeoutToReceiveAck());
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            SatelliteModemInterface.getInstance().pollPendingSatelliteDatagrams(obtainMessage(2, (DatagramReceiverHandlerRequest) message.obj));
            return;
        }
        if (i != 2) {
            if (i == 3) {
                handleEventSatelliteAlignedTimeout((DatagramReceiverHandlerRequest) message.obj);
                return;
            }
            if (i == 4) {
                handleEventDatagramWaitForConnectedStateTimedOut();
                return;
            }
            plogw("DatagramDispatcherHandler: unexpected message code: " + message.what);
            return;
        }
        AsyncResult asyncResult = (AsyncResult) message.obj;
        DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = (DatagramReceiverHandlerRequest) asyncResult.userObj;
        int satelliteError = SatelliteServiceUtils.getSatelliteError(asyncResult, "pollPendingSatelliteDatagrams");
        if (this.mIsDemoMode && satelliteError == 0) {
            SatelliteDatagram popDemoModeDatagram = this.mDatagramController.popDemoModeDatagram();
            SatelliteDatagramListenerHandler satelliteDatagramListenerHandler = this.mSatelliteDatagramListenerHandlers.get(Integer.valueOf(SatelliteServiceUtils.getValidSatelliteSubId(datagramReceiverHandlerRequest.subId, this.mContext)));
            if (satelliteDatagramListenerHandler != null) {
                satelliteDatagramListenerHandler.sendMessage(satelliteDatagramListenerHandler.obtainMessage(1, new AsyncResult((Object) null, new Pair(popDemoModeDatagram, 0), (Throwable) null)));
            } else {
                satelliteError = 6;
            }
        }
        plogd("EVENT_POLL_PENDING_SATELLITE_DATAGRAMS_DONE error: " + satelliteError);
        if (satelliteError != 0) {
            DatagramController datagramController = this.mDatagramController;
            datagramController.updateReceiveStatus(datagramReceiverHandlerRequest.subId, 7, datagramController.getReceivePendingCount(), satelliteError);
            DatagramController datagramController2 = this.mDatagramController;
            datagramController2.updateReceiveStatus(datagramReceiverHandlerRequest.subId, 0, datagramController2.getReceivePendingCount(), 0);
            reportMetrics(null, satelliteError);
        }
        ((Consumer) datagramReceiverHandlerRequest.argument).accept(Integer.valueOf(satelliteError));
    }

    public int registerForSatelliteDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        if (!SatelliteController.getInstance().isSatelliteSupportedViaOem()) {
            return 20;
        }
        int validSatelliteSubId = SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext);
        SatelliteDatagramListenerHandler satelliteDatagramListenerHandler = this.mSatelliteDatagramListenerHandlers.get(Integer.valueOf(validSatelliteSubId));
        if (satelliteDatagramListenerHandler == null) {
            satelliteDatagramListenerHandler = new SatelliteDatagramListenerHandler(this.mLooper, validSatelliteSubId);
            SatelliteModemInterface.getInstance().registerForSatelliteDatagramsReceived(satelliteDatagramListenerHandler, 1, null);
        }
        satelliteDatagramListenerHandler.addListener(iSatelliteDatagramCallback);
        this.mSatelliteDatagramListenerHandlers.put(Integer.valueOf(validSatelliteSubId), satelliteDatagramListenerHandler);
        return 0;
    }

    public void unregisterForSatelliteDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        int validSatelliteSubId = SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext);
        SatelliteDatagramListenerHandler satelliteDatagramListenerHandler = this.mSatelliteDatagramListenerHandlers.get(Integer.valueOf(validSatelliteSubId));
        if (satelliteDatagramListenerHandler != null) {
            satelliteDatagramListenerHandler.removeListener(iSatelliteDatagramCallback);
            if (satelliteDatagramListenerHandler.hasListeners()) {
                return;
            }
            this.mSatelliteDatagramListenerHandlers.remove(Integer.valueOf(validSatelliteSubId));
            SatelliteModemInterface.getInstance().unregisterForSatelliteDatagramsReceived(satelliteDatagramListenerHandler);
        }
    }

    public void pollPendingSatelliteDatagrams(int i, @NonNull Consumer<Integer> consumer) {
        if (!this.mDatagramController.isPollingInIdleState()) {
            plogd("pollPendingSatelliteDatagrams: satellite modem is busy receiving datagrams.");
            consumer.accept(22);
        } else {
            pollPendingSatelliteDatagramsInternal(i, consumer);
        }
    }

    private void handleSatelliteConnectedEvent() {
        synchronized (this.mLock) {
            try {
                if (isDatagramWaitForConnectedStateTimerStarted()) {
                    stopDatagramWaitForConnectedStateTimer();
                    DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = this.mPendingPollSatelliteDatagramsRequest;
                    if (datagramReceiverHandlerRequest == null) {
                        ploge("handleSatelliteConnectedEvent: mPendingPollSatelliteDatagramsRequest is null");
                    } else {
                        pollPendingSatelliteDatagramsInternal(datagramReceiverHandlerRequest.subId, (Consumer) datagramReceiverHandlerRequest.argument);
                        this.mPendingPollSatelliteDatagramsRequest = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pollPendingSatelliteDatagramsInternal(int i, @NonNull Consumer<Integer> consumer) {
        if (!this.mDatagramController.isSendingInIdleState()) {
            plogd("pollPendingSatelliteDatagramsInternal: satellite modem is busy sending datagrams.");
            consumer.accept(22);
            return;
        }
        if (this.mDatagramController.needsWaitingForSatelliteConnected(0)) {
            plogd("pollPendingSatelliteDatagramsInternal: wait for satellite connected");
            synchronized (this.mLock) {
                this.mPendingPollSatelliteDatagramsRequest = new DatagramReceiverHandlerRequest(consumer, SatelliteServiceUtils.getPhone(), i);
                DatagramController datagramController = this.mDatagramController;
                datagramController.updateReceiveStatus(i, 8, datagramController.getReceivePendingCount(), 0);
                startDatagramWaitForConnectedStateTimer();
            }
            return;
        }
        DatagramController datagramController2 = this.mDatagramController;
        datagramController2.updateReceiveStatus(i, 4, datagramController2.getReceivePendingCount(), 0);
        this.mDatagramTransferStartTime = System.currentTimeMillis();
        Phone phone = SatelliteServiceUtils.getPhone();
        if (this.mIsDemoMode) {
            DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = new DatagramReceiverHandlerRequest(consumer, phone, i);
            synchronized (this.mLock) {
                try {
                    if (!this.mDatagramController.waitForAligningToSatellite(this.mIsAligned)) {
                        Message obtainMessage = obtainMessage(2, datagramReceiverHandlerRequest);
                        AsyncResult.forMessage(obtainMessage, (Object) null, (Throwable) null);
                        obtainMessage.sendToTarget();
                    } else {
                        startSatelliteAlignedTimer(datagramReceiverHandlerRequest);
                    }
                } finally {
                }
            }
            return;
        }
        sendRequestAsync(1, consumer, phone, i);
    }

    public void onSatelliteModemStateChanged(int i) {
        synchronized (this.mLock) {
            try {
                if (i == 4 || i == 5) {
                    plogd("onSatelliteModemStateChanged: cleaning up resources");
                    cleanUpResources();
                } else if (i == 7) {
                    handleSatelliteConnectedEvent();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy({"mLock"})
    private void cleanupDemoModeResources() {
        if (isSatelliteAlignedTimerStarted()) {
            stopSatelliteAlignedTimer();
            DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = this.mDemoPollPendingSatelliteDatagramsRequest;
            if (datagramReceiverHandlerRequest == null) {
                ploge("Satellite aligned timer was started but mDemoPollPendingSatelliteDatagramsRequest is null");
            } else {
                ((Consumer) datagramReceiverHandlerRequest.argument).accept(15);
            }
        }
        this.mIsDemoMode = false;
        this.mDemoPollPendingSatelliteDatagramsRequest = null;
        this.mIsAligned = false;
    }

    @GuardedBy({"mLock"})
    private void cleanUpResources() {
        synchronized (this.mLock) {
            try {
                DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = this.mPendingPollSatelliteDatagramsRequest;
                if (datagramReceiverHandlerRequest != null) {
                    ((Consumer) datagramReceiverHandlerRequest.argument).accept(15);
                    this.mPendingPollSatelliteDatagramsRequest = null;
                }
                stopDatagramWaitForConnectedStateTimer();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mDatagramController.isReceivingDatagrams()) {
            DatagramController datagramController = this.mDatagramController;
            datagramController.updateReceiveStatus(KeepaliveStatus.INVALID_HANDLE, 7, datagramController.getReceivePendingCount(), 15);
        }
        this.mDatagramController.updateReceiveStatus(KeepaliveStatus.INVALID_HANDLE, 0, 0, 0);
        cleanupDemoModeResources();
    }

    private void sendRequestAsync(int i, @NonNull Object obj, @Nullable Phone phone, int i2) {
        obtainMessage(i, new DatagramReceiverHandlerRequest(obj, phone, i2)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportMetrics(@Nullable SatelliteDatagram satelliteDatagram, @NonNull int i) {
        long j = 0;
        if (satelliteDatagram != null) {
            r0 = satelliteDatagram.getSatelliteDatagram() != null ? (int) (Math.round(satelliteDatagram.getSatelliteDatagram().length / 10.0d) * 10) : -1;
            long currentTimeMillis = System.currentTimeMillis() - this.mDatagramTransferStartTime;
            this.mDatagramTransferStartTime = 0L;
            j = currentTimeMillis;
        }
        SatelliteStats.getInstance().onSatelliteIncomingDatagramMetrics(new SatelliteStats.SatelliteIncomingDatagramParams.Builder().setResultCode(i).setDatagramSizeBytes(r0).setDatagramTransferTimeMillis(j).setIsDemoMode(this.mIsDemoMode).build());
        this.mControllerMetricsStats.reportIncomingDatagramCount(i, this.mIsDemoMode);
        if (i == 0) {
            this.mSessionMetricsStats.addCountOfSuccessfulIncomingDatagram();
        } else {
            this.mSessionMetricsStats.addCountOfFailedIncomingDatagram();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setDemoMode(boolean z) {
        this.mIsDemoMode = z;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setDeviceAlignedWithSatellite(boolean z) {
        synchronized (this.mLock) {
            try {
                this.mIsAligned = z;
                plogd("setDeviceAlignedWithSatellite: " + this.mIsAligned);
                if (z && this.mIsDemoMode) {
                    handleEventSatelliteAligned();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void startSatelliteAlignedTimer(DatagramReceiverHandlerRequest datagramReceiverHandlerRequest) {
        if (isSatelliteAlignedTimerStarted()) {
            plogd("Satellite aligned timer was already started");
        } else {
            this.mDemoPollPendingSatelliteDatagramsRequest = datagramReceiverHandlerRequest;
            sendMessageDelayed(obtainMessage(3, datagramReceiverHandlerRequest), getSatelliteAlignedTimeoutDuration());
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected long getSatelliteAlignedTimeoutDuration() {
        return this.mDatagramController.getSatelliteAlignedTimeoutDuration();
    }

    private void handleEventSatelliteAligned() {
        if (isSatelliteAlignedTimerStarted()) {
            stopSatelliteAlignedTimer();
            DatagramReceiverHandlerRequest datagramReceiverHandlerRequest = this.mDemoPollPendingSatelliteDatagramsRequest;
            if (datagramReceiverHandlerRequest == null) {
                ploge("handleSatelliteAlignedTimer: mDemoPollPendingSatelliteDatagramsRequest is null");
                return;
            }
            Message obtainMessage = obtainMessage(2, datagramReceiverHandlerRequest);
            this.mDemoPollPendingSatelliteDatagramsRequest = null;
            AsyncResult.forMessage(obtainMessage, (Object) null, (Throwable) null);
            obtainMessage.sendToTarget();
        }
    }

    private void handleEventSatelliteAlignedTimeout(DatagramReceiverHandlerRequest datagramReceiverHandlerRequest) {
        SatelliteManager.SatelliteException satelliteException = new SatelliteManager.SatelliteException(18);
        Message obtainMessage = obtainMessage(2, datagramReceiverHandlerRequest);
        AsyncResult.forMessage(obtainMessage, (Object) null, satelliteException);
        obtainMessage.sendToTarget();
    }

    private boolean isSatelliteAlignedTimerStarted() {
        return hasMessages(3);
    }

    private void stopSatelliteAlignedTimer() {
        removeMessages(3);
    }

    private void startDatagramWaitForConnectedStateTimer() {
        if (isDatagramWaitForConnectedStateTimerStarted()) {
            plogd("DatagramWaitForConnectedStateTimer is already started");
        } else {
            sendMessageDelayed(obtainMessage(4), this.mDatagramController.getDatagramWaitTimeForConnectedState(false));
        }
    }

    private void stopDatagramWaitForConnectedStateTimer() {
        removeMessages(4);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public boolean isDatagramWaitForConnectedStateTimerStarted() {
        return hasMessages(4);
    }

    private void handleEventDatagramWaitForConnectedStateTimedOut() {
        synchronized (this.mLock) {
            try {
                if (this.mPendingPollSatelliteDatagramsRequest == null) {
                    plogw("handleEventDatagramWaitForConnectedStateTimedOut: mPendingPollSatelliteDatagramsRequest is null");
                    return;
                }
                plogw("Timed out to wait for satellite connected before polling datagrams");
                DatagramController datagramController = this.mDatagramController;
                datagramController.updateReceiveStatus(this.mPendingPollSatelliteDatagramsRequest.subId, 7, datagramController.getReceivePendingCount(), 18);
                DatagramController datagramController2 = this.mDatagramController;
                datagramController2.updateReceiveStatus(this.mPendingPollSatelliteDatagramsRequest.subId, 0, datagramController2.getReceivePendingCount(), 0);
                reportMetrics(null, 18);
                ((Consumer) this.mPendingPollSatelliteDatagramsRequest.argument).accept(18);
                this.mPendingPollSatelliteDatagramsRequest = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public void destroy() {
        sInstance = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(@NonNull String str) {
        Rlog.d("DatagramReceiver", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(@NonNull String str) {
        Rlog.e("DatagramReceiver", str);
    }

    private boolean isSatellitePersistentLoggingEnabled(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        if (featureFlags.satellitePersistentLogging()) {
            return true;
        }
        try {
            return context.getResources().getBoolean(17891675);
        } catch (RuntimeException unused) {
            return false;
        }
    }

    private void plogd(@NonNull String str) {
        Rlog.d("DatagramReceiver", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("DatagramReceiver", str);
        }
    }

    private void plogw(@NonNull String str) {
        Rlog.w("DatagramReceiver", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.warn("DatagramReceiver", str);
        }
    }

    private void ploge(@NonNull String str) {
        Rlog.e("DatagramReceiver", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("DatagramReceiver", str);
        }
    }
}
