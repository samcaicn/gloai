package com.bytedance.android.livesdk.chatroom.miniapp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.broadcast.StampInfo;
import com.bytedance.android.livesdkapi.broadcast.StampInfoExtra;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerMiniAppCard.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0001,B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u001a\u0010&\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ\u0010\u0010(\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\u0012J\u001c\u0010*\u001a\u00020#2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u001c\u0010+\u001a\u00020#2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001aR\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u000f*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u000f*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n \u000f*\u0004\u0018\u00010!0!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/LivePlayerMiniAppCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adParams", "", "", "", "bottomLayout", "Landroid/view/View;", "kotlin.jvm.PlatformType", "cardView", "closeClickListener", "Landroid/view/View$OnClickListener;", "closeIcon", "desc", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", "liveParams", "logParams", "", "name", "needLoadWhenCustomCoverNull", "", "snapShotBottomBg", "snapShotBottomBg2", "snapshowImageView", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveRoundImageView;", "bindCard", "", "cardModel", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "setAdParams", "params", "setCloseClickListener", "closeListener", "setLiveParams", "setLogParams", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerMiniAppCard extends FrameLayout {
    public static final a a = new a(null);
    private final View b;
    private final TextView c;
    private final TextView d;
    private final View e;
    private final LiveRoundImageView f;
    private final View g;
    private final View h;
    private final View i;
    private final ImageView j;
    private View.OnClickListener k;
    private Map<String, String> l;
    private Map<String, String> m;
    private Map<String, ? extends Object> n;
    private boolean o;

    /* compiled from: LivePlayerMiniAppCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Bitmap> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                LiveRoundImageView liveRoundImageView = LivePlayerMiniAppCard.this.f;
                l.b(liveRoundImageView, "snapshowImageView");
                if (liveRoundImageView.getWidth() > 0) {
                    View view = LivePlayerMiniAppCard.this.g;
                    l.b(view, "snapShotBottomBg");
                    view.setVisibility(((double) bitmap.getHeight()) > ((double) bitmap.getWidth()) * 1.2d ? 0 : 8);
                    View view2 = LivePlayerMiniAppCard.this.h;
                    l.b(view2, "snapShotBottomBg2");
                    view2.setVisibility(((double) bitmap.getHeight()) <= ((double) bitmap.getWidth()) * 1.2d ? 8 : 0);
                    LiveRoundImageView liveRoundImageView2 = LivePlayerMiniAppCard.this.f;
                    l.b(liveRoundImageView2, "snapshowImageView");
                    liveRoundImageView2.setScaleType(ImageView.ScaleType.MATRIX);
                    Matrix matrix = new Matrix();
                    l.b(LivePlayerMiniAppCard.this.f, "snapshowImageView");
                    float width = (r3.getWidth() * 1.0f) / bitmap.getWidth();
                    matrix.postScale(width, width, 0.0f, 0.0f);
                    LiveRoundImageView liveRoundImageView3 = LivePlayerMiniAppCard.this.f;
                    l.b(liveRoundImageView3, "snapshowImageView");
                    liveRoundImageView3.setImageMatrix(matrix);
                }
            }
            LivePlayerMiniAppCard.this.f.setImageBitmap(bitmap);
        }
    }

    public /* synthetic */ LivePlayerMiniAppCard(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerMiniAppCard(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4, r5, r6)
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r5 = com.byted.broadcast.lite.R.layout.ttlive_ad_miniapp_card
            java.lang.String r6 = "layout"
            java.lang.String r0 = "ttlive_ad_miniapp_card"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r0)
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r6, r1)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0 = 1
            android.view.View r4 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r4, r5, r6, r0, r1)
            r3.b = r4
            int r5 = com.byted.broadcast.lite.R.id.ttlive_ad_miniapp_card_name
            java.lang.String r6 = "id"
            java.lang.String r2 = "ttlive_ad_miniapp_card_name"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r3.c = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_ad_miniapp_card_desc
            java.lang.String r2 = "ttlive_ad_miniapp_card_desc"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r3.d = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_ad_miniapp_card_close
            java.lang.String r2 = "ttlive_ad_miniapp_card_close"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            r3.e = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_ad_miniapp_card_snapshot
            java.lang.String r2 = "ttlive_ad_miniapp_card_snapshot"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView> r2 = com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView r5 = (com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView) r5
            r3.f = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_snapshot_bottom_bg
            java.lang.String r2 = "ttlive_snapshot_bottom_bg"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            r3.g = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_snapshot_bottom_bg_2
            java.lang.String r2 = "ttlive_snapshot_bottom_bg_2"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            r3.h = r5
            int r5 = com.byted.broadcast.lite.R.id.bottom_layout
            java.lang.String r2 = "bottom_layout"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r5 = r4.findViewById(r5)
            r3.i = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_ad_miniapp_card_icon
            java.lang.String r2 = "ttlive_ad_miniapp_card_icon"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r2)
            android.view.View r4 = r4.findViewById(r5)
            java.lang.Class<android.widget.ImageView> r5 = android.widget.ImageView.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r3.j = r4
            r3.o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.miniapp.LivePlayerMiniAppCard.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void setCloseClickListener(View.OnClickListener closeListener) {
        this.k = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(closeListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public final void setLiveParams(Map<String, String> params) {
        this.l = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
    }

    public final void setAdParams(Map<String, ? extends Object> params) {
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(map, "params");
        this.n = map;
    }

    public final void setLogParams(Map<String, String> params) {
        this.m = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
    }

    public final void a(StampInfo stampInfo) {
        StampInfoExtra extra;
        String description;
        String title;
        if (stampInfo != null && (title = stampInfo.getTitle()) != null) {
            TextView textView = this.c;
            l.b(textView, "name");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (stampInfo != null && (description = stampInfo.getDescription()) != null) {
            TextView textView2 = this.d;
            l.b(textView2, "desc");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(description, CharSequence.class, "com.byted.broadcast.lite"));
        }
        h.a().a("livesdk_mp_explain_card_show", this.m, new Object[]{s.class});
        Map<String, String> map = this.m;
        if (map != null) {
            map.put("_param_for_special", "micro_app");
            map.put("scene", "023010");
            map.put("launch_from", "live");
            map.put("location", "in_live_card");
        }
        h.a().a("livesdk_mp_show", false, map, new Object[0]);
        ImageModel imageModel = (stampInfo == null || (extra = stampInfo.getExtra()) == null) ? null : extra.customized_cover;
        if (this.o && imageModel == null) {
            this.o = false;
            imageModel = stampInfo != null ? stampInfo.getThumbnail() : null;
        }
        if (imageModel != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.j, stampInfo != null ? stampInfo.getIcon() : null);
        UIUtils.expandClickRegion(this.e, (int) ay.a(10), (int) ay.a(10), (int) ay.a(10), (int) ay.a(10));
        this.e.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LivePlayerMiniAppCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = LivePlayerMiniAppCard.this.k;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* compiled from: LivePlayerMiniAppCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/LivePlayerMiniAppCard$Companion;", "", "()V", "COVER_CHANGE_NO", "", "COVER_CHANGE_YES", "MINIAPP_TIPS", "REVIEW_STATUS_PASS", "", "REVIEW_STATUS_REJECT", "REVIEW_STATUS_UNKNOWN", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
