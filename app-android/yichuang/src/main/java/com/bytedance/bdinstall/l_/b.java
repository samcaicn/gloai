package com.bytedance.bdinstall.l_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: DataObserverInstance.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements y {
    private final CopyOnWriteArraySet<y> a = new CopyOnWriteArraySet<>();

    @Override // com.bytedance.bdinstall.y
    public void onIdLoaded(String str, String str2, String str3) {
        Iterator<y> it = this.a.iterator();
        while (it.hasNext()) {
            ((y) ZeusTransformUtils.preCheckCast(it.next(), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onIdLoaded(str, str2, str3);
        }
    }

    @Override // com.bytedance.bdinstall.y
    public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<y> it = this.a.iterator();
        while (it.hasNext()) {
            ((y) ZeusTransformUtils.preCheckCast(it.next(), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
    }

    public void a(y yVar) {
        y yVar2 = (y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (yVar2 != null) {
            this.a.add(yVar2);
        }
    }

    public void b(y yVar) {
        y yVar2 = (y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (yVar2 != null) {
            this.a.remove(yVar2);
        }
    }
}
