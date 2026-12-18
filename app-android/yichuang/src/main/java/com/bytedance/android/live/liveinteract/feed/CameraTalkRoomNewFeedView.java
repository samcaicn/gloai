package com.bytedance.android.live.liveinteract.feed;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.c_.f;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.utils.MapUtils;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: CameraTalkRoomNewFeedView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\b\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0012\u0010+\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020*H\u0016J\u0012\u00101\u001a\u00020*2\b\u00102\u001a\u0004\u0018\u00010\u0017H\u0016J\u0016\u00103\u001a\u00020*2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0010\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u0019H\u0016J,\u00107\u001a\u00020*2\"\u00108\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002090\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000209`!H\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006`!X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006`!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006:"}, d2 = {"Lcom/bytedance/android/live/liveinteract/feed/CameraTalkRoomNewFeedView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/IInteractFeedView;", "context", "Landroid/content/Context;", "showFrom", "", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "(Landroid/content/Context;ILandroid/util/AttributeSet;I)V", "callback", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "getCallback", "()Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;)V", "mGuestAdapter", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2;", "mGuestList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mSeiTimestamp", "", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "mediaTypesSEI", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "positionTypeSEI", "rlv", "Landroidx/recyclerview/widget/RecyclerView;", "getShowFrom", "()I", "setShowFrom", "(I)V", "onOnlineListChanged", "", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "appData", "Lorg/json/JSONObject;", "reset", "setLivePlayerView", "renderView", "updateList", "list", "updateRoom", "room", "updateTalkState", "talkStateMap", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CameraTalkRoomNewFeedView extends FrameLayout implements IInteractFeedView {

    /* renamed from: a, reason: collision with root package name */
    private IRenderView f4403a;

    /* renamed from: b, reason: collision with root package name */
    private List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> f4404b;

    /* renamed from: c, reason: collision with root package name */
    private Room f4405c;
    private VideoCameraRoomWindowAdapterV2 d;
    private final CompositeDisposable e;
    private final HashMap<String, Integer> f;
    private final HashMap<String, Integer> g;
    private RecyclerView h;
    private long i;
    private VideoCameraRoomWindowAdapterV2.Callback j;
    private int k;
    private HashMap l;

    public CameraTalkRoomNewFeedView(Context context, int i) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, null, 0, 12, null);
    }

    public View a(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraTalkRoomNewFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "accept", "com/bytedance/android/live/liveinteract/feed/CameraTalkRoomNewFeedView$onOnlineListChanged$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<i>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<i> dVar) {
            User a2;
            l.d(dVar, "response");
            CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView = CameraTalkRoomNewFeedView.this;
            List list = ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a;
            List list2 = null;
            if (list != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t : iterable) {
                    com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                    String id = (dVar2 == null || (a2 = dVar2.a()) == null) ? null : a2.getId();
                    if (!l.a(id, CameraTalkRoomNewFeedView.this.f4405c != null ? r6.getOwnerUserId() : null)) {
                        collection.add(t);
                    }
                }
                list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            }
            CameraTalkRoomNewFeedView.a(cameraTalkRoomNewFeedView, list2);
            CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView2 = CameraTalkRoomNewFeedView.this;
            cameraTalkRoomNewFeedView2.a(cameraTalkRoomNewFeedView2.f4404b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraTalkRoomNewFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4407a = new c();

        c() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ CameraTalkRoomNewFeedView(Context context, int i, AttributeSet attributeSet, int i2, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, (i3 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 8) != 0 ? 0 : i2);
    }

    public static final /* synthetic */ void a(CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView, IRenderView iRenderView) {
        cameraTalkRoomNewFeedView.f4403a = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView, List list) {
        cameraTalkRoomNewFeedView.f4404b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public long getCurrentSingUserId() {
        return IInteractFeedView.DefaultImpls.getCurrentSingUserId(this);
    }

    public List<com.bytedance.android.live.liveinteract.plantform.model.d> getOnlineList() {
        return IInteractFeedView.DefaultImpls.getOnlineList(this);
    }

    /* renamed from: getShowFrom, reason: from getter */
    public final int getK() {
        return this.k;
    }

    public final void setShowFrom(int i) {
        this.k = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CameraTalkRoomNewFeedView(android.content.Context r3, int r4, android.util.AttributeSet r5, int r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r5, r6)
            r2.k = r4
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r2.e = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.f = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.g = r4
            com.bytedance.android.live.liveinteract.a.a$a r4 = new com.bytedance.android.live.liveinteract.a.a$a
            r4.<init>()
            java.lang.Class<com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$Callback> r5 = com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$Callback r4 = (com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback) r4
            r2.j = r4
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_video_talkroom
            java.lang.String r5 = "layout"
            java.lang.String r6 = "ttlive_video_talkroom"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r6)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            int r4 = com.byted.broadcast.lite.R.id.rv_video_talkroom_guest_window
            java.lang.String r5 = "id"
            java.lang.String r6 = "rv_video_talkroom_guest_window"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r6)
            android.view.View r4 = r2.a(r4)
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r5 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            kotlin.jvm.internal.l.b(r4, r6)
            r2.h = r4
            if (r4 == 0) goto L7f
            r5 = 0
            java.lang.Class<androidx.recyclerview.widget.RecyclerView$ItemAnimator> r6 = androidx.recyclerview.widget.RecyclerView.ItemAnimator.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r5 = (androidx.recyclerview.widget.RecyclerView.ItemAnimator) r5
            r4.setItemAnimator(r5)
        L7f:
            androidx.recyclerview.widget.RecyclerView r4 = r2.h
            if (r4 == 0) goto L93
            androidx.recyclerview.widget.LinearLayoutManager r5 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.<init>(r3)
            java.lang.Class<androidx.recyclerview.widget.RecyclerView$LayoutManager> r3 = androidx.recyclerview.widget.RecyclerView.LayoutManager.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r3
            r4.setLayoutManager(r3)
        L93:
            r3 = 0
            r2.setClickable(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.CameraTalkRoomNewFeedView.<init>(android.content.Context, int, android.util.AttributeSet, int):void");
    }

    /* compiled from: CameraTalkRoomNewFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¨\u0006\u0015"}, d2 = {"com/bytedance/android/live/liveinteract/feed/CameraTalkRoomNewFeedView$callback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "cityAnimationFinished", "", "onDynamicEmojiPlayEnd", "emojiMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "onEmptyStubClick", "position", "", "isGuideAnimating", "", "onGuestRankClick", "userInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onGuestStubClick", "onGuestTalkStateChanged", "isTalking", "startOrEnqueueCityAnimation", "cityEffect", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements VideoCameraRoomWindowAdapterV2.Callback {
        public void cityAnimationFinished() {
        }

        public void onDynamicEmojiPlayEnd(by byVar) {
            l.d(byVar, "emojiMessage");
        }

        public void onEmptyStubClick(int position, boolean isGuideAnimating) {
        }

        public void onGuestRankClick(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        }

        public void onGuestStubClick(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        }

        public void onGuestTalkStateChanged(int position, boolean isTalking) {
        }

        public void startOrEnqueueCityAnimation(CityEffect cityEffect) {
        }

        a() {
        }
    }

    /* renamed from: getCallback, reason: from getter */
    public final VideoCameraRoomWindowAdapterV2.Callback getJ() {
        return this.j;
    }

    public final void setCallback(VideoCameraRoomWindowAdapterV2.Callback callback) {
        VideoCameraRoomWindowAdapterV2.Callback callback2 = (VideoCameraRoomWindowAdapterV2.Callback) ZeusTransformUtils.wrapperContextForParams(callback, VideoCameraRoomWindowAdapterV2.Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "<set-?>");
        this.j = callback2;
    }

    public void updateRoom(Room room) {
        l.d(room, "room");
        this.f4405c = room;
        setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        onOnlineListChanged();
    }

    private final void a(SeiAppData seiAppData) {
        if (seiAppData == null || seiAppData.getGrids() == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int size = seiAppData.getGrids().size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            SeiRegion seiRegion = (SeiRegion) ZeusTransformUtils.preCheckCast(seiAppData.getGrids().get(i), SeiRegion.class, "com.byted.broadcast.lite");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            l.b(seiRegion, "region");
            String interactId = seiRegion.getInteractId();
            l.b(interactId, "region.interactId");
            map.put(interactId, Integer.valueOf(seiRegion.getType()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            String interactId2 = seiRegion.getInteractId();
            l.b(interactId2, "region.interactId");
            map2.put(interactId2, Integer.valueOf(seiRegion.position));
        }
        boolean z2 = true;
        if (!MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite"))) {
            this.f.clear();
            this.f.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            z = true;
        }
        if (MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, "com.byted.broadcast.lite"))) {
            z2 = z;
        } else {
            this.g.clear();
            this.g.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
        }
        if (z2) {
            onOnlineListChanged();
        }
    }

    public void onSeiUpdated(JSONObject appData) {
        if (appData != null) {
            long optLong = appData.optLong("timestamp");
            if (optLong != this.i && appData.has("ver")) {
                this.i = optLong;
                SeiAppData b2 = glide.b(appData);
                l.b(b2, "createSei(appData)");
                a(b2);
            }
        }
    }

    public void onOnlineListChanged() {
        Room room = this.f4405c;
        if (room != null) {
            Disposable subscribe = ((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 2, 0, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.f4407a, Consumer.class, "com.byted.broadcast.lite"));
            (subscribe != null ? Boolean.valueOf(this.e.add(subscribe)) : null).booleanValue();
        }
    }

    public final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(6), List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        for (int i = 0; i <= 5; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
            dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            list3.add(dVar);
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bytedance.android.live.liveinteract.plantform.model.d j = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(list2.get(i2), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).j();
            int i3 = j.c;
            if (1 <= i3 && 6 >= i3) {
                HashMap<String, Integer> hashMap = this.g;
                l.b(j, "info");
                if (hashMap.containsKey(j.d())) {
                    int i4 = j.c;
                    Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.g.get(j.d()), Integer.class, "com.byted.broadcast.lite");
                    if (num == null) {
                        num = -1;
                    }
                    j.c = num.intValue() + 1;
                    list3.set(i4 - 1, new com.bytedance.android.live.liveinteract.plantform.model.d());
                }
                if (this.f.containsKey(j.d()) && j.c > 0) {
                    Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(this.f.get(j.d()), Integer.class, "com.byted.broadcast.lite");
                    j.y = num2 != null ? num2.intValue() : 0;
                    int i5 = j.c - 1;
                    com.bytedance.android.live.liveinteract.plantform.model.d j2 = j.j();
                    l.b(j2, "info.copy()");
                    list3.set(i5, j2);
                }
            }
        }
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.d;
        if (videoCameraRoomWindowAdapterV2 != null) {
            videoCameraRoomWindowAdapterV2.setGuestListWithDiffUpdate(list3);
        }
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV22 = this.d;
        if (videoCameraRoomWindowAdapterV22 != null) {
            videoCameraRoomWindowAdapterV22.notifyDataSetChanged();
        }
    }

    public void updateTalkState(HashMap<String, Boolean> talkStateMap) {
        l.d(talkStateMap, "talkStateMap");
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = this.f4404b;
        if (list != null) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(list.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                boolean a2 = l.a((Boolean) ZeusTransformUtils.preCheckCast(talkStateMap.get(dVar.d().toString()), Boolean.class, "com.byted.broadcast.lite"), true);
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("0", CharSequence.class, "com.byted.broadcast.lite")) && a2 != dVar.x) {
                    dVar.x = a2 ? 1 : 0;
                    RecyclerView recyclerView = this.h;
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
                    if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
                        ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onTalkStateChanged(l.a((Boolean) ZeusTransformUtils.preCheckCast(talkStateMap.get(dVar.d().toString()), Boolean.class, "com.byted.broadcast.lite"), true));
                    }
                }
            }
        }
    }

    public void setLivePlayerView(IRenderView renderView) {
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(renderView, IRenderView.class, "com.byted.broadcast.lite");
        ViewParent parent = getParent();
        if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
            parent = null;
        }
        View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
        if (view != null) {
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new d(this, view, iRenderView), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CameraTalkRoomNewFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraTalkRoomNewFeedView f4408a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4409b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IRenderView f4410c;

        d(CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView, View view, IRenderView iRenderView) {
            IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
            this.f4408a = cameraTalkRoomNewFeedView;
            this.f4409b = view;
            this.f4410c = iRenderView2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent;
            StreamUrlExtra streamUrlExtraSafely;
            StreamUrlExtra streamUrlExtraSafely2;
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(6), List.class, "com.byted.broadcast.lite");
            int i = 0;
            while (true) {
                if (i > 5) {
                    break;
                }
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
                dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
                list.add(dVar);
                i++;
            }
            int a2 = an.a();
            Room room = this.f4408a.f4405c;
            int width = (room == null || (streamUrlExtraSafely2 = room.getStreamUrlExtraSafely()) == null) ? 360 : streamUrlExtraSafely2.getWidth();
            Room room2 = this.f4408a.f4405c;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.b.b bVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.b.b(a2, width, (room2 == null || (streamUrlExtraSafely = room2.getStreamUrlExtraSafely()) == null) ? 640 : streamUrlExtraSafely.getHeight(), false);
            RecyclerView recyclerView = this.f4408a.h;
            ViewGroup.LayoutParams layoutParams = recyclerView != null ? recyclerView.getLayoutParams() : null;
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.height = bVar.c();
            layoutParams2.width = bVar.a();
            layoutParams2.rightMargin = bVar.f();
            layoutParams2.bottomMargin = 0;
            this.f4408a.h.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            View a3 = this.f4408a.a(ZeusTransformUtils.mapRes(R.id.talk_room_top_bg, "id", "talk_room_top_bg"));
            l.b(a3, "talk_room_top_bg");
            a3.setVisibility(0);
            UIUtils.updateLayout(this.f4408a.a(ZeusTransformUtils.mapRes(R.id.talk_room_top_bg, "id", "talk_room_top_bg")), -3, this.f4409b.getHeight() - bVar.c());
            if (this.f4408a.d == null) {
                CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView = this.f4408a;
                cameraTalkRoomNewFeedView.d = new VideoCameraRoomWindowAdapterV2(list, cameraTalkRoomNewFeedView.getJ(), (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), false, bVar);
            }
            RecyclerView recyclerView2 = this.f4408a.h;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.f4408a.d, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
            }
            try {
                if (this.f4408a.f4404b != null) {
                    CameraTalkRoomNewFeedView cameraTalkRoomNewFeedView2 = this.f4408a;
                    cameraTalkRoomNewFeedView2.a(cameraTalkRoomNewFeedView2.f4404b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            CameraTalkRoomNewFeedView.a(this.f4408a, this.f4410c);
            IRenderView iRenderView = this.f4408a.f4403a;
            ViewGroup.LayoutParams layoutParams3 = iRenderView != null ? iRenderView.getLayoutParams() : null;
            if (!ZeusTransformUtils.instanceOf(layoutParams3, FrameLayout.LayoutParams.class)) {
                layoutParams3 = null;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams4 != null) {
                layoutParams4.width = bVar.e();
                layoutParams4.height = bVar.d();
                layoutParams4.gravity = 8388693;
                layoutParams4.bottomMargin = 0;
                IRenderView iRenderView2 = this.f4408a.f4403a;
                if (iRenderView2 != null) {
                    iRenderView2.setScaleType(2);
                }
                IRenderView iRenderView3 = this.f4408a.f4403a;
                if (iRenderView3 != null) {
                    iRenderView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            }
            IRenderView iRenderView4 = this.f4408a.f4403a;
            ViewParent parent2 = (iRenderView4 == null || (parent = iRenderView4.getParent()) == null) ? null : parent.getParent();
            if (!ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
                parent2 = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams5, FrameLayout.LayoutParams.class) ? layoutParams5 : null, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams6 != null) {
                    layoutParams6.gravity = 8388693;
                    layoutParams6.rightMargin = bVar.f();
                    layoutParams6.bottomMargin = 0;
                    viewGroup.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams6, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public void reset() {
        ViewParent parent;
        IRenderView iRenderView = this.f4403a;
        if (iRenderView != null) {
            iRenderView.setScaleType(2);
        }
        IRenderView iRenderView2 = this.f4403a;
        ViewGroup.LayoutParams layoutParams = iRenderView2 != null ? iRenderView2.getLayoutParams() : null;
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            IRenderView iRenderView3 = this.f4403a;
            if (iRenderView3 != null) {
                iRenderView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        }
        IRenderView iRenderView4 = this.f4403a;
        ViewParent parent2 = (iRenderView4 == null || (parent = iRenderView4.getParent()) == null) ? null : parent.getParent();
        if (!ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
            parent2 = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams3, FrameLayout.LayoutParams.class) ? layoutParams3 : null, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams4 != null) {
                layoutParams4.gravity = 17;
                layoutParams4.rightMargin = 0;
                layoutParams4.bottomMargin = 0;
                viewGroup.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        }
        this.e.clear();
    }
}
