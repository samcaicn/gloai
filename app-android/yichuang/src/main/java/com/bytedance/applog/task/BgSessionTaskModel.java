package com.bytedance.applog.task;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.manager.DeviceManager;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.store.DbStore;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.store.Terminate;
import com.bytedance.applog.util.SensitiveUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BgSessionTaskModel {
    private static final String KEY_TASK_SESSION = "key_task_session";
    private static final List<String> logTags = Collections.singletonList("BgSessionTaskModel");
    private final AppLogInstance appLogInstance;
    private final Context context;
    private final DbStore dbStore;
    private final DeviceManager deviceManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BgSessionTaskModel(AppLogInstance appLogInstance, DbStore dbStore, DeviceManager deviceManager) {
        this.dbStore = dbStore;
        this.deviceManager = deviceManager;
        this.appLogInstance = appLogInstance;
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        init();
    }

    public void init() {
        TeaThread.getInst().ensureTeaThreadLite(new Runnable() { // from class: com.bytedance.applog.task.BgSessionTaskModel.1
            @Override // java.lang.Runnable
            public void run() {
                TaskSession savedTaskSessionInSp = BgSessionTaskModel.this.getSavedTaskSessionInSp();
                if (savedTaskSessionInSp != null) {
                    BgSessionTaskModel.this.saveTaskSessionToDb(savedTaskSessionInSp);
                }
                BgSessionTaskModel.this.clearSessionSp();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TaskSession getSavedTaskSessionInSp() {
        return TaskSession.fromString(this.context.getSharedPreferences(getSpName(), 0).getString(KEY_TASK_SESSION, ""));
    }

    public void saveTaskSessionToDb(TaskSession taskSession) {
        saveTaskSession(taskSession);
    }

    public void saveTaskSessionToSp(TaskSession taskSession) {
        if (taskSession == null) {
            return;
        }
        this.appLogInstance.getLogger().debug(logTags, "[Task] saveTaskSessionToSp : {}", taskSession);
        saveTaskSessionToSp(taskSession.toJsonString());
    }

    private void saveTaskSessionToSp(String str) {
        if (str == null) {
            str = "";
        }
        try {
            SharedPreferences.Editor edit = this.context.getSharedPreferences(getSpName(), 0).edit();
            edit.putString(KEY_TASK_SESSION, str);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public void clearSessionSp() {
        this.appLogInstance.getLogger().debug(logTags, "[Task] clear task session sp", new Object[0]);
        saveTaskSessionToSp("");
    }

    private String getSpName() {
        if (this.appLogInstance.getInitConfig() != null) {
            return this.appLogInstance.getInitConfig().getSpName();
        }
        return "applog_task@" + this.appLogInstance.getAppId();
    }

    private void saveTaskSession(TaskSession taskSession) {
        if (taskSession == null) {
            return;
        }
        try {
            Terminate terminate = new Terminate();
            this.appLogInstance.fillSessionParams(terminate);
            terminate.ts = taskSession.getStartTime();
            terminate.sid = taskSession.getSessionId();
            terminate.bgSession = 1;
            if (taskSession.hasFrontSession()) {
                terminate.fromSessionId = taskSession.getFrontSessionId();
            }
            if (taskSession.hasEndSession()) {
                terminate.toSessionId = taskSession.getEndSessionId();
            }
            terminate.duration = taskSession.getDuration();
            terminate.stopTs = taskSession.getLatestEndTime();
            terminate.sessionType = Integer.valueOf(taskSession.getSessionType());
            if (this.deviceManager.isValidDidAndIid()) {
                JSONObject transferHeader = SensitiveUtils.transferHeader(this.deviceManager.getCopiedHeader());
                if (this.deviceManager.isValidDidAndIid(transferHeader)) {
                    IHeaderCustomTimelyCallback headerCustomCallback = this.appLogInstance.getHeaderCustomCallback();
                    if (headerCustomCallback != null) {
                        headerCustomCallback.updateHeader(transferHeader);
                    }
                    this.appLogInstance.getLogger().debug(logTags, "[Task] save task session to db : {}", taskSession);
                    Pack pack = new Pack();
                    pack.setData(this.appLogInstance.getAppId(), transferHeader, null, terminate, null, new JSONArray[]{null, null, null}, new long[]{-1, -1, -1}, null, null, 9);
                    this.dbStore.saveAndDeleteDataFromPack(pack, true, null, null);
                    return;
                }
                this.appLogInstance.getMonitor().record(MonitorKey.pack, MonitorState.f_device_none);
                return;
            }
            this.appLogInstance.getMonitor().record(MonitorKey.pack, MonitorState.f_device_none);
        } catch (Throwable th) {
            this.appLogInstance.getLogger().error(logTags, "[Task] Save task session failed", th, new Object[0]);
        }
    }
}
