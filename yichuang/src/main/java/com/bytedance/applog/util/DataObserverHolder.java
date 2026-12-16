package com.bytedance.applog.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.IDataObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DataObserverHolder implements IDataObserver {
    private final CopyOnWriteArraySet<IDataObserver> mDataObserver = new CopyOnWriteArraySet<>();

    @Override // com.bytedance.applog.IDataObserver
    public void onIdLoaded(String str, String str2, String str3) {
        Iterator<IDataObserver> it = this.mDataObserver.iterator();
        while (it.hasNext()) {
            ((IDataObserver) ZeusTransformUtils.preCheckCast(it.next(), IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onIdLoaded(str, str2, str3);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<IDataObserver> it = this.mDataObserver.iterator();
        while (it.hasNext()) {
            ((IDataObserver) ZeusTransformUtils.preCheckCast(it.next(), IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<IDataObserver> it = this.mDataObserver.iterator();
        while (it.hasNext()) {
            ((IDataObserver) ZeusTransformUtils.preCheckCast(it.next(), IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRemoteConfigGet(z, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<IDataObserver> it = this.mDataObserver.iterator();
        while (it.hasNext()) {
            ((IDataObserver) ZeusTransformUtils.preCheckCast(it.next(), IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRemoteAbConfigGet(z, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onAbVidsChange(String str, String str2) {
        Iterator<IDataObserver> it = this.mDataObserver.iterator();
        while (it.hasNext()) {
            ((IDataObserver) ZeusTransformUtils.preCheckCast(it.next(), IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onAbVidsChange(str, str2);
        }
    }

    public void addDataObserver(IDataObserver iDataObserver) {
        IDataObserver iDataObserver2 = (IDataObserver) ZeusTransformUtils.wrapperContextForParams(iDataObserver, IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iDataObserver2 != null) {
            this.mDataObserver.add(iDataObserver2);
        }
    }

    public void removeDataObserver(IDataObserver iDataObserver) {
        IDataObserver iDataObserver2 = (IDataObserver) ZeusTransformUtils.wrapperContextForParams(iDataObserver, IDataObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iDataObserver2 != null) {
            this.mDataObserver.remove(iDataObserver2);
        }
    }

    public void removeAllDataObserver() {
        this.mDataObserver.clear();
    }
}
