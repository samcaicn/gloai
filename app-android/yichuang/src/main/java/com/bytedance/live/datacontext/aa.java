package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aN\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00032\u001f\b\u0002\u0010\u0007\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\f\u001aC\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\r0\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u00052!\b\u0002\u0010\u0007\u001a\u001b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¨\u0006\u000e"}, d2 = {"mutable", "Lcom/bytedance/live/datacontext/MemberDelegate;", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "T", "", "Lcom/bytedance/live/datacontext/DataContext;", "initialValue", MetadataParser.ParserState.START_CONFIG, "Lkotlin/Function1;", "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/bytedance/live/datacontext/DataContext;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/bytedance/live/datacontext/MemberDelegate;", "Lcom/bytedance/live/datacontext/IMutableNullable;", "datacontext_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class aa {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Mutable.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "", "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> extends m implements Function1<MutableMemberConfig<T>, ab> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final void a(MutableMemberConfig<T> mutableMemberConfig) {
            l.d(mutableMemberConfig, "$receiver");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((MutableMemberConfig) ZeusTransformUtils.preCheckCast(obj, MutableMemberConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Mutable.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "", "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> extends m implements Function1<MutableMemberConfig<T>, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public final void a(MutableMemberConfig<T> mutableMemberConfig) {
            l.d(mutableMemberConfig, "$receiver");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((MutableMemberConfig) ZeusTransformUtils.preCheckCast(obj, MutableMemberConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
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

    public static final <T> MemberDelegate<IMutableNullable<T>> a(DataContext dataContext, Function1<? super MutableMemberConfig<T>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(dataContext, "$this$mutable");
        l.d(function12, MetadataParser.ParserState.START_CONFIG);
        MutableMemberConfig mutableMemberConfig = new MutableMemberConfig(dataContext.getOnCleared(), null);
        function12.invoke(mutableMemberConfig);
        return new MemberDelegate<>(new MutableNullable(mutableMemberConfig));
    }

    public static /* synthetic */ MemberDelegate a(DataContext dataContext, Object obj, Function1 function1, int i, Object obj2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return a(dataContext, obj, function12);
    }

    public static final <T> MemberDelegate<IMutableNonNull<T>> a(DataContext dataContext, T t, Function1<? super MutableMemberConfig<T>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(dataContext, "$this$mutable");
        l.d(t, "initialValue");
        l.d(function12, MetadataParser.ParserState.START_CONFIG);
        MutableMemberConfig mutableMemberConfig = new MutableMemberConfig(dataContext.getOnCleared(), t);
        function12.invoke(mutableMemberConfig);
        return new MemberDelegate<>(new MutableNonNull(mutableMemberConfig));
    }
}
