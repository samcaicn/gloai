package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.CustomFontTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.android.livesdk.feed.openui.IPreview;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.feed.openui.PreviewStatusListener;
import com.bytedance.android.livesdk.feed.preview.PreviewComponentProvider;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: HSLargeLiveCardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J2\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010%J$\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J.\u0010\"\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u000e2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0(2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010)\u001a\u00020\fH\u0016J\b\u0010*\u001a\u00020\u001fH\u0002J\b\u0010+\u001a\u00020\u001fH\u0002J\b\u0010,\u001a\u00020\u001fH\u0002J\b\u0010-\u001a\u00020\u001fH\u0002J\b\u0010.\u001a\u00020\u001fH\u0016J\b\u0010/\u001a\u00020\u001fH\u0016J\u0010\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\fH\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView;", "Lcom/bytedance/android/livesdk/feed/drawerfeed/widget/FixedRatioRelativeLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coverWidth", "enableClick", "", "enterFromMerge", "", "liveFeedUrl", "mLiveFeedMonitor", "Lcom/bytedance/android/livesdk/feed/monitor/LiveFeedMonitor;", "previewStart", "previewStartTime", "", "previewView", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "getPreviewView", "()Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "previewView$delegate", "Lkotlin/Lazy;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "screenWidth", "bindCover", "", "coverModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "bindRoom", "feedUrl", "liveCoverConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "roomJson", "params", "", "enablePreview", "enterRoom", "initView", "logLiveShow", "logPreviewDuration", "onShow", "startPreview", "stopPreview", "destroyPlayer", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HSLargeLiveCardView extends FixedRatioRelativeLayout implements ILiveCardView {
    public static final a a = new a(null);
    private String b;
    private int c;
    private int d;
    private Room e;
    private com.bytedance.android.livesdk.feed.l_.c f;
    private final kotlin.g g;
    private boolean h;
    private String i;
    private boolean j;
    private long k;
    private HashMap l;

    public HSLargeLiveCardView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    private final IPreview getPreviewView() {
        return (IPreview) ZeusTransformUtils.preCheckCast(this.g.a(), IPreview.class, "com.byted.broadcast.lite");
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

    public boolean enablePreview() {
        return true;
    }

    public /* synthetic */ HSLargeLiveCardView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HSLargeLiveCardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.lang.String r4 = ""
            r2.b = r4
            r4 = -1
            r2.c = r4
            r2.d = r4
            com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView$f r4 = new com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView$f
            r4.<init>(r3)
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.g = r3
            r3 = 1
            r2.h = r3
            java.lang.String r3 = "unknown"
            r2.i = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView$Companion;", "", "()V", "LANDSCAPE_PERSPECTIVE_WINDOW_SCALE_FACTOR", "", "PERSPECTIVE_WINDOW_ASPECT_RATIO", "PERSPECTIVE_WINDOW_SCALE_FACTOR", "PORTRAIT_PERSPECTIVE_WINDOW_SCALE_FACTOR", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<IPreview> {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IPreview invoke() {
            return PreviewComponentProvider.a.a(this.a);
        }
    }

    private final void a() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_large_live_card, "layout", "ttlive_view_large_live_card"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        if (this.c <= 0) {
            this.c = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        this.d = this.c;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "card_live_cover");
        int i = this.c;
        hSImageView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new RelativeLayout.LayoutParams(i, i), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), RelativeLayout.class, "com.byted.broadcast.lite");
        l.b(relativeLayout, "container");
        relativeLayout.getLayoutParams().height = this.d;
        View a2 = a(ZeusTransformUtils.mapRes(R.id.card_content_mask, "id", "card_content_mask"));
        l.b(a2, "card_content_mask");
        a2.getLayoutParams().height = this.d / 2;
        setRatio(1.0f);
    }

    public final void a(Room room, String str, boolean z, String str2, LiveCoverConfig liveCoverConfig) {
        l.d(room, "room");
        l.d(str, "feedUrl");
        this.b = str;
        this.h = z;
        bindRoom(room, str2, liveCoverConfig);
    }

    public void bindRoom(String roomJson, Map<String, String> params, LiveCoverConfig liveCoverConfig) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(roomJson, "roomJson");
        l.d(map, "params");
        Object fromJson = GsonHelper.get().fromJson(roomJson, Room.class);
        l.b(fromJson, "GsonHelper.get().fromJso…omJson, Room::class.java)");
        this.e = (Room) ZeusTransformUtils.preCheckCast(fromJson, Room.class, "com.byted.broadcast.lite");
        String str = (String) ZeusTransformUtils.preCheckCast(map.get("key_enter_from_merge"), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "unknown";
        }
        this.i = str;
        String str2 = (String) ZeusTransformUtils.preCheckCast(map.get("key_request_id"), String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(map.get("key_log_pb"), String.class, "com.byted.broadcast.lite");
        Room room = this.e;
        if (room == null) {
            l.c("room");
        }
        room.setRequestId(str2);
        Room room2 = this.e;
        if (room2 == null) {
            l.c("room");
        }
        room2.setLog_pb(str3);
        Room room3 = this.e;
        if (room3 == null) {
            l.c("room");
        }
        bindRoom(room3, this.i, liveCoverConfig);
    }

    public void bindRoom(Room room, String enterFromMerge, LiveCoverConfig liveCoverConfig) {
        List urls;
        l.d(room, "room");
        this.e = room;
        if (enterFromMerge == null) {
            enterFromMerge = "unknown";
        }
        this.i = enterFromMerge;
        ImageModel cover = room.getCover();
        if (cover != null && (urls = cover.getUrls()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            ImageModel cover2 = room.getCover();
            l.b(cover2, "room.cover");
            a(cover2, room);
        } else {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
        }
        if (room.operationLabel != null && (liveCoverConfig == null || liveCoverConfig.getEnableOperationLabel())) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_label, "id", "card_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "card_room_label");
            hSImageView.setVisibility(0);
            x.a(room.operationLabel).a((z.a) ZeusTransformUtils.preCheckCast(new c(), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_label, "id", "card_room_label")), HSImageView.class, "com.byted.broadcast.lite"));
        } else {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_label, "id", "card_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "card_room_label");
            hSImageView2.setVisibility(8);
        }
        if (room.contentLabel != null && (liveCoverConfig == null || liveCoverConfig.getEnableContentLabel())) {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_content_label, "id", "card_room_content_label")), HSImageView.class, "com.byted.broadcast.lite"), 0);
            x.a(room.contentLabel).a((z.a) ZeusTransformUtils.preCheckCast(new d(), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_content_label, "id", "card_room_content_label")), HSImageView.class, "com.byted.broadcast.lite"));
        } else {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_room_content_label, "id", "card_room_content_label")), HSImageView.class, "com.byted.broadcast.lite"), 8);
        }
        if (ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_douyin_label, "id", "tv_douyin_label")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_douyin_label");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getI());
        }
        User owner = room.getOwner();
        String city = owner != null ? owner.getCity() : null;
        if (StringUtils.isEmpty(city)) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_locate, "id", "card_locate")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "card_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"), false);
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_iv_locate, "id", "card_iv_locate")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "card_iv_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"), false);
        } else {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_locate, "id", "card_locate")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "card_locate");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(city, CharSequence.class, "com.byted.broadcast.lite"));
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_iv_locate, "id", "card_iv_locate")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "card_iv_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"), true);
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_locate, "id", "card_locate")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "card_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"), true);
        }
        if (room.isMediaRoom()) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_title, "id", "card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "card_title");
            User owner2 = room.getOwner();
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner2 != null ? owner2.getRealNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_iv_locate, "id", "card_iv_locate")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView3, "card_iv_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(imageView3, View.class, "com.byted.broadcast.lite"), false);
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_locate, "id", "card_locate")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView6, "card_locate");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView6, View.class, "com.byted.broadcast.lite"), false);
        } else if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_title, "id", "card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView7, "card_title");
            User owner3 = room.getOwner();
            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner3 != null ? owner3.getRealNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_title, "id", "card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView8, "card_title");
            textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (room.getStatus() == 4) {
            CustomFontTextView customFontTextView = (CustomFontTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_audience_count, "id", "card_audience_count")), CustomFontTextView.class, "com.byted.broadcast.lite");
            l.b(customFontTextView, "card_audience_count");
            customFontTextView.setVisibility(4);
        } else {
            CustomFontTextView customFontTextView2 = (CustomFontTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_audience_count, "id", "card_audience_count")), CustomFontTextView.class, "com.byted.broadcast.lite");
            l.b(customFontTextView2, "card_audience_count");
            customFontTextView2.setVisibility(0);
            String a2 = u.a(room);
            CustomFontTextView customFontTextView3 = (CustomFontTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_audience_count, "id", "card_audience_count")), CustomFontTextView.class, "com.byted.broadcast.lite");
            l.b(customFontTextView3, "card_audience_count");
            customFontTextView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.h) {
            setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView$bindRoom$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements z.a {
        public void a(ImageModel imageModel) {
            l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
        }

        c() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            l.d(imageModel, "imageModel");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.card_room_label, "id", "card_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "card_room_label");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            l.b(layoutParams, "card_room_label.layoutParams");
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.card_room_label, "id", "card_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "card_room_label");
            hSImageView2.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView$bindRoom$2", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements z.a {
        public void a(ImageModel imageModel) {
            l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
        }

        d() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            l.d(imageModel, "imageModel");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.card_room_content_label, "id", "card_room_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "card_room_content_label");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            l.b(layoutParams, "card_room_content_label.layoutParams");
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.card_room_content_label, "id", "card_room_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "card_room_content_label");
            hSImageView2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HSLargeLiveCardView.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Bundle bundle = new Bundle();
        Room room = this.e;
        if (room == null) {
            l.c("room");
        }
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        Room room2 = this.e;
        if (room2 == null) {
            l.c("room");
        }
        bundle.putString("request_id", room2.getRequestId());
        bundle.putString("enter_from_merge", this.i);
        bundle.putString("enter_method", "live_window");
        Room room3 = this.e;
        if (room3 == null) {
            l.c("room");
        }
        bundle.putString("anchor_id", room3.getOwnerUserId());
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.b);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room4 = this.e;
        if (room4 == null) {
            l.c("room");
        }
        Bundle buildBundle = LiveRoomIntentBuilder.buildBundle(context, room4, "homepage_hot", bundle);
        if (buildBundle == null || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().action() == null) {
            return;
        }
        Room room5 = this.e;
        if (room5 == null) {
            l.c("room");
        }
        buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(room5));
        if (buildBundle.get("live.intent.extra.USER_ID") == null) {
            Room room6 = this.e;
            if (room6 == null) {
                l.c("room");
            }
            buildBundle.putString("live.intent.extra.USER_ID", room6.getOwnerUserId());
        }
        com.bytedance.android.livesdk.feed.log.b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        IHostAction action = TTLiveSDK.hostService().action();
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room7 = this.e;
        if (room7 == null) {
            l.c("room");
        }
        action.startLive(context2, room7.getId(), buildBundle);
    }

    private final void a(ImageModel imageModel, Room room) {
        long[] jArr = new long[1];
        if (this.f == null) {
            this.f = new com.bytedance.android.livesdk.feed.l_.c();
        }
        x.a(imageModel).b(true).a(false).a(300).a((z.a) ZeusTransformUtils.preCheckCast(new b(jArr, room), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView$bindCover$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements z.a {
        final /* synthetic */ long[] b;
        final /* synthetic */ Room c;

        b(long[] jArr, Room room) {
            this.b = jArr;
            this.c = room;
        }

        public void a(ImageModel imageModel) {
            String str;
            l.d(imageModel, "imageModel");
            this.b[0] = SystemClock.currentThreadTimeMillis();
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", HSLargeLiveCardView.this.i);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_window");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = this.c.getOwner();
            if (owner == null || (str = owner.getId()) == null) {
                str = "";
            }
            map.put("anchor_id", str);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = this.c.getRequestId();
            map2.put("request_id", requestId != null ? requestId : "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live_view");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "core");
            com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_start", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.feed.l_.c cVar = HSLargeLiveCardView.this.f;
            if (cVar != null) {
                cVar.c();
            }
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            String str;
            l.d(imageModel, "imageModel");
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", HSLargeLiveCardView.this.i);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_window");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = this.c.getOwner();
            if (owner == null || (str = owner.getId()) == null) {
                str = "";
            }
            map.put("anchor_id", str);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = this.c.getRequestId();
            map2.put("request_id", requestId != null ? requestId : "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_success", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - this.b[0]));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live_view");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "core");
            com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_finish", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.feed.l_.c cVar = HSLargeLiveCardView.this.f;
            if (cVar != null) {
                cVar.b(imageModel.getUri());
            }
        }

        public void a(ImageModel imageModel, Exception exc) {
            String str;
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", HSLargeLiveCardView.this.i);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_window");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = this.c.getOwner();
            if (owner == null || (str = owner.getId()) == null) {
                str = "";
            }
            map.put("anchor_id", str);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = this.c.getRequestId();
            map2.put("request_id", requestId != null ? requestId : "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_success", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - this.b[0]));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live_view");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "core");
            com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_finish", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.feed.l_.c cVar = HSLargeLiveCardView.this.f;
            if (cVar != null) {
                cVar.a((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"), imageModel.getUri());
            }
        }
    }

    public void onShow() {
        c();
    }

    private final void c() {
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.i);
        map.put("enter_method", "live_window");
        Room room = this.e;
        if (room == null) {
            l.c("room");
        }
        String ownerUserId = room.getOwnerUserId();
        if (ownerUserId == null) {
            ownerUserId = "";
        }
        map.put("anchor_id", ownerUserId);
        Room room2 = this.e;
        if (room2 == null) {
            l.c("room");
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId()));
        map.put("action_type", "click");
        Room room3 = this.e;
        if (room3 == null) {
            l.c("room");
        }
        String requestId = room3.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        Room room4 = this.e;
        if (room4 == null) {
            l.c("room");
        }
        String log_pb = room4.getLog_pb();
        map.put(DefaultLivePlayerActivity.LOG_PB, log_pb != null ? log_pb : "");
        Room room5 = this.e;
        if (room5 == null) {
            l.c("room");
        }
        if ((room5 != null ? room5.extra : null) != null) {
            Room room6 = this.e;
            if (room6 == null) {
                l.c("room");
            }
            if (room6 == null || (extraInfo2 = room6.extra) == null || extraInfo2.xiguaUid != 0) {
                Room room7 = this.e;
                if (room7 == null) {
                    l.c("room");
                }
                String valueOf = String.valueOf((room7 == null || (extraInfo = room7.extra) == null) ? null : Long.valueOf(extraInfo.xiguaUid));
                l.b(valueOf, "java.lang.String.valueOf(room?.extra?.xiguaUid)");
                map.put("xg_uid", valueOf);
            }
        }
        Room room8 = this.e;
        if (room8 == null) {
            l.c("room");
        }
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.e;
            if (room9 == null) {
                l.c("room");
            }
            String valueOf2 = String.valueOf((room9 != null ? Long.valueOf(room9.appId) : null).longValue());
            l.b(valueOf2, "java.lang.String.valueOf(room?.appId)");
            map.put("anchor_aid", valueOf2);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_show", map);
    }

    public void startPreview() {
        if (this.j) {
            return;
        }
        this.j = true;
        IPreview previewView = getPreviewView();
        if (previewView != null) {
            Room room = this.e;
            if (room == null) {
                l.c("room");
            }
            long id = room.getId();
            Room room2 = this.e;
            if (room2 == null) {
                l.c("room");
            }
            String ownerUserId = room2.getOwnerUserId();
            l.b(ownerUserId, "room.ownerUserId");
            Room room3 = this.e;
            if (room3 == null) {
                l.c("room");
            }
            previewView.a(id, ownerUserId, room3, (PreviewStatusListener) ZeusTransformUtils.preCheckCast(new g(), PreviewStatusListener.class, "com.byted.broadcast.lite"));
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
        l.b(frameLayout, "surface_container");
        ay.a((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"), true);
        ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
        IPreview previewView2 = getPreviewView();
        if (previewView2 == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.View");
        }
        frameLayout2.addView((View) ZeusTransformUtils.preCheckCast(previewView2, View.class, "com.byted.broadcast.lite"));
        IPreview previewView3 = getPreviewView();
        if (previewView3 != null) {
            previewView3.a();
        }
    }

    /* compiled from: HSLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/HSLargeLiveCardView$startPreview$1", "Lcom/bytedance/android/livesdk/feed/openui/PreviewStatusListener;", "onPreviewStatusChange", "", "show", "", "onVideoSizeChange", "videoWidth", "", "videoHeight", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements PreviewStatusListener {
        g() {
        }

        @Override // com.bytedance.android.livesdk.feed.openui.PreviewStatusListener
        public void a(boolean z) {
            if (!z) {
                HSLargeLiveCardView.this.d();
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout, "surface_container");
                if (frameLayout.getVisibility() == 0) {
                    FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    l.b(frameLayout2, "surface_container");
                    frameLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            HSLargeLiveCardView.this.k = System.currentTimeMillis();
        }

        @Override // com.bytedance.android.livesdk.feed.openui.PreviewStatusListener
        public void a(int i, int i2) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(HSLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "surface_container");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            if (i > i2) {
                layoutParams.width = (int) (HSLargeLiveCardView.this.d * 0.8f);
                layoutParams.height = (int) (((layoutParams.width * 1.0f) * i2) / i);
            } else {
                layoutParams.height = (int) (HSLargeLiveCardView.this.d * 0.8f);
                layoutParams.width = (int) (((layoutParams.height * 1.0f) * i) / i2);
            }
        }
    }

    public void stopPreview(boolean destroyPlayer) {
        if (this.j) {
            this.j = false;
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "surface_container");
            ay.a((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"), false);
            IPreview previewView = getPreviewView();
            if (previewView != null) {
                previewView.a(destroyPlayer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        ExtraInfo extraInfo;
        if (this.k <= 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.k;
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("enter_from_merge", this.i);
        nVarArr[1] = t.a("enter_method", "live_window");
        Room room = this.e;
        if (room == null) {
            l.c("room");
        }
        nVarArr[2] = t.a("anchor_id", room.getOwnerUserId());
        Room room2 = this.e;
        if (room2 == null) {
            l.c("room");
        }
        nVarArr[3] = t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId()));
        Room room3 = this.e;
        if (room3 == null) {
            l.c("room");
        }
        nVarArr[4] = t.a("request_id", room3.getRequestId());
        Room room4 = this.e;
        if (room4 == null) {
            l.c("room");
        }
        nVarArr[5] = t.a(DefaultLivePlayerActivity.LOG_PB, room4.getLog_pb());
        nVarArr[6] = t.a("action_type", "click");
        nVarArr[7] = t.a("duration", String.valueOf(currentTimeMillis));
        Map<String, String> b2 = ak.b(nVarArr);
        Room room5 = this.e;
        if (room5 == null) {
            l.c("room");
        }
        if ((room5 != null ? room5.extra : null) != null) {
            Room room6 = this.e;
            if (room6 == null) {
                l.c("room");
            }
            if (room6 == null || (extraInfo = room6.extra) == null || extraInfo.xiguaUid != 0) {
                Room room7 = this.e;
                if (room7 == null) {
                    l.c("room");
                }
                b2.put("xg_uid", String.valueOf(room7.extra.xiguaUid));
            }
        }
        Room room8 = this.e;
        if (room8 == null) {
            l.c("room");
        }
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.e;
            if (room9 == null) {
                l.c("room");
            }
            b2.put("anchor_aid", String.valueOf(room9.appId));
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_window_duration_v2", b2);
    }
}
