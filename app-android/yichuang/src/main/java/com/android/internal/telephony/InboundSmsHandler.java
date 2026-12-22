package com.android.internal.telephony;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.BroadcastOptions;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.os.PowerWhitelistManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Pair;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CarrierServicesSmsFilter;
import com.android.internal.telephony.InboundSmsHandler;
import com.android.internal.telephony.SmsConstants;
import com.android.internal.telephony.SmsHeader;
import com.android.internal.telephony.analytics.TelephonyAnalytics;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.util.NotificationChannelController;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public abstract class InboundSmsHandler extends StateMachine {
    public static final int ADDRESS_COLUMN = 6;
    public static final int COUNT_COLUMN = 5;
    public static final int DATE_COLUMN = 3;
    protected static final boolean DBG = true;
    public static final int DELETED_FLAG_COLUMN = 10;
    public static final int DESTINATION_PORT_COLUMN = 2;
    public static final int DISPLAY_ADDRESS_COLUMN = 9;
    public static final int EVENT_BROADCAST_COMPLETE = 3;
    public static final int EVENT_BROADCAST_SMS = 2;
    public static final int EVENT_INJECT_SMS = 7;
    public static final int EVENT_NEW_SMS = 1;
    public static final int EVENT_RECEIVER_TIMEOUT = 9;
    public static final int EVENT_START_ACCEPTING_SMS = 6;
    public static final int EVENT_UPDATE_TRACKER = 8;
    public static final int ID_COLUMN = 7;
    public static final int MESSAGE_BODY_COLUMN = 8;

    @VisibleForTesting
    public static final int NOTIFICATION_ID_NEW_MESSAGE = 1;

    @VisibleForTesting
    public static final String NOTIFICATION_TAG = "InboundSmsHandler";
    public static final int PDU_COLUMN = 0;
    public static final int REFERENCE_NUMBER_COLUMN = 4;
    public static final String SELECT_BY_ID = "_id=?";
    public static final int SEQUENCE_COLUMN = 1;
    public static final int SOURCE_INJECTED_FROM_IMS = 1;
    public static final int SOURCE_INJECTED_FROM_UNKNOWN = 2;
    public static final int SOURCE_NOT_INJECTED = 0;
    public static final int SUBID_COLUMN = 11;
    protected static final boolean VDBG = false;
    private final int DELETE_PERMANENTLY;
    private final int MARK_DELETED;
    private LocalLog mCarrierServiceLocalLog;
    protected CellBroadcastServiceManager mCellBroadcastServiceManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected final Context mContext;
    private final DefaultState mDefaultState;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final DeliveringState mDeliveringState;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final IdleState mIdleState;
    private IOplusInboundSmsHandler mImpl;
    private LocalLog mLocalLog;
    protected TelephonyMetrics mMetrics;
    private IOplusSmsManager mOplusSmsManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected Phone mPhone;
    PowerWhitelistManager mPowerWhitelistManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final ContentResolver mResolver;
    private List<SmsFilter> mSmsFilters;
    private final boolean mSmsReceiveDisabled;
    private final StartupState mStartupState;
    protected SmsStorageMonitor mStorageMonitor;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private UserManager mUserManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final WaitingState mWaitingState;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final PowerManager.WakeLock mWakeLock;
    private int mWakeLockTimeout;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private final WapPushOverSms mWapPush;
    private IInboundSmsHandlerWrapper mWrapper;
    protected Uri sRawUri;
    private static final String[] PDU_DELETED_FLAG_PROJECTION = {"pdu", "deleted"};
    private static final Map<Integer, Integer> PDU_DELETED_FLAG_PROJECTION_INDEX_MAPPING = Map.of(0, 0, 10, 1);
    private static final String[] PDU_SEQUENCE_PORT_PROJECTION = {"pdu", "sequence", "destination_port", "display_originating_addr", "date"};
    private static final Map<Integer, Integer> PDU_SEQUENCE_PORT_PROJECTION_INDEX_MAPPING = Map.of(0, 0, 1, 1, 2, 2, 9, 3, 3, 4);
    public static final Uri sRawUriPermanentDelete = Uri.withAppendedPath(Telephony.Sms.CONTENT_URI, "raw/permanentDelete");
    private static String ACTION_OPEN_SMS_APP = "com.android.internal.telephony.OPEN_DEFAULT_SMS_APP";

    @VisibleForTesting
    public static int sTimeoutDurationMillis = 600000;

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface SmsFilter {
        boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List<SmsFilter> list);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface SmsSource {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isSkipNotifyFlagSet(int i) {
        return (i & 2) > 0;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected abstract void acknowledgeLastIncomingSms(boolean z, int i, Message message);

    protected abstract int dispatchMessageRadioSpecific(SmsMessageBase smsMessageBase, int i, int i2);

    protected abstract boolean is3gpp2();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InboundSmsHandler(java.lang.String r8, android.content.Context r9, com.android.internal.telephony.SmsStorageMonitor r10, com.android.internal.telephony.Phone r11, android.os.Looper r12) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.InboundSmsHandler.<init>(java.lang.String, android.content.Context, com.android.internal.telephony.SmsStorageMonitor, com.android.internal.telephony.Phone, android.os.Looper):void");
    }

    public void dispose() {
        quit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void onQuitting() {
        if (this.mImpl != null && !is3gpp2() && Build.isMtkPlatform()) {
            this.mImpl.initUnregisterSmsInfoExt(getHandler(), this.mPhone);
        }
        this.mWapPush.dispose();
        this.mCellBroadcastServiceManager.disable();
        while (this.mWakeLock.isHeld()) {
            this.mWakeLock.release();
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public Phone getPhone() {
        return this.mPhone;
    }

    @Override // com.android.internal.telephony.StateMachine
    protected String getWhatToString(int i) {
        if (i != 8201) {
            switch (i) {
                case 1:
                    return "EVENT_NEW_SMS";
                case 2:
                    return "EVENT_BROADCAST_SMS";
                case 3:
                    return "EVENT_BROADCAST_COMPLETE";
                case 4:
                    return "EVENT_RETURN_TO_IDLE";
                case 5:
                    return "EVENT_RELEASE_WAKELOCK";
                case 6:
                    return "EVENT_START_ACCEPTING_SMS";
                case 7:
                    return "EVENT_INJECT_SMS";
                case 8:
                    return "EVENT_UPDATE_TRACKER";
                case 9:
                    return "EVENT_RECEIVER_TIMEOUT";
                default:
                    return "UNKNOWN EVENT " + i;
            }
        }
        return "EVENT_SMS_EINFO_EXTENSIONS";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DefaultState extends State {
        private DefaultState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            int i = message.what;
            String str = "processMessage: unhandled message type " + InboundSmsHandler.this.getWhatToString(message.what) + " currState=" + InboundSmsHandler.this.getCurrentState().getName();
            if (TelephonyUtils.IS_DEBUGGABLE) {
                InboundSmsHandler.this.loge("---- Dumping InboundSmsHandler ----");
                InboundSmsHandler.this.loge("Total records=" + InboundSmsHandler.this.getLogRecCount());
                for (int max = Math.max(InboundSmsHandler.this.getLogRecSize() + (-20), 0); max < InboundSmsHandler.this.getLogRecSize(); max++) {
                    InboundSmsHandler.this.loge("Rec[%d]: %s\n" + max + InboundSmsHandler.this.getLogRec(max).toString());
                }
                InboundSmsHandler.this.loge("---- Dumped InboundSmsHandler ----");
                throw new RuntimeException(str);
            }
            InboundSmsHandler.this.loge(str);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class StartupState extends State {
        private StartupState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            InboundSmsHandler.this.log("StartupState.enter: entering StartupState");
            InboundSmsHandler.this.setWakeLockTimeout(0);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            InboundSmsHandler.this.log("StartupState.processMessage: processing " + InboundSmsHandler.this.getWhatToString(message.what));
            int i = message.what;
            if (i != 1 && i != 2) {
                if (i == 6) {
                    InboundSmsHandler inboundSmsHandler = InboundSmsHandler.this;
                    inboundSmsHandler.transitionTo(inboundSmsHandler.mIdleState);
                    return true;
                }
                if (i != 7 && i != 8201) {
                    return false;
                }
            }
            InboundSmsHandler.this.deferMessage(message);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class IdleState extends State {
        private IdleState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            InboundSmsHandler.this.log("IdleState.enter: entering IdleState");
            InboundSmsHandler.this.sendMessageDelayed(5, r3.getWakeLockTimeout());
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            InboundSmsHandler.this.mWakeLock.acquire();
            InboundSmsHandler.this.log("IdleState.exit: acquired wakelock, leaving IdleState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            InboundSmsHandler.this.log("IdleState.processMessage: processing " + InboundSmsHandler.this.getWhatToString(message.what));
            int i = message.what;
            if (i != 1 && i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        InboundSmsHandler.this.mWakeLock.release();
                        if (InboundSmsHandler.this.mWakeLock.isHeld()) {
                            InboundSmsHandler.this.log("IdleState.processMessage: EVENT_RELEASE_WAKELOCK: mWakeLock is still held after release");
                        } else {
                            InboundSmsHandler.this.log("IdleState.processMessage: EVENT_RELEASE_WAKELOCK: mWakeLock released");
                        }
                    } else if (i != 7) {
                        if (i != 8201) {
                            return false;
                        }
                        InboundSmsHandler.this.mImpl.handleSmsEInfoExtensions((AsyncResult) message.obj);
                        return true;
                    }
                }
                return true;
            }
            InboundSmsHandler.this.deferMessage(message);
            InboundSmsHandler inboundSmsHandler = InboundSmsHandler.this;
            inboundSmsHandler.transitionTo(inboundSmsHandler.mDeliveringState);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DeliveringState extends State {
        private DeliveringState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            InboundSmsHandler.this.log("DeliveringState.enter: entering DeliveringState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            InboundSmsHandler.this.log("DeliveringState.exit: leaving DeliveringState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            InboundSmsHandler.this.log("DeliveringState.processMessage: processing " + InboundSmsHandler.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                InboundSmsHandler.this.handleNewSms((AsyncResult) message.obj);
                InboundSmsHandler.this.sendMessage(4);
                return true;
            }
            if (i == 2) {
                if (InboundSmsHandler.this.processMessagePart((InboundSmsTracker) message.obj)) {
                    InboundSmsHandler.this.sendMessageAtFrontOfQueue(8, message.obj);
                    InboundSmsHandler inboundSmsHandler = InboundSmsHandler.this;
                    inboundSmsHandler.transitionTo(inboundSmsHandler.mWaitingState);
                } else {
                    InboundSmsHandler.this.log("DeliveringState.processMessage: EVENT_BROADCAST_SMS: No broadcast sent. Return to IdleState");
                    InboundSmsHandler.this.sendMessage(4);
                }
                return true;
            }
            if (i == 4) {
                InboundSmsHandler inboundSmsHandler2 = InboundSmsHandler.this;
                inboundSmsHandler2.transitionTo(inboundSmsHandler2.mIdleState);
                return true;
            }
            if (i == 5) {
                InboundSmsHandler.this.mWakeLock.release();
                if (!InboundSmsHandler.this.mWakeLock.isHeld()) {
                    InboundSmsHandler.this.loge("mWakeLock released while delivering/broadcasting!");
                }
                return true;
            }
            if (i == 7) {
                InboundSmsHandler.this.handleInjectSms((AsyncResult) message.obj, message.arg1 == 1, message.arg2);
                InboundSmsHandler.this.sendMessage(4);
                return true;
            }
            if (i == 8) {
                InboundSmsHandler.this.logd("process tracker message in DeliveringState " + message.arg1);
                return true;
            }
            if (i == 8201) {
                InboundSmsHandler.this.deferMessage(message);
                return true;
            }
            InboundSmsHandler.this.logeWithLocalLog("Unhandled msg in delivering state, msg.what = " + InboundSmsHandler.this.getWhatToString(message.what));
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class WaitingState extends State {
        private InboundSmsTracker mLastDeliveredSmsTracker;

        private WaitingState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            InboundSmsHandler.this.log("WaitingState.enter: entering WaitingState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            InboundSmsHandler.this.log("WaitingState.exit: leaving WaitingState");
            InboundSmsHandler.this.setWakeLockTimeout(3000);
            InboundSmsHandler.this.mPhone.getIccSmsInterfaceManager().mDispatchersController.sendEmptyMessage(17);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            InboundSmsHandler.this.log("WaitingState.processMessage: processing " + InboundSmsHandler.this.getWhatToString(message.what));
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.mLastDeliveredSmsTracker = null;
                        InboundSmsHandler.this.sendMessage(4);
                        InboundSmsHandler inboundSmsHandler = InboundSmsHandler.this;
                        inboundSmsHandler.transitionTo(inboundSmsHandler.mDeliveringState);
                        return true;
                    }
                    if (i != 4) {
                        if (i != 7) {
                            if (i != 8) {
                                if (i != 9) {
                                    if (i != 8201) {
                                        return false;
                                    }
                                    InboundSmsHandler.this.deferMessage(message);
                                    return true;
                                }
                                InboundSmsHandler.this.logeWithLocalLog("WaitingState.processMessage: received EVENT_RECEIVER_TIMEOUT");
                                InboundSmsTracker inboundSmsTracker = this.mLastDeliveredSmsTracker;
                                if (inboundSmsTracker != null) {
                                    inboundSmsTracker.getSmsBroadcastReceiver(InboundSmsHandler.this).fakeNextAction();
                                }
                                return true;
                            }
                            this.mLastDeliveredSmsTracker = (InboundSmsTracker) message.obj;
                        }
                    }
                    return true;
                }
                if (this.mLastDeliveredSmsTracker != null) {
                    InboundSmsHandler.this.logWithLocalLog("Defer sms broadcast due to undelivered sms,  messageCount = " + this.mLastDeliveredSmsTracker.getMessageCount() + " destPort = " + this.mLastDeliveredSmsTracker.getDestPort() + " timestamp = " + this.mLastDeliveredSmsTracker.getTimestamp() + " currentTimestamp = " + System.currentTimeMillis(), this.mLastDeliveredSmsTracker.getMessageId());
                    InboundSmsTracker inboundSmsTracker2 = (InboundSmsTracker) message.obj;
                    if (InboundSmsHandler.this.mImpl != null && inboundSmsTracker2 != null) {
                        if (InboundSmsHandler.this.mImpl.isPendingDuplicatedBroadcast(this.mLastDeliveredSmsTracker, inboundSmsTracker2)) {
                            InboundSmsHandler.this.logd("Canceled duplicate broadcasting message for message id " + inboundSmsTracker2.getMessageId());
                            return true;
                        }
                    } else {
                        InboundSmsHandler.this.loge(" failed to remove duplicate ! ");
                    }
                }
                InboundSmsHandler.this.deferMessage(message);
                return true;
            }
            if (!InboundSmsHandler.this.mImpl.shouldDelaySmsWhenBroadcasting()) {
                return false;
            }
            InboundSmsHandler.this.log("WaitingState.EVENT_INJECT_SMS: defer this message");
            InboundSmsHandler.this.deferMessage(message);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void handleNewSms(AsyncResult asyncResult) {
        int i;
        try {
            IOplusInboundSmsHandler iOplusInboundSmsHandler = this.mImpl;
            if (iOplusInboundSmsHandler != null) {
                this.sRawUri = iOplusInboundSmsHandler.oemCheckSubIdWhenMtSms(this.mUserManager, this.mPhone);
            }
            if (asyncResult.exception != null) {
                loge("Exception processing incoming SMS: " + asyncResult.exception);
                return;
            }
            try {
                i = dispatchMessage(((SmsMessage) asyncResult.result).mWrappedSmsMessage, 0, 0);
            } catch (RuntimeException e) {
                loge("Exception dispatching message", e);
                i = 6;
            }
            if (i != -1) {
                notifyAndAcknowledgeLastIncomingSms(i == 1, i, null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: Exception -> 0x000f, TRY_LEAVE, TryCatch #0 {Exception -> 0x000f, blocks: (B:2:0x0000, B:4:0x0004, B:7:0x0012, B:10:0x0016, B:12:0x001c, B:15:0x003c, B:23:0x002b, B:27:0x0033), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.internal.telephony.SmsDispatchersController$SmsInjectionCallback] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.internal.telephony.SmsDispatchersController$SmsInjectionCallback] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.android.internal.telephony.InboundSmsHandler] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.android.internal.telephony.InboundSmsHandler] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleInjectSms(android.os.AsyncResult r4, boolean r5, int r6) {
        /*
            r3 = this;
            com.android.internal.telephony.IOplusInboundSmsHandler r0 = r3.mImpl     // Catch: java.lang.Exception -> Lf
            if (r0 == 0) goto L11
            android.os.UserManager r1 = r3.mUserManager     // Catch: java.lang.Exception -> Lf
            com.android.internal.telephony.Phone r2 = r3.mPhone     // Catch: java.lang.Exception -> Lf
            android.net.Uri r0 = r0.oemCheckSubIdWhenMtSms(r1, r2)     // Catch: java.lang.Exception -> Lf
            r3.sRawUri = r0     // Catch: java.lang.Exception -> Lf
            goto L11
        Lf:
            r3 = move-exception
            goto L40
        L11:
            r0 = 0
            java.lang.Object r1 = r4.userObj     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L32
            com.android.internal.telephony.SmsDispatchersController$SmsInjectionCallback r1 = (com.android.internal.telephony.SmsDispatchersController.SmsInjectionCallback) r1     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L32
            java.lang.Object r4 = r4.result     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L23
            android.telephony.SmsMessage r4 = (android.telephony.SmsMessage) r4     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L23
            if (r4 != 0) goto L26
            java.lang.String r4 = "Null injected sms"
            r3.loge(r4)     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L23
            r3 = 7
            goto L3a
        L23:
            r4 = move-exception
            r0 = r1
            goto L33
        L26:
            if (r5 == 0) goto L2a
            r5 = 1
            goto L2b
        L2a:
            r5 = 2
        L2b:
            com.android.internal.telephony.SmsMessageBase r4 = r4.mWrappedSmsMessage     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L23
            int r3 = r3.dispatchMessage(r4, r5, r6)     // Catch: java.lang.Exception -> Lf java.lang.RuntimeException -> L23
            goto L3a
        L32:
            r4 = move-exception
        L33:
            java.lang.String r5 = "Exception dispatching message"
            r3.loge(r5, r4)     // Catch: java.lang.Exception -> Lf
            r3 = 6
            r1 = r0
        L3a:
            if (r1 == 0) goto L43
            r1.onSmsInjectedResult(r3)     // Catch: java.lang.Exception -> Lf
            goto L43
        L40:
            r3.printStackTrace()
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.InboundSmsHandler.handleInjectSms(android.os.AsyncResult, boolean, int):void");
    }

    private int dispatchMessage(SmsMessageBase smsMessageBase, int i, int i2) {
        TelephonyAnalytics telephonyAnalytics;
        TelephonyAnalytics.SmsMmsAnalytics smsMmsAnalytics;
        if (smsMessageBase == null) {
            loge("dispatchSmsMessage: message is null");
            return 8;
        }
        if (this.mSmsReceiveDisabled) {
            log("Received short message on device which doesn't support receiving SMS. Ignored.");
            return 1;
        }
        int dispatchMessageRadioSpecific = dispatchMessageRadioSpecific(smsMessageBase, i, i2);
        if (dispatchMessageRadioSpecific != 1 && dispatchMessageRadioSpecific != -1) {
            this.mMetrics.writeIncomingSmsError(this.mPhone.getPhoneId(), is3gpp2(), i, dispatchMessageRadioSpecific);
            this.mPhone.getSmsStats().onIncomingSmsError(is3gpp2(), i, dispatchMessageRadioSpecific, TelephonyManager.from(this.mContext).isEmergencyNumber(smsMessageBase.getOriginatingAddress()));
            Phone phone = this.mPhone;
            if (phone != null && (telephonyAnalytics = phone.getTelephonyAnalytics()) != null && (smsMmsAnalytics = telephonyAnalytics.getSmsMmsAnalytics()) != null) {
                smsMmsAnalytics.onIncomingSmsError(i, dispatchMessageRadioSpecific);
            }
        }
        return dispatchMessageRadioSpecific;
    }

    private void notifyAndAcknowledgeLastIncomingSms(boolean z, int i, Message message) {
        if (!z) {
            Intent intent = new Intent("android.provider.Telephony.SMS_REJECTED");
            intent.putExtra(OemConstant.RESULT_KEY, i);
            intent.putExtra(CallWaitingController.KEY_SUB_ID, this.mPhone.getSubId());
            this.mContext.sendBroadcast(intent, "android.permission.RECEIVE_SMS");
        }
        acknowledgeLastIncomingSms(z, i, message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int dispatchNormalMessage(SmsMessageBase smsMessageBase, int i) {
        int i2;
        InboundSmsTracker makeInboundSmsTracker;
        SmsHeader.PortAddrs portAddrs;
        SmsHeader.ConcatRef concatRef;
        SmsHeader userDataHeader = smsMessageBase.getUserDataHeader();
        if (userDataHeader == null || (concatRef = userDataHeader.concatRef) == null) {
            if (userDataHeader == null || (portAddrs = userDataHeader.portAddrs) == null) {
                i2 = -1;
            } else {
                int i3 = portAddrs.destPort;
                log("destination port: " + i3);
                i2 = i3;
            }
            makeInboundSmsTracker = TelephonyComponentFactory.getInstance().inject(InboundSmsTracker.class.getName()).makeInboundSmsTracker(this.mContext, smsMessageBase.getPdu(), smsMessageBase.getTimestampMillis(), i2, is3gpp2(), false, smsMessageBase.getOriginatingAddress(), smsMessageBase.getDisplayOriginatingAddress(), smsMessageBase.getMessageBody(), smsMessageBase.getMessageClass() == SmsConstants.MessageClass.CLASS_0, this.mPhone.getSubId(), i);
        } else {
            SmsHeader.PortAddrs portAddrs2 = userDataHeader.portAddrs;
            makeInboundSmsTracker = TelephonyComponentFactory.getInstance().inject(InboundSmsTracker.class.getName()).makeInboundSmsTracker(this.mContext, smsMessageBase.getPdu(), smsMessageBase.getTimestampMillis(), portAddrs2 != null ? portAddrs2.destPort : -1, is3gpp2(), smsMessageBase.getOriginatingAddress(), smsMessageBase.getDisplayOriginatingAddress(), concatRef.refNumber, concatRef.seqNumber, concatRef.msgCount, false, smsMessageBase.getMessageBody(), smsMessageBase.getMessageClass() == SmsConstants.MessageClass.CLASS_0, this.mPhone.getSubId(), i);
        }
        return addTrackerToRawTableAndSendMessage(makeInboundSmsTracker, makeInboundSmsTracker.getDestPort() == -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int addTrackerToRawTableAndSendMessage(InboundSmsTracker inboundSmsTracker, boolean z) {
        int addTrackerToRawTable = addTrackerToRawTable(inboundSmsTracker, z);
        if (addTrackerToRawTable == 1) {
            sendMessage(2, inboundSmsTracker);
            return 1;
        }
        if (addTrackerToRawTable != 5) {
            return addTrackerToRawTable;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0572  */
    @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean processMessagePart(com.android.internal.telephony.InboundSmsTracker r29) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.InboundSmsHandler.processMessagePart(com.android.internal.telephony.InboundSmsTracker):boolean");
    }

    private boolean processMessagePartWithUserLocked(InboundSmsTracker inboundSmsTracker, byte[][] bArr, int i, SmsBroadcastReceiver smsBroadcastReceiver, boolean z) {
        if (i == 2948 && this.mWapPush.isWapPushForMms(bArr[0], this)) {
            showNewMessageNotification();
            return false;
        }
        if (i == -1) {
            boolean filterSms = filterSms(bArr, i, inboundSmsTracker, smsBroadcastReceiver, false, z);
            log("processMessagePartWithUserLocked, filterInvoked=" + filterSms);
            if (filterSms) {
                return true;
            }
            if (!z) {
                showNewMessageNotification();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void showNewMessageNotification() {
        if (StorageManager.isFileEncrypted()) {
            log("Show new message notification.");
            ((NotificationManager) this.mContext.getSystemService("notification")).notify(NOTIFICATION_TAG, 1, new Notification.Builder(this.mContext).setSmallIcon(R.drawable.sym_action_chat).setAutoCancel(true).setVisibility(1).setDefaults(-1).setContentTitle(this.mContext.getString(R.string.phoneTypeOtherFax)).setContentText(this.mContext.getString(R.string.phoneTypeOther)).setContentIntent(PendingIntent.getBroadcast(this.mContext, 0, new Intent(ACTION_OPEN_SMS_APP), 1140850688)).setChannelId(NotificationChannelController.CHANNEL_ID_SMS).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void cancelNewMessageNotification(Context context) {
        ((NotificationManager) context.getSystemService("notification")).cancel(NOTIFICATION_TAG, 1);
    }

    private List<SmsFilter> createDefaultSmsFilters() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new SmsFilter() { // from class: com.android.internal.telephony.InboundSmsHandler$$ExternalSyntheticLambda0
            @Override // com.android.internal.telephony.InboundSmsHandler.SmsFilter
            public final boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, InboundSmsHandler.SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
                boolean lambda$createDefaultSmsFilters$0;
                lambda$createDefaultSmsFilters$0 = InboundSmsHandler.this.lambda$createDefaultSmsFilters$0(bArr, i, inboundSmsTracker, smsBroadcastReceiver, z, z2, list);
                return lambda$createDefaultSmsFilters$0;
            }
        });
        arrayList.add(new SmsFilter() { // from class: com.android.internal.telephony.InboundSmsHandler$$ExternalSyntheticLambda1
            @Override // com.android.internal.telephony.InboundSmsHandler.SmsFilter
            public final boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, InboundSmsHandler.SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
                boolean lambda$createDefaultSmsFilters$1;
                lambda$createDefaultSmsFilters$1 = InboundSmsHandler.this.lambda$createDefaultSmsFilters$1(bArr, i, inboundSmsTracker, smsBroadcastReceiver, z, z2, list);
                return lambda$createDefaultSmsFilters$1;
            }
        });
        arrayList.add(new SmsFilter() { // from class: com.android.internal.telephony.InboundSmsHandler$$ExternalSyntheticLambda2
            @Override // com.android.internal.telephony.InboundSmsHandler.SmsFilter
            public final boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, InboundSmsHandler.SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
                boolean lambda$createDefaultSmsFilters$2;
                lambda$createDefaultSmsFilters$2 = InboundSmsHandler.this.lambda$createDefaultSmsFilters$2(bArr, i, inboundSmsTracker, smsBroadcastReceiver, z, z2, list);
                return lambda$createDefaultSmsFilters$2;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createDefaultSmsFilters$0(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
        CarrierServicesSmsFilterCallback carrierServicesSmsFilterCallback = new CarrierServicesSmsFilterCallback(bArr, i, inboundSmsTracker, inboundSmsTracker.getFormat(), smsBroadcastReceiver, z, inboundSmsTracker.isClass0(), inboundSmsTracker.getSubId(), inboundSmsTracker.getMessageId(), z2, list);
        CarrierServicesSmsFilter carrierServicesSmsFilter = new CarrierServicesSmsFilter(this.mContext, this.mPhone, bArr, i, inboundSmsTracker.getFormat(), carrierServicesSmsFilterCallback, getName() + "::CarrierServicesSmsFilter", this.mCarrierServiceLocalLog, inboundSmsTracker.getMessageId());
        this.mImpl.updateFilterAddress(inboundSmsTracker.getAddress());
        if (!carrierServicesSmsFilter.filter()) {
            return false;
        }
        log("SMS is being handled by carrier service", inboundSmsTracker.getMessageId());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createDefaultSmsFilters$1(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
        if (!VisualVoicemailSmsFilter.filter(this.mContext, bArr, inboundSmsTracker.getFormat(), i, inboundSmsTracker.getSubId())) {
            return false;
        }
        logWithLocalLog("Visual voicemail SMS dropped", inboundSmsTracker.getMessageId());
        dropFilteredSms(inboundSmsTracker, smsBroadcastReceiver, z2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createDefaultSmsFilters$2(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List list) {
        if (!new MissedIncomingCallSmsFilter(this.mPhone).filter(bArr, inboundSmsTracker.getFormat())) {
            return false;
        }
        logWithLocalLog("Missed incoming call SMS received", inboundSmsTracker.getMessageId());
        dropFilteredSms(inboundSmsTracker, smsBroadcastReceiver, z2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dropFilteredSms(InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z) {
        if (z) {
            deleteFromRawTable(inboundSmsTracker.getDeleteWhere(), inboundSmsTracker.getDeleteWhereArgs(), 1);
            sendMessage(3);
        } else {
            dropSms(smsBroadcastReceiver);
        }
    }

    private boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2) {
        return filterSms(bArr, i, inboundSmsTracker, smsBroadcastReceiver, z, z2, this.mSmsFilters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean filterSms(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, List<SmsFilter> list) {
        ListIterator<SmsFilter> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().filterSms(bArr, i, inboundSmsTracker, smsBroadcastReceiver, z, z2, list.subList(listIterator.nextIndex(), list.size()))) {
                return true;
            }
        }
        return false;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void dispatchIntent(Intent intent, String str, String str2, Bundle bundle, SmsBroadcastReceiver smsBroadcastReceiver, UserHandle userHandle, int i) {
        Intent intent2;
        IOplusInboundSmsHandler iOplusInboundSmsHandler;
        int[] iArr;
        intent.addFlags(134217728);
        if (this.mImpl != null && !is3gpp2() && Build.isMtkPlatform()) {
            this.mImpl.dispatchIntentOem(intent);
        }
        IOplusInboundSmsHandler iOplusInboundSmsHandler2 = this.mImpl;
        if (iOplusInboundSmsHandler2 != null) {
            iOplusInboundSmsHandler2.oemRemoveAbortFlag(intent, userHandle);
        }
        String action = intent.getAction();
        if ("android.provider.Telephony.SMS_DELIVER".equals(action) || "android.provider.Telephony.SMS_RECEIVED".equals(action) || "android.provider.Telephony.WAP_PUSH_DELIVER".equals(action) || "android.provider.Telephony.WAP_PUSH_RECEIVED".equals(action)) {
            intent.addFlags(268435456);
        }
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, this.mPhone.getPhoneId());
        Intent addFlagForFbeSMS = this.mImpl.addFlagForFbeSMS(action, intent);
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            SubscriptionManager.putSubscriptionIdExtra(addFlagForFbeSMS, i);
        }
        if (userHandle.equals(UserHandle.ALL)) {
            List<UserHandle> userHandles = this.mUserManager.getUserHandles(false);
            ArrayList arrayList = new ArrayList();
            for (UserHandle userHandle2 : userHandles) {
                if (this.mUserManager.isUserRunning(userHandle2)) {
                    arrayList.add(userHandle2);
                } else if (userHandle2.equals(UserHandle.SYSTEM)) {
                    logeWithLocalLog("dispatchIntent: SYSTEM user is not running", smsBroadcastReceiver.mInboundSmsTracker.getMessageId());
                }
            }
            if (arrayList.isEmpty()) {
                iArr = new int[]{userHandle.getIdentifier()};
            } else {
                iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((UserHandle) arrayList.get(i2)).getIdentifier();
                }
            }
            for (int length = iArr.length - 1; length >= 0; length--) {
                UserHandle of = UserHandle.of(iArr[length]);
                int i3 = iArr[length];
                UserHandle userHandle3 = UserHandle.SYSTEM;
                if (i3 == userHandle3.getIdentifier() || (!hasUserRestriction("no_sms", of) && !this.mUserManager.isManagedProfile(iArr[length]))) {
                    try {
                        if (iArr[length] == userHandle3.getIdentifier()) {
                            smsBroadcastReceiver.setWaitingForIntent(addFlagForFbeSMS);
                        }
                        Context context = this.mContext;
                        context.createPackageContextAsUser(context.getPackageName(), 0, of).sendOrderedBroadcast(addFlagForFbeSMS, -1, str, str2, iArr[length] == userHandle3.getIdentifier() ? smsBroadcastReceiver : null, getHandler(), null, null, bundle);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            }
        } else {
            try {
                smsBroadcastReceiver.setWaitingForIntent(addFlagForFbeSMS);
                Context context2 = this.mContext;
                intent2 = addFlagForFbeSMS;
                try {
                    context2.createPackageContextAsUser(context2.getPackageName(), 0, userHandle).sendOrderedBroadcast(addFlagForFbeSMS, -1, str, str2, smsBroadcastReceiver, getHandler(), null, null, bundle);
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if ("android.provider.Telephony.SMS_DELIVER".equals(action) || (iOplusInboundSmsHandler = this.mImpl) == null) {
            }
            iOplusInboundSmsHandler.oemCheckMissedCallMtSms(intent2);
            return;
        }
        intent2 = addFlagForFbeSMS;
        if ("android.provider.Telephony.SMS_DELIVER".equals(action)) {
        }
    }

    private boolean hasUserRestriction(String str, UserHandle userHandle) {
        List userRestrictionSources = this.mUserManager.getUserRestrictionSources(str, userHandle);
        return (userRestrictionSources == null || userRestrictionSources.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void deleteFromRawTable(String str, String[] strArr, int i) {
        Uri uri = i == 1 ? sRawUriPermanentDelete : this.sRawUri;
        if (str == null && strArr == null) {
            loge("No rows need be deleted from raw table!");
            return;
        }
        int delete = this.mResolver.delete(uri, str, strArr);
        if (delete == 0) {
            loge("No rows were deleted from raw table!");
            return;
        }
        log("Deleted " + delete + " rows from raw table.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public Bundle handleSmsWhitelisting(ComponentName componentName, boolean z) {
        String packageName;
        String str;
        BroadcastOptions broadcastOptions;
        if (componentName != null) {
            packageName = componentName.getPackageName();
            str = "sms-app";
        } else {
            packageName = this.mContext.getPackageName();
            str = "sms-broadcast";
        }
        if (z) {
            broadcastOptions = BroadcastOptions.makeBasic();
            broadcastOptions.setBackgroundActivityStartsAllowed(true);
            broadcastOptions.toBundle();
        } else {
            broadcastOptions = null;
        }
        long whitelistAppTemporarilyForEvent = this.mPowerWhitelistManager.whitelistAppTemporarilyForEvent(packageName, 1, 314, str);
        if (broadcastOptions == null) {
            broadcastOptions = BroadcastOptions.makeBasic();
        }
        broadcastOptions.setTemporaryAppAllowlist(whitelistAppTemporarilyForEvent, 0, 314, PhoneConfigurationManager.SSSS);
        return broadcastOptions.toBundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchSmsDeliveryIntent(byte[][] bArr, String str, int i, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, int i2, long j) {
        romDispatchSmsDeliveryIntent(bArr, str, i, smsBroadcastReceiver, z, i2, j, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void romDispatchSmsDeliveryIntent(byte[][] bArr, String str, int i, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, int i2, long j, boolean z2) {
        Intent intent = new Intent();
        intent.putExtra("pdus", (Serializable) bArr);
        intent.putExtra("format", str);
        if (j != 0) {
            intent.putExtra("messageId", j);
        }
        UserHandle userHandle = null;
        if (i == -1) {
            intent.setAction("android.provider.Telephony.SMS_DELIVER");
            UserHandle subscriptionUserHandle = TelephonyUtils.getSubscriptionUserHandle(this.mContext, i2);
            ComponentName defaultSmsApplicationAsUser = SmsApplication.getDefaultSmsApplicationAsUser(this.mContext, true, subscriptionUserHandle);
            ComponentName romDealWithMtSms = this.mImpl.romDealWithMtSms(z2, intent, defaultSmsApplicationAsUser);
            if (romDealWithMtSms != null) {
                defaultSmsApplicationAsUser = romDealWithMtSms;
            }
            if (defaultSmsApplicationAsUser != null) {
                intent.setComponent(defaultSmsApplicationAsUser);
                logWithLocalLog("Delivering SMS to: " + defaultSmsApplicationAsUser.getPackageName() + " " + defaultSmsApplicationAsUser.getClassName(), j);
            } else {
                intent.setComponent(null);
            }
            if (this.mPhone.getAppSmsManager().handleSmsReceivedIntent(intent)) {
                dropSms(smsBroadcastReceiver);
                return;
            }
            userHandle = subscriptionUserHandle;
        } else {
            intent.setAction("android.intent.action.DATA_SMS_RECEIVED");
            intent.setData(Uri.parse("sms://localhost:" + i));
            intent.setComponent(null);
        }
        if (userHandle == null) {
            userHandle = UserHandle.SYSTEM;
        }
        dispatchIntent(intent, "android.permission.RECEIVE_SMS", "android:receive_sms", handleSmsWhitelisting(intent.getComponent(), z), smsBroadcastReceiver, userHandle, i2);
    }

    private boolean checkAndHandleDuplicate(InboundSmsTracker inboundSmsTracker) throws SQLException {
        if (inboundSmsTracker != null && inboundSmsTracker.getMessageBody() == null) {
            loge("checkAndHandleDuplicate, body null");
            return false;
        }
        Pair<String, String[]> exactMatchDupDetectQuery = inboundSmsTracker.getExactMatchDupDetectQuery();
        Cursor cursor = null;
        try {
            ContentResolver contentResolver = this.mResolver;
            Uri uri = this.sRawUri;
            String[] strArr = PDU_DELETED_FLAG_PROJECTION;
            Cursor query = contentResolver.query(uri, strArr, (String) exactMatchDupDetectQuery.first, (String[]) exactMatchDupDetectQuery.second, null);
            if (query != null) {
                try {
                    if (query.moveToNext()) {
                        if (query.getCount() != 1) {
                            logeWithLocalLog("checkAndHandleDuplicate: Exact match query returned " + query.getCount() + " rows", inboundSmsTracker.getMessageId());
                        }
                        if (query.getInt(PDU_DELETED_FLAG_PROJECTION_INDEX_MAPPING.get(10).intValue()) == 1) {
                            logWithLocalLog("checkAndHandleDuplicate: Discarding duplicate message/segment: " + inboundSmsTracker);
                            logDupPduMismatch(query, inboundSmsTracker);
                            query.close();
                            return true;
                        }
                        if (inboundSmsTracker.getMessageCount() == 1) {
                            deleteFromRawTable((String) exactMatchDupDetectQuery.first, (String[]) exactMatchDupDetectQuery.second, 1);
                            logWithLocalLog("checkAndHandleDuplicate: Replacing duplicate message: " + inboundSmsTracker);
                            logDupPduMismatch(query, inboundSmsTracker);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            if (inboundSmsTracker.getMessageCount() > 1) {
                Pair<String, String[]> inexactMatchDupDetectQuery = inboundSmsTracker.getInexactMatchDupDetectQuery();
                try {
                    cursor = this.mResolver.query(this.sRawUri, strArr, (String) inexactMatchDupDetectQuery.first, (String[]) inexactMatchDupDetectQuery.second, null);
                    if (cursor != null && cursor.moveToNext()) {
                        if (cursor.getCount() != 1) {
                            logeWithLocalLog("checkAndHandleDuplicate: Inexact match query returned " + cursor.getCount() + " rows", inboundSmsTracker.getMessageId());
                        }
                        deleteFromRawTable((String) inexactMatchDupDetectQuery.first, (String[]) inexactMatchDupDetectQuery.second, 1);
                        logWithLocalLog("checkAndHandleDuplicate: Replacing duplicate message segment: " + inboundSmsTracker);
                        logDupPduMismatch(cursor, inboundSmsTracker);
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void logDupPduMismatch(Cursor cursor, InboundSmsTracker inboundSmsTracker) {
        String string = cursor.getString(PDU_DELETED_FLAG_PROJECTION_INDEX_MAPPING.get(0).intValue());
        byte[] pdu = inboundSmsTracker.getPdu();
        byte[] hexStringToByteArray = HexDump.hexStringToByteArray(string);
        if (Arrays.equals(hexStringToByteArray, inboundSmsTracker.getPdu())) {
            return;
        }
        logeWithLocalLog("Warning: dup message PDU of length " + pdu.length + " is different from existing PDU of length " + hexStringToByteArray.length, inboundSmsTracker.getMessageId());
    }

    private int addTrackerToRawTable(InboundSmsTracker inboundSmsTracker, boolean z) {
        if (z) {
            try {
                if (checkAndHandleDuplicate(inboundSmsTracker)) {
                    return 5;
                }
            } catch (SQLException e) {
                loge("addTrackerToRawTable: Can't access SMS database, " + SmsController.formatCrossStackMessageId(inboundSmsTracker.getMessageId()), e);
                return 10;
            }
        } else {
            log("addTrackerToRawTable: Skipped message de-duping logic", inboundSmsTracker.getMessageId());
        }
        String address = inboundSmsTracker.getAddress();
        String num = Integer.toString(inboundSmsTracker.getReferenceNumber());
        String num2 = Integer.toString(inboundSmsTracker.getMessageCount());
        Uri insert = this.mResolver.insert(this.sRawUri, inboundSmsTracker.getContentValues());
        log("addTrackerToRawTable: URI of new row: " + insert, inboundSmsTracker.getMessageId());
        try {
            long parseId = ContentUris.parseId(insert);
            if (inboundSmsTracker.getMessageCount() == 1) {
                inboundSmsTracker.setDeleteWhere(SELECT_BY_ID, new String[]{Long.toString(parseId)});
            } else {
                inboundSmsTracker.setDeleteWhere(inboundSmsTracker.getQueryForSegments(), new String[]{address, num, num2});
            }
            return 1;
        } catch (Exception e2) {
            loge("addTrackerToRawTable: error parsing URI for new row: " + insert + " " + SmsController.formatCrossStackMessageId(inboundSmsTracker.getMessageId()), e2);
            return 11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isCurrentFormat3gpp2() {
        return 2 == TelephonyManager.getDefault().getCurrentPhoneType();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class SmsBroadcastReceiver extends BroadcastReceiver {
        private long mBroadcastTimeMillis;

        @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
        private final String mDeleteWhere;

        @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
        private final String[] mDeleteWhereArgs;
        private final InboundSmsTracker mInboundSmsTracker;
        public Intent mWaitingForIntent;

        public synchronized void setWaitingForIntent(Intent intent) {
            this.mWaitingForIntent = intent;
            this.mBroadcastTimeMillis = System.currentTimeMillis();
            InboundSmsHandler.this.removeMessages(9);
            InboundSmsHandler.this.sendMessageDelayed(9, InboundSmsHandler.sTimeoutDurationMillis);
        }

        public SmsBroadcastReceiver(InboundSmsTracker inboundSmsTracker) {
            this.mDeleteWhere = inboundSmsTracker.getDeleteWhere();
            this.mDeleteWhereArgs = inboundSmsTracker.getDeleteWhereArgs();
            this.mInboundSmsTracker = inboundSmsTracker;
        }

        public void fakeNextAction() {
            if (this.mWaitingForIntent != null) {
                InboundSmsHandler.this.logeWithLocalLog("fakeNextAction: " + this.mWaitingForIntent.getAction(), this.mInboundSmsTracker.getMessageId());
                handleAction(this.mWaitingForIntent, false);
                return;
            }
            InboundSmsHandler.this.logeWithLocalLog("fakeNextAction: mWaitingForIntent is null", this.mInboundSmsTracker.getMessageId());
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                InboundSmsHandler.this.logeWithLocalLog("onReceive: received null intent, faking " + this.mWaitingForIntent, this.mInboundSmsTracker.getMessageId());
                return;
            }
            handleAction(intent, true);
        }

        private synchronized void handleAction(@NonNull Intent intent, boolean z) {
            try {
                if (InboundSmsHandler.this.mImpl != null) {
                    InboundSmsHandler.this.mImpl.oemMtSmsCount(intent);
                }
                String action = intent.getAction();
                Intent intent2 = this.mWaitingForIntent;
                if (intent2 != null && intent2.getAction().equals(action)) {
                    if (z) {
                        int currentTimeMillis = (int) (System.currentTimeMillis() - this.mBroadcastTimeMillis);
                        if (currentTimeMillis >= 5000) {
                            InboundSmsHandler.this.loge("Slow ordered broadcast completion time for " + action + ": " + currentTimeMillis + " ms");
                        } else {
                            InboundSmsHandler.this.log("Ordered broadcast completed for " + action + " in: " + currentTimeMillis + " ms");
                        }
                    }
                    int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                    if (action.equals("android.provider.Telephony.SMS_DELIVER")) {
                        intent.setAction("android.provider.Telephony.SMS_RECEIVED");
                        intent.setComponent(null);
                        Bundle handleSmsWhitelisting = InboundSmsHandler.this.handleSmsWhitelisting(null, false);
                        setWaitingForIntent(intent);
                        InboundSmsHandler.this.dispatchIntent(intent, "android.permission.RECEIVE_SMS", "android:receive_sms", handleSmsWhitelisting, this, UserHandle.ALL, intExtra);
                    } else if (action.equals("android.provider.Telephony.WAP_PUSH_DELIVER")) {
                        intent.setAction("android.provider.Telephony.WAP_PUSH_RECEIVED");
                        intent.setComponent(null);
                        InboundSmsHandler inboundSmsHandler = InboundSmsHandler.this;
                        long whitelistAppTemporarilyForEvent = inboundSmsHandler.mPowerWhitelistManager.whitelistAppTemporarilyForEvent(inboundSmsHandler.mContext.getPackageName(), 2, 315, "mms-broadcast");
                        BroadcastOptions makeBasic = BroadcastOptions.makeBasic();
                        makeBasic.setTemporaryAppAllowlist(whitelistAppTemporarilyForEvent, 0, 315, PhoneConfigurationManager.SSSS);
                        Bundle bundle = makeBasic.toBundle();
                        String type = intent.getType();
                        setWaitingForIntent(intent);
                        InboundSmsHandler.this.dispatchIntent(intent, WapPushOverSms.getPermissionForType(type), WapPushOverSms.getAppOpsStringPermissionForIntent(type), bundle, this, UserHandle.SYSTEM, intExtra);
                    } else {
                        if (!"android.intent.action.DATA_SMS_RECEIVED".equals(action) && !"android.provider.Telephony.SMS_RECEIVED".equals(action) && !"android.provider.Telephony.WAP_PUSH_RECEIVED".equals(action)) {
                            InboundSmsHandler.this.loge("unexpected BroadcastReceiver action: " + action);
                        }
                        if (z) {
                            int resultCode = getResultCode();
                            if (resultCode != -1 && resultCode != 1) {
                                InboundSmsHandler.this.loge("a broadcast receiver set the result code to " + resultCode + ", deleting from raw table anyway!");
                            } else {
                                InboundSmsHandler.this.log("successful broadcast, deleting from raw table.");
                            }
                        }
                        InboundSmsHandler.this.deleteFromRawTable(this.mDeleteWhere, this.mDeleteWhereArgs, 2);
                        this.mWaitingForIntent = null;
                        InboundSmsHandler.this.removeMessages(9);
                        InboundSmsHandler.this.sendMessage(3);
                    }
                    return;
                }
                InboundSmsHandler inboundSmsHandler2 = InboundSmsHandler.this;
                StringBuilder sb = new StringBuilder();
                sb.append("handleAction: Received ");
                sb.append(action);
                sb.append(" when expecting ");
                Intent intent3 = this.mWaitingForIntent;
                sb.append(intent3 == null ? "none" : intent3.getAction());
                String sb2 = sb.toString();
                InboundSmsTracker inboundSmsTracker = this.mInboundSmsTracker;
                inboundSmsHandler2.logeWithLocalLog(sb2, inboundSmsTracker == null ? 0L : inboundSmsTracker.getMessageId());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class CarrierServicesSmsFilterCallback implements CarrierServicesSmsFilter.CarrierServicesSmsFilterCallbackInterface {
        private final boolean mBlock;
        private final int mDestPort;
        private final boolean mIsClass0;
        private final long mMessageId;
        private final byte[][] mPdus;
        private final List<SmsFilter> mRemainingFilters;
        private final SmsBroadcastReceiver mSmsBroadcastReceiver;
        private final String mSmsFormat;
        private final int mSubId;
        private final InboundSmsTracker mTracker;
        private final boolean mUserUnlocked;

        CarrierServicesSmsFilterCallback(byte[][] bArr, int i, InboundSmsTracker inboundSmsTracker, String str, SmsBroadcastReceiver smsBroadcastReceiver, boolean z, boolean z2, int i2, long j, boolean z3, List<SmsFilter> list) {
            this.mPdus = bArr;
            this.mDestPort = i;
            this.mTracker = inboundSmsTracker;
            this.mSmsFormat = str;
            this.mSmsBroadcastReceiver = smsBroadcastReceiver;
            this.mUserUnlocked = z;
            this.mIsClass0 = z2;
            this.mSubId = i2;
            this.mMessageId = j;
            this.mBlock = z3;
            this.mRemainingFilters = list;
        }

        @Override // com.android.internal.telephony.CarrierServicesSmsFilter.CarrierServicesSmsFilterCallbackInterface
        public void onFilterComplete(int i) {
            InboundSmsHandler.this.log("onFilterComplete: result is " + i, this.mTracker.getMessageId());
            if ((i & 1) != 0) {
                InboundSmsHandler.this.dropFilteredSms(this.mTracker, this.mSmsBroadcastReceiver, this.mBlock);
                return;
            }
            if (InboundSmsHandler.filterSms(this.mPdus, this.mDestPort, this.mTracker, this.mSmsBroadcastReceiver, this.mUserUnlocked, this.mBlock, this.mRemainingFilters)) {
                return;
            }
            if (this.mBlock) {
                if (this.mUserUnlocked) {
                    if (IOplusInboundSmsHandler.checkMmsApkInstalled(InboundSmsHandler.this.mContext)) {
                        InboundSmsHandler.this.romDispatchSmsDeliveryIntent(this.mPdus, this.mTracker.getFormat(), this.mDestPort, this.mSmsBroadcastReceiver, this.mTracker.isClass0(), this.mTracker.getSubId(), this.mTracker.getMessageId(), this.mBlock);
                        return;
                    } else {
                        InboundSmsHandler.this.log("onFilterComplete: dropping message as the sender is blocked", this.mTracker.getMessageId());
                        InboundSmsHandler.this.dropFilteredSms(this.mTracker, this.mSmsBroadcastReceiver, this.mBlock);
                        return;
                    }
                }
                InboundSmsHandler.this.sendMessage(3);
                return;
            }
            if (this.mUserUnlocked) {
                InboundSmsHandler.this.mImpl.updateBlockState(false);
                InboundSmsHandler.this.dispatchSmsDeliveryIntent(this.mPdus, this.mSmsFormat, this.mDestPort, this.mSmsBroadcastReceiver, this.mIsClass0, this.mSubId, this.mMessageId);
            } else {
                if (!InboundSmsHandler.this.isSkipNotifyFlagSet(i)) {
                    InboundSmsHandler.this.showNewMessageNotification();
                }
                InboundSmsHandler.this.sendMessage(3);
            }
        }
    }

    private void dropSms(SmsBroadcastReceiver smsBroadcastReceiver) {
        deleteFromRawTable(smsBroadcastReceiver.mDeleteWhere, smsBroadcastReceiver.mDeleteWhereArgs, 2);
        sendMessage(3);
    }

    protected void logWithLocalLog(String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    protected void logWithLocalLog(String str, long j) {
        log(str, j);
        this.mLocalLog.log(str + ", " + SmsController.formatCrossStackMessageId(j));
    }

    protected void logeWithLocalLog(String str) {
        loge(str);
        this.mLocalLog.log(str);
    }

    protected void logeWithLocalLog(String str, long j) {
        loge(str, j);
        this.mLocalLog.log(str + ", " + SmsController.formatCrossStackMessageId(j));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void log(String str) {
        Rlog.d(getName(), str);
    }

    protected void log(String str, long j) {
        log(str + ", " + SmsController.formatCrossStackMessageId(j));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void loge(String str) {
        Rlog.e(getName(), str);
    }

    protected void loge(String str, long j) {
        loge(str + ", " + SmsController.formatCrossStackMessageId(j));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void loge(String str, Throwable th) {
        Rlog.e(getName(), str, th);
    }

    @Override // com.android.internal.telephony.StateMachine
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println(getName() + " extends StateMachine:");
        indentingPrintWriter.increaseIndent();
        super.dump(fileDescriptor, indentingPrintWriter, strArr);
        CellBroadcastServiceManager cellBroadcastServiceManager = this.mCellBroadcastServiceManager;
        if (cellBroadcastServiceManager != null) {
            cellBroadcastServiceManager.dump(fileDescriptor, indentingPrintWriter, strArr);
        }
        indentingPrintWriter.println("mLocalLog:");
        indentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("mCarrierServiceLocalLog:");
        indentingPrintWriter.increaseIndent();
        this.mCarrierServiceLocalLog.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.decreaseIndent();
    }

    @VisibleForTesting
    public PowerManager.WakeLock getWakeLock() {
        return this.mWakeLock;
    }

    @VisibleForTesting
    public int getWakeLockTimeout() {
        return this.mWakeLockTimeout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWakeLockTimeout(int i) {
        this.mWakeLockTimeout = i;
    }

    @VisibleForTesting
    public void setSmsFiltersForTesting(@Nullable List<SmsFilter> list) {
        if (list == null) {
            this.mSmsFilters = createDefaultSmsFilters();
        } else {
            this.mSmsFilters = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class NewMessageNotificationActionReceiver extends BroadcastReceiver {
        private NewMessageNotificationActionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (InboundSmsHandler.ACTION_OPEN_SMS_APP.equals(intent.getAction()) && ((UserManager) context.getSystemService("user")).isUserUnlocked()) {
                context.startActivity(context.getPackageManager().getLaunchIntentForPackage(Telephony.Sms.getDefaultSmsPackage(context)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] decodeHexString(String str) {
        if (str == null || str.length() % 2 == 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 2;
            bArr[i / 2] = hexToByte(str.substring(i, i2));
            i = i2;
        }
        return bArr;
    }

    private byte hexToByte(String str) {
        int digit = toDigit(str.charAt(0));
        return (byte) ((digit << 4) + toDigit(str.charAt(1)));
    }

    private int toDigit(char c) {
        int digit = Character.digit(c, 16);
        if (digit == -1) {
            return 0;
        }
        return digit;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void registerNewMessageNotificationActionHandler(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_OPEN_SMS_APP);
        context.registerReceiver(new NewMessageNotificationActionReceiver(), intentFilter, 4);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    protected abstract class CbTestBroadcastReceiver extends BroadcastReceiver {
        protected final String mTestAction;

        protected abstract void handleTestAction(Intent intent);

        public CbTestBroadcastReceiver(String str) {
            this.mTestAction = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            InboundSmsHandler.this.logd("Received test intent action=" + intent.getAction());
            if (intent.getAction().equals(this.mTestAction)) {
                int phoneId = InboundSmsHandler.this.mPhone.getPhoneId();
                if (intent.getIntExtra("phone_id", phoneId) != phoneId) {
                    return;
                }
                handleTestAction(intent);
            }
        }
    }

    public IInboundSmsHandlerWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class InboundSmsHandlerWrapper implements IInboundSmsHandlerWrapper {
        public InboundSmsHandlerWrapper() {
        }

        @Override // com.android.internal.telephony.IInboundSmsHandlerWrapper
        public Uri getRawUri() {
            return InboundSmsHandler.this.sRawUri;
        }

        @Override // com.android.internal.telephony.IInboundSmsHandlerWrapper
        public void deleteFromRawTable(String str, String[] strArr, int i) {
            InboundSmsHandler.this.deleteFromRawTable(str, strArr, i);
        }
    }
}
