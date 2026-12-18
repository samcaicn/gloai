package com.bytedance.android.live.liveinteract.plantform.core;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.InteractALogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AdminLinkManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u001eJ\u0016\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011J&\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%J\u0006\u0010,\u001a\u00020\u001eJ \u0010-\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010\u00112\u0006\u0010&\u001a\u00020\u0011J\u001e\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020%J\u0012\u00103\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0016\u00106\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011J\u000e\u00107\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "isFinishing", "", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mInvitingUidSet", "Ljava/util/HashSet;", "", "mIsAnchor", "mIsJoiningChannel", "mListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IAdminLinkListener;", "Lkotlin/collections/ArrayList;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mPermittingUidSet", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "addListener", "", "linkListener", "attach", "clearRequestUidSet", "detach", "finish", "layout", "", "requestFrom", "invite", "roomId", "", "uid", "secUid", "joinChannel", "kickOut", "lockPosition", "context", "Landroid/content/Context;", "position", "lockStatus", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "permit", "removeListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AdminLinkManager implements com.ss.ugc.live.b.a.c_.g {
    private final com.ss.ugc.live.b.a.c_.d a;
    private final CompositeDisposable b;
    private final Room c;
    private final boolean d;
    private final ArrayList<IAdminLinkListener> e;
    private final HashSet<String> f;
    private final HashSet<String> g;
    private boolean h;
    private boolean i;
    private final com.bytedance.ies.sdk.widgets.a j;
    private final com.bytedance.android.live.linkpk.a k;

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ long b;

        a(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            AdminLinkManager.this.i = false;
            LinkSlardarMonitor.e(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onFinishSuccess();
            }
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        b(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AdminLinkManager.this.i = false;
            LinkSlardarMonitor.b(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onFinishFailed(th);
            }
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<o>> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        c(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<o> dVar) {
            o oVar;
            AdminLinkManager.this.g.remove(this.b);
            if (dVar == null || (oVar = (o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (AdminLinkManager.this.d) {
                AdminLinkManager.this.getK().a(oVar.b);
            }
            LinkSlardarMonitor.c(this.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.c));
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onInviteSuccess(this.b, oVar);
            }
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        d(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AdminLinkManager.this.g.remove(this.b);
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onInviteFailed(this.b, th);
            }
            LinkSlardarMonitor.b(this.b, th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.c));
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$e */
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
            AdminLinkManager.this.h = false;
            LinkSlardarMonitor.d(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                IAdminLinkListener iAdminLinkListener = (IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(dVar, "it");
                iAdminLinkListener.onJoinSuccess(dVar);
            }
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$f */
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
            AdminLinkManager.this.h = false;
            LinkSlardarMonitor.a(th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.b));
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onJoinFailed(th);
            }
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ String b;

        g(String str) {
            this.b = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onKickOutSuccess(this.b);
            }
            LinkSlardarMonitor.e(this.b);
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        final /* synthetic */ String b;

        h(String str) {
            this.b = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onKickOutFailed(this.b, th);
            }
            LinkSlardarMonitor.e(this.b, th);
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LockPositionData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        public static final i a = new i();

        i() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<Throwable> {
        final /* synthetic */ Context a;

        j(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.utils.o.a(this.a, th);
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkInitResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.e>> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        k(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.e> dVar) {
            AdminLinkManager.this.f.remove(this.b);
            if (dVar == null || ((com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onPermitSuccess(this.b);
            }
            LinkSlardarMonitor.b(this.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.c));
        }
    }

    /* compiled from: AdminLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Consumer<Throwable> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        l(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AdminLinkManager.this.f.remove(this.b);
            Iterator it = AdminLinkManager.this.e.iterator();
            while (it.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onPermitFailed(this.b, th);
            }
            LinkSlardarMonitor.a(this.b, th, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(this.c));
        }
    }

    public AdminLinkManager(com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.live.linkpk.a aVar2) {
        com.bytedance.android.live.linkpk.a aVar3 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        kotlin.jvm.internal.l.d(aVar3, "dataHolder");
        this.j = aVar;
        this.k = aVar3;
        this.a = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.b = new CompositeDisposable();
        Object b2 = aVar.b("data_room", new Room());
        kotlin.jvm.internal.l.b(b2, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.c = (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
        Object b3 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b3, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.d = ((Boolean) ZeusTransformUtils.preCheckCast(b3, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.e = new ArrayList<>();
        this.f = new HashSet<>();
        this.g = new HashSet<>();
    }

    /* renamed from: e, reason: from getter */
    public final com.bytedance.android.live.linkpk.a getK() {
        return this.k;
    }

    public void a() {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(IAdminLinkListener iAdminLinkListener) {
        IAdminLinkListener iAdminLinkListener2 = (IAdminLinkListener) ZeusTransformUtils.wrapperContextForParams(iAdminLinkListener, IAdminLinkListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iAdminLinkListener2, "linkListener");
        this.e.add(iAdminLinkListener2);
    }

    public final void b(IAdminLinkListener iAdminLinkListener) {
        IAdminLinkListener iAdminLinkListener2 = (IAdminLinkListener) ZeusTransformUtils.wrapperContextForParams(iAdminLinkListener, IAdminLinkListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iAdminLinkListener2, "linkListener");
        if (this.e.contains(iAdminLinkListener2)) {
            this.e.remove(iAdminLinkListener2);
        }
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "uid");
        kotlin.jvm.internal.l.d(str2, "secUid");
        if (this.f.contains(str)) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "permit request already sent for " + str);
            return;
        }
        this.f.add(str);
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).permit(this.c.getId(), str, str2).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new l(str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, String str, String str2, int i2) {
        kotlin.jvm.internal.l.d(str, "uid");
        kotlin.jvm.internal.l.d(str2, "secUid");
        if (this.g.contains(str)) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "invite request already sent for " + str);
            return;
        }
        this.g.add(str);
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).invite(j2, str2, i2).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(String str, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "uid");
        kotlin.jvm.internal.l.d(str3, "requestFrom");
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).kickOut(this.c.getId(), str, str2, str3).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(str), Consumer.class, "com.byted.broadcast.lite")));
        TalkRoomLogUtils.a(str, this.d ? "anchor" : "administrator", (Boolean) null, (List) null, 12, (Object) null);
    }

    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        InteractALogUtils.a("join channel");
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV1(this.c.getId()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(int i2, String str) {
        kotlin.jvm.internal.l.d(str, "requestFrom");
        if (this.i) {
            return;
        }
        this.i = true;
        long currentTimeMillis = System.currentTimeMillis();
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).finishV1(this.c.getId(), i2, str).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(Context context, int i2, int i3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        this.b.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).lockPosition(this.c.getId(), i2, i3).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(i.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(context2), Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            switch (((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType()) {
                case 13:
                    LinkSlardarMonitor.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getMessageId(), ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).n);
                    Iterator<IAdminLinkListener> it = this.e.iterator();
                    while (it.hasNext()) {
                        ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onReceiveReply((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite"));
                    }
                    return;
                case 14:
                    String str = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).x;
                    kotlin.jvm.internal.l.b(str, "message.fromUserId");
                    LinkSlardarMonitor.a(str, ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getMessageId());
                    Iterator<IAdminLinkListener> it2 = this.e.iterator();
                    while (it2.hasNext()) {
                        ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it2.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onReceiveAutoJoin((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite"));
                    }
                    return;
                case 15:
                    Iterator<IAdminLinkListener> it3 = this.e.iterator();
                    while (it3.hasNext()) {
                        ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it3.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onReceiveAgreeAdminFirstInvite((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite"));
                    }
                    return;
                default:
                    return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bz.class)) {
            Iterator<IAdminLinkListener> it4 = this.e.iterator();
            while (it4.hasNext()) {
                ((IAdminLinkListener) ZeusTransformUtils.preCheckCast(it4.next(), IAdminLinkListener.class, "com.byted.broadcast.lite")).onReceiveLinkMicGuide((bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void c() {
        this.f.clear();
        this.g.clear();
    }

    public final void d() {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        if (!this.b.isDisposed()) {
            this.b.dispose();
        }
        this.e.clear();
        c();
    }
}
