package com.bytedance.android.livesdk.interactivity.comment;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.jsbridge.event.e;
import com.bytedance.android.live.browser.jsbridge.event.r;
import com.bytedance.android.live.browser.jsbridge.event.s;
import com.bytedance.android.live.browser.jsbridge.event.t;
import com.bytedance.android.live.browser.jsbridge.event.u;
import com.bytedance.android.live.profit.api.Profit;
import com.bytedance.android.live.profit.privilege.model.PrivilegeBarrageResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.model.AudioChatResult;
import com.bytedance.android.livesdk.chatroom.model.Barrage;
import com.bytedance.android.livesdk.chatroom.model.ChatResult;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconGrayCommand;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.d;
import com.bytedance.android.livesdk.message.model.e;
import com.bytedance.android.livesdk.message.model.ef;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.HashMap;

/* compiled from: CommentPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<InterfaceC0150a> implements g {
    private Room f;
    private CompositeDisposable i;
    private boolean a = true;
    private boolean b = true;
    private int e = 0;
    private boolean g = true;
    private boolean h = true;

    /* compiled from: CommentPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0150a extends j {
        void a(r rVar, d dVar);

        void a(r rVar, e eVar);

        void a(s sVar, PrivilegeBarrageResponse privilegeBarrageResponse);

        void a(s sVar, Barrage barrage);

        void a(u uVar, com.bytedance.android.livesdk.message.model.s sVar);

        void a(Exception exc);

        void a(Exception exc, int i);

        void a(Exception exc, e eVar);

        void c();

        void c(boolean z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(InterfaceC0150a interfaceC0150a) {
        a2((InterfaceC0150a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(interfaceC0150a, j.class, "com.byted.broadcast.lite"), InterfaceC0150a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((InterfaceC0150a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), InterfaceC0150a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(InterfaceC0150a interfaceC0150a) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(interfaceC0150a, InterfaceC0150a.class, "com.byted.broadcast.lite"));
        this.f = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.a = true;
        this.b = true;
        if (this.d != null) {
            this.d.a(MessageType.ROOM_VERIFY.getIntType(), this);
        }
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.i = compositeDisposable2;
        compositeDisposable2.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.e.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$5lkKoYoZYhDQWPV7wE-T37fiEo4
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.browser.jsbridge.event.e eVar) throws Exception {
        com.bytedance.android.live.browser.jsbridge.event.e eVar2 = (com.bytedance.android.live.browser.jsbridge.event.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.live.browser.jsbridge.event.e.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || eVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(eVar2, u.class)) {
            a((u) ZeusTransformUtils.preCheckCast(eVar2, u.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(eVar2, s.class)) {
            a((s) ZeusTransformUtils.preCheckCast(eVar2, s.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.f = null;
        this.i = null;
    }

    public void a(String str, e.a aVar, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("from_voice_panel", Boolean.valueOf(z));
        hashMap.put("live.intent.extra.ENTER_LIVE_SOURCE", str2);
        a(new u(str, aVar, hashMap));
    }

    public void a(final String str, final long j, final boolean z) {
        int i;
        d a;
        final r rVar = new r(str, e.a.b, new HashMap());
        if (this.i == null || TextUtils.isEmpty(str) || (i = this.e) > 2) {
            com.bytedance.android.livesdk.ak.a.a().a(new t(rVar, false));
            return;
        }
        this.e = i + 1;
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.c.e("data_user_in_room"), h.class, "com.byted.broadcast.lite");
        if (hVar == null) {
            hVar = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        }
        h hVar2 = hVar;
        if (z) {
            a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
            ((com.bytedance.android.livesdk.message.model.e) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.livesdk.message.model.e.class, "com.byted.broadcast.lite")).j = 1;
        } else {
            a = com.bytedance.android.livesdk.chatroom.bl.b.a(this.f.getId(), str, j, hVar2);
            a.b(1);
        }
        a.a(2);
        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a(rVar, a);
        this.i.add(com.bytedance.android.livesdk.interactivity.api.comment.event.b.a(this.f.getId(), j, new TypedFile("application/octet-stream", new File(str))).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$Z0VANUiZX4SsW9lNFYZLNXG0r7o
            public final void accept(Object obj) {
                a.this.a(rVar, str, z, j, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$k05J2j8LP8i8qGVGdpm9gETkw_Y
            public final void accept(Object obj) {
                a.this.a(rVar, str, z, j, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(r rVar, String str, boolean z, long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.e--;
        com.bytedance.android.livesdk.ak.a.a().a(new t(rVar, true));
        if (getViewInterface() == null) {
            return;
        }
        AudioChatResult audioChatResult = (AudioChatResult) ZeusTransformUtils.preCheckCast(dVar.data, AudioChatResult.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.message.model.e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.l = z;
        a.h = String.valueOf(audioChatResult.getA());
        a.f = 0;
        a.b = audioChatResult.getB();
        a.j = 13;
        a.e = j;
        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a(rVar, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(r rVar, String str, boolean z, long j, Throwable th) throws Exception {
        this.e--;
        com.bytedance.android.livesdk.ak.a.a().a(new t(rVar, false));
        if (getViewInterface() == null) {
            return;
        }
        com.bytedance.android.livesdk.message.model.e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.l = z;
        a.f = 1;
        a.j = 1;
        a.e = j;
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"), a);
        }
    }

    public void a(String str, int i, e.a aVar, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("live.intent.extra.ENTER_LIVE_SOURCE", str2);
        a(new s(str, i, aVar, hashMap));
    }

    public void a(final u uVar) {
        if (this.i == null || TextUtils.isEmpty(uVar.a()) || !this.b) {
            com.bytedance.android.livesdk.ak.a.a().a(new t(uVar, false));
            return;
        }
        String str = ZeusTransformUtils.instanceOf(uVar.c().get("live.intent.extra.ENTER_LIVE_SOURCE"), String.class) ? (String) ZeusTransformUtils.preCheckCast(uVar.c().get("live.intent.extra.ENTER_LIVE_SOURCE"), String.class, "com.byted.broadcast.lite") : null;
        this.b = false;
        this.i.add(com.bytedance.android.livesdk.interactivity.api.comment.event.b.a(uVar.a(), this.f.getId(), this.f.getRequestId(), str).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$OHjaBHKSLzOrOKqmmlaRItnqzBg
            public final void accept(Object obj) {
                a.this.a(uVar, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$mJWAMHGlcntnqFGYMJ2eMkR86X4
            public final void accept(Object obj) {
                a.this.a(uVar, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(u uVar, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(uVar, true));
        this.b = true;
        if (getViewInterface() == null) {
            return;
        }
        ChatResult chatResult = (ChatResult) ZeusTransformUtils.preCheckCast(dVar.data, ChatResult.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.message.model.s a = com.bytedance.android.livesdk.chatroom.bl.b.a(this.f.getId(), chatResult, chatResult.getUser(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a());
        a.a(String.valueOf(chatResult.getMsgId()));
        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a(uVar, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(u uVar, Throwable th) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(uVar, false));
        this.b = true;
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(th, Exception.class)) {
            ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(final s sVar) {
        if (this.i == null || TextUtils.isEmpty(sVar.a()) || !this.a) {
            com.bytedance.android.livesdk.ak.a.a().a(new t(sVar, false));
            return;
        }
        String str = ZeusTransformUtils.instanceOf(sVar.d().get("live.intent.extra.ENTER_LIVE_SOURCE"), String.class) ? (String) ZeusTransformUtils.preCheckCast(sVar.d().get("live.intent.extra.ENTER_LIVE_SOURCE"), String.class, "com.byted.broadcast.lite") : null;
        this.a = false;
        if (sVar.b() > 0) {
            this.i.add(Profit.c().a(sVar.a(), sVar.b()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$oB_E4vyY2Mp66QrVbvK3aIWBQXM
                public final void accept(Object obj) {
                    a.this.a(sVar, (PrivilegeBarrageResponse) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$aAvUPQS2DEx54ghE2oPVqMoyd3I
                public final void accept(Object obj) {
                    a.this.b(sVar, (Throwable) obj);
                }
            }));
        } else {
            this.i.add(com.bytedance.android.livesdk.interactivity.api.comment.event.b.b(sVar.a(), this.f.getId(), this.f.getRequestId(), str).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$2_gD11vkgxzl_p1EzLevvo_NPQQ
                public final void accept(Object obj) {
                    a.this.a(sVar, (com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$a$t9dGzhctXQNj_FENWUNWdk-I88o
                public final void accept(Object obj) {
                    a.this.a(sVar, (Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s sVar, PrivilegeBarrageResponse privilegeBarrageResponse) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(sVar, true));
        this.a = true;
        if (getViewInterface() == null) {
            return;
        }
        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a(sVar, privilegeBarrageResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(s sVar, Throwable th) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(sVar, false));
        this.a = true;
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(th, Exception.class)) {
            ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"), sVar.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s sVar, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(sVar, true));
        this.a = true;
        if (getViewInterface() == null) {
            return;
        }
        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a(sVar, (Barrage) ZeusTransformUtils.preCheckCast(dVar.data, Barrage.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s sVar, Throwable th) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new t(sVar, false));
        this.a = true;
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(th, Exception.class)) {
            ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"), sVar.b());
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, i.class)) {
            return;
        }
        if (AnonymousClass1.a[((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType().ordinal()] == 1 && ZeusTransformUtils.instanceOf(bVar2, ef.class)) {
            ef efVar = (ef) ZeusTransformUtils.preCheckCast(bVar2, ef.class, "com.byted.broadcast.lite");
            int i = efVar.a;
            if (i == 12) {
                Room room = this.f;
                if (room != null && room.mRoomAuthStatus != null) {
                    this.f.mRoomAuthStatus.enableDigg = false;
                }
                b(8);
                return;
            }
            if (i != 13) {
                switch (i) {
                    case 3:
                        this.g = false;
                        Room room2 = this.f;
                        if (room2 != null && room2.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableChat = false;
                        }
                        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).c();
                        return;
                    case 4:
                        this.g = true;
                        Room room3 = this.f;
                        if (room3 != null && room3.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableChat = true;
                        }
                        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).c();
                        return;
                    case 5:
                        this.h = false;
                        Room room4 = this.f;
                        if (room4 != null && room4.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableDanmaku = false;
                        }
                        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).c(this.h);
                        return;
                    case 6:
                        this.h = true;
                        Room room5 = this.f;
                        if (room5 != null && room5.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableDanmaku = true;
                        }
                        ((InterfaceC0150a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0150a.class, "com.byted.broadcast.lite")).c(this.h);
                        return;
                    case 7:
                        Room room6 = this.f;
                        if (room6 != null && room6.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableGift = false;
                        }
                        a(8);
                        return;
                    case 8:
                        Room room7 = this.f;
                        if (room7 != null && room7.mRoomAuthStatus != null) {
                            this.f.mRoomAuthStatus.enableGift = true;
                        }
                        a(0);
                        return;
                    default:
                        switch (i) {
                            case 21:
                                Room room8 = this.f;
                                if (room8 != null) {
                                    room8.setTitle(efVar.b);
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_title", efVar.b);
                                    return;
                                }
                                return;
                            case 22:
                                Room room9 = this.f;
                                if (room9 != null) {
                                    room9.shortTitle = efVar.b;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_short_title", efVar.b);
                                    return;
                                }
                                return;
                            case 23:
                                Room room10 = this.f;
                                if (room10 != null) {
                                    room10.introduction = efVar.b;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_introduction", efVar.b);
                                    return;
                                }
                                return;
                            case 24:
                                Room room11 = this.f;
                                if (room11 != null && room11.mRoomAuthStatus != null) {
                                    this.f.mRoomAuthStatus.enableBanner = 2;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_banner_status", false);
                                    return;
                                }
                                return;
                            case NormalGiftView.INVALIDATE_DELAYED_TIME /* 25 */:
                                Room room12 = this.f;
                                if (room12 != null && room12.mRoomAuthStatus != null) {
                                    this.f.mRoomAuthStatus.enableBanner = 1;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_banner_status", true);
                                    return;
                                }
                                return;
                            case 26:
                                Room room13 = this.f;
                                if (room13 != null && room13.mRoomAuthStatus != null) {
                                    this.f.mRoomAuthStatus.enableAudioComment = 1;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_audio_comment_enable", true);
                                    return;
                                }
                                return;
                            case 27:
                                Room room14 = this.f;
                                if (room14 != null && room14.mRoomAuthStatus != null) {
                                    this.f.mRoomAuthStatus.enableAudioComment = 2;
                                }
                                if (this.c != null) {
                                    this.c.a("data_room_audio_comment_enable", false);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                }
            }
            Room room15 = this.f;
            if (room15 != null && room15.mRoomAuthStatus != null) {
                this.f.mRoomAuthStatus.enableDigg = true;
            }
            b(0);
        }
    }

    /* compiled from: CommentPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.ROOM_VERIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void a(int i) {
        if (this.c != null) {
            this.c.a("data_room_gift_status", Boolean.valueOf(i == 0));
        }
        IconGrayCommand iconGrayCommand = new IconGrayCommand(i != 0);
        al.e().a(ToolbarButton.GIFT, iconGrayCommand);
        al.e().a(ToolbarButton.FAST_GIFT, iconGrayCommand);
        com.bytedance.android.livesdk.u.j b = com.bytedance.android.livesdk.u.j.b();
        StringBuilder sb = new StringBuilder();
        sb.append("Gift icon status changed, visiable:");
        sb.append(i == 0);
        sb.append(", reason:CommentPresenter sendGiftVisibilityCommand");
        b.b("ttlive_gift", sb.toString());
    }

    private void b(int i) {
        al.e().a(ToolbarButton.DIVIDER, i);
    }
}
