package com.bytedance.android.livesdk.chatroom.helper;

import android.content.Context;
import com.bytedance.android.live.profit.api.IProfitContext;
import com.bytedance.android.live.profit.api.IProfitService;
import com.bytedance.android.live.profit.api.Profit;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorManager;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.ShortTermIconFramework;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ActivityBackgroundStrategy;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.DialogAndTipManagerMutexStrategy;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.viewmodel.VideoTalkRoomSubScene;
import com.bytedance.android.livesdk.viewmodel.VoiceTalkRoomSubScene;
import com.bytedance.live.datacontext.DataContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: RoomContextInitHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/helper/RoomContextInitHelper;", "", "()V", "initialize", "", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isVsRoom", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.f.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomContextInitHelper {
    public static final RoomContextInitHelper a = new RoomContextInitHelper();

    private RoomContextInitHelper() {
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class a extends j implements Function0<ShortTermIndicatorManager> {
        public static final a a = new a();

        a() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ShortTermIndicatorManager.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShortTermIndicatorManager invoke() {
            return new ShortTermIndicatorManager();
        }
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/ShortTermIconFramework;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<ShortTermIconFramework> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RoomContext roomContext, Context context) {
            super(0);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShortTermIconFramework invoke() {
            return new ShortTermIconFramework(this.b, this.a);
        }
    }

    @JvmStatic
    public static final void a(RoomContext roomContext, Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(roomContext, "$this$initialize");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        roomContext.k().a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));
        roomContext.l().a((Function0) ZeusTransformUtils.preCheckCast(new b(roomContext, context2), Function0.class, "com.byted.broadcast.lite"));
        IProfitService iProfitService = (IProfitService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IProfitService.class), IProfitService.class, "com.byted.broadcast.lite");
        if (iProfitService != null) {
            roomContext.m().a((Function0) ZeusTransformUtils.preCheckCast(new c(roomContext, iProfitService, context2, aVar), Function0.class, "com.byted.broadcast.lite"));
        }
        if (NewCommonSlotOpt.a()) {
            roomContext.E().a((Function0) ZeusTransformUtils.preCheckCast(new d(context2, aVar), Function0.class, "com.byted.broadcast.lite"));
        }
        roomContext.n().b(((IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).provideRankContext((g) ZeusTransformUtils.preCheckCast(roomContext, g.class, "com.byted.broadcast.lite")));
        roomContext.s().b(new VoiceTalkRoomSubScene(aVar));
        roomContext.r().b(new VideoTalkRoomSubScene(aVar));
        roomContext.w().a((Function0) ZeusTransformUtils.preCheckCast(new e(roomContext), Function0.class, "com.byted.broadcast.lite"));
        roomContext.x().a((Function0) ZeusTransformUtils.preCheckCast(new f(context2), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/profit/api/IProfitContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<IProfitContext> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ IProfitService b;
        final /* synthetic */ Context c;
        final /* synthetic */ com.bytedance.ies.sdk.widgets.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RoomContext roomContext, IProfitService iProfitService, Context context, com.bytedance.ies.sdk.widgets.a aVar) {
            super(0);
            IProfitService iProfitService2 = (IProfitService) ZeusTransformUtils.wrapperContextForParams(iProfitService, IProfitService.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = iProfitService2;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.d = aVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IProfitContext invoke() {
            IProfitContext createProfitContext = this.b.createProfitContext(this.c, (g) ZeusTransformUtils.preCheckCast(this.a, g.class, "com.byted.broadcast.lite"), this.d);
            Profit.a(createProfitContext);
            return createProfitContext;
        }
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/BottomToolbarViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<BottomToolbarViewModel> {
        final /* synthetic */ Context a;
        final /* synthetic */ com.bytedance.ies.sdk.widgets.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
            super(0);
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.b = aVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BottomToolbarViewModel invoke() {
            return new BottomToolbarViewModel(this.a, this.b);
        }
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<CeremonyViewModel> {
        final /* synthetic */ RoomContext a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(RoomContext roomContext) {
            super(0);
            this.a = roomContext;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CeremonyViewModel invoke() {
            return new CeremonyViewModel(this.a, null, 2, null);
        }
    }

    /* compiled from: RoomContextInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/IconBubbleCommand;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<ToolbarBubbleManager<IconBubbleCommand>> {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ToolbarBubbleManager<IconBubbleCommand> invoke() {
            ToolbarBubbleManager<IconBubbleCommand> toolbarBubbleManager = new ToolbarBubbleManager<>();
            toolbarBubbleManager.a((IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(new ActivityBackgroundStrategy(this.a), IToolbarBubbleStrategy.class, "com.byted.broadcast.lite"));
            toolbarBubbleManager.a((IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(DialogAndTipManagerMutexStrategy.a, IToolbarBubbleStrategy.class, "com.byted.broadcast.lite"));
            return toolbarBubbleManager;
        }
    }
}
