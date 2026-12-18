package com.bytedance.android.live.textmessage.widget;

import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.foldstrategy.a.a;
import com.bytedance.android.live.textmessage.i.c;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.textaudio.TextAudioManagerGetHelper;
import com.bytedance.android.live.textmessage.ui.TextMessageRVFoldAnimator;
import com.bytedance.android.live.textmessage.viewholder.OfficialChannelAnchorViewHolder;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentPlayClickEvent;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.cx;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.e;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadcastStream;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BCTextMessageWidget extends RoomRecyclableWidget implements Observer<d>, f, com.bytedance.android.live.textmessage.widget.a, WeakHandler.IHandler {
    private static final String a = "BCTextMessageWidget";
    private LiveMessageRecyclerView c;
    private View d;
    private TextView e;
    private com.bytedance.android.live.textmessage.a_.a f;
    private SmoothLinearLayoutManager g;
    private com.bytedance.android.live.textmessage.i.d i;
    private com.bytedance.android.live.textmessage.i.a j;
    private c k;
    private TextMessageRVFoldAnimator l;
    private IBroadcastStream n;
    private Room q;
    private boolean w;
    private FrameLayout y;
    private int b = 100;
    private a m = a.NORMAL;
    private int o = 0;
    private int p = 0;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;
    private final WeakHandler u = new WeakHandler(Looper.getMainLooper(), this);
    private boolean v = false;
    private boolean x = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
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
        this.r = true;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public boolean e() {
        return this.x;
    }

    @Override // com.bytedance.android.live.textmessage.widget.a
    public com.bytedance.android.live.textmessage.foldstrategy.a.a f() {
        TextMessageRVFoldAnimator textMessageRVFoldAnimator = this.l;
        return textMessageRVFoldAnimator == null ? a.CC.c() : textMessageRVFoldAnimator;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, cx.class)) {
            final cx cxVar = (cx) ZeusTransformUtils.preCheckCast(bVar2, cx.class, "com.byted.broadcast.lite");
            long a2 = (cxVar.b - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000)) - 60;
            com.bytedance.android.live.core.b_.a.e(a, "mic room: anchor delay = " + a2);
            if (a2 <= 0) {
                return;
            }
            ((y) ZeusTransformUtils.preCheckCast(Observable.timer(a2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$vhP9QygvcXxkEXs58aQH7b1pjsI
                public final void accept(Object obj) {
                    BCTextMessageWidget.this.a(cxVar, (Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$9SkyW2VPoTxjevcCnLWalUgtIwA
                public final void accept(Object obj) {
                    BCTextMessageWidget.c((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(cx cxVar, Long l) throws Exception {
        a(cxVar);
    }

    private void a(cx cxVar) {
        LayoutInflater from = LayoutInflater.from(this.context);
        this.y.removeAllViews();
        final TextView a2 = OfficialChannelAnchorViewHolder.a(cxVar, ZeusTransformUtils.inflate(from, ZeusTransformUtils.mapRes(R.layout.ttlive_room_message_official_channel_anchor, "layout", "ttlive_room_message_official_channel_anchor"), this.y, "com.byted.broadcast.lite"), null, null, null, null);
        this.y.setVisibility(0);
        ((y) ZeusTransformUtils.preCheckCast(g.a.a(1L, TimeUnit.SECONDS).take(61L).map(new Function() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$TgdEYdwx0loGYwZMyz_itREpPck
            public final Object apply(Object obj) {
                Long a3;
                a3 = BCTextMessageWidget.a((Long) obj);
                return a3;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$xGvbRCfu0noe73lEZ-HNXMnSDFQ
            public final void accept(Object obj) {
                BCTextMessageWidget.this.a(a2, (Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$eCeW-NTaefppGLnw1rJ6IDPe620
            public final void accept(Object obj) {
                BCTextMessageWidget.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TextView textView, Long l) throws Exception {
        if (l.longValue() <= 0) {
            this.y.setVisibility(8);
        } else {
            textView.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_official_channel_anchor_time, "string", "ttlive_official_channel_anchor_time"), new Object[]{l}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        this.y.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        NORMAL,
        FOCUS;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_room_text_message, "layout", "ttlive_room_text_message");
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1833053846:
                if (a2.equals("data_normal_gift_end_event")) {
                    c = 0;
                    break;
                }
                break;
            case -1664950974:
                if (a2.equals("data_bottom_right_banner_container_state")) {
                    c = 1;
                    break;
                }
                break;
            case -1548871708:
                if (a2.equals("cmd_hide_in_douyin_commerce")) {
                    c = 2;
                    break;
                }
                break;
            case -1357019912:
                if (a2.equals("data_pre_show_keyboard")) {
                    c = 3;
                    break;
                }
                break;
            case 309908432:
                if (a2.equals("data_media_introduction_showing")) {
                    c = 4;
                    break;
                }
                break;
            case 1165250971:
                if (a2.equals("cmd_show_dynamic_emoji_in_comment")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a((ag) ZeusTransformUtils.preCheckCast(dVar.b(), ag.class, "com.byted.broadcast.lite"));
                return;
            case 1:
                if (ZeusTransformUtils.instanceOf(dVar.b(), Integer.class)) {
                    b(((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                    return;
                }
                return;
            case 2:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                } else {
                    this.contentView.setVisibility(0);
                }
                c("onChanged");
                return;
            case 3:
                this.c.clearFocus();
                return;
            case 4:
                if (this.q.isMediaRoom() && this.q.getRoomAuthStatus() != null && this.q.getRoomAuthStatus().enableChat) {
                    UIUtils.setViewVisibility(this.contentView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 4 : 0);
                    return;
                }
                return;
            case 5:
                com.bytedance.android.live.textmessage.i.d dVar2 = this.i;
                if (dVar2 != null) {
                    dVar2.onMessage((b) ZeusTransformUtils.preCheckCast(dVar.b(), b.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void a(Object... objArr) {
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TEXT_WIDGET_SCROLL_SPEED.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.c = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_view, "id", "messages_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_hint_layout, "id", "messages_hint_layout"));
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_hint_view, "id", "messages_hint_view")), TextView.class, "com.byted.broadcast.lite");
        if (AppConstants.IS_I18N && Build.VERSION.SDK_INT >= 17) {
            this.e.setTextDirection(4);
        }
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(this.context, 1, false);
        this.g = smoothLinearLayoutManager;
        smoothLinearLayoutManager.a(1.0f);
        if (com.bytedance.android.live.network.impl.utils.f.a().b()) {
            this.g.setStackFromEnd(true);
        }
        this.c.setLayoutManager(this.g);
        this.c.addItemDecoration(new com.bytedance.android.live.textmessage.ui.c(1, (int) UIUtils.dip2Px(this.context, 3.0f)));
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(0L);
        defaultItemAnimator.setMoveDuration(0L);
        defaultItemAnimator.setRemoveDuration(0L);
        this.c.setItemAnimator(this.l);
        this.c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.textmessage.widget.BCTextMessageWidget.1
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int findLastVisibleItemPosition;
                super.onScrolled(recyclerView, i, i2);
                if (i2 < -10) {
                    BCTextMessageWidget.this.v = true;
                }
                if (recyclerView.canScrollVertically(1)) {
                    if (!BCTextMessageWidget.this.s && (findLastVisibleItemPosition = BCTextMessageWidget.this.g.findLastVisibleItemPosition()) > BCTextMessageWidget.this.p) {
                        BCTextMessageWidget bCTextMessageWidget = BCTextMessageWidget.this;
                        bCTextMessageWidget.c(bCTextMessageWidget.o - (findLastVisibleItemPosition - BCTextMessageWidget.this.p));
                        BCTextMessageWidget.this.p = findLastVisibleItemPosition;
                        return;
                    }
                    return;
                }
                BCTextMessageWidget.this.a(a.NORMAL);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 1) {
                    BCTextMessageWidget.this.s = false;
                    BCTextMessageWidget.this.w = false;
                } else if (i == 0 && BCTextMessageWidget.this.s) {
                    BCTextMessageWidget.this.a(a.NORMAL);
                }
            }
        });
        this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$TzUIAK5-6bEVQ4DsEFbi9rueWL0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean a2;
                a2 = BCTextMessageWidget.this.a(view, motionEvent);
                return a2;
            }
        });
        this.c.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: com.bytedance.android.live.textmessage.widget.BCTextMessageWidget.2
            public boolean onFling(int i, int i2) {
                if (i2 != 0) {
                    return false;
                }
                if (!BCTextMessageWidget.this.c.canScrollVertically(1)) {
                    BCTextMessageWidget.this.a(a.NORMAL);
                    return false;
                }
                BCTextMessageWidget.this.a(a.FOCUS);
                int findLastVisibleItemPosition = BCTextMessageWidget.this.g.findLastVisibleItemPosition();
                if (findLastVisibleItemPosition <= BCTextMessageWidget.this.p) {
                    return false;
                }
                BCTextMessageWidget bCTextMessageWidget = BCTextMessageWidget.this;
                bCTextMessageWidget.c(bCTextMessageWidget.o - (findLastVisibleItemPosition - BCTextMessageWidget.this.p));
                BCTextMessageWidget.this.p = findLastVisibleItemPosition;
                return false;
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$BCTextMessageWidget$E3DOArxv3DZvjFMRR7ObrW-GlUE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BCTextMessageWidget.this.a(view);
            }
        });
        this.y = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_pinned_view, "id", "messages_pinned_view")), FrameLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (!this.c.canScrollVertically(1)) {
                a(a.NORMAL);
            } else {
                a(a.FOCUS);
                int findLastVisibleItemPosition = this.g.findLastVisibleItemPosition();
                int i = this.p;
                if (findLastVisibleItemPosition > i) {
                    c(this.o - (findLastVisibleItemPosition - i));
                    this.p = findLastVisibleItemPosition;
                }
            }
            if (this.v) {
                k();
            }
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.v = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (isViewValid()) {
            this.w = false;
            a(a.NORMAL);
        }
    }

    public void b(Object... objArr) {
        this.l = null;
        com.bytedance.android.live.textmessage.a_.a aVar = new com.bytedance.android.live.textmessage.a_.a();
        this.f = aVar;
        this.c.setAdapter(aVar);
        j();
        if (this.dataCenter.e("data_room_id") == null) {
            return;
        }
        this.i = new com.bytedance.android.live.textmessage.i.d(((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue(), MessageSceneType.AUDIENCE_COMMENT_SECTION, false);
        this.q = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.textmessage.i.a aVar2 = new com.bytedance.android.live.textmessage.i.a(true, this.i.d(), TextAudioManagerGetHelper.a(getH()));
        this.j = aVar2;
        aVar2.a2((ITextMessageView) this);
        this.f.a(LayoutInflater.from(this.context));
        this.f.a(this.i.d());
        this.f.a(this.q);
        this.f.notifyDataSetChanged();
        this.c.smoothScrollToPosition(this.f.getItemCount());
        this.i.a((com.bytedance.android.live.textmessage.widget.a) this);
        this.w = false;
        a(com.bytedance.android.live.textmessage.b.a.class);
        a(com.bytedance.android.live.liveinteract.api.b.a.d.class);
        a(com.bytedance.android.live.liveinteract.api.b.b.a_.class);
        a(AudioCommentPlayClickEvent.class);
        a(AudioCommentStopPlayEvent.class);
        this.dataCenter.b("data_normal_gift_end_event", this).b("cmd_hide_in_douyin_commerce", this).a("data_media_introduction_showing", this).a("data_pre_show_keyboard", this).a("data_bottom_right_banner_container_state", this).b("cmd_show_dynamic_emoji_in_comment", this);
        c(0);
        this.dataCenter.a("data_room_text_message_presenter", this.i);
        this.r = true;
        c("onLoad");
        this.dataCenter.a("text_msg_widget_ready", "");
        ViewGroup.LayoutParams layoutParams = this.containerView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class)) {
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = (int) UIUtils.dip2Px(this.context, 8.0f);
            this.containerView.setLayoutParams(layoutParams);
        }
        c cVar = new c();
        this.k = cVar;
        cVar.a2((ITextMessageView) this);
    }

    private void j() {
        com.ss.android.ugc.a.a.a.a.a((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), this.t);
        if (this.t) {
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
        com.bytedance.android.livesdk.ak.a.a().a((Class) cls).compose(getAutoUnbindTransformer()).subscribe(new Consumer<T>() { // from class: com.bytedance.android.live.textmessage.widget.BCTextMessageWidget.3
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.textmessage.b.a.class)) {
                    BCTextMessageWidget.this.a((com.bytedance.android.live.textmessage.b.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.textmessage.b.a.class, "com.byted.broadcast.lite"));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.liveinteract.api.b.a.d.class)) {
                    BCTextMessageWidget.this.a((com.bytedance.android.live.liveinteract.api.b.a.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.api.b.a.d.class, "com.byted.broadcast.lite"));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.liveinteract.api.b.b.a_.class)) {
                    BCTextMessageWidget.this.a((com.bytedance.android.live.liveinteract.api.b.b.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.api.b.b.a_.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(t, AudioCommentPlayClickEvent.class)) {
                    BCTextMessageWidget.this.a((AudioCommentPlayClickEvent) ZeusTransformUtils.preCheckCast(t, AudioCommentPlayClickEvent.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(t, AudioCommentStopPlayEvent.class)) {
                    BCTextMessageWidget.this.a((AudioCommentStopPlayEvent) ZeusTransformUtils.preCheckCast(t, AudioCommentStopPlayEvent.class, "com.byted.broadcast.lite"));
                }
            }
        });
    }

    private void b(int i) {
        if (l.b(((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 32)) {
            return;
        }
        if (i == 1) {
            ViewGroup.LayoutParams layoutParams = this.containerView.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class)) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                int dip2Px = (int) UIUtils.dip2Px(this.context, 128.0f);
                layoutParams2.width = -1;
                if (layoutParams2.rightMargin != dip2Px) {
                    layoutParams2.rightMargin = dip2Px;
                    this.containerView.setLayoutParams(layoutParams);
                    this.f.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            ViewGroup.LayoutParams layoutParams3 = this.containerView.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams3, RelativeLayout.LayoutParams.class)) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                int dip2Px2 = (int) UIUtils.dip2Px(this.context, 8.0f);
                layoutParams4.width = -1;
                if (layoutParams4.rightMargin != dip2Px2) {
                    layoutParams4.rightMargin = dip2Px2;
                    this.containerView.setLayoutParams(layoutParams3);
                    this.f.notifyDataSetChanged();
                }
            }
        }
    }

    public void a_() {
        c("onUnload");
        com.ss.android.ugc.a.a.a.a.a();
        this.dataCenter.a(this);
        com.bytedance.android.live.textmessage.i.d dVar = this.i;
        if (dVar != null) {
            dVar.detachView();
        }
        com.bytedance.android.live.textmessage.util.b.a(this.c, this.f, this.l);
        com.bytedance.android.live.textmessage.i.a aVar = this.j;
        if (aVar != null) {
            aVar.detachView();
            this.j = null;
        }
        c cVar = this.k;
        if (cVar != null) {
            cVar.detachView();
            this.k = null;
        }
        this.n = null;
        this.w = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        if (isViewValid()) {
            if (a.NORMAL == this.m || i <= 0) {
                this.d.setVisibility(4);
                this.o = 0;
                return;
            }
            this.o = i;
            this.e.setText(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_chat_message_hint, "string", "ttlive_chat_message_hint"), i < 100 ? String.valueOf(i) : "99+"));
            if (this.d.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
                translateAnimation.setDuration(100L);
                this.d.startAnimation(translateAnimation);
            }
            this.d.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (this.m == aVar || this.w) {
            return;
        }
        this.m = aVar;
        if (a.NORMAL == aVar) {
            c(0);
            this.g.a(1.0f);
            this.c.smoothScrollToPosition(this.f.getItemCount() - 1);
            this.p = this.f.getItemCount() - 1;
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i) {
        this.f.notifyItemRangeRemoved(0, i);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i, boolean z) {
        this.f.notifyItemRemoved(i);
        if (i != this.f.getItemCount()) {
            com.bytedance.android.live.textmessage.a_.a aVar = this.f;
            aVar.notifyItemRangeChanged(i, aVar.getItemCount() - i);
        }
        if (!z || this.w) {
            return;
        }
        this.c.smoothScrollToPosition(this.f.getItemCount() - 1);
        this.p = this.f.getItemCount() - 1;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(int i, boolean z) {
        com.bytedance.android.live.textmessage.i.a aVar;
        this.g.a(this.r ? this.b : 1.0f);
        this.f.notifyItemInserted(i);
        if (z) {
            c(this.o + 1);
            if (this.o >= 300 && !this.w) {
                this.m = a.NORMAL;
                c(0);
                this.g.a(1.0f);
                this.c.smoothScrollToPosition(this.f.getItemCount());
                this.p = this.f.getItemCount() - 1;
            }
        }
        if (a.NORMAL == this.m || (this.s && !this.w)) {
            this.s = true;
            this.c.smoothScrollToPosition(this.f.getItemCount() - 1);
            this.p = this.f.getItemCount() - 1;
        }
        if (this.i.d().size() <= i || !ZeusTransformUtils.instanceOf(this.i.d().get(i), AudioChatTextMessage.class) || (aVar = this.j) == null) {
            return;
        }
        aVar.a((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(this.i.d().get(i), AudioChatTextMessage.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c(int i, boolean z) {
        this.g.a(this.r ? this.b : 1.0f);
        this.f.notifyItemChanged(i);
        if (z) {
            c(this.o + 1);
        }
        if (a.NORMAL == this.m || this.s) {
            this.s = true;
            this.c.smoothScrollToPosition(this.f.getItemCount() - 1);
            this.p = this.f.getItemCount() - 1;
        }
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

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c() {
        if (isViewValid() && !this.w) {
            a(a.FOCUS);
            this.w = true;
            int findLastVisibleItemPosition = this.g.findLastVisibleItemPosition();
            int i = this.p;
            if (findLastVisibleItemPosition > i) {
                c(this.o - (findLastVisibleItemPosition - i));
                this.p = findLastVisibleItemPosition;
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void d() {
        if (isViewValid() && this.w) {
            this.w = false;
            a(a.NORMAL);
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(String str) {
        if (str.isEmpty()) {
            return;
        }
        e a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a2.j = 2;
        a2.g = 2;
        this.i.onMessage(a2);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(String str) {
        if (str.isEmpty()) {
            return;
        }
        e a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a2.j = 2;
        a2.g = 1;
        this.i.onMessage(a2);
    }

    public void a(com.bytedance.android.live.liveinteract.api.b.a.d dVar) {
        this.m = a.NORMAL;
        a(a.NORMAL);
    }

    public void a(com.bytedance.android.live.liveinteract.api.b.b.a aVar) {
        this.m = a.NORMAL;
        a(a.NORMAL);
    }

    public void a(AudioCommentPlayClickEvent audioCommentPlayClickEvent) {
        String y_ = this.j.y_();
        if (!TextUtils.isEmpty(audioCommentPlayClickEvent.getB())) {
            if (TextUtils.equals(audioCommentPlayClickEvent.getB(), y_)) {
                this.j.a();
                return;
            } else {
                if (TextUtils.isEmpty(audioCommentPlayClickEvent.getB())) {
                    return;
                }
                this.j.a(this.context, audioCommentPlayClickEvent.getB());
                a(audioCommentPlayClickEvent.getC(), audioCommentPlayClickEvent.getD());
                return;
            }
        }
        if (TextUtils.isEmpty(audioCommentPlayClickEvent.getA())) {
            return;
        }
        if (TextUtils.equals(audioCommentPlayClickEvent.getA(), y_)) {
            this.j.a();
        } else {
            if (TextUtils.isEmpty(audioCommentPlayClickEvent.getA())) {
                return;
            }
            this.j.a(this.context, audioCommentPlayClickEvent.getA(), true);
            a(audioCommentPlayClickEvent.getC(), audioCommentPlayClickEvent.getD());
        }
    }

    public void a(AudioCommentStopPlayEvent audioCommentStopPlayEvent) {
        this.j.a();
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
        com.bytedance.android.live.textmessage.i.d dVar = this.i;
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
        com.bytedance.android.live.textmessage.i.d dVar = this.i;
        if (dVar != null) {
            dVar.a((BaseMessage) drVar);
        }
    }

    public void q_() {
        super.q_();
        this.c.setAdapter(null);
        this.u.removeCallbacksAndMessages((Object) null);
    }

    private void k() {
        Room room = this.q;
        if (room == null || !room.isMediaRoom()) {
            return;
        }
        h.a().a("livesdk_comment_slide_up", new Object[]{new s().a("live_detail"), Room.class});
    }

    private void a(long j, String str) {
        boolean z = this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.q != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("user_type", z ? "anchor" : "audience");
            hashMap.put("duration", String.valueOf(j));
            hashMap.put("prompt", str);
            h.a().a("livesdk_vocal_message_play", hashMap, new Object[]{new s().a("live_detail"), Room.class});
        }
    }

    public Boolean r_() {
        return Boolean.valueOf(!this.c.canScrollVertically(1));
    }

    public void s_() {
        this.c.smoothScrollToPosition(this.f.getItemCount());
    }
}
