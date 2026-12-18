package com.bytedance.android.live.textmessage.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.text.style.ImageSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: AudioTextMessageViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 h2\u00020\u0001:\u0001hB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010<\u001a\u00020=H\u0016J&\u0010>\u001a\u00020=2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010@\u001a\u00020\b2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\b\u0010C\u001a\u00020=H\u0016J(\u0010D\u001a\u00020=2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IH\u0002J(\u0010K\u001a\u00020=2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IH\u0002J(\u0010L\u001a\u00020=2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IH\u0002J \u0010M\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010N2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J\b\u0010Q\u001a\u00020\bH\u0002J<\u0010R\u001a\u00020=2\u0006\u0010S\u001a\u00020O2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0X2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0NH\u0002J\u0010\u0010[\u001a\u00020=2\u0006\u0010?\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020=2\u0006\u0010?\u001a\u00020\\H\u0002J\u0010\u0010^\u001a\u00020=2\u0006\u0010?\u001a\u00020\\H\u0002J\b\u0010_\u001a\u00020=H\u0002J\b\u0010`\u001a\u00020=H\u0002J\u0012\u0010a\u001a\u00020b2\b\u0010?\u001a\u0004\u0018\u00010cH\u0002J\u0016\u0010d\u001a\u00020=2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020e0NH\u0002J$\u0010f\u001a\u00020=2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0X2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020e0NH\u0002J$\u0010g\u001a\u00020=2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0X2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0NH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0010*\u0004\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u0010*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n \u0010*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n \u0010*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n \u0010*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b+\u0010'R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b3\u0010'R\u0010\u00105\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00106\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010)\u001a\u0004\b8\u00109R\u0016\u0010;\u001a\n \u0010*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/AudioTextMessageViewHolder;", "Lcom/bytedance/android/live/textmessage/viewholder/MessageViewHolder;", "itemView", "Landroid/view/View;", "roomGetter", "Lcom/bytedance/android/live/textmessage/listener/RoomGetter;", "(Landroid/view/View;Lcom/bytedance/android/live/textmessage/listener/RoomGetter;)V", "audioCommentStatusWidth", "", "audioCommentWidthLong", "audioCommentWidthMid", "audioCommentWidthShort", "audioSendStatusWidth", "", "audioView", "Lcom/airbnb/lottie/LottieAnimationView;", "kotlin.jvm.PlatformType", "audioWaveAndTimeWidth", "audioWaveViewWidthLong", "audioWaveViewWidthMid", "audioWaveViewWidthShort", "badgeSpannable", "Landroid/text/Spannable;", "badgeWidth", "bindMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentView", "Lcom/bytedance/android/live/textmessage/ui/NoMoreSpaceTextView;", "durationView", "failView", "Landroid/widget/ImageView;", "mEventSubscribe", "Lio/reactivex/disposables/Disposable;", "nameView", "onAudioClickListener", "Landroid/view/View$OnClickListener;", "getOnAudioClickListener", "()Landroid/view/View$OnClickListener;", "onAudioClickListener$delegate", "Lkotlin/Lazy;", "onFailureClickListener", "getOnFailureClickListener", "onFailureClickListener$delegate", "onLongClickListener", "Landroid/view/View$OnLongClickListener;", "getOnLongClickListener", "()Landroid/view/View$OnLongClickListener;", "onLongClickListener$delegate", "onNameClickListener", "getOnNameClickListener", "onNameClickListener$delegate", "originSpannable", "rotateAnimation", "Landroid/view/animation/RotateAnimation;", "getRotateAnimation", "()Landroid/view/animation/RotateAnimation;", "rotateAnimation$delegate", "sendingView", "attachToWindow", "", "bind", "message", "position", "textConfig", "Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig;", "detachFromWindow", "drawFansGroupBadge", "content", "", "paintColor", "bitmap", "Landroid/graphics/Bitmap;", "bmpCopy", "drawFraternityBadge", "drawNearbyBadge", "filterInValidImageType", "", "Lcom/bytedance/android/live/base/model/ImageModel;", "list", "getDefaultBackgroundResId", "handleGifDrawable", "model", "gifDrawable", "Landroid/graphics/drawable/Drawable;", "index", "badgeSpans", "Landroid/util/SparseArray;", "Landroid/text/style/ImageSpan;", "allBadges", "loadBadgeAndBackground", "Lcom/bytedance/android/live/textmessage/model/AudioChatTextMessage;", "loadBadgesV1", "loadBadgesV2", "measureNameWidth", "observeContainerChange", "showFansClubLabel", "", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "startLoadBadgesImage", "Lcom/bytedance/android/livesdkapi/depend/model/TextImageModel;", "updateTextIfAllBadgesLoaded", "updateTextIfBadgeLoaded", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.l.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioTextMessageViewHolder extends com.bytedance.android.live.textmessage.viewholder.c {
    private static final Paint D;
    private static Paint E;
    private static Paint F;
    private static float G;
    public static final a a = new a(null);
    private Spannable A;
    private Disposable B;
    private final com.bytedance.android.live.textmessage.f.a C;
    private final kotlin.g c;
    private final kotlin.g d;
    private final kotlin.g e;
    private final kotlin.g f;
    private final kotlin.g g;
    private com.bytedance.android.livesdk.chatroom.textmessage.b<?> h;
    private float i;
    private float j;
    private float k;
    private final ConstraintLayout l;
    private final NoMoreSpaceTextView m;
    private final LottieAnimationView n;
    private final NoMoreSpaceTextView o;
    private final NoMoreSpaceTextView p;
    private final ImageView q;
    private final ImageView r;
    private final int s;
    private final int t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private Spannable z;

    /* JADX INFO: Access modifiers changed from: private */
    public final RotateAnimation d() {
        return (RotateAnimation) ZeusTransformUtils.preCheckCast(this.c.a(), RotateAnimation.class, "com.byted.broadcast.lite");
    }

    private final View.OnClickListener e() {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(this.d.a(), View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final View.OnClickListener f() {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(this.e.a(), View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final View.OnClickListener g() {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(this.f.a(), View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final View.OnLongClickListener h() {
        return (View.OnLongClickListener) ZeusTransformUtils.preCheckCast(this.g.a(), View.OnLongClickListener.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/textmessage/event/TextMessageContainerSizeChangeEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<com.bytedance.android.live.textmessage.b.b> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.textmessage.b.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.textmessage.b.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.textmessage.b.b bVar) {
            AudioTextMessageViewHolder.this.j();
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/AudioTextMessageViewHolder$Companion;", "", "()V", "BADGE_SIZE_BASED_DENSITY", "", "FANS_GROUP_FONT_SCALE", "FRATERNITY_FONT_SCALE", "FRATERNITY_POSITION_WEIGHT_X", "FRATERNITY_POSITION_WEIGHT_Y", "XT_FANS_GROUP_MARGIN_LEFT", "", "sBadgeScale", "sFansGroupPaint", "Landroid/graphics/Paint;", "sFraternityPaint", "sNearbyPaint", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioTextMessageViewHolder(View view, com.bytedance.android.live.textmessage.f.a aVar) {
        super(view);
        com.bytedance.android.live.textmessage.f.a aVar2 = (com.bytedance.android.live.textmessage.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.textmessage.f.a_.class, "com.byted.broadcast.lite");
        l.d(view, "itemView");
        l.d(aVar2, "roomGetter");
        this.C = aVar2;
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, "com.byted.broadcast.lite"));
        this.d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));
        this.f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
        this.g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
        this.l = (ConstraintLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioContainer, "id", "audioContainer")), ConstraintLayout.class, "com.byted.broadcast.lite");
        NoMoreSpaceTextView noMoreSpaceTextView = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        this.m = noMoreSpaceTextView;
        this.n = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioPlay, "id", "audioPlay")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.o = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioDuration, "id", "audioDuration")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        this.p = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioContent, "id", "audioContent")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        this.q = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioSending, "id", "audioSending")), ImageView.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audioFail, "id", "audioFail")), ImageView.class, "com.byted.broadcast.lite");
        imageView.setOnClickListener(g());
        this.r = imageView;
        if (G <= 0) {
            Resources resources = ZeusTransformUtils.getResources(view, "com.byted.broadcast.lite");
            l.b(resources, "itemView.resources");
            G = resources.getDisplayMetrics().density / 3.0f;
        }
        l.b(noMoreSpaceTextView, "nameView");
        noMoreSpaceTextView.setMovementMethod((MovementMethod) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.textmessage.ui.a.a(), MovementMethod.class, "com.byted.broadcast.lite"));
        this.u = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f);
        this.t = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 45.0f);
        this.s = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 65.0f);
        this.x = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 55.0f);
        this.w = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 68.0f);
        this.v = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 98.0f);
        this.y = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f);
    }

    public static final /* synthetic */ void a(AudioTextMessageViewHolder audioTextMessageViewHolder, SparseArray sparseArray, List list) {
        audioTextMessageViewHolder.a(sparseArray, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    static {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        D = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        E = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        F = paint3;
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/animation/RotateAnimation;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends m implements Function0<RotateAnimation> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RotateAnimation invoke() {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(2000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
            return rotateAnimation;
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View$OnClickListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function0<View.OnClickListener> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View.OnClickListener invoke() {
            return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.l.b.i.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l.d(view, v.a);
                    Object tag = AudioTextMessageViewHolder.this.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
                    if (ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class)) {
                        ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).d();
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View$OnClickListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<View.OnClickListener> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View.OnClickListener invoke() {
            return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.l.b.f.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l.d(view, v.a);
                    Object tag = AudioTextMessageViewHolder.this.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
                    if (ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class)) {
                        ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t_();
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View$OnClickListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<View.OnClickListener> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View.OnClickListener invoke() {
            return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.l.b.g.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Object tag = AudioTextMessageViewHolder.this.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
                    if (ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class)) {
                        ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).u_();
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View$OnLongClickListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function0<View.OnLongClickListener> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View.OnLongClickListener invoke() {
            return (View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new View.OnLongClickListener() { // from class: com.bytedance.android.live.textmessage.l.b.h.1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    l.d(view, v.a);
                    Object tag = AudioTextMessageViewHolder.this.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
                    if (ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class)) {
                        return ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    }
                    return false;
                }
            }, View.OnLongClickListener.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar, int i2, TextConfig textConfig) {
        l.d(bVar, "message");
        this.i = 0.0f;
        this.h = bVar;
        this.l.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"), bVar);
        this.m.setOnClickListener(e());
        this.m.setOnLongClickListener(h());
        this.n.setOnClickListener(f());
        this.o.setOnClickListener(f());
        this.z = bVar.f();
        if (AppConstants.IS_I18N && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && Build.VERSION.SDK_INT >= 17) {
            NoMoreSpaceTextView noMoreSpaceTextView = this.m;
            l.b(noMoreSpaceTextView, "nameView");
            noMoreSpaceTextView.setTextDirection(2);
        }
        if (this.z == null) {
            return;
        }
        NoMoreSpaceTextView noMoreSpaceTextView2 = this.m;
        l.b(noMoreSpaceTextView2, "nameView");
        noMoreSpaceTextView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.z, CharSequence.class, "com.byted.broadcast.lite"));
        if (ZeusTransformUtils.instanceOf(this.m, NoMoreSpaceTextView.class)) {
            this.m.setAlwaysInvalidate(false);
        }
        this.j = 0.0f;
        long j2 = 1000;
        long v_ = ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).v_() < j2 ? 1L : ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).v_() / j2;
        long j3 = 5;
        if (1 <= v_ && j3 >= v_) {
            LottieAnimationView lottieAnimationView = this.n;
            lottieAnimationView.setAnimation("audio_comment/comment_short.json");
            lottieAnimationView.getLayoutParams().width = this.u;
            this.j += this.x;
        } else {
            long j4 = 10;
            if (6 <= v_ && j4 >= v_) {
                LottieAnimationView lottieAnimationView2 = this.n;
                lottieAnimationView2.setAnimation("audio_comment/comment_mid.json");
                lottieAnimationView2.getLayoutParams().width = this.t;
                this.j += this.w;
            } else {
                LottieAnimationView lottieAnimationView3 = this.n;
                lottieAnimationView3.setAnimation("audio_comment/comment_long.json");
                lottieAnimationView3.getLayoutParams().width = this.s;
                this.j += this.v;
            }
        }
        int j5 = ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).j();
        if (j5 == 0) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), 8);
            ImageView imageView = this.q;
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"), 8);
            imageView.clearAnimation();
            this.k = 0.0f;
        } else if (j5 == 1) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.q, View.class, "com.byted.broadcast.lite"), 8);
            this.k = this.y;
        } else if (j5 == 2) {
            ImageView imageView2 = this.q;
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"), 0);
            imageView2.post((Runnable) ZeusTransformUtils.preCheckCast(new b(imageView2, this), Runnable.class, "com.byted.broadcast.lite"));
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), 8);
            this.k = this.y;
        }
        a((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite"));
        NoMoreSpaceTextView noMoreSpaceTextView3 = this.m;
        if (!MessageStyleFormatter.e()) {
            noMoreSpaceTextView3 = null;
        }
        if (noMoreSpaceTextView3 != null) {
            noMoreSpaceTextView3.setTextSize(0, MessageStyleFormatter.b(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).z()));
            noMoreSpaceTextView3.setTypeface(Typeface.defaultFromStyle(MessageStyleFormatter.d()));
            Rect c2 = MessageStyleFormatter.c();
            this.m.setPadding(an.a(c2.left), an.a(c2.top), an.a(c2.right), an.a(c2.bottom));
        }
        NoMoreSpaceTextView noMoreSpaceTextView4 = this.o;
        l.b(noMoreSpaceTextView4, "durationView");
        StringBuilder sb = new StringBuilder();
        sb.append(v_);
        sb.append('\"');
        noMoreSpaceTextView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        int k = ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).k();
        if (k == 0) {
            NoMoreSpaceTextView noMoreSpaceTextView5 = this.o;
            l.b(noMoreSpaceTextView5, "durationView");
            noMoreSpaceTextView5.setAlpha(1.0f);
            LottieAnimationView lottieAnimationView4 = this.n;
            lottieAnimationView4.setAlpha(1.0f);
            lottieAnimationView4.pauseAnimation();
        } else if (k == 1) {
            NoMoreSpaceTextView noMoreSpaceTextView6 = this.o;
            l.b(noMoreSpaceTextView6, "durationView");
            noMoreSpaceTextView6.setAlpha(0.7f);
            LottieAnimationView lottieAnimationView5 = this.n;
            lottieAnimationView5.setAlpha(0.7f);
            lottieAnimationView5.pauseAnimation();
        } else if (k == 2) {
            NoMoreSpaceTextView noMoreSpaceTextView7 = this.o;
            l.b(noMoreSpaceTextView7, "durationView");
            noMoreSpaceTextView7.setAlpha(0.7f);
            LottieAnimationView lottieAnimationView6 = this.n;
            lottieAnimationView6.setAlpha(0.7f);
            lottieAnimationView6.playAnimation();
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).i(), CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.p, View.class, "com.byted.broadcast.lite"), 8);
        } else {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.p, View.class, "com.byted.broadcast.lite"), 0);
            NoMoreSpaceTextView noMoreSpaceTextView8 = this.p;
            l.b(noMoreSpaceTextView8, "contentView");
            noMoreSpaceTextView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).i(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (textConfig != null) {
            NoMoreSpaceTextView noMoreSpaceTextView9 = this.m;
            l.b(noMoreSpaceTextView9, "nameView");
            textConfig.a((TextView) ZeusTransformUtils.preCheckCast(noMoreSpaceTextView9, TextView.class, "com.byted.broadcast.lite"));
            NoMoreSpaceTextView noMoreSpaceTextView10 = this.p;
            l.b(noMoreSpaceTextView10, "contentView");
            textConfig.a((TextView) ZeusTransformUtils.preCheckCast(noMoreSpaceTextView10, TextView.class, "com.byted.broadcast.lite"));
            NoMoreSpaceTextView noMoreSpaceTextView11 = this.o;
            l.b(noMoreSpaceTextView11, "durationView");
            textConfig.a((TextView) ZeusTransformUtils.preCheckCast(noMoreSpaceTextView11, TextView.class, "com.byted.broadcast.lite"));
        }
        j();
        i();
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/textmessage/viewholder/AudioTextMessageViewHolder$bind$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ ImageView a;
        final /* synthetic */ AudioTextMessageViewHolder b;

        b(ImageView imageView, AudioTextMessageViewHolder audioTextMessageViewHolder) {
            this.a = imageView;
            this.b = audioTextMessageViewHolder;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.startAnimation((Animation) ZeusTransformUtils.preCheckCast(this.b.d(), Animation.class, "com.byted.broadcast.lite"));
        }
    }

    private final void i() {
        Disposable disposable = this.B;
        if (disposable != null) {
            disposable.dispose();
        }
        this.B = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.textmessage.b.b.class).subscribeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a() {
        com.bytedance.android.livesdk.message.model.d dVar;
        com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar = this.h;
        if (!ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class)) {
            bVar = null;
        }
        AudioChatTextMessage audioChatTextMessage = (AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite");
        if (audioChatTextMessage != null && (dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")) != null) {
            if ((dVar.g == 2 ? dVar : null) != null) {
                this.n.playAnimation();
            }
        }
        j();
        i();
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void b() {
        com.bytedance.android.livesdk.message.model.d dVar;
        com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar = this.h;
        if (!ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class)) {
            bVar = null;
        }
        AudioChatTextMessage audioChatTextMessage = (AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite");
        if (audioChatTextMessage != null && (dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")) != null) {
            if ((dVar.g == 2 ? dVar : null) != null) {
                this.n.pauseAnimation();
            }
        }
        Disposable disposable = this.B;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        RecyclerView recyclerView;
        Spannable spannable = this.z;
        if (spannable == null || !ZeusTransformUtils.instanceOf(spannable, SpannableString.class)) {
            return;
        }
        WeakReference<RecyclerView> weakReference = this.b;
        float width = ((weakReference == null || (recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(weakReference.get(), RecyclerView.class, "com.byted.broadcast.lite")) == null) ? -1.0f : recyclerView.getWidth()) - this.k;
        if (width < 0) {
            return;
        }
        NoMoreSpaceTextView noMoreSpaceTextView = this.m;
        l.b(noMoreSpaceTextView, "nameView");
        TextPaint paint = noMoreSpaceTextView.getPaint();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.z, CharSequence.class, "com.byted.broadcast.lite");
        Spannable spannable2 = this.z;
        if (spannable2 == null) {
            throw new u("null cannot be cast to non-null type android.text.SpannableString");
        }
        float measureText = paint.measureText(charSequence, 0, ((SpannableString) ZeusTransformUtils.preCheckCast(spannable2, SpannableString.class, "com.byted.broadcast.lite")).length());
        l.b(this.m, "nameView");
        float paddingLeft = measureText + r5.getPaddingLeft();
        l.b(this.m, "nameView");
        float paddingRight = paddingLeft + r5.getPaddingRight();
        LottieAnimationView lottieAnimationView = this.n;
        l.b(lottieAnimationView, "audioView");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(lottieAnimationView.getLayoutParams());
        ConstraintLayout constraintLayout = this.l;
        l.b(constraintLayout, "containerView");
        int i2 = (int) width;
        constraintLayout.setMaxWidth(i2);
        NoMoreSpaceTextView noMoreSpaceTextView2 = this.m;
        l.b(noMoreSpaceTextView2, "nameView");
        if (noMoreSpaceTextView2.getMaxWidth() != i2) {
            NoMoreSpaceTextView noMoreSpaceTextView3 = this.m;
            l.b(noMoreSpaceTextView3, "nameView");
            noMoreSpaceTextView3.setMaxWidth(i2);
            this.m.requestLayout();
        }
        NoMoreSpaceTextView noMoreSpaceTextView4 = this.p;
        l.b(noMoreSpaceTextView4, "contentView");
        noMoreSpaceTextView4.setMaxWidth(i2);
        if (this.i + paddingRight + this.j > width) {
            layoutParams.bottomToBottom = -1;
            layoutParams.topToTop = -1;
            layoutParams.leftToRight = -1;
            NoMoreSpaceTextView noMoreSpaceTextView5 = this.m;
            l.b(noMoreSpaceTextView5, "nameView");
            layoutParams.topToBottom = noMoreSpaceTextView5.getId();
            ConstraintLayout constraintLayout2 = this.l;
            l.b(constraintLayout2, "containerView");
            layoutParams.leftToLeft = constraintLayout2.getId();
            View view = this.itemView;
            l.b(view, "itemView");
            layoutParams.leftMargin = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f);
        } else {
            NoMoreSpaceTextView noMoreSpaceTextView6 = this.m;
            l.b(noMoreSpaceTextView6, "nameView");
            layoutParams.bottomToBottom = noMoreSpaceTextView6.getId();
            NoMoreSpaceTextView noMoreSpaceTextView7 = this.m;
            l.b(noMoreSpaceTextView7, "nameView");
            layoutParams.topToTop = noMoreSpaceTextView7.getId();
            NoMoreSpaceTextView noMoreSpaceTextView8 = this.m;
            l.b(noMoreSpaceTextView8, "nameView");
            layoutParams.leftToRight = noMoreSpaceTextView8.getId();
            layoutParams.topToBottom = -1;
            layoutParams.leftToLeft = -1;
            layoutParams.leftMargin = 0;
        }
        LottieAnimationView lottieAnimationView2 = this.n;
        l.b(lottieAnimationView2, "audioView");
        lottieAnimationView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    private final void a(AudioChatTextMessage audioChatTextMessage) {
        List urls;
        this.l.setBackgroundResource(k());
        ImageModel imageModel = ((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).i;
        if (imageModel != null && (urls = imageModel.getUrls()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            ImageModel imageModel2 = ((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).i;
            com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
            l.b(dVar, "message.message");
            ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).loadNinePatchDrawable(imageModel2, (View) ZeusTransformUtils.preCheckCast(this.l, View.class, "com.byted.broadcast.lite"), com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), (Runnable) ZeusTransformUtils.preCheckCast(new c(dVar.getMessageId(), this, audioChatTextMessage), Runnable.class, "com.byted.broadcast.lite"));
        } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(audioChatTextMessage.m(), CharSequence.class, "com.byted.broadcast.lite"))) {
            this.l.setBackgroundResource(k());
            try {
                ConstraintLayout constraintLayout = this.l;
                l.b(constraintLayout, "containerView");
                Drawable background = constraintLayout.getBackground();
                if (background == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                }
                ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(audioChatTextMessage.m()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Object tag = this.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_data_source, "id", "ttlive_tag_data_source"));
        if (tag != null) {
            if (tag != null) {
                Iterator it = ((List) ZeusTransformUtils.preCheckCast(tag, List.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    com.facebook.b.c cVar = (com.facebook.b.c) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.b.c.class, "com.byted.broadcast.lite");
                    if (!cVar.a()) {
                        cVar.h();
                    }
                }
            } else {
                throw new u("null cannot be cast to non-null type kotlin.collections.List<com.facebook.datasource.DataSource<*>>");
            }
        }
        this.l.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_data_source, "id", "ttlive_tag_data_source"), (Object) null);
        b(audioChatTextMessage);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/textmessage/viewholder/AudioTextMessageViewHolder$loadBadgeAndBackground$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ AudioTextMessageViewHolder b;
        final /* synthetic */ AudioChatTextMessage c;

        c(long j, AudioTextMessageViewHolder audioTextMessageViewHolder, AudioChatTextMessage audioChatTextMessage) {
            this.a = j;
            this.b = audioTextMessageViewHolder;
            this.c = audioChatTextMessage;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object tag = this.b.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
            if (!ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class)) {
                tag = null;
            }
            if (tag != null) {
                if (tag != null) {
                    com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                    if ((dVar != null && (dVar.getMessageId() > this.a ? 1 : (dVar.getMessageId() == this.a ? 0 : -1)) == 0 ? tag : null) != null) {
                        this.b.l.setBackgroundResource(this.b.k());
                        return;
                    }
                    return;
                }
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.textmessage.model.AudioChatTextMessage");
            }
        }
    }

    private final void b(AudioChatTextMessage audioChatTextMessage) {
        int i2;
        int i3;
        AudioTextMessageViewHolder audioTextMessageViewHolder = this;
        if (audioChatTextMessage.t() == null || audioChatTextMessage.c() == null) {
            return;
        }
        User c2 = audioChatTextMessage.c();
        ImageSpan imageSpan = null;
        List<? extends ImageModel> badgeImageList = c2 != null ? c2.getBadgeImageList() : null;
        if (audioTextMessageViewHolder.C.get() != null) {
            Room room = audioTextMessageViewHolder.C.get();
            l.b(room, "roomGetter.get()");
            if (room.isMediaRoom()) {
                badgeImageList = s.a();
            }
        }
        List<? extends ImageModel> list = badgeImageList;
        audioTextMessageViewHolder.a(list);
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(audioChatTextMessage.t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
        l.b(dVar, "message.message");
        long messageId = dVar.getMessageId();
        SparseArray<ImageSpan> sparseArray = new SparseArray<>();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).size();
        int i4 = 0;
        while (i4 < size) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(list.get(i4), ImageModel.class, "com.byted.broadcast.lite");
            if (imageModel != null) {
                if (imageModel.isAnimated()) {
                    try {
                        Drawable a2 = com.bytedance.android.livesdk.chatroom.utils.i.a().a(imageModel.getUri());
                        if (a2 == null) {
                            a2 = com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel, true);
                            com.bytedance.android.livesdk.chatroom.utils.i.a().a(imageModel.getUri(), a2);
                        }
                        Drawable drawable = a2;
                        if (drawable != null && imageModel.getWidth() > 0 && imageModel.getHeight() > 0) {
                            a(imageModel, drawable, i4, sparseArray, list);
                        } else {
                            sparseArray.put(i4, imageSpan);
                            audioTextMessageViewHolder.a(sparseArray, list);
                        }
                    } catch (Exception e2) {
                        sparseArray.put(i4, imageSpan);
                        audioTextMessageViewHolder.a(sparseArray, list);
                        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                        map.put("event_name", "message gif badge load error");
                        map.put("error_msg", e2.getMessage());
                        com.bytedance.android.livesdk.log.j.b().b("ttlive_msg", map);
                    }
                } else {
                    i2 = i4;
                    i3 = size;
                    ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(imageModel, (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new d(this, messageId, sparseArray, i4, list, imageModel), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
                    i4 = i2 + 1;
                    imageSpan = null;
                    audioTextMessageViewHolder = this;
                    size = i3;
                }
            }
            i2 = i4;
            i3 = size;
            i4 = i2 + 1;
            imageSpan = null;
            audioTextMessageViewHolder = this;
            size = i3;
        }
    }

    /* compiled from: AudioTextMessageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/textmessage/viewholder/AudioTextMessageViewHolder$loadBadgesV2$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ AudioTextMessageViewHolder a;
        final /* synthetic */ long b;
        final /* synthetic */ SparseArray c;
        final /* synthetic */ int d;
        final /* synthetic */ List e;
        final /* synthetic */ ImageModel f;

        d(AudioTextMessageViewHolder audioTextMessageViewHolder, long j, SparseArray sparseArray, int i, List list, ImageModel imageModel) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = audioTextMessageViewHolder;
            this.b = j;
            this.c = sparseArray;
            this.d = i;
            this.e = list2;
            this.f = imageModel;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            Object tag = this.a.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
            l.b(tag, "containerView.getTag(R.id.ttlive_tag_abs_text_msg)");
            if (ZeusTransformUtils.instanceOf(tag, AudioChatTextMessage.class) && ((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t() != null) {
                com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(tag, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                l.b(dVar, "msg.message");
                long messageId = dVar.getMessageId();
                if (this.b != messageId) {
                    com.bytedance.android.live.core.b_.a.e("ttlive_msg", "mNameView changed, lastId=" + this.b + ", curId=" + messageId);
                    return;
                }
            }
            if (bitmap == null) {
                this.c.put(this.d, null);
                AudioTextMessageViewHolder.a(this.a, this.c, this.e);
                return;
            }
            Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            float width = bitmap.getWidth() * AudioTextMessageViewHolder.G;
            float height = bitmap.getHeight() * AudioTextMessageViewHolder.G;
            try {
                if (this.f.getImageType() == 5 && ImageModel.a.a(this.f.getImageContent())) {
                    AudioTextMessageViewHolder audioTextMessageViewHolder = this.a;
                    ImageModel.a imageContent = this.f.getImageContent();
                    l.b(imageContent, "model.imageContent");
                    String a = imageContent.a();
                    l.b(a, "model.imageContent.name");
                    ImageModel.a imageContent2 = this.f.getImageContent();
                    l.b(imageContent2, "model.imageContent");
                    int parseColor = Color.parseColor(imageContent2.b());
                    l.b(copy, "bmpCopy");
                    audioTextMessageViewHolder.a(a, parseColor, bitmap, copy);
                } else if (this.f.getImageType() == 7 && ImageModel.a.a(this.f.getImageContent())) {
                    AudioTextMessageViewHolder audioTextMessageViewHolder2 = this.a;
                    ImageModel.a imageContent3 = this.f.getImageContent();
                    l.b(imageContent3, "model.imageContent");
                    String a2 = imageContent3.a();
                    l.b(a2, "model.imageContent.name");
                    ImageModel.a imageContent4 = this.f.getImageContent();
                    l.b(imageContent4, "model.imageContent");
                    int parseColor2 = Color.parseColor(imageContent4.b());
                    l.b(copy, "bmpCopy");
                    audioTextMessageViewHolder2.b(a2, parseColor2, bitmap, copy);
                } else if (this.f.getImageType() == 8 && ImageModel.a.a(this.f.getImageContent())) {
                    AudioTextMessageViewHolder audioTextMessageViewHolder3 = this.a;
                    ImageModel.a imageContent5 = this.f.getImageContent();
                    l.b(imageContent5, "model.imageContent");
                    String a3 = imageContent5.a();
                    l.b(a3, "model.imageContent.name");
                    ImageModel.a imageContent6 = this.f.getImageContent();
                    l.b(imageContent6, "model.imageContent");
                    int parseColor3 = Color.parseColor(imageContent6.b());
                    l.b(copy, "bmpCopy");
                    audioTextMessageViewHolder3.c(a3, parseColor3, bitmap, copy);
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(this.a.m, "com.byted.broadcast.lite"), copy);
                bitmapDrawable.setBounds(0, 0, (int) width, (int) height);
                this.c.put(this.d, new com.bytedance.android.livesdk.widget.b((Drawable) ZeusTransformUtils.preCheckCast(bitmapDrawable, Drawable.class, "com.byted.broadcast.lite")));
                AudioTextMessageViewHolder.a(this.a, this.c, this.e);
            } catch (Exception e) {
                this.c.put(this.d, null);
                AudioTextMessageViewHolder.a(this.a, this.c, this.e);
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("event_name", "add text to badge error!");
                map.put("error_msg", e.getMessage());
                com.bytedance.android.livesdk.log.j.b().b("ttlive_msg", map);
            }
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
            Object tag = this.a.l.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
            l.b(tag, "containerView.getTag(R.id.ttlive_tag_abs_text_msg)");
            if (ZeusTransformUtils.instanceOf(tag, com.bytedance.android.livesdk.chatroom.textmessage.b.class) && ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(tag, com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t() != null) {
                com.bytedance.android.livesdk.message.model.i t = ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(tag, com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t();
                l.b(t, "msg.message");
                long messageId = t.getMessageId();
                if (this.b != messageId) {
                    com.bytedance.android.live.core.b_.a.e("ttlive_msg", "mNameView changed, lastId=" + this.b + ", curId=" + messageId);
                    return;
                }
            }
            this.c.put(this.d, null);
            AudioTextMessageViewHolder.a(this.a, this.c, this.e);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "message badges load error");
            map.put("error_msg", (failObject != null ? failObject.error : null) != null ? failObject.error.getMessage() : "");
            com.bytedance.android.livesdk.log.j.b().b("ttlive_msg", map);
        }
    }

    private final void a(ImageModel imageModel, Drawable drawable, int i2, SparseArray<ImageSpan> sparseArray, List<? extends ImageModel> list) {
        List<? extends ImageModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        NoMoreSpaceTextView noMoreSpaceTextView = this.m;
        if (noMoreSpaceTextView == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView");
        }
        noMoreSpaceTextView.setAlwaysInvalidate(true);
        float width = (imageModel.getWidth() * 1.0f) / imageModel.getHeight();
        int a2 = (int) (an.a(imageModel.height) * G);
        drawable.setBounds(0, 0, (int) (a2 * width), a2);
        sparseArray.put(i2, new com.bytedance.android.livesdk.widget.b(drawable));
        a(sparseArray, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i2, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        E.setTextSize(0.47f * height);
        E.setColor(i2);
        float measureText = E.measureText(str);
        float f2 = width - height;
        if (measureText > f2) {
            measureText = f2;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = E.getFontMetrics();
        canvas.drawText(str, height + ((f2 - measureText) * 0.4f), ((height - (fontMetrics.descent - fontMetrics.ascent)) * 0.65f) + Math.abs(fontMetrics.ascent), E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str, int i2, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        Paint paint = D;
        paint.setTextSize(0.53f * height);
        paint.setColor(i2);
        float measureText = paint.measureText(str);
        float f2 = width - height;
        if (measureText > f2) {
            measureText = f2;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f3 = 2;
        canvas.drawText(str, height + ((f2 - measureText) / f3), ((height - (fontMetrics.descent - fontMetrics.ascent)) / f3) + Math.abs(fontMetrics.ascent), paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str, int i2, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        F.setTextSize(an.a(8.0f));
        F.setColor(i2);
        float measureText = F.measureText(str);
        if (measureText > width) {
            measureText = width;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = F.getFontMetrics();
        float f2 = 2;
        canvas.drawText(str, (width - measureText) / f2, ((height - (fontMetrics.descent - fontMetrics.ascent)) / f2) + Math.abs(fontMetrics.ascent), F);
    }

    private final void a(SparseArray<ImageSpan> sparseArray, List<? extends ImageModel> list) {
        Rect bounds;
        if (sparseArray.size() < ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).size()) {
            return;
        }
        this.i = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ImageSpan imageSpan = (ImageSpan) ZeusTransformUtils.preCheckCast(sparseArray.get(sparseArray.keyAt(i2)), ImageSpan.class, "com.byted.broadcast.lite");
            if (imageSpan != null) {
                float f2 = this.i;
                Drawable drawable = imageSpan.getDrawable();
                this.i = f2 + ((drawable == null || (bounds = drawable.getBounds()) == null) ? 0 : bounds.right);
                spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"));
                spannableStringBuilder.setSpan(imageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(" ", CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        this.A = (Spannable) ZeusTransformUtils.preCheckCast(spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(this.z, CharSequence.class, "com.byted.broadcast.lite")), Spannable.class, "com.byted.broadcast.lite");
        NoMoreSpaceTextView noMoreSpaceTextView = this.m;
        l.b(noMoreSpaceTextView, "nameView");
        noMoreSpaceTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.A, CharSequence.class, "com.byted.broadcast.lite"));
        j();
    }

    private final List<ImageModel> a(List<? extends ImageModel> list) {
        List<ImageModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"))) {
            return list2;
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            l.a();
        }
        Iterator<ImageModel> it = list2.iterator();
        while (it.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite");
            if (!com.bytedance.android.livesdk.utils.g.a(imageModel.getImageType())) {
                list3.add(imageModel);
            }
        }
        List<ImageModel> d2 = aa.d(list2);
        d2.removeAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
        return d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int k() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a();
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_message_item_v2, "drawable", "ttlive_bg_message_item_v2");
    }
}
