package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.app.Activity;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Metadata;

/* compiled from: BaseTalkApplyListPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J \u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListContract$Presenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListContract$View;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListContract$View;)V", "mApplyHasMore", "", "mApplyPagingModifyAfter", "", "checkApply", "", "checkInvite", "fetchList", "isRefersh", "count", "cursor", "", "fetchOnlineFriends", "oldFetchList", "sendLinkCall", "showShareDialog", "type", "", "activity", "Landroid/app/Activity;", "updateModifyAfter", "players", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseTalkApplyListPresenter extends BaseTalkApplyListContract.a {
    private boolean mApplyHasMore;
    private long mApplyPagingModifyAfter;
    private final Room room;

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$checkApply$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.i iVar;
            BaseTalkApplyListContract.b access$getMView$p;
            if (dVar == null || (iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this)) == null) {
                return;
            }
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = iVar.a;
            kotlin.jvm.internal.l.b(list, "it.mPlayerInfo");
            access$getMView$p.onCheckApplySuccess(list);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$checkApply$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$checkInvite$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.i iVar;
            BaseTalkApplyListContract.b access$getMView$p;
            if (dVar == null || (iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this)) == null) {
                return;
            }
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = iVar.a;
            kotlin.jvm.internal.l.b(list, "it.mPlayerInfo");
            access$getMView$p.onCheckInviteSuccess(list);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$checkInvite$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$fetchList$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f4699b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4700c;

        e(long j, boolean z) {
            this.f4699b = j;
            this.f4700c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            long updateModifyAfter;
            com.bytedance.android.live.liveinteract.plantform.model.i iVar;
            BaseTalkApplyListPresenter baseTalkApplyListPresenter = BaseTalkApplyListPresenter.this;
            if (this.f4700c) {
                updateModifyAfter = 0;
            } else {
                Object obj = dVar.data;
                kotlin.jvm.internal.l.b(obj, "response.data");
                updateModifyAfter = baseTalkApplyListPresenter.updateModifyAfter((com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite"));
            }
            baseTalkApplyListPresenter.mApplyPagingModifyAfter = updateModifyAfter;
            if (dVar == null || (iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            BaseTalkApplyListPresenter.this.mApplyHasMore = iVar.c;
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            if (access$getMView$p != null) {
                List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = iVar.a;
                kotlin.jvm.internal.l.b(list, "it.mPlayerInfo");
                int i = iVar.d;
                boolean z = BaseTalkApplyListPresenter.this.mApplyHasMore;
                String str = iVar.e;
                if (str == null) {
                    str = "";
                }
                access$getMView$p.onFetchApplySuccess(list, i, z, str);
            }
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(iVar.d, false, true);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$fetchList$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<Throwable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f4702b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4703c;

        f(long j, boolean z) {
            this.f4702b = j;
            this.f4703c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onFailed(th);
            BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this).hasSearchMore(false);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$fetchOnlineFriends$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b>> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b> dVar) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b bVar;
            BaseTalkApplyListContract.b access$getMView$p;
            if (dVar == null || (bVar = (com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this)) == null) {
                return;
            }
            access$getMView$p.onFetchOnlineFriendsSuccess(bVar);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$fetchOnlineFriends$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$oldFetchList$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.i iVar;
            BaseTalkApplyListContract.b access$getMView$p;
            if (dVar == null || (iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this)) == null) {
                return;
            }
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = iVar.a;
            kotlin.jvm.internal.l.b(list, "it.mPlayerInfo");
            access$getMView$p.onFetchOldApplySuccess(list);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$oldFetchList$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j<T> implements Consumer<Throwable> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/CallToLinkData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$sendLinkCall$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            BaseTalkApplyListContract.b access$getMView$p;
            if (dVar == null || (access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this)) == null) {
                return;
            }
            access$getMView$p.onSendLinkCallSuccess(dVar.statusCode);
        }
    }

    /* compiled from: BaseTalkApplyListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListPresenter$sendLinkCall$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l<T> implements Consumer<Throwable> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkApplyListContract.b access$getMView$p = BaseTalkApplyListPresenter.access$getMView$p(BaseTalkApplyListPresenter.this);
            kotlin.jvm.internal.l.b(th, "it");
            access$getMView$p.onSendCallFail(th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkApplyListPresenter(Room room, BaseTalkApplyListContract.b bVar) {
        super(bVar);
        kotlin.jvm.internal.l.d(bVar, "view");
        this.room = room;
        this.mApplyHasMore = true;
    }

    public static final /* synthetic */ BaseTalkApplyListContract.b access$getMView$p(BaseTalkApplyListPresenter baseTalkApplyListPresenter) {
        return (BaseTalkApplyListContract.b) ZeusTransformUtils.preCheckCast(baseTalkApplyListPresenter.mView, BaseTalkApplyListContract.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void checkApply() {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 1, 0, false).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void checkInvite() {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 1, 1, false).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void oldFetchList() {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 1, 0, false).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new i(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void sendLinkCall() {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).sendLinkCall(room.getId()).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void fetchList(boolean isRefersh, long count, String cursor) {
        Room room;
        kotlin.jvm.internal.l.d(cursor, "cursor");
        if (isRefersh) {
            this.mApplyHasMore = true;
        } else {
            ((BaseTalkApplyListContract.b) ZeusTransformUtils.preCheckCast(this.mView, BaseTalkApplyListContract.b.class, "com.byted.broadcast.lite")).hasSearchMore(this.mApplyHasMore);
        }
        if (!this.mApplyHasMore || (room = this.room) == null) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getPageList(room.getId(), room.getOwnerUserId(), 1, 0, count, true, "", this.mApplyPagingModifyAfter, "").as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(count, isRefersh), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(count, isRefersh), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long updateModifyAfter(com.bytedance.android.live.liveinteract.plantform.model.i iVar) {
        List list;
        int size = (iVar == null || (list = iVar.a) == null) ? 0 : list.size();
        if (size > 0) {
            return ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(iVar.a.get(size - 1), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).h;
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void fetchOnlineFriends() {
        if (this.room != null) {
            ((y) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAnchorFriends(10L).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.a
    public void showShareDialog(int type, Activity activity) {
        kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        au.a("该功能暂不支持");
    }
}
