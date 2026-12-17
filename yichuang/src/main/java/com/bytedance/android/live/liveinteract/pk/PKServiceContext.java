package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.live.liveinteract.plantform.base.IPKService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: PKServiceContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PKServiceContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "service", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IPKService;", "getService", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "service$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PKServiceContext extends com.bytedance.live.datacontext.DataContext {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(PKServiceContext.class), "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    private final z b = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);

    public final com.bytedance.live.datacontext.IConstantNullable<IPKService> a() {
        return (com.bytedance.live.datacontext.IConstantNullable) ZeusTransformUtils.preCheckCast(this.b.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), com.bytedance.live.datacontext.IConstantNullable.class, "com.byted.broadcast.lite");
    }
}
