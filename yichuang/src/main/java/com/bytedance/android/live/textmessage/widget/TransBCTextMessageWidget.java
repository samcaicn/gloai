package com.bytedance.android.live.textmessage.widget;

import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.i.e;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TransBCTextMessageWidget extends RoomRecyclableWidget implements Observer<d>, f, ITextMessageView {
    private e a;
    private boolean b = true;

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i) {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i, boolean z) {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(b bVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    public void a(Object... objArr) {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public int b() {
        return 0;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(int i, boolean z) {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c() {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c(int i, boolean z) {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void d() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public boolean e() {
        return this.b;
    }

    public void a(d dVar) {
        e eVar;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_normal_gift_end_event")) {
            a((ag) ZeusTransformUtils.preCheckCast(dVar.b(), ag.class, "com.byted.broadcast.lite"));
        } else if (a.equals("cmd_show_dynamic_emoji_in_comment") && (eVar = this.a) != null) {
            eVar.onMessage((b) ZeusTransformUtils.preCheckCast(dVar.b(), b.class, "com.byted.broadcast.lite"));
        }
    }

    public void b(Object... objArr) {
        e eVar = new e(MessageSceneType.AUDIENCE_COMMENT_SECTION);
        this.a = eVar;
        eVar.a((ITextMessageView) this);
        a(com.bytedance.android.live.textmessage.b.a.class);
        this.dataCenter.b("data_normal_gift_end_event", this).b("cmd_show_dynamic_emoji_in_comment", this);
        this.dataCenter.a("data_room_text_message_presenter", this.a);
    }

    private <T> void a(Class<T> cls) {
        com.bytedance.android.livesdk.ak.a.a().a((Class) cls).compose(getAutoUnbindTransformer()).subscribe(new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TransBCTextMessageWidget$BymWrXrbOHP2cj7yUy88balS0cI
            public final void accept(Object obj) {
                TransBCTextMessageWidget.this.a(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.textmessage.b.a.class)) {
            a((com.bytedance.android.live.textmessage.b.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.textmessage.b.a.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        this.dataCenter.a(this);
        e eVar = this.a;
        if (eVar != null) {
            eVar.detachView();
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(eg egVar) {
        if (this.dataCenter != null) {
            this.dataCenter.a("data_screen_message", egVar);
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(String str) {
        if (str.isEmpty()) {
            return;
        }
        com.bytedance.android.livesdk.message.model.e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.j = 2;
        a.g = 2;
        this.a.onMessage(a);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(String str) {
        if (str.isEmpty()) {
            return;
        }
        com.bytedance.android.livesdk.message.model.e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.j = 2;
        a.g = 1;
        this.a.onMessage(a);
    }

    private void a(ag agVar) {
        if (!isViewValid() || agVar == null) {
            return;
        }
        User f = agVar.f();
        String g = agVar.g();
        long h = agVar.h();
        if (g == null || f == null) {
            return;
        }
        az azVar = new az();
        azVar.a(f);
        azVar.a(g);
        azVar.a(h);
        azVar.b(((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue());
        azVar.setBaseMessage(agVar.e());
        azVar.a(agVar.j());
        e eVar = this.a;
        if (eVar != null) {
            eVar.onMessage(azVar);
        }
    }

    public void a(com.bytedance.android.live.textmessage.b.a aVar) {
        dr drVar = aVar.a;
        if (drVar == null || !"6".equals(drVar.i())) {
            return;
        }
        this.dataCenter.a("cmd_do_send_message", new com.bytedance.android.livesdk.interactivity.api.a.a.a(drVar.h()));
        e eVar = this.a;
        if (eVar != null) {
            eVar.a((BaseMessage) drVar);
        }
    }
}
