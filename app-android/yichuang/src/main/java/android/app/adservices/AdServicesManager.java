package android.app.adservices;

import android.app.adservices.IAdServicesManager;
import android.app.adservices.consent.ConsentParcel;
import android.app.adservices.topics.TopicParcel;
import android.app.sdksandbox.SdkSandboxManager;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesManager {
    public static final String AD_SERVICES_SYSTEM_SERVICE = "adservices_manager";
    public static final int MEASUREMENT_DELETION = 0;
    private static final Object SINGLETON_LOCK = new Object();
    private static AdServicesManager sSingleton;
    private final IAdServicesManager mService;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface DeletionApiType {
    }

    public AdServicesManager(IAdServicesManager iAdServicesManager) {
        Objects.requireNonNull(iAdServicesManager, "AdServicesManager is NULL!");
        this.mService = iAdServicesManager;
    }

    public static AdServicesManager getInstance(Context context) {
        synchronized (SINGLETON_LOCK) {
            if (sSingleton == null && Build.VERSION.SDK_INT >= 33) {
                IBinder iBinder = ((SdkSandboxManager) context.getSystemService(SdkSandboxManager.class)).getAdServicesManager();
                sSingleton = new AdServicesManager(IAdServicesManager.Stub.asInterface(iBinder));
            }
        }
        return sSingleton;
    }

    public ConsentParcel getConsent(int consentApiType) {
        try {
            return this.mService.getConsent(consentApiType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setConsent(ConsentParcel consentParcel) {
        Objects.requireNonNull(consentParcel);
        try {
            this.mService.setConsent(consentParcel);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordNotificationDisplayed(boolean wasNotificationDisplayed) {
        try {
            this.mService.recordNotificationDisplayed(wasNotificationDisplayed);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean wasNotificationDisplayed() {
        try {
            return this.mService.wasNotificationDisplayed();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordGaUxNotificationDisplayed(boolean wasNotificationDisplayed) {
        try {
            this.mService.recordGaUxNotificationDisplayed(wasNotificationDisplayed);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getUserManualInteractionWithConsent() {
        try {
            return this.mService.getUserManualInteractionWithConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordUserManualInteractionWithConsent(int interaction) {
        try {
            this.mService.recordUserManualInteractionWithConsent(interaction);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean wasGaUxNotificationDisplayed() {
        try {
            return this.mService.wasGaUxNotificationDisplayed();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean wasPasNotificationDisplayed() {
        try {
            return this.mService.wasPasNotificationDisplayed();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordPasNotificationDisplayed(boolean wasNotificationDisplayed) {
        try {
            this.mService.recordPasNotificationDisplayed(wasNotificationDisplayed);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean wasPasNotificationOpened() {
        try {
            return this.mService.wasPasNotificationOpened();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordPasNotificationOpened(boolean wasNotificationOpened) {
        try {
            this.mService.recordPasNotificationOpened(wasNotificationOpened);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordBlockedTopic(List<TopicParcel> blockedTopicParcels) {
        try {
            this.mService.recordBlockedTopic(blockedTopicParcels);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeBlockedTopic(TopicParcel blockedTopicParcel) {
        try {
            this.mService.removeBlockedTopic(blockedTopicParcel);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public List<TopicParcel> retrieveAllBlockedTopics() {
        try {
            return this.mService.retrieveAllBlockedTopics();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearAllBlockedTopics() {
        try {
            this.mService.clearAllBlockedTopics();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public List<String> getKnownAppsWithConsent(List<String> installedPackages) {
        try {
            return this.mService.getKnownAppsWithConsent(installedPackages);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public List<String> getAppsWithRevokedConsent(List<String> installedPackages) {
        try {
            return this.mService.getAppsWithRevokedConsent(installedPackages);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setConsentForApp(String packageName, int packageUid, boolean isConsentRevoked) {
        try {
            this.mService.setConsentForApp(packageName, packageUid, isConsentRevoked);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearKnownAppsWithConsent() {
        try {
            this.mService.clearKnownAppsWithConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearAllAppConsentData() {
        try {
            this.mService.clearAllAppConsentData();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isConsentRevokedForApp(String packageName, int packageUid) {
        try {
            return this.mService.isConsentRevokedForApp(packageName, packageUid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setConsentForAppIfNew(String packageName, int packageUid, boolean isConsentRevoked) {
        try {
            return this.mService.setConsentForAppIfNew(packageName, packageUid, isConsentRevoked);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearConsentForUninstalledApp(String packageName, int packageUid) {
        try {
            this.mService.clearConsentForUninstalledApp(packageName, packageUid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordAdServicesDeletionOccurred(int deletionType) {
        try {
            this.mService.recordAdServicesDeletionOccurred(deletionType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordDefaultConsent(boolean defaultConsent) {
        try {
            this.mService.recordDefaultConsent(defaultConsent);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordTopicsDefaultConsent(boolean defaultConsent) {
        try {
            this.mService.recordTopicsDefaultConsent(defaultConsent);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordFledgeDefaultConsent(boolean defaultConsent) {
        try {
            this.mService.recordFledgeDefaultConsent(defaultConsent);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordMeasurementDefaultConsent(boolean defaultConsent) {
        try {
            this.mService.recordMeasurementDefaultConsent(defaultConsent);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void recordDefaultAdIdState(boolean defaultAdIdState) {
        try {
            this.mService.recordDefaultAdIdState(defaultAdIdState);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean needsToHandleRollbackReconciliation(int deletionType) {
        try {
            return this.mService.needsToHandleRollbackReconciliation(deletionType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getDefaultConsent() {
        try {
            return this.mService.getDefaultConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getTopicsDefaultConsent() {
        try {
            return this.mService.getTopicsDefaultConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getFledgeDefaultConsent() {
        try {
            return this.mService.getFledgeDefaultConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getMeasurementDefaultConsent() {
        try {
            return this.mService.getMeasurementDefaultConsent();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getDefaultAdIdState() {
        try {
            return this.mService.getDefaultAdIdState();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getCurrentPrivacySandboxFeature() {
        try {
            return this.mService.getCurrentPrivacySandboxFeature();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setCurrentPrivacySandboxFeature(String featureType) {
        try {
            this.mService.setCurrentPrivacySandboxFeature(featureType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isAdIdEnabled() {
        try {
            return this.mService.isAdIdEnabled();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setAdIdEnabled(boolean isAdIdEnabled) {
        try {
            this.mService.setAdIdEnabled(isAdIdEnabled);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isU18Account() {
        try {
            return this.mService.isU18Account();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setU18Account(boolean isU18Account) {
        try {
            this.mService.setU18Account(isU18Account);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isEntryPointEnabled() {
        try {
            return this.mService.isEntryPointEnabled();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setEntryPointEnabled(boolean isEntryPointEnabled) {
        try {
            this.mService.setEntryPointEnabled(isEntryPointEnabled);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isAdultAccount() {
        try {
            return this.mService.isAdultAccount();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setAdultAccount(boolean isAdultAccount) {
        try {
            this.mService.setAdultAccount(isAdultAccount);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean wasU18NotificationDisplayed() {
        try {
            return this.mService.wasU18NotificationDisplayed();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setU18NotificationDisplayed(boolean wasU18NotificationDisplayed) {
        try {
            this.mService.setU18NotificationDisplayed(wasU18NotificationDisplayed);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getUx() {
        try {
            return this.mService.getUx();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setUx(String ux) {
        try {
            this.mService.setUx(ux);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getEnrollmentChannel() {
        try {
            return this.mService.getEnrollmentChannel();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setEnrollmentChannel(String enrollmentChannel) {
        try {
            this.mService.setEnrollmentChannel(enrollmentChannel);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isMeasurementDataReset() {
        try {
            return this.mService.isMeasurementDataReset();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setMeasurementDataReset(boolean isMeasurementDataReset) {
        try {
            this.mService.setMeasurementDataReset(isMeasurementDataReset);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isPaDataReset() {
        try {
            return this.mService.isPaDataReset();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPaDataReset(boolean isPaDataReset) {
        try {
            this.mService.setPaDataReset(isPaDataReset);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
