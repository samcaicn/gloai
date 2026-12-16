package com.bytedance.sdk.bridge.js;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: AbsCommonJsBridgeModule.kt */
@Deprecated(message = "")
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H'J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J\u0012\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\t\u001a\u00020\u0004H'J\b\u0010\n\u001a\u00020\u0004H'J\u001e\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000fH'¨\u0006\u0010"}, d2 = {"Lcom/bytedance/sdk/bridge/js/AbsCommonJsBridgeModule;", "", "()V", "close", "", "onPageInvisible", "bridgeContext", "Lcom/bytedance/sdk/bridge/model/IBridgeContext;", "onPageVisible", "setSwipeDisabled", "setSwipeEnabled", "setTitle", AppConstants.BUNDLE_TITLE, "", "totalParams", "Lorg/json/JSONObject;", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsCommonJsBridgeModule {
    @BridgeMethod(privilege = BridgePrivilege.PUBLIC, value = "close")
    public abstract void close();

    @BridgeMethod(privilege = BridgePrivilege.PUBLIC, value = "onPageInvisible")
    public abstract void onPageInvisible(@BridgeContext IBridgeContext iBridgeContext);

    @BridgeMethod(privilege = BridgePrivilege.PUBLIC, value = "onPageVisible")
    public abstract void onPageVisible(@BridgeContext IBridgeContext iBridgeContext);

    @BridgeMethod(privilege = BridgePrivilege.PUBLIC, value = "setSwipeDisabled")
    public abstract void setSwipeDisabled();

    @BridgeMethod(privilege = BridgePrivilege.PUBLIC, value = "setSwipeEnabled")
    public abstract void setSwipeEnabled();

    @BridgeMethod("setTitle")
    public abstract void setTitle(@BridgeParam("title") String title, @BridgeParam("__all_params__") JSONObject totalParams);
}
