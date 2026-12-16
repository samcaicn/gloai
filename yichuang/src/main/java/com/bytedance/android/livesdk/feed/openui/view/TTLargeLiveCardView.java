package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ag;
import com.bytedance.android.live.core.utils.an;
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
import com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: TTLargeLiveCardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001oB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ4\u0010S\u001a\u00020T2\u0006\u0010M\u001a\u00020N2\u0006\u0010U\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010YJ$\u0010S\u001a\u00020T2\u0006\u0010M\u001a\u00020N2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J.\u0010S\u001a\u00020T2\u0006\u0010Z\u001a\u00020\u000f2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\\2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J\b\u0010]\u001a\u00020TH\u0002J\u0018\u0010^\u001a\u00020\r2\u0006\u0010M\u001a\u00020N2\u0006\u0010_\u001a\u00020`H\u0002J\b\u0010a\u001a\u00020\rH\u0016J\b\u0010b\u001a\u00020TH\u0002J\b\u0010c\u001a\u00020TH\u0002J\b\u0010d\u001a\u00020\rH\u0002J\b\u0010e\u001a\u00020TH\u0002J\b\u0010f\u001a\u00020TH\u0002J\b\u0010g\u001a\u00020TH\u0014J\b\u0010h\u001a\u00020TH\u0014J\b\u0010i\u001a\u00020TH\u0016J\b\u0010j\u001a\u00020TH\u0002J\b\u0010k\u001a\u00020TH\u0002J\b\u0010l\u001a\u00020TH\u0016J\u0010\u0010m\u001a\u00020T2\u0006\u0010n\u001a\u00020\rH\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001c\u0010'\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R\u001c\u00103\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001c\u00106\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001c\u00109\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R\u001c\u0010<\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R\u001c\u0010?\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\u000e\u0010B\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010E\u001a\u0004\u0018\u00010F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bG\u0010HR\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010M\u001a\u00020NX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006p"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/TTLargeLiveCardView;", "Landroid/widget/RelativeLayout;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coverHeight", "coverWidth", "enableClick", "", "enterFromMerge", "", "isViewValid", "liveFeedUrl", "livingAnimView", "Lcom/bytedance/android/livesdk/feed/ui/XiguaLivingTagView;", "getLivingAnimView", "()Lcom/bytedance/android/livesdk/feed/ui/XiguaLivingTagView;", "setLivingAnimView", "(Lcom/bytedance/android/livesdk/feed/ui/XiguaLivingTagView;)V", "livingFollowStatusTv", "Landroid/widget/TextView;", "getLivingFollowStatusTv", "()Landroid/widget/TextView;", "setLivingFollowStatusTv", "(Landroid/widget/TextView;)V", "livingMainAnimView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getLivingMainAnimView", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setLivingMainAnimView", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "livingMainBg", "getLivingMainBg", "setLivingMainBg", "livingMainStatusTv", "getLivingMainStatusTv", "setLivingMainStatusTv", "livingMainTagLayout", "Landroid/view/View;", "getLivingMainTagLayout", "()Landroid/view/View;", "setLivingMainTagLayout", "(Landroid/view/View;)V", "livingSecondaryAnimView", "getLivingSecondaryAnimView", "setLivingSecondaryAnimView", "livingSecondaryBg", "getLivingSecondaryBg", "setLivingSecondaryBg", "livingSecondaryStatusTv", "getLivingSecondaryStatusTv", "setLivingSecondaryStatusTv", "livingSecondaryTagLayout", "getLivingSecondaryTagLayout", "setLivingSecondaryTagLayout", "livingStatusLayout", "getLivingStatusLayout", "setLivingStatusLayout", "livingStatusTv", "getLivingStatusTv", "setLivingStatusTv", "previewStart", "previewStartTime", "", "previewView", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "getPreviewView", "()Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "previewView$delegate", "Lkotlin/Lazy;", "resizeCoverRunnable", "Ljava/lang/Runnable;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "bindRoom", "", "feedUrl", "liveCoverConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "dislikeClickListener", "Landroid/view/View$OnClickListener;", "roomJson", "params", "", "cancelAnim", "comparePullInfo", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "enablePreview", "enterRoom", "initView", "isPerspectiveRoom", "logLiveShow", "logPreviewDuration", "onAttachedToWindow", "onDetachedFromWindow", "onShow", "resizeCover", "startAnim", "startPreview", "stopPreview", "destroyPlayer", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TTLargeLiveCardView extends RelativeLayout implements ILiveCardView {
    public static final a b = new a(null);
    public Room a;
    private String c;
    private int d;
    private int e;
    private View f;
    private XiguaLivingTagView g;
    private TextView h;
    private TextView i;
    private View j;
    private HSImageView k;
    private HSImageView l;
    private TextView m;
    private View n;
    private HSImageView o;
    private HSImageView p;
    private TextView q;
    private final g r;
    private boolean s;
    private String t;
    private boolean u;
    private Runnable v;
    private boolean w;
    private long x;
    private HashMap y;

    public TTLargeLiveCardView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    private final IPreview getPreviewView() {
        return (IPreview) ZeusTransformUtils.preCheckCast(this.r.a(), IPreview.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.y == null) {
            this.y = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.y.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.y.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public boolean enablePreview() {
        return true;
    }

    public /* synthetic */ TTLargeLiveCardView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TTLargeLiveCardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.c = r4
            r4 = -1
            r2.d = r4
            r2.e = r4
            com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView$d r4 = new com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView$d
            r4.<init>(r3)
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.r = r3
            r3 = 1
            r2.s = r3
            java.lang.String r3 = "unknown"
            r2.t = r3
            com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView$e r3 = new com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView$e
            r3.<init>()
            java.lang.Class<java.lang.Runnable> r4 = java.lang.Runnable.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.v = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/TTLargeLiveCardView$Companion;", "", "()V", "LANDSCAPE_PERSPECTIVE_WINDOW_SCALE_FACTOR", "", "PERSPECTIVE_WINDOW_ASPECT_RATIO", "PORTRAIT_PERSPECTIVE_WINDOW_SCALE_FACTOR", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final Room getRoom() {
        Room room = this.a;
        if (room == null) {
            l.c("room");
        }
        return room;
    }

    public final void setRoom(Room room) {
        l.d(room, "<set-?>");
        this.a = room;
    }

    /* renamed from: getLivingStatusLayout, reason: from getter */
    public final View getF() {
        return this.f;
    }

    public final void setLivingStatusLayout(View view) {
        this.f = view;
    }

    /* renamed from: getLivingAnimView, reason: from getter */
    public final XiguaLivingTagView getG() {
        return this.g;
    }

    public final void setLivingAnimView(XiguaLivingTagView xiguaLivingTagView) {
        this.g = xiguaLivingTagView;
    }

    /* renamed from: getLivingStatusTv, reason: from getter */
    public final TextView getH() {
        return this.h;
    }

    public final void setLivingStatusTv(TextView textView) {
        this.h = textView;
    }

    /* renamed from: getLivingFollowStatusTv, reason: from getter */
    public final TextView getI() {
        return this.i;
    }

    public final void setLivingFollowStatusTv(TextView textView) {
        this.i = textView;
    }

    /* renamed from: getLivingMainTagLayout, reason: from getter */
    public final View getJ() {
        return this.j;
    }

    public final void setLivingMainTagLayout(View view) {
        this.j = view;
    }

    /* renamed from: getLivingMainAnimView, reason: from getter */
    public final HSImageView getK() {
        return this.k;
    }

    public final void setLivingMainAnimView(HSImageView hSImageView) {
        this.k = hSImageView;
    }

    /* renamed from: getLivingMainBg, reason: from getter */
    public final HSImageView getL() {
        return this.l;
    }

    public final void setLivingMainBg(HSImageView hSImageView) {
        this.l = hSImageView;
    }

    /* renamed from: getLivingMainStatusTv, reason: from getter */
    public final TextView getM() {
        return this.m;
    }

    public final void setLivingMainStatusTv(TextView textView) {
        this.m = textView;
    }

    /* renamed from: getLivingSecondaryTagLayout, reason: from getter */
    public final View getN() {
        return this.n;
    }

    public final void setLivingSecondaryTagLayout(View view) {
        this.n = view;
    }

    /* renamed from: getLivingSecondaryAnimView, reason: from getter */
    public final HSImageView getO() {
        return this.o;
    }

    public final void setLivingSecondaryAnimView(HSImageView hSImageView) {
        this.o = hSImageView;
    }

    /* renamed from: getLivingSecondaryBg, reason: from getter */
    public final HSImageView getP() {
        return this.p;
    }

    public final void setLivingSecondaryBg(HSImageView hSImageView) {
        this.p = hSImageView;
    }

    /* renamed from: getLivingSecondaryStatusTv, reason: from getter */
    public final TextView getQ() {
        return this.q;
    }

    public final void setLivingSecondaryStatusTv(TextView textView) {
        this.q = textView;
    }

    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<IPreview> {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context) {
            super(0);
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IPreview invoke() {
            return PreviewComponentProvider.a.a(this.a);
        }
    }

    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!TTLargeLiveCardView.this.u || ((HSImageView) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            TTLargeLiveCardView tTLargeLiveCardView = TTLargeLiveCardView.this;
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(tTLargeLiveCardView.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover_bg, "id", "iv_card_live_cover_bg")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_card_live_cover_bg");
            tTLargeLiveCardView.e = hSImageView.getMeasuredWidth();
            TTLargeLiveCardView tTLargeLiveCardView2 = TTLargeLiveCardView.this;
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(tTLargeLiveCardView2.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_card_live_cover");
            tTLargeLiveCardView2.d = hSImageView2.getMeasuredHeight();
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_card_live_cover");
            ViewGroup.LayoutParams layoutParams = hSImageView3.getLayoutParams();
            l.b(layoutParams, "iv_card_live_cover.layoutParams");
            layoutParams.width = TTLargeLiveCardView.this.d;
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "iv_card_live_cover");
            hSImageView4.setLayoutParams(layoutParams);
        }
    }

    private final void a() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_large_live_card_toutiao, "layout", "ttlive_view_large_live_card_toutiao"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.g = (XiguaLivingTagView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_live_status, "id", "iv_live_status")), XiguaLivingTagView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_live_status, "id", "tv_live_status")), TextView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow_status, "id", "follow_status")), TextView.class, "com.byted.broadcast.lite");
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.live_status_layout, "id", "live_status_layout"));
        this.j = findViewById(ZeusTransformUtils.mapRes(R.id.live_main_tag_layout, "id", "live_main_tag_layout"));
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_live_status_main, "id", "tv_live_status_main")), TextView.class, "com.byted.broadcast.lite");
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_live_status_main, "id", "iv_live_status_main")), HSImageView.class, "com.byted.broadcast.lite");
        this.l = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_status_main_bg, "id", "live_status_main_bg")), HSImageView.class, "com.byted.broadcast.lite");
        this.n = findViewById(ZeusTransformUtils.mapRes(R.id.live_secondary_tag_layout, "id", "live_secondary_tag_layout"));
        this.q = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_live_status_secondary, "id", "tv_live_status_secondary")), TextView.class, "com.byted.broadcast.lite");
        this.o = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_live_status_secondary, "id", "iv_live_status_secondary")), HSImageView.class, "com.byted.broadcast.lite");
        this.p = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_status_secondary_bg, "id", "live_status_secondary_bg")), HSImageView.class, "com.byted.broadcast.lite");
        ((FixedRatioRelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.card_live_cover_container, "id", "card_live_cover_container")), FixedRatioRelativeLayout.class, "com.byted.broadcast.lite")).setRatio(1.7777778f);
    }

    private final void b() {
        XiguaLivingTagView xiguaLivingTagView = this.g;
        if (xiguaLivingTagView != null) {
            xiguaLivingTagView.a();
        }
    }

    private final void c() {
        XiguaLivingTagView xiguaLivingTagView = this.g;
        if (xiguaLivingTagView != null) {
            xiguaLivingTagView.b();
        }
    }

    public final void a(Room room, String str, String str2, LiveCoverConfig liveCoverConfig, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(str, "feedUrl");
        this.c = str;
        bindRoom(room, str2, liveCoverConfig);
        if (onClickListener2 != null) {
            View a2 = a(ZeusTransformUtils.mapRes(R.id.dislike_view, "id", "dislike_view"));
            l.b(a2, "dislike_view");
            a2.setVisibility(0);
            a(ZeusTransformUtils.mapRes(R.id.dislike_view, "id", "dislike_view")).setOnClickListener(onClickListener2);
            return;
        }
        View a3 = a(ZeusTransformUtils.mapRes(R.id.dislike_view, "id", "dislike_view"));
        l.b(a3, "dislike_view");
        a3.setVisibility(8);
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
        FollowInfo followInfo;
        l.d(room, "room");
        d();
        this.a = room;
        if (enterFromMerge == null) {
            enterFromMerge = "unknown";
        }
        this.t = enterFromMerge;
        User owner = room.getOwner();
        if ((owner != null ? owner.getAvatarThumb() : null) != null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            User owner2 = room.getOwner();
            l.b(owner2, "room.owner");
            ImageModel avatarThumb = owner2.getAvatarThumb();
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_avatar");
            int width = hSImageView2.getWidth();
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_avatar");
            com.bytedance.android.livesdk.chatroom.utils.l.b(hSImageView, avatarThumb, width, hSImageView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_name");
        User owner3 = room.getOwner();
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner3 != null ? owner3.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        User owner4 = room.getOwner();
        if ((owner4 != null ? owner4.getFollowInfo() : null) != null) {
            User owner5 = room.getOwner();
            String a2 = ag.a((owner5 == null || (followInfo = owner5.getFollowInfo()) == null) ? 0L : followInfo.getFollowerCount());
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_fans_count, "id", "tv_fans_count")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_fans_count");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_cover_follower, "string", "ttlive_feed_cover_follower"), new Object[]{a2}), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_fans_count, "id", "tv_fans_count")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "tv_fans_count");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_cover_follower, "string", "ttlive_feed_cover_follower"), new Object[]{IHostAction.IBeautyValueChangeService.GENDER_MALE}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView4, "tv_card_title");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        if (room.getCover() == null) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover_bg, "id", "iv_card_live_cover_bg")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "iv_card_live_cover");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            hSImageView4.setBackground(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err")));
        } else {
            UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover_bg, "id", "iv_card_live_cover_bg")), HSImageView.class, "com.byted.broadcast.lite"), room.getCover(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.facebook.imagepipeline.j.a(3, 10), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite"), room.getCover());
        }
        if (ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_douyin_label, "id", "tv_douyin_label")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "tv_douyin_label");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView5, View.class, "com.byted.broadcast.lite"), ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getI());
        }
        if (room.contentLabel != null && (liveCoverConfig == null || liveCoverConfig.getEnableContentLabel())) {
            HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView5, "iv_content_label");
            hSImageView5.setVisibility(0);
            x.a(room.contentLabel).a((z.a) ZeusTransformUtils.preCheckCast(new b(), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite"));
        } else {
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite"), 8);
        }
        if (liveCoverConfig != null && ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_status_layout, "id", "live_status_layout")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "live_status_layout");
            if (ZeusTransformUtils.instanceOf(linearLayout.getBackground(), GradientDrawable.class)) {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_status_layout, "id", "live_status_layout")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout2, "live_status_layout");
                Drawable background = linearLayout2.getBackground();
                if (background == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                }
                GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
                if (((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getB() != null) {
                    gradientDrawable.setCornerRadius(((Number) ZeusTransformUtils.preCheckCast(r2, Number.class, "com.byted.broadcast.lite")).intValue());
                }
                Integer a3 = ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null) {
                    gradientDrawable.setColor(((Number) ZeusTransformUtils.preCheckCast(a3, Number.class, "com.byted.broadcast.lite")).intValue());
                }
            }
        }
        if (room.isMediaRoom()) {
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView6, "tv_card_title");
            User owner6 = room.getOwner();
            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner6 != null ? owner6.getRealNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_card_title, "id", "tv_card_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView7, "tv_card_title");
            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        CustomFontTextView customFontTextView = (CustomFontTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), CustomFontTextView.class, "com.byted.broadcast.lite");
        l.b(customFontTextView, "tv_audience_count");
        customFontTextView.setVisibility(0);
        String a4 = com.bytedance.android.livesdk.utils.u.a(room);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), CustomFontTextView.class, "com.byted.broadcast.lite");
        l.b(customFontTextView2, "tv_audience_count");
        customFontTextView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_cover_people, "string", "ttlive_feed_cover_people"), new Object[]{a4}), CharSequence.class, "com.byted.broadcast.lite"));
        View a5 = a(ZeusTransformUtils.mapRes(R.id.play_view, "id", "play_view"));
        l.b(a5, "play_view");
        ay.a(a5, true);
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/TTLargeLiveCardView$bindRoom$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements z.a {
        public void a(ImageModel imageModel) {
            l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
        }

        b() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            l.d(imageModel, "imageModel");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_content_label");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            l.b(layoutParams, "iv_content_label.layoutParams");
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_content_label");
            hSImageView2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TTLargeLiveCardView.this.e();
        }
    }

    private final void d() {
        StringBuilder sb = new StringBuilder();
        sb.append("resizeCover: ");
        sb.append("iv_card_live_cover_bg.width=");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover_bg, "id", "iv_card_live_cover_bg")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "iv_card_live_cover_bg");
        sb.append(hSImageView.getWidth());
        sb.append(", iv_card_live_cover_bg.height=");
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover_bg, "id", "iv_card_live_cover_bg")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "iv_card_live_cover_bg");
        sb.append(hSImageView2.getHeight());
        Log.e("zjl", sb.toString());
        if (this.d > 0) {
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_card_live_cover");
            int height = hSImageView3.getHeight();
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_card_live_cover, "id", "iv_card_live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "iv_card_live_cover");
            if (height == hSImageView4.getWidth()) {
                return;
            }
        }
        post(this.v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Bundle bundle = new Bundle();
        Room room = this.a;
        if (room == null) {
            l.c("room");
        }
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        Room room2 = this.a;
        if (room2 == null) {
            l.c("room");
        }
        bundle.putString("request_id", room2.getRequestId());
        bundle.putString("enter_from_merge", this.t);
        bundle.putString("enter_method", "live_card");
        Room room3 = this.a;
        if (room3 == null) {
            l.c("room");
        }
        bundle.putString("anchor_id", room3.getOwnerUserId());
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.c);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room4 = this.a;
        if (room4 == null) {
            l.c("room");
        }
        Bundle buildBundle = LiveRoomIntentBuilder.buildBundle(context, room4, "homepage_hot", bundle);
        if (buildBundle == null || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().action() == null) {
            return;
        }
        Room room5 = this.a;
        if (room5 == null) {
            l.c("room");
        }
        buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(room5));
        if (buildBundle.get("live.intent.extra.USER_ID") == null) {
            Room room6 = this.a;
            if (room6 == null) {
                l.c("room");
            }
            buildBundle.putString("live.intent.extra.USER_ID", room6.getOwnerUserId());
        }
        com.bytedance.android.livesdk.feed.log.b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        IHostAction action = TTLiveSDK.hostService().action();
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room7 = this.a;
        if (room7 == null) {
            l.c("room");
        }
        action.startLive(context2, room7.getId(), buildBundle);
    }

    public void onShow() {
        f();
    }

    private final void f() {
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.t);
        map.put("enter_method", "live_card");
        Room room = this.a;
        if (room == null) {
            l.c("room");
        }
        String ownerUserId = room.getOwnerUserId();
        if (ownerUserId == null) {
            ownerUserId = "";
        }
        map.put("anchor_id", ownerUserId);
        Room room2 = this.a;
        if (room2 == null) {
            l.c("room");
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId()));
        map.put("action_type", "click");
        Room room3 = this.a;
        if (room3 == null) {
            l.c("room");
        }
        String requestId = room3.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        Room room4 = this.a;
        if (room4 == null) {
            l.c("room");
        }
        String log_pb = room4.getLog_pb();
        map.put(DefaultLivePlayerActivity.LOG_PB, log_pb != null ? log_pb : "");
        Room room5 = this.a;
        if (room5 == null) {
            l.c("room");
        }
        if ((room5 != null ? room5.extra : null) != null) {
            Room room6 = this.a;
            if (room6 == null) {
                l.c("room");
            }
            if (room6 == null || (extraInfo2 = room6.extra) == null || extraInfo2.xiguaUid != 0) {
                Room room7 = this.a;
                if (room7 == null) {
                    l.c("room");
                }
                String valueOf = String.valueOf((room7 == null || (extraInfo = room7.extra) == null) ? null : Long.valueOf(extraInfo.xiguaUid));
                l.b(valueOf, "java.lang.String.valueOf(room?.extra?.xiguaUid)");
                map.put("xg_uid", valueOf);
            }
        }
        Room room8 = this.a;
        if (room8 == null) {
            l.c("room");
        }
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.a;
            if (room9 == null) {
                l.c("room");
            }
            String valueOf2 = String.valueOf((room9 != null ? Long.valueOf(room9.appId) : null).longValue());
            l.b(valueOf2, "java.lang.String.valueOf(room?.appId)");
            map.put("anchor_aid", valueOf2);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_show", map);
    }

    private final boolean g() {
        Room room = this.a;
        if (room == null) {
            l.c("room");
        }
        if (room.getMosaicStatus() == 0) {
            Room room2 = this.a;
            if (room2 == null) {
                l.c("room");
            }
            if (room2.isLiveTypeAudio()) {
                Room room3 = this.a;
                if (room3 == null) {
                    l.c("room");
                }
                if (room3.getStreamType() != LiveMode.AUDIO) {
                }
            }
            return true;
        }
        return false;
    }

    public void startPreview() {
        if (this.w || !g()) {
            return;
        }
        this.w = true;
        IPreview previewView = getPreviewView();
        if (previewView != null) {
            Room room = this.a;
            if (room == null) {
                l.c("room");
            }
            long id = room.getId();
            Room room2 = this.a;
            if (room2 == null) {
                l.c("room");
            }
            String ownerUserId = room2.getOwnerUserId();
            l.b(ownerUserId, "room.ownerUserId");
            Room room3 = this.a;
            if (room3 == null) {
                l.c("room");
            }
            previewView.a(id, ownerUserId, room3, (PreviewStatusListener) ZeusTransformUtils.preCheckCast(new f(), PreviewStatusListener.class, "com.byted.broadcast.lite"));
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
        l.b(frameLayout, "surface_container");
        frameLayout.setVisibility(4);
        ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
        IPreview previewView2 = getPreviewView();
        if (previewView2 == null) {
            throw new u("null cannot be cast to non-null type android.view.View");
        }
        frameLayout2.addView((View) ZeusTransformUtils.preCheckCast(previewView2, View.class, "com.byted.broadcast.lite"));
        IPreview previewView3 = getPreviewView();
        if (previewView3 != null) {
            previewView3.a();
        }
        View a2 = a(ZeusTransformUtils.mapRes(R.id.play_view, "id", "play_view"));
        l.b(a2, "play_view");
        ay.a(a2, false);
    }

    /* compiled from: TTLargeLiveCardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/TTLargeLiveCardView$startPreview$1", "Lcom/bytedance/android/livesdk/feed/openui/PreviewStatusListener;", "onPreviewStatusChange", "", "show", "", "onVideoSizeChange", "videoWidth", "", "videoHeight", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements PreviewStatusListener {
        f() {
        }

        @Override // com.bytedance.android.livesdk.feed.openui.PreviewStatusListener
        public void a(boolean z) {
            if (!z) {
                TTLargeLiveCardView.this.h();
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout, "surface_container");
                if (frameLayout.getVisibility() == 0) {
                    FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    l.b(frameLayout2, "surface_container");
                    frameLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            TTLargeLiveCardView.this.x = System.currentTimeMillis();
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout3, "surface_container");
            if (frameLayout3.getVisibility() != 0) {
                FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout4, "surface_container");
                frameLayout4.setVisibility(0);
                FrameLayout frameLayout5 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout5, "surface_container");
                frameLayout5.setAlpha(0.0f);
                ((FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite")).animate().alpha(1.0f).setDuration(100).start();
            }
        }

        @Override // com.bytedance.android.livesdk.feed.openui.PreviewStatusListener
        public void a(int i, int i2) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "surface_container");
            if (frameLayout.getVisibility() != 0) {
                FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout2, "surface_container");
                frameLayout2.setVisibility(0);
                FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout3, "surface_container");
                frameLayout3.setAlpha(0.0f);
                ((FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite")).animate().alpha(1.0f).setDuration(100).start();
            }
            FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(TTLargeLiveCardView.this.a(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout4, "surface_container");
            ViewGroup.LayoutParams layoutParams = frameLayout4.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            if (i > i2) {
                layoutParams.width = (int) (TTLargeLiveCardView.this.e * 0.75f);
                layoutParams.height = (int) (layoutParams.width / 1.7777778f);
            } else {
                layoutParams.height = (int) (TTLargeLiveCardView.this.d * 0.9166667f);
                layoutParams.width = (int) (TTLargeLiveCardView.this.d / 1.7777778f);
            }
        }
    }

    public void stopPreview(boolean destroyPlayer) {
        if (this.w) {
            this.w = false;
            View a2 = a(ZeusTransformUtils.mapRes(R.id.play_view, "id", "play_view"));
            l.b(a2, "play_view");
            ay.a(a2, true);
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
    public final void h() {
        if (this.x <= 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.x;
        com.bytedance.android.livesdk.feed.log.b a2 = com.bytedance.android.livesdk.feed.log.b.a();
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("enter_from_merge", this.t);
        nVarArr[1] = t.a("enter_method", "live_card");
        Room room = this.a;
        if (room == null) {
            l.c("room");
        }
        nVarArr[2] = t.a("anchor_id", room.getOwnerUserId());
        Room room2 = this.a;
        if (room2 == null) {
            l.c("room");
        }
        nVarArr[3] = t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId()));
        Room room3 = this.a;
        if (room3 == null) {
            l.c("room");
        }
        nVarArr[4] = t.a("request_id", room3.getRequestId());
        Room room4 = this.a;
        if (room4 == null) {
            l.c("room");
        }
        nVarArr[5] = t.a(DefaultLivePlayerActivity.LOG_PB, room4.getLog_pb());
        nVarArr[6] = t.a("action_type", "click");
        nVarArr[7] = t.a("duration", String.valueOf(currentTimeMillis));
        a2.a("livesdk_live_window_duration_v2", ak.a(nVarArr));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        this.u = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
        this.u = false;
        removeCallbacks(this.v);
        this.v = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }
}
