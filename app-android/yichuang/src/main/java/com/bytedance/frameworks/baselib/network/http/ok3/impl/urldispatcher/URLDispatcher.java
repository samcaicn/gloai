package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatchAction;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class URLDispatcher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "URLDispatcher";
    private static final String TNC_SP_NAME = "ttnet_tnc_config";
    private static volatile URLDispatcher mInstance;
    private static AtomicBoolean mLocalConfigLoaded = new AtomicBoolean(false);
    private String mTncAbTest;
    private String mTncEtag;
    private AtomicBoolean mDispatcherEnabled = new AtomicBoolean(true);
    private AtomicLong mDispatchActionEpoch = new AtomicLong(0);
    private List<URLDispatchAction> mDispatchActions = new ArrayList();
    private AtomicInteger mTncUpdateSource = new AtomicInteger(0);
    private AtomicLong mTncUpdateTime = new AtomicLong(0);
    private ConcurrentMap<String, String> mHostReplaceMap = new ConcurrentHashMap();
    private final ReentrantReadWriteLock mDispatchActionslock = new ReentrantReadWriteLock();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ActionComparator implements Comparator<URLDispatchAction> {
        ActionComparator() {
        }

        /* renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(URLDispatchAction uRLDispatchAction, URLDispatchAction uRLDispatchAction2) {
            return uRLDispatchAction.getPriority() - uRLDispatchAction2.getPriority();
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(URLDispatchAction uRLDispatchAction, URLDispatchAction uRLDispatchAction2) {
            return compare2((URLDispatchAction) ZeusTransformUtils.preCheckCast(uRLDispatchAction, URLDispatchAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (URLDispatchAction) ZeusTransformUtils.preCheckCast(uRLDispatchAction2, URLDispatchAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private DispatchResult doDispatch(URLRequest uRLRequest) {
        String originUrl = uRLRequest.getOriginUrl();
        DispatchResult dispatchResult = new DispatchResult();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0, originUrl);
        this.mDispatchActionslock.readLock().lock();
        Iterator<URLDispatchAction> it = this.mDispatchActions.iterator();
        String str = originUrl;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            URLDispatchAction uRLDispatchAction = (URLDispatchAction) ZeusTransformUtils.preCheckCast(it.next(), URLDispatchAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = TAG;
            Logger.d(str2, "action url = " + arrayList2);
            Logger.d(str2, "current action priority is " + uRLDispatchAction.getPriority());
            URLDispatchAction.DispatchResultEnum takeAction = uRLDispatchAction.takeAction(uRLRequest, str, arrayList2, arrayList);
            String str3 = (String) ZeusTransformUtils.preCheckCast(arrayList2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (takeAction == URLDispatchAction.DispatchResultEnum.DISPATCH_DROP) {
                Logger.d(str2, "the url has been dropped by urldispatcher, skip follow-up actions");
                break;
            }
            str = str3;
        }
        String str4 = (String) ZeusTransformUtils.preCheckCast(arrayList2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mDispatchActionslock.readLock().unlock();
        ArrayList arrayList3 = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("origin_url", originUrl);
            jSONObject.put("dispatched_url", str4);
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                DispatchActionInfo dispatchActionInfo = (DispatchActionInfo) ZeusTransformUtils.preCheckCast(it2.next(), DispatchActionInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (dispatchActionInfo.mActionHit) {
                    JSONObject jSONObject2 = new JSONObject();
                    arrayList3.add(Long.valueOf(dispatchActionInfo.mRuleid));
                    jSONObject2.put("rule_id", dispatchActionInfo.mRuleid);
                    jSONObject2.put("service_name", dispatchActionInfo.mServiceName);
                    jSONObject2.put("priority", dispatchActionInfo.mPriority);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("action_info_list", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("dispatch", jSONObject);
            new JSONObject().put("dispatchersdk", jSONObject3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        dispatchResult.mActionRuleIdList = arrayList3;
        dispatchResult.mDispatchedURL = str4;
        dispatchResult.mDispatchActionChain = arrayList;
        return dispatchResult;
    }

    public static URLDispatcher inst() {
        if (mInstance == null) {
            synchronized (URLDispatcher.class) {
                if (mInstance == null) {
                    mInstance = new URLDispatcher();
                }
            }
        }
        return mInstance;
    }

    private void parseAction(JSONObject jSONObject) {
        int optInt;
        JSONObject optJSONObject;
        long j;
        String optString = jSONObject.optString("action");
        if (TextUtils.isEmpty(optString) || (optInt = jSONObject.optInt("act_priority", -1)) < 0 || (optJSONObject = jSONObject.optJSONObject("param")) == null) {
            return;
        }
        String optString2 = jSONObject.optString("lifecycle");
        long j2 = 0;
        if (TextUtils.isEmpty(optString2)) {
            j = 0;
        } else {
            String[] split = optString2.split("~", 2);
            j2 = parseUTCTimeToLocal(split[0]);
            j = parseUTCTimeToLocal(split[1]);
        }
        long optInt2 = jSONObject.optInt("rule_id");
        String optString3 = jSONObject.optString("sign");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("request_method");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString4 = optJSONArray.optString(i);
                if (!TextUtils.isEmpty(optString4)) {
                    arrayList.add(optString4);
                }
            }
        }
        URLDispatchAction factory = URLDispatchAction.factory(optString, optJSONObject, optInt, j2, j, optInt2, optString3, this.mDispatchActionEpoch.get(), arrayList, jSONObject.optInt("set_req_priority", optInt));
        if (factory != null) {
            this.mDispatchActions.add(factory);
        }
    }

    private long parseUTCTimeToLocal(String str) {
        Logger.d(TAG, "utcTime " + str);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            Date parse = simpleDateFormat.parse(str);
            if (parse != null) {
                return parse.getTime();
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    public DispatchResult getDispatchResultForUrl(URLRequest uRLRequest) {
        String str;
        String str2 = TAG;
        Logger.d(str2, "getDispatchResultForUrl: " + uRLRequest.getOriginUrl());
        if (!UrlUtils.isValidUrl(uRLRequest.getOriginUrl())) {
            str = "illegal url";
        } else {
            if (this.mDispatcherEnabled.get()) {
                return doDispatch(uRLRequest);
            }
            str = "dispatch is unabled by tnc";
        }
        Logger.d(str2, str);
        return null;
    }

    public long getEpoch() {
        return this.mDispatchActionEpoch.get();
    }

    public ConcurrentMap<String, String> getHostReplaceMap() {
        return this.mHostReplaceMap;
    }

    public String getTncAbTest() {
        return this.mTncAbTest;
    }

    public String getTncEtag() {
        return this.mTncEtag;
    }

    public int getTncUpdateSource() {
        return this.mTncUpdateSource.get();
    }

    public long getTncUpdateTime() {
        return this.mTncUpdateTime.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String handleHostMapping(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Led
            java.lang.String r0 = "/network/get_network"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Led
            java.lang.String r0 = "/get_domains/v5"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Led
            java.lang.String r0 = "/ies/speed"
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L20
            goto Led
        L20:
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L31
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r1.getProtocol()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r1.getHost()     // Catch: java.lang.Throwable -> L2f
            goto L36
        L2f:
            r1 = move-exception
            goto L33
        L31:
            r1 = move-exception
            r2 = r0
        L33:
            r1.printStackTrace()
        L36:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto Led
            java.lang.String r1 = "http"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            java.lang.String r1 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Led
        L4c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L54
            goto Led
        L54:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String> r1 = r6.mHostReplaceMap
            if (r1 == 0) goto Ld1
            boolean r1 = r1.containsKey(r0)
            if (r1 != 0) goto L5f
            goto Ld1
        L5f:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String> r1 = r6.mHostReplaceMap
            java.lang.Object r1 = r1.get(r0)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L76
            return r7
        L76:
            java.lang.String r3 = com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher.TAG
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "handleHostMapping, match, origin: "
            r4.append(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.bytedance.common.utility.Logger.d(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r5 = "://"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            boolean r2 = r7.startsWith(r0)
            if (r2 == 0) goto Lbc
            java.lang.String r7 = r7.replaceFirst(r0, r1)
        Lbc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "handleHostMapping, target: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.bytedance.common.utility.Logger.d(r3, r0)
            return r7
        Ld1:
            boolean r1 = com.bytedance.common.utility.Logger.debug()
            if (r1 == 0) goto Led
            java.lang.String r1 = com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "handleHostMapping, nomatch: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.bytedance.common.utility.Logger.d(r1, r0)
        Led:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher.handleHostMapping(java.lang.String):java.lang.String");
    }

    public boolean isDispatchActionsEmpty() {
        return this.mDispatchActions.isEmpty();
    }

    public void loadLocalConfig(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ProcessUtils.isMainProcessByProcessFlag(context2) || mLocalConfigLoaded.get()) {
            return;
        }
        SharedPreferences sharedPreferences = context2.getSharedPreferences(TNC_SP_NAME, 0);
        String string = sharedPreferences.getString("tnc_config_str", null);
        String string2 = sharedPreferences.getString("ttnet_tnc_etag", null);
        String string3 = sharedPreferences.getString("ttnet_tnc_abtest", null);
        try {
            if (!TextUtils.isEmpty(string)) {
                inst().onServerConfigChanged(new JSONObject(string), 0, string2, string3, System.currentTimeMillis());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        mLocalConfigLoaded.set(true);
    }

    public void onServerConfigChanged(JSONObject jSONObject, int i, String str, String str2, long j) {
        String str3 = TAG;
        Logger.d(str3, "URLDispatcher::onServerConfigChanged, tnc source is " + i + "etag is " + str);
        this.mTncUpdateSource.set(i);
        this.mTncEtag = str;
        this.mTncAbTest = str2;
        this.mTncUpdateTime.set(j);
        int optInt = jSONObject.optInt("ttnet_url_dispatcher_enabled", -1);
        if (optInt >= 0) {
            this.mDispatcherEnabled.set(optInt == 1);
        }
        long optInt2 = jSONObject.optInt("ttnet_dispatch_actions_epoch", -1);
        if (optInt2 == this.mDispatchActionEpoch.get()) {
            Logger.d(str3, "dispatch action epoch not changed");
            return;
        }
        this.mDispatchActionEpoch.set(optInt2);
        JSONArray optJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
        if (optJSONArray == null) {
            return;
        }
        try {
            this.mDispatchActionslock.writeLock().lock();
            this.mDispatchActions.clear();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    parseAction(optJSONObject);
                }
            }
            if (!this.mDispatchActions.isEmpty()) {
                Collections.sort(this.mDispatchActions, new ActionComparator());
            }
        } finally {
            this.mDispatchActionslock.writeLock().unlock();
            Logger.d(TAG, "parse actions completed, actions size is " + this.mDispatchActions.size());
        }
    }
}
