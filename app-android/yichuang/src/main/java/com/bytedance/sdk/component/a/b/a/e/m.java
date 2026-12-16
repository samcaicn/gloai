package com.bytedance.sdk.component.a.b.a.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.List;

/* compiled from: PushObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface m {
    public static final m a = new m() { // from class: com.bytedance.sdk.component.a.b.a.e.m.1
        @Override // com.bytedance.sdk.component.a.b.a.e.m
        public void a(int i, b bVar) {
        }

        @Override // com.bytedance.sdk.component.a.b.a.e.m
        public boolean a(int i, List<c> list) {
            return true;
        }

        @Override // com.bytedance.sdk.component.a.b.a.e.m
        public boolean a(int i, List<c> list, boolean z) {
            return true;
        }

        @Override // com.bytedance.sdk.component.a.b.a.e.m
        public boolean a(int i, com.bytedance.sdk.component.a.a.e eVar, int i2, boolean z) throws IOException {
            ((com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h(i2);
            return true;
        }
    };

    void a(int i, b bVar);

    boolean a(int i, com.bytedance.sdk.component.a.a.e eVar, int i2, boolean z) throws IOException;

    boolean a(int i, List<c> list);

    boolean a(int i, List<c> list, boolean z);
}
