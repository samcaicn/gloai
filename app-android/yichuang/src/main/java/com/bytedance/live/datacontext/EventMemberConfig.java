package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Event.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/live/datacontext/EventMemberConfig;", "T", "", "Lcom/bytedance/live/datacontext/MemberConfig;", "Lcom/bytedance/live/datacontext/IEventMember;", "onCleared", "Lio/reactivex/Completable;", "serializeEvents", "", "(Lio/reactivex/Completable;Z)V", "getSerializeEvents", "()Z", "setSerializeEvents", "(Z)V", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventMemberConfig<T> extends MemberConfig<IEventMember<T>> {
    private boolean a;

    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "", "it", "Lcom/bytedance/live/datacontext/IEventMember;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.n$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass1 extends m implements Function1<IEventMember<T>, ab> {
        public static final AnonymousClass1 a = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        public final void a(IEventMember<T> iEventMember) {
            l.d((IEventMember) ZeusTransformUtils.wrapperContextForParams(iEventMember, IEventMember.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((IEventMember) ZeusTransformUtils.preCheckCast(obj, IEventMember.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventMemberConfig(Completable completable, boolean z) {
        super(completable, (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, 4, null);
        l.d(completable, "onCleared");
        this.a = z;
    }
}
