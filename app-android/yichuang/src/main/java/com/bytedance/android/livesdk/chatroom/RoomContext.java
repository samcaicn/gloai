package com.bytedance.android.livesdk.chatroom;

import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.profit.api.IProfitContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.CommonPopupModel;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVoiceTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.wgamex.IWGameXInviteManager;
import com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.live.datacontext.aa;
import com.bytedance.live.datacontext.IConstantMember;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: RoomContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\u008b\u0001\u001a\u00020;2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\b\u0010]\u001a\u0004\u0018\u000105J\u001c\u0010\u008b\u0001\u001a\u00020;2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0007\u0010\u008e\u0001\u001a\u00020*R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000eR!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u000eR!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001b\u0010\u0007R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001e\u0010\u000eR'\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u000eR'\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u000eR!\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b+\u0010,R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R!\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R!\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\t\u001a\u0004\b6\u0010\u0014R!\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010,R!\u0010:\u001a\b\u0012\u0004\u0012\u00020;0)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b:\u0010,R!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\t\u001a\u0004\b=\u0010\u0007R!\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\t\u001a\u0004\b?\u0010\u0007R!\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010,R!\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\t\u001a\u0004\bC\u0010\u0007R!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\t\u001a\u0004\bE\u0010\u0007R!\u0010G\u001a\b\u0012\u0004\u0012\u00020*0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\t\u001a\u0004\bH\u0010\u0007R!\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\t\u001a\u0004\bK\u0010\u0014R!\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\t\u001a\u0004\bO\u0010\u000eR!\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bS\u0010\u0014R!\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\t\u001a\u0004\bW\u0010\u000eR!\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\u0010\t\u001a\u0004\b[\u0010\u000eR!\u0010]\u001a\b\u0012\u0004\u0012\u0002050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010\t\u001a\u0004\b^\u0010\u0007R!\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\t\u001a\u0004\bb\u0010\u000eR!\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010\t\u001a\u0004\bf\u0010\u000eR!\u0010h\u001a\b\u0012\u0004\u0012\u00020i0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010\t\u001a\u0004\bj\u0010\u000eR!\u0010l\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bn\u0010\t\u001a\u0004\bm\u0010\u000eR'\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0p0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010\t\u001a\u0004\br\u0010\u000eR!\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010\t\u001a\u0004\bv\u0010\u000eR!\u0010x\u001a\b\u0012\u0004\u0012\u00020u0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bz\u0010\t\u001a\u0004\by\u0010\u000eR!\u0010{\u001a\b\u0012\u0004\u0012\u00020|0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010\t\u001a\u0004\b}\u0010\u0007R$\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u000b8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010\t\u001a\u0005\b\u0081\u0001\u0010\u000eR%\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u000b8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\t\u001a\u0005\b\u0085\u0001\u0010\u000eR%\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u000b8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\t\u001a\u0005\b\u0089\u0001\u0010\u000e¨\u0006\u0090\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "alwaysShowAbsolutePkScore", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "", "getAlwaysShowAbsolutePkScore", "()Lcom/bytedance/live/datacontext/IMutableNonNull;", "alwaysShowAbsolutePkScore$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "animationCenterScheduler", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Landroidx/lifecycle/ViewModel;", "getAnimationCenterScheduler", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "animationCenterScheduler$delegate", "animationLayer", "Lcom/bytedance/live/datacontext/IMutableNullable;", "Landroid/widget/FrameLayout;", "getAnimationLayer", "()Lcom/bytedance/live/datacontext/IMutableNullable;", "animationLayer$delegate", "ceremonyViewModel", "getCeremonyViewModel", "ceremonyViewModel$delegate", "commonPopupModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/CommonPopupModel;", "getCommonPopupModel", "commonPopupModel$delegate", "commonSlotViewModel", "getCommonSlotViewModel", "commonSlotViewModel$delegate", "curMorePanelList", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "getCurMorePanelList", "curMorePanelList$delegate", "curToolbarList", "getCurToolbarList", "curToolbarList$delegate", "enterRoomTime", "Lcom/bytedance/live/datacontext/IConstantNonNull;", "", "getEnterRoomTime", "()Lcom/bytedance/live/datacontext/IConstantNonNull;", "enterRoomTime$delegate", "hasCommerceEntrance", "getHasCommerceEntrance", "hasCommerceEntrance$delegate", "hasShownLinkFollowGuide", "getHasShownLinkFollowGuide", "hasShownLinkFollowGuide$delegate", "interactionDataPrepared", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getInteractionDataPrepared", "interactionDataPrepared$delegate", "isAnchor", "isAnchor$delegate", "isFirstFrameShown", "", "isFirstFrameShown$delegate", "isHugeRewardPk", "isHugeRewardPk$delegate", "isKeyboardOpen", "isKeyboardOpen$delegate", "isLiveEnd", "isLiveEnd$delegate", "isPkTopXContributor", "isPkTopXContributor$delegate", "isPortraitInteraction", "isPortraitInteraction$delegate", "lastSendGiftId", "getLastSendGiftId", "lastSendGiftId$delegate", "lotteryViewModel", "getLotteryViewModel", "lotteryViewModel$delegate", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "getMessageManager", "messageManager$delegate", "permissionContext", "Lcom/bytedance/android/livesdk/chatroom/RoomPermissionContext;", "getPermissionContext", "permissionContext$delegate", "profitContext", "Lcom/bytedance/android/live/profit/api/IProfitContext;", "getProfitContext", "profitContext$delegate", "rankContext", "Lcom/bytedance/android/livesdk/rank/IRankContext;", "getRankContext", "rankContext$delegate", "room", "getRoom", "room$delegate", "roomUISizeGetter", "Lcom/bytedance/android/livesdk/chatroom/widget/IVideoViewSizeGetter;", "getRoomUISizeGetter", "roomUISizeGetter$delegate", "shortTermIconFramework", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "getShortTermIconFramework", "shortTermIconFramework$delegate", "shortTermIndicatorManager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "getShortTermIndicatorManager", "shortTermIndicatorManager$delegate", "textAudioManager", "getTextAudioManager", "textAudioManager$delegate", "toolbarBubbleManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/IconBubbleCommand;", "getToolbarBubbleManager", "toolbarBubbleManager$delegate", "toolbarCartAnimController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "getToolbarCartAnimController", "toolbarCartAnimController$delegate", "toolbarGiftAnimController", "getToolbarGiftAnimController", "toolbarGiftAnimController$delegate", "user", "Lcom/bytedance/android/live/base/model/user/User;", "getUser", "user$delegate", "videoTalkRoomSubScene", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/IVideoTalkRoomSubScene;", "getVideoTalkRoomSubScene", "videoTalkRoomSubScene$delegate", "voiceTalkRoomSubScene", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/IVoiceTalkRoomSubScene;", "getVoiceTalkRoomSubScene", "voiceTalkRoomSubScene$delegate", "wgameXInviteManager", "Lcom/bytedance/android/livesdk/chatroom/wgamex/IWGameXInviteManager;", "getWgameXInviteManager", "wgameXInviteManager$delegate", "share", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "roomId", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomContext extends com.bytedance.live.datacontext.DataContext {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "room", "getRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "user", "getUser()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isPortraitInteraction", "isPortraitInteraction()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isKeyboardOpen", "isKeyboardOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isLiveEnd", "isLiveEnd()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "hasCommerceEntrance", "getHasCommerceEntrance()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "lastSendGiftId", "getLastSendGiftId()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "lotteryViewModel", "getLotteryViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "animationLayer", "getAnimationLayer()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isAnchor", "isAnchor()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "messageManager", "getMessageManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isFirstFrameShown", "isFirstFrameShown()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "shortTermIndicatorManager", "getShortTermIndicatorManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "shortTermIconFramework", "getShortTermIconFramework()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "profitContext", "getProfitContext()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "rankContext", "getRankContext()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "roomUISizeGetter", "getRoomUISizeGetter()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "wgameXInviteManager", "getWgameXInviteManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "toolbarGiftAnimController", "getToolbarGiftAnimController()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "toolbarCartAnimController", "getToolbarCartAnimController()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "videoTalkRoomSubScene", "getVideoTalkRoomSubScene()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "voiceTalkRoomSubScene", "getVoiceTalkRoomSubScene()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "interactionDataPrepared", "getInteractionDataPrepared()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "permissionContext", "getPermissionContext()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "hasShownLinkFollowGuide", "getHasShownLinkFollowGuide()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "ceremonyViewModel", "getCeremonyViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "toolbarBubbleManager", "getToolbarBubbleManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "commonPopupModel", "getCommonPopupModel()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "alwaysShowAbsolutePkScore", "getAlwaysShowAbsolutePkScore()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isPkTopXContributor", "isPkTopXContributor()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "isHugeRewardPk", "isHugeRewardPk()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "enterRoomTime", "getEnterRoomTime()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "textAudioManager", "getTextAudioManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "commonSlotViewModel", "getCommonSlotViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "curToolbarList", "getCurToolbarList()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "curMorePanelList", "getCurMorePanelList()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomContext.class), "animationCenterScheduler", "getAnimationCenterScheduler()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final a b = new a(null);
    private final z c = aa.a(this, new Room(), (Function1) null, 2, (Object) null);
    private final z d = aa.a(this, new User(), (Function1) null, 2, (Object) null);
    private final z e = aa.a(this, true, (Function1) null, 2, (Object) null);
    private final z f = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z g = com.bytedance.live.datacontext.a.a(this, false, (Function1) null, 2, (Object) null);
    private final z h = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z RoomContext = aa.a(this, 0L, (Function1) null, 2, (Object) null);
    private final z j = aa.a(this, (Function1) null, 1, (Object) null);
    private final z k = aa.a(this, (Function1) null, 1, (Object) null);
    private final z l = com.bytedance.live.datacontext.a.a(this, false, (Function1) null, 2, (Object) null);
    private final z m = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite"));
    private final z n = com.bytedance.live.datacontext.a.a(this, ab.a, (Function1) null, 2, (Object) null);
    private final z o = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z p = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z q = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z r = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z s = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z t = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z u = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite"));
    private final z v = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite"));
    private final z w = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z x = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z y = aa.a(this, (Function1) null, 1, (Object) null);
    private final z z = aa.a(this, (Function1) null, 1, (Object) null);
    private final z A = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z B = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z C = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z D = aa.a(this, new CommonPopupModel(), (Function1) null, 2, (Object) null);
    private final z E = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z F = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z G = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z H = com.bytedance.live.datacontext.a.a(this, 0L, (Function1) null, 2, (Object) null);
    private final z I = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z J = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z K = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z L = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);
    private final z M = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);

    public final w<Boolean> A() {
        return (w) ZeusTransformUtils.preCheckCast(this.F.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[29]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> B() {
        return (w) ZeusTransformUtils.preCheckCast(this.G.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[30]), w.class, "com.byted.broadcast.lite");
    }

    public final q<Long> C() {
        return (q) ZeusTransformUtils.preCheckCast(this.H.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[31]), q.class, "com.byted.broadcast.lite");
    }

    public final r<ViewModel> D() {
        return (r) ZeusTransformUtils.preCheckCast(this.I.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[32]), r.class, "com.byted.broadcast.lite");
    }

    public final r<ViewModel> E() {
        return (r) ZeusTransformUtils.preCheckCast(this.J.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[33]), r.class, "com.byted.broadcast.lite");
    }

    public final r<List<NewToolbarModel>> F() {
        return (r) ZeusTransformUtils.preCheckCast(this.K.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[34]), r.class, "com.byted.broadcast.lite");
    }

    public final r<List<NewToolbarModel>> G() {
        return (r) ZeusTransformUtils.preCheckCast(this.L.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[35]), r.class, "com.byted.broadcast.lite");
    }

    public final w<Room> a() {
        return (w) ZeusTransformUtils.preCheckCast(this.c.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), w.class, "com.byted.broadcast.lite");
    }

    public final w<User> b() {
        return (w) ZeusTransformUtils.preCheckCast(this.d.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[1]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> c() {
        return (w) ZeusTransformUtils.preCheckCast(this.e.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[2]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> d() {
        return (w) ZeusTransformUtils.preCheckCast(this.f.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[3]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> e() {
        return (w) ZeusTransformUtils.preCheckCast(this.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[5]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Long> f() {
        return (w) ZeusTransformUtils.preCheckCast(this.RoomContext.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[6]), w.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<FrameLayout> g() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.k.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[8]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final q<Boolean> h() {
        return (q) ZeusTransformUtils.preCheckCast(this.l.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[9]), q.class, "com.byted.broadcast.lite");
    }

    public final r<com.ss.ugc.live.b.a.c_.d> RoomContext() {
        return (r) ZeusTransformUtils.preCheckCast(this.m.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[10]), r.class, "com.byted.broadcast.lite");
    }

    public final q<ab> j() {
        return (q) ZeusTransformUtils.preCheckCast(this.n.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[11]), q.class, "com.byted.broadcast.lite");
    }

    public final r<IShortTermIndicatorManager> k() {
        return (r) ZeusTransformUtils.preCheckCast(this.o.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[12]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IShortTermIconFramework> l() {
        return (r) ZeusTransformUtils.preCheckCast(this.p.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[13]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IProfitContext> m() {
        return (r) ZeusTransformUtils.preCheckCast(this.q.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[14]), r.class, "com.byted.broadcast.lite");
    }

    public final r<com.bytedance.android.livesdk.rank.a> n() {
        return (r) ZeusTransformUtils.preCheckCast(this.r.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[15]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IVideoViewSizeGetter> o() {
        return (r) ZeusTransformUtils.preCheckCast(this.s.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[16]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IWGameXInviteManager> p() {
        return (r) ZeusTransformUtils.preCheckCast(this.t.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[17]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IAnimatedButtonController> q() {
        return (r) ZeusTransformUtils.preCheckCast(this.u.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[18]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IVideoTalkRoomSubScene> r() {
        return (r) ZeusTransformUtils.preCheckCast(this.w.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[20]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IVoiceTalkRoomSubScene> s() {
        return (r) ZeusTransformUtils.preCheckCast(this.x.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[21]), r.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<Room> t() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.y.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[22]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<RoomPermissionContext> u() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.z.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[23]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> v() {
        return (w) ZeusTransformUtils.preCheckCast(this.A.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[24]), w.class, "com.byted.broadcast.lite");
    }

    public final r<ViewModel> w() {
        return (r) ZeusTransformUtils.preCheckCast(this.B.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[25]), r.class, "com.byted.broadcast.lite");
    }

    public final r<IToolbarBubbleManager<IconBubbleCommand>> x() {
        return (r) ZeusTransformUtils.preCheckCast(this.C.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[26]), r.class, "com.byted.broadcast.lite");
    }

    public final w<CommonPopupModel> y() {
        return (w) ZeusTransformUtils.preCheckCast(this.D.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[27]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> z() {
        return (w) ZeusTransformUtils.preCheckCast(this.E.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[28]), w.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RoomContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<com.ss.ugc.live.b.a.c_.d>, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RoomContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<com.ss.ugc.live.b.a.c_.d>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<com.ss.ugc.live.b.a.c_.d> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(pVar2.c(), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
                if (dVar != null) {
                    dVar.b();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<com.ss.ugc.live.b.a.c_.d> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<IAnimatedButtonController>, ab> {
        public static final c a = new c();

        c() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RoomContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<IAnimatedButtonController>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<IAnimatedButtonController> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                IAnimatedButtonController iAnimatedButtonController = (IAnimatedButtonController) ZeusTransformUtils.preCheckCast(pVar2.c(), IAnimatedButtonController.class, "com.byted.broadcast.lite");
                if (iAnimatedButtonController != null) {
                    iAnimatedButtonController.dispose();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<IAnimatedButtonController> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<IAnimatedButtonController>, ab> {
        public static final d a = new d();

        d() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RoomContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<IAnimatedButtonController>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<IAnimatedButtonController> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                IAnimatedButtonController iAnimatedButtonController = (IAnimatedButtonController) ZeusTransformUtils.preCheckCast(pVar2.c(), IAnimatedButtonController.class, "com.byted.broadcast.lite");
                if (iAnimatedButtonController != null) {
                    iAnimatedButtonController.dispose();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<IAnimatedButtonController> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/RoomContext$Companion;", "", "()V", "PIX_LEVEL_INIT", "", "PIX_LEVEL_PIX_PROP_ADDED", "getShared", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "roomId", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ RoomContext a(a aVar, com.bytedance.ies.sdk.widgets.a aVar2, long j, int RoomContext, Object obj) {
            if ((RoomContext & 1) != 0) {
                aVar2 = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
            }
            if ((RoomContext & 2) != 0) {
                j = 0;
            }
            return aVar.a(aVar2, j);
        }

        @JvmStatic
        public final RoomContext a(com.bytedance.ies.sdk.widgets.a aVar, long j) {
            com.bytedance.live.datacontext.DataContext a = com.bytedance.live.datacontext.DataContexts.a(aVar != null ? Integer.valueOf(aVar.hashCode()) : null);
            if (!ZeusTransformUtils.instanceOf(a, RoomContext.class)) {
                a = null;
            }
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
            if (roomContext == null) {
                com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(Long.valueOf(j));
                if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
                    a2 = null;
                }
                roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
            }
            if (roomContext != null) {
                return roomContext;
            }
            com.bytedance.live.datacontext.DataContext a3 = com.bytedance.live.datacontext.DataContexts.a(RoomContext.class);
            return (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a3, RoomContext.class) ? a3 : null, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar, long j) {
        com.bytedance.live.datacontext.h.a(this, RoomContext.class);
        if (j != 0) {
            com.bytedance.live.datacontext.h.a(this, Long.valueOf(j));
        }
        if (aVar != null) {
            com.bytedance.live.datacontext.h.a(this, Integer.valueOf(aVar.hashCode()));
        }
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar, Room room) {
        a(aVar, room != null ? room.getId() : 0L);
    }
}
