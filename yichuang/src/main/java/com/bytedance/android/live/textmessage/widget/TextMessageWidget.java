package com.bytedance.android.live.textmessage.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.textmessage.a_.b;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.foldstrategy.a.a;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.textaudio.TextAudioManagerGetHelper;
import com.bytedance.android.live.textmessage.ui.TextMessageRVFoldAnimator;
import com.bytedance.android.live.textmessage.ui.b;
import com.bytedance.android.live.textmessage.ui.c;
import com.bytedance.android.live.textmessage.viewholder.RoomIntroViewHolder;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentPlayClickEvent;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.dx;
import com.bytedance.android.livesdk.message.model.e;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TextMessageWidget extends RoomRecyclableWidget implements Observer<d>, f, com.bytedance.android.live.textmessage.widget.a, WeakHandler.IHandler {
    private static final String a = "TextMessageWidget";
    private View c;
    private TextView d;
    private FrameLayout e;
    private LiveMessageRecyclerView g;
    private b i;
    private SmoothLinearLayoutManager j;
    private TextMessageRVFoldAnimator k;
    private com.bytedance.android.live.textmessage.i.d l;
    private com.bytedance.android.live.textmessage.i.a m;
    private Room p;
    private boolean u;
    private boolean v;
    private boolean w;
    private com.bytedance.android.livesdk.chatroom.textmessage.b x;
    private LayoutInflater y;
    private final WeakHandler z;
    private int b = 100;
    private a f = a.NORMAL;
    private int n = 0;
    private int o = 0;
    private boolean q = false;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(com.ss.ugc.live.b.a.a_.b bVar) {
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

    public TextMessageWidget() {
        this.v = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 3;
        this.w = true;
        this.z = new WeakHandler(Looper.getMainLooper(), this);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void handleMsg(Message message) {
        if (message != null && 1 == message.what) {
            this.q = true;
        }
        if (message == null || 2 != message.what) {
            return;
        }
        this.e.setVisibility(8);
        if (this.l == null || this.x == null) {
            return;
        }
        int max = Math.max(0, this.j.findFirstCompletelyVisibleItemPosition());
        this.l.d().add(max, this.x);
        b(max, false);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public boolean e() {
        return this.w;
    }

    @Override // com.bytedance.android.live.textmessage.widget.a
    public com.bytedance.android.live.textmessage.foldstrategy.a.a f() {
        TextMessageRVFoldAnimator textMessageRVFoldAnimator = this.k;
        return textMessageRVFoldAnimator == null ? a.CC.c() : textMessageRVFoldAnimator;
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
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1836833765:
                if (a2.equals("cmd_widget_loaded")) {
                    c = 0;
                    break;
                }
                break;
            case -1833053846:
                if (a2.equals("data_normal_gift_end_event")) {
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
            case -1349952138:
                if (a2.equals("data_hiboard_showing")) {
                    c = 4;
                    break;
                }
                break;
            case 294674590:
                if (a2.equals("data_keyboard_status_douyin")) {
                    c = 5;
                    break;
                }
                break;
            case 309908432:
                if (a2.equals("data_media_introduction_showing")) {
                    c = 6;
                    break;
                }
                break;
            case 1060055221:
                if (a2.equals("data_keyboard_status")) {
                    c = 7;
                    break;
                }
                break;
            case 1165250971:
                if (a2.equals("cmd_show_dynamic_emoji_in_comment")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                n();
                return;
            case 1:
                a((ag) ZeusTransformUtils.preCheckCast(dVar.b(), ag.class, "com.byted.broadcast.lite"));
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
                this.g.clearFocus();
                return;
            case 4:
                com.bytedance.android.live.textmessage.i.a aVar = this.m;
                if (aVar != null) {
                    aVar.b(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    return;
                }
                return;
            case 5:
            case 7:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                if (this.g == null || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 1) {
                    return;
                }
                if (booleanValue) {
                    this.g.setScrollBehavior(0);
                    return;
                } else {
                    m();
                    return;
                }
            case 6:
                if (this.p.isMediaRoom() && this.p.getRoomAuthStatus() != null && this.p.getRoomAuthStatus().enableChat) {
                    UIUtils.setViewVisibility(this.contentView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 4 : 0);
                    return;
                }
                return;
            case '\b':
                com.bytedance.android.live.textmessage.i.d dVar2 = this.l;
                if (dVar2 != null) {
                    dVar2.onMessage((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(dVar.b(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void a(Object... objArr) {
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_COMMENT_FOLD_SCROLL_SPEED.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_view, "id", "messages_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        this.c = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_hint_layout, "id", "messages_hint_layout"));
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_hint_view, "id", "messages_hint_view")), TextView.class, "com.byted.broadcast.lite");
        this.e = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.messages_pinned_view, "id", "messages_pinned_view")), FrameLayout.class, "com.byted.broadcast.lite");
        if (AppConstants.IS_I18N && Build.VERSION.SDK_INT >= 17) {
            this.d.setTextDirection(4);
        }
        this.i = new b();
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(this.context, 1, false);
        this.j = smoothLinearLayoutManager;
        smoothLinearLayoutManager.a(1.0f);
        this.j.a(((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_text_message_widget_slide", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.g.setLayoutManager(this.j);
        this.g.addItemDecoration(new c(1, (int) UIUtils.dip2Px(this.context, 3.0f)));
        this.g.addItemDecoration(new com.bytedance.android.live.textmessage.ui.b(new b.a() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$5E5QMHly2PIgyngZlcEN33v0mwI
            @Override // com.bytedance.android.live.textmessage.ui.b.a
            public final void handlePinned(View view, long j) {
                TextMessageWidget.this.a(view, j);
            }
        }));
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(0L);
        defaultItemAnimator.setMoveDuration(0L);
        defaultItemAnimator.setRemoveDuration(0L);
        this.g.setItemAnimator(null);
        this.g.setAdapter(this.i);
        this.g.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.textmessage.widget.TextMessageWidget.1
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int findLastVisibleItemPosition;
                super.onScrolled(recyclerView, i, i2);
                if (i2 < -10) {
                    TextMessageWidget.this.t = true;
                }
                if (recyclerView.canScrollVertically(1)) {
                    if (!TextMessageWidget.this.r && (findLastVisibleItemPosition = TextMessageWidget.this.j.findLastVisibleItemPosition()) > TextMessageWidget.this.o) {
                        TextMessageWidget textMessageWidget = TextMessageWidget.this;
                        textMessageWidget.b(textMessageWidget.n - (findLastVisibleItemPosition - TextMessageWidget.this.o));
                        TextMessageWidget.this.o = findLastVisibleItemPosition;
                        return;
                    }
                    return;
                }
                TextMessageWidget.this.a(a.NORMAL);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 1) {
                    TextMessageWidget.this.r = false;
                    TextMessageWidget.this.u = false;
                } else if (i == 0 && TextMessageWidget.this.r) {
                    TextMessageWidget.this.a(a.NORMAL);
                }
            }
        });
        this.g.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$cmFqeYSoswmKerTG5SNoPUbZaa8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean a2;
                a2 = TextMessageWidget.this.a(view, motionEvent);
                return a2;
            }
        });
        this.g.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: com.bytedance.android.live.textmessage.widget.TextMessageWidget.2
            public boolean onFling(int i, int i2) {
                if (i2 != 0) {
                    return false;
                }
                if (!TextMessageWidget.this.g.canScrollVertically(1)) {
                    TextMessageWidget.this.a(a.NORMAL);
                    return false;
                }
                TextMessageWidget.this.a(a.FOCUS);
                int findLastVisibleItemPosition = TextMessageWidget.this.j.findLastVisibleItemPosition();
                if (findLastVisibleItemPosition <= TextMessageWidget.this.o) {
                    return false;
                }
                TextMessageWidget textMessageWidget = TextMessageWidget.this;
                textMessageWidget.b(textMessageWidget.n - (findLastVisibleItemPosition - TextMessageWidget.this.o));
                TextMessageWidget.this.o = findLastVisibleItemPosition;
                return false;
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$nrM9CwoRl6wwK3x_Wd3Do2KwqZg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextMessageWidget.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, long j) {
        if (this.e.getChildCount() == 0) {
            if (this.y == null) {
                this.y = LayoutInflater.from(this.context);
            }
            ZeusTransformUtils.inflate(this.y, ZeusTransformUtils.mapRes(R.layout.ttlive_room_message_room_intro, "layout", "ttlive_room_message_room_intro"), this.e, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.chatroom.textmessage.b a2 = this.l.a(7);
            this.x = a2;
            RoomIntroViewHolder.a((dx) ZeusTransformUtils.preCheckCast(a2.t(), dx.class, "com.byted.broadcast.lite"), this.e.getChildAt(0), null, null, null, null, this.i.a(), false);
            this.z.sendEmptyMessageDelayed(2, Math.min(j, ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ROOM_INTRO_MESSAGE_PINNED_DURATION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000));
            this.l.b(7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (!this.g.canScrollVertically(1)) {
                a(a.NORMAL);
            } else {
                a(a.FOCUS);
                int findLastVisibleItemPosition = this.j.findLastVisibleItemPosition();
                int i = this.o;
                if (findLastVisibleItemPosition > i) {
                    b(this.n - (findLastVisibleItemPosition - i));
                    this.o = findLastVisibleItemPosition;
                }
            }
            if (this.t) {
                x();
            }
            this.t = false;
            if (this.v) {
                j().a(false);
            }
        } else if (motionEvent.getAction() == 3) {
            this.t = false;
            if (this.v) {
                j().a(false);
            }
        } else if ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && this.v) {
            j().a(true);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (isViewValid()) {
            this.u = false;
            a(a.NORMAL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.dataCenter == null || !((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_has_change_screen_orientation", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        this.j.scrollToPosition(this.i.getItemCount() - 1);
    }

    private void m() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 2) {
            this.g.setScrollBehavior(1);
        } else {
            if (intValue == 3) {
                this.g.setTouchTransmitParent(com.bytedance.android.livesdk.chatroom.widget.a.c.a().a("key_live_room_vp_container"));
                this.g.setOverScrollTransEdge((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_COMMENT_SCROLL_DISTANCE_DEBUG.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()));
                this.g.setScrollBehavior(2);
                return;
            }
            this.g.setScrollBehavior(0);
        }
    }

    public void b(Object... objArr) {
        TextConfig textConfig;
        this.k = null;
        this.g.setItemAnimator(null);
        com.bytedance.android.live.textmessage.a_.b bVar = new com.bytedance.android.live.textmessage.a_.b();
        this.i = bVar;
        this.g.setAdapter(bVar);
        if (this.dataCenter.e("data_room_text_message_presenter") != null) {
            this.l = (com.bytedance.android.live.textmessage.i.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_text_message_presenter"), com.bytedance.android.live.textmessage.i.d.class, "com.byted.broadcast.lite");
        } else if (this.dataCenter.e("data_room_id") == null) {
            return;
        } else {
            this.l = new com.bytedance.android.live.textmessage.i.d(((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue());
        }
        if (this.l.d() != null) {
            Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.l.d().iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.chatroom.textmessage.b bVar2 = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                bVar2.a((Layout) null);
                bVar2.b((Layout) null);
                bVar2.b(true);
            }
            this.l.f();
        }
        p();
        this.p = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        boolean z = this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.android.live.textmessage.a_.b bVar3 = this.i;
        LayoutInflater from = LayoutInflater.from(this.context);
        this.y = from;
        bVar3.a(from);
        this.i.a(this.l.d());
        this.i.a(this.p);
        this.i.a(z);
        if (o() && !w()) {
            this.i.a(new TextConfig(an.a(11.0f), an.a(21.0f)));
        } else {
            if (MessageStyleFormatter.e()) {
                Rect c = MessageStyleFormatter.c();
                textConfig = new TextConfig(MessageStyleFormatter.b(z), an.a(24.0f), Typeface.defaultFromStyle(MessageStyleFormatter.d()), an.a(c.left), an.a(c.top), an.a(c.right), an.a(c.bottom));
            } else {
                textConfig = new TextConfig(an.a(14.0f), an.a(24.0f));
            }
            this.i.a(textConfig);
        }
        this.i.notifyDataSetChanged();
        this.g.post(new Runnable() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$RgYGsjt3L_O2sbWQRI7TXV3EhkY
            @Override // java.lang.Runnable
            public final void run() {
                TextMessageWidget.this.k();
            }
        });
        m();
        this.l.a((com.bytedance.android.live.textmessage.widget.a) this);
        this.u = false;
        a(com.bytedance.android.live.textmessage.b.a.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$N5c03Q1hG0hlPPkXzUBOBTZ-EO8
            public final void accept(Object obj) {
                TextMessageWidget.this.a((com.bytedance.android.live.textmessage.b.a) obj);
            }
        });
        a(com.bytedance.android.live.liveinteract.api.b.a.d.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$y-Tg97uvBBf5f_VqLkGLmp5-I2A
            public final void accept(Object obj) {
                TextMessageWidget.this.a((com.bytedance.android.live.liveinteract.api.b.a.d) obj);
            }
        });
        a(com.bytedance.android.live.liveinteract.api.b.b.a_.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$dqT1MMwAk379sHVjz3Ar-7BTAtw
            public final void accept(Object obj) {
                TextMessageWidget.this.a((com.bytedance.android.live.liveinteract.api.b.b.a) obj);
            }
        });
        a(aa.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$4C6KCwwH1HgAClmQUgQ6OrgPRb8
            public final void accept(Object obj) {
                TextMessageWidget.this.a((aa) obj);
            }
        });
        a(AudioCommentPlayClickEvent.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$OC5mrFACnwAi8ajLMGcsBWlmCKU
            public final void accept(Object obj) {
                TextMessageWidget.this.a((AudioCommentPlayClickEvent) obj);
            }
        });
        a(AudioCommentStopPlayEvent.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$ggDmTM3fbx_BGBi8gfota33ORnM
            public final void accept(Object obj) {
                TextMessageWidget.this.a((AudioCommentStopPlayEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.f.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$9F4B-6WG1X1CJs015DcvLwWrNUE
            public final void accept(Object obj) {
                TextMessageWidget.this.a((com.bytedance.android.livesdk.chatroom.event.f) obj);
            }
        });
        a(com.bytedance.android.live.textmessage.b.b.class, new Consumer() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$UY4IVlA0gdSGDOyhUd6pO9VDSGg
            public final void accept(Object obj) {
                TextMessageWidget.this.a((com.bytedance.android.live.textmessage.b.b) obj);
            }
        });
        this.dataCenter.b("data_normal_gift_end_event", this).b("cmd_hide_in_douyin_commerce", this).a("data_media_introduction_showing", this).a("data_pre_show_keyboard", this).a("data_keyboard_status_douyin", this).a("data_keyboard_status", this).a("cmd_widget_loaded", this).b("cmd_show_dynamic_emoji_in_comment", this).a("data_hiboard_showing", this);
        b(0);
        this.dataCenter.a("data_room_text_message_presenter", this.l);
        this.q = true;
        c("onLoad");
        this.dataCenter.a("text_msg_widget_ready", "");
        if (o() && !w()) {
            this.d.setTextSize(10.0f);
        } else {
            this.d.setTextSize(13.0f);
        }
    }

    private void n() {
        if (!this.isViewValid || this.l == null) {
            return;
        }
        com.bytedance.android.live.textmessage.i.a aVar = new com.bytedance.android.live.textmessage.i.a(((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), this.l.d(), TextAudioManagerGetHelper.a(getH()));
        this.m = aVar;
        aVar.a2((ITextMessageView) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.textmessage.b.b bVar) {
        this.g.post(new Runnable() { // from class: com.bytedance.android.live.textmessage.widget.-$$Lambda$TextMessageWidget$ThU6d1NwcJBUKxZ5_Il4CihVfro
            @Override // java.lang.Runnable
            public final void run() {
                TextMessageWidget.this.y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        if (this.i != null) {
            this.j.scrollToPosition(r0.getItemCount() - 1);
        }
    }

    private boolean o() {
        boolean z = this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        return com.bytedance.android.livesdk.utils.b.b.a(z, this.p.isMediaRoom()) || com.bytedance.android.livesdk.utils.b.b.a(z);
    }

    private void p() {
        com.ss.android.ugc.a.a.a.a.a((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), this.s);
        if (this.s) {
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

    private <T> void a(Class<T> cls, Consumer<T> consumer) {
        com.bytedance.android.livesdk.ak.a.a().a((Class) cls).compose(getAutoUnbindTransformer()).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        c("onUnload");
        com.ss.android.ugc.a.a.a.a.a();
        UIUtils.setViewVisibility(this.contentView, 0);
        this.dataCenter.a(this);
        com.bytedance.android.live.textmessage.i.d dVar = this.l;
        if (dVar != null) {
            dVar.detachView();
        }
        com.bytedance.android.live.textmessage.util.b.a(this.g, this.i, this.k);
        this.u = false;
        com.bytedance.android.live.textmessage.i.a aVar = this.m;
        if (aVar != null) {
            aVar.detachView();
            this.m = null;
        }
        this.e.removeAllViews();
        q();
    }

    private void q() {
        int findFirstVisibleItemPosition = this.j.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = this.j.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
            return;
        }
        while (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
            RecyclerView.ViewHolder childViewHolder = this.g.getChildViewHolder(this.g.getChildAt(findFirstVisibleItemPosition));
            if (ZeusTransformUtils.instanceOf(childViewHolder, RoomIntroViewHolder.class)) {
                ((RoomIntroViewHolder) ZeusTransformUtils.preCheckCast(childViewHolder, RoomIntroViewHolder.class, "com.byted.broadcast.lite")).c();
                return;
            }
            findFirstVisibleItemPosition++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        if (isViewValid()) {
            if (a.NORMAL == this.f || i <= 0) {
                this.c.setVisibility(4);
                this.n = 0;
                return;
            }
            this.n = i;
            this.d.setText(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_chat_message_hint, "string", "ttlive_chat_message_hint"), i < 100 ? String.valueOf(i) : "99+"));
            if (this.c.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
                translateAnimation.setDuration(100L);
                this.c.startAnimation(translateAnimation);
            }
            this.c.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (this.f == aVar || this.u) {
            return;
        }
        this.f = aVar;
        if (a.NORMAL == aVar) {
            b(0);
            this.j.a(1.0f);
            this.g.smoothScrollToPosition(this.i.getItemCount() - 1);
            this.o = this.i.getItemCount() - 1;
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i) {
        this.i.notifyItemRangeRemoved(0, i);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void a(int i, boolean z) {
        this.i.notifyItemRemoved(i);
        if (i != this.i.getItemCount()) {
            com.bytedance.android.live.textmessage.a_.b bVar = this.i;
            bVar.notifyItemRangeChanged(i, bVar.getItemCount() - i);
        }
        if (!z || this.u) {
            return;
        }
        this.g.smoothScrollToPosition(this.i.getItemCount() - 1);
        this.o = this.i.getItemCount() - 1;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(int i, boolean z) {
        com.bytedance.android.live.textmessage.i.a aVar;
        this.j.a(this.q ? this.b : 1.0f);
        this.i.notifyItemInserted(i);
        if (z) {
            b(this.n + 1);
            if (this.n >= 300 && !this.u) {
                this.f = a.NORMAL;
                b(0);
                this.j.a(1.0f);
                this.g.smoothScrollToPosition(this.i.getItemCount());
                this.o = this.i.getItemCount() - 1;
            }
        }
        if ((a.NORMAL == this.f || this.r) && !this.u) {
            this.r = true;
            this.g.smoothScrollToPosition(this.i.getItemCount() - 1);
            this.o = this.i.getItemCount() - 1;
        }
        if (!ZeusTransformUtils.instanceOf(this.l.d().get(i), AudioChatTextMessage.class) || (aVar = this.m) == null) {
            return;
        }
        aVar.a((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(this.l.d().get(i), AudioChatTextMessage.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c(int i, boolean z) {
        this.j.a(this.q ? this.b : 1.0f);
        this.i.notifyItemChanged(i);
        if (z) {
            b(this.n + 1);
        }
        if ((a.NORMAL == this.f || this.r) && !this.u) {
            this.r = true;
            this.g.smoothScrollToPosition(this.i.getItemCount() - 1);
            this.o = this.i.getItemCount() - 1;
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
        if (this.containerView != null) {
            return this.containerView.getWidth();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void c() {
        if (isViewValid() && !this.u) {
            a(a.FOCUS);
            this.u = true;
            int findLastVisibleItemPosition = this.j.findLastVisibleItemPosition();
            int i = this.o;
            if (findLastVisibleItemPosition > i) {
                b(this.n - (findLastVisibleItemPosition - i));
                this.o = findLastVisibleItemPosition;
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void d() {
        if (isViewValid() && this.u) {
            this.u = false;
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
        this.l.onMessage(a2);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageView
    public void b(String str) {
        if (str.isEmpty()) {
            return;
        }
        e a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(str);
        a2.j = 2;
        a2.g = 1;
        this.l.onMessage(a2);
    }

    public void a(com.bytedance.android.live.liveinteract.api.b.a.d dVar) {
        this.f = a.NORMAL;
        a(a.NORMAL);
    }

    public void a(com.bytedance.android.live.liveinteract.api.b.b.a aVar) {
        this.f = a.NORMAL;
        a(a.NORMAL);
    }

    public void a(AudioCommentPlayClickEvent audioCommentPlayClickEvent) {
        String y_ = this.m.y_();
        if (!TextUtils.isEmpty(audioCommentPlayClickEvent.getB())) {
            if (TextUtils.equals(audioCommentPlayClickEvent.getB(), y_)) {
                this.m.a();
                return;
            } else {
                if (TextUtils.isEmpty(audioCommentPlayClickEvent.getB())) {
                    return;
                }
                this.m.a(this.context, audioCommentPlayClickEvent.getB());
                a(audioCommentPlayClickEvent.getC(), audioCommentPlayClickEvent.getD());
                return;
            }
        }
        if (TextUtils.isEmpty(audioCommentPlayClickEvent.getA())) {
            return;
        }
        if (TextUtils.equals(audioCommentPlayClickEvent.getA(), y_)) {
            this.m.a();
        } else {
            if (TextUtils.isEmpty(audioCommentPlayClickEvent.getA())) {
                return;
            }
            this.m.a(this.context, audioCommentPlayClickEvent.getA(), true);
            a(audioCommentPlayClickEvent.getC(), audioCommentPlayClickEvent.getD());
        }
    }

    public void a(AudioCommentStopPlayEvent audioCommentStopPlayEvent) {
        this.m.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
        this.m.a(fVar.a);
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
        com.bytedance.android.live.textmessage.i.d dVar = this.l;
        if (dVar != null) {
            dVar.onMessage(azVar);
        }
    }

    public com.bytedance.android.live.textmessage.i.d j() {
        return this.l;
    }

    public void a(com.bytedance.android.live.textmessage.b.a aVar) {
        dr drVar = aVar.a;
        if (drVar == null || !"6".equals(drVar.i())) {
            return;
        }
        this.dataCenter.a("cmd_do_send_message", new com.bytedance.android.livesdk.interactivity.api.a.a.a(drVar.h()));
        com.bytedance.android.live.textmessage.i.d dVar = this.l;
        if (dVar != null) {
            dVar.a((BaseMessage) drVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(aa aaVar) {
        boolean z = false;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        if (com.bytedance.android.livesdk.utils.b.b.a(z, this.p.isMediaRoom()) && this.i.b() != null) {
            Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.i.b().iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                bVar.a((Layout) null);
                bVar.b((Layout) null);
            }
        }
        if (w()) {
            return;
        }
        if (com.bytedance.android.livesdk.utils.b.b.a(z, this.p.isMediaRoom()) || com.bytedance.android.livesdk.utils.b.b.a(z)) {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.bytedance.android.live.textmessage.widget.TextMessageWidget.3
                @Override // java.lang.Runnable
                public void run() {
                    TextMessageWidget.this.i.notifyDataSetChanged();
                    TextMessageWidget.this.g.scrollToPosition(TextMessageWidget.this.i.getItemCount() - 1);
                }
            });
        }
    }

    public void q_() {
        super.q_();
        this.g.setAdapter(null);
        this.z.removeCallbacksAndMessages((Object) null);
    }

    private void x() {
        Room room = this.p;
        if (room == null || !room.isMediaRoom()) {
            return;
        }
        h.a().a("livesdk_comment_slide_up", new Object[]{new s().a("live_detail"), Room.class});
    }

    private void a(long j, String str) {
        boolean z = this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.p != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("user_type", z ? "anchor" : "audience");
            hashMap.put("duration", String.valueOf(j));
            hashMap.put("prompt", str);
            h.a().a("livesdk_vocal_message_play", hashMap, new Object[]{new s().a("live_detail"), Room.class});
        }
    }

    public Boolean r_() {
        return Boolean.valueOf(!this.g.canScrollVertically(1));
    }

    public void s_() {
        this.g.smoothScrollToPosition(this.i.getItemCount());
    }
}
