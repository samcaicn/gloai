package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog;

import android.os.Bundle;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: TalkOnlineGuestClickOptionDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/TalkOnlineGuestClickOptionDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "showChangePosition", "", "showInviteFriends", "callback", "Lkotlin/Function1;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/TalkOnlineGuestClickOptionDialog$Option;", "", "(Landroid/content/Context;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Boolean;", "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Option", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TalkOnlineGuestClickOptionDialog extends com.bytedance.android.livesdk.widget.c {

    /* renamed from: a, reason: collision with root package name */
    private final Boolean f4562a;

    /* renamed from: b, reason: collision with root package name */
    private final Boolean f4563b;

    /* renamed from: c, reason: collision with root package name */
    private final Function1<a, ab> f4564c;

    /* compiled from: TalkOnlineGuestClickOptionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/TalkOnlineGuestClickOptionDialog$Option;", "", "(Ljava/lang/String;I)V", "CHANGE_POSITION", "INVITE_FRIENDS", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        CHANGE_POSITION,
        INVITE_FRIENDS;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TalkOnlineGuestClickOptionDialog(android.content.Context r3, java.lang.Boolean r4, java.lang.Boolean r5, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.TalkOnlineGuestClickOptionDialog.a, kotlin.ab> r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.f4562a = r4
            r2.f4563b = r5
            r2.f4564c = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.TalkOnlineGuestClickOptionDialog.<init>(android.content.Context, java.lang.Boolean, java.lang.Boolean, kotlin.jvm.functions.Function1):void");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_voice_chat_online_guest_click_option, "layout", "ttlive_dialog_interact_voice_chat_online_guest_click_option");
    }

    public void onCreate(Bundle savedInstanceState) {
        View findViewById;
        View findViewById2;
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Boolean bool = this.f4562a;
        if (bool != null && !bool.booleanValue() && (findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_position, "id", "tv_change_position"))) != null) {
            findViewById2.setVisibility(8);
        }
        Boolean bool2 = this.f4563b;
        if (bool2 != null && !bool2.booleanValue() && (findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_friends, "id", "tv_invite_friends"))) != null) {
            findViewById.setVisibility(8);
        }
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_position, "id", "tv_change_position"));
        if (findViewById3 != null) {
            findViewById3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_friends, "id", "tv_invite_friends"));
        if (findViewById4 != null) {
            findViewById4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel"));
        if (findViewById5 != null) {
            findViewById5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: TalkOnlineGuestClickOptionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TalkOnlineGuestClickOptionDialog.this.f4564c.invoke(a.CHANGE_POSITION);
            TalkOnlineGuestClickOptionDialog.this.dismiss();
        }
    }

    /* compiled from: TalkOnlineGuestClickOptionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TalkOnlineGuestClickOptionDialog.this.f4564c.invoke(a.INVITE_FRIENDS);
            TalkOnlineGuestClickOptionDialog.this.dismiss();
        }
    }

    /* compiled from: TalkOnlineGuestClickOptionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TalkOnlineGuestClickOptionDialog.this.dismiss();
        }
    }
}
