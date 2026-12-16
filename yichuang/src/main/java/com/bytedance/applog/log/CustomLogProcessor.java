package com.bytedance.applog.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ad;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CustomLogProcessor implements ILogProcessor {
    private final ad logger;

    public CustomLogProcessor(ad adVar) {
        this.logger = (ad) ZeusTransformUtils.wrapperContextForParams(adVar, ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.applog.log.ILogProcessor
    public void onLog(LogInfo logInfo) {
        if (this.logger != null) {
            int level = logInfo.getLevel();
            if (level == 1) {
                this.logger.d(logInfo.toMessage(), logInfo.getThrowable());
                return;
            }
            if (level == 2) {
                this.logger.i(logInfo.toMessage(), logInfo.getThrowable());
                return;
            }
            if (level == 3) {
                this.logger.w(logInfo.toMessage(), logInfo.getThrowable());
            } else if (level != 4) {
                this.logger.v(logInfo.toMessage(), logInfo.getThrowable());
            } else {
                this.logger.e(logInfo.toMessage(), logInfo.getThrowable());
            }
        }
    }
}
