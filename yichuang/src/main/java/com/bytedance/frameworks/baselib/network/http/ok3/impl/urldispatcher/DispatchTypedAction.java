package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DispatchTypedAction extends URLDispatchAction {
    private static final String TAG = "DispatchTypedAction";
    private DispatchStrategy mDispatchStrategy;

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public URLDispatchAction.DispatchResultEnum dispatch(String str, List<String> list) {
        DispatchStrategy dispatchStrategy;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Logger.d(TAG, "dispatch action " + this.mDispatchStrategy.getDispatchStrategyType());
        URLDispatchAction.DispatchResultEnum dispatchResultEnum = URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
        Uri parse = Uri.parse(str);
        if (parse.getHost() != null && isMatchRules(parse) && (dispatchStrategy = this.mDispatchStrategy) != null) {
            dispatchResultEnum = URLDispatchAction.DispatchResultEnum.DISPATCH_HIT;
            String targetUrl = dispatchStrategy.getTargetUrl(parse);
            if (str.equals(targetUrl)) {
                list2.set(0, str);
            } else {
                list2.set(0, targetUrl);
            }
        }
        return dispatchResultEnum;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public int getDispatchStrategyType() {
        return this.mDispatchStrategy.getDispatchStrategyType().ordinal();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public boolean loadActionParam(JSONObject jSONObject, List<Boolean> list, String str, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        loadMatchRules(jSONObject);
        String optString = jSONObject.optString("service_name");
        if (!TextUtils.isEmpty(optString)) {
            this.mServiceName = optString;
        }
        int optInt = jSONObject.optInt("dispatch_strategy");
        JSONObject optJSONObject = jSONObject.optJSONObject("strategy_info");
        if (optJSONObject == null || optInt < 1 || optInt > 5) {
            this.mDispatchStrategy = null;
            return false;
        }
        DispatchStrategy factory = DispatchStrategy.factory(DispatchStrategy.DispatchStrategyType.values()[optInt], optJSONObject, str, j, getPriority());
        this.mDispatchStrategy = factory;
        if (factory == null) {
            return false;
        }
        list2.set(0, Boolean.valueOf(factory.needRequestResultFeedback()));
        return true;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public void onRequestCompleted(String str, boolean z, int i) {
        this.mDispatchStrategy.notifyRequestResult(str, z, i);
    }
}
