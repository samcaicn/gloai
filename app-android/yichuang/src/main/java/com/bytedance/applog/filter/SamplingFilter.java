package com.bytedance.applog.filter;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.engine.Engine;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.sampling.AbsSamplingUser;
import com.bytedance.applog.sampling.EventSampling;
import com.bytedance.applog.sampling.EventSamplingLoader;
import com.bytedance.applog.sampling.SamplingUser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SamplingFilter implements IEventFilter {
    public static final String KEY_SP_NAME = "sampling_list";
    public static boolean perfOptSwitch = true;
    private volatile AbsSamplingUser cachedUser = null;
    private final Engine engine;
    private final EventSampling eventSampling;

    public static void setPerfOptSwitch(boolean z) {
        perfOptSwitch = z;
    }

    public SamplingFilter(final Engine engine, final EventSampling eventSampling) {
        this.engine = engine;
        this.eventSampling = eventSampling;
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("sampling_config", new EventBus.DataFetcher() { // from class: com.bytedance.applog.filter.SamplingFilter.1
            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appId", engine.getAppLog().getAppId());
                    jSONObject.put(MetadataParser.ParserState.START_CONFIG, eventSampling.getConfigJson());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public EventSampling getEventSampling() {
        return this.eventSampling;
    }

    public int getSamplingVersion() {
        return this.eventSampling.getSamplingVersion();
    }

    @Override // com.bytedance.applog.filter.IEventFilter
    public boolean filterAndDiscardEvent(MonitorKey monitorKey, String str, String str2) {
        if (!MonitorKey.event_v3.equals(monitorKey) && !MonitorKey.log_data.equals(monitorKey)) {
            return false;
        }
        boolean isHitSamplingDropString = this.eventSampling.isHitSamplingDropString(buildSamplingUser(), str, str2);
        if (isHitSamplingDropString) {
            this.engine.getAppLog().getMonitor().record(monitorKey, MonitorState.f_sampling);
            this.engine.getAppLog().getMonitor().recordCustomState(MonitorKey.sampling_event, str);
        }
        return isHitSamplingDropString;
    }

    @Override // com.bytedance.applog.filter.IEventFilter
    public boolean noFilter() {
        return !this.eventSampling.hasStrategy();
    }

    public boolean isHitSamplingDrop(String str, JSONObject jSONObject) {
        return this.eventSampling.isHitSamplingDrop(buildSamplingUser(), str, jSONObject);
    }

    public static SamplingFilter parseEventSamplingFromLocal(Engine engine, String str) {
        return new SamplingFilter(engine, EventSamplingLoader.parseEventSamplingFromLocal((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(engine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str));
    }

    public static SamplingFilter parseEventSamplingFromServer(Engine engine, JSONObject jSONObject, SamplingFilter samplingFilter, String str) {
        return new SamplingFilter(engine, EventSamplingLoader.parseEventSamplingFromJson((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(engine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, jSONObject, samplingFilter.getEventSampling()));
    }

    private AbsSamplingUser buildSamplingUser() {
        if (perfOptSwitch) {
            if (this.cachedUser != null) {
                return this.cachedUser;
            }
            this.cachedUser = new AbsSamplingUser() { // from class: com.bytedance.applog.filter.SamplingFilter.2
                @Override // com.bytedance.applog.sampling.AbsSamplingUser
                public String getAppIdCallback() {
                    return SamplingFilter.this.engine.getAppLog().getAppId();
                }

                @Override // com.bytedance.applog.sampling.AbsSamplingUser
                public String getDeviceIdCallback() {
                    return SamplingFilter.this.engine.getAppLog().getDid();
                }

                @Override // com.bytedance.applog.sampling.AbsSamplingUser
                public String getUserUniqueIdCallback() {
                    return SamplingFilter.this.engine.getAppLog().getUserUniqueID();
                }

                @Override // com.bytedance.applog.sampling.AbsSamplingUser
                public String getUserIdCallback() {
                    IBDAccountCallback bDAccountCallback = SamplingFilter.this.engine.getAppLog().getBDAccountCallback();
                    if (bDAccountCallback == null) {
                        return String.valueOf(SamplingFilter.this.engine.getSession().sUserId);
                    }
                    Pair<Integer, Long> odinUserInfo = bDAccountCallback.getOdinUserInfo();
                    if (((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() <= 0) {
                        if (SamplingFilter.this.engine.getSession().sUserIsLoginFromResp == 0) {
                            return String.valueOf(SamplingFilter.this.engine.getSession().sUidFromResp);
                        }
                        return null;
                    }
                    return String.valueOf(odinUserInfo.second);
                }

                @Override // com.bytedance.applog.sampling.AbsSamplingUser
                public String getUserTypeCallback() {
                    IBDAccountCallback bDAccountCallback = SamplingFilter.this.engine.getAppLog().getBDAccountCallback();
                    if (bDAccountCallback == null) {
                        return null;
                    }
                    Pair<Integer, Long> odinUserInfo = bDAccountCallback.getOdinUserInfo();
                    if (((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() <= 0) {
                        if (SamplingFilter.this.engine.getSession().sUserIsLoginFromResp == 0) {
                            return String.valueOf(SamplingFilter.this.engine.getSession().sUidFromResp);
                        }
                        return null;
                    }
                    return String.valueOf(odinUserInfo.first);
                }
            };
            return this.cachedUser;
        }
        SamplingUser samplingUser = new SamplingUser(this.engine.getAppLog().getAid(), this.engine.getAppLog().getDid(), this.engine.getAppLog().getUserUniqueID());
        IBDAccountCallback bDAccountCallback = this.engine.getAppLog().getBDAccountCallback();
        if (bDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = bDAccountCallback.getOdinUserInfo();
            if (((Long) ZeusTransformUtils.preCheckCast(odinUserInfo.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > 0) {
                samplingUser.setUserId(String.valueOf(odinUserInfo.second));
                samplingUser.setUserType(String.valueOf(odinUserInfo.first));
            } else if (this.engine.getSession().sUserIsLoginFromResp == 0) {
                samplingUser.setUserId(String.valueOf(this.engine.getSession().sUidFromResp));
                samplingUser.setUserType(String.valueOf(this.engine.getSession().sUidFromResp));
            }
        } else {
            samplingUser.setUserId(String.valueOf(this.engine.getSession().sUserId));
        }
        return samplingUser;
    }
}
