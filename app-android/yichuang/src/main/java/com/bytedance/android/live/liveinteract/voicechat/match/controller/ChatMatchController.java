package com.bytedance.android.live.liveinteract.voicechat.match.controller;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ChatMatchController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u0018J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/controller/ChatMatchController;", "", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "vm", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mCloseZeroLinkRoomDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "getVm", "()Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "setVm", "(Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;)V", "buildZeroLinkRoomCloseDialog", "", "data", "Landroid/os/Bundle;", "jump", "matchData", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "jumpDirectly", "logCloseRoom", "showZeroLinkCloseRoomDialog", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatMatchController {
    private AnchorFastMatchGuideDialog a;
    private Context b;
    private com.bytedance.ies.sdk.widgets.a c;
    private ChatMatchViewModel d;

    public ChatMatchController(Context context, com.bytedance.ies.sdk.widgets.a aVar, ChatMatchViewModel chatMatchViewModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(chatMatchViewModel, "vm");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = aVar;
        this.d = chatMatchViewModel;
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getC() {
        return this.c;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public final void a() {
        com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar = (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(this.d.a().getValue(), com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            l.b(aVar, "it");
            a(aVar);
        }
    }

    private final void a(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar) {
        String str;
        Map a2;
        Boolean bool;
        ChatMatchWidget.a aVar2 = ChatMatchWidget.b;
        com.bytedance.ies.sdk.widgets.a aVar3 = this.c;
        boolean z = false;
        if (aVar3 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar3.b("data_self_is_silenced", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        aVar2.a(z);
        Bundle bundle = new Bundle();
        i a3 = h.a().a(s.class);
        String str2 = (a3 == null || (a2 = a3.a()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(a2.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
        ChatMatchViewModel chatMatchViewModel = this.d;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(chatMatchViewModel.f().getValue(), Integer.class, "com.byted.broadcast.lite");
        String str3 = "match";
        if (num != null && num.intValue() == 0) {
            str = l.a((Boolean) ZeusTransformUtils.preCheckCast(chatMatchViewModel.e().getValue(), Boolean.class, "com.byted.broadcast.lite"), true) ? "again_match" : "match";
        } else {
            str = (num != null && num.intValue() == 1) ? l.a((Boolean) ZeusTransformUtils.preCheckCast(chatMatchViewModel.e().getValue(), Boolean.class, "com.byted.broadcast.lite"), true) ? "again_shake" : "shake_match" : "";
        }
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(chatMatchViewModel.f().getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num2 != null && num2.intValue() == 1) {
            str3 = "shake";
        }
        bundle.putString("match_type", str);
        bundle.putString("enter_from_merge", "live_detail");
        bundle.putString("enter_method", str3);
        bundle.putString("request_id", aVar.e);
        if (chatMatchViewModel.getU()) {
            str2 = "live_end";
        }
        bundle.putString("previous_page", str2);
        if (!chatMatchViewModel.getU()) {
            JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(aVar.c, "live_detail", bundle);
            jumpToOtherRoomEvent.source = "sourceJumpToOtherChatMatchVm";
            com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
            Bundle bundle3 = new Bundle();
            bundle3.putBundle("enter_room_data", bundle2);
            bundle3.putLong("match_room_id", aVar.c);
            a(bundle3);
        }
    }

    private final void a(Bundle bundle) {
        AnchorFastMatchGuideDialog anchorFastMatchGuideDialog;
        b(bundle);
        AnchorFastMatchGuideDialog anchorFastMatchGuideDialog2 = this.a;
        if ((anchorFastMatchGuideDialog2 == null || !anchorFastMatchGuideDialog2.isShowing()) && (anchorFastMatchGuideDialog = this.a) != null) {
            anchorFastMatchGuideDialog.show();
        }
    }

    private final void b(Bundle bundle) {
        if (this.a != null) {
            return;
        }
        this.a = new AnchorFastMatchGuideDialog.a(this.b, 2).a(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_zero_link_room_close_layout, "layout", "ttlive_dialog_zero_link_room_close_layout")).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_zero_link_guide_dialog_title, "string", "ttlive_zero_link_guide_dialog_title")), CharSequence.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_close_room_to_join_tips, "string", "ttlive_anchor_close_room_to_join_tips")), CharSequence.class, "com.byted.broadcast.lite")).b(17).a(false).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_button_cancel, "string", "ttlive_button_cancel")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(a.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_play_finish, "string", "ttlive_live_play_finish")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(bundle), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements DialogInterface.OnClickListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        final /* synthetic */ Bundle b;

        b(Bundle bundle) {
            this.b = bundle;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            com.bytedance.ies.sdk.widgets.a c;
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ChatMatchController.this.getB(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && (c = ChatMatchController.this.getC()) != null) {
                c.a("cmd_exit_room", this.b);
            }
            ChatMatchController.this.c();
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        h.a().a("livesdk_anchor_close_live_confirm", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s().a("live_take_detail").f("click").b("live_take"), new v()});
    }
}
