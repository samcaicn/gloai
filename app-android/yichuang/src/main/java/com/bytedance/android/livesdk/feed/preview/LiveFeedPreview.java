package com.bytedance.android.livesdk.feed.preview;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.feed.openui.IPreview;
import com.bytedance.android.livesdk.feed.openui.PreviewStatusListener;
import com.bytedance.android.livesdk.feed.preview.roomdetector.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;

/* compiled from: LivePreviewView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016J\u0019\u0010\u001f\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001dH\u0014J\b\u0010'\u001a\u00020\u001dH\u0014J\u0012\u0010(\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u0017H\u0002J\b\u00101\u001a\u00020\u001dH\u0016J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020\u001dH\u0002R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/feed/preview/LiveFeedPreview;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "isActive", "", "isVideoTalk", "isViewValid", "liveRoomDetector", "Lcom/bytedance/android/livesdk/feed/preview/roomdetector/ILiveRoomDetector;", "previewListener", "Lcom/bytedance/android/livesdk/feed/openui/PreviewStatusListener;", "roomData", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "roomId", "", "userId", "", "bindData", "", "listener", "handleRoomClosed", "mosaicStatus", "(Ljava/lang/Integer;)V", "handleVideoTalkState", "message", "", "initView", "onAttachedToWindow", "onDetachedFromWindow", "onSei", "registerPlayerEvent", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "resizePreview", "videoWidth", "videoHeight", "sendPing", "room", "startPreview", "stopPreview", "destroyPlayer", "stopRoomStatusDetect", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.preview.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveFeedPreview extends FrameLayout implements IPreview {
    private long a;
    private String b;
    private Room c;
    private boolean d;
    private boolean e;
    private PreviewStatusListener f;
    private com.bytedance.android.livesdk.feed.preview.roomdetector.a g;
    private boolean h;
    private final ILivePlayerClient i;
    private HashMap j;

    public View a(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "size", "Lkotlin/Pair;", "", "onChanged", "com/bytedance/android/livesdk/feed/preview/LiveFeedPreview$registerPlayerEvent$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Observer<n<? extends Integer, ? extends Integer>> {
        final /* synthetic */ LiveFeedPreview a;
        final /* synthetic */ LifecycleOwner b;

        a(LiveFeedPreview liveFeedPreview, LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.a = liveFeedPreview;
            this.b = lifecycleOwner2;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
        }

        public final void a(n<Integer, Integer> nVar) {
            if (nVar == null || nVar.a() == null || nVar.b() == null) {
                return;
            }
            LiveFeedPreview liveFeedPreview = this.a;
            Object a = nVar.a();
            if (a == null) {
                l.a();
            }
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(a, Number.class, "com.byted.broadcast.lite")).intValue();
            Object b = nVar.b();
            if (b == null) {
                l.a();
            }
            liveFeedPreview.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(b, Number.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "aBoolean", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/feed/preview/LiveFeedPreview$registerPlayerEvent$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Observer<Boolean> {
        final /* synthetic */ ILivePlayerClient a;
        final /* synthetic */ LiveFeedPreview b;
        final /* synthetic */ LifecycleOwner c;

        b(ILivePlayerClient iLivePlayerClient, LiveFeedPreview liveFeedPreview, LifecycleOwner lifecycleOwner) {
            ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.a = iLivePlayerClient2;
            this.b = liveFeedPreview;
            this.c = lifecycleOwner2;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PreviewStatusListener previewStatusListener = this.b.f;
            if (previewStatusListener != null) {
                previewStatusListener.a(true);
            }
            n videoSize = this.a.getVideoSize();
            this.b.a(((Number) ZeusTransformUtils.preCheckCast(videoSize.a(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(videoSize.b(), Number.class, "com.byted.broadcast.lite")).intValue());
            com.bytedance.android.live.core.performance.b.a().a(c.a.b.name());
            com.bytedance.android.live.core.performance.c.b(c.a.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "s", "", "onChanged", "com/bytedance/android/livesdk/feed/preview/LiveFeedPreview$registerPlayerEvent$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Observer<String> {
        final /* synthetic */ LiveFeedPreview a;
        final /* synthetic */ LifecycleOwner b;

        c(LiveFeedPreview liveFeedPreview, LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.a = liveFeedPreview;
            this.b = lifecycleOwner2;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            if (str == null) {
                return;
            }
            this.a.a(str);
        }
    }

    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function1<LifecycleOwner, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            l.d(lifecycleOwner2, "lifecycleOwner");
            LiveFeedPreview.a(LiveFeedPreview.this, lifecycleOwner2);
        }
    }

    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function1<LifecycleOwner, ab> {
        g() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            l.d(lifecycleOwner2, "lifecycleOwner");
            LiveFeedPreview.a(LiveFeedPreview.this, lifecycleOwner2);
        }
    }

    public static final /* synthetic */ void a(LiveFeedPreview liveFeedPreview, LifecycleOwner lifecycleOwner) {
        liveFeedPreview.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveFeedPreview(android.content.Context r18, android.util.AttributeSet r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = r18
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Class<android.util.AttributeSet> r3 = android.util.AttributeSet.class
            r4 = r19
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r3, r2)
            android.util.AttributeSet r2 = (android.util.AttributeSet) r2
            java.lang.String r3 = "context"
            kotlin.jvm.internal.l.d(r1, r3)
            r3 = r20
            r0.<init>(r1, r2, r3)
            r1 = 0
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.b = r1
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService r1 = com.bytedance.android.live.player.api.LivePlayer.playerService()
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r15 = new com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene r2 = com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene.INSTANCE
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene r3 = r2.getPREVIEW()
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 2046(0x7fe, float:2.867E-42)
            r16 = 0
            r2 = r15
            r0 = r15
            r15 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r1.createClient(r0)
            r1 = r17
            r1.i = r0
            r17.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.preview.LiveFeedPreview.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getClient, reason: from getter */
    public final ILivePlayerClient getI() {
        return this.i;
    }

    private final void b() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_preview, "layout", "ttlive_view_feed_preview"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.openui.IPreview
    public void a(long j, String str, Room room, PreviewStatusListener previewStatusListener) {
        PreviewStatusListener previewStatusListener2 = (PreviewStatusListener) ZeusTransformUtils.wrapperContextForParams(previewStatusListener, PreviewStatusListener.class, "com.byted.broadcast.lite");
        l.d(str, "userId");
        l.d(room, "roomData");
        this.a = j;
        this.b = str;
        this.c = room;
        this.f = previewStatusListener2;
    }

    @Override // com.bytedance.android.livesdk.feed.openui.IPreview
    public void a() {
        this.e = true;
        ILivePlayerClient iLivePlayerClient = this.i;
        TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite");
        l.b(textureRenderView, "renderView");
        iLivePlayerClient.bindRenderView((IRenderView) ZeusTransformUtils.preCheckCast(textureRenderView, IRenderView.class, "com.byted.broadcast.lite"));
        Room room = this.c;
        if (room == null) {
            l.c("roomData");
        }
        if (room.isMultiPullDataValid()) {
            LiveRequest.Builder builder = new LiveRequest.Builder();
            Room room2 = this.c;
            if (room2 == null) {
                l.c("roomData");
            }
            String multiStreamData = room2.getMultiStreamData();
            l.b(multiStreamData, "roomData.multiStreamData");
            LiveRequest.Builder streamData = builder.streamData(multiStreamData);
            Room room3 = this.c;
            if (room3 == null) {
                l.c("roomData");
            }
            String multiStreamDefaultQualitySdkKey = room3.getMultiStreamDefaultQualitySdkKey();
            l.b(multiStreamDefaultQualitySdkKey, "roomData.multiStreamDefaultQualitySdkKey");
            this.i.stream(streamData.resolution(multiStreamDefaultQualitySdkKey).preview(true).mute(true).build(), (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite"));
        } else {
            LiveRequest build = new LiveRequest.Builder().preview(true).mute(true).build();
            Room room4 = this.c;
            if (room4 == null) {
                l.c("roomData");
            }
            build.setLegacyPullUrl(room4.buildPullUrl());
            Room room5 = this.c;
            if (room5 == null) {
                l.c("roomData");
            }
            build.setLegacySdkParams(room5.getSdkParams());
            this.i.stream(build, (Function1) ZeusTransformUtils.preCheckCast(new g(), Function1.class, "com.byted.broadcast.lite"));
        }
        Room room6 = this.c;
        if (room6 == null) {
            l.c("roomData");
        }
        a(room6);
    }

    @Override // com.bytedance.android.livesdk.feed.openui.IPreview
    public void a(boolean z) {
        this.e = false;
        c();
        PreviewStatusListener previewStatusListener = this.f;
        if (previewStatusListener != null) {
            previewStatusListener.a(false);
        }
        if (z) {
            this.i.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            this.i.stop();
        }
    }

    private final void a(Room room) {
        if (this.e) {
            if (this.g == null) {
                this.g = (com.bytedance.android.livesdk.feed.preview.roomdetector.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.preview.roomdetector.c(room.getId(), room.getStreamId(), true, (a.InterfaceC0107a) ZeusTransformUtils.preCheckCast(new e(), a.InterfaceC0107a.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.feed.preview.roomdetector.a.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.livesdk.feed.preview.roomdetector.a aVar = this.g;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/preview/LiveFeedPreview$sendPing$1", "Lcom/bytedance/android/livesdk/feed/preview/roomdetector/ILiveRoomDetector$PingListener;", "needContinueDetect", "", "onIllegal", "", "roomId", "", "mosaicStatus", "onPingCheck", "onPingError", "errorCode", "", "onRoomFinished", "onUserNotInRoom", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements a.InterfaceC0107a {
        private boolean b = true;

        e() {
        }

        @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
        public void a(int i) {
            this.b = false;
            LiveFeedPreview.a(LiveFeedPreview.this, (Integer) null, 1, (Object) null);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
        public boolean a() {
            return this.b && LiveFeedPreview.this.e && LiveFeedPreview.this.h;
        }

        @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
        public void b() {
            this.b = false;
            LiveFeedPreview.a(LiveFeedPreview.this, (Integer) null, 1, (Object) null);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
        public void c() {
            this.b = false;
            LiveFeedPreview.a(LiveFeedPreview.this, (Integer) null, 1, (Object) null);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
        public void a(long j, long j2) {
            this.b = false;
            LiveFeedPreview.this.a(Integer.valueOf((int) j2));
        }
    }

    static /* synthetic */ void a(LiveFeedPreview liveFeedPreview, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        liveFeedPreview.a(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer num) {
        if (this.h) {
            a(false);
            Room room = this.c;
            if (room == null) {
                l.c("roomData");
            }
            room.setStatus(4);
            if (num != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                Room room2 = this.c;
                if (room2 == null) {
                    l.c("roomData");
                }
                room2.setMosaicStatus(intValue);
            }
        }
    }

    private final void c() {
        com.bytedance.android.livesdk.feed.preview.roomdetector.a aVar = this.g;
        if (aVar != null) {
            aVar.b();
        }
        this.g = (com.bytedance.android.livesdk.feed.preview.roomdetector.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.preview.roomdetector.a.class, "com.byted.broadcast.lite");
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        ILivePlayerClient iLivePlayerClient = this.i;
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new a(this, lifecycleOwner2), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getFirstFrame().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new b(iLivePlayerClient, this, lifecycleOwner2), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getSeiUpdate().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new c(this, lifecycleOwner2), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        PreviewStatusListener previewStatusListener = this.f;
        if (previewStatusListener != null) {
            previewStatusListener.a(i, i2);
        }
        if (i < i2) {
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite");
            l.b(textureRenderView, "renderView");
            ViewGroup.LayoutParams layoutParams = textureRenderView.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (this.d) {
                layoutParams2.leftMargin = (int) (-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f));
                layoutParams2.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f);
            } else {
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = 0;
            }
        }
        Looper mainLooper = Looper.getMainLooper();
        l.b(mainLooper, "Looper.getMainLooper()");
        Thread thread = mainLooper.getThread();
        l.b(thread, "Looper.getMainLooper().thread");
        long id = thread.getId();
        Thread currentThread = Thread.currentThread();
        l.b(currentThread, "Thread.currentThread()");
        if (id == currentThread.getId()) {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite")).setVideoSize(i, i2);
        } else {
            ((TextureRenderView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new d(i, i2), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.preview.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        d(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (((TextureRenderView) ZeusTransformUtils.preCheckCast(LiveFeedPreview.this.a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite")) != null) {
                TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(LiveFeedPreview.this.a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite");
                l.b(textureRenderView, "renderView");
                if (textureRenderView.getVisibility() == 0) {
                    ((TextureRenderView) ZeusTransformUtils.preCheckCast(LiveFeedPreview.this.a(ZeusTransformUtils.mapRes(R.id.renderView, "id", "renderView")), TextureRenderView.class, "com.byted.broadcast.lite")).setVideoSize(this.b, this.c);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = false;
    }
}
