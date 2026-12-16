package com.bytedance.applog.holder;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.ILaunchObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LaunchObserverHolder implements ILaunchObserver {
    private final AppLogInstance appLogInstance;
    private final CopyOnWriteArraySet<ILaunchObserver> observers = new CopyOnWriteArraySet<>();

    public LaunchObserverHolder(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    @Override // com.bytedance.applog.ILaunchObserver
    public void onLaunch(String str, long j, boolean z) {
        Iterator<ILaunchObserver> it = this.observers.iterator();
        while (it.hasNext()) {
            try {
                ((ILaunchObserver) ZeusTransformUtils.preCheckCast(it.next(), ILaunchObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onLaunch(str, j, z);
            } catch (Throwable th) {
                this.appLogInstance.getLogger().error(Collections.singletonList("LaunchObserverHolder"), "invoke onLaunch callback failed", th, new Object[0]);
            }
        }
    }

    public void addObserver(ILaunchObserver iLaunchObserver) {
        ILaunchObserver iLaunchObserver2 = (ILaunchObserver) ZeusTransformUtils.wrapperContextForParams(iLaunchObserver, ILaunchObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLaunchObserver2 != null) {
            this.observers.add(iLaunchObserver2);
        }
    }

    public void removeObserver(ILaunchObserver iLaunchObserver) {
        ILaunchObserver iLaunchObserver2 = (ILaunchObserver) ZeusTransformUtils.wrapperContextForParams(iLaunchObserver, ILaunchObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLaunchObserver2 != null) {
            this.observers.remove(iLaunchObserver2);
        }
    }

    public int getObserverSize() {
        return this.observers.size();
    }
}
