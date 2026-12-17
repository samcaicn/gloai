package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkApplyDialogFragment;
import com.bytedance.android.live.liveinteract.plantform.core.u;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IAudioTalkService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 /2\u00020\u0001:\u0001/J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\fH&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\bH&J\b\u0010\u001a\u001a\u00020\bH&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J \u0010!\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\fH&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020&H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020(H&J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u0005H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\bH&J\u0016\u0010.\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¨\u00060"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/IAudioTalkService;", "", "accept", "", "id", "", "secUid", "canSilenceSelf", "", "cancelApply", "checkAndApply", "position", "", "applySource", "disconnect", "disconnectSource", "finishAudioTalk", "getLinkUserInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenter;", "getReadWaitingListNum", "invite", "roomId", "", "targetUser", "Lcom/bytedance/android/live/base/model/user/User;", "isEngineOn", "isInvited", "registerLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$Callback;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "removeInviteCallback", "removePermitCallback", "reply", "openUserId", "replyType", "resetReadWaitingList", "setInviteCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$InviteCallback;", "setPermitCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$PermitCallback;", "showGuestListPanel", "fromGuide", "requestPage", "switchAudioByClient", "isSilence", "unregisterLinkUserCallback", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IAudioTalkService {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4577a = a.f4578a;

    void a(int i, int i2);

    void a(long j, String str, int i);

    void a(AudioTalkApplyDialogFragment.b bVar);

    void a(boolean z, String str);

    void b(String str, String str2);

    u k();

    void l();

    int m();

    void n();

    /* compiled from: IAudioTalkService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/IAudioTalkService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/IAudioTalkService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4578a = new a();

        private a() {
        }

        public final IAudioTalkService a() {
            r<IAudioTalkService> a2;
            g a3 = j.a("audio_talk_context");
            if (!ZeusTransformUtils.instanceOf(a3, AudioTalkDataContext.class)) {
                a3 = null;
            }
            AudioTalkDataContext audioTalkDataContext = (AudioTalkDataContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((AudioTalkDataContext) ZeusTransformUtils.preCheckCast(a3, AudioTalkDataContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), AudioTalkDataContext.class, "com.byted.broadcast.lite");
            if (audioTalkDataContext == null || (a2 = audioTalkDataContext.a()) == null) {
                return null;
            }
            return (IAudioTalkService) ZeusTransformUtils.preCheckCast(a2.c(), IAudioTalkService.class, "com.byted.broadcast.lite");
        }
    }
}
