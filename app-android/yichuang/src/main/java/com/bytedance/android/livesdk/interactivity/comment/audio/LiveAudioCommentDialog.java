package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveAudioCommentDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010\"\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010#\u001a\u00020\u001aH\u0016R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\fR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/LiveAudioCommentDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "Lcom/bytedance/android/livesdk/interactivity/api/comment/audio/ILiveAudioCommentDialog;", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton$OnCheckedChangeListener;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "audioAutoPlaySwitch", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "getAudioAutoPlaySwitch", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "audioAutoPlaySwitch$delegate", "Lkotlin/Lazy;", "autoPlaySettingArea", "Landroid/widget/FrameLayout;", "getAutoPlaySettingArea", "()Landroid/widget/FrameLayout;", "autoPlaySettingArea$delegate", "canSendAudioSwitch", "getCanSendAudioSwitch", "canSendAudioSwitch$delegate", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "initViews", "", "onCheckedChanged", "view", "isChecked", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setDataCenter", "showDialog", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAudioCommentDialog extends AppCompatDialog implements LiveSwitchButton.a, ILiveAudioCommentDialog {
    private final g a;
    private final g b;
    private final g c;
    private com.bytedance.ies.sdk.widgets.a d;
    private final Room e;

    private final FrameLayout b() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.a.a(), FrameLayout.class, "com.byted.broadcast.lite");
    }

    private final LiveSwitchButton c() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.b.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    private final LiveSwitchButton d() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.c.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveAudioCommentDialog(android.content.Context r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_common_bottom_dialog_normal
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_common_bottom_dialog_normal"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.e = r6
            com.bytedance.android.livesdk.interactivity.comment.audio.d$b r5 = new com.bytedance.android.livesdk.interactivity.comment.audio.d$b
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.a = r5
            com.bytedance.android.livesdk.interactivity.comment.audio.d$c r5 = new com.bytedance.android.livesdk.interactivity.comment.audio.d$c
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.b = r5
            com.bytedance.android.livesdk.interactivity.comment.audio.d$a r5 = new com.bytedance.android.livesdk.interactivity.comment.audio.d$a
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.LiveAudioCommentDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* compiled from: LiveAudioCommentDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<FrameLayout> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(LiveAudioCommentDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.audio_auto_play_area, "id", "audio_auto_play_area")), FrameLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveAudioCommentDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<LiveSwitchButton> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveAudioCommentDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.can_send_audio_switch, "id", "can_send_audio_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveAudioCommentDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<LiveSwitchButton> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveAudioCommentDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_audio_auto_play_switch, "id", "broadcast_audio_auto_play_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_audio_comment_setting, "layout", "ttlive_dialog_audio_comment_setting"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        e();
    }

    private final void e() {
        LiveSwitchButton c2;
        Boolean bool;
        Boolean bool2;
        LiveSwitchButton c3 = c();
        if (c3 != null) {
            c3.setOnCheckedChangeListener((LiveSwitchButton.a) ZeusTransformUtils.preCheckCast(this, LiveSwitchButton.a.class, "com.byted.broadcast.lite"));
            com.bytedance.ies.sdk.widgets.a aVar = this.d;
            c3.setChecked((aVar == null || (bool2 = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_room_audio_comment_enable", true), Boolean.class, "com.byted.broadcast.lite")) == null) ? true : bool2.booleanValue());
        }
        LiveSwitchButton d = d();
        if (d != null) {
            d.setOnCheckedChangeListener((LiveSwitchButton.a) ZeusTransformUtils.preCheckCast(this, LiveSwitchButton.a.class, "com.byted.broadcast.lite"));
            com.bytedance.ies.sdk.widgets.a aVar2 = this.d;
            d.setChecked((aVar2 == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_room_audio_comment_auto_play", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue());
        }
        Room room = this.e;
        if ((room != null && room.isThirdParty) || ((c2 = c()) != null && !c2.isChecked())) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(b(), View.class, "com.byted.broadcast.lite"), 4);
        } else {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(b(), View.class, "com.byted.broadcast.lite"), 0);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.d = aVar;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog
    public void a() {
        super.show();
        h.a().a("livesdk_anchor_vocalmessage_click", new Object[]{new s(), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton.a
    public void a(LiveSwitchButton liveSwitchButton, boolean z) {
        int i;
        l.d(liveSwitchButton, "view");
        Room room = this.e;
        if (room != null) {
            int id = liveSwitchButton.getId();
            if (id == ZeusTransformUtils.mapRes(R.id.can_send_audio_switch, "id", "can_send_audio_switch")) {
                if (z) {
                    i = 26;
                    h.a().a("livesdk_open_vocal_message", new Object[]{new s(), Room.class});
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_enable_broadcast, "string", "ttlive_audio_comment_enable_broadcast"));
                } else {
                    i = 27;
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_disable_broadcast, "string", "ttlive_audio_comment_disable_broadcast"));
                }
                ((AudioCommentApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(AudioCommentApi.class), AudioCommentApi.class, "com.byted.broadcast.lite")).updateAudioChatSwitch(room.getId(), i).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
                if (z && !this.e.isThirdParty) {
                    UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(b(), View.class, "com.byted.broadcast.lite"), 0);
                } else {
                    UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(b(), View.class, "com.byted.broadcast.lite"), 4);
                }
                com.bytedance.ies.sdk.widgets.a aVar = this.d;
                if (aVar != null) {
                    aVar.a("data_room_audio_comment_enable", Boolean.valueOf(z));
                    return;
                }
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.broadcast_audio_auto_play_switch, "id", "broadcast_audio_auto_play_switch")) {
                ((AudioCommentApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(AudioCommentApi.class), AudioCommentApi.class, "com.byted.broadcast.lite")).updateAudioChatSwitch(room.getId(), z ? 28 : 29).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
                if (z) {
                    h.a().a("livesdk_open_vocal_message_autoplay", new Object[]{new s(), Room.class});
                }
                com.bytedance.ies.sdk.widgets.a aVar2 = this.d;
                if (aVar2 != null) {
                    aVar2.a("data_room_audio_comment_auto_play", Boolean.valueOf(z));
                }
            }
        }
    }
}
