package android.app;

import android.Manifest;
import android.app.AutomaticZenRule;
import android.app.ICallNotificationEventCallback;
import android.app.ITransientNotification;
import android.app.ITransientNotificationCallback;
import android.app.NotificationManager;
import android.content.AttributionSource;
import android.content.ComponentName;
import android.content.pm.ParceledListSlice;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.Adjustment;
import android.service.notification.Condition;
import android.service.notification.IConditionProvider;
import android.service.notification.INotificationListener;
import android.service.notification.NotificationListenerFilter;
import android.service.notification.StatusBarNotification;
import android.service.notification.ZenDeviceEffects;
import android.service.notification.ZenModeConfig;
import android.service.notification.ZenPolicy;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface INotificationManager extends IInterface {
    String addAutomaticZenRule(AutomaticZenRule automaticZenRule, String str, boolean z) throws RemoteException;

    void applyAdjustmentFromAssistant(INotificationListener iNotificationListener, Adjustment adjustment) throws RemoteException;

    void applyAdjustmentsFromAssistant(INotificationListener iNotificationListener, List<Adjustment> list) throws RemoteException;

    void applyEnqueuedAdjustmentFromAssistant(INotificationListener iNotificationListener, Adjustment adjustment) throws RemoteException;

    void applyRestore(byte[] bArr, int i) throws RemoteException;

    boolean areBubblesAllowed(String str) throws RemoteException;

    boolean areBubblesEnabled(UserHandle userHandle) throws RemoteException;

    boolean areChannelsBypassingDnd() throws RemoteException;

    boolean areNotificationsEnabled(String str) throws RemoteException;

    boolean areNotificationsEnabledForPackage(String str, int i) throws RemoteException;

    boolean canNotifyAsPackage(String str, String str2, int i) throws RemoteException;

    boolean canShowBadge(String str, int i) throws RemoteException;

    boolean canUseFullScreenIntent(AttributionSource attributionSource) throws RemoteException;

    void cancelAllNotifications(String str, int i) throws RemoteException;

    void cancelNotificationFromListener(INotificationListener iNotificationListener, String str, String str2, int i) throws RemoteException;

    void cancelNotificationWithTag(String str, String str2, String str3, int i, int i2) throws RemoteException;

    void cancelNotificationsFromListener(INotificationListener iNotificationListener, String[] strArr) throws RemoteException;

    void cancelToast(String str, IBinder iBinder) throws RemoteException;

    void cleanUpCallersAfter(long j) throws RemoteException;

    void clearData(String str, int i, boolean z) throws RemoteException;

    void clearRequestedListenerHints(INotificationListener iNotificationListener) throws RemoteException;

    void createConversationNotificationChannelForPackage(String str, int i, NotificationChannel notificationChannel, String str2) throws RemoteException;

    void createNotificationChannelGroups(String str, ParceledListSlice parceledListSlice) throws RemoteException;

    void createNotificationChannels(String str, ParceledListSlice parceledListSlice) throws RemoteException;

    void createNotificationChannelsForPackage(String str, int i, ParceledListSlice parceledListSlice) throws RemoteException;

    void deleteNotificationChannel(String str, String str2) throws RemoteException;

    void deleteNotificationChannelGroup(String str, String str2) throws RemoteException;

    void deleteNotificationHistoryItem(String str, int i, long j) throws RemoteException;

    void enqueueNotificationWithTag(String str, String str2, String str3, int i, Notification notification, int i2) throws RemoteException;

    boolean enqueueTextToast(String str, IBinder iBinder, CharSequence charSequence, int i, boolean z, int i2, ITransientNotificationCallback iTransientNotificationCallback) throws RemoteException;

    boolean enqueueToast(String str, IBinder iBinder, ITransientNotification iTransientNotification, int i, boolean z, int i2) throws RemoteException;

    void finishToken(String str, IBinder iBinder) throws RemoteException;

    StatusBarNotification[] getActiveNotifications(String str) throws RemoteException;

    ParceledListSlice getActiveNotificationsFromListener(INotificationListener iNotificationListener, String[] strArr, int i) throws RemoteException;

    StatusBarNotification[] getActiveNotificationsWithAttribution(String str, String str2) throws RemoteException;

    List<String> getAllowedAssistantAdjustments(String str) throws RemoteException;

    ComponentName getAllowedNotificationAssistant() throws RemoteException;

    ComponentName getAllowedNotificationAssistantForUser(int i) throws RemoteException;

    ParceledListSlice getAppActiveNotifications(String str, int i) throws RemoteException;

    AutomaticZenRule getAutomaticZenRule(String str) throws RemoteException;

    int getAutomaticZenRuleState(String str) throws RemoteException;

    ParceledListSlice<AutomaticZenRule.AzrWithId> getAutomaticZenRules() throws RemoteException;

    byte[] getBackupPayload(int i) throws RemoteException;

    int getBlockedChannelCount(String str, int i) throws RemoteException;

    int getBubblePreferenceForPackage(String str, int i) throws RemoteException;

    NotificationManager.Policy getConsolidatedNotificationPolicy() throws RemoteException;

    NotificationChannel getConversationNotificationChannel(String str, int i, String str2, String str3, boolean z, String str4) throws RemoteException;

    ParceledListSlice getConversations(boolean z) throws RemoteException;

    ParceledListSlice getConversationsForPackage(String str, int i) throws RemoteException;

    ComponentName getDefaultNotificationAssistant() throws RemoteException;

    ZenPolicy getDefaultZenPolicy() throws RemoteException;

    int getDeletedChannelCount(String str, int i) throws RemoteException;

    ComponentName getEffectsSuppressor() throws RemoteException;

    List<String> getEnabledNotificationListenerPackages() throws RemoteException;

    List<ComponentName> getEnabledNotificationListeners(int i) throws RemoteException;

    int getHintsFromListener(INotificationListener iNotificationListener) throws RemoteException;

    int getHintsFromListenerNoToken() throws RemoteException;

    StatusBarNotification[] getHistoricalNotifications(String str, int i, boolean z) throws RemoteException;

    StatusBarNotification[] getHistoricalNotificationsWithAttribution(String str, String str2, int i, boolean z) throws RemoteException;

    int getInterruptionFilterFromListener(INotificationListener iNotificationListener) throws RemoteException;

    NotificationListenerFilter getListenerFilter(ComponentName componentName, int i) throws RemoteException;

    NotificationChannel getNotificationChannel(String str, int i, String str2, String str3) throws RemoteException;

    NotificationChannel getNotificationChannelForPackage(String str, int i, String str2, String str3, boolean z) throws RemoteException;

    NotificationChannelGroup getNotificationChannelGroup(String str, String str2) throws RemoteException;

    NotificationChannelGroup getNotificationChannelGroupForPackage(String str, String str2, int i) throws RemoteException;

    ParceledListSlice getNotificationChannelGroups(String str) throws RemoteException;

    ParceledListSlice getNotificationChannelGroupsForPackage(String str, int i, boolean z) throws RemoteException;

    ParceledListSlice getNotificationChannelGroupsFromPrivilegedListener(INotificationListener iNotificationListener, String str, UserHandle userHandle) throws RemoteException;

    ParceledListSlice getNotificationChannels(String str, String str2, int i) throws RemoteException;

    ParceledListSlice getNotificationChannelsBypassingDnd(String str, int i) throws RemoteException;

    ParceledListSlice getNotificationChannelsForPackage(String str, int i, boolean z) throws RemoteException;

    ParceledListSlice getNotificationChannelsFromPrivilegedListener(INotificationListener iNotificationListener, String str, UserHandle userHandle) throws RemoteException;

    String getNotificationDelegate(String str) throws RemoteException;

    NotificationHistory getNotificationHistory(String str, String str2) throws RemoteException;

    NotificationManager.Policy getNotificationPolicy(String str) throws RemoteException;

    int getNumNotificationChannelsForPackage(String str, int i, boolean z) throws RemoteException;

    int getPackageImportance(String str) throws RemoteException;

    List<String> getPackagesBypassingDnd(int i, boolean z) throws RemoteException;

    NotificationChannelGroup getPopulatedNotificationChannelGroupForPackage(String str, int i, String str2, boolean z) throws RemoteException;

    boolean getPrivateNotificationsAllowed() throws RemoteException;

    ParceledListSlice getRecentBlockedNotificationChannelGroupsForPackage(String str, int i) throws RemoteException;

    int getRuleInstanceCount(ComponentName componentName) throws RemoteException;

    ParceledListSlice getSnoozedNotificationsFromListener(INotificationListener iNotificationListener, int i) throws RemoteException;

    int getZenMode() throws RemoteException;

    ZenModeConfig getZenModeConfig() throws RemoteException;

    ParceledListSlice<ZenModeConfig.ZenRule> getZenRules() throws RemoteException;

    boolean hasEnabledNotificationListener(String str, int i) throws RemoteException;

    boolean hasSentValidBubble(String str, int i) throws RemoteException;

    boolean hasSentValidMsg(String str, int i) throws RemoteException;

    boolean hasUserDemotedInvalidMsgApp(String str, int i) throws RemoteException;

    boolean isImportanceLocked(String str, int i) throws RemoteException;

    boolean isInCall(String str, int i) throws RemoteException;

    boolean isInInvalidMsgState(String str, int i) throws RemoteException;

    boolean isNotificationAssistantAccessGranted(ComponentName componentName) throws RemoteException;

    boolean isNotificationListenerAccessGranted(ComponentName componentName) throws RemoteException;

    boolean isNotificationListenerAccessGrantedForUser(ComponentName componentName, int i) throws RemoteException;

    boolean isNotificationPolicyAccessGranted(String str) throws RemoteException;

    boolean isNotificationPolicyAccessGrantedForPackage(String str) throws RemoteException;

    boolean isPackagePaused(String str) throws RemoteException;

    boolean isPermissionFixed(String str, int i) throws RemoteException;

    boolean isSystemConditionProviderEnabled(String str) throws RemoteException;

    boolean matchesCallFilter(Bundle bundle) throws RemoteException;

    void migrateNotificationFilter(INotificationListener iNotificationListener, int i, List<String> list) throws RemoteException;

    void notifyConditions(String str, IConditionProvider iConditionProvider, Condition[] conditionArr) throws RemoteException;

    boolean onlyHasDefaultChannel(String str, int i) throws RemoteException;

    long pullStats(long j, int i, boolean z, List<ParcelFileDescriptor> list) throws RemoteException;

    void registerCallNotificationEventListener(String str, UserHandle userHandle, ICallNotificationEventCallback iCallNotificationEventCallback) throws RemoteException;

    void registerListener(INotificationListener iNotificationListener, ComponentName componentName, int i) throws RemoteException;

    boolean removeAutomaticZenRule(String str, boolean z) throws RemoteException;

    boolean removeAutomaticZenRules(String str, boolean z) throws RemoteException;

    void requestBindListener(ComponentName componentName) throws RemoteException;

    void requestBindProvider(ComponentName componentName) throws RemoteException;

    void requestHintsFromListener(INotificationListener iNotificationListener, int i) throws RemoteException;

    void requestInterruptionFilterFromListener(INotificationListener iNotificationListener, int i) throws RemoteException;

    void requestUnbindListener(INotificationListener iNotificationListener) throws RemoteException;

    void requestUnbindListenerComponent(ComponentName componentName) throws RemoteException;

    void requestUnbindProvider(IConditionProvider iConditionProvider) throws RemoteException;

    void setAutomaticZenRuleState(String str, Condition condition) throws RemoteException;

    void setBubblesAllowed(String str, int i, int i2) throws RemoteException;

    void setHideSilentStatusIcons(boolean z) throws RemoteException;

    void setInterruptionFilter(String str, int i, boolean z) throws RemoteException;

    void setInvalidMsgAppDemoted(String str, int i, boolean z) throws RemoteException;

    void setListenerFilter(ComponentName componentName, int i, NotificationListenerFilter notificationListenerFilter) throws RemoteException;

    void setManualZenRuleDeviceEffects(ZenDeviceEffects zenDeviceEffects) throws RemoteException;

    void setNASMigrationDoneAndResetDefault(int i, boolean z) throws RemoteException;

    void setNotificationAssistantAccessGranted(ComponentName componentName, boolean z) throws RemoteException;

    void setNotificationAssistantAccessGrantedForUser(ComponentName componentName, int i, boolean z) throws RemoteException;

    void setNotificationDelegate(String str, String str2) throws RemoteException;

    void setNotificationListenerAccessGranted(ComponentName componentName, boolean z, boolean z2) throws RemoteException;

    void setNotificationListenerAccessGrantedForUser(ComponentName componentName, int i, boolean z, boolean z2) throws RemoteException;

    void setNotificationPolicy(String str, NotificationManager.Policy policy, boolean z) throws RemoteException;

    void setNotificationPolicyAccessGranted(String str, boolean z) throws RemoteException;

    void setNotificationPolicyAccessGrantedForUser(String str, int i, boolean z) throws RemoteException;

    void setNotificationsEnabledForPackage(String str, int i, boolean z) throws RemoteException;

    void setNotificationsEnabledWithImportanceLockForPackage(String str, int i, boolean z) throws RemoteException;

    void setNotificationsShownFromListener(INotificationListener iNotificationListener, String[] strArr) throws RemoteException;

    void setOnNotificationPostedTrimFromListener(INotificationListener iNotificationListener, int i) throws RemoteException;

    void setPrivateNotificationsAllowed(boolean z) throws RemoteException;

    void setShowBadge(String str, int i, boolean z) throws RemoteException;

    void setToastRateLimitingEnabled(boolean z) throws RemoteException;

    void setZenMode(int i, Uri uri, String str, boolean z) throws RemoteException;

    boolean shouldHideSilentStatusIcons(String str) throws RemoteException;

    void silenceNotificationSound() throws RemoteException;

    void snoozeNotificationUntilContextFromListener(INotificationListener iNotificationListener, String str, String str2) throws RemoteException;

    void snoozeNotificationUntilFromListener(INotificationListener iNotificationListener, String str, long j) throws RemoteException;

    void unlockAllNotificationChannels() throws RemoteException;

    void unlockNotificationChannel(String str, int i, String str2) throws RemoteException;

    void unregisterCallNotificationEventListener(String str, UserHandle userHandle, ICallNotificationEventCallback iCallNotificationEventCallback) throws RemoteException;

    void unregisterListener(INotificationListener iNotificationListener, int i) throws RemoteException;

    void unsnoozeNotificationFromAssistant(INotificationListener iNotificationListener, String str) throws RemoteException;

    void unsnoozeNotificationFromSystemListener(INotificationListener iNotificationListener, String str) throws RemoteException;

    boolean updateAutomaticZenRule(String str, AutomaticZenRule automaticZenRule, boolean z) throws RemoteException;

    void updateNotificationChannelForPackage(String str, int i, NotificationChannel notificationChannel) throws RemoteException;

    void updateNotificationChannelFromPrivilegedListener(INotificationListener iNotificationListener, String str, UserHandle userHandle, NotificationChannel notificationChannel) throws RemoteException;

    void updateNotificationChannelGroupForPackage(String str, int i, NotificationChannelGroup notificationChannelGroup) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements INotificationManager {
        @Override // android.app.INotificationManager
        public void cancelAllNotifications(String pkg, int userId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void clearData(String pkg, int uid, boolean fromApp) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean enqueueTextToast(String pkg, IBinder token, CharSequence text, int duration, boolean isUiContext, int displayId, ITransientNotificationCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean enqueueToast(String pkg, IBinder token, ITransientNotification callback, int duration, boolean isUiContext, int displayId) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void cancelToast(String pkg, IBinder token) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void finishToken(String pkg, IBinder token) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void enqueueNotificationWithTag(String pkg, String opPkg, String tag, int id, Notification notification, int userId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void cancelNotificationWithTag(String pkg, String opPkg, String tag, int id, int userId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean isInCall(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setShowBadge(String pkg, int uid, boolean showBadge) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean canShowBadge(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean hasSentValidMsg(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean isInInvalidMsgState(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean hasUserDemotedInvalidMsgApp(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setInvalidMsgAppDemoted(String pkg, int uid, boolean isDemoted) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean hasSentValidBubble(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setNotificationsEnabledForPackage(String pkg, int uid, boolean enabled) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationsEnabledWithImportanceLockForPackage(String pkg, int uid, boolean enabled) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean areNotificationsEnabledForPackage(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean areNotificationsEnabled(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public int getPackageImportance(String pkg) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public boolean isImportanceLocked(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public List<String> getAllowedAssistantAdjustments(String pkg) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean shouldHideSilentStatusIcons(String callingPkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setHideSilentStatusIcons(boolean hide) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setBubblesAllowed(String pkg, int uid, int bubblePreference) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean areBubblesAllowed(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean areBubblesEnabled(UserHandle user) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public int getBubblePreferenceForPackage(String pkg, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public void createNotificationChannelGroups(String pkg, ParceledListSlice channelGroupList) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void createNotificationChannels(String pkg, ParceledListSlice channelsList) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void createNotificationChannelsForPackage(String pkg, int uid, ParceledListSlice channelsList) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getConversations(boolean onlyImportant) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getConversationsForPackage(String pkg, int uid) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelGroupsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public NotificationChannelGroup getNotificationChannelGroupForPackage(String groupId, String pkg, int uid) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public NotificationChannelGroup getPopulatedNotificationChannelGroupForPackage(String pkg, int uid, String groupId, boolean includeDeleted) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getRecentBlockedNotificationChannelGroupsForPackage(String pkg, int uid) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void updateNotificationChannelGroupForPackage(String pkg, int uid, NotificationChannelGroup group) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void updateNotificationChannelForPackage(String pkg, int uid, NotificationChannel channel) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unlockNotificationChannel(String pkg, int uid, String channelId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unlockAllNotificationChannels() throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public NotificationChannel getNotificationChannel(String callingPkg, int userId, String pkg, String channelId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public NotificationChannel getConversationNotificationChannel(String callingPkg, int userId, String pkg, String channelId, boolean returnParentIfNoConversationChannel, String conversationId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void createConversationNotificationChannelForPackage(String pkg, int uid, NotificationChannel parentChannel, String conversationId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public NotificationChannel getNotificationChannelForPackage(String pkg, int uid, String channelId, String conversationId, boolean includeDeleted) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void deleteNotificationChannel(String pkg, String channelId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannels(String callingPkg, String targetPkg, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public int getNumNotificationChannelsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public int getDeletedChannelCount(String pkg, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public int getBlockedChannelCount(String pkg, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public void deleteNotificationChannelGroup(String pkg, String channelGroupId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public NotificationChannelGroup getNotificationChannelGroup(String pkg, String channelGroupId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelGroups(String pkg) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean onlyHasDefaultChannel(String pkg, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean areChannelsBypassingDnd() throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelsBypassingDnd(String pkg, int uid) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public List<String> getPackagesBypassingDnd(int userId, boolean includeConversationChannels) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean isPackagePaused(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void deleteNotificationHistoryItem(String pkg, int uid, long postedTime) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean isPermissionFixed(String pkg, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void silenceNotificationSound() throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public StatusBarNotification[] getActiveNotifications(String callingPkg) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public StatusBarNotification[] getActiveNotificationsWithAttribution(String callingPkg, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public StatusBarNotification[] getHistoricalNotifications(String callingPkg, int count, boolean includeSnoozed) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public StatusBarNotification[] getHistoricalNotificationsWithAttribution(String callingPkg, String callingAttributionTag, int count, boolean includeSnoozed) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public NotificationHistory getNotificationHistory(String callingPkg, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void registerListener(INotificationListener listener, ComponentName component, int userid) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unregisterListener(INotificationListener listener, int userid) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void cancelNotificationFromListener(INotificationListener token, String pkg, String tag, int id) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void cancelNotificationsFromListener(INotificationListener token, String[] keys) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void snoozeNotificationUntilContextFromListener(INotificationListener token, String key, String snoozeCriterionId) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void snoozeNotificationUntilFromListener(INotificationListener token, String key, long until) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestBindListener(ComponentName component) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestUnbindListener(INotificationListener token) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestUnbindListenerComponent(ComponentName component) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestBindProvider(ComponentName component) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestUnbindProvider(IConditionProvider token) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationsShownFromListener(INotificationListener token, String[] keys) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getActiveNotificationsFromListener(INotificationListener token, String[] keys, int trim) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getSnoozedNotificationsFromListener(INotificationListener token, int trim) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void clearRequestedListenerHints(INotificationListener token) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void requestHintsFromListener(INotificationListener token, int hints) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public int getHintsFromListener(INotificationListener token) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public int getHintsFromListenerNoToken() throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public void requestInterruptionFilterFromListener(INotificationListener token, int interruptionFilter) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public int getInterruptionFilterFromListener(INotificationListener token) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public void setOnNotificationPostedTrimFromListener(INotificationListener token, int trim) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setInterruptionFilter(String pkg, int interruptionFilter, boolean fromUser) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void updateNotificationChannelFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user, NotificationChannel channel) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelsFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getNotificationChannelGroupsFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void applyEnqueuedAdjustmentFromAssistant(INotificationListener token, Adjustment adjustment) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void applyAdjustmentFromAssistant(INotificationListener token, Adjustment adjustment) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void applyAdjustmentsFromAssistant(INotificationListener token, List<Adjustment> adjustments) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unsnoozeNotificationFromAssistant(INotificationListener token, String key) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unsnoozeNotificationFromSystemListener(INotificationListener token, String key) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ComponentName getEffectsSuppressor() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean matchesCallFilter(Bundle extras) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void cleanUpCallersAfter(long timeThreshold) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean isSystemConditionProviderEnabled(String path) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean isNotificationListenerAccessGranted(ComponentName listener) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean isNotificationListenerAccessGrantedForUser(ComponentName listener, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean isNotificationAssistantAccessGranted(ComponentName assistant) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setNotificationListenerAccessGranted(ComponentName listener, boolean enabled, boolean userSet) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationAssistantAccessGranted(ComponentName assistant, boolean enabled) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationListenerAccessGrantedForUser(ComponentName listener, int userId, boolean enabled, boolean userSet) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationAssistantAccessGrantedForUser(ComponentName assistant, int userId, boolean enabled) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public List<String> getEnabledNotificationListenerPackages() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public List<ComponentName> getEnabledNotificationListeners(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ComponentName getAllowedNotificationAssistantForUser(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ComponentName getAllowedNotificationAssistant() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ComponentName getDefaultNotificationAssistant() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void setNASMigrationDoneAndResetDefault(int userId, boolean loadFromConfig) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean hasEnabledNotificationListener(String packageName, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public int getZenMode() throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public ZenModeConfig getZenModeConfig() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public NotificationManager.Policy getConsolidatedNotificationPolicy() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void setZenMode(int mode, Uri conditionId, String reason, boolean fromUser) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void notifyConditions(String pkg, IConditionProvider provider, Condition[] conditions) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean isNotificationPolicyAccessGranted(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public NotificationManager.Policy getNotificationPolicy(String pkg) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void setNotificationPolicy(String pkg, NotificationManager.Policy policy, boolean fromUser) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean isNotificationPolicyAccessGrantedForPackage(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setNotificationPolicyAccessGranted(String pkg, boolean granted) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setNotificationPolicyAccessGrantedForUser(String pkg, int userId, boolean granted) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ZenPolicy getDefaultZenPolicy() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public AutomaticZenRule getAutomaticZenRule(String id) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice<AutomaticZenRule.AzrWithId> getAutomaticZenRules() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice<ZenModeConfig.ZenRule> getZenRules() throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public String addAutomaticZenRule(AutomaticZenRule automaticZenRule, String pkg, boolean fromUser) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean updateAutomaticZenRule(String id, AutomaticZenRule automaticZenRule, boolean fromUser) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean removeAutomaticZenRule(String id, boolean fromUser) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean removeAutomaticZenRules(String packageName, boolean fromUser) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public int getRuleInstanceCount(ComponentName owner) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public int getAutomaticZenRuleState(String id) throws RemoteException {
            return 0;
        }

        @Override // android.app.INotificationManager
        public void setAutomaticZenRuleState(String id, Condition condition) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setManualZenRuleDeviceEffects(ZenDeviceEffects effects) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public byte[] getBackupPayload(int user) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void applyRestore(byte[] payload, int user) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public ParceledListSlice getAppActiveNotifications(String callingPkg, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void setNotificationDelegate(String callingPkg, String delegate) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public String getNotificationDelegate(String callingPkg) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public boolean canNotifyAsPackage(String callingPkg, String targetPkg, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public boolean canUseFullScreenIntent(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public void setPrivateNotificationsAllowed(boolean allow) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public boolean getPrivateNotificationsAllowed() throws RemoteException {
            return false;
        }

        @Override // android.app.INotificationManager
        public long pullStats(long startNs, int report, boolean doAgg, List<ParcelFileDescriptor> stats) throws RemoteException {
            return 0L;
        }

        @Override // android.app.INotificationManager
        public NotificationListenerFilter getListenerFilter(ComponentName cn, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.INotificationManager
        public void setListenerFilter(ComponentName cn, int userId, NotificationListenerFilter nlf) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void migrateNotificationFilter(INotificationListener token, int defaultTypes, List<String> disallowedPkgs) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void setToastRateLimitingEnabled(boolean enable) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void registerCallNotificationEventListener(String packageName, UserHandle userHandle, ICallNotificationEventCallback listener) throws RemoteException {
        }

        @Override // android.app.INotificationManager
        public void unregisterCallNotificationEventListener(String packageName, UserHandle userHandle, ICallNotificationEventCallback listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements INotificationManager {
        public static final String DESCRIPTOR = "android.app.INotificationManager";
        static final String[] PERMISSIONS_registerCallNotificationEventListener = {Manifest.permission.INTERACT_ACROSS_USERS, Manifest.permission.ACCESS_NOTIFICATIONS};
        static final String[] PERMISSIONS_unregisterCallNotificationEventListener = {Manifest.permission.INTERACT_ACROSS_USERS, Manifest.permission.ACCESS_NOTIFICATIONS};
        static final int TRANSACTION_addAutomaticZenRule = 132;
        static final int TRANSACTION_applyAdjustmentFromAssistant = 95;
        static final int TRANSACTION_applyAdjustmentsFromAssistant = 96;
        static final int TRANSACTION_applyEnqueuedAdjustmentFromAssistant = 94;
        static final int TRANSACTION_applyRestore = 141;
        static final int TRANSACTION_areBubblesAllowed = 27;
        static final int TRANSACTION_areBubblesEnabled = 28;
        static final int TRANSACTION_areChannelsBypassingDnd = 57;
        static final int TRANSACTION_areNotificationsEnabled = 20;
        static final int TRANSACTION_areNotificationsEnabledForPackage = 19;
        static final int TRANSACTION_canNotifyAsPackage = 145;
        static final int TRANSACTION_canShowBadge = 11;
        static final int TRANSACTION_canUseFullScreenIntent = 146;
        static final int TRANSACTION_cancelAllNotifications = 1;
        static final int TRANSACTION_cancelNotificationFromListener = 71;
        static final int TRANSACTION_cancelNotificationWithTag = 8;
        static final int TRANSACTION_cancelNotificationsFromListener = 72;
        static final int TRANSACTION_cancelToast = 5;
        static final int TRANSACTION_cleanUpCallersAfter = 101;
        static final int TRANSACTION_clearData = 2;
        static final int TRANSACTION_clearRequestedListenerHints = 83;
        static final int TRANSACTION_createConversationNotificationChannelForPackage = 45;
        static final int TRANSACTION_createNotificationChannelGroups = 30;
        static final int TRANSACTION_createNotificationChannels = 31;
        static final int TRANSACTION_createNotificationChannelsForPackage = 32;
        static final int TRANSACTION_deleteNotificationChannel = 47;
        static final int TRANSACTION_deleteNotificationChannelGroup = 53;
        static final int TRANSACTION_deleteNotificationHistoryItem = 61;
        static final int TRANSACTION_enqueueNotificationWithTag = 7;
        static final int TRANSACTION_enqueueTextToast = 3;
        static final int TRANSACTION_enqueueToast = 4;
        static final int TRANSACTION_finishToken = 6;
        static final int TRANSACTION_getActiveNotifications = 64;
        static final int TRANSACTION_getActiveNotificationsFromListener = 81;
        static final int TRANSACTION_getActiveNotificationsWithAttribution = 65;
        static final int TRANSACTION_getAllowedAssistantAdjustments = 23;
        static final int TRANSACTION_getAllowedNotificationAssistant = 113;
        static final int TRANSACTION_getAllowedNotificationAssistantForUser = 112;
        static final int TRANSACTION_getAppActiveNotifications = 142;
        static final int TRANSACTION_getAutomaticZenRule = 129;
        static final int TRANSACTION_getAutomaticZenRuleState = 137;
        static final int TRANSACTION_getAutomaticZenRules = 130;
        static final int TRANSACTION_getBackupPayload = 140;
        static final int TRANSACTION_getBlockedChannelCount = 52;
        static final int TRANSACTION_getBubblePreferenceForPackage = 29;
        static final int TRANSACTION_getConsolidatedNotificationPolicy = 119;
        static final int TRANSACTION_getConversationNotificationChannel = 44;
        static final int TRANSACTION_getConversations = 33;
        static final int TRANSACTION_getConversationsForPackage = 34;
        static final int TRANSACTION_getDefaultNotificationAssistant = 114;
        static final int TRANSACTION_getDefaultZenPolicy = 128;
        static final int TRANSACTION_getDeletedChannelCount = 51;
        static final int TRANSACTION_getEffectsSuppressor = 99;
        static final int TRANSACTION_getEnabledNotificationListenerPackages = 110;
        static final int TRANSACTION_getEnabledNotificationListeners = 111;
        static final int TRANSACTION_getHintsFromListener = 85;
        static final int TRANSACTION_getHintsFromListenerNoToken = 86;
        static final int TRANSACTION_getHistoricalNotifications = 66;
        static final int TRANSACTION_getHistoricalNotificationsWithAttribution = 67;
        static final int TRANSACTION_getInterruptionFilterFromListener = 88;
        static final int TRANSACTION_getListenerFilter = 150;
        static final int TRANSACTION_getNotificationChannel = 43;
        static final int TRANSACTION_getNotificationChannelForPackage = 46;
        static final int TRANSACTION_getNotificationChannelGroup = 54;
        static final int TRANSACTION_getNotificationChannelGroupForPackage = 36;
        static final int TRANSACTION_getNotificationChannelGroups = 55;
        static final int TRANSACTION_getNotificationChannelGroupsForPackage = 35;
        static final int TRANSACTION_getNotificationChannelGroupsFromPrivilegedListener = 93;
        static final int TRANSACTION_getNotificationChannels = 48;
        static final int TRANSACTION_getNotificationChannelsBypassingDnd = 58;
        static final int TRANSACTION_getNotificationChannelsForPackage = 49;
        static final int TRANSACTION_getNotificationChannelsFromPrivilegedListener = 92;
        static final int TRANSACTION_getNotificationDelegate = 144;
        static final int TRANSACTION_getNotificationHistory = 68;
        static final int TRANSACTION_getNotificationPolicy = 123;
        static final int TRANSACTION_getNumNotificationChannelsForPackage = 50;
        static final int TRANSACTION_getPackageImportance = 21;
        static final int TRANSACTION_getPackagesBypassingDnd = 59;
        static final int TRANSACTION_getPopulatedNotificationChannelGroupForPackage = 37;
        static final int TRANSACTION_getPrivateNotificationsAllowed = 148;
        static final int TRANSACTION_getRecentBlockedNotificationChannelGroupsForPackage = 38;
        static final int TRANSACTION_getRuleInstanceCount = 136;
        static final int TRANSACTION_getSnoozedNotificationsFromListener = 82;
        static final int TRANSACTION_getZenMode = 117;
        static final int TRANSACTION_getZenModeConfig = 118;
        static final int TRANSACTION_getZenRules = 131;
        static final int TRANSACTION_hasEnabledNotificationListener = 116;
        static final int TRANSACTION_hasSentValidBubble = 16;
        static final int TRANSACTION_hasSentValidMsg = 12;
        static final int TRANSACTION_hasUserDemotedInvalidMsgApp = 14;
        static final int TRANSACTION_isImportanceLocked = 22;
        static final int TRANSACTION_isInCall = 9;
        static final int TRANSACTION_isInInvalidMsgState = 13;
        static final int TRANSACTION_isNotificationAssistantAccessGranted = 105;
        static final int TRANSACTION_isNotificationListenerAccessGranted = 103;
        static final int TRANSACTION_isNotificationListenerAccessGrantedForUser = 104;
        static final int TRANSACTION_isNotificationPolicyAccessGranted = 122;
        static final int TRANSACTION_isNotificationPolicyAccessGrantedForPackage = 125;
        static final int TRANSACTION_isPackagePaused = 60;
        static final int TRANSACTION_isPermissionFixed = 62;
        static final int TRANSACTION_isSystemConditionProviderEnabled = 102;
        static final int TRANSACTION_matchesCallFilter = 100;
        static final int TRANSACTION_migrateNotificationFilter = 152;
        static final int TRANSACTION_notifyConditions = 121;
        static final int TRANSACTION_onlyHasDefaultChannel = 56;
        static final int TRANSACTION_pullStats = 149;
        static final int TRANSACTION_registerCallNotificationEventListener = 154;
        static final int TRANSACTION_registerListener = 69;
        static final int TRANSACTION_removeAutomaticZenRule = 134;
        static final int TRANSACTION_removeAutomaticZenRules = 135;
        static final int TRANSACTION_requestBindListener = 75;
        static final int TRANSACTION_requestBindProvider = 78;
        static final int TRANSACTION_requestHintsFromListener = 84;
        static final int TRANSACTION_requestInterruptionFilterFromListener = 87;
        static final int TRANSACTION_requestUnbindListener = 76;
        static final int TRANSACTION_requestUnbindListenerComponent = 77;
        static final int TRANSACTION_requestUnbindProvider = 79;
        static final int TRANSACTION_setAutomaticZenRuleState = 138;
        static final int TRANSACTION_setBubblesAllowed = 26;
        static final int TRANSACTION_setHideSilentStatusIcons = 25;
        static final int TRANSACTION_setInterruptionFilter = 90;
        static final int TRANSACTION_setInvalidMsgAppDemoted = 15;
        static final int TRANSACTION_setListenerFilter = 151;
        static final int TRANSACTION_setManualZenRuleDeviceEffects = 139;
        static final int TRANSACTION_setNASMigrationDoneAndResetDefault = 115;
        static final int TRANSACTION_setNotificationAssistantAccessGranted = 107;
        static final int TRANSACTION_setNotificationAssistantAccessGrantedForUser = 109;
        static final int TRANSACTION_setNotificationDelegate = 143;
        static final int TRANSACTION_setNotificationListenerAccessGranted = 106;
        static final int TRANSACTION_setNotificationListenerAccessGrantedForUser = 108;
        static final int TRANSACTION_setNotificationPolicy = 124;
        static final int TRANSACTION_setNotificationPolicyAccessGranted = 126;
        static final int TRANSACTION_setNotificationPolicyAccessGrantedForUser = 127;
        static final int TRANSACTION_setNotificationsEnabledForPackage = 17;
        static final int TRANSACTION_setNotificationsEnabledWithImportanceLockForPackage = 18;
        static final int TRANSACTION_setNotificationsShownFromListener = 80;
        static final int TRANSACTION_setOnNotificationPostedTrimFromListener = 89;
        static final int TRANSACTION_setPrivateNotificationsAllowed = 147;
        static final int TRANSACTION_setShowBadge = 10;
        static final int TRANSACTION_setToastRateLimitingEnabled = 153;
        static final int TRANSACTION_setZenMode = 120;
        static final int TRANSACTION_shouldHideSilentStatusIcons = 24;
        static final int TRANSACTION_silenceNotificationSound = 63;
        static final int TRANSACTION_snoozeNotificationUntilContextFromListener = 73;
        static final int TRANSACTION_snoozeNotificationUntilFromListener = 74;
        static final int TRANSACTION_unlockAllNotificationChannels = 42;
        static final int TRANSACTION_unlockNotificationChannel = 41;
        static final int TRANSACTION_unregisterCallNotificationEventListener = 155;
        static final int TRANSACTION_unregisterListener = 70;
        static final int TRANSACTION_unsnoozeNotificationFromAssistant = 97;
        static final int TRANSACTION_unsnoozeNotificationFromSystemListener = 98;
        static final int TRANSACTION_updateAutomaticZenRule = 133;
        static final int TRANSACTION_updateNotificationChannelForPackage = 40;
        static final int TRANSACTION_updateNotificationChannelFromPrivilegedListener = 91;
        static final int TRANSACTION_updateNotificationChannelGroupForPackage = 39;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static INotificationManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof INotificationManager)) {
                return (INotificationManager) iin;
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
                    return "cancelAllNotifications";
                case 2:
                    return "clearData";
                case 3:
                    return "enqueueTextToast";
                case 4:
                    return "enqueueToast";
                case 5:
                    return "cancelToast";
                case 6:
                    return "finishToken";
                case 7:
                    return "enqueueNotificationWithTag";
                case 8:
                    return "cancelNotificationWithTag";
                case 9:
                    return "isInCall";
                case 10:
                    return "setShowBadge";
                case 11:
                    return "canShowBadge";
                case 12:
                    return "hasSentValidMsg";
                case 13:
                    return "isInInvalidMsgState";
                case 14:
                    return "hasUserDemotedInvalidMsgApp";
                case 15:
                    return "setInvalidMsgAppDemoted";
                case 16:
                    return "hasSentValidBubble";
                case 17:
                    return "setNotificationsEnabledForPackage";
                case 18:
                    return "setNotificationsEnabledWithImportanceLockForPackage";
                case 19:
                    return "areNotificationsEnabledForPackage";
                case 20:
                    return "areNotificationsEnabled";
                case 21:
                    return "getPackageImportance";
                case 22:
                    return "isImportanceLocked";
                case 23:
                    return "getAllowedAssistantAdjustments";
                case 24:
                    return "shouldHideSilentStatusIcons";
                case 25:
                    return "setHideSilentStatusIcons";
                case 26:
                    return "setBubblesAllowed";
                case 27:
                    return "areBubblesAllowed";
                case 28:
                    return "areBubblesEnabled";
                case 29:
                    return "getBubblePreferenceForPackage";
                case 30:
                    return "createNotificationChannelGroups";
                case 31:
                    return "createNotificationChannels";
                case 32:
                    return "createNotificationChannelsForPackage";
                case 33:
                    return "getConversations";
                case 34:
                    return "getConversationsForPackage";
                case 35:
                    return "getNotificationChannelGroupsForPackage";
                case 36:
                    return "getNotificationChannelGroupForPackage";
                case 37:
                    return "getPopulatedNotificationChannelGroupForPackage";
                case 38:
                    return "getRecentBlockedNotificationChannelGroupsForPackage";
                case 39:
                    return "updateNotificationChannelGroupForPackage";
                case 40:
                    return "updateNotificationChannelForPackage";
                case 41:
                    return "unlockNotificationChannel";
                case 42:
                    return "unlockAllNotificationChannels";
                case 43:
                    return "getNotificationChannel";
                case 44:
                    return "getConversationNotificationChannel";
                case 45:
                    return "createConversationNotificationChannelForPackage";
                case 46:
                    return "getNotificationChannelForPackage";
                case 47:
                    return "deleteNotificationChannel";
                case 48:
                    return "getNotificationChannels";
                case 49:
                    return "getNotificationChannelsForPackage";
                case 50:
                    return "getNumNotificationChannelsForPackage";
                case 51:
                    return "getDeletedChannelCount";
                case 52:
                    return "getBlockedChannelCount";
                case 53:
                    return "deleteNotificationChannelGroup";
                case 54:
                    return "getNotificationChannelGroup";
                case 55:
                    return "getNotificationChannelGroups";
                case 56:
                    return "onlyHasDefaultChannel";
                case 57:
                    return "areChannelsBypassingDnd";
                case 58:
                    return "getNotificationChannelsBypassingDnd";
                case 59:
                    return "getPackagesBypassingDnd";
                case 60:
                    return "isPackagePaused";
                case 61:
                    return "deleteNotificationHistoryItem";
                case 62:
                    return "isPermissionFixed";
                case 63:
                    return "silenceNotificationSound";
                case 64:
                    return "getActiveNotifications";
                case 65:
                    return "getActiveNotificationsWithAttribution";
                case 66:
                    return "getHistoricalNotifications";
                case 67:
                    return "getHistoricalNotificationsWithAttribution";
                case 68:
                    return "getNotificationHistory";
                case 69:
                    return "registerListener";
                case 70:
                    return "unregisterListener";
                case 71:
                    return "cancelNotificationFromListener";
                case 72:
                    return "cancelNotificationsFromListener";
                case 73:
                    return "snoozeNotificationUntilContextFromListener";
                case 74:
                    return "snoozeNotificationUntilFromListener";
                case 75:
                    return "requestBindListener";
                case 76:
                    return "requestUnbindListener";
                case 77:
                    return "requestUnbindListenerComponent";
                case 78:
                    return "requestBindProvider";
                case 79:
                    return "requestUnbindProvider";
                case 80:
                    return "setNotificationsShownFromListener";
                case 81:
                    return "getActiveNotificationsFromListener";
                case 82:
                    return "getSnoozedNotificationsFromListener";
                case 83:
                    return "clearRequestedListenerHints";
                case 84:
                    return "requestHintsFromListener";
                case 85:
                    return "getHintsFromListener";
                case 86:
                    return "getHintsFromListenerNoToken";
                case 87:
                    return "requestInterruptionFilterFromListener";
                case 88:
                    return "getInterruptionFilterFromListener";
                case 89:
                    return "setOnNotificationPostedTrimFromListener";
                case 90:
                    return "setInterruptionFilter";
                case 91:
                    return "updateNotificationChannelFromPrivilegedListener";
                case 92:
                    return "getNotificationChannelsFromPrivilegedListener";
                case 93:
                    return "getNotificationChannelGroupsFromPrivilegedListener";
                case 94:
                    return "applyEnqueuedAdjustmentFromAssistant";
                case 95:
                    return "applyAdjustmentFromAssistant";
                case 96:
                    return "applyAdjustmentsFromAssistant";
                case 97:
                    return "unsnoozeNotificationFromAssistant";
                case 98:
                    return "unsnoozeNotificationFromSystemListener";
                case 99:
                    return "getEffectsSuppressor";
                case 100:
                    return "matchesCallFilter";
                case 101:
                    return "cleanUpCallersAfter";
                case 102:
                    return "isSystemConditionProviderEnabled";
                case 103:
                    return "isNotificationListenerAccessGranted";
                case 104:
                    return "isNotificationListenerAccessGrantedForUser";
                case 105:
                    return "isNotificationAssistantAccessGranted";
                case 106:
                    return "setNotificationListenerAccessGranted";
                case 107:
                    return "setNotificationAssistantAccessGranted";
                case 108:
                    return "setNotificationListenerAccessGrantedForUser";
                case 109:
                    return "setNotificationAssistantAccessGrantedForUser";
                case 110:
                    return "getEnabledNotificationListenerPackages";
                case 111:
                    return "getEnabledNotificationListeners";
                case 112:
                    return "getAllowedNotificationAssistantForUser";
                case 113:
                    return "getAllowedNotificationAssistant";
                case 114:
                    return "getDefaultNotificationAssistant";
                case 115:
                    return "setNASMigrationDoneAndResetDefault";
                case 116:
                    return "hasEnabledNotificationListener";
                case 117:
                    return "getZenMode";
                case 118:
                    return "getZenModeConfig";
                case 119:
                    return "getConsolidatedNotificationPolicy";
                case 120:
                    return "setZenMode";
                case 121:
                    return "notifyConditions";
                case 122:
                    return "isNotificationPolicyAccessGranted";
                case 123:
                    return "getNotificationPolicy";
                case 124:
                    return "setNotificationPolicy";
                case 125:
                    return "isNotificationPolicyAccessGrantedForPackage";
                case 126:
                    return "setNotificationPolicyAccessGranted";
                case 127:
                    return "setNotificationPolicyAccessGrantedForUser";
                case 128:
                    return "getDefaultZenPolicy";
                case 129:
                    return "getAutomaticZenRule";
                case 130:
                    return "getAutomaticZenRules";
                case 131:
                    return "getZenRules";
                case 132:
                    return "addAutomaticZenRule";
                case 133:
                    return "updateAutomaticZenRule";
                case 134:
                    return "removeAutomaticZenRule";
                case 135:
                    return "removeAutomaticZenRules";
                case 136:
                    return "getRuleInstanceCount";
                case 137:
                    return "getAutomaticZenRuleState";
                case 138:
                    return "setAutomaticZenRuleState";
                case 139:
                    return "setManualZenRuleDeviceEffects";
                case 140:
                    return "getBackupPayload";
                case 141:
                    return "applyRestore";
                case 142:
                    return "getAppActiveNotifications";
                case 143:
                    return "setNotificationDelegate";
                case 144:
                    return "getNotificationDelegate";
                case 145:
                    return "canNotifyAsPackage";
                case 146:
                    return "canUseFullScreenIntent";
                case 147:
                    return "setPrivateNotificationsAllowed";
                case 148:
                    return "getPrivateNotificationsAllowed";
                case 149:
                    return "pullStats";
                case 150:
                    return "getListenerFilter";
                case 151:
                    return "setListenerFilter";
                case 152:
                    return "migrateNotificationFilter";
                case 153:
                    return "setToastRateLimitingEnabled";
                case 154:
                    return "registerCallNotificationEventListener";
                case 155:
                    return "unregisterCallNotificationEventListener";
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
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelAllNotifications(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    data.enforceNoDataAvail();
                    clearData(_arg02, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    IBinder _arg13 = data.readStrongBinder();
                    CharSequence _arg22 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    int _arg3 = data.readInt();
                    boolean _arg4 = data.readBoolean();
                    int _arg5 = data.readInt();
                    ITransientNotificationCallback _arg6 = ITransientNotificationCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = enqueueTextToast(_arg03, _arg13, _arg22, _arg3, _arg4, _arg5, _arg6);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    IBinder _arg14 = data.readStrongBinder();
                    ITransientNotification _arg23 = ITransientNotification.Stub.asInterface(data.readStrongBinder());
                    int _arg32 = data.readInt();
                    boolean _arg42 = data.readBoolean();
                    int _arg52 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result2 = enqueueToast(_arg04, _arg14, _arg23, _arg32, _arg42, _arg52);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    IBinder _arg15 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    cancelToast(_arg05, _arg15);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    IBinder _arg16 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    finishToken(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    String _arg17 = data.readString();
                    String _arg24 = data.readString();
                    int _arg33 = data.readInt();
                    Notification _arg43 = (Notification) data.readTypedObject(Notification.CREATOR);
                    int _arg53 = data.readInt();
                    data.enforceNoDataAvail();
                    enqueueNotificationWithTag(_arg07, _arg17, _arg24, _arg33, _arg43, _arg53);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    String _arg18 = data.readString();
                    String _arg25 = data.readString();
                    int _arg34 = data.readInt();
                    int _arg44 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelNotificationWithTag(_arg08, _arg18, _arg25, _arg34, _arg44);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg09 = data.readString();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = isInCall(_arg09, _arg19);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 10:
                    String _arg010 = data.readString();
                    int _arg110 = data.readInt();
                    boolean _arg26 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setShowBadge(_arg010, _arg110, _arg26);
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg011 = data.readString();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result4 = canShowBadge(_arg011, _arg111);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 12:
                    String _arg012 = data.readString();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result5 = hasSentValidMsg(_arg012, _arg112);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 13:
                    String _arg013 = data.readString();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result6 = isInInvalidMsgState(_arg013, _arg113);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 14:
                    String _arg014 = data.readString();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = hasUserDemotedInvalidMsgApp(_arg014, _arg114);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 15:
                    String _arg015 = data.readString();
                    int _arg115 = data.readInt();
                    boolean _arg27 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setInvalidMsgAppDemoted(_arg015, _arg115, _arg27);
                    reply.writeNoException();
                    return true;
                case 16:
                    String _arg016 = data.readString();
                    int _arg116 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = hasSentValidBubble(_arg016, _arg116);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 17:
                    String _arg017 = data.readString();
                    int _arg117 = data.readInt();
                    boolean _arg28 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationsEnabledForPackage(_arg017, _arg117, _arg28);
                    reply.writeNoException();
                    return true;
                case 18:
                    String _arg018 = data.readString();
                    int _arg118 = data.readInt();
                    boolean _arg29 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationsEnabledWithImportanceLockForPackage(_arg018, _arg118, _arg29);
                    reply.writeNoException();
                    return true;
                case 19:
                    String _arg019 = data.readString();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = areNotificationsEnabledForPackage(_arg019, _arg119);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 20:
                    String _arg020 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result10 = areNotificationsEnabled(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 21:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    int _result11 = getPackageImportance(_arg021);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 22:
                    String _arg022 = data.readString();
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = isImportanceLocked(_arg022, _arg120);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 23:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result13 = getAllowedAssistantAdjustments(_arg023);
                    reply.writeNoException();
                    reply.writeStringList(_result13);
                    return true;
                case 24:
                    String _arg024 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result14 = shouldHideSilentStatusIcons(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 25:
                    boolean _arg025 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setHideSilentStatusIcons(_arg025);
                    reply.writeNoException();
                    return true;
                case 26:
                    String _arg026 = data.readString();
                    int _arg121 = data.readInt();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    setBubblesAllowed(_arg026, _arg121, _arg210);
                    reply.writeNoException();
                    return true;
                case 27:
                    String _arg027 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result15 = areBubblesAllowed(_arg027);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 28:
                    UserHandle _arg028 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result16 = areBubblesEnabled(_arg028);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 29:
                    String _arg029 = data.readString();
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result17 = getBubblePreferenceForPackage(_arg029, _arg122);
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 30:
                    String _arg030 = data.readString();
                    ParceledListSlice _arg123 = (ParceledListSlice) data.readTypedObject(ParceledListSlice.CREATOR);
                    data.enforceNoDataAvail();
                    createNotificationChannelGroups(_arg030, _arg123);
                    reply.writeNoException();
                    return true;
                case 31:
                    String _arg031 = data.readString();
                    ParceledListSlice _arg124 = (ParceledListSlice) data.readTypedObject(ParceledListSlice.CREATOR);
                    data.enforceNoDataAvail();
                    createNotificationChannels(_arg031, _arg124);
                    reply.writeNoException();
                    return true;
                case 32:
                    String _arg032 = data.readString();
                    int _arg125 = data.readInt();
                    ParceledListSlice _arg211 = (ParceledListSlice) data.readTypedObject(ParceledListSlice.CREATOR);
                    data.enforceNoDataAvail();
                    createNotificationChannelsForPackage(_arg032, _arg125, _arg211);
                    reply.writeNoException();
                    return true;
                case 33:
                    boolean _arg033 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result18 = getConversations(_arg033);
                    reply.writeNoException();
                    reply.writeTypedObject(_result18, 1);
                    return true;
                case 34:
                    String _arg034 = data.readString();
                    int _arg126 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result19 = getConversationsForPackage(_arg034, _arg126);
                    reply.writeNoException();
                    reply.writeTypedObject(_result19, 1);
                    return true;
                case 35:
                    String _arg035 = data.readString();
                    int _arg127 = data.readInt();
                    boolean _arg212 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result20 = getNotificationChannelGroupsForPackage(_arg035, _arg127, _arg212);
                    reply.writeNoException();
                    reply.writeTypedObject(_result20, 1);
                    return true;
                case 36:
                    String _arg036 = data.readString();
                    String _arg128 = data.readString();
                    int _arg213 = data.readInt();
                    data.enforceNoDataAvail();
                    NotificationChannelGroup _result21 = getNotificationChannelGroupForPackage(_arg036, _arg128, _arg213);
                    reply.writeNoException();
                    reply.writeTypedObject(_result21, 1);
                    return true;
                case 37:
                    String _arg037 = data.readString();
                    int _arg129 = data.readInt();
                    String _arg214 = data.readString();
                    boolean _arg35 = data.readBoolean();
                    data.enforceNoDataAvail();
                    NotificationChannelGroup _result22 = getPopulatedNotificationChannelGroupForPackage(_arg037, _arg129, _arg214, _arg35);
                    reply.writeNoException();
                    reply.writeTypedObject(_result22, 1);
                    return true;
                case 38:
                    String _arg038 = data.readString();
                    int _arg130 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result23 = getRecentBlockedNotificationChannelGroupsForPackage(_arg038, _arg130);
                    reply.writeNoException();
                    reply.writeTypedObject(_result23, 1);
                    return true;
                case 39:
                    String _arg039 = data.readString();
                    int _arg131 = data.readInt();
                    NotificationChannelGroup _arg215 = (NotificationChannelGroup) data.readTypedObject(NotificationChannelGroup.CREATOR);
                    data.enforceNoDataAvail();
                    updateNotificationChannelGroupForPackage(_arg039, _arg131, _arg215);
                    reply.writeNoException();
                    return true;
                case 40:
                    String _arg040 = data.readString();
                    int _arg132 = data.readInt();
                    NotificationChannel _arg216 = (NotificationChannel) data.readTypedObject(NotificationChannel.CREATOR);
                    data.enforceNoDataAvail();
                    updateNotificationChannelForPackage(_arg040, _arg132, _arg216);
                    reply.writeNoException();
                    return true;
                case 41:
                    String _arg041 = data.readString();
                    int _arg133 = data.readInt();
                    String _arg217 = data.readString();
                    data.enforceNoDataAvail();
                    unlockNotificationChannel(_arg041, _arg133, _arg217);
                    reply.writeNoException();
                    return true;
                case 42:
                    unlockAllNotificationChannels();
                    reply.writeNoException();
                    return true;
                case 43:
                    String _arg042 = data.readString();
                    int _arg134 = data.readInt();
                    String _arg218 = data.readString();
                    String _arg36 = data.readString();
                    data.enforceNoDataAvail();
                    NotificationChannel _result24 = getNotificationChannel(_arg042, _arg134, _arg218, _arg36);
                    reply.writeNoException();
                    reply.writeTypedObject(_result24, 1);
                    return true;
                case 44:
                    String _arg043 = data.readString();
                    int _arg135 = data.readInt();
                    String _arg219 = data.readString();
                    String _arg37 = data.readString();
                    boolean _arg45 = data.readBoolean();
                    String _arg54 = data.readString();
                    data.enforceNoDataAvail();
                    NotificationChannel _result25 = getConversationNotificationChannel(_arg043, _arg135, _arg219, _arg37, _arg45, _arg54);
                    reply.writeNoException();
                    reply.writeTypedObject(_result25, 1);
                    return true;
                case 45:
                    String _arg044 = data.readString();
                    int _arg136 = data.readInt();
                    NotificationChannel _arg220 = (NotificationChannel) data.readTypedObject(NotificationChannel.CREATOR);
                    String _arg38 = data.readString();
                    data.enforceNoDataAvail();
                    createConversationNotificationChannelForPackage(_arg044, _arg136, _arg220, _arg38);
                    reply.writeNoException();
                    return true;
                case 46:
                    String _arg045 = data.readString();
                    int _arg137 = data.readInt();
                    String _arg221 = data.readString();
                    String _arg39 = data.readString();
                    boolean _arg46 = data.readBoolean();
                    data.enforceNoDataAvail();
                    NotificationChannel _result26 = getNotificationChannelForPackage(_arg045, _arg137, _arg221, _arg39, _arg46);
                    reply.writeNoException();
                    reply.writeTypedObject(_result26, 1);
                    return true;
                case 47:
                    String _arg046 = data.readString();
                    String _arg138 = data.readString();
                    data.enforceNoDataAvail();
                    deleteNotificationChannel(_arg046, _arg138);
                    reply.writeNoException();
                    return true;
                case 48:
                    String _arg047 = data.readString();
                    String _arg139 = data.readString();
                    int _arg222 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result27 = getNotificationChannels(_arg047, _arg139, _arg222);
                    reply.writeNoException();
                    reply.writeTypedObject(_result27, 1);
                    return true;
                case 49:
                    String _arg048 = data.readString();
                    int _arg140 = data.readInt();
                    boolean _arg223 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result28 = getNotificationChannelsForPackage(_arg048, _arg140, _arg223);
                    reply.writeNoException();
                    reply.writeTypedObject(_result28, 1);
                    return true;
                case 50:
                    String _arg049 = data.readString();
                    int _arg141 = data.readInt();
                    boolean _arg224 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result29 = getNumNotificationChannelsForPackage(_arg049, _arg141, _arg224);
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 51:
                    String _arg050 = data.readString();
                    int _arg142 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result30 = getDeletedChannelCount(_arg050, _arg142);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 52:
                    String _arg051 = data.readString();
                    int _arg143 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result31 = getBlockedChannelCount(_arg051, _arg143);
                    reply.writeNoException();
                    reply.writeInt(_result31);
                    return true;
                case 53:
                    String _arg052 = data.readString();
                    String _arg144 = data.readString();
                    data.enforceNoDataAvail();
                    deleteNotificationChannelGroup(_arg052, _arg144);
                    reply.writeNoException();
                    return true;
                case 54:
                    String _arg053 = data.readString();
                    String _arg145 = data.readString();
                    data.enforceNoDataAvail();
                    NotificationChannelGroup _result32 = getNotificationChannelGroup(_arg053, _arg145);
                    reply.writeNoException();
                    reply.writeTypedObject(_result32, 1);
                    return true;
                case 55:
                    String _arg054 = data.readString();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result33 = getNotificationChannelGroups(_arg054);
                    reply.writeNoException();
                    reply.writeTypedObject(_result33, 1);
                    return true;
                case 56:
                    String _arg055 = data.readString();
                    int _arg146 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result34 = onlyHasDefaultChannel(_arg055, _arg146);
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 57:
                    boolean _result35 = areChannelsBypassingDnd();
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 58:
                    String _arg056 = data.readString();
                    int _arg147 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result36 = getNotificationChannelsBypassingDnd(_arg056, _arg147);
                    reply.writeNoException();
                    reply.writeTypedObject(_result36, 1);
                    return true;
                case 59:
                    int _arg057 = data.readInt();
                    boolean _arg148 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<String> _result37 = getPackagesBypassingDnd(_arg057, _arg148);
                    reply.writeNoException();
                    reply.writeStringList(_result37);
                    return true;
                case 60:
                    String _arg058 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result38 = isPackagePaused(_arg058);
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 61:
                    String _arg059 = data.readString();
                    int _arg149 = data.readInt();
                    long _arg225 = data.readLong();
                    data.enforceNoDataAvail();
                    deleteNotificationHistoryItem(_arg059, _arg149, _arg225);
                    reply.writeNoException();
                    return true;
                case 62:
                    String _arg060 = data.readString();
                    int _arg150 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result39 = isPermissionFixed(_arg060, _arg150);
                    reply.writeNoException();
                    reply.writeBoolean(_result39);
                    return true;
                case 63:
                    silenceNotificationSound();
                    reply.writeNoException();
                    return true;
                case 64:
                    String _arg061 = data.readString();
                    data.enforceNoDataAvail();
                    StatusBarNotification[] _result40 = getActiveNotifications(_arg061);
                    reply.writeNoException();
                    reply.writeTypedArray(_result40, 1);
                    return true;
                case 65:
                    String _arg062 = data.readString();
                    String _arg151 = data.readString();
                    data.enforceNoDataAvail();
                    StatusBarNotification[] _result41 = getActiveNotificationsWithAttribution(_arg062, _arg151);
                    reply.writeNoException();
                    reply.writeTypedArray(_result41, 1);
                    return true;
                case 66:
                    String _arg063 = data.readString();
                    int _arg152 = data.readInt();
                    boolean _arg226 = data.readBoolean();
                    data.enforceNoDataAvail();
                    StatusBarNotification[] _result42 = getHistoricalNotifications(_arg063, _arg152, _arg226);
                    reply.writeNoException();
                    reply.writeTypedArray(_result42, 1);
                    return true;
                case 67:
                    String _arg064 = data.readString();
                    String _arg153 = data.readString();
                    int _arg227 = data.readInt();
                    boolean _arg310 = data.readBoolean();
                    data.enforceNoDataAvail();
                    StatusBarNotification[] _result43 = getHistoricalNotificationsWithAttribution(_arg064, _arg153, _arg227, _arg310);
                    reply.writeNoException();
                    reply.writeTypedArray(_result43, 1);
                    return true;
                case 68:
                    String _arg065 = data.readString();
                    String _arg154 = data.readString();
                    data.enforceNoDataAvail();
                    NotificationHistory _result44 = getNotificationHistory(_arg065, _arg154);
                    reply.writeNoException();
                    reply.writeTypedObject(_result44, 1);
                    return true;
                case 69:
                    INotificationListener _arg066 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    ComponentName _arg155 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg228 = data.readInt();
                    data.enforceNoDataAvail();
                    registerListener(_arg066, _arg155, _arg228);
                    reply.writeNoException();
                    return true;
                case 70:
                    INotificationListener _arg067 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg156 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterListener(_arg067, _arg156);
                    reply.writeNoException();
                    return true;
                case 71:
                    INotificationListener _arg068 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg157 = data.readString();
                    String _arg229 = data.readString();
                    int _arg311 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelNotificationFromListener(_arg068, _arg157, _arg229, _arg311);
                    reply.writeNoException();
                    return true;
                case 72:
                    INotificationListener _arg069 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String[] _arg158 = data.createStringArray();
                    data.enforceNoDataAvail();
                    cancelNotificationsFromListener(_arg069, _arg158);
                    reply.writeNoException();
                    return true;
                case 73:
                    INotificationListener _arg070 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg159 = data.readString();
                    String _arg230 = data.readString();
                    data.enforceNoDataAvail();
                    snoozeNotificationUntilContextFromListener(_arg070, _arg159, _arg230);
                    reply.writeNoException();
                    return true;
                case 74:
                    INotificationListener _arg071 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg160 = data.readString();
                    long _arg231 = data.readLong();
                    data.enforceNoDataAvail();
                    snoozeNotificationUntilFromListener(_arg071, _arg160, _arg231);
                    reply.writeNoException();
                    return true;
                case 75:
                    ComponentName _arg072 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    requestBindListener(_arg072);
                    reply.writeNoException();
                    return true;
                case 76:
                    INotificationListener _arg073 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    requestUnbindListener(_arg073);
                    reply.writeNoException();
                    return true;
                case 77:
                    ComponentName _arg074 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    requestUnbindListenerComponent(_arg074);
                    reply.writeNoException();
                    return true;
                case 78:
                    ComponentName _arg075 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    requestBindProvider(_arg075);
                    reply.writeNoException();
                    return true;
                case 79:
                    IConditionProvider _arg076 = IConditionProvider.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    requestUnbindProvider(_arg076);
                    reply.writeNoException();
                    return true;
                case 80:
                    INotificationListener _arg077 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String[] _arg161 = data.createStringArray();
                    data.enforceNoDataAvail();
                    setNotificationsShownFromListener(_arg077, _arg161);
                    reply.writeNoException();
                    return true;
                case 81:
                    INotificationListener _arg078 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String[] _arg162 = data.createStringArray();
                    int _arg232 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result45 = getActiveNotificationsFromListener(_arg078, _arg162, _arg232);
                    reply.writeNoException();
                    reply.writeTypedObject(_result45, 1);
                    return true;
                case 82:
                    INotificationListener _arg079 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg163 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result46 = getSnoozedNotificationsFromListener(_arg079, _arg163);
                    reply.writeNoException();
                    reply.writeTypedObject(_result46, 1);
                    return true;
                case 83:
                    INotificationListener _arg080 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    clearRequestedListenerHints(_arg080);
                    reply.writeNoException();
                    return true;
                case 84:
                    INotificationListener _arg081 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg164 = data.readInt();
                    data.enforceNoDataAvail();
                    requestHintsFromListener(_arg081, _arg164);
                    reply.writeNoException();
                    return true;
                case 85:
                    INotificationListener _arg082 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result47 = getHintsFromListener(_arg082);
                    reply.writeNoException();
                    reply.writeInt(_result47);
                    return true;
                case 86:
                    int _result48 = getHintsFromListenerNoToken();
                    reply.writeNoException();
                    reply.writeInt(_result48);
                    return true;
                case 87:
                    INotificationListener _arg083 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg165 = data.readInt();
                    data.enforceNoDataAvail();
                    requestInterruptionFilterFromListener(_arg083, _arg165);
                    reply.writeNoException();
                    return true;
                case 88:
                    INotificationListener _arg084 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result49 = getInterruptionFilterFromListener(_arg084);
                    reply.writeNoException();
                    reply.writeInt(_result49);
                    return true;
                case 89:
                    INotificationListener _arg085 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg166 = data.readInt();
                    data.enforceNoDataAvail();
                    setOnNotificationPostedTrimFromListener(_arg085, _arg166);
                    reply.writeNoException();
                    return true;
                case 90:
                    String _arg086 = data.readString();
                    int _arg167 = data.readInt();
                    boolean _arg233 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setInterruptionFilter(_arg086, _arg167, _arg233);
                    reply.writeNoException();
                    return true;
                case 91:
                    INotificationListener _arg087 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg168 = data.readString();
                    UserHandle _arg234 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    NotificationChannel _arg312 = (NotificationChannel) data.readTypedObject(NotificationChannel.CREATOR);
                    data.enforceNoDataAvail();
                    updateNotificationChannelFromPrivilegedListener(_arg087, _arg168, _arg234, _arg312);
                    reply.writeNoException();
                    return true;
                case 92:
                    INotificationListener _arg088 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg169 = data.readString();
                    UserHandle _arg235 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    ParceledListSlice _result50 = getNotificationChannelsFromPrivilegedListener(_arg088, _arg169, _arg235);
                    reply.writeNoException();
                    reply.writeTypedObject(_result50, 1);
                    return true;
                case 93:
                    INotificationListener _arg089 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg170 = data.readString();
                    UserHandle _arg236 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    ParceledListSlice _result51 = getNotificationChannelGroupsFromPrivilegedListener(_arg089, _arg170, _arg236);
                    reply.writeNoException();
                    reply.writeTypedObject(_result51, 1);
                    return true;
                case 94:
                    INotificationListener _arg090 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    Adjustment _arg171 = (Adjustment) data.readTypedObject(Adjustment.CREATOR);
                    data.enforceNoDataAvail();
                    applyEnqueuedAdjustmentFromAssistant(_arg090, _arg171);
                    reply.writeNoException();
                    return true;
                case 95:
                    INotificationListener _arg091 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    Adjustment _arg172 = (Adjustment) data.readTypedObject(Adjustment.CREATOR);
                    data.enforceNoDataAvail();
                    applyAdjustmentFromAssistant(_arg091, _arg172);
                    reply.writeNoException();
                    return true;
                case 96:
                    INotificationListener _arg092 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    List<Adjustment> _arg173 = data.createTypedArrayList(Adjustment.CREATOR);
                    data.enforceNoDataAvail();
                    applyAdjustmentsFromAssistant(_arg092, _arg173);
                    reply.writeNoException();
                    return true;
                case 97:
                    INotificationListener _arg093 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg174 = data.readString();
                    data.enforceNoDataAvail();
                    unsnoozeNotificationFromAssistant(_arg093, _arg174);
                    reply.writeNoException();
                    return true;
                case 98:
                    INotificationListener _arg094 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    String _arg175 = data.readString();
                    data.enforceNoDataAvail();
                    unsnoozeNotificationFromSystemListener(_arg094, _arg175);
                    reply.writeNoException();
                    return true;
                case 99:
                    ComponentName _result52 = getEffectsSuppressor();
                    reply.writeNoException();
                    reply.writeTypedObject(_result52, 1);
                    return true;
                case 100:
                    Bundle _arg095 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result53 = matchesCallFilter(_arg095);
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 101:
                    long _arg096 = data.readLong();
                    data.enforceNoDataAvail();
                    cleanUpCallersAfter(_arg096);
                    reply.writeNoException();
                    return true;
                case 102:
                    String _arg097 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result54 = isSystemConditionProviderEnabled(_arg097);
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 103:
                    ComponentName _arg098 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result55 = isNotificationListenerAccessGranted(_arg098);
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 104:
                    ComponentName _arg099 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg176 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result56 = isNotificationListenerAccessGrantedForUser(_arg099, _arg176);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 105:
                    ComponentName _arg0100 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result57 = isNotificationAssistantAccessGranted(_arg0100);
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 106:
                    ComponentName _arg0101 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    boolean _arg177 = data.readBoolean();
                    boolean _arg237 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationListenerAccessGranted(_arg0101, _arg177, _arg237);
                    reply.writeNoException();
                    return true;
                case 107:
                    ComponentName _arg0102 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    boolean _arg178 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationAssistantAccessGranted(_arg0102, _arg178);
                    reply.writeNoException();
                    return true;
                case 108:
                    ComponentName _arg0103 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg179 = data.readInt();
                    boolean _arg238 = data.readBoolean();
                    boolean _arg313 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationListenerAccessGrantedForUser(_arg0103, _arg179, _arg238, _arg313);
                    reply.writeNoException();
                    return true;
                case 109:
                    ComponentName _arg0104 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg180 = data.readInt();
                    boolean _arg239 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationAssistantAccessGrantedForUser(_arg0104, _arg180, _arg239);
                    reply.writeNoException();
                    return true;
                case 110:
                    List<String> _result58 = getEnabledNotificationListenerPackages();
                    reply.writeNoException();
                    reply.writeStringList(_result58);
                    return true;
                case 111:
                    int _arg0105 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ComponentName> _result59 = getEnabledNotificationListeners(_arg0105);
                    reply.writeNoException();
                    reply.writeTypedList(_result59, 1);
                    return true;
                case 112:
                    int _arg0106 = data.readInt();
                    data.enforceNoDataAvail();
                    ComponentName _result60 = getAllowedNotificationAssistantForUser(_arg0106);
                    reply.writeNoException();
                    reply.writeTypedObject(_result60, 1);
                    return true;
                case 113:
                    ComponentName _result61 = getAllowedNotificationAssistant();
                    reply.writeNoException();
                    reply.writeTypedObject(_result61, 1);
                    return true;
                case 114:
                    ComponentName _result62 = getDefaultNotificationAssistant();
                    reply.writeNoException();
                    reply.writeTypedObject(_result62, 1);
                    return true;
                case 115:
                    int _arg0107 = data.readInt();
                    boolean _arg181 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNASMigrationDoneAndResetDefault(_arg0107, _arg181);
                    reply.writeNoException();
                    return true;
                case 116:
                    String _arg0108 = data.readString();
                    int _arg182 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result63 = hasEnabledNotificationListener(_arg0108, _arg182);
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 117:
                    int _result64 = getZenMode();
                    reply.writeNoException();
                    reply.writeInt(_result64);
                    return true;
                case 118:
                    ZenModeConfig _result65 = getZenModeConfig();
                    reply.writeNoException();
                    reply.writeTypedObject(_result65, 1);
                    return true;
                case 119:
                    NotificationManager.Policy _result66 = getConsolidatedNotificationPolicy();
                    reply.writeNoException();
                    reply.writeTypedObject(_result66, 1);
                    return true;
                case 120:
                    int _arg0109 = data.readInt();
                    Uri _arg183 = (Uri) data.readTypedObject(Uri.CREATOR);
                    String _arg240 = data.readString();
                    boolean _arg314 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setZenMode(_arg0109, _arg183, _arg240, _arg314);
                    return true;
                case 121:
                    String _arg0110 = data.readString();
                    IConditionProvider _arg184 = IConditionProvider.Stub.asInterface(data.readStrongBinder());
                    Condition[] _arg241 = (Condition[]) data.createTypedArray(Condition.CREATOR);
                    data.enforceNoDataAvail();
                    notifyConditions(_arg0110, _arg184, _arg241);
                    return true;
                case 122:
                    String _arg0111 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result67 = isNotificationPolicyAccessGranted(_arg0111);
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 123:
                    String _arg0112 = data.readString();
                    data.enforceNoDataAvail();
                    NotificationManager.Policy _result68 = getNotificationPolicy(_arg0112);
                    reply.writeNoException();
                    reply.writeTypedObject(_result68, 1);
                    return true;
                case 124:
                    String _arg0113 = data.readString();
                    NotificationManager.Policy _arg185 = (NotificationManager.Policy) data.readTypedObject(NotificationManager.Policy.CREATOR);
                    boolean _arg242 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationPolicy(_arg0113, _arg185, _arg242);
                    reply.writeNoException();
                    return true;
                case 125:
                    String _arg0114 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result69 = isNotificationPolicyAccessGrantedForPackage(_arg0114);
                    reply.writeNoException();
                    reply.writeBoolean(_result69);
                    return true;
                case 126:
                    String _arg0115 = data.readString();
                    boolean _arg186 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationPolicyAccessGranted(_arg0115, _arg186);
                    reply.writeNoException();
                    return true;
                case 127:
                    String _arg0116 = data.readString();
                    int _arg187 = data.readInt();
                    boolean _arg243 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotificationPolicyAccessGrantedForUser(_arg0116, _arg187, _arg243);
                    reply.writeNoException();
                    return true;
                case 128:
                    ZenPolicy _result70 = getDefaultZenPolicy();
                    reply.writeNoException();
                    reply.writeTypedObject(_result70, 1);
                    return true;
                case 129:
                    String _arg0117 = data.readString();
                    data.enforceNoDataAvail();
                    AutomaticZenRule _result71 = getAutomaticZenRule(_arg0117);
                    reply.writeNoException();
                    reply.writeTypedObject(_result71, 1);
                    return true;
                case 130:
                    ParceledListSlice<AutomaticZenRule.AzrWithId> _result72 = getAutomaticZenRules();
                    reply.writeNoException();
                    reply.writeTypedObject(_result72, 1);
                    return true;
                case 131:
                    ParceledListSlice<ZenModeConfig.ZenRule> _result73 = getZenRules();
                    reply.writeNoException();
                    reply.writeTypedObject(_result73, 1);
                    return true;
                case 132:
                    AutomaticZenRule _arg0118 = (AutomaticZenRule) data.readTypedObject(AutomaticZenRule.CREATOR);
                    String _arg188 = data.readString();
                    boolean _arg244 = data.readBoolean();
                    data.enforceNoDataAvail();
                    String _result74 = addAutomaticZenRule(_arg0118, _arg188, _arg244);
                    reply.writeNoException();
                    reply.writeString(_result74);
                    return true;
                case 133:
                    String _arg0119 = data.readString();
                    AutomaticZenRule _arg189 = (AutomaticZenRule) data.readTypedObject(AutomaticZenRule.CREATOR);
                    boolean _arg245 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result75 = updateAutomaticZenRule(_arg0119, _arg189, _arg245);
                    reply.writeNoException();
                    reply.writeBoolean(_result75);
                    return true;
                case 134:
                    String _arg0120 = data.readString();
                    boolean _arg190 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result76 = removeAutomaticZenRule(_arg0120, _arg190);
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 135:
                    String _arg0121 = data.readString();
                    boolean _arg191 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result77 = removeAutomaticZenRules(_arg0121, _arg191);
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 136:
                    ComponentName _arg0122 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    int _result78 = getRuleInstanceCount(_arg0122);
                    reply.writeNoException();
                    reply.writeInt(_result78);
                    return true;
                case 137:
                    String _arg0123 = data.readString();
                    data.enforceNoDataAvail();
                    int _result79 = getAutomaticZenRuleState(_arg0123);
                    reply.writeNoException();
                    reply.writeInt(_result79);
                    return true;
                case 138:
                    String _arg0124 = data.readString();
                    Condition _arg192 = (Condition) data.readTypedObject(Condition.CREATOR);
                    data.enforceNoDataAvail();
                    setAutomaticZenRuleState(_arg0124, _arg192);
                    reply.writeNoException();
                    return true;
                case 139:
                    ZenDeviceEffects _arg0125 = (ZenDeviceEffects) data.readTypedObject(ZenDeviceEffects.CREATOR);
                    data.enforceNoDataAvail();
                    setManualZenRuleDeviceEffects(_arg0125);
                    reply.writeNoException();
                    return true;
                case 140:
                    int _arg0126 = data.readInt();
                    data.enforceNoDataAvail();
                    byte[] _result80 = getBackupPayload(_arg0126);
                    reply.writeNoException();
                    reply.writeByteArray(_result80);
                    return true;
                case 141:
                    byte[] _arg0127 = data.createByteArray();
                    int _arg193 = data.readInt();
                    data.enforceNoDataAvail();
                    applyRestore(_arg0127, _arg193);
                    reply.writeNoException();
                    return true;
                case 142:
                    String _arg0128 = data.readString();
                    int _arg194 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result81 = getAppActiveNotifications(_arg0128, _arg194);
                    reply.writeNoException();
                    reply.writeTypedObject(_result81, 1);
                    return true;
                case 143:
                    String _arg0129 = data.readString();
                    String _arg195 = data.readString();
                    data.enforceNoDataAvail();
                    setNotificationDelegate(_arg0129, _arg195);
                    reply.writeNoException();
                    return true;
                case 144:
                    String _arg0130 = data.readString();
                    data.enforceNoDataAvail();
                    String _result82 = getNotificationDelegate(_arg0130);
                    reply.writeNoException();
                    reply.writeString(_result82);
                    return true;
                case 145:
                    String _arg0131 = data.readString();
                    String _arg196 = data.readString();
                    int _arg246 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result83 = canNotifyAsPackage(_arg0131, _arg196, _arg246);
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 146:
                    AttributionSource _arg0132 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result84 = canUseFullScreenIntent(_arg0132);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 147:
                    boolean _arg0133 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPrivateNotificationsAllowed(_arg0133);
                    reply.writeNoException();
                    return true;
                case 148:
                    boolean _result85 = getPrivateNotificationsAllowed();
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 149:
                    long _arg0134 = data.readLong();
                    int _arg197 = data.readInt();
                    boolean _arg247 = data.readBoolean();
                    ArrayList arrayList = new ArrayList();
                    data.enforceNoDataAvail();
                    long _result86 = pullStats(_arg0134, _arg197, _arg247, arrayList);
                    reply.writeNoException();
                    reply.writeLong(_result86);
                    reply.writeTypedList(arrayList, 1);
                    return true;
                case 150:
                    ComponentName _arg0135 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg198 = data.readInt();
                    data.enforceNoDataAvail();
                    NotificationListenerFilter _result87 = getListenerFilter(_arg0135, _arg198);
                    reply.writeNoException();
                    reply.writeTypedObject(_result87, 1);
                    return true;
                case 151:
                    ComponentName _arg0136 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg199 = data.readInt();
                    NotificationListenerFilter _arg248 = (NotificationListenerFilter) data.readTypedObject(NotificationListenerFilter.CREATOR);
                    data.enforceNoDataAvail();
                    setListenerFilter(_arg0136, _arg199, _arg248);
                    reply.writeNoException();
                    return true;
                case 152:
                    INotificationListener _arg0137 = INotificationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg1100 = data.readInt();
                    List<String> _arg249 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    migrateNotificationFilter(_arg0137, _arg1100, _arg249);
                    reply.writeNoException();
                    return true;
                case 153:
                    boolean _arg0138 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setToastRateLimitingEnabled(_arg0138);
                    reply.writeNoException();
                    return true;
                case 154:
                    String _arg0139 = data.readString();
                    UserHandle _arg1101 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    ICallNotificationEventCallback _arg250 = ICallNotificationEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallNotificationEventListener(_arg0139, _arg1101, _arg250);
                    reply.writeNoException();
                    return true;
                case 155:
                    String _arg0140 = data.readString();
                    UserHandle _arg1102 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    ICallNotificationEventCallback _arg251 = ICallNotificationEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCallNotificationEventListener(_arg0140, _arg1102, _arg251);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements INotificationManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.app.INotificationManager
            public void cancelAllNotifications(String pkg, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(userId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void clearData(String pkg, int uid, boolean fromApp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(fromApp);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean enqueueTextToast(String pkg, IBinder token, CharSequence text, int duration, boolean isUiContext, int displayId, ITransientNotificationCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeStrongBinder(token);
                    if (text != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(text, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeInt(duration);
                    _data.writeBoolean(isUiContext);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean enqueueToast(String pkg, IBinder token, ITransientNotification callback, int duration, boolean isUiContext, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeStrongBinder(token);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(duration);
                    _data.writeBoolean(isUiContext);
                    _data.writeInt(displayId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void cancelToast(String pkg, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void finishToken(String pkg, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void enqueueNotificationWithTag(String pkg, String opPkg, String tag, int id, Notification notification, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(opPkg);
                    _data.writeString(tag);
                    _data.writeInt(id);
                    _data.writeTypedObject(notification, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void cancelNotificationWithTag(String pkg, String opPkg, String tag, int id, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(opPkg);
                    _data.writeString(tag);
                    _data.writeInt(id);
                    _data.writeInt(userId);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isInCall(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setShowBadge(String pkg, int uid, boolean showBadge) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(showBadge);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean canShowBadge(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean hasSentValidMsg(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isInInvalidMsgState(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean hasUserDemotedInvalidMsgApp(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setInvalidMsgAppDemoted(String pkg, int uid, boolean isDemoted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(isDemoted);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean hasSentValidBubble(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationsEnabledForPackage(String pkg, int uid, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationsEnabledWithImportanceLockForPackage(String pkg, int uid, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean areNotificationsEnabledForPackage(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean areNotificationsEnabled(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getPackageImportance(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isImportanceLocked(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public List<String> getAllowedAssistantAdjustments(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean shouldHideSilentStatusIcons(String callingPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setHideSilentStatusIcons(boolean hide) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(hide);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setBubblesAllowed(String pkg, int uid, int bubblePreference) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeInt(bubblePreference);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean areBubblesAllowed(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean areBubblesEnabled(UserHandle user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(user, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getBubblePreferenceForPackage(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void createNotificationChannelGroups(String pkg, ParceledListSlice channelGroupList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeTypedObject(channelGroupList, 0);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void createNotificationChannels(String pkg, ParceledListSlice channelsList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeTypedObject(channelsList, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void createNotificationChannelsForPackage(String pkg, int uid, ParceledListSlice channelsList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeTypedObject(channelsList, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getConversations(boolean onlyImportant) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(onlyImportant);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getConversationsForPackage(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelGroupsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(includeDeleted);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannelGroup getNotificationChannelGroupForPackage(String groupId, String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(groupId);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannelGroup _result = (NotificationChannelGroup) _reply.readTypedObject(NotificationChannelGroup.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannelGroup getPopulatedNotificationChannelGroupForPackage(String pkg, int uid, String groupId, boolean includeDeleted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeString(groupId);
                    _data.writeBoolean(includeDeleted);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannelGroup _result = (NotificationChannelGroup) _reply.readTypedObject(NotificationChannelGroup.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getRecentBlockedNotificationChannelGroupsForPackage(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void updateNotificationChannelGroupForPackage(String pkg, int uid, NotificationChannelGroup group) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeTypedObject(group, 0);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void updateNotificationChannelForPackage(String pkg, int uid, NotificationChannel channel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeTypedObject(channel, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unlockNotificationChannel(String pkg, int uid, String channelId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeString(channelId);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unlockAllNotificationChannels() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannel getNotificationChannel(String callingPkg, int userId, String pkg, String channelId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeInt(userId);
                    _data.writeString(pkg);
                    _data.writeString(channelId);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannel _result = (NotificationChannel) _reply.readTypedObject(NotificationChannel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannel getConversationNotificationChannel(String callingPkg, int userId, String pkg, String channelId, boolean returnParentIfNoConversationChannel, String conversationId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeInt(userId);
                    _data.writeString(pkg);
                    _data.writeString(channelId);
                    _data.writeBoolean(returnParentIfNoConversationChannel);
                    _data.writeString(conversationId);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannel _result = (NotificationChannel) _reply.readTypedObject(NotificationChannel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void createConversationNotificationChannelForPackage(String pkg, int uid, NotificationChannel parentChannel, String conversationId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeTypedObject(parentChannel, 0);
                    _data.writeString(conversationId);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannel getNotificationChannelForPackage(String pkg, int uid, String channelId, String conversationId, boolean includeDeleted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeString(channelId);
                    _data.writeString(conversationId);
                    _data.writeBoolean(includeDeleted);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannel _result = (NotificationChannel) _reply.readTypedObject(NotificationChannel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void deleteNotificationChannel(String pkg, String channelId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(channelId);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannels(String callingPkg, String targetPkg, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(targetPkg);
                    _data.writeInt(userId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(includeDeleted);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getNumNotificationChannelsForPackage(String pkg, int uid, boolean includeDeleted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeBoolean(includeDeleted);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getDeletedChannelCount(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getBlockedChannelCount(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void deleteNotificationChannelGroup(String pkg, String channelGroupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(channelGroupId);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationChannelGroup getNotificationChannelGroup(String pkg, String channelGroupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(channelGroupId);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    NotificationChannelGroup _result = (NotificationChannelGroup) _reply.readTypedObject(NotificationChannelGroup.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelGroups(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean onlyHasDefaultChannel(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean areChannelsBypassingDnd() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelsBypassingDnd(String pkg, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public List<String> getPackagesBypassingDnd(int userId, boolean includeConversationChannels) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(includeConversationChannels);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isPackagePaused(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void deleteNotificationHistoryItem(String pkg, int uid, long postedTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(uid);
                    _data.writeLong(postedTime);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isPermissionFixed(String pkg, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(userId);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void silenceNotificationSound() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public StatusBarNotification[] getActiveNotifications(String callingPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    StatusBarNotification[] _result = (StatusBarNotification[]) _reply.createTypedArray(StatusBarNotification.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public StatusBarNotification[] getActiveNotificationsWithAttribution(String callingPkg, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    StatusBarNotification[] _result = (StatusBarNotification[]) _reply.createTypedArray(StatusBarNotification.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public StatusBarNotification[] getHistoricalNotifications(String callingPkg, int count, boolean includeSnoozed) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeInt(count);
                    _data.writeBoolean(includeSnoozed);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    StatusBarNotification[] _result = (StatusBarNotification[]) _reply.createTypedArray(StatusBarNotification.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public StatusBarNotification[] getHistoricalNotificationsWithAttribution(String callingPkg, String callingAttributionTag, int count, boolean includeSnoozed) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(callingAttributionTag);
                    _data.writeInt(count);
                    _data.writeBoolean(includeSnoozed);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    StatusBarNotification[] _result = (StatusBarNotification[]) _reply.createTypedArray(StatusBarNotification.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationHistory getNotificationHistory(String callingPkg, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    NotificationHistory _result = (NotificationHistory) _reply.readTypedObject(NotificationHistory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void registerListener(INotificationListener listener, ComponentName component, int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeTypedObject(component, 0);
                    _data.writeInt(userid);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unregisterListener(INotificationListener listener, int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(userid);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void cancelNotificationFromListener(INotificationListener token, String pkg, String tag, int id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(pkg);
                    _data.writeString(tag);
                    _data.writeInt(id);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void cancelNotificationsFromListener(INotificationListener token, String[] keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeStringArray(keys);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void snoozeNotificationUntilContextFromListener(INotificationListener token, String key, String snoozeCriterionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(key);
                    _data.writeString(snoozeCriterionId);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void snoozeNotificationUntilFromListener(INotificationListener token, String key, long until) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(key);
                    _data.writeLong(until);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestBindListener(ComponentName component) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(component, 0);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestUnbindListener(INotificationListener token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestUnbindListenerComponent(ComponentName component) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(component, 0);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestBindProvider(ComponentName component) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(component, 0);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestUnbindProvider(IConditionProvider token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationsShownFromListener(INotificationListener token, String[] keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeStringArray(keys);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getActiveNotificationsFromListener(INotificationListener token, String[] keys, int trim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeStringArray(keys);
                    _data.writeInt(trim);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getSnoozedNotificationsFromListener(INotificationListener token, int trim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(trim);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void clearRequestedListenerHints(INotificationListener token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestHintsFromListener(INotificationListener token, int hints) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(hints);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getHintsFromListener(INotificationListener token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getHintsFromListenerNoToken() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void requestInterruptionFilterFromListener(INotificationListener token, int interruptionFilter) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(interruptionFilter);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getInterruptionFilterFromListener(INotificationListener token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setOnNotificationPostedTrimFromListener(INotificationListener token, int trim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(trim);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setInterruptionFilter(String pkg, int interruptionFilter, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(interruptionFilter);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void updateNotificationChannelFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user, NotificationChannel channel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(pkg);
                    _data.writeTypedObject(user, 0);
                    _data.writeTypedObject(channel, 0);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelsFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(pkg);
                    _data.writeTypedObject(user, 0);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getNotificationChannelGroupsFromPrivilegedListener(INotificationListener token, String pkg, UserHandle user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(pkg);
                    _data.writeTypedObject(user, 0);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void applyEnqueuedAdjustmentFromAssistant(INotificationListener token, Adjustment adjustment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeTypedObject(adjustment, 0);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void applyAdjustmentFromAssistant(INotificationListener token, Adjustment adjustment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeTypedObject(adjustment, 0);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void applyAdjustmentsFromAssistant(INotificationListener token, List<Adjustment> adjustments) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeTypedList(adjustments, 0);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unsnoozeNotificationFromAssistant(INotificationListener token, String key) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(key);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unsnoozeNotificationFromSystemListener(INotificationListener token, String key) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeString(key);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ComponentName getEffectsSuppressor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean matchesCallFilter(Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void cleanUpCallersAfter(long timeThreshold) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(timeThreshold);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isSystemConditionProviderEnabled(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isNotificationListenerAccessGranted(ComponentName listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isNotificationListenerAccessGrantedForUser(ComponentName listener, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isNotificationAssistantAccessGranted(ComponentName assistant) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(assistant, 0);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationListenerAccessGranted(ComponentName listener, boolean enabled, boolean userSet) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    _data.writeBoolean(enabled);
                    _data.writeBoolean(userSet);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationAssistantAccessGranted(ComponentName assistant, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(assistant, 0);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationListenerAccessGrantedForUser(ComponentName listener, int userId, boolean enabled, boolean userSet) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    _data.writeInt(userId);
                    _data.writeBoolean(enabled);
                    _data.writeBoolean(userSet);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationAssistantAccessGrantedForUser(ComponentName assistant, int userId, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(assistant, 0);
                    _data.writeInt(userId);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public List<String> getEnabledNotificationListenerPackages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public List<ComponentName> getEnabledNotificationListeners(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    List<ComponentName> _result = _reply.createTypedArrayList(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ComponentName getAllowedNotificationAssistantForUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ComponentName getAllowedNotificationAssistant() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ComponentName getDefaultNotificationAssistant() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNASMigrationDoneAndResetDefault(int userId, boolean loadFromConfig) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(loadFromConfig);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean hasEnabledNotificationListener(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getZenMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ZenModeConfig getZenModeConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    ZenModeConfig _result = (ZenModeConfig) _reply.readTypedObject(ZenModeConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationManager.Policy getConsolidatedNotificationPolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    NotificationManager.Policy _result = (NotificationManager.Policy) _reply.readTypedObject(NotificationManager.Policy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setZenMode(int mode, Uri conditionId, String reason, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeTypedObject(conditionId, 0);
                    _data.writeString(reason);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(120, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void notifyConditions(String pkg, IConditionProvider provider, Condition[] conditions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeStrongInterface(provider);
                    _data.writeTypedArray(conditions, 0);
                    this.mRemote.transact(121, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isNotificationPolicyAccessGranted(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationManager.Policy getNotificationPolicy(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    NotificationManager.Policy _result = (NotificationManager.Policy) _reply.readTypedObject(NotificationManager.Policy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationPolicy(String pkg, NotificationManager.Policy policy, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeTypedObject(policy, 0);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean isNotificationPolicyAccessGrantedForPackage(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationPolicyAccessGranted(String pkg, boolean granted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeBoolean(granted);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationPolicyAccessGrantedForUser(String pkg, int userId, boolean granted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(userId);
                    _data.writeBoolean(granted);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ZenPolicy getDefaultZenPolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                    ZenPolicy _result = (ZenPolicy) _reply.readTypedObject(ZenPolicy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public AutomaticZenRule getAutomaticZenRule(String id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(id);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    AutomaticZenRule _result = (AutomaticZenRule) _reply.readTypedObject(AutomaticZenRule.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice<AutomaticZenRule.AzrWithId> getAutomaticZenRules() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<AutomaticZenRule.AzrWithId> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice<ZenModeConfig.ZenRule> getZenRules() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<ZenModeConfig.ZenRule> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public String addAutomaticZenRule(AutomaticZenRule automaticZenRule, String pkg, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(automaticZenRule, 0);
                    _data.writeString(pkg);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean updateAutomaticZenRule(String id, AutomaticZenRule automaticZenRule, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(id);
                    _data.writeTypedObject(automaticZenRule, 0);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean removeAutomaticZenRule(String id, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(id);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean removeAutomaticZenRules(String packageName, boolean fromUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(fromUser);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getRuleInstanceCount(ComponentName owner) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(owner, 0);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public int getAutomaticZenRuleState(String id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(id);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setAutomaticZenRuleState(String id, Condition condition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(id);
                    _data.writeTypedObject(condition, 0);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setManualZenRuleDeviceEffects(ZenDeviceEffects effects) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(effects, 0);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public byte[] getBackupPayload(int user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(user);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void applyRestore(byte[] payload, int user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByteArray(payload);
                    _data.writeInt(user);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public ParceledListSlice getAppActiveNotifications(String callingPkg, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeInt(userId);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setNotificationDelegate(String callingPkg, String delegate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(delegate);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public String getNotificationDelegate(String callingPkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean canNotifyAsPackage(String callingPkg, String targetPkg, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(targetPkg);
                    _data.writeInt(userId);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean canUseFullScreenIntent(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setPrivateNotificationsAllowed(boolean allow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(allow);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public boolean getPrivateNotificationsAllowed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public long pullStats(long startNs, int report, boolean doAgg, List<ParcelFileDescriptor> stats) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(startNs);
                    _data.writeInt(report);
                    _data.writeBoolean(doAgg);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    _reply.readTypedList(stats, ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public NotificationListenerFilter getListenerFilter(ComponentName cn, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(cn, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                    NotificationListenerFilter _result = (NotificationListenerFilter) _reply.readTypedObject(NotificationListenerFilter.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setListenerFilter(ComponentName cn, int userId, NotificationListenerFilter nlf) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(cn, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(nlf, 0);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void migrateNotificationFilter(INotificationListener token, int defaultTypes, List<String> disallowedPkgs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(defaultTypes);
                    _data.writeStringList(disallowedPkgs);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void setToastRateLimitingEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void registerCallNotificationEventListener(String packageName, UserHandle userHandle, ICallNotificationEventCallback listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.INotificationManager
            public void unregisterCallNotificationEventListener(String packageName, UserHandle userHandle, ICallNotificationEventCallback listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void getActiveNotificationsWithAttribution_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.ACCESS_NOTIFICATIONS, getCallingPid(), getCallingUid());
        }

        protected void getHistoricalNotificationsWithAttribution_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.ACCESS_NOTIFICATIONS, getCallingPid(), getCallingUid());
        }

        protected void getNotificationHistory_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.ACCESS_NOTIFICATIONS, getCallingPid(), getCallingUid());
        }

        protected void setToastRateLimitingEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_TOAST_RATE_LIMITING, getCallingPid(), getCallingUid());
        }

        protected void registerCallNotificationEventListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAllOf(PERMISSIONS_registerCallNotificationEventListener, getCallingPid(), getCallingUid());
        }

        protected void unregisterCallNotificationEventListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAllOf(PERMISSIONS_unregisterCallNotificationEventListener, getCallingPid(), getCallingUid());
        }

        public int getMaxTransactionId() {
            return 154;
        }
    }
}
