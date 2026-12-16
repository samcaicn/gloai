package com.bytedance.applog.engine;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.store.Launch;
import com.bytedance.applog.store.Page;
import com.bytedance.applog.store.Terminate;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Session {
    private static final List<String> logTags = Collections.singletonList("Session");
    private static TermTrigger mTermTrigger;
    private final Engine mEngine;
    private volatile boolean mHadUi;
    private String mId;
    private Page mLastActivity;
    private String mLastDay;
    private volatile String mLastFgId;
    private Page mLastFragment;
    private long mLastPauseTs;
    private volatile long mLastPlayTs;
    private volatile long mLatestForgroundSessionTime;
    private int mPlayCount;
    private int mSessionOfDay;
    public volatile long sUserId;
    public volatile long sUidFromResp = 0;
    public volatile int sUserTypeFromResp = 0;
    public volatile int sUserIsLoginFromResp = 0;
    public volatile int sUserIsAuthFromResp = 0;
    private final AtomicLong sEventId = new AtomicLong(1000);
    private long mStartTs = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Session(Engine engine) {
        this.mEngine = engine;
        this.mLatestForgroundSessionTime = engine.getConfig().getLatestFgSessionTime();
    }

    public static String genSessionId() {
        return UUID.randomUUID().toString();
    }

    public String getId() {
        return this.mId;
    }

    public String getLastFgId() {
        return this.mLastFgId;
    }

    public long getUserId() {
        return this.sUserId;
    }

    public void setUserId(long j) {
        this.sUserId = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Bundle getPlayBundle(long j, long j2) {
        Bundle bundle;
        bundle = null;
        long j3 = this.mLastPlayTs;
        if (this.mEngine.getConfig().isPlayEnable() && isResume() && j3 > 0) {
            long j4 = j - j3;
            if (j4 > j2) {
                bundle = new Bundle();
                bundle.putInt("session_no", this.mSessionOfDay);
                int i = this.mPlayCount + 1;
                this.mPlayCount = i;
                bundle.putInt("send_times", i);
                bundle.putLong("current_duration", j4 / 1000);
                bundle.putString("session_start_time", BaseData.formatDateMS(this.mStartTs));
                this.mLastPlayTs = j;
            }
        }
        return bundle;
    }

    public boolean hadUi() {
        return this.mHadUi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isResume() {
        return hadUi() && this.mLastPauseTs == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Launch startSession(BaseData baseData, ArrayList<BaseData> arrayList, boolean z) {
        long j;
        Launch launch;
        if (baseData != null) {
            j = ZeusTransformUtils.instanceOf(baseData, TermTrigger.class) ? -1L : baseData.ts;
        } else {
            j = 0;
        }
        this.mId = genSessionId();
        if (z) {
            this.mLatestForgroundSessionTime = j;
            this.mEngine.getConfig().setLatestForgroundSessionTime(this.mLatestForgroundSessionTime);
            if (!this.mEngine.mUuidChanged && TextUtils.isEmpty(this.mLastFgId)) {
                this.mLastFgId = this.mId;
            }
        }
        this.sEventId.set(10000L);
        this.mStartTs = j;
        this.mHadUi = z;
        this.mLastPauseTs = 0L;
        this.mLastPlayTs = 0L;
        boolean z2 = true;
        if (z) {
            Calendar calendar = Calendar.getInstance();
            String str = "" + calendar.get(1) + calendar.get(2) + calendar.get(5);
            ConfigManager config = this.mEngine.getConfig();
            if (TextUtils.isEmpty(this.mLastDay)) {
                this.mLastDay = config.getLastDay();
                this.mSessionOfDay = config.getSessionOrder();
            }
            if (!str.equals(this.mLastDay)) {
                this.mLastDay = str;
                this.mSessionOfDay = 1;
            } else {
                this.mSessionOfDay++;
            }
            config.setLastDay(str, this.mSessionOfDay);
            this.mPlayCount = 0;
            this.mLastPlayTs = j;
        }
        launch = null;
        if (j != -1) {
            launch = new Launch();
            launch.setAppId(this.mEngine.getAppLog().getAppId());
            launch.sid = this.mId;
            if (this.mHadUi) {
                z2 = false;
            }
            launch.mBg = z2;
            launch.eid = nextEventId();
            launch.setTs(this.mStartTs);
            launch.verName = this.mEngine.getDm().getVersionName();
            launch.verCode = this.mEngine.getDm().getVersionCode();
            fillUserInfoAndAbSdkVersion(launch, this.sUserId);
            launch.uuid = this.mEngine.getAppLog().getUserUniqueID();
            arrayList.add(launch);
            this.mEngine.getAppLog().getLaunchObserverHolder().onLaunch(launch.sid, launch.ts, launch.mBg);
        }
        if (this.mEngine.getAppLog().getLaunchFrom() <= 0) {
            this.mEngine.getAppLog().setLaunchFrom(6);
        }
        IAppLogLogger logger = this.mEngine.getAppLog().getLogger();
        List<String> list = logTags;
        StringBuilder sb = new StringBuilder();
        sb.append("startSession, ");
        sb.append(this.mHadUi ? AppConstants.APP_FG : "bg");
        sb.append(", ");
        sb.append(this.mId);
        sb.append(", ");
        sb.append(j);
        logger.info(list, sb.toString(), new Object[0]);
        return launch;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isResumeEvent(BaseData baseData) {
        if (ZeusTransformUtils.instanceOf(baseData, Page.class)) {
            return ((Page) ZeusTransformUtils.preCheckCast(baseData, Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isResumeEvent();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean process(com.bytedance.applog.store.BaseData r13, java.util.ArrayList<com.bytedance.applog.store.BaseData> r14) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.engine.Session.process(com.bytedance.applog.store.BaseData, java.util.ArrayList):boolean");
    }

    public void fillSessionParams(BaseData baseData) {
        if (baseData != null) {
            fillUserInfoAndAbSdkVersion(baseData, this.sUserId);
            baseData.setAppId(this.mEngine.getAppLog().getAppId());
            baseData.uuid = this.mEngine.getAppLog().getUserUniqueID();
            baseData.sid = this.mId;
            baseData.eid = nextEventId();
            baseData.nt = NetworkUtils.getNetworkTypeFast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mEngine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue();
        }
    }

    public long nextEventId() {
        return this.sEventId.incrementAndGet();
    }

    public void fillUserInfoAndAbSdkVersion(BaseData baseData, long j) {
        IBDAccountCallback bDAccountCallback = this.mEngine.getAppLog().getBDAccountCallback();
        if (this.mEngine.getAppLog().getEnableEventUserId() && bDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = bDAccountCallback.getOdinUserInfo();
            if (((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > 0) {
                baseData.user_id = ((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                baseData.userIsLogin = 1;
                baseData.userIsAuth = 1;
                baseData.userType = ((Integer) ZeusTransformUtils.preCheckCast(odinUserInfo.first, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                baseData.uid = ((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            } else if (this.sUserIsLoginFromResp == 0) {
                baseData.uid = this.sUidFromResp;
                baseData.userType = this.sUserTypeFromResp;
                baseData.userIsLogin = this.sUserIsLoginFromResp;
                baseData.userIsAuth = this.sUserIsAuthFromResp;
            }
        } else {
            baseData.user_id = j;
        }
        baseData.abSdkVersion = this.mEngine.getAppLog().getAbSdkVersion(String.valueOf(baseData.user_id));
    }

    public long getLatestForgroundSessionTime() {
        return this.mLatestForgroundSessionTime;
    }

    public long getStartTs() {
        return this.mStartTs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TermTrigger extends Terminate {
        TermTrigger() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TermTrigger getTermTrigger() {
        if (mTermTrigger == null) {
            mTermTrigger = new TermTrigger();
        }
        mTermTrigger.setTs(0L);
        return mTermTrigger;
    }
}
