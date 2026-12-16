package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Event.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u00052\u001f\b\u0002\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n*4\u0010\u000b\u001a\u0004\b\u0000\u0010\u0003\"\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00072\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0007*$\u0010\u000e\u001a\u0004\b\u0000\u0010\u0003\"\f\u0012\u0004\u0012\u0002H\u0003\u0012\u0002\b\u00030\u00072\f\u0012\u0004\u0012\u0002H\u0003\u0012\u0002\b\u00030\u0007*(\u0010\u000f\u001a\u0004\b\u0000\u0010\u0003\"\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u00072\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u0007¨\u0006\u0010"}, d2 = {Api.KEY_V1, "Lcom/bytedance/live/datacontext/MemberDelegate;", "Lcom/bytedance/live/datacontext/IEventMember;", "T", "", "Lcom/bytedance/live/datacontext/DataContext;", MetadataParser.ParserState.START_CONFIG, "Lkotlin/Function1;", "Lcom/bytedance/live/datacontext/EventMemberConfig;", "", "Lkotlin/ExtensionFunctionType;", "AsyncInterceptor", "Lio/reactivex/Single;", "", "Interceptor", "SyncInterceptor", "datacontext_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "", "Lcom/bytedance/live/datacontext/EventMemberConfig;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> extends m implements Function1<EventMemberConfig<T>, ab> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final void a(EventMemberConfig<T> eventMemberConfig) {
            l.d(eventMemberConfig, "$receiver");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((EventMemberConfig) ZeusTransformUtils.preCheckCast(obj, EventMemberConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }
    }

    public static /* synthetic */ MemberDelegate a(DataContext dataContext, Function1 function1, int i, Object obj) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 1) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast(a.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return a(dataContext, function12);
    }

    public static final <T> MemberDelegate<IEventMember<T>> a(DataContext dataContext, Function1<? super EventMemberConfig<T>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(dataContext, "$this$event");
        l.d(function12, MetadataParser.ParserState.START_CONFIG);
        EventMemberConfig eventMemberConfig = new EventMemberConfig(dataContext.getOnCleared(), false);
        function12.invoke(eventMemberConfig);
        return new MemberDelegate<>(new EventMember(eventMemberConfig));
    }
}
