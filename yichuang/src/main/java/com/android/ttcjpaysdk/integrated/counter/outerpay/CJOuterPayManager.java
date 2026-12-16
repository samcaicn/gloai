package com.android.ttcjpaysdk.integrated.counter.outerpay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: CJOuterPayManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0011H\u0002J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001b2\u0006\u0010\u001c\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager;", "", "()V", "CJ_PAY_CURRENT_VERSION", "", "CJ_PAY_VERSION_V1", "KEY_APP_ID", "KEY_APP_NAME", "KEY_AVATAR", "KEY_NICKNAME", "KEY_PAY_INFO", "KEY_PKG_NAME", "KEY_TOKEN", "KEY_VERSION", "getFrom", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "map", "", "startCounter", "", "activity", "Landroid/app/Activity;", "data", "Landroid/net/Uri;", "hostJson", "Lorg/json/JSONObject;", "uriQueryToMap", "", "uri", "OuterType", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJOuterPayManager {
    public static final String CJ_PAY_CURRENT_VERSION = "1";
    public static final String CJ_PAY_VERSION_V1 = "1";
    public static final CJOuterPayManager INSTANCE = new CJOuterPayManager();
    public static final String KEY_APP_ID = "appId";
    public static final String KEY_APP_NAME = "appName";
    public static final String KEY_AVATAR = "avatar";
    public static final String KEY_NICKNAME = "nickName";
    public static final String KEY_PAY_INFO = "payInfo";
    public static final String KEY_PKG_NAME = "pkgName";
    public static final String KEY_TOKEN = "token";
    public static final String KEY_VERSION = "version";

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OuterType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[OuterType.TYPE_THIRD_APP.ordinal()] = 1;
            iArr[OuterType.TYPE_BROWSER.ordinal()] = 2;
            iArr[OuterType.TYPE_UNKNOWN.ordinal()] = 3;
        }
    }

    private CJOuterPayManager() {
    }

    public final void startCounter(Activity activity, Uri data, JSONObject hostJson) {
        Class cls;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || data == null) {
            return;
        }
        ShareData.hostInfo = CJPayHostInfo.INSTANCE.toBean(hostJson);
        CJOuterPayManager cJOuterPayManager = INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[cJOuterPayManager.getFrom(cJOuterPayManager.uriQueryToMap(data)).ordinal()];
        if (i == 1) {
            cls = CJDyPayCounterActivity.class;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new l();
                }
                return;
            }
            cls = CJBrowserCounterActivity.class;
        }
        Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), (Class<?>) cls);
        intent.putExtra(ICJPayIntegratedCounterService.INTENT_KEY_DATA_FROM_DY, (Parcelable) ZeusTransformUtils.preCheckCast(data, Parcelable.class, "com.byted.broadcast.lite"));
        ZeusTransformUtils.startActivity(activity2, intent, "com.byted.broadcast.lite");
        CJPayActivityUtils.executeActivityFadeInOrOutAnimation(activity2);
    }

    public final Map<String, String> uriQueryToMap(Uri uri) {
        kotlin.jvm.internal.l.d(uri, "uri");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        try {
            Iterator<String> it = uri.getQueryParameterNames().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(str, "key");
                map.put(str, uri.getQueryParameter(str));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    private final OuterType getFrom(Map<?, ?> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            if (map2.containsKey(KEY_PAY_INFO)) {
                return OuterType.TYPE_THIRD_APP;
            }
            if (map2 != null) {
                return map2.containsKey(KEY_TOKEN) ? OuterType.TYPE_BROWSER : OuterType.TYPE_UNKNOWN;
            }
            throw new u("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        throw new u("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
    }

    /* compiled from: CJOuterPayManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "", "value", "", "(Ljava/lang/String;II)V", "TYPE_THIRD_APP", "TYPE_BROWSER", "TYPE_UNKNOWN", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum OuterType {
        TYPE_THIRD_APP(1),
        TYPE_BROWSER(2),
        TYPE_UNKNOWN(-1);

        public static OuterType valueOf(String str) {
            return (OuterType) ZeusTransformUtils.preCheckCast(Enum.valueOf(OuterType.class, str), OuterType.class, "com.byted.broadcast.lite");
        }

        OuterType(int i) {
        }
    }
}
