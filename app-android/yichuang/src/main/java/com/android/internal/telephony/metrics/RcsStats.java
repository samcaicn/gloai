package com.android.internal.telephony.metrics;

import androidx.annotation.NonNull;
import android.os.Binder;
import android.telephony.SubscriptionManager;
import android.telephony.ims.FeatureTagState;
import android.telephony.ims.RcsContactPresenceTuple;
import android.telephony.ims.RcsContactUceCapability;
import android.telephony.ims.aidl.IRcsConfigCallback;
import com.android.ims.rcs.uce.UceStatsWriter;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.imsphone.ImsNrSaModeHandler;
import com.android.internal.telephony.imsphone.ImsRttTextHandler;
import com.android.internal.telephony.metrics.RcsStats;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.telephony.Rlog;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RcsStats {
    private static final Map<String, Integer> FEATURE_TAGS;
    private static final Map<String, Integer> MESSAGE_TYPE;
    private static final HashSet<String> MMTEL_SERVICE_ID_SET;
    public static final int NONE = -1;
    private static final Map<String, Integer> NOTIFY_REASONS;
    private static final Random RANDOM = new Random();
    private static final HashSet<String> RCS_SERVICE_ID_SET;
    private static final Map<String, Integer> SERVICE_IDS;
    public static final int STATE_DENIED = 2;
    public static final int STATE_DEREGISTERED = 1;
    public static final int STATE_REGISTERED = 0;
    private static final String TAG = "RcsStats";
    private static RcsStats sInstance;
    private static final Map<Long, Integer> sSubscribeTaskIds;
    private SipMessageArray mSipMessage;
    private SipTransportSessionArray mSipTransportSession;
    private final PersistAtomsStorage mAtomsStorage = PhoneFactory.getMetricsCollector().getAtomsStorage();

    @VisibleForTesting
    protected final Map<Integer, PersistAtomsProto.ImsDedicatedBearerListenerEvent> mDedicatedBearerListenerEventMap = new HashMap();

    @VisibleForTesting
    protected final List<PersistAtomsProto.RcsAcsProvisioningStats> mRcsAcsProvisioningStatsList = new ArrayList();

    @VisibleForTesting
    protected final HashMap<Integer, RcsProvisioningCallback> mRcsProvisioningCallbackMap = new HashMap<>();
    private final List<PersistAtomsProto.ImsRegistrationFeatureTagStats> mImsRegistrationFeatureTagStatsList = new ArrayList();

    @VisibleForTesting
    protected final List<PersistAtomsProto.ImsRegistrationServiceDescStats> mImsRegistrationServiceDescStatsList = new ArrayList();
    private List<LastSipDelegateStat> mLastSipDelegateStatList = new ArrayList();
    private HashMap<Integer, SipTransportFeatureTags> mLastFeatureTagStatMap = new HashMap<>();
    private ArrayList<SipMessageArray> mSipMessageArray = new ArrayList<>();
    private ArrayList<SipTransportSessionArray> mSipTransportSessionArray = new ArrayList<>();
    private UceStatsWriterCallback mCallback = null;

    @VisibleForTesting
    protected boolean isValidCarrierId(int i) {
        return i > -1;
    }

    static {
        HashMap hashMap = new HashMap();
        FEATURE_TAGS = hashMap;
        Locale locale = Locale.ROOT;
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.msg,urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.largemsg,urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.deferred\";+g.gsma.rcs.cpm.pager-large".toLowerCase(locale), 2);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcse.im\"".toLowerCase(locale), 3);
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.session\"".toLowerCase(locale), 4);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.fthttp\"".toLowerCase(locale), 5);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.ftsms\"".toLowerCase(locale), 6);
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.gsma.callcomposer\"".toLowerCase(locale), 7);
        hashMap.put("+g.gsma.callcomposer".toLowerCase(locale), 8);
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.gsma.callunanswered\"".toLowerCase(locale), 9);
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.gsma.sharedmap\"".toLowerCase(locale), 10);
        hashMap.put("+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.gsma.sharedsketch\"".toLowerCase(locale), 11);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.geopush\"".toLowerCase(locale), 12);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.geosms\"".toLowerCase(locale), 13);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.chatbot\"".toLowerCase(locale), 14);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.chatbot.sa\"".toLowerCase(locale), 15);
        hashMap.put("+g.gsma.rcs.botversion=\"#=1\"".toLowerCase(locale), 16);
        hashMap.put("+g.gsma.rcs.isbot".toLowerCase(locale), 17);
        hashMap.put(ImsNrSaModeHandler.MMTEL_FEATURE_TAG.toLowerCase(locale), 18);
        hashMap.put("video".toLowerCase(locale), 19);
        hashMap.put("+g.3gpp.iari-ref=\"urn%3Aurn-7%3A3gpp-application.ims.iari.rcse.dp\"".toLowerCase(locale), 20);
        HashMap hashMap2 = new HashMap();
        SERVICE_IDS = hashMap2;
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.mmtel".toLowerCase(locale), 2);
        hashMap2.put("org.openmobilealliance:IM-session".toLowerCase(locale), 3);
        hashMap2.put("org.openmobilealliance:ChatSession".toLowerCase(locale), 4);
        hashMap2.put("org.openmobilealliance:File-Transfer-HTTP".toLowerCase(locale), 5);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.ftsms".toLowerCase(locale), 6);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geopush".toLowerCase(locale), 7);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geosms".toLowerCase(locale), 8);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callcomposer".toLowerCase(locale), 9);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callunanswered".toLowerCase(locale), 10);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedmap".toLowerCase(locale), 11);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedsketch".toLowerCase(locale), 12);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot".toLowerCase(locale), 13);
        hashMap2.put("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot.sa".toLowerCase(locale), 14);
        hashMap2.put("org.gsma.rcs.isbot".toLowerCase(locale), 15);
        HashMap hashMap3 = new HashMap();
        MESSAGE_TYPE = hashMap3;
        hashMap3.put("INVITE".toLowerCase(locale), 2);
        hashMap3.put("ACK".toLowerCase(locale), 3);
        hashMap3.put("OPTIONS".toLowerCase(locale), 4);
        hashMap3.put("BYE".toLowerCase(locale), 5);
        hashMap3.put("CANCEL".toLowerCase(locale), 6);
        hashMap3.put("REGISTER".toLowerCase(locale), 7);
        hashMap3.put("PRACK".toLowerCase(locale), 8);
        hashMap3.put("SUBSCRIBE".toLowerCase(locale), 9);
        hashMap3.put("NOTIFY".toLowerCase(locale), 10);
        hashMap3.put("PUBLISH".toLowerCase(locale), 11);
        hashMap3.put("INFO".toLowerCase(locale), 12);
        hashMap3.put("REFER".toLowerCase(locale), 13);
        hashMap3.put("MESSAGE".toLowerCase(locale), 14);
        hashMap3.put("UPDATE".toLowerCase(locale), 15);
        HashMap hashMap4 = new HashMap();
        NOTIFY_REASONS = hashMap4;
        hashMap4.put("deactivated", 2);
        hashMap4.put("probation", 3);
        hashMap4.put("rejected", 4);
        hashMap4.put("timeout", 5);
        hashMap4.put("giveup", 6);
        hashMap4.put("noresource", 7);
        HashSet<String> hashSet = new HashSet<>();
        RCS_SERVICE_ID_SET = hashSet;
        hashSet.add("org.openmobilealliance:IM-session");
        hashSet.add("org.openmobilealliance:ChatSession");
        hashSet.add("org.openmobilealliance:File-Transfer-HTTP");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.ftsms");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geopush");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geosms");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedmap");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedsketch");
        hashSet.add("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot");
        hashSet.add(" org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot.sa");
        hashSet.add("org.gsma.rcs.isbot");
        HashSet<String> hashSet2 = new HashSet<>();
        MMTEL_SERVICE_ID_SET = hashSet2;
        hashSet2.add("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.mmtel");
        hashSet2.add("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callcomposer");
        hashSet2.add("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callunanswered");
        sSubscribeTaskIds = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class LastSipDelegateStat {
        public PersistAtomsProto.SipDelegateStats mLastStat;
        public int mSubId;
        private Set<String> mSupportedTags;

        LastSipDelegateStat(int i, Set<String> set) {
            this.mSubId = i;
            this.mSupportedTags = set;
        }

        public void createSipDelegateStat(int i) {
            PersistAtomsProto.SipDelegateStats defaultSipDelegateStat = getDefaultSipDelegateStat(i);
            this.mLastStat = defaultSipDelegateStat;
            defaultSipDelegateStat.uptimeMillis = RcsStats.this.getWallTimeMillis();
            this.mLastStat.destroyReason = -1;
        }

        public void setSipDelegateDestroyReason(int i) {
            this.mLastStat.destroyReason = i;
        }

        public boolean isDestroyed() {
            return this.mLastStat.destroyReason > -1;
        }

        public void conclude(long j) {
            PersistAtomsProto.SipDelegateStats sipDelegateStats = this.mLastStat;
            long j2 = j - sipDelegateStats.uptimeMillis;
            if (j2 < 1000) {
                RcsStats.this.logd("concludeSipDelegateStat: discarding transient stats, duration= " + j2);
            } else {
                sipDelegateStats.uptimeMillis = j2;
                RcsStats.this.mAtomsStorage.addSipDelegateStats(RcsStats.copyOf(this.mLastStat));
            }
            this.mLastStat.uptimeMillis = j;
        }

        public boolean compare(int i, Set<String> set) {
            if (i != this.mSubId || set == null || set.isEmpty()) {
                return false;
            }
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                if (!this.mSupportedTags.contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        private PersistAtomsProto.SipDelegateStats getDefaultSipDelegateStat(int i) {
            PersistAtomsProto.SipDelegateStats sipDelegateStats = new PersistAtomsProto.SipDelegateStats();
            sipDelegateStats.dimension = RcsStats.RANDOM.nextInt();
            sipDelegateStats.carrierId = RcsStats.this.getCarrierId(i);
            sipDelegateStats.slotId = RcsStats.this.getSlotId(i);
            return sipDelegateStats;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PersistAtomsProto.SipDelegateStats copyOf(@NonNull PersistAtomsProto.SipDelegateStats sipDelegateStats) {
        PersistAtomsProto.SipDelegateStats sipDelegateStats2 = new PersistAtomsProto.SipDelegateStats();
        sipDelegateStats2.dimension = sipDelegateStats.dimension;
        sipDelegateStats2.slotId = sipDelegateStats.slotId;
        sipDelegateStats2.carrierId = sipDelegateStats.carrierId;
        sipDelegateStats2.destroyReason = sipDelegateStats.destroyReason;
        sipDelegateStats2.uptimeMillis = sipDelegateStats.uptimeMillis;
        return sipDelegateStats2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SipTransportFeatureTags {
        private HashMap<String, LastFeatureTagState> mFeatureTagMap = new HashMap<>();
        private int mSubId;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public class LastFeatureTagState {
            public int carrierId;
            public int reason;
            public int slotId;
            public int state;
            public long timeStamp;

            LastFeatureTagState(int i, int i2, int i3, int i4, long j) {
                this.carrierId = i;
                this.slotId = i2;
                this.state = i3;
                this.reason = i4;
                this.timeStamp = j;
            }

            public void update(int i, int i2, long j) {
                this.state = i;
                this.reason = i2;
                this.timeStamp = j;
            }

            public void update(long j) {
                this.timeStamp = j;
            }
        }

        SipTransportFeatureTags(int i) {
            this.mSubId = i;
        }

        public HashMap<String, LastFeatureTagState> getLastTagStates() {
            return this.mFeatureTagMap;
        }

        public synchronized void updateLastFeatureTagState(String str, int i, int i2, long j) {
            try {
                int carrierId = RcsStats.this.getCarrierId(this.mSubId);
                int slotId = RcsStats.this.getSlotId(this.mSubId);
                if (this.mFeatureTagMap.containsKey(str)) {
                    LastFeatureTagState lastFeatureTagState = this.mFeatureTagMap.get(str);
                    if (lastFeatureTagState != null) {
                        addFeatureTagStat(str, lastFeatureTagState, j);
                        lastFeatureTagState.update(i, i2, j);
                    } else {
                        create(str, carrierId, slotId, i, i2, j);
                    }
                } else {
                    create(str, carrierId, slotId, i, i2, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void conclude(long j) {
            HashMap hashMap = new HashMap();
            hashMap.putAll(this.mFeatureTagMap);
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = (String) entry.getKey();
                addFeatureTagStat(str, (LastFeatureTagState) entry.getValue(), j);
                updateTimeStamp(this.mSubId, str, j);
            }
        }

        private synchronized boolean addFeatureTagStat(@NonNull String str, @NonNull LastFeatureTagState lastFeatureTagState, long j) {
            try {
                long j2 = j - lastFeatureTagState.timeStamp;
                if (j2 >= 1000 && RcsStats.this.isValidCarrierId(lastFeatureTagState.carrierId)) {
                    PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats = new PersistAtomsProto.SipTransportFeatureTagStats();
                    int i = lastFeatureTagState.state;
                    if (i == 1) {
                        sipTransportFeatureTagStats.sipTransportDeniedReason = -1;
                        sipTransportFeatureTagStats.sipTransportDeregisteredReason = lastFeatureTagState.reason;
                    } else if (i == 2) {
                        sipTransportFeatureTagStats.sipTransportDeniedReason = lastFeatureTagState.reason;
                        sipTransportFeatureTagStats.sipTransportDeregisteredReason = -1;
                    } else {
                        sipTransportFeatureTagStats.sipTransportDeniedReason = -1;
                        sipTransportFeatureTagStats.sipTransportDeregisteredReason = -1;
                    }
                    sipTransportFeatureTagStats.carrierId = lastFeatureTagState.carrierId;
                    sipTransportFeatureTagStats.slotId = lastFeatureTagState.slotId;
                    sipTransportFeatureTagStats.associatedMillis = j2;
                    sipTransportFeatureTagStats.featureTagName = RcsStats.this.convertTagNameToValue(str);
                    RcsStats.this.mAtomsStorage.addSipTransportFeatureTagStats(sipTransportFeatureTagStats);
                    return true;
                }
                RcsStats.this.logd("conclude: discarding transient stats, duration= " + j2 + ", carrierId = " + lastFeatureTagState.carrierId);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }

        private void updateTimeStamp(int i, String str, long j) {
            HashMap<String, LastFeatureTagState> lastTagStates;
            LastFeatureTagState lastFeatureTagState;
            SipTransportFeatureTags sipTransportFeatureTags = (SipTransportFeatureTags) RcsStats.this.mLastFeatureTagStatMap.get(Integer.valueOf(i));
            if (sipTransportFeatureTags == null || (lastTagStates = sipTransportFeatureTags.getLastTagStates()) == null || !lastTagStates.containsKey(str) || (lastFeatureTagState = lastTagStates.get(str)) == null) {
                return;
            }
            lastFeatureTagState.update(j);
        }

        private LastFeatureTagState create(String str, int i, int i2, int i3, int i4, long j) {
            LastFeatureTagState lastFeatureTagState = new LastFeatureTagState(i, i2, i3, i4, j);
            this.mFeatureTagMap.put(str, lastFeatureTagState);
            return lastFeatureTagState;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class UceStatsWriterCallback implements UceStatsWriter.UceStatsCallback {
        private RcsStats mRcsStats;

        UceStatsWriterCallback(RcsStats rcsStats) {
            RcsStats.this.logd("created Callback");
            this.mRcsStats = rcsStats;
        }

        public void onImsRegistrationFeatureTagStats(int i, List<String> list, int i2) {
            this.mRcsStats.onImsRegistrationFeatureTagStats(i, list, i2);
        }

        public void onStoreCompleteImsRegistrationFeatureTagStats(int i) {
            this.mRcsStats.onStoreCompleteImsRegistrationFeatureTagStats(i);
        }

        public void onImsRegistrationServiceDescStats(int i, List<String> list, List<String> list2, int i2) {
            this.mRcsStats.onImsRegistrationServiceDescStats(i, list, list2, i2);
        }

        public void onSubscribeResponse(int i, long j, int i2) {
            if (i2 >= 200 && i2 <= 299 && !RcsStats.sSubscribeTaskIds.containsKey(Long.valueOf(j))) {
                RcsStats.sSubscribeTaskIds.put(Long.valueOf(j), 1);
            }
            this.mRcsStats.onUceEventStats(i, 2, true, 0, i2);
        }

        public void onUceEvent(int i, int i2, boolean z, int i3, int i4) {
            int i5;
            int i6 = 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    i5 = 2;
                    this.mRcsStats.onUceEventStats(i, i5, z, i3, i4);
                } else {
                    i6 = 3;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        } else {
                            i6 = 4;
                        }
                    }
                }
            }
            i5 = i6;
            this.mRcsStats.onUceEventStats(i, i5, z, i3, i4);
        }

        public void onSubscribeTerminated(int i, long j, String str) {
            if (RcsStats.sSubscribeTaskIds.containsKey(Long.valueOf(j))) {
                int intValue = ((Integer) RcsStats.sSubscribeTaskIds.get(Long.valueOf(j))).intValue();
                RcsStats.sSubscribeTaskIds.remove(Long.valueOf(j));
                if (intValue == 1) {
                    this.mRcsStats.onPresenceNotifyEvent(i, str, false, false, false, false);
                }
            }
        }

        public void onPresenceNotifyEvent(int i, long j, List<RcsContactUceCapability> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            if (RcsStats.sSubscribeTaskIds.containsKey(Long.valueOf(j))) {
                RcsStats.sSubscribeTaskIds.replace(Long.valueOf(j), 2);
            }
            Iterator<RcsContactUceCapability> it = list.iterator();
            while (it.hasNext()) {
                List<RcsContactPresenceTuple> capabilityTuples = it.next().getCapabilityTuples();
                if (capabilityTuples.isEmpty()) {
                    this.mRcsStats.onPresenceNotifyEvent(i, PhoneConfigurationManager.SSSS, true, false, false, true);
                } else {
                    boolean z = true;
                    boolean z2 = false;
                    boolean z3 = false;
                    for (RcsContactPresenceTuple rcsContactPresenceTuple : capabilityTuples) {
                        String serviceId = rcsContactPresenceTuple.getServiceId();
                        if (!RcsStats.RCS_SERVICE_ID_SET.contains(serviceId)) {
                            if (RcsStats.MMTEL_SERVICE_ID_SET.contains(serviceId)) {
                                if (!serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callcomposer") || !"1.0".equals(rcsContactPresenceTuple.getServiceVersion())) {
                                    z3 = true;
                                    z = false;
                                }
                            }
                        }
                        z2 = true;
                        z = false;
                    }
                    this.mRcsStats.onPresenceNotifyEvent(i, PhoneConfigurationManager.SSSS, true, z2, z3, z);
                }
            }
        }

        public void onStoreCompleteImsRegistrationServiceDescStats(int i) {
            this.mRcsStats.onStoreCompleteImsRegistrationServiceDescStats(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class RcsProvisioningCallback extends IRcsConfigCallback.Stub {
        private boolean mEnableSingleRegistration;
        private RcsStats mRcsStats;
        private boolean mRegistered;
        private int mSubId;

        public void onConfigurationChanged(byte[] bArr) {
        }

        public void onConfigurationReset() {
        }

        RcsProvisioningCallback(RcsStats rcsStats, int i, boolean z) {
            RcsStats.this.logd("created RcsProvisioningCallback");
            this.mRcsStats = rcsStats;
            this.mSubId = i;
            this.mEnableSingleRegistration = z;
            this.mRegistered = false;
        }

        public synchronized void setEnableSingleRegistration(boolean z) {
            this.mEnableSingleRegistration = z;
        }

        public boolean getRegistered() {
            return this.mRegistered;
        }

        public void setRegistered(boolean z) {
            this.mRegistered = z;
        }

        public void onAutoConfigurationErrorReceived(int i, String str) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.mRcsStats.onRcsAcsProvisioningStats(this.mSubId, i, 1, this.mEnableSingleRegistration);
            } finally {
                IRcsConfigCallback.Stub.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        public void onRemoved() {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.mRcsStats.onStoreCompleteRcsAcsProvisioningStats(this.mSubId);
                this.mRcsStats.removeRcsProvisioningCallback(this.mSubId);
            } finally {
                IRcsConfigCallback.Stub.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        public void onPreProvisioningReceived(byte[] bArr) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.mRcsStats.onRcsAcsProvisioningStats(this.mSubId, ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS, 3, this.mEnableSingleRegistration);
            } finally {
                IRcsConfigCallback.Stub.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SipMessageArray {
        private String mCallId;
        private int mDirection;
        private String mMethod;

        SipMessageArray(String str, int i, String str2) {
            this.mMethod = str;
            this.mCallId = str2;
            this.mDirection = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void addSipMessageStat(@NonNull int i, @NonNull String str, int i2, int i3, int i4) {
            int carrierId = RcsStats.this.getCarrierId(i);
            if (RcsStats.this.isValidCarrierId(carrierId)) {
                PersistAtomsProto.SipMessageResponse sipMessageResponse = new PersistAtomsProto.SipMessageResponse();
                sipMessageResponse.carrierId = carrierId;
                sipMessageResponse.slotId = RcsStats.this.getSlotId(i);
                sipMessageResponse.sipMessageMethod = RcsStats.this.convertMessageTypeToValue(str);
                sipMessageResponse.sipMessageResponse = i2;
                sipMessageResponse.sipMessageDirection = i3;
                sipMessageResponse.messageError = i4;
                sipMessageResponse.count = 1;
                RcsStats.this.mAtomsStorage.addSipMessageResponse(sipMessageResponse);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SipTransportSessionArray {
        private String mCallId;
        private int mDirection;
        private String mMethod;
        private int mSipResponse = 0;

        SipTransportSessionArray(String str, int i, String str2) {
            this.mMethod = str;
            this.mCallId = str2;
            this.mDirection = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void addSipTransportSessionStat(@NonNull int i, @NonNull String str, int i2, int i3, boolean z) {
            int carrierId = RcsStats.this.getCarrierId(i);
            if (RcsStats.this.isValidCarrierId(carrierId)) {
                PersistAtomsProto.SipTransportSession sipTransportSession = new PersistAtomsProto.SipTransportSession();
                sipTransportSession.carrierId = carrierId;
                sipTransportSession.slotId = RcsStats.this.getSlotId(i);
                sipTransportSession.sessionMethod = RcsStats.this.convertMessageTypeToValue(str);
                sipTransportSession.sipMessageDirection = i2;
                sipTransportSession.sipResponse = i3;
                sipTransportSession.sessionCount = 1;
                sipTransportSession.endedGracefullyCount = 1;
                sipTransportSession.isEndedGracefully = z;
                RcsStats.this.mAtomsStorage.addCompleteSipTransportSession(sipTransportSession);
            }
        }
    }

    @VisibleForTesting
    protected RcsStats() {
    }

    public static RcsStats getInstance() {
        RcsStats rcsStats;
        synchronized (RcsStats.class) {
            try {
                if (sInstance == null) {
                    Rlog.d(TAG, "RcsStats created.");
                    sInstance = new RcsStats();
                }
                rcsStats = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rcsStats;
    }

    public void registerUceCallback() {
        if (this.mCallback == null) {
            this.mCallback = new UceStatsWriterCallback(sInstance);
            Rlog.d(TAG, "UceStatsWriterCallback created.");
            UceStatsWriter.init(this.mCallback);
        }
    }

    public void onImsRegistrationFeatureTagStats(int i, List<String> list, int i2) {
        synchronized (this.mImsRegistrationFeatureTagStatsList) {
            try {
                int carrierId = getCarrierId(i);
                if (!isValidCarrierId(carrierId)) {
                    flushImsRegistrationFeatureTagStatsInvalid();
                    return;
                }
                onStoreCompleteImsRegistrationFeatureTagStats(i);
                if (list == null) {
                    Rlog.d(TAG, "featureTagNames is null or empty");
                    return;
                }
                for (String str : list) {
                    PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats = new PersistAtomsProto.ImsRegistrationFeatureTagStats();
                    imsRegistrationFeatureTagStats.carrierId = carrierId;
                    imsRegistrationFeatureTagStats.slotId = getSlotId(i);
                    imsRegistrationFeatureTagStats.featureTagName = convertTagNameToValue(str);
                    imsRegistrationFeatureTagStats.registrationTech = i2;
                    imsRegistrationFeatureTagStats.registeredMillis = getWallTimeMillis();
                    this.mImsRegistrationFeatureTagStatsList.add(imsRegistrationFeatureTagStats);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onStoreCompleteImsRegistrationFeatureTagStats(int i) {
        synchronized (this.mImsRegistrationFeatureTagStatsList) {
            try {
                int carrierId = getCarrierId(i);
                ArrayList arrayList = new ArrayList();
                long wallTimeMillis = getWallTimeMillis();
                for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats : this.mImsRegistrationFeatureTagStatsList) {
                    if (imsRegistrationFeatureTagStats.carrierId == carrierId) {
                        imsRegistrationFeatureTagStats.registeredMillis = wallTimeMillis - imsRegistrationFeatureTagStats.registeredMillis;
                        this.mAtomsStorage.addImsRegistrationFeatureTagStats(imsRegistrationFeatureTagStats);
                        arrayList.add(imsRegistrationFeatureTagStats);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mImsRegistrationFeatureTagStatsList.remove((PersistAtomsProto.ImsRegistrationFeatureTagStats) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onFlushIncompleteImsRegistrationFeatureTagStats() {
        synchronized (this.mImsRegistrationFeatureTagStatsList) {
            try {
                long wallTimeMillis = getWallTimeMillis();
                for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats : this.mImsRegistrationFeatureTagStatsList) {
                    PersistAtomsProto.ImsRegistrationFeatureTagStats copyImsRegistrationFeatureTagStats = copyImsRegistrationFeatureTagStats(imsRegistrationFeatureTagStats);
                    copyImsRegistrationFeatureTagStats.registeredMillis = wallTimeMillis - imsRegistrationFeatureTagStats.registeredMillis;
                    this.mAtomsStorage.addImsRegistrationFeatureTagStats(copyImsRegistrationFeatureTagStats);
                    imsRegistrationFeatureTagStats.registeredMillis = wallTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void onRcsClientProvisioningStats(int i, int i2) {
        int carrierId = getCarrierId(i);
        if (isValidCarrierId(carrierId)) {
            PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats = new PersistAtomsProto.RcsClientProvisioningStats();
            rcsClientProvisioningStats.carrierId = carrierId;
            rcsClientProvisioningStats.slotId = getSlotId(i);
            rcsClientProvisioningStats.event = i2;
            rcsClientProvisioningStats.count = 1;
            this.mAtomsStorage.addRcsClientProvisioningStats(rcsClientProvisioningStats);
        }
    }

    public void onRcsAcsProvisioningStats(int i, int i2, int i3, boolean z) {
        synchronized (this.mRcsAcsProvisioningStatsList) {
            try {
                int carrierId = getCarrierId(i);
                if (!isValidCarrierId(carrierId)) {
                    flushRcsAcsProvisioningStatsInvalid();
                    return;
                }
                onStoreCompleteRcsAcsProvisioningStats(i);
                PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats = new PersistAtomsProto.RcsAcsProvisioningStats();
                rcsAcsProvisioningStats.carrierId = carrierId;
                rcsAcsProvisioningStats.slotId = getSlotId(i);
                rcsAcsProvisioningStats.responseCode = i2;
                rcsAcsProvisioningStats.responseType = i3;
                rcsAcsProvisioningStats.isSingleRegistrationEnabled = z;
                rcsAcsProvisioningStats.count = 1;
                rcsAcsProvisioningStats.stateTimerMillis = getWallTimeMillis();
                this.mRcsAcsProvisioningStatsList.add(rcsAcsProvisioningStats);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onStoreCompleteRcsAcsProvisioningStats(int i) {
        synchronized (this.mRcsAcsProvisioningStatsList) {
            try {
                PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats = getRcsAcsProvisioningStats(i);
                if (rcsAcsProvisioningStats != null) {
                    rcsAcsProvisioningStats.stateTimerMillis = getWallTimeMillis() - rcsAcsProvisioningStats.stateTimerMillis;
                    this.mAtomsStorage.addRcsAcsProvisioningStats(rcsAcsProvisioningStats);
                    this.mRcsAcsProvisioningStatsList.remove(rcsAcsProvisioningStats);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onFlushIncompleteRcsAcsProvisioningStats() {
        synchronized (this.mRcsAcsProvisioningStatsList) {
            try {
                long wallTimeMillis = getWallTimeMillis();
                for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats : this.mRcsAcsProvisioningStatsList) {
                    PersistAtomsProto.RcsAcsProvisioningStats copyRcsAcsProvisioningStats = copyRcsAcsProvisioningStats(rcsAcsProvisioningStats);
                    copyRcsAcsProvisioningStats.stateTimerMillis = wallTimeMillis - copyRcsAcsProvisioningStats.stateTimerMillis;
                    this.mAtomsStorage.addRcsAcsProvisioningStats(copyRcsAcsProvisioningStats);
                    rcsAcsProvisioningStats.stateTimerMillis = wallTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void createSipDelegateStats(int i, Set<String> set) {
        if (set != null) {
            if (!set.isEmpty()) {
                getLastSipDelegateStat(i, set).createSipDelegateStat(i);
            }
        }
    }

    public synchronized void onSipDelegateStats(int i, Set<String> set, int i2) {
        if (set != null) {
            if (!set.isEmpty()) {
                getLastSipDelegateStat(i, set).setSipDelegateDestroyReason(i2);
                concludeSipDelegateStat();
            }
        }
    }

    public synchronized void onSipTransportFeatureTagStats(int i, Set<FeatureTagState> set, Set<FeatureTagState> set2, Set<String> set3) {
        try {
            long wallTimeMillis = getWallTimeMillis();
            SipTransportFeatureTags lastFeatureTags = getLastFeatureTags(i);
            if (set3 != null && !set3.isEmpty()) {
                Iterator<String> it = set3.iterator();
                while (it.hasNext()) {
                    lastFeatureTags.updateLastFeatureTagState(it.next(), 0, -1, wallTimeMillis);
                }
            }
            if (set != null && !set.isEmpty()) {
                for (FeatureTagState featureTagState : set) {
                    lastFeatureTags.updateLastFeatureTagState(featureTagState.getFeatureTag(), 2, featureTagState.getState(), wallTimeMillis);
                }
            }
            if (set2 != null && !set2.isEmpty()) {
                for (FeatureTagState featureTagState2 : set2) {
                    lastFeatureTags.updateLastFeatureTagState(featureTagState2.getFeatureTag(), 1, featureTagState2.getState(), wallTimeMillis);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void concludeSipTransportFeatureTagsStat() {
        if (this.mLastFeatureTagStatMap.isEmpty()) {
            return;
        }
        long wallTimeMillis = getWallTimeMillis();
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.mLastFeatureTagStatMap);
        for (SipTransportFeatureTags sipTransportFeatureTags : hashMap.values()) {
            if (sipTransportFeatureTags != null) {
                sipTransportFeatureTags.conclude(wallTimeMillis);
            }
        }
    }

    public synchronized void onSipMessageRequest(String str, String str2, int i) {
        SipMessageArray sipMessageArray = new SipMessageArray(str2, i, str);
        this.mSipMessage = sipMessageArray;
        this.mSipMessageArray.add(sipMessageArray);
    }

    public synchronized void invalidatedMessageResult(String str, int i, String str2, int i2, int i3) {
        try {
            if (this.mSipMessage == null) {
                this.mSipMessage = new SipMessageArray(str2, i2, str);
            }
            this.mSipMessage.addSipMessageStat(i, str2, 0, i2, i3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onSipMessageResponse(int i, final String str, int i2, int i3) {
        SipMessageArray sipMessageArray = (SipMessageArray) this.mSipMessageArray.stream().filter(new Predicate() { // from class: com.android.internal.telephony.metrics.RcsStats$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onSipMessageResponse$0;
                lambda$onSipMessageResponse$0 = RcsStats.lambda$onSipMessageResponse$0(str, (RcsStats.SipMessageArray) obj);
                return lambda$onSipMessageResponse$0;
            }
        }).findFirst().orElse(null);
        if (sipMessageArray != null) {
            this.mSipMessage.addSipMessageStat(i, sipMessageArray.mMethod, i2, sipMessageArray.mDirection, i3);
            this.mSipMessageArray.removeIf(new Predicate() { // from class: com.android.internal.telephony.metrics.RcsStats$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onSipMessageResponse$1;
                    lambda$onSipMessageResponse$1 = RcsStats.lambda$onSipMessageResponse$1(str, (RcsStats.SipMessageArray) obj);
                    return lambda$onSipMessageResponse$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onSipMessageResponse$0(String str, SipMessageArray sipMessageArray) {
        return sipMessageArray.mCallId.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onSipMessageResponse$1(String str, SipMessageArray sipMessageArray) {
        return sipMessageArray.mCallId.equals(str);
    }

    public synchronized void earlySipTransportSession(String str, String str2, int i) {
        SipTransportSessionArray sipTransportSessionArray = new SipTransportSessionArray(str, i, str2);
        this.mSipTransportSession = sipTransportSessionArray;
        this.mSipTransportSessionArray.add(sipTransportSessionArray);
    }

    public synchronized void confirmedSipTransportSession(final String str, int i) {
        SipTransportSessionArray sipTransportSessionArray = (SipTransportSessionArray) this.mSipTransportSessionArray.stream().filter(new Predicate() { // from class: com.android.internal.telephony.metrics.RcsStats$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$confirmedSipTransportSession$2;
                lambda$confirmedSipTransportSession$2 = RcsStats.lambda$confirmedSipTransportSession$2(str, (RcsStats.SipTransportSessionArray) obj);
                return lambda$confirmedSipTransportSession$2;
            }
        }).findFirst().orElse(null);
        if (sipTransportSessionArray != null) {
            sipTransportSessionArray.mSipResponse = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$confirmedSipTransportSession$2(String str, SipTransportSessionArray sipTransportSessionArray) {
        return sipTransportSessionArray.mCallId.equals(str);
    }

    public synchronized void onSipTransportSessionClosed(int i, final String str, int i2, boolean z) {
        try {
            SipTransportSessionArray sipTransportSessionArray = (SipTransportSessionArray) this.mSipTransportSessionArray.stream().filter(new Predicate() { // from class: com.android.internal.telephony.metrics.RcsStats$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onSipTransportSessionClosed$3;
                    lambda$onSipTransportSessionClosed$3 = RcsStats.lambda$onSipTransportSessionClosed$3(str, (RcsStats.SipTransportSessionArray) obj);
                    return lambda$onSipTransportSessionClosed$3;
                }
            }).findFirst().orElse(null);
            if (sipTransportSessionArray != null) {
                if (i2 != 0) {
                    sipTransportSessionArray.mSipResponse = i2;
                }
                this.mSipTransportSession.addSipTransportSessionStat(i, sipTransportSessionArray.mMethod, sipTransportSessionArray.mDirection, i2, z);
                this.mSipTransportSessionArray.removeIf(new Predicate() { // from class: com.android.internal.telephony.metrics.RcsStats$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$onSipTransportSessionClosed$4;
                        lambda$onSipTransportSessionClosed$4 = RcsStats.lambda$onSipTransportSessionClosed$4(str, (RcsStats.SipTransportSessionArray) obj);
                        return lambda$onSipTransportSessionClosed$4;
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onSipTransportSessionClosed$3(String str, SipTransportSessionArray sipTransportSessionArray) {
        return sipTransportSessionArray.mCallId.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onSipTransportSessionClosed$4(String str, SipTransportSessionArray sipTransportSessionArray) {
        return sipTransportSessionArray.mCallId.equals(str);
    }

    public synchronized void onImsDedicatedBearerListenerAdded(@NonNull int i, @NonNull int i2, @NonNull int i3, @NonNull int i4) {
        int subId = getSubId(i2);
        int carrierId = getCarrierId(subId);
        if (subId != -1 && isValidCarrierId(carrierId)) {
            if (this.mDedicatedBearerListenerEventMap.containsKey(Integer.valueOf(i))) {
                return;
            }
            PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent = new PersistAtomsProto.ImsDedicatedBearerListenerEvent();
            imsDedicatedBearerListenerEvent.carrierId = carrierId;
            imsDedicatedBearerListenerEvent.slotId = i2;
            imsDedicatedBearerListenerEvent.ratAtEnd = i3;
            imsDedicatedBearerListenerEvent.qci = i4;
            imsDedicatedBearerListenerEvent.dedicatedBearerEstablished = false;
            imsDedicatedBearerListenerEvent.eventCount = 1;
            this.mDedicatedBearerListenerEventMap.put(Integer.valueOf(i), imsDedicatedBearerListenerEvent);
        }
    }

    public synchronized void onImsDedicatedBearerListenerUpdateSession(int i, int i2, int i3, int i4, @NonNull boolean z) {
        try {
            int subId = getSubId(i2);
            int carrierId = getCarrierId(subId);
            if (subId != -1 && isValidCarrierId(carrierId)) {
                if (this.mDedicatedBearerListenerEventMap.containsKey(Integer.valueOf(i))) {
                    PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent = this.mDedicatedBearerListenerEventMap.get(Integer.valueOf(i));
                    imsDedicatedBearerListenerEvent.ratAtEnd = i3;
                    imsDedicatedBearerListenerEvent.qci = i4;
                    imsDedicatedBearerListenerEvent.dedicatedBearerEstablished = z;
                    this.mDedicatedBearerListenerEventMap.replace(Integer.valueOf(i), imsDedicatedBearerListenerEvent);
                } else {
                    PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent2 = new PersistAtomsProto.ImsDedicatedBearerListenerEvent();
                    imsDedicatedBearerListenerEvent2.carrierId = carrierId;
                    imsDedicatedBearerListenerEvent2.slotId = i2;
                    imsDedicatedBearerListenerEvent2.ratAtEnd = i3;
                    imsDedicatedBearerListenerEvent2.qci = i4;
                    imsDedicatedBearerListenerEvent2.dedicatedBearerEstablished = z;
                    imsDedicatedBearerListenerEvent2.eventCount = 1;
                    this.mDedicatedBearerListenerEventMap.put(Integer.valueOf(i), imsDedicatedBearerListenerEvent2);
                }
            }
        } finally {
        }
    }

    public synchronized void onImsDedicatedBearerListenerRemoved(@NonNull int i) {
        if (this.mDedicatedBearerListenerEventMap.containsKey(Integer.valueOf(i))) {
            this.mAtomsStorage.addImsDedicatedBearerListenerEvent(this.mDedicatedBearerListenerEventMap.get(Integer.valueOf(i)));
            this.mDedicatedBearerListenerEventMap.remove(Integer.valueOf(i));
        }
    }

    public synchronized void onImsDedicatedBearerEvent(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        int subId = getSubId(i);
        if (subId == -1) {
            return;
        }
        PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent = new PersistAtomsProto.ImsDedicatedBearerEvent();
        imsDedicatedBearerEvent.carrierId = getCarrierId(subId);
        imsDedicatedBearerEvent.slotId = getSlotId(subId);
        imsDedicatedBearerEvent.ratAtEnd = i2;
        imsDedicatedBearerEvent.qci = i3;
        imsDedicatedBearerEvent.bearerState = i4;
        imsDedicatedBearerEvent.localConnectionInfoReceived = z;
        imsDedicatedBearerEvent.remoteConnectionInfoReceived = z2;
        imsDedicatedBearerEvent.hasListeners = z3;
        imsDedicatedBearerEvent.count = 1;
        this.mAtomsStorage.addImsDedicatedBearerEvent(imsDedicatedBearerEvent);
    }

    public void onImsRegistrationServiceDescStats(int i, List<String> list, List<String> list2, int i2) {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                int carrierId = getCarrierId(i);
                if (!isValidCarrierId(carrierId)) {
                    handleImsRegistrationServiceDescStats();
                    return;
                }
                onStoreCompleteImsRegistrationServiceDescStats(i);
                if (list == null) {
                    Rlog.d(TAG, "serviceIds is null or empty");
                    return;
                }
                int i3 = 0;
                for (String str : list) {
                    PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats = new PersistAtomsProto.ImsRegistrationServiceDescStats();
                    imsRegistrationServiceDescStats.carrierId = carrierId;
                    imsRegistrationServiceDescStats.slotId = getSlotId(i);
                    imsRegistrationServiceDescStats.serviceIdName = convertServiceIdToValue(str);
                    imsRegistrationServiceDescStats.serviceIdVersion = Float.parseFloat(list2.get(i3));
                    imsRegistrationServiceDescStats.registrationTech = i2;
                    this.mImsRegistrationServiceDescStatsList.add(imsRegistrationServiceDescStats);
                    i3++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onFlushIncompleteImsRegistrationServiceDescStats() {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : this.mImsRegistrationServiceDescStatsList) {
                    PersistAtomsProto.ImsRegistrationServiceDescStats copyImsRegistrationServiceDescStats = copyImsRegistrationServiceDescStats(imsRegistrationServiceDescStats);
                    long wallTimeMillis = getWallTimeMillis();
                    copyImsRegistrationServiceDescStats.publishedMillis = wallTimeMillis - imsRegistrationServiceDescStats.publishedMillis;
                    this.mAtomsStorage.addImsRegistrationServiceDescStats(copyImsRegistrationServiceDescStats);
                    imsRegistrationServiceDescStats.publishedMillis = wallTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void onUceEventStats(int i, int i2, boolean z, int i3, int i4) {
        PersistAtomsProto.UceEventStats uceEventStats = new PersistAtomsProto.UceEventStats();
        int carrierId = getCarrierId(i);
        if (!isValidCarrierId(carrierId)) {
            handleImsRegistrationServiceDescStats();
            return;
        }
        uceEventStats.carrierId = carrierId;
        uceEventStats.slotId = getSlotId(i);
        uceEventStats.type = i2;
        uceEventStats.successful = z;
        uceEventStats.commandCode = i3;
        uceEventStats.networkResponse = i4;
        uceEventStats.count = 1;
        this.mAtomsStorage.addUceEventStats(uceEventStats);
        if (i2 == 1) {
            if (z) {
                setImsRegistrationServiceDescStatsTime(uceEventStats.carrierId);
            } else {
                deleteImsRegistrationServiceDescStats(uceEventStats.carrierId);
            }
        }
    }

    public synchronized void onPresenceNotifyEvent(int i, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent = new PersistAtomsProto.PresenceNotifyEvent();
        int carrierId = getCarrierId(i);
        if (!isValidCarrierId(carrierId)) {
            handleImsRegistrationServiceDescStats();
            return;
        }
        presenceNotifyEvent.carrierId = carrierId;
        presenceNotifyEvent.slotId = getSlotId(i);
        presenceNotifyEvent.reason = convertPresenceNotifyReason(str);
        presenceNotifyEvent.contentBodyReceived = z;
        presenceNotifyEvent.rcsCapsCount = z2 ? 1 : 0;
        presenceNotifyEvent.mmtelCapsCount = z3 ? 1 : 0;
        presenceNotifyEvent.noCapsCount = z4 ? 1 : 0;
        presenceNotifyEvent.count = 1;
        this.mAtomsStorage.addPresenceNotifyEvent(presenceNotifyEvent);
    }

    public void onStoreCompleteImsRegistrationServiceDescStats(int i) {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                int carrierId = getCarrierId(i);
                ArrayList arrayList = new ArrayList();
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : this.mImsRegistrationServiceDescStatsList) {
                    if (imsRegistrationServiceDescStats.carrierId == carrierId) {
                        imsRegistrationServiceDescStats.publishedMillis = getWallTimeMillis() - imsRegistrationServiceDescStats.publishedMillis;
                        this.mAtomsStorage.addImsRegistrationServiceDescStats(imsRegistrationServiceDescStats);
                        arrayList.add(imsRegistrationServiceDescStats);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mImsRegistrationServiceDescStatsList.remove((PersistAtomsProto.ImsRegistrationServiceDescStats) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void onGbaSuccessEvent(int i) {
        int carrierId = getCarrierId(i);
        if (isValidCarrierId(carrierId)) {
            PersistAtomsProto.GbaEvent gbaEvent = new PersistAtomsProto.GbaEvent();
            gbaEvent.carrierId = carrierId;
            gbaEvent.slotId = getSlotId(i);
            gbaEvent.successful = true;
            gbaEvent.failedReason = -1;
            gbaEvent.count = 1;
            this.mAtomsStorage.addGbaEvent(gbaEvent);
        }
    }

    public synchronized void onGbaFailureEvent(int i, int i2) {
        int carrierId = getCarrierId(i);
        if (isValidCarrierId(carrierId)) {
            PersistAtomsProto.GbaEvent gbaEvent = new PersistAtomsProto.GbaEvent();
            gbaEvent.carrierId = carrierId;
            gbaEvent.slotId = getSlotId(i);
            gbaEvent.successful = false;
            gbaEvent.failedReason = i2;
            gbaEvent.count = 1;
            this.mAtomsStorage.addGbaEvent(gbaEvent);
        }
    }

    public synchronized RcsProvisioningCallback getRcsProvisioningCallback(int i, boolean z) {
        RcsProvisioningCallback rcsProvisioningCallback = this.mRcsProvisioningCallbackMap.get(Integer.valueOf(i));
        if (rcsProvisioningCallback != null) {
            return rcsProvisioningCallback;
        }
        RcsProvisioningCallback rcsProvisioningCallback2 = new RcsProvisioningCallback(this, i, z);
        this.mRcsProvisioningCallbackMap.put(Integer.valueOf(i), rcsProvisioningCallback2);
        return rcsProvisioningCallback2;
    }

    public synchronized void setEnableSingleRegistration(int i, boolean z) {
        RcsProvisioningCallback rcsProvisioningCallback = this.mRcsProvisioningCallbackMap.get(Integer.valueOf(i));
        if (rcsProvisioningCallback != null) {
            rcsProvisioningCallback.setEnableSingleRegistration(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeRcsProvisioningCallback(int i) {
        this.mRcsProvisioningCallbackMap.remove(Integer.valueOf(i));
    }

    private PersistAtomsProto.ImsRegistrationFeatureTagStats copyImsRegistrationFeatureTagStats(PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats) {
        PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats2 = new PersistAtomsProto.ImsRegistrationFeatureTagStats();
        imsRegistrationFeatureTagStats2.carrierId = imsRegistrationFeatureTagStats.carrierId;
        imsRegistrationFeatureTagStats2.slotId = imsRegistrationFeatureTagStats.slotId;
        imsRegistrationFeatureTagStats2.featureTagName = imsRegistrationFeatureTagStats.featureTagName;
        imsRegistrationFeatureTagStats2.registrationTech = imsRegistrationFeatureTagStats.registrationTech;
        imsRegistrationFeatureTagStats2.registeredMillis = imsRegistrationFeatureTagStats.registeredMillis;
        return imsRegistrationFeatureTagStats2;
    }

    private PersistAtomsProto.RcsAcsProvisioningStats copyRcsAcsProvisioningStats(PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats) {
        PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats2 = new PersistAtomsProto.RcsAcsProvisioningStats();
        rcsAcsProvisioningStats2.carrierId = rcsAcsProvisioningStats.carrierId;
        rcsAcsProvisioningStats2.slotId = rcsAcsProvisioningStats.slotId;
        rcsAcsProvisioningStats2.responseCode = rcsAcsProvisioningStats.responseCode;
        rcsAcsProvisioningStats2.responseType = rcsAcsProvisioningStats.responseType;
        rcsAcsProvisioningStats2.isSingleRegistrationEnabled = rcsAcsProvisioningStats.isSingleRegistrationEnabled;
        rcsAcsProvisioningStats2.count = rcsAcsProvisioningStats.count;
        rcsAcsProvisioningStats2.stateTimerMillis = rcsAcsProvisioningStats.stateTimerMillis;
        return rcsAcsProvisioningStats2;
    }

    private PersistAtomsProto.ImsRegistrationServiceDescStats copyImsRegistrationServiceDescStats(PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats) {
        PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats2 = new PersistAtomsProto.ImsRegistrationServiceDescStats();
        imsRegistrationServiceDescStats2.carrierId = imsRegistrationServiceDescStats.carrierId;
        imsRegistrationServiceDescStats2.slotId = imsRegistrationServiceDescStats.slotId;
        imsRegistrationServiceDescStats2.serviceIdName = imsRegistrationServiceDescStats.serviceIdName;
        imsRegistrationServiceDescStats2.serviceIdVersion = imsRegistrationServiceDescStats.serviceIdVersion;
        imsRegistrationServiceDescStats2.registrationTech = imsRegistrationServiceDescStats.registrationTech;
        return imsRegistrationServiceDescStats2;
    }

    private void setImsRegistrationServiceDescStatsTime(int i) {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : this.mImsRegistrationServiceDescStatsList) {
                    if (imsRegistrationServiceDescStats.carrierId == i) {
                        imsRegistrationServiceDescStats.publishedMillis = getWallTimeMillis();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void deleteImsRegistrationServiceDescStats(int i) {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : this.mImsRegistrationServiceDescStatsList) {
                    if (imsRegistrationServiceDescStats.carrierId == i) {
                        arrayList.add(imsRegistrationServiceDescStats);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mImsRegistrationServiceDescStatsList.remove((PersistAtomsProto.ImsRegistrationServiceDescStats) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleImsRegistrationServiceDescStats() {
        synchronized (this.mImsRegistrationServiceDescStatsList) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : this.mImsRegistrationServiceDescStatsList) {
                    if (imsRegistrationServiceDescStats.carrierId != getCarrierId(getSubId(imsRegistrationServiceDescStats.slotId))) {
                        arrayList.add(imsRegistrationServiceDescStats);
                        if (imsRegistrationServiceDescStats.publishedMillis != 0) {
                            imsRegistrationServiceDescStats.publishedMillis = getWallTimeMillis() - imsRegistrationServiceDescStats.publishedMillis;
                            this.mAtomsStorage.addImsRegistrationServiceDescStats(imsRegistrationServiceDescStats);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mImsRegistrationServiceDescStatsList.remove((PersistAtomsProto.ImsRegistrationServiceDescStats) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private PersistAtomsProto.RcsAcsProvisioningStats getRcsAcsProvisioningStats(int i) {
        int carrierId = getCarrierId(i);
        int slotId = getSlotId(i);
        for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats : this.mRcsAcsProvisioningStatsList) {
            if (rcsAcsProvisioningStats != null && rcsAcsProvisioningStats.carrierId == carrierId && rcsAcsProvisioningStats.slotId == slotId) {
                return rcsAcsProvisioningStats;
            }
        }
        return null;
    }

    private void flushRcsAcsProvisioningStatsInvalid() {
        ArrayList<PersistAtomsProto.RcsAcsProvisioningStats> arrayList = new ArrayList();
        for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats : this.mRcsAcsProvisioningStatsList) {
            if (rcsAcsProvisioningStats.carrierId != getCarrierId(getSubId(rcsAcsProvisioningStats.slotId))) {
                arrayList.add(rcsAcsProvisioningStats);
            }
        }
        for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats2 : arrayList) {
            rcsAcsProvisioningStats2.stateTimerMillis = getWallTimeMillis() - rcsAcsProvisioningStats2.stateTimerMillis;
            this.mAtomsStorage.addRcsAcsProvisioningStats(rcsAcsProvisioningStats2);
            this.mRcsAcsProvisioningStatsList.remove(rcsAcsProvisioningStats2);
        }
        arrayList.clear();
    }

    private void flushImsRegistrationFeatureTagStatsInvalid() {
        ArrayList<PersistAtomsProto.ImsRegistrationFeatureTagStats> arrayList = new ArrayList();
        for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats : this.mImsRegistrationFeatureTagStatsList) {
            if (imsRegistrationFeatureTagStats.carrierId != getCarrierId(getSubId(imsRegistrationFeatureTagStats.slotId))) {
                arrayList.add(imsRegistrationFeatureTagStats);
            }
        }
        for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats2 : arrayList) {
            imsRegistrationFeatureTagStats2.registeredMillis = getWallTimeMillis() - imsRegistrationFeatureTagStats2.registeredMillis;
            this.mAtomsStorage.addImsRegistrationFeatureTagStats(imsRegistrationFeatureTagStats2);
            this.mImsRegistrationFeatureTagStatsList.remove(imsRegistrationFeatureTagStats2);
        }
        arrayList.clear();
    }

    private LastSipDelegateStat getLastSipDelegateStat(int i, Set<String> set) {
        LastSipDelegateStat lastSipDelegateStat;
        Iterator<LastSipDelegateStat> it = this.mLastSipDelegateStatList.iterator();
        while (true) {
            if (!it.hasNext()) {
                lastSipDelegateStat = null;
                break;
            }
            lastSipDelegateStat = it.next();
            if (lastSipDelegateStat.compare(i, set)) {
                break;
            }
        }
        if (lastSipDelegateStat != null) {
            return lastSipDelegateStat;
        }
        LastSipDelegateStat lastSipDelegateStat2 = new LastSipDelegateStat(i, set);
        this.mLastSipDelegateStatList.add(lastSipDelegateStat2);
        return lastSipDelegateStat2;
    }

    private void concludeSipDelegateStat() {
        if (this.mLastSipDelegateStatList.isEmpty()) {
            return;
        }
        long wallTimeMillis = getWallTimeMillis();
        for (LastSipDelegateStat lastSipDelegateStat : new ArrayList(this.mLastSipDelegateStatList)) {
            if (lastSipDelegateStat.isDestroyed()) {
                lastSipDelegateStat.conclude(wallTimeMillis);
                this.mLastSipDelegateStatList.remove(lastSipDelegateStat);
            }
        }
    }

    private SipTransportFeatureTags getLastFeatureTags(int i) {
        if (this.mLastFeatureTagStatMap.containsKey(Integer.valueOf(i))) {
            return this.mLastFeatureTagStatMap.get(Integer.valueOf(i));
        }
        SipTransportFeatureTags sipTransportFeatureTags = new SipTransportFeatureTags(i);
        this.mLastFeatureTagStatMap.put(Integer.valueOf(i), sipTransportFeatureTags);
        return sipTransportFeatureTags;
    }

    @VisibleForTesting
    protected int getSlotId(int i) {
        return SubscriptionManager.getPhoneId(i);
    }

    @VisibleForTesting
    protected int getCarrierId(int i) {
        Phone phone = PhoneFactory.getPhone(SubscriptionManager.getPhoneId(i));
        if (phone != null) {
            return phone.getCarrierId();
        }
        return -1;
    }

    @VisibleForTesting
    protected long getWallTimeMillis() {
        return System.currentTimeMillis();
    }

    @VisibleForTesting
    protected void logd(String str) {
        Rlog.d(TAG, str);
    }

    @VisibleForTesting
    protected int getSubId(int i) {
        return SubscriptionManager.getSubscriptionId(i);
    }

    @VisibleForTesting
    public int convertTagNameToValue(@NonNull String str) {
        return FEATURE_TAGS.getOrDefault(str.trim().toLowerCase(Locale.ROOT), 1).intValue();
    }

    @VisibleForTesting
    public int convertServiceIdToValue(@NonNull String str) {
        return SERVICE_IDS.getOrDefault(str.trim().toLowerCase(Locale.ROOT), 1).intValue();
    }

    @VisibleForTesting
    public int convertMessageTypeToValue(@NonNull String str) {
        return MESSAGE_TYPE.getOrDefault(str.trim().toLowerCase(Locale.ROOT), 1).intValue();
    }

    @VisibleForTesting
    public int convertPresenceNotifyReason(@NonNull String str) {
        return NOTIFY_REASONS.getOrDefault(str.trim().toLowerCase(Locale.ROOT), 1).intValue();
    }

    public synchronized void printAllMetrics(PrintWriter printWriter) {
        try {
            PersistAtomsStorage persistAtomsStorage = this.mAtomsStorage;
            if (persistAtomsStorage != null && persistAtomsStorage.mAtoms != null) {
                AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtomsStorage.mAtoms;
                androidUtilIndentingPrintWriter.println("RcsStats Metrics Proto: ");
                androidUtilIndentingPrintWriter.println("------------------------------------------");
                androidUtilIndentingPrintWriter.println("ImsRegistrationFeatureTagStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats : persistAtoms.imsRegistrationFeatureTagStats) {
                    androidUtilIndentingPrintWriter.println("[" + imsRegistrationFeatureTagStats.carrierId + "] [" + imsRegistrationFeatureTagStats.slotId + "] Feature Tag Name = " + imsRegistrationFeatureTagStats.featureTagName + ", Registration Tech = " + imsRegistrationFeatureTagStats.registrationTech + ", Registered Duration (ms) = " + imsRegistrationFeatureTagStats.registeredMillis);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("RcsClientProvisioningStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats : persistAtoms.rcsClientProvisioningStats) {
                    androidUtilIndentingPrintWriter.println("[" + rcsClientProvisioningStats.carrierId + "] [" + rcsClientProvisioningStats.slotId + "] Event = " + rcsClientProvisioningStats.event + ", Count = " + rcsClientProvisioningStats.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("RcsAcsProvisioningStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats : persistAtoms.rcsAcsProvisioningStats) {
                    androidUtilIndentingPrintWriter.println("[" + rcsAcsProvisioningStats.carrierId + "] [" + rcsAcsProvisioningStats.slotId + "] Response Code = " + rcsAcsProvisioningStats.responseCode + ", Response Type = " + rcsAcsProvisioningStats.responseType + ", Single Registration Enabled = " + rcsAcsProvisioningStats.isSingleRegistrationEnabled + ", Count = " + rcsAcsProvisioningStats.count + ", State Timer (ms) = " + rcsAcsProvisioningStats.stateTimerMillis);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("SipDelegateStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.SipDelegateStats sipDelegateStats : persistAtoms.sipDelegateStats) {
                    androidUtilIndentingPrintWriter.println("[" + sipDelegateStats.carrierId + "] [" + sipDelegateStats.slotId + "] [" + sipDelegateStats.dimension + "] Destroy Reason = " + sipDelegateStats.destroyReason + ", Uptime (ms) = " + sipDelegateStats.uptimeMillis);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("SipTransportFeatureTagStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats : persistAtoms.sipTransportFeatureTagStats) {
                    androidUtilIndentingPrintWriter.println("[" + sipTransportFeatureTagStats.carrierId + "] [" + sipTransportFeatureTagStats.slotId + "] Feature Tag Name = " + sipTransportFeatureTagStats.featureTagName + ", Denied Reason = " + sipTransportFeatureTagStats.sipTransportDeniedReason + ", Deregistered Reason = " + sipTransportFeatureTagStats.sipTransportDeregisteredReason + ", Associated Time (ms) = " + sipTransportFeatureTagStats.associatedMillis);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("SipMessageResponse:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.SipMessageResponse sipMessageResponse : persistAtoms.sipMessageResponse) {
                    androidUtilIndentingPrintWriter.println("[" + sipMessageResponse.carrierId + "] [" + sipMessageResponse.slotId + "] Message Method = " + sipMessageResponse.sipMessageMethod + ", Response = " + sipMessageResponse.sipMessageResponse + ", Direction = " + sipMessageResponse.sipMessageDirection + ", Error = " + sipMessageResponse.messageError + ", Count = " + sipMessageResponse.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("SipTransportSession:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.SipTransportSession sipTransportSession : persistAtoms.sipTransportSession) {
                    androidUtilIndentingPrintWriter.println("[" + sipTransportSession.carrierId + "] [" + sipTransportSession.slotId + "] Session Method = " + sipTransportSession.sessionMethod + ", Direction = " + sipTransportSession.sipMessageDirection + ", Response = " + sipTransportSession.sipResponse + ", Count = " + sipTransportSession.sessionCount + ", GraceFully Count = " + sipTransportSession.endedGracefullyCount);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("ImsDedicatedBearerListenerEvent:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent : persistAtoms.imsDedicatedBearerListenerEvent) {
                    androidUtilIndentingPrintWriter.println("[" + imsDedicatedBearerListenerEvent.carrierId + "] [" + imsDedicatedBearerListenerEvent.slotId + "] RAT = " + imsDedicatedBearerListenerEvent.ratAtEnd + ", QCI = " + imsDedicatedBearerListenerEvent.qci + ", Dedicated Bearer Established = " + imsDedicatedBearerListenerEvent.dedicatedBearerEstablished + ", Count = " + imsDedicatedBearerListenerEvent.eventCount);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("ImsDedicatedBearerEvent:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent : persistAtoms.imsDedicatedBearerEvent) {
                    androidUtilIndentingPrintWriter.println("[" + imsDedicatedBearerEvent.carrierId + "] [" + imsDedicatedBearerEvent.slotId + "] RAT = " + imsDedicatedBearerEvent.ratAtEnd + ", QCI = " + imsDedicatedBearerEvent.qci + ", Bearer State = " + imsDedicatedBearerEvent.bearerState + ", Local Connection Info = " + imsDedicatedBearerEvent.localConnectionInfoReceived + ", Remote Connection Info = " + imsDedicatedBearerEvent.remoteConnectionInfoReceived + ", Listener Existence = " + imsDedicatedBearerEvent.hasListeners + ", Count = " + imsDedicatedBearerEvent.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("ImsRegistrationServiceDescStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : persistAtoms.imsRegistrationServiceDescStats) {
                    androidUtilIndentingPrintWriter.println("[" + imsRegistrationServiceDescStats.carrierId + "] [" + imsRegistrationServiceDescStats.slotId + "] Name = " + imsRegistrationServiceDescStats.serviceIdName + ", Version = " + imsRegistrationServiceDescStats.serviceIdVersion + ", Registration Tech = " + imsRegistrationServiceDescStats.registrationTech + ", Published Time (ms) = " + imsRegistrationServiceDescStats.publishedMillis);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("UceEventStats:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.UceEventStats uceEventStats : persistAtoms.uceEventStats) {
                    androidUtilIndentingPrintWriter.println("[" + uceEventStats.carrierId + "] [" + uceEventStats.slotId + "] Type = " + uceEventStats.type + ", Successful = " + uceEventStats.successful + ", Code = " + uceEventStats.commandCode + ", Response = " + uceEventStats.networkResponse + ", Count = " + uceEventStats.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("PresenceNotifyEvent:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent : persistAtoms.presenceNotifyEvent) {
                    androidUtilIndentingPrintWriter.println("[" + presenceNotifyEvent.carrierId + "] [" + presenceNotifyEvent.slotId + "] Reason = " + presenceNotifyEvent.reason + ", Body = " + presenceNotifyEvent.contentBodyReceived + ", RCS Count = " + presenceNotifyEvent.rcsCapsCount + ", MMTEL Count = " + presenceNotifyEvent.mmtelCapsCount + ", NoCaps Count = " + presenceNotifyEvent.noCapsCount + ", Count = " + presenceNotifyEvent.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
                androidUtilIndentingPrintWriter.println("GbaEvent:");
                androidUtilIndentingPrintWriter.increaseIndent();
                for (PersistAtomsProto.GbaEvent gbaEvent : persistAtoms.gbaEvent) {
                    androidUtilIndentingPrintWriter.println("[" + gbaEvent.carrierId + "] [" + gbaEvent.slotId + "] Successful = " + gbaEvent.successful + ", Fail Reason = " + gbaEvent.failedReason + ", Count = " + gbaEvent.count);
                }
                androidUtilIndentingPrintWriter.decreaseIndent();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
