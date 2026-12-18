package com.bytedance.sdk.open.aweme.init;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.f.d_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DouYinSdkContext {
    private static volatile DouYinSdkContext INSTANCE;
    private Context mContext = ZeusTransformUtils.wrapperContext((Object) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private String clientKey = null;
    private boolean isBoe = false;
    private boolean isPpe = false;
    private String boeProd = null;
    private String ppeProd = null;
    private boolean useClientTicket = false;
    private boolean useAccessTicket = false;
    private boolean isDebug = false;

    private DouYinSdkContext() {
    }

    public static DouYinSdkContext inst() {
        if (INSTANCE == null) {
            synchronized (DouYinSdkContext.class) {
                if (INSTANCE == null) {
                    INSTANCE = new DouYinSdkContext();
                }
            }
        }
        return INSTANCE;
    }

    public String getBoeProd() {
        return this.boeProd;
    }

    public String getClientKey() {
        return this.clientKey;
    }

    public Context getContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        throw new RuntimeException("please init config");
    }

    public String getPpeProd() {
        return this.ppeProd;
    }

    public boolean isBoe() {
        return this.isBoe;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isPpe() {
        return this.isPpe;
    }

    public boolean isUseAccessTicket() {
        return this.useAccessTicket;
    }

    public boolean isUseClientTicket() {
        return this.useClientTicket;
    }

    public void setBoe(boolean z) {
        this.isBoe = z;
    }

    public void setBoeProd(String str) {
        this.boeProd = str;
    }

    public void setClientKey(String str) {
        this.clientKey = str;
    }

    public void setContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public void setDebug(boolean z) {
        this.isDebug = z;
    }

    public void setPpe(boolean z) {
        this.isPpe = z;
    }

    public void setPpeProd(String str) {
        this.ppeProd = str;
    }

    public void setUseAccessTicket(boolean z) {
        this.useAccessTicket = z;
        d.b("DouYinSdkContext", "setUseAccessTicket=" + z);
    }

    public void setUseClientTicket(boolean z) {
        this.useClientTicket = z;
        d.b("DouYinSdkContext", "setUseClientTicket=" + z);
    }
}
