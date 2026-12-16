package com.android.ttcjpaysdk.base.service;

import com.android.ttcjpaysdk.base.service.api.CJPayServiceAPI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayServiceManager {
    private static CJPayServiceManager instance;
    private Map<Class, ICJPayService> mServices = new HashMap();

    private CJPayServiceManager() {
    }

    public static CJPayServiceManager getInstance() {
        if (instance == null) {
            synchronized (CJPayServiceManager.class) {
                if (instance == null) {
                    instance = new CJPayServiceManager();
                }
            }
        }
        return instance;
    }

    public <T extends ICJPayService> T getIService(Class cls) {
        return (T) ZeusTransformUtils.preCheckCast(CJPayServiceAPI.getCJPayService(this.mServices, cls), ICJPayService.class, "com.byted.broadcast.lite");
    }

    private ICJPayService createService(String str) {
        try {
            return (ICJPayService) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName(str, "com.byted.broadcast.lite").newInstance(), ICJPayService.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            return null;
        }
    }
}
