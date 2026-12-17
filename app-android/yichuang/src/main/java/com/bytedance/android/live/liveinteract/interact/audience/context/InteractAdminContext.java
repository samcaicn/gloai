package com.bytedance.android.live.liveinteract.interact.audience.context;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.liveinteract.plantform.a.c;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.IConstantMember;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.c.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: InteractAdminContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/context/InteractAdminContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", NotificationCompat.CATEGORY_SERVICE, "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "getService", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "service$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAdminContext extends g {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ h[] f5380a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(InteractAdminContext.class), NotificationCompat.CATEGORY_SERVICE, "getService()Lcom/bytedance/live/datacontext/IConstantNullable;")), h.class, "com.byted.broadcast.lite")};

    /* renamed from: b, reason: collision with root package name */
    private final z f5381b = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(a.f5382a, Function1.class, "com.byted.broadcast.lite"));

    public final r<c> a() {
        return (r) ZeusTransformUtils.preCheckCast(this.f5381b.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"), f5380a[0]), r.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractAdminContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<c>, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f5382a = new a();

        a() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: InteractAdminContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.a.a$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<c>, ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final AnonymousClass1 f5383a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public final void a(p<c> pVar) {
                l.d((p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite"), "it");
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<c> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.f5383a, Function1.class, "com.byted.broadcast.lite"));
        }
    }
}
