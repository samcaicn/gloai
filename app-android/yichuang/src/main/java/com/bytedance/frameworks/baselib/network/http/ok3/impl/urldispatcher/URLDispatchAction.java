package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class URLDispatchAction {
    private static final String TAG = "URLDispatchAction";
    private long mLifetimeBegin;
    private long mLifetimeEnd;
    private int mPriority;
    private long mRuleId;
    protected String mServiceName;
    private int mSetReqPriority;
    protected List<String> mHostGroup = new ArrayList();
    protected List<String> mEqualGroup = new ArrayList();
    protected List<String> mPrefixGroup = new ArrayList();
    protected List<String> mContainGroup = new ArrayList();
    protected List<String> mPatternGroup = new ArrayList();
    protected List<String> mFullUrlGroup = new ArrayList();
    private boolean mNeedRequestResultFeedBack = false;
    private List<String> mSupportedMethods = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum DispatchResultEnum {
        DISPATCH_NONE,
        DISPATCH_HIT,
        DISPATCH_DROP,
        DISPATCH_DELAY;

        public static DispatchResultEnum valueOf(String str) {
            return (DispatchResultEnum) ZeusTransformUtils.preCheckCast(Enum.valueOf(DispatchResultEnum.class, str), DispatchResultEnum.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static URLDispatchAction factory(String str, JSONObject jSONObject, int i, long j, long j2, long j3, String str2, long j4, List<String> list, int i2) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        URLDispatchAction tCTypedAction = str.equals("tc") ? new TCTypedAction() : null;
        if (str.equals("dispatch")) {
            tCTypedAction = new DispatchTypedAction();
        }
        if (tCTypedAction == null) {
            return tCTypedAction;
        }
        tCTypedAction.setPriority(i);
        tCTypedAction.setLifeCycle(j, j2);
        tCTypedAction.setRuleID(j3);
        tCTypedAction.setSupportedMethods(list2);
        tCTypedAction.setSetRequestPriority(i2);
        if (tCTypedAction.initWithActionParam(jSONObject, str2, j4)) {
            return tCTypedAction;
        }
        return null;
    }

    private boolean initWithActionParam(JSONObject jSONObject, String str, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, false);
        boolean loadActionParam = loadActionParam(jSONObject, arrayList, str, j);
        this.mNeedRequestResultFeedBack = ((Boolean) ZeusTransformUtils.preCheckCast(arrayList.get(0), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        return loadActionParam;
    }

    private boolean isActionEffective(URLRequest uRLRequest) {
        if (uRLRequest.getDispatchPriority() > this.mPriority) {
            Logger.d(TAG, "jump action: " + this.mServiceName + ", dispatchPriority: " + uRLRequest.getDispatchPriority() + ", actionPriority: " + this.mPriority);
            return false;
        }
        if (!this.mSupportedMethods.isEmpty() && !TextUtils.isEmpty(uRLRequest.getMethod()) && !this.mSupportedMethods.contains(uRLRequest.getMethod())) {
            Logger.d(TAG, "request method not support: " + uRLRequest.getMethod());
            return false;
        }
        if (this.mLifetimeBegin == 0 || this.mLifetimeEnd == 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mLifetimeBegin;
        long j2 = this.mLifetimeEnd;
        if (j < j2 && currentTimeMillis > j && currentTimeMillis < j2) {
            return true;
        }
        Logger.d(TAG, "current time is out action lifecycle");
        return false;
    }

    private void loadParamList(JSONObject jSONObject, String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString = optJSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    list2.add(optString);
                }
            }
        }
    }

    private void setLifeCycle(long j, long j2) {
        this.mLifetimeBegin = j;
        this.mLifetimeEnd = j2;
    }

    private void setPriority(int i) {
        this.mPriority = i;
    }

    private void setRuleID(long j) {
        this.mRuleId = j;
    }

    private void setSetRequestPriority(int i) {
        if (i < 0) {
            i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        this.mSetReqPriority = i;
    }

    private void setSupportedMethods(List<String> list) {
        this.mSupportedMethods = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public abstract DispatchResultEnum dispatch(String str, List<String> list);

    public abstract int getDispatchStrategyType();

    public int getPriority() {
        return this.mPriority;
    }

    public long getRuleId() {
        return this.mRuleId;
    }

    public String getServiceName() {
        return this.mServiceName;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isMatchRules(android.net.Uri r8) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction.isMatchRules(android.net.Uri):boolean");
    }

    public abstract boolean loadActionParam(JSONObject jSONObject, List<Boolean> list, String str, long j);

    public void loadMatchRules(JSONObject jSONObject) {
        loadParamList(jSONObject, "host_group", this.mHostGroup);
        loadParamList(jSONObject, "equal_group", this.mEqualGroup);
        loadParamList(jSONObject, "prefixes_group", this.mPrefixGroup);
        loadParamList(jSONObject, "contain_group", this.mContainGroup);
        loadParamList(jSONObject, "pattern_group", this.mPatternGroup);
        loadParamList(jSONObject, "full_url_group", this.mFullUrlGroup);
    }

    public boolean needRequestResultFeedBack() {
        return this.mNeedRequestResultFeedBack;
    }

    public void notifyRequestCompleted(String str, boolean z, int i) {
        if (this.mNeedRequestResultFeedBack) {
            onRequestCompleted(str, z, i);
        }
    }

    public abstract void onRequestCompleted(String str, boolean z, int i);

    public DispatchResultEnum takeAction(URLRequest uRLRequest, String str, List<String> list, List<DispatchActionInfo> list2) {
        List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!isActionEffective(uRLRequest) || TextUtils.isEmpty(str)) {
            list3.set(0, str);
            return DispatchResultEnum.DISPATCH_NONE;
        }
        DispatchResultEnum dispatch = dispatch(str, list3);
        DispatchActionInfo dispatchActionInfo = new DispatchActionInfo();
        if (dispatch != DispatchResultEnum.DISPATCH_NONE) {
            dispatchActionInfo.mActionHit = true;
            dispatchActionInfo.mRuleid = getRuleId();
            dispatchActionInfo.mPriority = getPriority();
            dispatchActionInfo.mStrategyType = getDispatchStrategyType();
            dispatchActionInfo.mServiceName = getServiceName();
            if (dispatch == DispatchResultEnum.DISPATCH_HIT) {
                dispatchActionInfo.mDispatchedUrl = (String) ZeusTransformUtils.preCheckCast(list3.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                dispatchActionInfo.mNeedFeedBack = needRequestResultFeedBack();
            }
            uRLRequest.setDispatchPriority(this.mSetReqPriority);
        }
        list4.add(dispatchActionInfo);
        return dispatch;
    }
}
