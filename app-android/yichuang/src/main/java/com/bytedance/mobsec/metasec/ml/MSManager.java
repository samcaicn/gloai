package com.bytedance.mobsec.metasec.ml;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import ms.bd.c.d2;
import ms.bd.c.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MSManager implements d2.a {
    private final d2.a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MSManager(d2.a aVar) {
        this.a = (d2.a) ZeusTransformUtils.wrapperContextForParams(aVar, d2.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<String, String> frameSign(String str, int i) {
        return this.a.frameSign(str, i);
    }

    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        return this.a.getFeatureHash(str, bArr);
    }

    public Map<String, String> getReportRaw(String str, int i, Map<String, String> map) {
        return this.a.getReportRaw(str, i, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public String getToken() {
        return this.a.getToken();
    }

    public void postEventMessage(MSManagerUtils.MSBusinessHelper mSBusinessHelper) {
        this.a.postEventMessage(mSBusinessHelper);
    }

    public void report(String str) {
        String b = n.a().b();
        if (!TextUtils.isEmpty(b)) {
            this.a.setMsSettingConfig(b);
        }
        this.a.report(str);
    }

    public void setBDDeviceID(String str) {
        this.a.setBDDeviceID(str);
    }

    public void setCollectMode(int i) {
        this.a.setCollectMode(i);
    }

    public void setDeviceID(String str) {
        this.a.setDeviceID(str);
    }

    public void setInstallID(String str) {
        this.a.setInstallID(str);
    }

    public void setMsSettingConfig(String str) {
        this.a.setMsSettingConfig(str);
    }

    public void setSessionID(String str) {
        this.a.setSessionID(str);
    }
}
