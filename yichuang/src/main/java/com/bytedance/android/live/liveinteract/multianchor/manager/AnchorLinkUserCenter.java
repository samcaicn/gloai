package com.bytedance.android.live.liveinteract.multianchor.manager;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleStatsMeta;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkStatsMeta;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLinkedListChangeContent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.l;

/* compiled from: AnchorLinkUserCenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0013J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0016H\u0016J\u000e\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0013J\u000e\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020\u001fJ\b\u00102\u001a\u00020+H\u0016J\u0006\u00103\u001a\u00020+J\u0006\u00104\u001a\u00020+J\u0006\u00105\u001a\u00020+J\b\u00106\u001a\u00020+H\u0016J\u0006\u00107\u001a\u000208J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00130:J\u001e\u0010;\u001a\u0004\u0018\u00010#2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\u0010<\u001a\u0004\u0018\u00010\u001fH\u0016J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130:J\u0012\u0010>\u001a\u0004\u0018\u00010#2\b\u0010<\u001a\u0004\u0018\u00010\u001fJ\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0:J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020#0:J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020#0BH\u0016J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020#0BH\u0016J$\u0010D\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020\u001f2\b\u0010F\u001a\u0004\u0018\u00010\u001f2\b\u0010G\u001a\u0004\u0018\u00010#H\u0002J\b\u0010H\u001a\u00020+H\u0016J\b\u0010I\u001a\u00020+H\u0016J\u0012\u0010J\u001a\u00020+2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0018\u0010M\u001a\u00020+2\u0006\u0010N\u001a\u0002082\u0006\u0010O\u001a\u00020\u001fH\u0016J\u000e\u0010P\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0013J\u0012\u0010Q\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010R\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020#0\u0015j\b\u0012\u0004\u0012\u00020#`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010$\u001a\u0012\u0012\u0004\u0012\u00020#0\u0015j\b\u0012\u0004\u0012\u00020#`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u0012\u0012\u0004\u0012\u00020#0\u0015j\b\u0012\u0004\u0012\u00020#`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\n¨\u0006S"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "battleStatsMetaData", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/BattleStatsMeta;", "getBattleStatsMetaData", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "channelId", "", "getChannelId", "()J", "setChannelId", "(J)V", "mApplicantList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/android/live/base/model/user/User;", "mCallbacks", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$Callback;", "Lkotlin/collections/ArrayList;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "mInviteeList", "mIsAnchor", "", "mLogShowList", "", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mOnlineAndWaitingList", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "mOnlineUserList", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "mWaitingUserList", "showLastBattleResult", "getShowLastBattleResult", "addApplicant", "", "user", "addCallback", "callback", "addInvitee", "addLogShow", "userId", "attach", "clear", "clearInvitee", "clearLogShowList", "detach", "getAnchorConnectStatus", "", "getApplicantList", "", "getGuestInfo", "interactId", "getInviteeList", "getLinkUserByInteractId", "getLogShowList", "getOnlineAndWaitingList", "getOnlineUserList", "", "getWaitingList", "isSamePerson", "aUserId", "aInteractId", "b", "onEnterBackground", "onEnterForeground", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "queryLinkList", NotificationCompat.CATEGORY_STATUS, "reqSrc", "removeApplicant", "removeCallback", "removeInvitee", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkUserCenter implements com.bytedance.android.live.liveinteract.plantform.a.b, com.ss.ugc.live.b.a.c_.g {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.e> f5637a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.e> f5638b;

    /* renamed from: c, reason: collision with root package name */
    private final CopyOnWriteArrayList<User> f5639c;
    private final CopyOnWriteArrayList<User> d;
    private final CopyOnWriteArrayList<String> e;
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.e> f;
    private final CompositeDisposable g;
    private final ArrayList<b.b> h;
    private final com.bytedance.ies.sdk.widgets.e<BattleStatsMeta> i;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> j;
    private long k;
    private com.ss.ugc.live.b.a.c_.d l;
    private boolean m;
    private com.bytedance.ies.sdk.widgets.a n;

    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f5640a = new a();

        a() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5641a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f5642a = new c();

        c() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f5643a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUserList;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.multianchor.g.f>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5645b;

        f(int i) {
            this.f5645b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: Comparisons.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a<T> implements Comparator<T> {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: Comparisons.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b<T> implements Comparator<T> {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: Comparisons.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$f$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c<T> implements Comparator<T> {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"));
            }
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.multianchor.g.f> dVar) {
            com.bytedance.android.live.liveinteract.multianchor.g.f fVar;
            List<com.bytedance.android.live.liveinteract.multianchor.g.e> list;
            LinkStatsMeta linkStatsMeta;
            com.bytedance.android.live.liveinteract.multianchor.g.f fVar2;
            AnchorLinkUserCenter.this.a().setValue((dVar == null || (fVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite")) == null) ? null : fVar2.f5660b);
            if (dVar == null || (fVar = (com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite")) == null || (list = fVar.f5659a) == null) {
                return;
            }
            int i = this.f5645b;
            boolean z = false;
            if (i == 1 || i == 4) {
                AnchorLinkUserCenter.this.f5638b.clear();
                ArrayList arrayList = AnchorLinkUserCenter.this.f5638b;
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t : iterable) {
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 1) {
                        collection.add(t);
                    }
                }
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
                Iterator it = AnchorLinkUserCenter.this.h.iterator();
                while (it.hasNext()) {
                    b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        bVar.a((List) ZeusTransformUtils.preCheckCast(AnchorLinkUserCenter.this.f5638b, List.class, "com.byted.broadcast.lite"), list.size());
                    }
                }
            }
            int i2 = this.f5645b;
            if (i2 == 2 || i2 == 4) {
                AnchorLinkUserCenter.this.f5637a.clear();
                ArrayList arrayList2 = AnchorLinkUserCenter.this.f5637a;
                Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t2 : iterable2) {
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 2) {
                        collection2.add(t2);
                    }
                }
                arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
                List list2 = (List) ZeusTransformUtils.preCheckCast(AnchorLinkUserCenter.this.f5637a, List.class, "com.byted.broadcast.lite");
                if (list2.size() > 1) {
                    s.a(list2, (Comparator) ZeusTransformUtils.preCheckCast(new a(), Comparator.class, "com.byted.broadcast.lite"));
                }
                Iterator it2 = AnchorLinkUserCenter.this.h.iterator();
                while (it2.hasNext()) {
                    b.b bVar2 = (b.b) ZeusTransformUtils.preCheckCast(it2.next(), b.b.class, "com.byted.broadcast.lite");
                    if (bVar2 != null) {
                        bVar2.a((List) ZeusTransformUtils.preCheckCast(AnchorLinkUserCenter.this.f5637a, List.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            if (this.f5645b == 4) {
                AnchorLinkUserCenter.this.f.clear();
                ArrayList arrayList3 = AnchorLinkUserCenter.this.f;
                Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t3 : iterable3) {
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t3, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 2) {
                        collection3.add(t3);
                    }
                }
                arrayList3.addAll((Collection) ZeusTransformUtils.preCheckCast(s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new b(), Comparator.class, "com.byted.broadcast.lite")), Collection.class, "com.byted.broadcast.lite"));
                ArrayList arrayList4 = AnchorLinkUserCenter.this.f;
                Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t4 : iterable4) {
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t4, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 1) {
                        collection4.add(t4);
                    }
                }
                arrayList4.addAll((Collection) ZeusTransformUtils.preCheckCast(s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection4, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new c(), Comparator.class, "com.byted.broadcast.lite")), Collection.class, "com.byted.broadcast.lite"));
                Iterator it3 = AnchorLinkUserCenter.this.h.iterator();
                while (it3.hasNext()) {
                    b.b bVar3 = (b.b) ZeusTransformUtils.preCheckCast(it3.next(), b.b.class, "com.byted.broadcast.lite");
                    if (bVar3 != null) {
                        bVar3.c((List) ZeusTransformUtils.preCheckCast(AnchorLinkUserCenter.this.f, List.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            com.bytedance.ies.sdk.widgets.e<Boolean> b2 = AnchorLinkUserCenter.this.b();
            com.bytedance.android.live.liveinteract.multianchor.g.f fVar3 = (com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite");
            if (fVar3 != null && (linkStatsMeta = fVar3.f5661c) != null && linkStatsMeta.battleDisplayEntrance) {
                z = true;
            }
            b2.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorLinkUserCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f5646a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    public AnchorLinkUserCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "mDataCenter");
        this.n = aVar;
        this.f5637a = new ArrayList<>();
        this.f5638b = new ArrayList<>();
        this.f5639c = new CopyOnWriteArrayList<>();
        this.d = new CopyOnWriteArrayList<>();
        this.e = new CopyOnWriteArrayList<>();
        this.f = new ArrayList<>();
        this.g = new CompositeDisposable();
        this.h = new ArrayList<>();
        this.i = new com.bytedance.ies.sdk.widgets.e<>();
        this.j = new com.bytedance.ies.sdk.widgets.e<>();
        this.k = com.bytedance.android.live.linkpk.c.h().e();
        this.l = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.n.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        Object b2 = this.n.b("data_is_anchor", false);
        l.b(b2, "mDataCenter.get<Boolean>…nt.DATA_IS_ANCHOR, false)");
        this.m = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final com.bytedance.ies.sdk.widgets.e<BattleStatsMeta> a() {
        return this.i;
    }

    public final com.bytedance.ies.sdk.widgets.e<Boolean> b() {
        return this.j;
    }

    public final long c() {
        return com.bytedance.android.live.linkpk.c.h().e();
    }

    public void d() {
        com.ss.ugc.live.b.a.c_.d dVar = this.l;
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar2 = this.l;
        if (dVar2 != null) {
            dVar2.a(MessageType.PIX_ACTIVITY_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public void e() {
        com.ss.ugc.live.b.a.c_.d dVar = this.l;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.g.dispose();
        this.h.clear();
        this.f5637a.clear();
        this.f5638b.clear();
        this.f.clear();
        this.f5639c.clear();
        this.d.clear();
        this.e.clear();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        List list;
        List list2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            if (((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 2 || ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 7) {
                int i = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
                if (i == 6) {
                    LinkerEnterContent linkerEnterContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).h;
                    this.f5637a.clear();
                    if (linkerEnterContent != null && (list = linkerEnterContent.mLinkUsers) != null) {
                        this.f5637a.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
                    }
                    Iterator<b.b> it = this.h.iterator();
                    while (it.hasNext()) {
                        ((b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite")).a((List) ZeusTransformUtils.preCheckCast(this.f5637a, List.class, "com.byted.broadcast.lite"));
                    }
                    return;
                }
                if (i == 7) {
                    a(4, "receive_link_message_7");
                    return;
                }
                if (i == 10) {
                    if (this.m) {
                        a(4, "receive_link_message_10");
                        return;
                    }
                    return;
                }
                if (i != 11) {
                    return;
                }
                LinkerLinkedListChangeContent linkerLinkedListChangeContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).m;
                this.f5637a.clear();
                if (linkerLinkedListChangeContent != null && (list2 = linkerLinkedListChangeContent.mLinkUsers) != null) {
                    this.f5637a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
                }
                List list3 = (List) ZeusTransformUtils.preCheckCast(this.f5637a, List.class, "com.byted.broadcast.lite");
                if (list3.size() > 1) {
                    s.a(list3, (Comparator) ZeusTransformUtils.preCheckCast(new e(), Comparator.class, "com.byted.broadcast.lite"));
                }
                Iterator<b.b> it2 = this.h.iterator();
                while (it2.hasNext()) {
                    ((b.b) ZeusTransformUtils.preCheckCast(it2.next(), b.b.class, "com.byted.broadcast.lite")).a((List) ZeusTransformUtils.preCheckCast(this.f5637a, List.class, "com.byted.broadcast.lite"));
                }
                if (this.m) {
                    a(4, "receive_link_message_11");
                }
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.f.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).f5657b), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(b.b bVar) {
        b.b bVar2 = (b.b) ZeusTransformUtils.wrapperContextForParams(bVar, b.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "callback");
        this.h.add(bVar2);
    }

    public void b(b.b bVar) {
        b.b bVar2 = (b.b) ZeusTransformUtils.wrapperContextForParams(bVar, b.b.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.h, Collection.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(collection, "null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        aa.a(collection).remove(bVar2);
    }

    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> f() {
        return (List) ZeusTransformUtils.preCheckCast(this.f5637a, List.class, "com.byted.broadcast.lite");
    }

    public final void g() {
        this.f5638b.clear();
        this.f5637a.clear();
        this.f.clear();
        Iterator<b.b> it = this.h.iterator();
        while (it.hasNext()) {
            b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
            bVar.a((List) ZeusTransformUtils.preCheckCast(this.f5638b, List.class, "com.byted.broadcast.lite"), 0);
            bVar.a((List) ZeusTransformUtils.preCheckCast(this.f5637a, List.class, "com.byted.broadcast.lite"));
            bVar.c((List) ZeusTransformUtils.preCheckCast(this.f, List.class, "com.byted.broadcast.lite"));
        }
    }

    public void h() {
        com.bytedance.android.livesdk.message.f fVar = new com.bytedance.android.livesdk.message.f();
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        if (h.f4368c == 0) {
            return;
        }
        fVar.i = 100101;
        fVar.e = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b().toString();
        l.b(h, "dataHolder");
        fVar.g = h.b();
        fVar.b = "0";
        fVar.c = "0";
        fVar.d = "0";
        this.g.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV3(h.f4368c, GsonHelper.get().toJson(fVar), (long[]) null, 7).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.f5640a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.f5641a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void i() {
        com.bytedance.android.livesdk.message.f fVar = new com.bytedance.android.livesdk.message.f();
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        if (h.f4368c == 0) {
            return;
        }
        fVar.i = 100102;
        fVar.e = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b().toString();
        l.b(h, "dataHolder");
        fVar.g = h.b();
        fVar.b = "0";
        fVar.c = "0";
        fVar.d = "0";
        this.g.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV3(h.f4368c, GsonHelper.get().toJson(fVar), (long[]) null, 7).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.f5642a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.f5643a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public final com.bytedance.android.live.liveinteract.multianchor.g.e a(String str) {
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = this.f5637a.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            l.b(eVar, "linkUser");
            if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(eVar.b(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return eVar;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it2 = this.f5638b.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            l.b(eVar2, "linkUser");
            if (TextUtils.equals(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast(eVar2.b(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return eVar2;
            }
        }
        return null;
    }

    public void a(int i, String str) {
        l.d(str, "reqSrc");
        if (c() == 0) {
            return;
        }
        this.g.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getLinkAnchorList(c(), i, 0L, -1L, 7, !this.m, str).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(i), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.f5646a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(User user) {
        l.d(user, "user");
        this.f5639c.add(user);
        Iterator<b.b> it = this.h.iterator();
        while (it.hasNext()) {
            b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.b((List) ZeusTransformUtils.preCheckCast(this.f5639c, List.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void b(User user) {
        l.d(user, "user");
        this.f5639c.remove(user);
        Iterator<b.b> it = this.h.iterator();
        while (it.hasNext()) {
            b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.b((List) ZeusTransformUtils.preCheckCast(this.f5639c, List.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final List<User> j() {
        return (List) ZeusTransformUtils.preCheckCast(this.f5639c, List.class, "com.byted.broadcast.lite");
    }

    public final void c(User user) {
        l.d(user, "user");
        this.d.add(user);
        Iterator<b.b> it = this.h.iterator();
        while (it.hasNext()) {
            b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.e((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void d(User user) {
        l.d(user, "user");
        this.d.remove(user);
        Iterator<b.b> it = this.h.iterator();
        while (it.hasNext()) {
            b.b bVar = (b.b) ZeusTransformUtils.preCheckCast(it.next(), b.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.e((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void b(String str) {
        l.d(str, "userId");
        this.e.add(str);
    }

    public final void k() {
        this.e.clear();
    }

    public final List<String> l() {
        return (List) ZeusTransformUtils.preCheckCast(this.e, List.class, "com.byted.broadcast.lite");
    }

    public final List<User> m() {
        return (List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite");
    }

    public final List<com.bytedance.android.live.liveinteract.multianchor.g.e> n() {
        return (List) ZeusTransformUtils.preCheckCast(this.f, List.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.live.liveinteract.multianchor.g.e a(String str, String str2) {
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = this.f5637a.iterator();
        while (true) {
            if (it.hasNext()) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
                    l.b(eVar, "linkUser");
                    if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(eVar.b(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        return eVar;
                    }
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    User a2 = eVar != null ? eVar.a() : null;
                    l.b(a2, "linkUser?.user");
                    if (l.a(str, a2.getId())) {
                        return eVar;
                    }
                }
            } else {
                Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it2 = this.f5638b.iterator();
                while (it2.hasNext()) {
                    com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
                        l.b(eVar2, "linkUser");
                        if (TextUtils.equals(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast(eVar2.b(), CharSequence.class, "com.byted.broadcast.lite"))) {
                            return eVar2;
                        }
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                        User a3 = eVar2 != null ? eVar2.a() : null;
                        l.b(a3, "linkUser?.user");
                        if (l.a(str, a3.getId())) {
                            return eVar2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public final int o() {
        if (!((Collection) ZeusTransformUtils.preCheckCast(this.f5637a, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            com.bytedance.android.live.linkpk.c.h().aC = this.f5637a.size();
        } else {
            com.bytedance.android.live.linkpk.c.h().aC = 1;
        }
        return com.bytedance.android.live.linkpk.c.h().aC;
    }
}
