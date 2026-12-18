package com.bytedance.android.live.liveinteract;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.c_.f;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter;
import com.bytedance.android.live.liveinteract.videotalk.utils.MapUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.Lists;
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
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: EqualTalkRoomFeedView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\u0012\u0010)\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J\u0012\u0010.\u001a\u00020-2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020-H\u0016J\u0012\u00104\u001a\u00020-2\b\u00105\u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u00106\u001a\u00020-2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0010\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020\u0018H\u0016J\u001c\u0010:\u001a\u00020-2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00110\"H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00060\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00060\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lcom/bytedance/android/live/liveinteract/EqualTalkRoomFeedView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/IInteractFeedView;", "context", "Landroid/content/Context;", "showFrom", "", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "(Landroid/content/Context;ILandroid/util/AttributeSet;I)V", "mGuestAdapter", "Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter;", "mGuestList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mIsInitTopMargin", "", "mLockList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/LinkmicPositionItem;", "mRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mSeiTimestamp", "", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "mTopMarginRatio", "", "kotlin.jvm.PlatformType", "Ljava/lang/Float;", "mediaTypesSEI", "Ljava/util/HashMap;", "", "positionTypeSEI", "getShowFrom", "()I", "setShowFrom", "(I)V", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onOnlineListChanged", "", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "appData", "Lorg/json/JSONObject;", "reset", "setLivePlayerView", "renderView", "updateList", "list", "updateRoom", "room", "updateTalkState", "talkStateMap", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EqualTalkRoomFeedView extends FrameLayout implements IInteractFeedView {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4449a;

    /* renamed from: b, reason: collision with root package name */
    private long f4450b;

    /* renamed from: c, reason: collision with root package name */
    private IRenderView f4451c;
    private List<com.bytedance.android.live.liveinteract.plantform.model.d> d;
    private final ArrayList<g> e;
    private Room f;
    private EqualTalkRoomAdapter g;
    private final CompositeDisposable h;
    private final HashMap<String, Integer> i;
    private final HashMap<String, Integer> j;
    private final Float k;
    private int l;
    private HashMap m;

    public EqualTalkRoomFeedView(Context context, int i) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, null, 0, 12, null);
    }

    public View a(int i) {
        if (this.m == null) {
            this.m = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.m.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualTalkRoomFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "accept", "com/bytedance/android/live/liveinteract/EqualTalkRoomFeedView$onOnlineListChanged$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<i>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<i> dVar) {
            l.d(dVar, "response");
            EqualTalkRoomFeedView.a(EqualTalkRoomFeedView.this, ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a);
            EqualTalkRoomFeedView.this.e.clear();
            if (((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).b != null) {
                EqualTalkRoomFeedView.this.e.addAll((Collection) ZeusTransformUtils.preCheckCast(((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).b, Collection.class, "com.byted.broadcast.lite"));
            }
            EqualTalkRoomFeedView equalTalkRoomFeedView = EqualTalkRoomFeedView.this;
            equalTalkRoomFeedView.a(equalTalkRoomFeedView.d);
        }
    }

    public /* synthetic */ EqualTalkRoomFeedView(Context context, int i, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, (i3 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 8) != 0 ? 0 : i2);
    }

    public static final /* synthetic */ void a(EqualTalkRoomFeedView equalTalkRoomFeedView, List list) {
        equalTalkRoomFeedView.d = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public long getCurrentSingUserId() {
        return IInteractFeedView.DefaultImpls.getCurrentSingUserId(this);
    }

    public List<com.bytedance.android.live.liveinteract.plantform.model.d> getOnlineList() {
        return IInteractFeedView.DefaultImpls.getOnlineList(this);
    }

    /* renamed from: getShowFrom, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final void setShowFrom(int i) {
        this.l = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EqualTalkRoomFeedView(android.content.Context r20, int r21, android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.EqualTalkRoomFeedView.<init>(android.content.Context, int, android.util.AttributeSet, int):void");
    }

    public void updateRoom(Room room) {
        l.d(room, "room");
        this.f = room;
        onOnlineListChanged();
    }

    private final void a(SeiAppData seiAppData) {
        if (seiAppData == null || Lists.isEmpty(seiAppData.getGrids())) {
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
        if (!MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite"))) {
            this.i.clear();
            this.i.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            z = true;
        }
        if (MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.j, Map.class, "com.byted.broadcast.lite"))) {
            z2 = z;
        } else {
            this.j.clear();
            this.j.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
        }
        if (z2) {
            onOnlineListChanged();
        }
        IRenderView iRenderView = this.f4451c;
        if (iRenderView == null || iRenderView.getScaleType() != 3) {
            IRenderView iRenderView2 = this.f4451c;
            if (iRenderView2 != null) {
                iRenderView2.setScaleType(3);
            }
            IRenderView iRenderView3 = this.f4451c;
            ViewGroup.LayoutParams layoutParams = iRenderView3 != null ? iRenderView3.getLayoutParams() : null;
            if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                layoutParams2.gravity = 48;
                IRenderView iRenderView4 = this.f4451c;
                if (iRenderView4 != null) {
                    iRenderView4.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                IRenderView iRenderView5 = this.f4451c;
                if (!ZeusTransformUtils.instanceOf(iRenderView5, View.class)) {
                    iRenderView5 = null;
                }
                View view = (View) ZeusTransformUtils.preCheckCast(iRenderView5, View.class, "com.byted.broadcast.lite");
                if (view != null) {
                    view.requestLayout();
                }
            }
        }
        if (this.f4449a) {
            return;
        }
        ViewParent parent = getParent();
        View view2 = (View) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, View.class) ? parent : null, View.class, "com.byted.broadcast.lite");
        if (view2 != null) {
            view2.post((Runnable) ZeusTransformUtils.preCheckCast(new b(seiAppData, view2), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualTalkRoomFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ SeiAppData f4459b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4460c;

        b(SeiAppData seiAppData, View view) {
            this.f4459b = seiAppData;
            this.f4460c = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.b(this.f4459b.getCanvas(), "canvas");
            float width = (this.f4460c.getWidth() * 1.0f) / r0.getWidth();
            if (r0.getHeight() * width > this.f4460c.getHeight()) {
                float height = ((r0.getHeight() * width) - this.f4460c.getHeight()) / 2.0f;
                HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(EqualTalkRoomFeedView.this.a(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView, "iv_top_bg");
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                float height2 = r0.getHeight() * width;
                Float f = EqualTalkRoomFeedView.this.k;
                l.b(f, "mTopMarginRatio");
                layoutParams.height = (int) ((height2 * glide.floatValue()) - height);
            } else {
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(EqualTalkRoomFeedView.this.a(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView2, "iv_top_bg");
                ViewGroup.LayoutParams layoutParams2 = hSImageView2.getLayoutParams();
                float height3 = r0.getHeight() * width;
                Float f2 = EqualTalkRoomFeedView.this.k;
                l.b(f2, "mTopMarginRatio");
                layoutParams2.height = (int) (height3 * f2.floatValue());
            }
            EqualTalkRoomFeedView.this.f4449a = true;
        }
    }

    public void onSeiUpdated(JSONObject appData) {
        if (appData != null) {
            long optLong = appData.optLong("timestamp");
            if (optLong != this.f4450b && appData.has("ver")) {
                this.f4450b = optLong;
                SeiAppData b2 = glide.b(appData);
                l.b(b2, "createSei(appData)");
                a(b2);
            }
        }
    }

    public void onOnlineListChanged() {
        Disposable subscribe;
        Room room = this.f;
        if (room == null || (subscribe = ((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 2, 0, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"))) == null) {
            return;
        }
        this.h.add(subscribe);
    }

    public final void a(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(9), List.class, "com.byted.broadcast.lite");
        if (af.a(list2) || list2 == null) {
            return;
        }
        for (int i = 0; i <= 8; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
            dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            list3.add(dVar);
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(list2.get(i2), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            int i3 = dVar2.c;
            if (i3 >= 0 && 8 >= i3) {
                if (this.j.containsKey(dVar2.d())) {
                    int i4 = dVar2.c;
                    Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.j.get(dVar2.d()), Integer.class, "com.byted.broadcast.lite");
                    dVar2.c = num != null ? num.intValue() : -1;
                    list3.set(i4, new com.bytedance.android.live.liveinteract.plantform.model.d());
                }
                if (this.i.containsKey(dVar2.d())) {
                    Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(this.i.get(dVar2.d()), Integer.class, "com.byted.broadcast.lite");
                    dVar2.y = num2 != null ? num2.intValue() : 0;
                    int i5 = dVar2.c;
                    com.bytedance.android.live.liveinteract.plantform.model.d j = dVar2.j();
                    l.b(j, "info.copy()");
                    list3.set(i5, j);
                }
            }
        }
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.g;
        if (equalTalkRoomAdapter != null) {
            equalTalkRoomAdapter.setLockList((List) ZeusTransformUtils.preCheckCast(this.e, List.class, "com.byted.broadcast.lite"));
        }
        EqualTalkRoomAdapter equalTalkRoomAdapter2 = this.g;
        if (equalTalkRoomAdapter2 != null) {
            equalTalkRoomAdapter2.setGuestListWithDiffUpdate(list3);
        }
        EqualTalkRoomAdapter equalTalkRoomAdapter3 = this.g;
        if (equalTalkRoomAdapter3 != null) {
            equalTalkRoomAdapter3.notifyDataSetChanged();
        }
    }

    public void updateTalkState(HashMap<String, Boolean> talkStateMap) {
        l.d(talkStateMap, "talkStateMap");
        List<com.bytedance.android.live.liveinteract.plantform.model.d> list = this.d;
        if (list != null) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(list.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                boolean a2 = l.a((Boolean) ZeusTransformUtils.preCheckCast(talkStateMap.get(dVar.d().toString()), Boolean.class, "com.byted.broadcast.lite"), true);
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("0", CharSequence.class, "com.byted.broadcast.lite")) && a2 != dVar.x) {
                    dVar.x = a2 ? 1 : 0;
                    RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rv_blinddate_window, "id", "rv_blinddate_window")), RecyclerView.class, "com.byted.broadcast.lite");
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
                    if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
                        ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onTalkStateChanged(l.a((Boolean) ZeusTransformUtils.preCheckCast(talkStateMap.get(dVar.d().toString()), Boolean.class, "com.byted.broadcast.lite"), true));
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
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new c(view), Runnable.class, "com.byted.broadcast.lite"));
        }
        this.f4451c = iRenderView;
        if (iRenderView != null) {
            iRenderView.setScaleType(3);
        }
        IRenderView iRenderView2 = this.f4451c;
        ViewGroup.LayoutParams layoutParams = iRenderView2 != null ? iRenderView2.getLayoutParams() : null;
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            IRenderView iRenderView3 = this.f4451c;
            if (iRenderView3 != null) {
                iRenderView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            IRenderView iRenderView4 = this.f4451c;
            View view2 = (View) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(iRenderView4, View.class) ? iRenderView4 : null, View.class, "com.byted.broadcast.lite");
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    /* compiled from: EqualTalkRoomFeedView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4462b;

        c(View view) {
            this.f4462b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(9), List.class, "com.byted.broadcast.lite");
            int i = 0;
            while (true) {
                if (i > 8) {
                    break;
                }
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
                dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
                list.add(dVar);
                i++;
            }
            Integer valueOf = Integer.valueOf(this.f4462b.getWidth());
            if ((((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() > 0 ? valueOf : null) != null) {
                float intValue = (((Number) ZeusTransformUtils.preCheckCast(r3, Number.class, "com.byted.broadcast.lite")).intValue() - (an.a(2.0f) * 2)) / 3.0f;
                EqualTalkRoomFeedView equalTalkRoomFeedView = EqualTalkRoomFeedView.this;
                equalTalkRoomFeedView.g = new EqualTalkRoomAdapter(list, (EqualTalkRoomAdapter.Callback) null, (Map) null, false, (int) intValue, (int) (intValue * 0.8833333333333333d), equalTalkRoomFeedView.getL(), 14, (kotlin.jvm.internal.g) null);
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(EqualTalkRoomFeedView.this.a(ZeusTransformUtils.mapRes(R.id.rv_blinddate_window, "id", "rv_blinddate_window")), RecyclerView.class, "com.byted.broadcast.lite");
                if (recyclerView != null) {
                    recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(EqualTalkRoomFeedView.this.g, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
                }
                if (EqualTalkRoomFeedView.this.d != null) {
                    EqualTalkRoomFeedView equalTalkRoomFeedView2 = EqualTalkRoomFeedView.this;
                    equalTalkRoomFeedView2.a(equalTalkRoomFeedView2.d);
                }
                EqualTalkRoomAdapter equalTalkRoomAdapter = EqualTalkRoomFeedView.this.g;
                if (equalTalkRoomAdapter != null) {
                    equalTalkRoomAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    public void reset() {
        IRenderView iRenderView = this.f4451c;
        if (iRenderView != null) {
            iRenderView.setScaleType(2);
        }
        IRenderView iRenderView2 = this.f4451c;
        ViewGroup.LayoutParams layoutParams = iRenderView2 != null ? iRenderView2.getLayoutParams() : null;
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            IRenderView iRenderView3 = this.f4451c;
            if (iRenderView3 != null) {
                iRenderView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            IRenderView iRenderView4 = this.f4451c;
            View view = (View) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(iRenderView4, View.class) ? iRenderView4 : null, View.class, "com.byted.broadcast.lite");
            if (view != null) {
                view.requestLayout();
            }
        }
        this.h.clear();
    }
}
