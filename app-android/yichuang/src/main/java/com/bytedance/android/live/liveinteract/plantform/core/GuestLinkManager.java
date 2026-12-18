package com.bytedance.android.live.liveinteract.plantform.core;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.live.liveinteract.videotalk.LinkControlUtils;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GuestLinkManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0012J:\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u001bJ\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020\u001bJ\u0006\u0010+\u001a\u00020\u001bJ\u0010\u0010,\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020&J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u00020\u001b2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u000e\u00103\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0012J&\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "isCancelingApply", "", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mIsJoiningChannel", "mListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IGuestLinkListener;", "Lkotlin/collections/ArrayList;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "state", "Lcom/bytedance/android/live/liveinteract/plantform/AudienceState;", "addListener", "", "listener", "apply", "linkMode", "", "position", "layout", "applyType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkApplyType;", "isFollowApply", "fromSource", "", "attach", "cancelApply", "reqFrom", "detach", "joinChannel", "leaveChannel", "loadHostLibrary", "context", "Landroid/content/Context;", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "removeListener", "reply", "roomId", "", "secToUserId", "replyType", "linkType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuestLinkManager implements com.ss.ugc.live.b.a.c_.g {
    private final com.ss.ugc.live.b.a.c_.d a;
    private final CompositeDisposable b;
    private final Room c;
    private com.bytedance.android.live.liveinteract.plantform.a d;
    private final ArrayList<IGuestLinkListener> e;
    private boolean f;
    private boolean g;
    private final com.bytedance.ies.sdk.widgets.a h;
    private final com.bytedance.android.live.linkpk.a i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/ApplyResult;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.c>> {
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType e;
        final /* synthetic */ String f;

        a(int i, long j, int i2, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, String str) {
            this.b = i;
            this.c = j;
            this.d = i2;
            this.e = bVar;
            this.f = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.c> dVar) {
            l.d(dVar, "response");
            com.bytedance.android.livesdk.chatroom.model.c cVar = (com.bytedance.android.livesdk.chatroom.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.c.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cVar.d, CharSequence.class, "com.byted.broadcast.lite"))) {
                GuestLinkManager.this.getI().b(String.valueOf(cVar.a));
            } else {
                GuestLinkManager.this.getI().b(cVar.d);
            }
            GuestLinkManager.this.getI().a(cVar.c);
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(1);
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = this.b;
            LinkSlardarMonitor.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.c), cVar.h, this.b, this.d, 0, this.e.a(), this.f);
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                IGuestLinkListener iGuestLinkListener = (IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite");
                l.b(cVar, "applyResult");
                iGuestLinkListener.onApplySuccess(cVar, this.d, this.e.a());
            }
            au.a(cVar.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "e", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        b(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkSlardarMonitor.c(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onApplyFailed(th);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        c(long j, String str) {
            this.b = j;
            this.c = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            GuestLinkManager.this.g = false;
            LinkSlardarMonitor.d(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b), this.c);
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onCancelApplySuccess(this.c);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        d(long j, String str) {
            this.b = j;
            this.c = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            GuestLinkManager.this.g = false;
            LinkSlardarMonitor.a(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b), this.c);
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onCancelApplyFailed(this.c, th);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<w>> {
        final /* synthetic */ long b;

        e(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<w> dVar) {
            GuestLinkManager.this.f = false;
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(2);
            LinkSlardarMonitor.d(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                IGuestLinkListener iGuestLinkListener = (IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite");
                l.b(dVar, "response");
                iGuestLinkListener.onJoinSuccess(dVar);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        f(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            GuestLinkManager.this.f = false;
            LinkControlUtils.INSTANCE.setBuindingLink(false);
            LinkSlardarMonitor.a(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onJoinFailed(th);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        g(long j, String str) {
            this.b = j;
            this.c = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            LinkSlardarMonitor.c(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b), this.c);
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onLeaveSuccess();
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        h(long j, String str) {
            this.b = j;
            this.c = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkSlardarMonitor.a(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b), this.c, (Boolean) null, 8, (Object) null);
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onLeaveFailed(th);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/AudienceLinkReplyResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.a>> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;

        i(int i, String str, long j) {
            this.b = i;
            this.c = str;
            this.d = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.a> dVar) {
            com.bytedance.android.livesdk.chatroom.model.interact.a aVar;
            if (dVar == null || (aVar = (com.bytedance.android.livesdk.chatroom.model.interact.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.a.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (this.b == dq.Agree.ordinal()) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aVar.g, CharSequence.class, "com.byted.broadcast.lite"))) {
                    GuestLinkManager.this.getI().b(String.valueOf(aVar.b));
                } else {
                    GuestLinkManager.this.getI().b(aVar.g);
                }
                GuestLinkManager.this.getI().c(aVar.f);
                GuestLinkManager.this.getI().b(aVar.d);
            }
            LinkSlardarMonitor.a(this.c, this.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.d));
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReplySuccess(aVar, this.b);
            }
        }
    }

    /* compiled from: GuestLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.h$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<Throwable> {
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        j(String str, int i, long j) {
            this.b = str;
            this.c = i;
            this.d = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkSlardarMonitor.a(this.b, this.c, th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.d));
            Iterator it = GuestLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReplyFailed(th);
            }
        }
    }

    public GuestLinkManager(com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.live.linkpk.a aVar2) {
        com.bytedance.android.live.linkpk.a aVar3 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        l.d(aVar3, "dataHolder");
        this.h = aVar;
        this.i = aVar3;
        this.a = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.b = new CompositeDisposable();
        Object b2 = aVar.b("data_room", new Room());
        l.b(b2, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.c = (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
        this.d = com.bytedance.android.live.liveinteract.plantform.a.NONE;
        this.e = new ArrayList<>();
    }

    /* renamed from: d, reason: from getter */
    public final com.bytedance.android.live.linkpk.a getI() {
        return this.i;
    }

    public final void a() {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.a(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar3 = this.a;
        if (dVar3 != null) {
            dVar3.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(IGuestLinkListener iGuestLinkListener) {
        IGuestLinkListener iGuestLinkListener2 = (IGuestLinkListener) ZeusTransformUtils.wrapperContextForParams(iGuestLinkListener, IGuestLinkListener.class, "com.byted.broadcast.lite");
        l.d(iGuestLinkListener2, "listener");
        this.e.add(iGuestLinkListener2);
    }

    public final void b(IGuestLinkListener iGuestLinkListener) {
        IGuestLinkListener iGuestLinkListener2 = (IGuestLinkListener) ZeusTransformUtils.wrapperContextForParams(iGuestLinkListener, IGuestLinkListener.class, "com.byted.broadcast.lite");
        l.d(iGuestLinkListener2, "listener");
        this.e.remove(iGuestLinkListener2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (1 != r2.intValue()) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r5 = this;
            com.ss.ugc.live.b.a.c_.d r0 = r5.a
            java.lang.String r1 = "com.byted.broadcast.lite"
            if (r0 == 0) goto L11
            java.lang.Class<com.ss.ugc.live.b.a.c_.g> r2 = com.ss.ugc.live.b.a.c_.g.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            com.ss.ugc.live.b.a.c_.g r2 = (com.ss.ugc.live.b.a.c_.g) r2
            r0.a(r2)
        L11:
            io.reactivex.disposables.CompositeDisposable r0 = r5.b
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L1e
            io.reactivex.disposables.CompositeDisposable r0 = r5.b
            r0.dispose()
        L1e:
            r0 = 2
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a r2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a()
            java.lang.String r3 = "LinkPlayerState.inst()"
            kotlin.jvm.internal.l.b(r2, r3)
            java.lang.Object r2 = r2.q()
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L37
            goto L3d
        L37:
            int r2 = r2.intValue()
            if (r0 == r2) goto L5a
        L3d:
            r0 = 1
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a r2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a()
            kotlin.jvm.internal.l.b(r2, r3)
            java.lang.Object r2 = r2.q()
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L54
            goto L9c
        L54:
            int r2 = r2.intValue()
            if (r0 != r2) goto L9c
        L5a:
            com.bytedance.android.live.network.b r0 = com.bytedance.android.live.network.b_.a()
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.api.LinkApi> r2 = com.bytedance.android.live.liveinteract.plantform.api.LinkApi.class
            java.lang.Object r0 = r0.a(r2)
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.api.LinkApi> r2 = com.bytedance.android.live.liveinteract.plantform.api.LinkApi.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.bytedance.android.live.liveinteract.plantform.api.LinkApi r0 = (com.bytedance.android.live.liveinteract.plantform.api.LinkApi) r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r5.c
            long r2 = r2.getId()
            java.lang.String r4 = "live_end"
            io.reactivex.Single r0 = r0.leave(r2, r4)
            com.bytedance.android.live.core.rxutils.f r2 = com.bytedance.android.live.core.rxutils.j.a()
            java.lang.Class<io.reactivex.SingleTransformer> r3 = io.reactivex.SingleTransformer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            io.reactivex.SingleTransformer r2 = (io.reactivex.SingleTransformer) r2
            io.reactivex.Single r0 = r0.compose(r2)
            io.reactivex.functions.Consumer r2 = io.reactivex.internal.functions.Functions.emptyConsumer()
            com.bytedance.android.live.liveinteract.api.c_.h r3 = new com.bytedance.android.live.liveinteract.api.c_.h
            r3.<init>()
            java.lang.Class<io.reactivex.functions.Consumer> r4 = io.reactivex.functions.Consumer.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            io.reactivex.functions.Consumer r1 = (io.reactivex.functions.Consumer) r1
            r0.subscribe(r2, r1)
        L9c:
            java.util.ArrayList<com.bytedance.android.live.liveinteract.plantform.d.l> r0 = r5.e
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager.b():void");
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
            int type = caVar.getType();
            if (type == 2) {
                LinkControlUtils.INSTANCE.setBuindingLink(true);
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(caVar.K, CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.i.a(String.valueOf(caVar.c));
                } else {
                    this.i.a(caVar.K);
                }
                this.i.a(caVar.V);
                this.i.c(caVar.F);
                LinkSlardarMonitor.b(caVar.getMessageId(), caVar.F);
                Iterator<IGuestLinkListener> it = this.e.iterator();
                while (it.hasNext()) {
                    ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReceivePermit((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite"));
                }
                return;
            }
            if (type == 3) {
                LinkSlardarMonitor.c(caVar.getMessageId());
                Iterator<IGuestLinkListener> it2 = this.e.iterator();
                while (it2.hasNext()) {
                    ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it2.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onKickOut();
                }
                return;
            }
            if (type != 12) {
                return;
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(caVar.K, CharSequence.class, "com.byted.broadcast.lite"))) {
                this.i.a(String.valueOf(caVar.c));
            } else {
                this.i.a(caVar.K);
            }
            this.i.a(caVar.V);
            LinkSlardarMonitor.a(caVar.getMessageId(), caVar.x);
            Iterator<IGuestLinkListener> it3 = this.e.iterator();
            while (it3.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it3.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReceiveInvite((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite"));
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            int i2 = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
            if (i2 == 12) {
                Iterator<IGuestLinkListener> it4 = this.e.iterator();
                while (it4.hasNext()) {
                    ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it4.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReceiveUpdateUser((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                }
                return;
            } else if (i2 == 24) {
                Iterator<IGuestLinkListener> it5 = this.e.iterator();
                while (it5.hasNext()) {
                    ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it5.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onAnchorSwitchStream((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                }
                return;
            } else {
                if (i2 != 101) {
                    return;
                }
                Iterator<IGuestLinkListener> it6 = this.e.iterator();
                while (it6.hasNext()) {
                    ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it6.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onSysKickOut((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                }
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bz.class)) {
            Iterator<IGuestLinkListener> it7 = this.e.iterator();
            while (it7.hasNext()) {
                ((IGuestLinkListener) ZeusTransformUtils.preCheckCast(it7.next(), IGuestLinkListener.class, "com.byted.broadcast.lite")).onReplyGuide((bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public static /* synthetic */ void a(GuestLinkManager guestLinkManager, int i2, int i3, int i4, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, boolean z, String str, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            bVar = com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.a;
        }
        guestLinkManager.a(i2, i3, i4, bVar, (i5 & 16) != 0 ? false : z, str);
    }

    public final void a(int i2, int i3, int i4, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, boolean z, String str) {
        l.d(bVar, "applyType");
        l.d(str, "fromSource");
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() == 4 && !com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
            return;
        }
        if ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() == 8 || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() == 12) && !com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.f()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = i2;
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        l.b(h2, "LinkInRoomDataHolder.inst()");
        h2.b(false);
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("link_type", String.valueOf(i2));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("position", String.valueOf(i3));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("layout", String.valueOf(i4));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("apply_type", String.valueOf(bVar.a()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("apply_after_follow", String.valueOf(z));
        String str2 = ChatMatchWidget.b.b() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE;
        SettingKey<LiveFastMatchConfig> settingKey = LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS;
        l.b(settingKey, "LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS");
        if (((LiveFastMatchConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveFastMatchConfig.class, "com.byted.broadcast.lite")).b()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS, str2);
        }
        Object b2 = this.h.b("user_distribution_source", "");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite");
        if (!(!(charSequence == null || charSequence.length() == 0))) {
            b2 = null;
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite");
        if (str3 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_distribution_source", str3);
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).apply(this.c.getId(), this.c.getOwnerUserId(), (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(i2, currentTimeMillis, i3, bVar, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, String str, int i2, int i3) {
        l.d(str, "secToUserId");
        long currentTimeMillis = System.currentTimeMillis();
        Object b2 = this.h.b("user_distribution_source", "");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite");
        if (!(!(charSequence == null || charSequence.length() == 0))) {
            b2 = null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite");
        String str3 = str2 != null ? str2 : "";
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        l.b(h2, "LinkInRoomDataHolder.inst()");
        h2.b(false);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = i3;
        this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).reply(j2, str, i2, 16, i3, str3).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(i2, str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(str, i2, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV1(this.c.getId()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(String str) {
        l.d(str, "reqFrom");
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.c.getId(), str).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(currentTimeMillis, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(currentTimeMillis, str), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void b(String str) {
        l.d(str, "reqFrom");
        if (this.g) {
            return;
        }
        this.g = true;
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.c.getId(), str).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(currentTimeMillis, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(currentTimeMillis, str), Consumer.class, "com.byted.broadcast.lite")));
    }
}
