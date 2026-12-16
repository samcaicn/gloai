package com.bytedance.applog.holder;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.ISessionObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SessionObserverHolder implements ISessionObserver {
    private final CopyOnWriteArraySet<ISessionObserver> mSessionObserver = new CopyOnWriteArraySet<>();

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionStart(long j, String str) {
        Iterator<ISessionObserver> it = this.mSessionObserver.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) ZeusTransformUtils.preCheckCast(it.next(), ISessionObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onSessionStart(j, str);
        }
    }

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionTerminate(long j, String str, JSONObject jSONObject) {
        Iterator<ISessionObserver> it = this.mSessionObserver.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) ZeusTransformUtils.preCheckCast(it.next(), ISessionObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onSessionTerminate(j, str, jSONObject);
        }
    }

    @Override // com.bytedance.applog.ISessionObserver
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        Iterator<ISessionObserver> it = this.mSessionObserver.iterator();
        while (it.hasNext()) {
            ((ISessionObserver) ZeusTransformUtils.preCheckCast(it.next(), ISessionObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onSessionBatchEvent(j, str, jSONObject);
        }
    }

    public void addSessionHook(ISessionObserver iSessionObserver) {
        ISessionObserver iSessionObserver2 = (ISessionObserver) ZeusTransformUtils.wrapperContextForParams(iSessionObserver, ISessionObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iSessionObserver2 != null) {
            this.mSessionObserver.add(iSessionObserver2);
        }
    }

    public void removeSessionHook(ISessionObserver iSessionObserver) {
        ISessionObserver iSessionObserver2 = (ISessionObserver) ZeusTransformUtils.wrapperContextForParams(iSessionObserver, ISessionObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iSessionObserver2 != null) {
            this.mSessionObserver.remove(iSessionObserver2);
        }
    }

    public int getObserverSize() {
        return this.mSessionObserver.size();
    }

    public void removeAllSessionHook() {
        this.mSessionObserver.clear();
    }
}
