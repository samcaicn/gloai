package com.facebook.drawee.backends.pipeline.info;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ForwardingImageOriginListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    private final List<b> a;

    public a(b... bVarArr) {
        ArrayList arrayList = new ArrayList(bVarArr.length);
        this.a = arrayList;
        Collections.addAll(arrayList, bVarArr);
    }

    public synchronized void a(b bVar) {
        this.a.add((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public synchronized void b(b bVar) {
        this.a.remove((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.backends.pipeline.info.b
    public synchronized void a(String str, int i, boolean z) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar != null) {
                try {
                    bVar.a(str, i, z);
                } catch (Exception e) {
                    com.facebook.common.d.a.b("ForwardingImageOriginListener", "InternalListener exception in onImageLoaded", e);
                }
            }
        }
    }
}
