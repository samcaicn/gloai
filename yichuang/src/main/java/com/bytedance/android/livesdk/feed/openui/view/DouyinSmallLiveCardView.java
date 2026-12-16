package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.drawerfeed.event.EnterDislikeEvent;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.u;

/* compiled from: DouyinSmallLiveCardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000e\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ>\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J.\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00112\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010#\u001a\u00020\u000fH\u0016J\b\u0010$\u001a\u00020\u001aH\u0002J\b\u0010%\u001a\u00020\u001aH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0014J\b\u0010)\u001a\u00020\u001aH\u0016J\b\u0010*\u001a\u00020\u001aH\u0016J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u000fH\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u000fH\u0002R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/DouyinSmallLiveCardView;", "Lcom/bytedance/android/livesdk/feed/drawerfeed/widget/FixedRatioRelativeLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coverHeight", "coverWidth", "dislikeDispose", "Lio/reactivex/disposables/CompositeDisposable;", "enableClick", "", "enterFromMerge", "", "enterMethod", "isViewValid", "liveCoverOptView", "Lcom/bytedance/android/livesdk/widget/LiveCoverOptView;", "liveFeedUrl", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "bindRoom", "", "feedUrl", "liveCoverConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "dislikeListener", "Landroid/view/View$OnLongClickListener;", "roomJson", "params", "", "enablePreview", "enterRoom", "initView", "logLiveShow", "onAttachedToWindow", "onDetachedFromWindow", "onShow", "startPreview", "stopPreview", "destroyPlayer", "updateDislikeState", "enterDislike", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinSmallLiveCardView extends FixedRatioRelativeLayout implements ILiveCardView {
    public static final a a = new a(null);
    private String b;
    private int c;
    private int d;
    private Room e;
    private boolean f;
    private String g;
    private String h;
    private LiveCoverOptView i;
    private boolean j;
    private CompositeDisposable k;
    private HashMap l;

    public DouyinSmallLiveCardView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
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
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DouyinSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/feed/drawerfeed/event/EnterDislikeEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<EnterDislikeEvent> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((EnterDislikeEvent) ZeusTransformUtils.preCheckCast(obj, EnterDislikeEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(EnterDislikeEvent enterDislikeEvent) {
            if (enterDislikeEvent.getB() == DouyinSmallLiveCardView.a(DouyinSmallLiveCardView.this).getId()) {
                DouyinSmallLiveCardView.this.a(enterDislikeEvent.getA());
            }
        }
    }

    public static final /* synthetic */ Room a(DouyinSmallLiveCardView douyinSmallLiveCardView) {
        Room room = douyinSmallLiveCardView.e;
        if (room == null) {
            l.c("room");
        }
        return room;
    }

    public /* synthetic */ DouyinSmallLiveCardView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DouyinSmallLiveCardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            java.lang.String r3 = ""
            r2.b = r3
            r3 = -1
            r2.c = r3
            r2.d = r3
            r3 = 1
            r2.f = r3
            java.lang.String r3 = "unknown"
            r2.g = r3
            java.lang.String r3 = "drawer_cover"
            r2.h = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.k = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.DouyinSmallLiveCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: DouyinSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/DouyinSmallLiveCardView$Companion;", "", "()V", "PERSPECTIVE_WINDOW_ASPECT_RATIO", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final void a() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_small_live_card_douyin, "layout", "ttlive_view_small_live_card_douyin"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.i = (LiveCoverOptView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_cover_opt_view, "id", "live_cover_opt_view")), LiveCoverOptView.class, "com.byted.broadcast.lite");
        setRatio(1.0f);
        this.k.add(com.bytedance.android.livesdk.ak.a.a().a(EnterDislikeEvent.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            LiveCoverOptView liveCoverOptView = (LiveCoverOptView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_cover_opt_view, "id", "live_cover_opt_view")), LiveCoverOptView.class, "com.byted.broadcast.lite");
            l.b(liveCoverOptView, "live_cover_opt_view");
            liveCoverOptView.setVisibility(8);
        } else {
            LiveCoverOptView liveCoverOptView2 = (LiveCoverOptView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_cover_opt_view, "id", "live_cover_opt_view")), LiveCoverOptView.class, "com.byted.broadcast.lite");
            l.b(liveCoverOptView2, "live_cover_opt_view");
            liveCoverOptView2.setVisibility(0);
        }
    }

    public final void a(Room room, String str, String str2, String str3, LiveCoverConfig liveCoverConfig, View.OnLongClickListener onLongClickListener) {
        View.OnLongClickListener onLongClickListener2 = (View.OnLongClickListener) ZeusTransformUtils.wrapperContextForParams(onLongClickListener, View.OnLongClickListener.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(str, "feedUrl");
        if (str3 != null) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str3 = null;
            }
            if (str3 != null) {
                this.h = str3;
            }
        }
        this.b = str;
        bindRoom(room, str2, liveCoverConfig);
        if (onLongClickListener2 != null) {
            setOnLongClickListener(onLongClickListener2);
        }
    }

    public void bindRoom(String roomJson, Map<String, String> params, LiveCoverConfig liveCoverConfig) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(roomJson, "roomJson");
        l.d(map, "params");
        Object fromJson = GsonHelper.get().fromJson(roomJson, Room.class);
        l.b(fromJson, "GsonHelper.get().fromJso…omJson, Room::class.java)");
        Room room = (Room) ZeusTransformUtils.preCheckCast(fromJson, Room.class, "com.byted.broadcast.lite");
        String str = (String) ZeusTransformUtils.preCheckCast(map.get("key_enter_from_merge"), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "unknown";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(map.get("key_request_id"), String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(map.get("key_log_pb"), String.class, "com.byted.broadcast.lite");
        room.setRequestId(str2);
        room.setLog_pb(str3);
        bindRoom(room, str, liveCoverConfig);
    }

    public void bindRoom(Room room, String enterFromMerge, LiveCoverConfig liveCoverConfig) {
        l.d(room, "room");
        this.e = room;
        if (enterFromMerge == null) {
            enterFromMerge = "unknown";
        }
        this.g = enterFromMerge;
        if (room.getCover() == null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "card_live_cover");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            hSImageView.setBackground(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err")));
        } else {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            ImageModel cover = room.getCover();
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "card_live_cover");
            int width = hSImageView3.getWidth();
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "card_live_cover");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, cover, width, hSImageView4.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
        }
        LiveCoverOptView liveCoverOptView = this.i;
        if (liveCoverOptView != null) {
            liveCoverOptView.a(room, true, liveCoverConfig != null ? liveCoverConfig.getEnableOperationLabel() : true, liveCoverConfig != null ? liveCoverConfig.getEnableContentLabel() : true);
        }
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.live_content_label_left, "id", "live_content_label_left"));
        l.b(findViewById, "contentLabelView");
        if (findViewById.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin = an.a(4.0f);
        }
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.title_container, "id", "title_container"));
        l.b(findViewById2, "titleContainer");
        ViewGroup.LayoutParams layoutParams2 = findViewById2.getLayoutParams();
        if (layoutParams2 == null) {
            throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin = 0;
        if (ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            if (((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getF() != null && ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getF().intValue() > 0) {
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView5, "card_live_cover");
                com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView5.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
                com.facebook.drawee.e.e c2 = aVar != null ? aVar.c() : null;
                if (c2 != null) {
                    c2.a(((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getF().intValue());
                }
                HSImageView hSImageView6 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover, "id", "card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView6, "card_live_cover");
                com.facebook.drawee.e.a aVar2 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView6.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
                l.b(aVar2, "card_live_cover.hierarchy");
                aVar2.a(c2);
                View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.cover_mask, "id", "cover_mask"));
                l.b(findViewById3, "maskView");
                if (ZeusTransformUtils.instanceOf(findViewById3.getBackground(), GradientDrawable.class)) {
                    Drawable background = findViewById3.getBackground();
                    if (background == null) {
                        throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    }
                    ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setCornerRadius(((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getF().intValue());
                }
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_douyin_label, "id", "tv_douyin_label")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_douyin_label");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getI());
        }
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DouyinSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DouyinSmallLiveCardView.this.b();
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
        bundle.putString("enter_from_merge", this.g);
        bundle.putString("enter_method", this.h);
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

    public void onShow() {
        c();
    }

    private final void c() {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.g);
        map.put("enter_method", this.h);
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
            if (room6.extra.xiguaUid != 0) {
                Room room7 = this.e;
                if (room7 == null) {
                    l.c("room");
                }
                String valueOf = String.valueOf(room7.extra.xiguaUid);
                l.b(valueOf, "java.lang.String.valueOf(room.extra.xiguaUid)");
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
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m((String) null, 1, (g) null), Throwable.class, "com.byted.broadcast.lite"));
    }

    public void stopPreview(boolean destroyPlayer) {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m((String) null, 1, (g) null), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j = false;
        if (this.k.isDisposed()) {
            return;
        }
        this.k.dispose();
    }
}
