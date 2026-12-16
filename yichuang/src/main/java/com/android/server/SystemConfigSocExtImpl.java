package com.android.server;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class SystemConfigSocExtImpl implements ISystemConfigSocExt {
    public SystemConfigSocExtImpl(Object service) {
    }

    @Override // com.android.server.ISystemConfigSocExt
    public boolean shouldAppendPermGid(int gid) {
        return true;
    }
}
