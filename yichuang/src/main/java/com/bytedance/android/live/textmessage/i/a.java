package com.bytedance.android.live.textmessage.i;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.textaudio.ITextAudioManager;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: AudioMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<ITextMessageView> implements ITextAudioManager.b {
    private List<com.bytedance.android.livesdk.chatroom.textmessage.b> a;
    private boolean b;
    private boolean e;
    private boolean f;
    private ITextAudioManager g;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(ITextMessageView iTextMessageView) {
        a2((ITextMessageView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, j.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((ITextMessageView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    public a(boolean z, List<com.bytedance.android.livesdk.chatroom.textmessage.b> list, ITextAudioManager iTextAudioManager) {
        List<com.bytedance.android.livesdk.chatroom.textmessage.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ITextAudioManager iTextAudioManager2 = (ITextAudioManager) ZeusTransformUtils.wrapperContextForParams(iTextAudioManager, ITextAudioManager.class, "com.byted.broadcast.lite");
        this.e = false;
        this.f = false;
        this.b = z;
        this.a = list2;
        this.g = iTextAudioManager2;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(ITextMessageView iTextMessageView) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, ITextMessageView.class, "com.byted.broadcast.lite"));
        this.g.a(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        this.g.b(this);
        C0024a c = c();
        if (c == null || TextUtils.isEmpty(c.getA())) {
            return;
        }
        Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.a.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class)) {
                com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(bVar.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(dVar.d, c.getA()) || TextUtils.equals(dVar.c, c.getA())) {
                    dVar.g = 1;
                    return;
                }
            }
        }
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b(boolean z) {
        this.f = z;
        if (z) {
            this.g.a();
        }
    }

    public void a(Context context, String str) {
        this.g.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), b(str));
    }

    public void a(Context context, String str, boolean z) {
        this.g.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), b(str));
    }

    public void a() {
        this.g.a();
    }

    public String y_() {
        C0024a c = c();
        return c == null ? "" : c.getA();
    }

    public void a(AudioChatTextMessage audioChatTextMessage) {
        Room room;
        if (this.e || this.f || this.g.b() || !this.b || this.c == null || (room = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null || room.isThirdParty || !((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_room_audio_comment_enable", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_room_audio_comment_auto_play", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.g.b() || TextUtils.isEmpty(((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).c)) {
            return;
        }
        a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), ((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).c, true);
    }

    private void a(String str) {
        if (this.e || this.f || this.g.b()) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.a.size()) {
                i = -1;
                break;
            }
            if (ZeusTransformUtils.instanceOf(this.a.get(i), AudioChatTextMessage.class)) {
                com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(dVar.d, str) || TextUtils.equals(dVar.c, str)) {
                    break;
                }
            }
            i++;
        }
        if (i == -1) {
            return;
        }
        while (i < this.a.size()) {
            if (ZeusTransformUtils.instanceOf(this.a.get(i), AudioChatTextMessage.class)) {
                com.bytedance.android.livesdk.message.model.d dVar2 = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                if (dVar2.g == 0) {
                    a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), dVar2.c, false);
                    return;
                }
            }
            i++;
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager.b
    public void a(ITextAudioManager.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, C0024a.class)) {
            ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(aVar.getA());
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager.b
    public void b(ITextAudioManager.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, C0024a.class)) {
            ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).b(aVar.getA());
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager.b
    public void c(ITextAudioManager.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, C0024a.class)) {
            ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).b(aVar.getA());
            a(aVar.getA());
        }
    }

    private C0024a b(String str) {
        return new C0024a(str);
    }

    private C0024a c() {
        ITextAudioManager.a f = this.g.getF();
        if (ZeusTransformUtils.instanceOf(f, C0024a.class)) {
            return (C0024a) ZeusTransformUtils.preCheckCast(f, C0024a.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioMessagePresenter.java */
    /* renamed from: com.bytedance.android.live.textmessage.i.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0024a extends ITextAudioManager.a {
        C0024a(String str) {
            super(str);
        }
    }
}
