package android.app.adservices;

import android.app.adservices.consent.ConsentParcel;
import android.app.adservices.topics.TopicParcel;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdServicesManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.adservices.IAdServicesManager";

    void clearAllAppConsentData() throws RemoteException;

    void clearAllBlockedTopics() throws RemoteException;

    void clearConsentForUninstalledApp(String str, int i) throws RemoteException;

    void clearKnownAppsWithConsent() throws RemoteException;

    List<String> getAppsWithRevokedConsent(List<String> list) throws RemoteException;

    ConsentParcel getConsent(int i) throws RemoteException;

    String getCurrentPrivacySandboxFeature() throws RemoteException;

    boolean getDefaultAdIdState() throws RemoteException;

    boolean getDefaultConsent() throws RemoteException;

    String getEnrollmentChannel() throws RemoteException;

    boolean getFledgeDefaultConsent() throws RemoteException;

    List<String> getKnownAppsWithConsent(List<String> list) throws RemoteException;

    boolean getMeasurementDefaultConsent() throws RemoteException;

    boolean getTopicsDefaultConsent() throws RemoteException;

    int getUserManualInteractionWithConsent() throws RemoteException;

    String getUx() throws RemoteException;

    boolean isAdIdEnabled() throws RemoteException;

    boolean isAdultAccount() throws RemoteException;

    boolean isConsentRevokedForApp(String str, int i) throws RemoteException;

    boolean isEntryPointEnabled() throws RemoteException;

    boolean isMeasurementDataReset() throws RemoteException;

    boolean isPaDataReset() throws RemoteException;

    boolean isU18Account() throws RemoteException;

    boolean needsToHandleRollbackReconciliation(int i) throws RemoteException;

    void recordAdServicesDeletionOccurred(int i) throws RemoteException;

    void recordBlockedTopic(List<TopicParcel> list) throws RemoteException;

    void recordDefaultAdIdState(boolean z) throws RemoteException;

    void recordDefaultConsent(boolean z) throws RemoteException;

    void recordFledgeDefaultConsent(boolean z) throws RemoteException;

    void recordGaUxNotificationDisplayed(boolean z) throws RemoteException;

    void recordMeasurementDefaultConsent(boolean z) throws RemoteException;

    void recordNotificationDisplayed(boolean z) throws RemoteException;

    void recordPasNotificationDisplayed(boolean z) throws RemoteException;

    void recordPasNotificationOpened(boolean z) throws RemoteException;

    void recordTopicsDefaultConsent(boolean z) throws RemoteException;

    void recordUserManualInteractionWithConsent(int i) throws RemoteException;

    void removeBlockedTopic(TopicParcel topicParcel) throws RemoteException;

    List<TopicParcel> retrieveAllBlockedTopics() throws RemoteException;

    void setAdIdEnabled(boolean z) throws RemoteException;

    void setAdultAccount(boolean z) throws RemoteException;

    void setConsent(ConsentParcel consentParcel) throws RemoteException;

    void setConsentForApp(String str, int i, boolean z) throws RemoteException;

    boolean setConsentForAppIfNew(String str, int i, boolean z) throws RemoteException;

    void setCurrentPrivacySandboxFeature(String str) throws RemoteException;

    void setEnrollmentChannel(String str) throws RemoteException;

    void setEntryPointEnabled(boolean z) throws RemoteException;

    void setMeasurementDataReset(boolean z) throws RemoteException;

    void setPaDataReset(boolean z) throws RemoteException;

    void setU18Account(boolean z) throws RemoteException;

    void setU18NotificationDisplayed(boolean z) throws RemoteException;

    void setUx(String str) throws RemoteException;

    boolean wasGaUxNotificationDisplayed() throws RemoteException;

    boolean wasNotificationDisplayed() throws RemoteException;

    boolean wasPasNotificationDisplayed() throws RemoteException;

    boolean wasPasNotificationOpened() throws RemoteException;

    boolean wasU18NotificationDisplayed() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdServicesManager {
        @Override // android.app.adservices.IAdServicesManager
        public ConsentParcel getConsent(int consentApiType) throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setConsent(ConsentParcel consentParcel) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordAdServicesDeletionOccurred(int deletionType) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean needsToHandleRollbackReconciliation(int deletionType) throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean wasNotificationDisplayed() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordGaUxNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean wasGaUxNotificationDisplayed() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordPasNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean wasPasNotificationDisplayed() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordPasNotificationOpened(boolean wasNotificationOpened) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean wasPasNotificationOpened() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordUserManualInteractionWithConsent(int interactionId) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public int getUserManualInteractionWithConsent() throws RemoteException {
            return 0;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordBlockedTopic(List<TopicParcel> blockedTopicParcels) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void removeBlockedTopic(TopicParcel blockedTopicParcel) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public List<TopicParcel> retrieveAllBlockedTopics() throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void clearAllBlockedTopics() throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordDefaultConsent(boolean defaultConsent) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordTopicsDefaultConsent(boolean defaultConsent) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordFledgeDefaultConsent(boolean defaultConsent) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordMeasurementDefaultConsent(boolean defaultConsent) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void recordDefaultAdIdState(boolean defaultAdIdState) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean getDefaultConsent() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean getTopicsDefaultConsent() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean getFledgeDefaultConsent() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean getMeasurementDefaultConsent() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean getDefaultAdIdState() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public String getCurrentPrivacySandboxFeature() throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setCurrentPrivacySandboxFeature(String featureType) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public List<String> getKnownAppsWithConsent(List<String> installedPackages) throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public List<String> getAppsWithRevokedConsent(List<String> installedPackages) throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setConsentForApp(String packageName, int packageUid, boolean isConsentRevoked) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void clearKnownAppsWithConsent() throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public void clearAllAppConsentData() throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isConsentRevokedForApp(String packageName, int packageUid) throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean setConsentForAppIfNew(String packageName, int packageUid, boolean isConsentRevoked) throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void clearConsentForUninstalledApp(String packageName, int packageUid) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isAdIdEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setAdIdEnabled(boolean isAdIdEnabled) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isU18Account() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setU18Account(boolean isU18Account) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isEntryPointEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setEntryPointEnabled(boolean isEntryPointEnabled) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isAdultAccount() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setAdultAccount(boolean isAdultAccount) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean wasU18NotificationDisplayed() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setU18NotificationDisplayed(boolean wasU18NotificationDisplayed) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public String getUx() throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setUx(String ux) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public String getEnrollmentChannel() throws RemoteException {
            return null;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setEnrollmentChannel(String enrollmentChannel) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isMeasurementDataReset() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setMeasurementDataReset(boolean isMeasurementDataReset) throws RemoteException {
        }

        @Override // android.app.adservices.IAdServicesManager
        public boolean isPaDataReset() throws RemoteException {
            return false;
        }

        @Override // android.app.adservices.IAdServicesManager
        public void setPaDataReset(boolean isPaDataReset) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdServicesManager {
        static final int TRANSACTION_clearAllAppConsentData = 35;
        static final int TRANSACTION_clearAllBlockedTopics = 18;
        static final int TRANSACTION_clearConsentForUninstalledApp = 38;
        static final int TRANSACTION_clearKnownAppsWithConsent = 34;
        static final int TRANSACTION_getAppsWithRevokedConsent = 32;
        static final int TRANSACTION_getConsent = 1;
        static final int TRANSACTION_getCurrentPrivacySandboxFeature = 29;
        static final int TRANSACTION_getDefaultAdIdState = 28;
        static final int TRANSACTION_getDefaultConsent = 24;
        static final int TRANSACTION_getEnrollmentChannel = 51;
        static final int TRANSACTION_getFledgeDefaultConsent = 26;
        static final int TRANSACTION_getKnownAppsWithConsent = 31;
        static final int TRANSACTION_getMeasurementDefaultConsent = 27;
        static final int TRANSACTION_getTopicsDefaultConsent = 25;
        static final int TRANSACTION_getUserManualInteractionWithConsent = 14;
        static final int TRANSACTION_getUx = 49;
        static final int TRANSACTION_isAdIdEnabled = 39;
        static final int TRANSACTION_isAdultAccount = 45;
        static final int TRANSACTION_isConsentRevokedForApp = 36;
        static final int TRANSACTION_isEntryPointEnabled = 43;
        static final int TRANSACTION_isMeasurementDataReset = 53;
        static final int TRANSACTION_isPaDataReset = 55;
        static final int TRANSACTION_isU18Account = 41;
        static final int TRANSACTION_needsToHandleRollbackReconciliation = 4;
        static final int TRANSACTION_recordAdServicesDeletionOccurred = 3;
        static final int TRANSACTION_recordBlockedTopic = 15;
        static final int TRANSACTION_recordDefaultAdIdState = 23;
        static final int TRANSACTION_recordDefaultConsent = 19;
        static final int TRANSACTION_recordFledgeDefaultConsent = 21;
        static final int TRANSACTION_recordGaUxNotificationDisplayed = 7;
        static final int TRANSACTION_recordMeasurementDefaultConsent = 22;
        static final int TRANSACTION_recordNotificationDisplayed = 5;
        static final int TRANSACTION_recordPasNotificationDisplayed = 9;
        static final int TRANSACTION_recordPasNotificationOpened = 11;
        static final int TRANSACTION_recordTopicsDefaultConsent = 20;
        static final int TRANSACTION_recordUserManualInteractionWithConsent = 13;
        static final int TRANSACTION_removeBlockedTopic = 16;
        static final int TRANSACTION_retrieveAllBlockedTopics = 17;
        static final int TRANSACTION_setAdIdEnabled = 40;
        static final int TRANSACTION_setAdultAccount = 46;
        static final int TRANSACTION_setConsent = 2;
        static final int TRANSACTION_setConsentForApp = 33;
        static final int TRANSACTION_setConsentForAppIfNew = 37;
        static final int TRANSACTION_setCurrentPrivacySandboxFeature = 30;
        static final int TRANSACTION_setEnrollmentChannel = 52;
        static final int TRANSACTION_setEntryPointEnabled = 44;
        static final int TRANSACTION_setMeasurementDataReset = 54;
        static final int TRANSACTION_setPaDataReset = 56;
        static final int TRANSACTION_setU18Account = 42;
        static final int TRANSACTION_setU18NotificationDisplayed = 48;
        static final int TRANSACTION_setUx = 50;
        static final int TRANSACTION_wasGaUxNotificationDisplayed = 8;
        static final int TRANSACTION_wasNotificationDisplayed = 6;
        static final int TRANSACTION_wasPasNotificationDisplayed = 10;
        static final int TRANSACTION_wasPasNotificationOpened = 12;
        static final int TRANSACTION_wasU18NotificationDisplayed = 47;

        public Stub() {
            attachInterface(this, IAdServicesManager.DESCRIPTOR);
        }

        public static IAdServicesManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdServicesManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdServicesManager)) {
                return (IAdServicesManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getConsent";
                case 2:
                    return "setConsent";
                case 3:
                    return "recordAdServicesDeletionOccurred";
                case 4:
                    return "needsToHandleRollbackReconciliation";
                case 5:
                    return "recordNotificationDisplayed";
                case 6:
                    return "wasNotificationDisplayed";
                case 7:
                    return "recordGaUxNotificationDisplayed";
                case 8:
                    return "wasGaUxNotificationDisplayed";
                case 9:
                    return "recordPasNotificationDisplayed";
                case 10:
                    return "wasPasNotificationDisplayed";
                case 11:
                    return "recordPasNotificationOpened";
                case 12:
                    return "wasPasNotificationOpened";
                case 13:
                    return "recordUserManualInteractionWithConsent";
                case 14:
                    return "getUserManualInteractionWithConsent";
                case 15:
                    return "recordBlockedTopic";
                case 16:
                    return "removeBlockedTopic";
                case 17:
                    return "retrieveAllBlockedTopics";
                case 18:
                    return "clearAllBlockedTopics";
                case 19:
                    return "recordDefaultConsent";
                case 20:
                    return "recordTopicsDefaultConsent";
                case 21:
                    return "recordFledgeDefaultConsent";
                case 22:
                    return "recordMeasurementDefaultConsent";
                case 23:
                    return "recordDefaultAdIdState";
                case 24:
                    return "getDefaultConsent";
                case 25:
                    return "getTopicsDefaultConsent";
                case 26:
                    return "getFledgeDefaultConsent";
                case 27:
                    return "getMeasurementDefaultConsent";
                case 28:
                    return "getDefaultAdIdState";
                case 29:
                    return "getCurrentPrivacySandboxFeature";
                case TRANSACTION_setCurrentPrivacySandboxFeature /* 30 */:
                    return "setCurrentPrivacySandboxFeature";
                case TRANSACTION_getKnownAppsWithConsent /* 31 */:
                    return "getKnownAppsWithConsent";
                case TRANSACTION_getAppsWithRevokedConsent /* 32 */:
                    return "getAppsWithRevokedConsent";
                case TRANSACTION_setConsentForApp /* 33 */:
                    return "setConsentForApp";
                case TRANSACTION_clearKnownAppsWithConsent /* 34 */:
                    return "clearKnownAppsWithConsent";
                case TRANSACTION_clearAllAppConsentData /* 35 */:
                    return "clearAllAppConsentData";
                case TRANSACTION_isConsentRevokedForApp /* 36 */:
                    return "isConsentRevokedForApp";
                case TRANSACTION_setConsentForAppIfNew /* 37 */:
                    return "setConsentForAppIfNew";
                case TRANSACTION_clearConsentForUninstalledApp /* 38 */:
                    return "clearConsentForUninstalledApp";
                case TRANSACTION_isAdIdEnabled /* 39 */:
                    return "isAdIdEnabled";
                case TRANSACTION_setAdIdEnabled /* 40 */:
                    return "setAdIdEnabled";
                case TRANSACTION_isU18Account /* 41 */:
                    return "isU18Account";
                case TRANSACTION_setU18Account /* 42 */:
                    return "setU18Account";
                case TRANSACTION_isEntryPointEnabled /* 43 */:
                    return "isEntryPointEnabled";
                case TRANSACTION_setEntryPointEnabled /* 44 */:
                    return "setEntryPointEnabled";
                case TRANSACTION_isAdultAccount /* 45 */:
                    return "isAdultAccount";
                case TRANSACTION_setAdultAccount /* 46 */:
                    return "setAdultAccount";
                case TRANSACTION_wasU18NotificationDisplayed /* 47 */:
                    return "wasU18NotificationDisplayed";
                case TRANSACTION_setU18NotificationDisplayed /* 48 */:
                    return "setU18NotificationDisplayed";
                case TRANSACTION_getUx /* 49 */:
                    return "getUx";
                case TRANSACTION_setUx /* 50 */:
                    return "setUx";
                case TRANSACTION_getEnrollmentChannel /* 51 */:
                    return "getEnrollmentChannel";
                case TRANSACTION_setEnrollmentChannel /* 52 */:
                    return "setEnrollmentChannel";
                case TRANSACTION_isMeasurementDataReset /* 53 */:
                    return "isMeasurementDataReset";
                case TRANSACTION_setMeasurementDataReset /* 54 */:
                    return "setMeasurementDataReset";
                case TRANSACTION_isPaDataReset /* 55 */:
                    return "isPaDataReset";
                case TRANSACTION_setPaDataReset /* 56 */:
                    return "setPaDataReset";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IAdServicesManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdServicesManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    ConsentParcel _result = getConsent(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    ConsentParcel _arg02 = (ConsentParcel) data.readTypedObject(ConsentParcel.CREATOR);
                    setConsent(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    recordAdServicesDeletionOccurred(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    boolean _result2 = needsToHandleRollbackReconciliation(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 5:
                    boolean _arg05 = data.readBoolean();
                    recordNotificationDisplayed(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    boolean _result3 = wasNotificationDisplayed();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 7:
                    boolean _arg06 = data.readBoolean();
                    recordGaUxNotificationDisplayed(_arg06);
                    reply.writeNoException();
                    return true;
                case 8:
                    boolean _result4 = wasGaUxNotificationDisplayed();
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 9:
                    boolean _arg07 = data.readBoolean();
                    recordPasNotificationDisplayed(_arg07);
                    reply.writeNoException();
                    return true;
                case 10:
                    boolean _result5 = wasPasNotificationDisplayed();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 11:
                    boolean _arg08 = data.readBoolean();
                    recordPasNotificationOpened(_arg08);
                    reply.writeNoException();
                    return true;
                case 12:
                    boolean _result6 = wasPasNotificationOpened();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 13:
                    int _arg09 = data.readInt();
                    recordUserManualInteractionWithConsent(_arg09);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _result7 = getUserManualInteractionWithConsent();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 15:
                    List<TopicParcel> _arg010 = data.createTypedArrayList(TopicParcel.CREATOR);
                    recordBlockedTopic(_arg010);
                    reply.writeNoException();
                    return true;
                case 16:
                    TopicParcel _arg011 = (TopicParcel) data.readTypedObject(TopicParcel.CREATOR);
                    removeBlockedTopic(_arg011);
                    reply.writeNoException();
                    return true;
                case 17:
                    List<TopicParcel> _result8 = retrieveAllBlockedTopics();
                    reply.writeNoException();
                    _Parcel.writeTypedList(reply, _result8, 1);
                    return true;
                case 18:
                    clearAllBlockedTopics();
                    reply.writeNoException();
                    return true;
                case 19:
                    boolean _arg012 = data.readBoolean();
                    recordDefaultConsent(_arg012);
                    reply.writeNoException();
                    return true;
                case 20:
                    boolean _arg013 = data.readBoolean();
                    recordTopicsDefaultConsent(_arg013);
                    reply.writeNoException();
                    return true;
                case 21:
                    boolean _arg014 = data.readBoolean();
                    recordFledgeDefaultConsent(_arg014);
                    reply.writeNoException();
                    return true;
                case 22:
                    boolean _arg015 = data.readBoolean();
                    recordMeasurementDefaultConsent(_arg015);
                    reply.writeNoException();
                    return true;
                case 23:
                    boolean _arg016 = data.readBoolean();
                    recordDefaultAdIdState(_arg016);
                    reply.writeNoException();
                    return true;
                case 24:
                    boolean _result9 = getDefaultConsent();
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 25:
                    boolean _result10 = getTopicsDefaultConsent();
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 26:
                    boolean _result11 = getFledgeDefaultConsent();
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 27:
                    boolean _result12 = getMeasurementDefaultConsent();
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 28:
                    boolean _result13 = getDefaultAdIdState();
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 29:
                    String _result14 = getCurrentPrivacySandboxFeature();
                    reply.writeNoException();
                    reply.writeString(_result14);
                    return true;
                case TRANSACTION_setCurrentPrivacySandboxFeature /* 30 */:
                    String _arg017 = data.readString();
                    setCurrentPrivacySandboxFeature(_arg017);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getKnownAppsWithConsent /* 31 */:
                    List<String> _arg018 = data.createStringArrayList();
                    List<String> _result15 = getKnownAppsWithConsent(_arg018);
                    reply.writeNoException();
                    reply.writeStringList(_result15);
                    return true;
                case TRANSACTION_getAppsWithRevokedConsent /* 32 */:
                    List<String> _arg019 = data.createStringArrayList();
                    List<String> _result16 = getAppsWithRevokedConsent(_arg019);
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                case TRANSACTION_setConsentForApp /* 33 */:
                    String _arg020 = data.readString();
                    int _arg1 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    setConsentForApp(_arg020, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_clearKnownAppsWithConsent /* 34 */:
                    clearKnownAppsWithConsent();
                    reply.writeNoException();
                    return true;
                case TRANSACTION_clearAllAppConsentData /* 35 */:
                    clearAllAppConsentData();
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isConsentRevokedForApp /* 36 */:
                    String _arg021 = data.readString();
                    int _arg12 = data.readInt();
                    boolean _result17 = isConsentRevokedForApp(_arg021, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case TRANSACTION_setConsentForAppIfNew /* 37 */:
                    String _arg022 = data.readString();
                    int _arg13 = data.readInt();
                    boolean _arg22 = data.readBoolean();
                    boolean _result18 = setConsentForAppIfNew(_arg022, _arg13, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case TRANSACTION_clearConsentForUninstalledApp /* 38 */:
                    String _arg023 = data.readString();
                    int _arg14 = data.readInt();
                    clearConsentForUninstalledApp(_arg023, _arg14);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isAdIdEnabled /* 39 */:
                    boolean _result19 = isAdIdEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case TRANSACTION_setAdIdEnabled /* 40 */:
                    boolean _arg024 = data.readBoolean();
                    setAdIdEnabled(_arg024);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isU18Account /* 41 */:
                    boolean _result20 = isU18Account();
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case TRANSACTION_setU18Account /* 42 */:
                    boolean _arg025 = data.readBoolean();
                    setU18Account(_arg025);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isEntryPointEnabled /* 43 */:
                    boolean _result21 = isEntryPointEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case TRANSACTION_setEntryPointEnabled /* 44 */:
                    boolean _arg026 = data.readBoolean();
                    setEntryPointEnabled(_arg026);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isAdultAccount /* 45 */:
                    boolean _result22 = isAdultAccount();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case TRANSACTION_setAdultAccount /* 46 */:
                    boolean _arg027 = data.readBoolean();
                    setAdultAccount(_arg027);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_wasU18NotificationDisplayed /* 47 */:
                    boolean _result23 = wasU18NotificationDisplayed();
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case TRANSACTION_setU18NotificationDisplayed /* 48 */:
                    boolean _arg028 = data.readBoolean();
                    setU18NotificationDisplayed(_arg028);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getUx /* 49 */:
                    String _result24 = getUx();
                    reply.writeNoException();
                    reply.writeString(_result24);
                    return true;
                case TRANSACTION_setUx /* 50 */:
                    String _arg029 = data.readString();
                    setUx(_arg029);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getEnrollmentChannel /* 51 */:
                    String _result25 = getEnrollmentChannel();
                    reply.writeNoException();
                    reply.writeString(_result25);
                    return true;
                case TRANSACTION_setEnrollmentChannel /* 52 */:
                    String _arg030 = data.readString();
                    setEnrollmentChannel(_arg030);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isMeasurementDataReset /* 53 */:
                    boolean _result26 = isMeasurementDataReset();
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case TRANSACTION_setMeasurementDataReset /* 54 */:
                    boolean _arg031 = data.readBoolean();
                    setMeasurementDataReset(_arg031);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isPaDataReset /* 55 */:
                    boolean _result27 = isPaDataReset();
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case TRANSACTION_setPaDataReset /* 56 */:
                    boolean _arg032 = data.readBoolean();
                    setPaDataReset(_arg032);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdServicesManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdServicesManager.DESCRIPTOR;
            }

            @Override // android.app.adservices.IAdServicesManager
            public ConsentParcel getConsent(int consentApiType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeInt(consentApiType);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ConsentParcel _result = (ConsentParcel) _reply.readTypedObject(ConsentParcel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setConsent(ConsentParcel consentParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeTypedObject(consentParcel, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordAdServicesDeletionOccurred(int deletionType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeInt(deletionType);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean needsToHandleRollbackReconciliation(int deletionType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeInt(deletionType);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(wasNotificationDisplayed);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean wasNotificationDisplayed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordGaUxNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(wasNotificationDisplayed);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean wasGaUxNotificationDisplayed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordPasNotificationDisplayed(boolean wasNotificationDisplayed) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(wasNotificationDisplayed);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean wasPasNotificationDisplayed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordPasNotificationOpened(boolean wasNotificationOpened) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(wasNotificationOpened);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean wasPasNotificationOpened() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordUserManualInteractionWithConsent(int interactionId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeInt(interactionId);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public int getUserManualInteractionWithConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordBlockedTopic(List<TopicParcel> blockedTopicParcels) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _Parcel.writeTypedList(_data, blockedTopicParcels, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void removeBlockedTopic(TopicParcel blockedTopicParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeTypedObject(blockedTopicParcel, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public List<TopicParcel> retrieveAllBlockedTopics() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    List<TopicParcel> _result = _reply.createTypedArrayList(TopicParcel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void clearAllBlockedTopics() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordDefaultConsent(boolean defaultConsent) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(defaultConsent);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordTopicsDefaultConsent(boolean defaultConsent) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(defaultConsent);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordFledgeDefaultConsent(boolean defaultConsent) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(defaultConsent);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordMeasurementDefaultConsent(boolean defaultConsent) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(defaultConsent);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void recordDefaultAdIdState(boolean defaultAdIdState) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(defaultAdIdState);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean getDefaultConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean getTopicsDefaultConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean getFledgeDefaultConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean getMeasurementDefaultConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean getDefaultAdIdState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public String getCurrentPrivacySandboxFeature() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setCurrentPrivacySandboxFeature(String featureType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(featureType);
                    this.mRemote.transact(Stub.TRANSACTION_setCurrentPrivacySandboxFeature, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public List<String> getKnownAppsWithConsent(List<String> installedPackages) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeStringList(installedPackages);
                    this.mRemote.transact(Stub.TRANSACTION_getKnownAppsWithConsent, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public List<String> getAppsWithRevokedConsent(List<String> installedPackages) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeStringList(installedPackages);
                    this.mRemote.transact(Stub.TRANSACTION_getAppsWithRevokedConsent, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setConsentForApp(String packageName, int packageUid, boolean isConsentRevoked) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(packageUid);
                    _data.writeBoolean(isConsentRevoked);
                    this.mRemote.transact(Stub.TRANSACTION_setConsentForApp, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void clearKnownAppsWithConsent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_clearKnownAppsWithConsent, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void clearAllAppConsentData() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_clearAllAppConsentData, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isConsentRevokedForApp(String packageName, int packageUid) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(packageUid);
                    this.mRemote.transact(Stub.TRANSACTION_isConsentRevokedForApp, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean setConsentForAppIfNew(String packageName, int packageUid, boolean isConsentRevoked) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(packageUid);
                    _data.writeBoolean(isConsentRevoked);
                    this.mRemote.transact(Stub.TRANSACTION_setConsentForAppIfNew, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void clearConsentForUninstalledApp(String packageName, int packageUid) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(packageUid);
                    this.mRemote.transact(Stub.TRANSACTION_clearConsentForUninstalledApp, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isAdIdEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isAdIdEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setAdIdEnabled(boolean isAdIdEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isAdIdEnabled);
                    this.mRemote.transact(Stub.TRANSACTION_setAdIdEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isU18Account() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isU18Account, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setU18Account(boolean isU18Account) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isU18Account);
                    this.mRemote.transact(Stub.TRANSACTION_setU18Account, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isEntryPointEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isEntryPointEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setEntryPointEnabled(boolean isEntryPointEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isEntryPointEnabled);
                    this.mRemote.transact(Stub.TRANSACTION_setEntryPointEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isAdultAccount() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isAdultAccount, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setAdultAccount(boolean isAdultAccount) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isAdultAccount);
                    this.mRemote.transact(Stub.TRANSACTION_setAdultAccount, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean wasU18NotificationDisplayed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_wasU18NotificationDisplayed, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setU18NotificationDisplayed(boolean wasU18NotificationDisplayed) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(wasU18NotificationDisplayed);
                    this.mRemote.transact(Stub.TRANSACTION_setU18NotificationDisplayed, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public String getUx() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getUx, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setUx(String ux) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(ux);
                    this.mRemote.transact(Stub.TRANSACTION_setUx, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public String getEnrollmentChannel() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getEnrollmentChannel, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setEnrollmentChannel(String enrollmentChannel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeString(enrollmentChannel);
                    this.mRemote.transact(Stub.TRANSACTION_setEnrollmentChannel, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isMeasurementDataReset() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isMeasurementDataReset, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setMeasurementDataReset(boolean isMeasurementDataReset) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isMeasurementDataReset);
                    this.mRemote.transact(Stub.TRANSACTION_setMeasurementDataReset, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public boolean isPaDataReset() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isPaDataReset, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.adservices.IAdServicesManager
            public void setPaDataReset(boolean isPaDataReset) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesManager.DESCRIPTOR);
                    _data.writeBoolean(isPaDataReset);
                    this.mRemote.transact(Stub.TRANSACTION_setPaDataReset, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return TRANSACTION_isPaDataReset;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int N = value.size();
            parcel.writeInt(N);
            for (int i = 0; i < N; i++) {
                parcel.writeTypedObject(value.get(i), parcelableFlags);
            }
        }
    }
}
