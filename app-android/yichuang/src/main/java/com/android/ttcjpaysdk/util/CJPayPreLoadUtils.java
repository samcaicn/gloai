package com.android.ttcjpaysdk.util;

import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayFrontCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.k;

/* compiled from: CJPayPreLoadUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/util/CJPayPreLoadUtils;", "", "()V", "preLoad", "", "Companion", "integrated-api_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayPreLoadUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g singleInstance$delegate = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(CJPayPreLoadUtils$Companion$singleInstance$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    @JvmStatic
    public static final CJPayPreLoadUtils getInstance() {
        return INSTANCE.getInstance();
    }

    public static final CJPayPreLoadUtils getSingleInstance() {
        return INSTANCE.getSingleInstance();
    }

    /* compiled from: CJPayPreLoadUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/android/ttcjpaysdk/util/CJPayPreLoadUtils$Companion;", "", "()V", "singleInstance", "Lcom/android/ttcjpaysdk/util/CJPayPreLoadUtils;", "singleInstance$annotations", "getSingleInstance", "()Lcom/android/ttcjpaysdk/util/CJPayPreLoadUtils;", "singleInstance$delegate", "Lkotlin/Lazy;", "getInstance", "integrated-api_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        static final /* synthetic */ kotlin.c.h[] $$delegatedProperties = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Companion.class), "singleInstance", "getSingleInstance()Lcom/android/ttcjpaysdk/util/CJPayPreLoadUtils;")), kotlin.c.h.class, "com.byted.broadcast.lite")};

        @JvmStatic
        public static /* synthetic */ void singleInstance$annotations() {
        }

        public final CJPayPreLoadUtils getSingleInstance() {
            g gVar = CJPayPreLoadUtils.singleInstance$delegate;
            Companion companion = CJPayPreLoadUtils.INSTANCE;
            kotlin.c.h hVar = $$delegatedProperties[0];
            return (CJPayPreLoadUtils) ZeusTransformUtils.preCheckCast(gVar.a(), CJPayPreLoadUtils.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final CJPayPreLoadUtils getInstance() {
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getSingleInstance();
        }
    }

    private CJPayPreLoadUtils() {
    }

    public /* synthetic */ CJPayPreLoadUtils(kotlin.jvm.internal.g gVar) {
        this();
    }

    public final void preLoad() {
        try {
            ICJPayIntegratedCounterService iCJPayIntegratedCounterService = (ICJPayIntegratedCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayIntegratedCounterService.class), ICJPayIntegratedCounterService.class, "com.byted.broadcast.lite");
            if (iCJPayIntegratedCounterService != null) {
                iCJPayIntegratedCounterService.preLoad();
            }
        } catch (Throwable unused) {
        }
        try {
            ICJPayFrontCounterService iCJPayFrontCounterService = (ICJPayFrontCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFrontCounterService.class), ICJPayFrontCounterService.class, "com.byted.broadcast.lite");
            if (iCJPayFrontCounterService != null) {
                iCJPayFrontCounterService.preLoad();
            }
        } catch (Throwable unused2) {
        }
    }
}
