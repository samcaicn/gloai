package com.bytedance.android.annie.card.base;

import com.bytedance.android.annie.service.external.AnnieExternalService;
import com.bytedance.android.annie.service.setting.d;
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

/* compiled from: HybridDomainUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/card/base/HybridDomainUtils;", "", "()V", "safeHostList", "", "", "getSafeHostList", "()Ljava/util/List;", "safeHostList$delegate", "Lkotlin/Lazy;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridDomainUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridDomainUtils f1354a = new HybridDomainUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final g f1355b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1356a, Function0.class, "com.byted.broadcast.lite"));

    public final List<String> a() {
        return (List) ZeusTransformUtils.preCheckCast(f1355b.a(), List.class, "com.byted.broadcast.lite");
    }

    private HybridDomainUtils() {
    }

    /* compiled from: HybridDomainUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ArrayList<String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1356a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<String> invoke() {
            ArrayList<String> d = s.d(new String[]{"snssdk.com", "toutiao.com", "toutiaoapi.com ", "neihanshequ.com", "youdianyisi.com", "admin.bytedance.com", "bytecdn.cn", "fe.byted.org", "jinritemai.com", "chengzijianzhan.com", "bytedance.net", "amemv.com", "live.bytedance.com", "test-live.bytedance.com", "live.juliangyinqing.com", "huoshan.com", "ixigua.com", "pstatp.com", "bytedance.net", "boe-gateway.byted.org"});
            d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.f1878a;
            l.b(dVar, "AnnieConfigSettingKeys.LIVE_JSB_WHITE_LIST");
            d.addAll((Collection) ZeusTransformUtils.preCheckCast(dVar.a(), Collection.class, "com.byted.broadcast.lite"));
            d.addAll((Collection) ZeusTransformUtils.preCheckCast(AnnieExternalService.f1722a.a(), Collection.class, "com.byted.broadcast.lite"));
            return d;
        }
    }
}
