package com.fackbook.drawee;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.facebook.drawee.b.b;
import com.ss.android.ugc.aweme.framework.services.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: DefaultDraweeConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\n\u001a\u001e\u0012\u0018\b\u0001\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005\u0018\u00010\u0004R7\u0010\u0003\u001a\u001e\u0012\u0018\b\u0001\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/fackbook/drawee/DefaultDraweeConfig;", "", "()V", "initializer", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;", "getInitializer", "()Lcom/facebook/common/internal/Supplier;", "initializer$delegate", "Lkotlin/Lazy;", "getDraweeControllerBuilder", "drawee_noasanRelease"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.fackbook.drawee.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultDraweeConfig {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(DefaultDraweeConfig.class), "initializer", "getInitializer()Lcom/facebook/common/internal/Supplier;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    public static final DefaultDraweeConfig b = new DefaultDraweeConfig();
    private static final g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final k<? extends b<?, ?, ?, ?>> b() {
        g gVar = c;
        h hVar = a[0];
        return (k) ZeusTransformUtils.preCheckCast(gVar.a(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private DefaultDraweeConfig() {
    }

    /* compiled from: DefaultDraweeConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0018\b\u0001\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.drawee.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<k<? extends b<?, ?, ?, ?>>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k<? extends b<?, ?, ?, ?>> invoke() {
            IDraweeConfigOutService iDraweeConfigOutService = (IDraweeConfigOutService) ZeusTransformUtils.preCheckCast(e.a().a(IDraweeConfigOutService.class), IDraweeConfigOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iDraweeConfigOutService != null) {
                return iDraweeConfigOutService.getDraweeControllerBuilder();
            }
            return null;
        }
    }

    public final k<? extends b<?, ?, ?, ?>> a() {
        return b();
    }
}
