package com.bytedance.android.live.liveinteract.voicechat.match;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.voicechat.match.utils.ShakeUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.live.datacontext.h;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;

/* compiled from: ChatMatchWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\tH\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J8\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0012H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "dialog", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog;", "disposable", "Lio/reactivex/disposables/Disposable;", "isAnchor", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "needShowTipWhenResume", "shakeUtils", "Lcom/bytedance/android/live/liveinteract/voicechat/match/utils/ShakeUtils;", "viewModel", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "autoApply", "", "dismissMatchDialog", "interruptMatchDialog", "isCityMatchMode", "onCreate", "onDestroy", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onPause", "onResume", "onStop", "showMatchDialog", "guideMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage;", "text", "Lcom/bytedance/android/livesdkapi/message/Text;", "isShowForGuide", "autoMatch", "requestPage", "", "showMatchDialogForShake", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatMatchWidget extends LiveWidget implements g {
    private static boolean k;
    private ChatMatchViewModel c;
    private ChatMatchDialog d;
    private Disposable e;
    private d f;
    private ShakeUtils g;
    private boolean h;
    private boolean i;
    public static final a b = new a(null);
    private static String j = "pop_panel";
    public static final String a = a;
    public static final String a = a;

    private final boolean f() {
        return false;
    }

    /* compiled from: ChatMatchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                l.b(bool, "show");
                if (!bool.booleanValue()) {
                    ChatMatchWidget.this.e();
                } else {
                    ChatMatchWidget.a(ChatMatchWidget.this, null, null, false, false, null, 28, null);
                }
            }
        }
    }

    /* compiled from: ChatMatchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004J\u0015\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchWidget$Companion;", "", "()V", "REQUEST_PAGE_LIVE_END", "", "REQUEST_PAGE_NORMAL_PANEL", "REQUEST_PAGE_POP_GUIDE", "REQUEST_PAGE_POP_PANEL", "REQUEST_PAGE_SONG_GUIDE", "TAG", "lastSilenceStatus", "", "lastSilenceStatus$annotations", "getLastSilenceStatus", "()Z", "setLastSilenceStatus", "(Z)V", "mRequestPage", "getRequestPage", "setRequestPage", "", "requestPage", "updateRequestPage", "isAnchor", "(Ljava/lang/Boolean;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return ChatMatchWidget.j;
        }

        public final void a(String str) {
            l.d(str, "requestPage");
            ChatMatchWidget.j = str;
        }

        public final void a(Boolean bool) {
            String str = "pop_panel";
            if (!l.a(bool, true)) {
                com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
                l.b(a, "LinkPlayerState.inst()");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.q(), Integer.class, "com.byted.broadcast.lite");
                if (num != null && num.intValue() == 2) {
                    str = "normal_panel";
                }
            }
            ChatMatchWidget.j = str;
        }

        public final void a(boolean z) {
            ChatMatchWidget.k = z;
        }

        public final boolean b() {
            return ChatMatchWidget.k;
        }
    }

    public void onCreate() {
        MutableLiveData<Boolean> c2;
        super.onCreate();
        n a2 = j.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        this.c = (ChatMatchViewModel) ZeusTransformUtils.preCheckCast(a2.a(), ChatMatchViewModel.class, "com.byted.broadcast.lite");
        this.e = (Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite");
        h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a2.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a);
        Object b2 = this.dataCenter.b("data_is_anchor", false);
        l.b(b2, "dataCenter.get(WidgetCon…ant.DATA_IS_ANCHOR,false)");
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            l.c("viewModel");
        }
        chatMatchViewModel.b(this.i);
        ChatMatchViewModel chatMatchViewModel2 = this.c;
        if (chatMatchViewModel2 == null) {
            l.c("viewModel");
        }
        if (chatMatchViewModel2 != null && (c2 = chatMatchViewModel2.c()) != null) {
            c2.observeForever((Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        }
        a();
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), d.class, "com.byted.broadcast.lite");
        this.f = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        ChatMatchViewModel chatMatchViewModel3 = this.c;
        if (chatMatchViewModel3 == null) {
            l.c("viewModel");
        }
        chatMatchViewModel3.m();
    }

    /* compiled from: ChatMatchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<ChatMatchViewModel> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatMatchViewModel invoke() {
            com.bytedance.ies.sdk.widgets.a aVar = ChatMatchWidget.this.dataCenter;
            l.b(aVar, "dataCenter");
            return new ChatMatchViewModel(aVar);
        }
    }

    public void onResume() {
        super.onResume();
        ShakeUtils shakeUtils = this.g;
        if (shakeUtils != null) {
            shakeUtils.b();
        }
        if (this.h) {
            this.h = false;
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_fast_match_auto_cancel_tips, "string", "ttlive_fast_match_auto_cancel_tips"));
        }
    }

    public void onPause() {
        super.onPause();
        ShakeUtils shakeUtils = this.g;
        if (shakeUtils != null) {
            shakeUtils.c();
        }
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            l.c("viewModel");
        }
        if (l.a((Boolean) ZeusTransformUtils.preCheckCast(chatMatchViewModel.b().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            this.h = true;
        }
        b();
    }

    public final void a() {
        IVideoTalkGuestService a2;
        i a3 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a3, t.class)) {
            a3 = null;
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a3, t.class, "com.byted.broadcast.lite");
        if (tVar != null) {
            ChatMatchViewModel chatMatchViewModel = this.c;
            if (chatMatchViewModel == null) {
                l.c("viewModel");
            }
            if (chatMatchViewModel.getJ()) {
                return;
            }
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("draw", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(tVar.a().get("action_type"), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            if (l.a(tVar.e(), "match") || l.a(tVar.e(), "shake")) {
                ChatMatchViewModel chatMatchViewModel2 = this.c;
                if (chatMatchViewModel2 == null) {
                    l.c("viewModel");
                }
                chatMatchViewModel2.a(true);
                if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.c() || (a2 = IVideoTalkGuestService.b.a()) == null) {
                    return;
                }
                int i = com.bytedance.android.live.liveinteract.plantform.c.a.f;
                com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar = f() ? com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.d : com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.c;
                c.a aVar = com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType.f;
                String f = tVar.f();
                l.b(f, "it.matchType");
                a2.matchApply(-1, i, bVar, aVar.a(f), "chat_match_auto_apply__" + tVar.e());
            }
        }
    }

    public static /* synthetic */ void a(ChatMatchWidget chatMatchWidget, bz bzVar, Text text, boolean z, boolean z2, String str, int i, Object obj) {
        boolean z3 = (i & 4) != 0 ? false : z;
        boolean z4 = (i & 8) != 0 ? false : z2;
        if ((i & 16) != 0) {
            str = "";
        }
        chatMatchWidget.a(bzVar, text, z3, z4, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.bytedance.android.livesdk.message.model.bz r8, com.bytedance.android.livesdkapi.message.Text r9, boolean r10, boolean r11, java.lang.String r12) {
        /*
            r7 = this;
            java.lang.String r10 = "requestPage"
            kotlin.jvm.internal.l.d(r12, r10)
            com.bytedance.android.live.liveinteract.voicechat.match.a r10 = r7.d
            if (r10 == 0) goto L13
            boolean r0 = r10.isShowing()
            if (r0 == 0) goto L13
            r10.b(r9)
            return
        L13:
            java.lang.Class<java.lang.CharSequence> r10 = java.lang.CharSequence.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r10, r0)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L2e
            com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget$a r10 = com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget.b
            boolean r12 = r7.i
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            r10.a(r12)
        L2e:
            com.bytedance.ies.sdk.widgets.a r10 = r7.dataCenter
            r12 = 0
            if (r10 == 0) goto L48
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r1.<init>()
            java.lang.String r2 = "data_room"
            java.lang.Object r10 = r10.b(r2, r1)
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r1 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r10 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r10
            r2 = r10
            goto L49
        L48:
            r2 = r12
        L49:
            com.bytedance.android.live.liveinteract.voicechat.match.a$a r1 = com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchDialog.a
            com.bytedance.ies.sdk.widgets.a r3 = r7.dataCenter
            if (r8 == 0) goto L53
            com.bytedance.android.livesdk.message.model.bz$c r8 = r8.d
            r4 = r8
            goto L54
        L53:
            r4 = r12
        L54:
            java.lang.String r8 = "viewModel"
            if (r11 != 0) goto L6a
            com.bytedance.android.live.liveinteract.voicechat.match.c r10 = r7.c
            if (r10 != 0) goto L60
            kotlin.jvm.internal.l.c(r8)
        L60:
            boolean r10 = r10.getK()
            if (r10 == 0) goto L67
            goto L6a
        L67:
            r10 = 0
            r6 = 0
            goto L6c
        L6a:
            r10 = 1
            r6 = 1
        L6c:
            r5 = r9
            com.bytedance.android.live.liveinteract.voicechat.match.a r9 = r1.a(r2, r3, r4, r5, r6)
            r7.d = r9
            if (r9 == 0) goto La0
            android.content.Context r10 = r7.getContext()
            android.content.Context r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r10, r0)
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r1, r0)
            android.content.Context r10 = (android.content.Context) r10
            androidx.fragment.app.FragmentActivity r10 = com.bytedance.android.live.core.utils.i.b(r10)
            android.content.Context r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r10, r0)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r1 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r1, r0)
            androidx.fragment.app.FragmentActivity r10 = (androidx.fragment.app.FragmentActivity) r10
            if (r10 == 0) goto L9b
            androidx.fragment.app.FragmentManager r12 = r10.getSupportFragmentManager()
        L9b:
            java.lang.String r10 = "ChatMatchWidget"
            r9.show(r12, r10)
        La0:
            if (r11 != 0) goto Ld5
            com.bytedance.android.live.liveinteract.voicechat.match.c r9 = r7.c
            if (r9 != 0) goto La9
            kotlin.jvm.internal.l.c(r8)
        La9:
            boolean r9 = r9.getK()
            if (r9 == 0) goto Lb0
            goto Ld5
        Lb0:
            java.lang.Class<java.lang.CharSequence> r9 = java.lang.CharSequence.class
            java.lang.String r10 = "pop_guide"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r9, r0)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            java.lang.String r10 = com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget.j
            java.lang.Class<java.lang.CharSequence> r11 = java.lang.CharSequence.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r11, r0)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r9 = android.text.TextUtils.equals(r9, r10)
            if (r9 == 0) goto Ldc
            com.bytedance.android.live.liveinteract.voicechat.match.c r9 = r7.c
            if (r9 != 0) goto Ld1
            kotlin.jvm.internal.l.c(r8)
        Ld1:
            r9.n()
            goto Ldc
        Ld5:
            com.bytedance.android.live.liveinteract.voicechat.match.a r8 = r7.d
            if (r8 == 0) goto Ldc
            r8.e()
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget.a(com.bytedance.android.livesdk.message.model.bz, com.bytedance.android.livesdkapi.message.Text, boolean, boolean, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog == null || !chatMatchDialog.isShowing()) {
            return;
        }
        chatMatchDialog.dismiss();
    }

    public void onStop() {
        super.onStop();
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog == null || !chatMatchDialog.isShowing()) {
            return;
        }
        chatMatchDialog.dismiss();
    }

    public final void b() {
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            l.c("viewModel");
        }
        chatMatchViewModel.q();
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog == null || !chatMatchDialog.isShowing()) {
            return;
        }
        chatMatchDialog.dismiss();
    }

    public void onDestroy() {
        super.onDestroy();
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            l.c("viewModel");
        }
        if (chatMatchViewModel != null) {
            chatMatchViewModel.q();
        }
        Disposable disposable = this.e;
        if (disposable == null) {
            l.c("disposable");
        }
        if (disposable != null) {
            disposable.dispose();
        }
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            chatMatchDialog.dismiss();
        }
        d dVar = this.f;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        ShakeUtils shakeUtils = this.g;
        if (shakeUtils != null) {
            shakeUtils.a();
        }
        ShakeUtils shakeUtils2 = this.g;
        if (shakeUtils2 != null) {
            shakeUtils2.d();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        MutableLiveData<Boolean> b2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, bz.class) && ((bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite")).c == 2) {
            ChatMatchViewModel chatMatchViewModel = this.c;
            if (chatMatchViewModel == null) {
                l.c("viewModel");
            }
            if (!l.a((chatMatchViewModel == null || (b2 = chatMatchViewModel.b()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                a(this, (bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite"), null, true, false, "pop_guide", 8, null);
            }
        }
    }
}
