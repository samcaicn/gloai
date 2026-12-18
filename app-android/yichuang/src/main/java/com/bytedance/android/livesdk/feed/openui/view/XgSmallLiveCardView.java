package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.m;

/* compiled from: XgSmallLiveCardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000f\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ_\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\r2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u001b0!J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J.\u0010\u001a\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00102\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100&2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010(\u001a\u00020\rH\u0016J\b\u0010)\u001a\u00020\u001bH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u001bH\u0002J\b\u0010,\u001a\u00020\u001bH\u0014J\b\u0010-\u001a\u00020\u001bH\u0014J\b\u0010.\u001a\u00020\u001bH\u0016J\b\u0010/\u001a\u00020\u001bH\u0002J\b\u00100\u001a\u00020\u001bH\u0016J\u0010\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\rH\u0016J\u0006\u00103\u001a\u00020\u001bR\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/XgSmallLiveCardView;", "Landroid/widget/RelativeLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coverHeight", "coverWidth", "enableClick", "", "enterDislike", "enterFromMerge", "", "enterMethod", "isViewValid", "liveFeedUrl", "longPressDisposable", "Lio/reactivex/disposables/Disposable;", "resizeCoverRunnable", "Ljava/lang/Runnable;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "bindRoom", "", "feedUrl", "liveCoverConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "enableDislike", "realDislike", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "roomJson", "params", "", "changeLongPressMode", "enablePreview", "enterRoom", "initView", "logLiveShow", "onAttachedToWindow", "onDetachedFromWindow", "onShow", "resizeCover", "startPreview", "stopPreview", "destroyPlayer", "unbind", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class XgSmallLiveCardView extends RelativeLayout implements ILiveCardView {
    public static final a a = new a(null);
    private int b;
    private int c;
    private Room d;
    private boolean e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private boolean j;
    private Disposable k;
    private Runnable l;
    private HashMap m;

    public XgSmallLiveCardView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i2) {
        if (this.m == null) {
            this.m = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.m.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.m.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public boolean enablePreview() {
        return false;
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/feed/drawerfeed/event/DrawerItemLongPressEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<DrawerItemLongPressEvent> {
        final /* synthetic */ Room b;

        e(Room room) {
            this.b = room;
        }

        public /* synthetic */ void accept(Object obj) {
            a((DrawerItemLongPressEvent) ZeusTransformUtils.preCheckCast(obj, DrawerItemLongPressEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(DrawerItemLongPressEvent drawerItemLongPressEvent) {
            l.d(drawerItemLongPressEvent, "event");
            if (!XgSmallLiveCardView.this.j || drawerItemLongPressEvent.getA() == this.b.getId()) {
                return;
            }
            XgSmallLiveCardView.this.a(false);
        }
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            Logger.e(th.getMessage());
        }
    }

    public /* synthetic */ XgSmallLiveCardView(Context context, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XgSmallLiveCardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r3 = -1
            r2.b = r3
            r2.c = r3
            r3 = 1
            r2.e = r3
            java.lang.String r3 = "unknown"
            r2.f = r3
            java.lang.String r3 = "live_tab"
            r2.g = r3
            java.lang.String r3 = ""
            r2.h = r3
            com.bytedance.android.livesdk.feed.openui.view.XgSmallLiveCardView$i r3 = new com.bytedance.android.livesdk.feed.openui.view.XgSmallLiveCardView$i
            r3.<init>()
            java.lang.Class<java.lang.Runnable> r4 = java.lang.Runnable.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.l = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.XgSmallLiveCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/XgSmallLiveCardView$Companion;", "", "()V", "PERSPECTIVE_WINDOW_ASPECT_RATIO", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!XgSmallLiveCardView.this.i || ((HSImageView) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            XgSmallLiveCardView xgSmallLiveCardView = XgSmallLiveCardView.this;
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(xgSmallLiveCardView.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_card_live_cover");
            xgSmallLiveCardView.b = hSImageView.getWidth();
            XgSmallLiveCardView.this.c = (int) (r0.b / 1.7777778f);
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_card_live_cover");
            ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
            l.b(layoutParams, "iv_card_live_cover.layoutParams");
            layoutParams.height = XgSmallLiveCardView.this.c;
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_card_live_cover");
            hSImageView3.setLayoutParams(layoutParams);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout, "dislike_layout");
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            layoutParams2.height = XgSmallLiveCardView.this.c;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout2, "dislike_layout");
            constraintLayout2.setLayoutParams(layoutParams2);
        }
    }

    private final void b() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_small_live_card_xg, "layout", "ttlive_view_small_live_card_xg"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final void a() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void a(Room room, String str, String str2, String str3, LiveCoverConfig liveCoverConfig, boolean z, Function1<? super Room, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(str, "feedUrl");
        l.d(function12, "realDislike");
        this.h = str;
        if (str3 == null) {
            str3 = "live_tab";
        }
        this.g = str3;
        bindRoom(room, str2, liveCoverConfig);
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        l.b(constraintLayout, "dislike_layout");
        constraintLayout.setVisibility(8);
        if (z) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite")).setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
            ((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_dislike, "id", "iv_dislike")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(function12, room), View.OnClickListener.class, "com.byted.broadcast.lite"));
            ((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.k = com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(room), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnLongClickListener {
        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            XgSmallLiveCardView.this.a(true);
            return true;
        }
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Room b;

        c(Function1 function1, Room room) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.b = room;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.invoke(this.b);
        }
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            XgSmallLiveCardView.this.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            this.j = true;
            com.bytedance.android.livesdk.ak.a a2 = com.bytedance.android.livesdk.ak.a.a();
            Room room = this.d;
            if (room == null) {
                l.c("room");
            }
            a2.a(new DrawerItemLongPressEvent(room.getId()));
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout, "dislike_layout");
            constraintLayout.setVisibility(0);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_name");
            textView.setVisibility(8);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_audience_count");
            textView2.setVisibility(8);
            return;
        }
        this.j = false;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        l.b(constraintLayout2, "dislike_layout");
        constraintLayout2.setVisibility(8);
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "tv_name");
        textView3.setVisibility(0);
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView4, "tv_audience_count");
        textView4.setVisibility(0);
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
        c();
        this.d = room;
        if (enterFromMerge == null) {
            enterFromMerge = "unknown";
        }
        this.f = enterFromMerge;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_name");
        User owner = room.getOwner();
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner != null ? owner.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_card_title");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        if (room.getCover() == null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_card_live_cover");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            hSImageView.setBackground(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err")));
        } else {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            ImageModel cover = room.getCover();
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_card_live_cover");
            int width = hSImageView3.getWidth();
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "iv_card_live_cover");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, cover, width, hSImageView4.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
        }
        if (room.operationLabel != null && (liveCoverConfig == null || liveCoverConfig.getEnableOperationLabel())) {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_room_label, "id", "iv_room_label")), HSImageView.class, "com.byted.broadcast.lite"), 0);
            x.a(room.contentLabel).a((z.a) ZeusTransformUtils.preCheckCast(new g(), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_room_label, "id", "iv_room_label")), HSImageView.class, "com.byted.broadcast.lite"));
        } else {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_room_label, "id", "iv_room_label")), HSImageView.class, "com.byted.broadcast.lite"), 8);
        }
        if (ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_douyin_label, "id", "tv_douyin_label")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "tv_douyin_label");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"), ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getI());
        }
        if (room.isMediaRoom()) {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "tv_card_title");
            User owner2 = room.getOwner();
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner2 != null ? owner2.getRealNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "tv_card_title");
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        String a2 = u.a(room);
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView6, "tv_audience_count");
        textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/XgSmallLiveCardView$bindRoom$6", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements z.a {
        public void a(ImageModel imageModel) {
            l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
        }

        g() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            l.d(imageModel, "imageModel");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_room_label, "id", "iv_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_room_label");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            l.b(layoutParams, "iv_room_label.layoutParams");
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(XgSmallLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_room_label, "id", "iv_room_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_room_label");
            hSImageView2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XgSmallLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            XgSmallLiveCardView.this.d();
        }
    }

    private final void c() {
        if (this.b <= 0) {
            post(this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Bundle bundle = new Bundle();
        Room room = this.d;
        if (room == null) {
            l.c("room");
        }
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        Room room2 = this.d;
        if (room2 == null) {
            l.c("room");
        }
        bundle.putString("request_id", room2.getRequestId());
        bundle.putString("enter_from_merge", this.f);
        bundle.putString("enter_method", this.g);
        Room room3 = this.d;
        if (room3 == null) {
            l.c("room");
        }
        bundle.putString("anchor_id", room3.getOwnerUserId());
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.h);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room4 = this.d;
        if (room4 == null) {
            l.c("room");
        }
        Bundle buildBundle = LiveRoomIntentBuilder.buildBundle(context, room4, "homepage_hot", bundle);
        if (buildBundle == null || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().action() == null) {
            return;
        }
        Room room5 = this.d;
        if (room5 == null) {
            l.c("room");
        }
        buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(room5));
        if (buildBundle.get("live.intent.extra.USER_ID") == null) {
            Room room6 = this.d;
            if (room6 == null) {
                l.c("room");
            }
            buildBundle.putString("live.intent.extra.USER_ID", room6.getOwnerUserId());
        }
        com.bytedance.android.livesdk.feed.log.b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        IHostAction action = TTLiveSDK.hostService().action();
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room7 = this.d;
        if (room7 == null) {
            l.c("room");
        }
        action.startLive(context2, room7.getId(), buildBundle);
    }

    public void onShow() {
        e();
    }

    private final void e() {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.f);
        map.put("enter_method", "live_tab");
        Room room = this.d;
        if (room == null) {
            l.c("room");
        }
        String ownerUserId = room.getOwnerUserId();
        if (ownerUserId == null) {
            ownerUserId = "";
        }
        map.put("anchor_id", ownerUserId);
        Room room2 = this.d;
        if (room2 == null) {
            l.c("room");
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId()));
        map.put("action_type", "click");
        Room room3 = this.d;
        if (room3 == null) {
            l.c("room");
        }
        String requestId = room3.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        Room room4 = this.d;
        if (room4 == null) {
            l.c("room");
        }
        String log_pb = room4.getLog_pb();
        map.put(DefaultLivePlayerActivity.LOG_PB, log_pb != null ? log_pb : "");
        Room room5 = this.d;
        if (room5 == null) {
            l.c("room");
        }
        if ((room5 != null ? room5.extra : null) != null) {
            Room room6 = this.d;
            if (room6 == null) {
                l.c("room");
            }
            if (room6.extra.xiguaUid != 0) {
                Room room7 = this.d;
                if (room7 == null) {
                    l.c("room");
                }
                String valueOf = String.valueOf(room7.extra.xiguaUid);
                l.b(valueOf, "java.lang.String.valueOf(room.extra.xiguaUid)");
                map.put("xg_uid", valueOf);
            }
        }
        Room room8 = this.d;
        if (room8 == null) {
            l.c("room");
        }
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.d;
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
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m((String) null, 1, (kotlin.jvm.internal.g) null), Throwable.class, "com.byted.broadcast.lite"));
    }

    public void stopPreview(boolean destroyPlayer) {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m((String) null, 1, (kotlin.jvm.internal.g) null), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = false;
        removeCallbacks(this.l);
        this.l = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }
}
