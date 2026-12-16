package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.tools.pbadapter.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExternalMessageInject implements IExternalMessageInject {
    private static ExternalMessageInject mInstance;
    HashMap<String, Class<? extends ExternalBaseMessage>> externalMessage = new HashMap<>();
    HashMap<Class, b> externalMessageDecoder = new HashMap<>();

    private ExternalMessageInject() {
    }

    public static ExternalMessageInject getInstance() {
        if (mInstance == null) {
            synchronized (ExternalMessageInject.class) {
                if (mInstance == null) {
                    mInstance = new ExternalMessageInject();
                }
            }
        }
        return mInstance;
    }

    public Class<? extends ExternalBaseMessage> getMessageClass(String str) {
        return (Class) ZeusTransformUtils.preCheckCast(this.externalMessage.get(str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public b getDecoder(Class cls) {
        return (b) ZeusTransformUtils.preCheckCast(this.externalMessageDecoder.get(cls), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalMessageInject
    public void injectMessageDecoder(Map<Class, b> map) {
        this.externalMessageDecoder.putAll((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalMessageInject
    public void injectAllMessageClz(Map<String, Class<? extends ExternalBaseMessage>> map) {
        this.externalMessage.putAll((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
