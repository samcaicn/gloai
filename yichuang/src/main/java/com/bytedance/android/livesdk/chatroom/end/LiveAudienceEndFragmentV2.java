package com.bytedance.android.livesdk.chatroom.end;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.end.api.LiveEndApi;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveAudienceEndFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0000\u0010\u0018J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\tH\u0016J\u0018\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010(\u001a\u0004\u0018\u00010\u001a2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0016J0\u0010/\u001a\u00020\u001f2\b\u00100\u001a\u0004\u0018\u00010\u001d2\b\u00101\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u00105\u001a\u00020\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\tH\u0016J\u0010\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveAudienceEndFragmentV2;", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndFragment;", "Lcom/bytedance/android/livesdkapi/depend/chat/OnBackPressedListener;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatusListener;", "Lcom/bytedance/android/live/room/ILiveAudienceEndFragment;", "()V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "enableBackToPreRoom", "", "isMicRoomNotLoyalUser", "liveEndRecommendWidget", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndRecommendWidget;", "liveEndTitleWidget", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndTitleWidget;", "mBackPressedListener", "mLiveEndFollowHelper", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndFollowHelper;", "roomArgs", "Landroid/os/Bundle;", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "autoDispose", "Lcom/bytedance/android/live/core/rxutils/autodispose/AutoDisposeConverter;", "T", "backToMainView", "Landroid/view/View;", "fragmentIsVisible", "getCurRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoomInfo", "", "onBackPressed", "onChange", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "progress", "", "onCreate", "savedInstanceState", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setData", "room", "listener", "enterFrom", "", "args", "setDataCenter", "setMicRoomNotLoyalUser", "notLoyalUser", "setUserVisibleHint", "isVisibleToUser", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.end.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAudienceEndFragmentV2 extends d implements com.bytedance.android.live.room.f, OnBackPressedListener, ILiveRecordService.PublishStatusListener {
    private com.bytedance.ies.sdk.widgets.a e;
    private OnBackPressedListener f;
    private Bundle g;
    private com.bytedance.android.livesdk.chatroom.end.c h;
    private com.bytedance.ies.sdk.widgets.g i;
    private LiveEndTitleWidget j;
    private LiveEndRecommendWidget k;
    private boolean l;
    private HashMap m;

    public View a(int i) {
        if (this.m == null) {
            this.m = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.m.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void e() {
        HashMap hashMap = this.m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAudienceEndFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LiveEndInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.end.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<LiveEndInfo>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LiveEndInfo> dVar) {
            LiveEndInfo liveEndInfo;
            EndingPageAnchorInfo anchorInfo;
            Room room;
            LiveEndInfo liveEndInfo2;
            if (LiveAudienceEndFragmentV2.this.isViewValid()) {
                if ((dVar != null ? (LiveEndInfo) ZeusTransformUtils.preCheckCast(dVar.data, LiveEndInfo.class, "com.byted.broadcast.lite") : null) != null) {
                    if (!LiveAudienceEndFragmentV2.this.l) {
                        com.bytedance.ies.sdk.widgets.a aVar = LiveAudienceEndFragmentV2.this.e;
                        if (aVar != null) {
                            aVar.a("data_live_end_info", dVar.data);
                        }
                    } else {
                        LiveEndInfo liveEndInfo3 = new LiveEndInfo(new EndingPageAnchorInfo(LiveAudienceEndFragmentV2.this.a, null, null, null, 14, null), (dVar == null || (liveEndInfo2 = (LiveEndInfo) ZeusTransformUtils.preCheckCast(dVar.data, LiveEndInfo.class, "com.byted.broadcast.lite")) == null) ? null : liveEndInfo2.getRecommendedRooms(), null, 4, null);
                        com.bytedance.ies.sdk.widgets.a aVar2 = LiveAudienceEndFragmentV2.this.e;
                        if (aVar2 != null) {
                            aVar2.a("data_live_end_info", liveEndInfo3);
                        }
                    }
                    if (dVar == null || (liveEndInfo = (LiveEndInfo) ZeusTransformUtils.preCheckCast(dVar.data, LiveEndInfo.class, "com.byted.broadcast.lite")) == null || (anchorInfo = liveEndInfo.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || room.getOwner() == null) {
                        return;
                    }
                    HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(LiveAudienceEndFragmentV2.this.a(ZeusTransformUtils.mapRes(R.id.live_end_play_background, "id", "live_end_play_background")), HSImageView.class, "com.byted.broadcast.lite");
                    User owner = room.getOwner();
                    l.b(owner, "owner");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, owner.getAvatarLarge(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, 1.0f, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAudienceEndFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "error", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.end.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveAudienceEndFragmentV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* compiled from: LiveAudienceEndFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.end.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<y> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            FragmentActivity fragmentActivity;
            l.b(yVar, "it");
            if (yVar.b() != 40 || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveAudienceEndFragmentV2.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            fragmentActivity.finish();
        }
    }

    @Override // com.bytedance.android.live.room.f
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.e = aVar;
    }

    @Override // com.bytedance.android.live.room.f
    public void a(Room room, OnBackPressedListener onBackPressedListener, String str, Bundle bundle) {
        OnBackPressedListener onBackPressedListener2 = (OnBackPressedListener) ZeusTransformUtils.wrapperContextForParams(onBackPressedListener, OnBackPressedListener.class, "com.byted.broadcast.lite");
        this.a = room;
        this.f = onBackPressedListener2;
        this.d = str;
        this.g = bundle;
    }

    @Override // com.bytedance.android.live.room.f
    public View a() {
        LiveEndTitleWidget liveEndTitleWidget = this.j;
        if (liveEndTitleWidget != null) {
            return liveEndTitleWidget.getH();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.f
    public boolean b() {
        return isVisible();
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.a == null) {
            return;
        }
        this.h = new com.bytedance.android.livesdk.chatroom.end.c();
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(y.class).as((ObservableConverter) ZeusTransformUtils.preCheckCast(d(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        h();
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> d() {
        com.bytedance.android.live.core.rxutils.autodispose.f<T> a2 = com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"));
        l.b(a2, "AutoDispose.bind(this)");
        return a2;
    }

    private final void h() {
        LiveEndApi liveEndApi;
        Observable compose;
        com.bytedance.android.live.core.rxutils.autodispose.y yVar;
        if (this.a != null) {
            Room room = this.a;
            l.b(room, "mRoom");
            if (room.getOwner() == null || (liveEndApi = (LiveEndApi) ZeusTransformUtils.preCheckCast(h.k().b().a(LiveEndApi.class), LiveEndApi.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            Room room2 = this.a;
            l.b(room2, "mRoom");
            Long valueOf = Long.valueOf(room2.getId());
            Room room3 = this.a;
            l.b(room3, "mRoom");
            User owner = room3.getOwner();
            l.b(owner, "mRoom.owner");
            String id = owner.getId();
            Room room4 = this.a;
            l.b(room4, "mRoom");
            User owner2 = room4.getOwner();
            l.b(owner2, "mRoom.owner");
            Observable<com.bytedance.android.live.network.response.d<LiveEndInfo>> liveEndInfo = liveEndApi.getLiveEndInfo(valueOf, id, owner2.getUnionId());
            if (liveEndInfo == null || (compose = liveEndInfo.compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"))) == null || (yVar = (com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(compose.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_client_live_end_v2, "layout", "ttlive_fragment_client_live_end_v2"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.bytedance.ies.sdk.widgets.g a2 = com.bytedance.ies.sdk.widgets.g.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), getView());
        this.i = a2;
        if (a2 != null) {
            a2.a(this.e);
        }
        com.bytedance.ies.sdk.widgets.g gVar = this.i;
        LiveEndTitleWidget liveEndTitleWidget = gVar != null ? (LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(gVar.a(ZeusTransformUtils.mapRes(R.id.live_end_title_container, "id", "live_end_title_container"), LiveEndTitleWidget.class), LiveEndTitleWidget.class, "com.byted.broadcast.lite") : null;
        this.j = liveEndTitleWidget;
        if (liveEndTitleWidget != null) {
            liveEndTitleWidget.a(this.l);
        }
        LiveEndTitleWidget liveEndTitleWidget2 = this.j;
        if (liveEndTitleWidget2 != null) {
            liveEndTitleWidget2.a(this.d);
        }
        com.bytedance.ies.sdk.widgets.g gVar2 = this.i;
        LiveEndRecommendWidget liveEndRecommendWidget = gVar2 != null ? (LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(gVar2.a(ZeusTransformUtils.mapRes(R.id.live_end_recommend_container, "id", "live_end_recommend_container"), LiveEndRecommendWidget.class), LiveEndRecommendWidget.class, "com.byted.broadcast.lite") : null;
        this.k = liveEndRecommendWidget;
        if (liveEndRecommendWidget != null) {
            liveEndRecommendWidget.a(this.g);
        }
        int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_end_play_background, "id", "live_end_play_background")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "live_end_play_background");
        if (ZeusTransformUtils.instanceOf(hSImageView.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_end_play_background, "id", "live_end_play_background")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "live_end_play_background");
            ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = screenWidth;
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_end_play_background, "id", "live_end_play_background")), HSImageView.class, "com.byted.broadcast.lite")).requestLayout();
        }
        View a3 = a(ZeusTransformUtils.mapRes(R.id.user_avatar_bg, "id", "user_avatar_bg"));
        l.b(a3, "user_avatar_bg");
        if (ZeusTransformUtils.instanceOf(a3.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
            View a4 = a(ZeusTransformUtils.mapRes(R.id.user_avatar_bg, "id", "user_avatar_bg"));
            l.b(a4, "user_avatar_bg");
            a4.getLayoutParams().height = screenWidth;
            a(ZeusTransformUtils.mapRes(R.id.user_avatar_bg, "id", "user_avatar_bg")).requestLayout();
        }
        ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).onLiveEnd();
    }

    public boolean onBackPressed() {
        OnBackPressedListener onBackPressedListener = this.f;
        return onBackPressedListener != null && onBackPressedListener.onBackPressed();
    }

    @Override // com.bytedance.android.live.room.f
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("cmd_live_end_fragment_visible", Boolean.valueOf(isVisibleToUser));
        }
    }

    public void onChange(ILiveRecordService.PublishStatus status, int progress) {
        l.d(status, "status");
        if (status != ILiveRecordService.PublishStatus.PUBLISH_FINISH || this.b) {
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_publish_success, "string", "ttlive_live_record_publish_success"));
    }

    @Override // com.bytedance.android.live.room.f
    public void a(boolean z) {
        this.l = z;
    }

    @Override // com.bytedance.android.live.room.f
    public Room c() {
        return this.a;
    }
}
