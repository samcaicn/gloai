package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TCTypedAction extends URLDispatchAction {
    private static final String TAG = "TCTypedAction";
    private String mHostReplace;
    private String mPathReplace;
    private String mReplaceValue;
    private String mSchemeReplace;
    private String mUrlContain;
    private boolean mIsDrop = false;
    private int mPossibility = 100;
    private boolean mIsInvalid = false;

    private boolean canReplceScheme(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        return ((str.equals(HttpHost.DEFAULT_SCHEME_NAME) || str.equals("https")) && (str2.equals(HttpHost.DEFAULT_SCHEME_NAME) || str2.equals("https"))) || ((str.equals("ws") || str.equals("wss")) && (str2.equals("ws") || str2.equals("wss")));
    }

    private boolean isPossibilityHit() {
        int i = this.mPossibility;
        if (i >= 100) {
            return true;
        }
        if (i <= 0) {
            return false;
        }
        if (new Random().nextInt(100) < this.mPossibility) {
            return true;
        }
        Logger.d(TAG, "tc drop action was probabilistic discard");
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public URLDispatchAction.DispatchResultEnum dispatch(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = TAG;
        Logger.d(str2, "tc action");
        boolean z = this.mIsInvalid;
        list2.set(0, str);
        if (z) {
            return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
        }
        Uri parse = Uri.parse(str);
        if (this.mIsDrop) {
            Logger.d(str2, "drop action");
            if (!isPossibilityHit() || !isMatchRules(parse)) {
                return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
            }
            list2.set(0, "");
            return URLDispatchAction.DispatchResultEnum.DISPATCH_DROP;
        }
        if (this.mHostReplace.isEmpty() && this.mSchemeReplace.isEmpty() && this.mPathReplace.isEmpty()) {
            Logger.d(str2, "tc full url change");
            if (this.mFullUrlGroup.size() != 1) {
                return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
            }
            if (!this.mUrlContain.isEmpty() && parse.getPath() != null && !parse.getPath().contains(this.mUrlContain)) {
                return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
            }
            String replaceAll = !TextUtils.isEmpty(this.mReplaceValue) ? str.replaceAll((String) ZeusTransformUtils.preCheckCast(this.mFullUrlGroup.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.mReplaceValue) : str;
            if (replaceAll.equals(str)) {
                return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
            }
            list2.set(0, replaceAll);
            return URLDispatchAction.DispatchResultEnum.DISPATCH_HIT;
        }
        if (!isMatchRules(parse)) {
            return URLDispatchAction.DispatchResultEnum.DISPATCH_NONE;
        }
        if (parse.getScheme() != null && canReplceScheme(parse.getScheme(), this.mSchemeReplace)) {
            str = str.replaceFirst(parse.getScheme(), this.mSchemeReplace);
        }
        if (parse.getHost() != null && !TextUtils.isEmpty(this.mHostReplace)) {
            str = str.replaceFirst(parse.getHost(), this.mHostReplace);
        }
        if (parse.getPath() != null && !TextUtils.isEmpty(this.mPathReplace)) {
            str = str.replaceFirst(parse.getPath(), this.mPathReplace);
        }
        list2.set(0, str);
        return URLDispatchAction.DispatchResultEnum.DISPATCH_HIT;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public int getDispatchStrategyType() {
        return -1;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public boolean loadActionParam(JSONObject jSONObject, List<Boolean> list, String str, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        loadMatchRules(jSONObject);
        this.mServiceName = jSONObject.optString("service_name");
        this.mSchemeReplace = jSONObject.optString("scheme_replace");
        this.mHostReplace = jSONObject.optString("host_replace");
        this.mPathReplace = jSONObject.optString("path_replace");
        this.mUrlContain = jSONObject.optString("url_contain");
        this.mReplaceValue = jSONObject.optString("replace");
        this.mIsDrop = jSONObject.optInt("drop") == 1;
        int optInt = jSONObject.optInt("possibility", 100);
        if (optInt >= 0 && optInt <= 100) {
            this.mPossibility = optInt;
        }
        if ((this.mEqualGroup.isEmpty() && this.mPrefixGroup.isEmpty() && this.mContainGroup.isEmpty() && this.mPatternGroup.isEmpty() && this.mFullUrlGroup.isEmpty()) || (!this.mIsDrop && this.mSchemeReplace.isEmpty() && this.mHostReplace.isEmpty() && this.mPathReplace.isEmpty() && this.mReplaceValue.isEmpty())) {
            this.mIsInvalid = true;
        }
        list2.set(0, false);
        return true;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction
    public void onRequestCompleted(String str, boolean z, int i) {
    }
}
