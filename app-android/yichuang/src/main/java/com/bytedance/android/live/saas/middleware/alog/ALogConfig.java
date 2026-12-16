package com.bytedance.android.live.saas.middleware.alog;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ALogConfig {
    private ILogProtocol aLogService;
    private boolean initEnable;
    private boolean isDebug;
    private boolean isToBVersion;
    private boolean standalone;

    public ALogConfig(ILogProtocol iLogProtocol, boolean z) {
        this((ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite"), z, false);
    }

    public ALogConfig(ILogProtocol iLogProtocol, boolean z, boolean z2) {
        this((ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite"), z, false, z2);
    }

    public ALogConfig(ILogProtocol iLogProtocol, boolean z, boolean z2, boolean z3) {
        this((ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite"), z, z3, z2, true);
    }

    public ALogConfig(ILogProtocol iLogProtocol, boolean z, boolean z2, boolean z3, boolean z4) {
        ILogProtocol iLogProtocol2 = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite");
        this.standalone = true;
        this.isToBVersion = false;
        this.isDebug = false;
        this.initEnable = true;
        this.aLogService = iLogProtocol2;
        this.standalone = z;
        this.isToBVersion = z2;
        this.isDebug = z3;
        this.initEnable = z4;
    }

    public ILogProtocol getALogService() {
        return this.aLogService;
    }

    public void setALogService(ILogProtocol iLogProtocol) {
        this.aLogService = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite");
    }

    public boolean getStandalone() {
        return this.standalone;
    }

    public void setStandalone(boolean z) {
        this.standalone = z;
    }

    public boolean isToBVersion() {
        return this.isToBVersion;
    }

    public void setToBVersion(boolean z) {
        this.isToBVersion = z;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public void setDebug(boolean z) {
        this.isDebug = z;
    }

    public boolean isInitEnable() {
        return this.initEnable;
    }

    public void setInitEnable(boolean z) {
        this.initEnable = z;
    }
}
