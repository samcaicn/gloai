package com.bytedance.android.openlive;

import android.text.TextUtils;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.live.base.api.IOuterLiveRoomServiceWrapper;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URI;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.SubscriberMethod;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenLiveBackdoor {
    public static String getLiveArgsJsonStr() {
        return "";
    }

    public static void tryAdaptEventBus(final String str, final String str2) {
        EventBus.builder().addIndex(new SubscriberInfoIndex() { // from class: com.bytedance.android.openlive.-$$Lambda$OpenLiveBackdoor$vealjmC3WAFh9iybAw3Bb4mPu8I
            public final SubscriberInfo getSubscriberInfo(Class cls) {
                return OpenLiveBackdoor.lambda$tryAdaptEventBus$0(str, str2, cls);
            }
        }).installDefaultEventBus();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SubscriberInfo lambda$tryAdaptEventBus$0(String str, String str2, Class cls) {
        if (cls.getName().contains(str) || cls.getName().contains(str2)) {
            return new SubscriberInfo() { // from class: com.bytedance.android.openlive.OpenLiveBackdoor.1
                public Class<?> getSubscriberClass() {
                    return null;
                }

                public SubscriberMethod[] getSubscriberMethods() {
                    return new SubscriberMethod[0];
                }

                public SubscriberInfo getSuperSubscriberInfo() {
                    return null;
                }

                public boolean shouldCheckSuperclass() {
                    return false;
                }
            };
        }
        return null;
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        try {
            BDLiveSdk.appLog().onEventV3(str, jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setPpeValue(String str) {
        ar.a = str;
    }

    public static void setBoeValue(final String str) {
        if (TextUtils.isEmpty(str) || !TextUtils.isEmpty(ar.a)) {
            return;
        }
        RetrofitUtils.addInterceptor(new Interceptor() { // from class: com.bytedance.android.openlive.-$$Lambda$OpenLiveBackdoor$dfMLWGGKXUwv05vMXC91MJBiEE0
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) {
                return OpenLiveBackdoor.lambda$setBoeValue$1(str, chain);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SsResponse lambda$setBoeValue$1(String str, Interceptor.Chain chain) throws Exception {
        String str2;
        Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Request request = chain2.request();
        URI create = URI.create(request.getUrl());
        String host = create.getHost();
        String scheme = create.getScheme();
        if ("https".equals(scheme)) {
            scheme = HttpHost.DEFAULT_SCHEME_NAME;
        }
        String str3 = scheme;
        if (host.contains("webcast-open.byted.org")) {
            str2 = "webcast-open.douyin.com.boe-gateway.byted.org";
        } else {
            str2 = host + ".boe-gateway.byted.org";
        }
        URI createURI = URIUtils.createURI(str3, str2, create.getPort(), create.getRawPath(), create.getRawQuery(), create.getRawFragment());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Header("X-TT-ENV", str));
        arrayList.addAll(request.getHeaders());
        return chain2.proceed(request.newBuilder().url(createURI.toString()).headers(arrayList).method(request.getMethod(), request.getBody()).build());
    }

    public static IOuterLiveRoomServiceWrapper getOuterLiveRoomService() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.getOuterLiveRoomService();
        }
        return null;
    }

    public static IOuterBroadcastServiceWrapper getOuterBroadcastService() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.getOuterBroadcastService();
        }
        return null;
    }
}
