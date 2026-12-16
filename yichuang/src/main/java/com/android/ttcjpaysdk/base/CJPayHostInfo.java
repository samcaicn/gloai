package com.android.ttcjpaysdk.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: CJPayHostInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001aJ\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001cJ\u0006\u0010#\u001a\u00020\u0010J\u0010\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0007J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020 J\u001e\u0010)\u001a\u00020%2\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001aJ\u001e\u0010+\u001a\u00020%2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001cR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R2\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "Ljava/io/Serializable;", "()V", CJOuterPayManager.KEY_APP_ID, "", "contextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "customUa", "extraHeaderMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "fromFastPayType", "", "Ljava/lang/Integer;", "isGameNewStyle", "", "isTransCheckoutCounterActivityWhenLoading", "isUnionPayBindEnable", "()I", "setUnionPayBindEnable", "(I)V", "mScreenOrientationType", "merchantId", "needLoading", "payRequestParams", "", "riskInfoParams", "", "titleStr", "getContext", "getFontScale", "", "getRequestParams", "getRiskInfoParams", "isUnionPayEnable", "setContext", "", "context", "setFontScale", "scale", "setRequestParams", "requestParams", "setRiskInfoParams", "Companion", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayHostInfo implements Serializable {
    public static String aid;
    public static Map<String, Integer> animationResourceMap;
    public static Context applicationContext;
    public static String boeEnv;
    public static String did;
    public static String inheritTheme;
    public static String integratedHostDomain;
    public static boolean isFollowSystemTheme;
    public static boolean isUsingGecko;
    private static Map<String, String> loginTokenMap;
    public static Bitmap titleBitmap;
    public static String uid;
    public String appId;
    private transient WeakReference<Context> contextRef;
    public HashMap<String, String> extraHeaderMap;
    public boolean isGameNewStyle;
    public boolean isTransCheckoutCounterActivityWhenLoading;
    public String merchantId;
    private Map<String, String> payRequestParams;
    private Map<String, String> riskInfoParams;
    public String titleStr;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static int serverType = 1;
    public static boolean isUsingTTNet = true;
    public static String languageTypeStr = "cn";
    public static Integer screenOrientationType = 3;
    public static float fontScale = 1.0f;
    public static String channel = "";
    public String customUa = "";
    public boolean needLoading = true;
    public Integer mScreenOrientationType = 3;
    public Integer fromFastPayType = 0;
    private int isUnionPayBindEnable = 1;

    @JvmStatic
    public static final CJPayHostInfo copy(CJPayHostInfo cJPayHostInfo) {
        return INSTANCE.copy(cJPayHostInfo);
    }

    @JvmStatic
    public static final Map<String, String> getLoginToken() {
        return INSTANCE.getLoginToken();
    }

    @JvmStatic
    public static final void setLoginToken(Map<String, String> map) {
        INSTANCE.setLoginToken((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final CJPayHostInfo toBean(JSONObject jSONObject) {
        return INSTANCE.toBean(jSONObject);
    }

    @JvmStatic
    public static final JSONObject toJson(CJPayHostInfo cJPayHostInfo) {
        return INSTANCE.toJson(cJPayHostInfo);
    }

    public static final /* synthetic */ void access$setLoginTokenMap$cp(Map map) {
        loginTokenMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void access$setPayRequestParams$p(CJPayHostInfo cJPayHostInfo, Map map) {
        cJPayHostInfo.payRequestParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void access$setRiskInfoParams$p(CJPayHostInfo cJPayHostInfo, Map map) {
        cJPayHostInfo.riskInfoParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    /* renamed from: isUnionPayBindEnable, reason: from getter */
    public final int getIsUnionPayBindEnable() {
        return this.isUnionPayBindEnable;
    }

    public final void setUnionPayBindEnable(int i) {
        this.isUnionPayBindEnable = i;
    }

    /* compiled from: CJPayHostInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0016\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0007J \u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J \u0010$\u001a\u00020#2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0006H\u0002J\u0006\u0010&\u001a\u00020'J\u001e\u0010(\u001a\u00020'2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010)\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0007J\u0014\u0010*\u001a\u0004\u0018\u00010#2\b\u0010+\u001a\u0004\u0018\u00010\u001eH\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/android/ttcjpaysdk/base/CJPayHostInfo$Companion;", "", "()V", "aid", "", "animationResourceMap", "", "", "applicationContext", "Landroid/content/Context;", "boeEnv", "channel", "did", "fontScale", "", "inheritTheme", "integratedHostDomain", "isFollowSystemTheme", "", "isUsingGecko", "isUsingTTNet", "languageTypeStr", "loginTokenMap", "screenOrientationType", "Ljava/lang/Integer;", "serverType", "titleBitmap", "Landroid/graphics/Bitmap;", "uid", "copy", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "bean", "getLoginToken", "jsonToMap", "json", "Lorg/json/JSONObject;", "mapToJson", "map", "release", "", "setLoginToken", "toBean", "toJson", "hostInfo", "base-context_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final CJPayHostInfo copy(CJPayHostInfo bean) {
            HashMap<String, String> hashMap;
            Integer num;
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.merchantId = bean != null ? bean.merchantId : null;
            cJPayHostInfo.appId = bean != null ? bean.appId : null;
            cJPayHostInfo.customUa = bean != null ? bean.customUa : null;
            cJPayHostInfo.needLoading = bean != null ? bean.needLoading : true;
            cJPayHostInfo.titleStr = bean != null ? bean.titleStr : null;
            cJPayHostInfo.isTransCheckoutCounterActivityWhenLoading = bean != null ? bean.isTransCheckoutCounterActivityWhenLoading : false;
            cJPayHostInfo.mScreenOrientationType = Integer.valueOf((bean == null || (num = bean.mScreenOrientationType) == null) ? 3 : num.intValue());
            cJPayHostInfo.isGameNewStyle = bean != null ? bean.isGameNewStyle : false;
            HashMap hashMap2 = new HashMap();
            Map<String, String> requestParams = bean != null ? bean.getRequestParams() : null;
            if (!ZeusTransformUtils.instanceOf(requestParams, HashMap.class)) {
                requestParams = null;
            }
            HashMap hashMap3 = (HashMap) ZeusTransformUtils.preCheckCast(requestParams, HashMap.class, "com.byted.broadcast.lite");
            hashMap2.putAll(hashMap3 != null ? (Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite") : ak.a());
            CJPayHostInfo.access$setPayRequestParams$p(cJPayHostInfo, (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
            HashMap hashMap4 = new HashMap();
            Map<String, String> riskInfoParams = bean != null ? bean.getRiskInfoParams() : null;
            HashMap hashMap5 = (HashMap) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(riskInfoParams, HashMap.class) ? riskInfoParams : null, HashMap.class, "com.byted.broadcast.lite");
            hashMap4.putAll(hashMap5 != null ? (Map) ZeusTransformUtils.preCheckCast(hashMap5, Map.class, "com.byted.broadcast.lite") : ak.a());
            CJPayHostInfo.access$setRiskInfoParams$p(cJPayHostInfo, (Map) ZeusTransformUtils.preCheckCast(hashMap4, Map.class, "com.byted.broadcast.lite"));
            HashMap<String, String> hashMap6 = new HashMap<>();
            hashMap6.putAll((bean == null || (hashMap = bean.extraHeaderMap) == null) ? ak.a() : (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            cJPayHostInfo.extraHeaderMap = hashMap6;
            return cJPayHostInfo;
        }

        @JvmStatic
        public final CJPayHostInfo toBean(JSONObject json) {
            String optString;
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            if (json != null) {
                try {
                    optString = json.optString("merchantId");
                } catch (Exception unused) {
                }
            } else {
                optString = null;
            }
            cJPayHostInfo.merchantId = optString;
            cJPayHostInfo.appId = json != null ? json.optString(CJOuterPayManager.KEY_APP_ID) : null;
            cJPayHostInfo.customUa = json != null ? json.optString("customUa") : null;
            cJPayHostInfo.needLoading = json != null ? json.optBoolean("needLoading") : false;
            cJPayHostInfo.titleStr = json != null ? json.optString("titleStr") : null;
            cJPayHostInfo.isTransCheckoutCounterActivityWhenLoading = json != null ? json.optBoolean("isTransCheckoutCounterActivityWhenLoading") : false;
            cJPayHostInfo.mScreenOrientationType = json != null ? Integer.valueOf(json.optInt("mScreenOrientationType")) : null;
            cJPayHostInfo.isGameNewStyle = json != null ? json.optBoolean("isGameNewStyle") : false;
            CJPayHostInfo.access$setPayRequestParams$p(cJPayHostInfo, ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).jsonToMap(json != null ? json.optJSONObject("payRequestParams") : null));
            Map<String, String> jsonToMap = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).jsonToMap(json != null ? json.optJSONObject("riskInfoParams") : null);
            if (jsonToMap == null) {
                throw new u("null cannot be cast to non-null type kotlin.collections.HashMap<kotlin.String, kotlin.String?> /* = java.util.HashMap<kotlin.String, kotlin.String?> */");
            }
            CJPayHostInfo.access$setRiskInfoParams$p(cJPayHostInfo, (Map) ZeusTransformUtils.preCheckCast((HashMap) ZeusTransformUtils.preCheckCast(jsonToMap, HashMap.class, "com.byted.broadcast.lite"), Map.class, "com.byted.broadcast.lite"));
            Map<String, String> jsonToMap2 = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).jsonToMap(json != null ? json.optJSONObject("extraHeaderMap") : null);
            if (jsonToMap2 == null) {
                throw new u("null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            }
            cJPayHostInfo.extraHeaderMap = (HashMap) ZeusTransformUtils.preCheckCast(jsonToMap2, HashMap.class, "com.byted.broadcast.lite");
            cJPayHostInfo.fromFastPayType = json != null ? Integer.valueOf(json.optInt("fromFastPayType", 0)) : null;
            cJPayHostInfo.setUnionPayBindEnable(json != null ? json.optInt("isUnionPayBindEnable", 1) : 1);
            return cJPayHostInfo;
        }

        @JvmStatic
        public final JSONObject toJson(CJPayHostInfo hostInfo) {
            String str;
            JSONObject jSONObject = new JSONObject();
            if (hostInfo != null) {
                try {
                    str = hostInfo.merchantId;
                } catch (Exception unused) {
                }
            } else {
                str = null;
            }
            jSONObject.put("merchantId", str);
            jSONObject.put(CJOuterPayManager.KEY_APP_ID, hostInfo != null ? hostInfo.appId : null);
            jSONObject.put("customUa", hostInfo != null ? hostInfo.customUa : null);
            jSONObject.put("needLoading", hostInfo != null ? Boolean.valueOf(hostInfo.needLoading) : null);
            jSONObject.put("titleStr", hostInfo != null ? hostInfo.titleStr : null);
            jSONObject.put("isTransCheckoutCounterActivityWhenLoading", hostInfo != null ? Boolean.valueOf(hostInfo.isTransCheckoutCounterActivityWhenLoading) : null);
            jSONObject.put("mScreenOrientationType", hostInfo != null ? hostInfo.mScreenOrientationType : null);
            jSONObject.put("isGameNewStyle", hostInfo != null ? Boolean.valueOf(hostInfo.isGameNewStyle) : null);
            jSONObject.put("fromFastPayType", hostInfo != null ? hostInfo.fromFastPayType : null);
            jSONObject.put("payRequestParams", ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).mapToJson(hostInfo != null ? hostInfo.payRequestParams : null));
            jSONObject.put("riskInfoParams", ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).mapToJson(hostInfo != null ? hostInfo.getRiskInfoParams() : null));
            jSONObject.put("extraHeaderMap", ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).mapToJson((Map) ZeusTransformUtils.preCheckCast(hostInfo != null ? hostInfo.extraHeaderMap : null, Map.class, "com.byted.broadcast.lite")));
            jSONObject.put("isUnionPayBindEnable", hostInfo != null ? Integer.valueOf(hostInfo.getIsUnionPayBindEnable()) : null);
            return jSONObject;
        }

        private final Map<String, String> jsonToMap(JSONObject json) {
            HashMap hashMap = new HashMap();
            if (json != null) {
                Iterator<String> keys = json.keys();
                l.b(keys, "it.keys()");
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    String optString = json.optString(str);
                    if (optString == null) {
                        optString = "";
                    }
                    hashMap.put(str, optString);
                }
            }
            return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        }

        private final JSONObject mapToJson(Map<String, String> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            if (map2 == null) {
                return new JSONObject();
            }
            return new JSONObject(map2);
        }

        @JvmStatic
        public final void setLoginToken(Map<String, String> loginTokenMap) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(loginTokenMap, Map.class, "com.byted.broadcast.lite");
            if (map != null) {
                int i = 0;
                Iterator it = map.entrySet().iterator();
                String str = "";
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                    String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                    i++;
                    if (i == map.size()) {
                        str = str + str2 + '=' + str3;
                    } else {
                        str = str + str2 + '=' + str3 + ';';
                    }
                }
                CJPayHostInfo.access$setLoginTokenMap$cp(map);
            }
        }

        @JvmStatic
        public final Map<String, String> getLoginToken() {
            return CJPayHostInfo.loginTokenMap;
        }

        public final void release() {
            CJPayHostInfo.titleBitmap = (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
        }
    }

    public final Context getContext() {
        WeakReference<Context> weakReference = this.contextRef;
        if ((weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null) == null) {
            return applicationContext;
        }
        WeakReference<Context> weakReference2 = this.contextRef;
        if (weakReference2 != null) {
            return (Context) ZeusTransformUtils.preCheckCast(weakReference2.get(), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final void setContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.contextRef = new WeakReference<>(context2);
        applicationContext = context2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
    }

    public final void setFontScale(float scale) {
        fontScale = scale;
    }

    public final float getFontScale() {
        return fontScale;
    }

    public final void setRequestParams(Map<String, String> requestParams) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestParams, Map.class, "com.byted.broadcast.lite");
        if (map != null) {
            this.payRequestParams = map;
            if (map != null) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.merchantId, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map.get("merchant_id"), CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.merchantId = (String) ZeusTransformUtils.preCheckCast(map.get("merchant_id"), String.class, "com.byted.broadcast.lite");
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.appId, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map.get("app_id"), CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                this.appId = (String) ZeusTransformUtils.preCheckCast(map.get("app_id"), String.class, "com.byted.broadcast.lite");
            }
        }
    }

    public final Map<String, String> getRequestParams() {
        return this.payRequestParams;
    }

    public final void setRiskInfoParams(Map<String, String> riskInfoParams) {
        String str;
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(riskInfoParams, Map.class, "com.byted.broadcast.lite");
        this.riskInfoParams = map;
        if (map == null || (str = (String) ZeusTransformUtils.preCheckCast(map.get("channel"), String.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            str = null;
        }
        if (str != null) {
            channel = str;
        }
    }

    public final Map<String, String> getRiskInfoParams() {
        Map<String, String> basicRiskInfo = CJPayBasicUtils.getBasicRiskInfo(this.merchantId);
        Map<String, String> map = this.riskInfoParams;
        if (map != null) {
            l.b(basicRiskInfo, "basicRiskInfo");
            Iterator<Map.Entry<String, String>> it = basicRiskInfo.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                if (!map.containsKey(str)) {
                    l.b(str, "key");
                    map.put(str, str2);
                } else if (map.containsKey(str) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map.get(str), CharSequence.class, "com.byted.broadcast.lite"))) {
                    l.b(str, "key");
                    map.put(str, str2);
                }
            }
        }
        if (this.riskInfoParams == null) {
            this.riskInfoParams = basicRiskInfo;
        }
        return this.riskInfoParams;
    }

    public final boolean isUnionPayEnable() {
        return this.isUnionPayBindEnable == 1;
    }
}
