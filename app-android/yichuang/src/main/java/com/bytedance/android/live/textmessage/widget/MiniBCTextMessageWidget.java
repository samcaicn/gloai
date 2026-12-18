package com.bytedance.android.live.textmessage.widget;

import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DefaultItemAnimator;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.foldstrategy.a.a;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.textaudio.TextAudioManagerGetHelper;
import com.bytedance.android.live.textmessage.ui.TextMessageRVFoldAnimator;
import com.bytedance.android.live.textmessage.ui.c;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentPlayClickEvent;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.e;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MiniBCTextMessageWidget extends RoomRecyclableWidget implements Observer<d>, a, WeakHandler.IHandler {
    private LiveMessageRecyclerView b;
    private com.bytedance.android.live.textmessage.a_.a d;
    private SmoothLinearLayoutManager e;
    private com.bytedance.android.live.textmessage.i.a f;
    private com.bytedance.android.live.textmessage.i.d g;
    private Room i;
    private int a = 100;
    private TextMessageRVFoldAnimator c = null;
    private boolean j = false;
    private boolean k = false;
    private final WeakHandler l = new WeakHandler(Looper.getMainLooper(), this);

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(b bVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c() {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void d() {
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public boolean e() {
        return true;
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

    public void handleMsg(Message message) {
        if (message == null || 1 != message.what) {
            return;
        }
        this.j = true;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_room_mini_text_message, "layout", "ttlive_room_mini_text_message");
    }

    public void a(d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_normal_gift_end_event")) {
            a((ag) ZeusTransformUtils.preCheckCast(dVar.b(), ag.class, "com.byted.broadcast.lite"));
        } else if (a.equals("data_pre_show_keyboard")) {
            this.b.clearFocus();
        }
    }

    public void a(Object... objArr) {
        this.a = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TEXT_WIDGET_SCROLL_SPEED.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.b = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_view, "id", "messages_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(this.context, 1, false);
        this.e = smoothLinearLayoutManager;
        smoothLinearLayoutManager.a(1.0f);
        this.b.setLayoutManager(this.e);
        this.b.addItemDecoration(new c(1, (int) UIUtils.dip2Px(this.context, 4.0f)));
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(0L);
        defaultItemAnimator.setMoveDuration(0L);
        defaultItemAnimator.setRemoveDuration(0L);
    }

    public void b(Object... objArr) {
        j();
        this.c = null;
        this.b.setItemAnimator(null);
        com.bytedance.android.live.textmessage.a_.a aVar = new com.bytedance.android.live.textmessage.a_.a();
        this.d = aVar;
        this.b.setAdapter(aVar);
        if (this.dataCenter.e("data_room_id") == null) {
            return;
        }
        com.bytedance.android.live.textmessage.i.d dVar = (com.bytedance.android.live.textmessage.i.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room_text_message_presenter", (Object) null), com.bytedance.android.live.textmessage.i.d.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.textmessage.i.d dVar2 = new com.bytedance.android.live.textmessage.i.d(((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue(), MessageSceneType.AUDIENCE_COMMENT_SECTION, false, dVar != null ? dVar.d() : null);
        this.g = dVar2;
        if (dVar != null) {
            dVar2.b(true);
        }
        this.i = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.textmessage.i.a aVar2 = new com.bytedance.android.live.textmessage.i.a(true, this.g.d(), TextAudioManagerGetHelper.a(getH()));
        this.f = aVar2;
        aVar2.a2((ITextMessageView) this);
        this.d.a(LayoutInflater.from(this.context));
        this.d.a(this.g.d());
        this.d.a(this.i);
        this.d.notifyDataSetChanged();
        this.b.post(new Runnable() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$MiniBCTextMessageWidget$7cYLfXkt7pd89X8X7x3zFF3QUJM
            @Override // java.lang.Runnable
            public final void run() {
                MiniBCTextMessageWidget.this.k();
            }
        });
        this.g.a((a) this);
        a(com.bytedance.android.live.textmessage.b.a.class);
        a(AudioCommentPlayClickEvent.class);
        a(AudioCommentStopPlayEvent.class);
        this.dataCenter.b("data_normal_gift_end_event", this).a("data_pre_show_keyboard", this);
        this.j = true;
        c("onLoad");
        this.dataCenter.a("text_msg_widget_ready", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.b.smoothScrollToPosition(this.d.getItemCount());
    }

    public void onResume() {
        com.bytedance.android.live.textmessage.a_.a aVar;
        super.onResume();
        LiveMessageRecyclerView liveMessageRecyclerView = this.b;
        if (liveMessageRecyclerView == null || (aVar = this.d) == null) {
            return;
        }
        liveMessageRecyclerView.smoothScrollToPosition(aVar.getItemCount() - 1);
    }

    private void j() {
        com.ss.android.ugc.a.a.a.a.a((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), this.k);
        if (this.k) {
            com.ss.android.ugc.a.a.a.a.a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v3, "layout", "ttlive_item_chat_room_message_v3"), 4);
        } else {
            com.ss.android.ugc.a.a.a.a.a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v2, "layout", "ttlive_item_chat_room_message_v2"), 4);
        }
        com.ss.android.ugc.a.a.a.a.a(ZeusTransformUtils.mapRes(R.layout.ttlive_room_rich_chat_message_v2, "layout", "ttlive_room_rich_chat_message_v2"), 4);
        com.ss.android.ugc.a.a.a.a.a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_audio_message, "layout", "ttlive_item_chat_room_audio_message"), 4);
    }

    private void c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "TEXT_MESSAGE_WIDGET_STATUS");
        hashMap.put("reason", str);
        hashMap.put("view_status", this.contentView.getVisibility() == 0 ? "visible" : "gone");
        j.b().b("ttlive_msg", hashMap);
    }

    private <T> void a(Class<T> cls) {
        com.bytedance.android.livesdk.ak.a.a().a((Class) cls).compose(getAutoUnbindTransformer()).subscribe(new Consumer<T>() { // from class: com.bytedance.android.live.textmessage.widget.MiniBCTextMessageWidget.1
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.textmessage.b.a.class)) {
                    MiniBCTextMessageWidget.this.a((com.bytedance.android.live.textmessage.b.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.textmessage.b.a.class, "com.byted.broadcast.lite"));
                }
            }
        });
    }

    public void a_() {
        c("onUnload");
        com.ss.android.ugc.a.a.a.a.a();
        this.dataCenter.a(this);
        com.bytedance.android.live.textmessage.i.d dVar = this.g;
        if (dVar != null) {
            dVar.detachView();
        }
        com.bytedance.android.live.textmessage.util.b.a(this.b, this.d, this.c);
        com.bytedance.android.live.textmessage.i.a aVar = this.f;
        if (aVar != null) {
            aVar.detachView();
            this.f = null;
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i) {
        this.d.notifyItemRangeRemoved(0, i);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i, boolean z) {
        this.d.notifyItemRemoved(i);
        if (i != this.d.getItemCount()) {
            com.bytedance.android.live.textmessage.a_.a aVar = this.d;
            aVar.notifyItemRangeChanged(i, aVar.getItemCount() - i);
        }
        this.b.smoothScrollToPosition(this.d.getItemCount() - 1);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(int i, boolean z) {
        com.bytedance.android.live.textmessage.i.a aVar;
        this.e.a(this.j ? this.a : 1.0f);
        this.d.notifyItemInserted(i);
        this.b.smoothScrollToPosition(this.d.getItemCount() - 1);
        if (!ZeusTransformUtils.instanceOf(this.g.d().get(i), AudioChatTextMessage.class) || (aVar = this.f) == null) {
            return;
        }
        aVar.a((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(this.g.d().get(i), AudioChatTextMessage.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c(int i, boolean z) {
        this.e.a(this.j ? this.a : 1.0f);
        this.d.notifyItemChanged(i);
        this.b.smoothScrollToPosition(this.d.getItemCount() - 1);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(eg egVar) {
        if (this.dataCenter != null) {
            this.dataCenter.a("data_screen_message", egVar);
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public int b() {
        return this.containerView.getWidth();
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
        com.bytedance.android.live.textmessage.i.d dVar = this.g;
        if (dVar != null) {
            dVar.onMessage(azVar);
        }
    }

    public void a(com.bytedance.android.live.textmessage.b.a aVar) {
        dr drVar = aVar.a;
        if (drVar == null || !"6".equals(drVar.i())) {
            return;
        }
        this.dataCenter.a("cmd_do_send_message", new com.bytedance.android.livesdk.interactivity.api.a.a.a(drVar.h()));
        com.bytedance.android.live.textmessage.i.d dVar = this.g;
        if (dVar != null) {
            dVar.a((BaseMessage) drVar);
        }
    }

    public void q_() {
        super.q_();
        this.b.setAdapter(null);
        this.l.removeCallbacksAndMessages((Object) null);
    }

    public Boolean r_() {
        return Boolean.valueOf(!this.b.canScrollVertically(1));
    }

    public void s_() {
        this.b.smoothScrollToPosition(this.d.getItemCount());
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(String str) {
        if (str.isEmpty()) {
            return;
        }
        e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.j = 2;
        a.g = 2;
        this.g.onMessage(a);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(String str) {
        if (str.isEmpty()) {
            return;
        }
        e a = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a.j = 2;
        a.g = 1;
        this.g.onMessage(a);
    }

    @Override // com.bytedance.android.live.textmessage.widget.a
    public com.bytedance.android.live.textmessage.foldstrategy.a.a f() {
        TextMessageRVFoldAnimator textMessageRVFoldAnimator = this.c;
        return textMessageRVFoldAnimator == null ? a.CC.c() : textMessageRVFoldAnimator;
    }
}
