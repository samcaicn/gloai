package com.bytedance.android.openlive.wrapper;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.DefaultHostPermissionWrapper;
import com.bytedance.android.live.base.api.DefaultHostWebViewParam;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.base.api.PartnerExtra;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livehostapi.wrap.AbsHostAction;
import com.bytedance.android.livehostapi.wrap.AbsHostShare;
import com.bytedance.android.livehostapi.wrap.AbsHostWallet;
import com.bytedance.android.liveplugin.api.DefaultHostActionParam;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openlive.LiveContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveHostParamWrapper extends LiveContext {
    private AbsHostAction hostAction;
    private ILiveHostContextParamWrapper param;

    @Override // com.bytedance.android.openlive.LiveContext
    public IHostAccountAuth getAccountAuth() {
        return null;
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public Class<?> getHostActivity(int i) {
        return null;
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public boolean getNeedInitNetwork() {
        return true;
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public PartnerExtra getPartnerExtra() {
        return null;
    }

    public LiveHostParamWrapper(ILiveHostContextParamWrapper iLiveHostContextParamWrapper) {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper2 = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.param = iLiveHostContextParamWrapper2;
        e.a(IHostPermissionWrapper.class, iLiveHostContextParamWrapper2.getHostPermission() != null ? iLiveHostContextParamWrapper2.getHostPermission() : new DefaultHostPermissionWrapper());
        e.a(ILiveDouPlusService.class, new LiveDouPlusWrapper(iLiveHostContextParamWrapper2.getHostAction()));
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getAid */
    public int get$localAid() {
        return this.param.getAid();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getAppName() {
        return this.param.getAppName();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getChannel */
    public String get$localChannel() {
        return this.param.getChannel();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getContext */
    public Context get$localContext() {
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.param.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getVersion() {
        return this.param.getVersion();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getVersionCode */
    public int get$localVersionCode() {
        return this.param.getVersionCode();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public MethodChannelServiceWrapper provideMethodChannel() {
        return this.param.provideMethodChannel();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: injectAccount */
    public IHostTokenInjectionAuthWrapper get$localAuth() {
        return this.param.injectAccount();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getAppIcon */
    public int get$localAppIcon() {
        return this.param.getAppIcon();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getDebug */
    public boolean get$localDebug() {
        return this.param.getDebug();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: isBoe */
    public boolean get$localIsBoe() {
        return this.param.isBoe();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getMsSDKAppId() {
        return this.param.getGeneralAppId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getTtSDKAppId */
    public String get$localTtSDKAppId() {
        return this.param.getTtSDKAppId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getTtSDKCertAssetsPath */
    public String get$localTtSDKCertAssetsPath() {
        return this.param.getTtSDKCertAssetsPath();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getHostAction, reason: collision with other method in class and merged with bridge method [inline-methods] */
    public AbsHostAction get$localAction() {
        if (this.hostAction == null) {
            this.hostAction = new LiveHostActionWrapper(new DefaultHostActionParam());
        }
        return this.hostAction;
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public AbsHostShare getShare() {
        return new AbsHostShare();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getUserId() {
        return this.param.provideUserIdGetter().getUserId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getNativeLibraryDir() {
        if (!TextUtils.isEmpty(this.param.getNativeLibraryDir())) {
            return this.param.getNativeLibraryDir();
        }
        return super.getNativeLibraryDir();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public JSONObject getParamsExtraSettings() {
        return this.param.getParamsExtraSettings();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public Map<String, String> getInitExtra() {
        return this.param.getHostInitExtra();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public AbsHostWallet getWallet() {
        return new LiveHostWalletWrapper(this.param);
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public IHostWebView getWebView() {
        return new LiveHostWebViewWrapper(new DefaultHostWebViewParam());
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getGeneralAppId */
    public String get$localGeneralAppId() {
        return this.param.getGeneralAppId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public boolean getRunInLiveProcess() {
        return this.param.getRunInLiveProcess();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getClientKey() {
        return this.param.getClientKey();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getNpthAppId() {
        return this.param.getGeneralAppId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getPartner */
    public String get$localPartner() {
        return this.param.getPartner();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    /* renamed from: getPartnerSecret */
    public String get$localPartnerSecret() {
        return this.param.getPartnerSecret();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getEcHostAppId() {
        return this.param.getECHostAppId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getGameId() {
        return this.param.getGameId();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public String getGameName() {
        return this.param.getGameName();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public Map<String, String> getFeParamsExtra() {
        return this.param.getFEParamsExtra();
    }

    @Override // com.bytedance.android.openlive.LiveContext
    public IHostPermissionWrapper getHostPermission() {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper = this.param;
        if (iLiveHostContextParamWrapper != null && iLiveHostContextParamWrapper.getHostPermission() != null) {
            return this.param.getHostPermission();
        }
        return super.getHostPermission();
    }
}
