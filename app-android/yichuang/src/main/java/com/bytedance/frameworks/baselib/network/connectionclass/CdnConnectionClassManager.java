package com.bytedance.frameworks.baselib.network.connectionclass;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CdnConnectionClassManager extends ConnectionClassManager {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class CdnConnectionClassManaagerHolder {
        public static final CdnConnectionClassManager instance = new CdnConnectionClassManager();

        private CdnConnectionClassManaagerHolder() {
        }
    }

    private CdnConnectionClassManager() {
    }

    public static CdnConnectionClassManager getInstance() {
        return CdnConnectionClassManaagerHolder.instance;
    }
}
