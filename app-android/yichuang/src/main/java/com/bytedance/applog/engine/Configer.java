package com.bytedance.applog.engine;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.filter.AbstractEventFilter;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.applog.manager.DeviceManager;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.util.EncryptUtils;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.Level;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Configer extends BaseWorker {
    private static final List<String> logTags = Collections.singletonList("Configer");

    @Override // com.bytedance.applog.engine.BaseWorker
    public String getName() {
        return "configer";
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public boolean needNet() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Configer(Engine engine) {
        super(engine, engine.getConfig().getConfigTs());
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long nextInterval() {
        return this.mEngine.getConfig().getConfigInterval();
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long[] getRetryIntervals() {
        return RETRY_SAME;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public boolean doWork(int i) throws JSONException {
        if (this.mStartTime == 0) {
            this.mStartTime = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        getAppLog().getLogger().debug(logTags, getName() + " start doWork curTs=" + currentTimeMillis, new Object[0]);
        DeviceManager dm = this.mEngine.getDm();
        if (dm.isValidDidAndIid()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Api.KEY_MAGIC, Api.MSG_MAGIC);
            jSONObject.put(Api.KEY_HEADER, dm.getCopiedHeader());
            jSONObject.put(Api.KEY_GEN_TIME, System.currentTimeMillis());
            ConfigManager config = this.mEngine.getConfig();
            getAppLog().getApi().fillKeyIvForEncryptResp(jSONObject, false);
            JSONObject config2 = getAppLog().getApi().config(Api.filterQuery(getAppLog().addNetCommonParams((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mEngine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.mEngine.getUriConfig().getSettingUri(), true, Level.L1), EncryptUtils.KEYS_CONFIG_QUERY), jSONObject);
            if (getAppLog().getDataObserverHolder() != null) {
                getAppLog().getDataObserverHolder().onRemoteConfigGet(!Utils.jsonEquals(config2, config.getConfig()), config2);
            }
            if (config2 != null) {
                if (this.mStartTime != 0) {
                    getAppLog().getMonitor().recordTime(MonitorKey.config, MonitorState.total_success, System.currentTimeMillis() - this.mStartTime);
                    this.mStartTime = 0L;
                }
                getAppLog().getMonitor().recordTime(MonitorKey.config, MonitorState.success, System.currentTimeMillis() - currentTimeMillis);
                config.setConfig(config2);
                if (this.mEngine.getConfig().getInitConfig().isEventFilterEnable()) {
                    this.mEngine.setEventFilter(AbstractEventFilter.parseFilterFromServer(this.mEngine.getAppLog(), AppLogHelper.getInstanceSpName(this.mEngine.getAppLog(), AbstractEventFilter.SP_FILTER_NAME), config2));
                }
                return true;
            }
        } else {
            getAppLog().getMonitor().record(MonitorKey.config, MonitorState.f_device_none);
        }
        return false;
    }
}
