package com.bytedance.android.live.browser.utils;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveBrowserDomainUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/utils/LiveBrowserDomainUtils;", "", "()V", "safeHostList", "", "", "getSafeHostList", "()Ljava/util/List;", "safeHostList$delegate", "Lkotlin/Lazy;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.g.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveBrowserDomainUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveBrowserDomainUtils f2491a = new LiveBrowserDomainUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final g f2492b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f2493a, Function0.class, "com.byted.broadcast.lite"));

    public final List<String> a() {
        return (List) ZeusTransformUtils.preCheckCast(f2492b.a(), List.class, "com.byted.broadcast.lite");
    }

    private LiveBrowserDomainUtils() {
    }

    /* compiled from: LiveBrowserDomainUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.g.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ArrayList<String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2493a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<String> invoke() {
            ArrayList<String> d = s.d(new String[]{"snssdk.com", "toutiao.com", "toutiaoapi.com ", "neihanshequ.com", "youdianyisi.com", "admin.bytedance.com", "bytecdn.cn", "fe.byted.org", "jinritemai.com", "chengzijianzhan.com", "bytedance.net", "amemv.com", "live.bytedance.com", "test-live.bytedance.com", "live.juliangyinqing.com", "huoshan.com", "ixigua.com", "pstatp.com", "bytedance.net", "boe-gateway.byted.org", "tosv.byted.org", "lf-webcast-sourcecdn-tos.bytegecko.com", "webcast-open.douyin.com", "bytegecko.com", "lf3-csp.bytetos.com"});
            IService a2 = e.a(IHostWebView.class);
            l.b(a2, "ServiceManager.getServic…IHostWebView::class.java)");
            d.addAll((Collection) ZeusTransformUtils.preCheckCast(((IHostWebView) ZeusTransformUtils.preCheckCast(a2, IHostWebView.class, "com.byted.broadcast.lite")).getSafeJsbHostList(), Collection.class, "com.byted.broadcast.lite"));
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_JS_WHITE_LIST;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_JS_WHITE_LIST");
            d.addAll((Collection) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Collection.class, "com.byted.broadcast.lite"));
            return d;
        }
    }
}
