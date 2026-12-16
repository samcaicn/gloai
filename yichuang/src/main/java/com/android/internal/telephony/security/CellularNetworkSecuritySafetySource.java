package com.android.internal.telephony.security;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.safetycenter.SafetyCenterManager;
import android.safetycenter.SafetyEvent;
import android.safetycenter.SafetySourceData;
import android.safetycenter.SafetySourceIssue;
import android.safetycenter.SafetySourceStatus;
import android.text.format.DateFormat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.imsphone.ImsRttTextHandler;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CellularNetworkSecuritySafetySource {
    private static final Intent CELLULAR_NETWORK_SECURITY_SETTINGS_INTENT = new Intent("android.settings.CELLULAR_NETWORK_SECURITY");
    private static CellularNetworkSecuritySafetySource sInstance;
    private boolean mIdentifierDisclosureIssuesEnabled;
    private boolean mNullCipherStateIssuesEnabled;
    private final SafetyCenterManagerWrapper mSafetyCenterManagerWrapper;
    private HashMap<Integer, Integer> mNullCipherStates = new HashMap<>();
    private HashMap<Integer, IdentifierDisclosure> mIdentifierDisclosures = new HashMap<>();
    private final SubscriptionManagerService mSubscriptionManagerService = SubscriptionManagerService.getInstance();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    @interface NullCipherState {
    }

    public static synchronized CellularNetworkSecuritySafetySource getInstance(Context context) {
        CellularNetworkSecuritySafetySource cellularNetworkSecuritySafetySource;
        synchronized (CellularNetworkSecuritySafetySource.class) {
            try {
                if (sInstance == null) {
                    sInstance = new CellularNetworkSecuritySafetySource(new SafetyCenterManagerWrapper(context));
                }
                cellularNetworkSecuritySafetySource = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cellularNetworkSecuritySafetySource;
    }

    @VisibleForTesting
    public CellularNetworkSecuritySafetySource(SafetyCenterManagerWrapper safetyCenterManagerWrapper) {
        this.mSafetyCenterManagerWrapper = safetyCenterManagerWrapper;
    }

    public synchronized void setNullCipherIssueEnabled(Context context, boolean z) {
        this.mNullCipherStateIssuesEnabled = z;
        this.mNullCipherStates.clear();
        updateSafetyCenter(context);
    }

    public synchronized void setNullCipherState(Context context, int i, int i2) {
        this.mNullCipherStates.put(Integer.valueOf(i), Integer.valueOf(i2));
        updateSafetyCenter(context);
    }

    public synchronized void clearNullCipherState(Context context, int i) {
        this.mNullCipherStates.remove(Integer.valueOf(i));
        updateSafetyCenter(context);
    }

    public synchronized void setIdentifierDisclosureIssueEnabled(Context context, boolean z) {
        if (z != this.mIdentifierDisclosureIssuesEnabled) {
            this.mIdentifierDisclosureIssuesEnabled = z;
            this.mIdentifierDisclosures.clear();
            updateSafetyCenter(context);
        }
    }

    public synchronized void setIdentifierDisclosure(Context context, int i, int i2, Instant instant, Instant instant2) {
        this.mIdentifierDisclosures.put(Integer.valueOf(i), new IdentifierDisclosure(i2, instant, instant2));
        updateSafetyCenter(context);
    }

    public synchronized void clearIdentifierDisclosure(Context context, int i) {
        this.mIdentifierDisclosures.remove(Integer.valueOf(i));
        updateSafetyCenter(context);
    }

    public synchronized void refresh(Context context, String str) {
        this.mSafetyCenterManagerWrapper.setRefreshedSafetySourceData(str, getSafetySourceData(context));
    }

    private void updateSafetyCenter(Context context) {
        this.mSafetyCenterManagerWrapper.setSafetySourceData(getSafetySourceData(context));
    }

    private boolean isSafetySourceHidden() {
        return (this.mNullCipherStateIssuesEnabled || this.mIdentifierDisclosureIssuesEnabled) ? false : true;
    }

    private SafetySourceData getSafetySourceData(final Context context) {
        if (isSafetySourceHidden()) {
            return null;
        }
        SafetySourceIssue[] safetySourceIssueArr = (SafetySourceIssue[]) Stream.concat(this.mNullCipherStates.entrySet().stream().map(new Function() { // from class: com.android.internal.telephony.security.CellularNetworkSecuritySafetySource$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Optional lambda$getSafetySourceData$0;
                lambda$getSafetySourceData$0 = CellularNetworkSecuritySafetySource.this.lambda$getSafetySourceData$0(context, (Map.Entry) obj);
                return lambda$getSafetySourceData$0;
            }
        }), this.mIdentifierDisclosures.entrySet().stream().map(new Function() { // from class: com.android.internal.telephony.security.CellularNetworkSecuritySafetySource$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Optional lambda$getSafetySourceData$1;
                lambda$getSafetySourceData$1 = CellularNetworkSecuritySafetySource.this.lambda$getSafetySourceData$1(context, (Map.Entry) obj);
                return lambda$getSafetySourceData$1;
            }
        })).flatMap(new Function() { // from class: com.android.internal.telephony.security.CellularNetworkSecuritySafetySource$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Optional) obj).stream();
            }
        }).toArray(new IntFunction() { // from class: com.android.internal.telephony.security.CellularNetworkSecuritySafetySource$$ExternalSyntheticLambda3
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                SafetySourceIssue[] lambda$getSafetySourceData$2;
                lambda$getSafetySourceData$2 = CellularNetworkSecuritySafetySource.lambda$getSafetySourceData$2(i);
                return lambda$getSafetySourceData$2;
            }
        });
        SafetySourceData.Builder builder = new SafetySourceData.Builder();
        int i = ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS;
        for (SafetySourceIssue safetySourceIssue : safetySourceIssueArr) {
            builder.addIssue(safetySourceIssue);
            i = Math.max(i, safetySourceIssue.getSeverityLevel());
        }
        builder.setStatus(new SafetySourceStatus.Builder(context.getString(17041718), context.getString(17041717), i).setPendingIntent(this.mSafetyCenterManagerWrapper.getActivityPendingIntent(context, CELLULAR_NETWORK_SECURITY_SETTINGS_INTENT)).build());
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Optional lambda$getSafetySourceData$0(Context context, Map.Entry entry) {
        return getNullCipherIssue(context, ((Integer) entry.getKey()).intValue(), ((Integer) entry.getValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Optional lambda$getSafetySourceData$1(Context context, Map.Entry entry) {
        return getIdentifierDisclosureIssue(context, ((Integer) entry.getKey()).intValue(), (IdentifierDisclosure) entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SafetySourceIssue[] lambda$getSafetySourceData$2(int i) {
        return new SafetySourceIssue[i];
    }

    private Optional<SafetySourceIssue> getNullCipherIssue(Context context, int i, int i2) {
        SafetySourceIssue.Builder builder;
        SafetySourceIssue.Notification build;
        if (!this.mNullCipherStateIssuesEnabled) {
            return Optional.empty();
        }
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        if (i2 == 0) {
            return Optional.empty();
        }
        if (i2 == 1) {
            builder = new SafetySourceIssue.Builder("null_cipher_non_encrypted_" + i, context.getString(17041726, subscriptionInfoInternal.getDisplayName()), context.getString(17041725, subscriptionInfoInternal.getDisplayName()), ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS, "null_cipher_encrypted");
            build = new SafetySourceIssue.Notification.Builder(context.getString(17041726, subscriptionInfoInternal.getDisplayName()), context.getString(17041725, subscriptionInfoInternal.getDisplayName())).build();
        } else if (i2 == 2) {
            builder = new SafetySourceIssue.Builder("null_cipher_non_encrypted_" + i, context.getString(17041729), context.getString(17041727, subscriptionInfoInternal.getDisplayName()), 300, "null_cipher_non_encrypted");
            build = new SafetySourceIssue.Notification.Builder(context.getString(17041729), context.getString(17041728, subscriptionInfoInternal.getDisplayName())).build();
        } else {
            throw new AssertionError();
        }
        builder.setNotificationBehavior(300).setIssueCategory(400).setCustomNotification(build).addAction(new SafetySourceIssue.Action.Builder("cellular_security_settings", context.getString(17041724), this.mSafetyCenterManagerWrapper.getActivityPendingIntent(context, CELLULAR_NETWORK_SECURITY_SETTINGS_INTENT)).build());
        Intent learnMoreIntent = getLearnMoreIntent(context);
        if (learnMoreIntent != null) {
            builder.addAction(new SafetySourceIssue.Action.Builder("learn_more", context.getString(17041723), this.mSafetyCenterManagerWrapper.getActivityPendingIntent(context, learnMoreIntent)).build());
        }
        return Optional.of(builder.build());
    }

    private Optional<SafetySourceIssue> getIdentifierDisclosureIssue(Context context, int i, IdentifierDisclosure identifierDisclosure) {
        if (!this.mIdentifierDisclosureIssuesEnabled || identifierDisclosure.getDisclosureCount() == 0) {
            return Optional.empty();
        }
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        SafetySourceIssue.Builder addAction = new SafetySourceIssue.Builder("identifier_disclosure_" + i, context.getString(17041721), context.getString(17041719, getCurrentTime(), subscriptionInfoInternal.getDisplayName()), 300, "identifier_disclosure").setNotificationBehavior(300).setIssueCategory(400).setCustomNotification(new SafetySourceIssue.Notification.Builder(context.getString(17041721), context.getString(17041720, getCurrentTime(), subscriptionInfoInternal.getDisplayName())).build()).addAction(new SafetySourceIssue.Action.Builder("cellular_security_settings", context.getString(17041724), this.mSafetyCenterManagerWrapper.getActivityPendingIntent(context, CELLULAR_NETWORK_SECURITY_SETTINGS_INTENT)).build());
        Intent learnMoreIntent = getLearnMoreIntent(context);
        if (learnMoreIntent != null) {
            addAction.addAction(new SafetySourceIssue.Action.Builder("learn_more", context.getString(17041723), this.mSafetyCenterManagerWrapper.getActivityPendingIntent(context, learnMoreIntent)).build());
        }
        return Optional.of(addAction.build());
    }

    private String getCurrentTime() {
        return Instant.now().atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm"))).toString();
    }

    private Intent getLearnMoreIntent(Context context) {
        try {
            String string = context.getString(17041716);
            if (string.isEmpty()) {
                return null;
            }
            return new Intent("android.intent.action.VIEW", Uri.parse(string));
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class SafetyCenterManagerWrapper {
        private final SafetyCenterManager mSafetyCenterManager;

        public SafetyCenterManagerWrapper(Context context) {
            this.mSafetyCenterManager = (SafetyCenterManager) context.getSystemService(SafetyCenterManager.class);
        }

        public PendingIntent getActivityPendingIntent(Context context, Intent intent) {
            return PendingIntent.getActivity(context, 0, intent, 67108864);
        }

        public void setSafetySourceData(SafetySourceData safetySourceData) {
            this.mSafetyCenterManager.setSafetySourceData("AndroidCellularNetworkSecurity", safetySourceData, new SafetyEvent.Builder(100).build());
        }

        public void setRefreshedSafetySourceData(String str, SafetySourceData safetySourceData) {
            this.mSafetyCenterManager.setSafetySourceData("AndroidCellularNetworkSecurity", safetySourceData, new SafetyEvent.Builder(ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS).setRefreshBroadcastId(str).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class IdentifierDisclosure {
        private final int mDisclosureCount;
        private final Instant mWindowEnd;
        private final Instant mWindowStart;

        private IdentifierDisclosure(int i, Instant instant, Instant instant2) {
            this.mDisclosureCount = i;
            this.mWindowStart = instant;
            this.mWindowEnd = instant2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getDisclosureCount() {
            return this.mDisclosureCount;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof IdentifierDisclosure)) {
                return false;
            }
            IdentifierDisclosure identifierDisclosure = (IdentifierDisclosure) obj;
            return this.mDisclosureCount == identifierDisclosure.mDisclosureCount && Objects.equals(this.mWindowStart, identifierDisclosure.mWindowStart) && Objects.equals(this.mWindowEnd, identifierDisclosure.mWindowEnd);
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mDisclosureCount), this.mWindowStart, this.mWindowEnd);
        }
    }
}
