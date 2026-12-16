package com.bytedance.android.openlive.utils;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostLivePlayerContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TTSDKParamService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/openlive/utils/HostLivePlayerContext;", "Lcom/bytedance/android/livehostapi/business/IHostLivePlayerContext;", "appId", "", "licenseAssetsDir", "context", "Landroid/content/Context;", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "getAppID", "getLicenseDir", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HostLivePlayerContext implements IHostLivePlayerContext {
    private final String appId;
    private final Context context;
    private final String licenseAssetsDir;

    public HostLivePlayerContext(String str, String str2, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "appId");
        l.d(str2, "licenseAssetsDir");
        l.d(context2, "context");
        this.appId = str;
        this.licenseAssetsDir = str2;
        this.context = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e.a(IHostLivePlayerContext.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: getAppID, reason: from getter */
    public String getAppId() {
        return this.appId;
    }

    /* renamed from: getLicenseDir, reason: from getter */
    public String getLicenseAssetsDir() {
        return this.licenseAssetsDir;
    }
}
