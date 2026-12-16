package com.bytedance.android.live.saas.middleware.applog;

import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AppLogConfig {
    private String appLogId;
    private IHostPermissionWrapper hostPermission;
    private IAppLog impl;
    private boolean isToBVersion;
    private boolean standalone;
    private boolean stopOnEnterBackground;

    public AppLogConfig() {
        this.impl = null;
        this.standalone = false;
        this.isToBVersion = false;
        this.appLogId = null;
        this.hostPermission = null;
        this.stopOnEnterBackground = false;
    }

    public AppLogConfig(IAppLog iAppLog, boolean z) {
        this((IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite"), z, false);
    }

    public AppLogConfig(IAppLog iAppLog, boolean z, boolean z2) {
        this((IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite"), z, z2, null);
    }

    public AppLogConfig(IAppLog iAppLog, boolean z, boolean z2, String str) {
        this((IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite"), z, z2, str, null);
    }

    public AppLogConfig(IAppLog iAppLog, boolean z, boolean z2, String str, IHostPermissionWrapper iHostPermissionWrapper) {
        IAppLog iAppLog2 = (IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite");
        IHostPermissionWrapper iHostPermissionWrapper2 = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
        this.impl = null;
        this.standalone = false;
        this.isToBVersion = false;
        this.appLogId = null;
        this.hostPermission = null;
        this.stopOnEnterBackground = false;
        this.impl = iAppLog2;
        this.standalone = z;
        this.isToBVersion = z2;
        this.appLogId = str;
        this.hostPermission = iHostPermissionWrapper2;
    }

    public IAppLog getImpl() {
        return this.impl;
    }

    public void setImpl(IAppLog iAppLog) {
        this.impl = (IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite");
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

    public String getAppLogId() {
        return this.appLogId;
    }

    public void setAppLogId(String str) {
        this.appLogId = str;
    }

    public IHostPermissionWrapper getHostPermission() {
        return this.hostPermission;
    }

    public void setHostPermission(IHostPermissionWrapper iHostPermissionWrapper) {
        this.hostPermission = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
    }

    public boolean isStopOnEnterBackground() {
        return this.stopOnEnterBackground;
    }

    public void setStopOnEnterBackground(boolean z) {
        this.stopOnEnterBackground = z;
    }
}
