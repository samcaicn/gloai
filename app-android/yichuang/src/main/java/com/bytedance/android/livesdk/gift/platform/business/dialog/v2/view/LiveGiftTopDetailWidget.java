package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.api.GradeApi;
import com.bytedance.android.livesdk.gift.platform.core.model.LightInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.PrivilegeEntranceInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.model.LiveHonorLevelSettings;
import com.bytedance.live.datacontext.IMutableNullable;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;
import kotlin.u;

/* compiled from: LiveGiftTopDetailWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0004H\u0016J\b\u0010)\u001a\u00020$H\u0002J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0004H\u0002J\u001f\u0010.\u001a\u00020$2\u0010\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u000201\u0018\u000100H\u0016¢\u0006\u0002\u00102J\u001f\u00103\u001a\u00020$2\u0010\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u000201\u0018\u000100H\u0016¢\u0006\u0002\u00102J\b\u00104\u001a\u00020$H\u0016J\u0010\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020\u0004H\u0002J\b\u00107\u001a\u00020$H\u0002J\u000e\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020,J\u0012\u0010:\u001a\u00020$2\b\u0010;\u001a\u0004\u0018\u00010'H\u0002J\u0012\u0010<\u001a\u00020$2\b\u0010;\u001a\u0004\u0018\u00010'H\u0002J \u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020$2\u0006\u0010F\u001a\u00020 H\u0002J\"\u0010E\u001a\u00020$2\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010;\u001a\u0004\u0018\u00010'2\u0006\u0010H\u001a\u00020\u001cJ\b\u0010I\u001a\u00020$H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "detailType", "", "mAnimatorList", "", "Landroid/animation/Animator;", "mAwardDetailBtn", "Landroid/widget/TextView;", "mBtnDot", "Landroid/view/View;", "mBtnSweepImg", "Landroid/widget/ImageView;", "mBtnSweepWebp", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mContainer", "Landroidx/cardview/widget/CardView;", "mDetailBtn", "mDetailBtnContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mDetailPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "mHonorLevelSettings", "Lcom/bytedance/android/livesdkapi/model/LiveHonorLevelSettings;", "mIsPrivilegeEntranceShown", "", "mPopupDisposable", "Lio/reactivex/disposables/Disposable;", "mPrivilegeEntranceInfo", "Lcom/bytedance/android/livesdk/gift/platform/core/model/PrivilegeEntranceInfo;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dismissAwardBtn", "", "downLoadIcon", "richText", "Lcom/bytedance/android/livesdkapi/message/Text;", "getLayoutId", "initDefaultDetailBtn", "logBubble", "type", "", "logEntranceShowAndClick", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "openDetailWebView", "clickSource", "queryPrivilegeEntrance", "setDetailBtnText", "text", "showBgPopup", "bubbleText", "showPopup", "showSweepAnim", "isAward", "repeat", "durationTime", "", "showSweepWebp", "image", "Lcom/bytedance/android/live/base/model/ImageModel;", "updateDetailBtn", "value", "detailText", "showBgPop", "updateRichDetailBtn", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftTopDetailWidget extends LiveRecyclableWidget {
    public static final a a = new a(null);
    private CardView b;
    private TextView c;
    private TextView d;
    private ConstraintLayout e;
    private View f;
    private ImageView g;
    private HSImageView h;
    private com.bytedance.android.livesdk.popup.c i;
    private Room j;
    private Disposable l;
    private int n;
    private PrivilegeEntranceInfo o;
    private LiveHonorLevelSettings p;
    private boolean q;
    private final CompositeDisposable k = new CompositeDisposable();
    private List<Animator> m = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/util/Optional;", "Lcom/bytedance/android/livesdk/gift/platform/core/model/PrivilegeEntranceInfo;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$onLoad$1$2$1", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$$special$$inlined$run$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<com.bytedance.live.datacontext.a.b<? extends PrivilegeEntranceInfo>> {
        final /* synthetic */ x a;
        final /* synthetic */ LiveGiftTopDetailWidget b;

        f(x xVar, LiveGiftTopDetailWidget liveGiftTopDetailWidget) {
            this.a = (x) ZeusTransformUtils.wrapperContextForParams(xVar, x.class, "com.byted.broadcast.lite");
            this.b = liveGiftTopDetailWidget;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.live.datacontext.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.a.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.live.datacontext.a.b<PrivilegeEntranceInfo> bVar) {
            PrivilegeEntranceInfo privilegeEntranceInfo = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(this.a.a(), PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
            if (privilegeEntranceInfo != null) {
                this.b.a(privilegeEntranceInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/platform/core/model/PrivilegeEntranceInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<PrivilegeEntranceInfo>> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<PrivilegeEntranceInfo> dVar) {
            List pieces;
            LiveGiftTopDetailWidget.this.o = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(dVar.data, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
            PrivilegeEntranceInfo privilegeEntranceInfo = LiveGiftTopDetailWidget.this.o;
            if (privilegeEntranceInfo == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(privilegeEntranceInfo.getUrl(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            if (privilegeEntranceInfo.getAwardTips() != null) {
                LiveGiftTopDetailWidget.this.c(privilegeEntranceInfo.getAwardTips());
                return;
            }
            Text text = privilegeEntranceInfo.getText();
            if (text != null && (pieces = text.getPieces()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(pieces, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                LiveGiftTopDetailWidget.this.c(privilegeEntranceInfo.getText());
            } else {
                LiveGiftTopDetailWidget.this.a(privilegeEntranceInfo.getText(), privilegeEntranceInfo.getBubbleText(), privilegeEntranceInfo.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LiveGiftTopDetailWidget.this.o = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast((Object) null, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
            LiveGiftTopDetailWidget.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Long> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.livesdk.popup.c cVar = LiveGiftTopDetailWidget.this.i;
            if (cVar != null) {
                cVar.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Consumer<Long> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveGiftTopDetailWidget.this.a(true, 0, 750L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T> implements Consumer<Long> {
        final /* synthetic */ LightInfo b;

        n(LightInfo lightInfo) {
            this.b = lightInfo;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveGiftTopDetailWidget.this.a(this.b.getImage());
        }
    }

    public static final /* synthetic */ ImageView d(LiveGiftTopDetailWidget liveGiftTopDetailWidget) {
        ImageView imageView = liveGiftTopDetailWidget.g;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mBtnSweepImg");
        }
        return imageView;
    }

    public static final /* synthetic */ CardView f(LiveGiftTopDetailWidget liveGiftTopDetailWidget) {
        CardView cardView = liveGiftTopDetailWidget.b;
        if (cardView == null) {
            kotlin.jvm.internal.l.c("mContainer");
        }
        return cardView;
    }

    public static final /* synthetic */ TextView g(LiveGiftTopDetailWidget liveGiftTopDetailWidget) {
        TextView textView = liveGiftTopDetailWidget.d;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mAwardDetailBtn");
        }
        return textView;
    }

    public static final /* synthetic */ ConstraintLayout h(LiveGiftTopDetailWidget liveGiftTopDetailWidget) {
        ConstraintLayout constraintLayout = liveGiftTopDetailWidget.e;
        if (constraintLayout == null) {
            kotlin.jvm.internal.l.c("mDetailBtnContainer");
        }
        return constraintLayout;
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$Companion;", "", "()V", "AWARD_BTN_DIS_DURATION", "", "CLICK_SOURCE_DETAIL_BTN", "", "CLICK_SOURCE_POPUP", "DETAIL_BTN_SHOW_DELAY", "DETAIL_BTN_SHOW_DURATION", "LOG_EVENT_CLICK", "LOG_EVENT_SHOW", "POPUP_DELAY_DEFAULT", "POPUP_DELAY_PAD", "POPUP_SHOW_TIME", "SWEEP_ANIM_DELAY", "SWEEP_ANIM_DURATION_UPGRADE", "SWEEP_WEBP_DELAY", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_container, "id", "top_detail_container"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.top_detail_container)");
        this.b = (CardView) ZeusTransformUtils.preCheckCast(findViewById, CardView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_btn, "id", "top_detail_btn"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.top_detail_btn)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_award_btn, "id", "top_detail_award_btn"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.top_detail_award_btn)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_btn_container, "id", "top_detail_btn_container"));
        kotlin.jvm.internal.l.b(findViewById4, "findViewById(R.id.top_detail_btn_container)");
        this.e = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById4, ConstraintLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_btn_sweep, "id", "top_detail_btn_sweep"));
        kotlin.jvm.internal.l.b(findViewById5, "findViewById(R.id.top_detail_btn_sweep)");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(findViewById5, ImageView.class, "com.byted.broadcast.lite");
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.top_detail_btn_sweep_webp, "id", "top_detail_btn_sweep_webp"));
        kotlin.jvm.internal.l.b(findViewById6, "findViewById(R.id.top_detail_btn_sweep_webp)");
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById6, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById7 = findViewById(ZeusTransformUtils.mapRes(R.id.detail_btn_dot, "id", "detail_btn_dot"));
        kotlin.jvm.internal.l.b(findViewById7, "findViewById(R.id.detail_btn_dot)");
        this.f = findViewById7;
        SettingKey<LiveHonorLevelSettings> settingKey = LiveSettingKeys.LIVE_HONOR_LEVEL_SETTINGS_SETTING_KEY;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_HON…EVEL_SETTINGS_SETTING_KEY");
        this.p = (LiveHonorLevelSettings) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveHonorLevelSettings.class, "com.byted.broadcast.lite");
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGiftTopDetailWidget.this.a(0);
        }
    }

    public void b(Object[] objArr) {
        x<PrivilegeEntranceInfo> j2;
        this.q = false;
        b();
        this.o = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast((Object) null, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
        this.j = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.fX;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GIFT_TOP_DETAIL_TYPE");
        Integer value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…IFT_TOP_DETAIL_TYPE.value");
        this.n = ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null && (j2 = a2.j()) != null) {
            PrivilegeEntranceInfo privilegeEntranceInfo = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(j2.a(), PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
            if (privilegeEntranceInfo != null) {
                a(privilegeEntranceInfo);
                return;
            } else {
                c();
                this.k.add(j2.b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(j2, this), Consumer.class, "com.byted.broadcast.lite")));
                return;
            }
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        String str;
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        LiveHonorLevelSettings liveHonorLevelSettings = this.p;
        textView.setText((liveHonorLevelSettings == null || (str = liveHonorLevelSettings.mDetail) == null) ? (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_honor_detail_text, "string", "ttlive_honor_detail_text")), CharSequence.class, "com.byted.broadcast.lite") : (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_gift_top_detail_color, "color", "ttlive_gift_top_detail_color")));
    }

    private final void c() {
        CompositeDisposable compositeDisposable = this.k;
        GradeApi gradeApi = (GradeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GradeApi.class), GradeApi.class, "com.byted.broadcast.lite");
        Room room = this.j;
        compositeDisposable.add(gradeApi.privilegeEntrance(Long.valueOf(room != null ? room.getId() : 0L), Integer.valueOf(this.n), "saas").compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        PrivilegeEntranceInfo privilegeEntranceInfo;
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (privilegeEntranceInfo = this.o) == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(privilegeEntranceInfo.getUrl(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (privilegeEntranceInfo.getAwardTips() != null) {
            TextView textView = this.d;
            if (textView == null) {
                kotlin.jvm.internal.l.c("mAwardDetailBtn");
            }
            textView.setVisibility(0);
            TextView textView2 = this.d;
            if (textView2 == null) {
                kotlin.jvm.internal.l.c("mAwardDetailBtn");
            }
            aj a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(privilegeEntranceInfo.getAwardTips(), (e.a) null);
            kotlin.jvm.internal.l.b(a2, "TextPieceHelper.parsePat…etResult(awardTips, null)");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        a(privilegeEntranceInfo.getText(), privilegeEntranceInfo.getBubbleText(), privilegeEntranceInfo.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        String str;
        String str2;
        String str3;
        String log_pb;
        if (this.j == null) {
            return;
        }
        String str4 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString();
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str4);
        com.bytedance.android.livesdk.log.h.a().a("privilege_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s(), Room.class});
        String str5 = "";
        if (i2 != 0) {
            str = i2 != 1 ? "" : "";
        } else {
            PrivilegeEntranceInfo privilegeEntranceInfo = this.o;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(privilegeEntranceInfo != null ? privilegeEntranceInfo.getUrl() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            }
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        kotlin.jvm.internal.l.b(buildUpon, "Uri.parse(url).buildUpon()");
        Room room = this.j;
        if (room == null || (str2 = String.valueOf(room.getId())) == null) {
            str2 = "0L";
        }
        Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter("com.ss.android.ugc.live.intent.extra.ROOM_ID", str2);
        Room room2 = this.j;
        if (room2 == null || (str3 = room2.getRequestId()) == null) {
            str3 = "";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("com.ss.android.ugc.live.intent.extra.REQUEST_ID", str3);
        Room room3 = this.j;
        if (room3 != null && (log_pb = room3.getLog_pb()) != null) {
            str5 = log_pb;
        }
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("com.ss.android.ugc.live.intent.extra.LOG_PB", str5).appendQueryParameter("user_id", str4).appendQueryParameter("request_page", "privilege_click");
        PrivilegeEntranceInfo privilegeEntranceInfo2 = this.o;
        Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("privilege_from", String.valueOf(privilegeEntranceInfo2 != null ? Integer.valueOf(privilegeEntranceInfo2.getEntranceType()) : null));
        kotlin.jvm.internal.l.b(a2, "pageFilter");
        Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("action_type", String.valueOf(a2.a().get("action_type")));
        Room room4 = this.j;
        Boolean valueOf = room4 != null ? Boolean.valueOf(room4.isLiveTypeAudio()) : null;
        if (valueOf == null) {
            kotlin.jvm.internal.l.a();
        }
        Uri.Builder appendQueryParameter6 = appendQueryParameter5.appendQueryParameter("live_type", valueOf.booleanValue() ? "voice_live" : "video_live");
        Room room5 = this.j;
        Boolean valueOf2 = room5 != null ? Boolean.valueOf(room5.isMediaRoom()) : null;
        if (valueOf2 == null) {
            kotlin.jvm.internal.l.a();
        }
        String uri = appendQueryParameter6.appendQueryParameter("room_layout", valueOf2.booleanValue() ? "media" : "normal").build().toString();
        kotlin.jvm.internal.l.b(uri, "builder.appendQueryParam…              .toString()");
        b(2);
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), uri);
        int i3 = this.n;
        PrivilegeEntranceInfo privilegeEntranceInfo3 = this.o;
        this.n = i3 | (1 << (privilegeEntranceInfo3 != null ? privilegeEntranceInfo3.getEntranceType() : 0));
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.fX;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GIFT_TOP_DETAIL_TYPE");
        cVar.setValue(Integer.valueOf(this.n));
        Disposable disposable = this.l;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        com.bytedance.android.livesdk.popup.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PrivilegeEntranceInfo privilegeEntranceInfo) {
        this.o = privilegeEntranceInfo;
        if (privilegeEntranceInfo == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(privilegeEntranceInfo.getUrl(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        a(privilegeEntranceInfo.getText(), privilegeEntranceInfo.getBubbleText(), privilegeEntranceInfo.a());
    }

    public final void a(Text text, Text text2, boolean z) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (text == null && text2 == null) {
            return;
        }
        if (text != null) {
            TextView textView = this.c;
            if (textView == null) {
                kotlin.jvm.internal.l.c("mDetailBtn");
            }
            aj a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, (e.a) null);
            kotlin.jvm.internal.l.b(a2, "TextPieceHelper.parsePat…tResult(detailText, null)");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(text2 != null ? text2.getDefaultPattern() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            Disposable disposable = this.l;
            if (disposable != null && !disposable.isDisposed()) {
                Disposable disposable2 = this.l;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                com.bytedance.android.livesdk.popup.c cVar = this.i;
                if (cVar != null) {
                    cVar.j();
                }
            }
            if (z) {
                b(text2);
            } else {
                a(text2);
            }
            this.l = Single.timer(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
        }
        if (!this.q) {
            this.q = true;
            b(1);
        }
        PrivilegeEntranceInfo privilegeEntranceInfo = this.o;
        LightInfo lightInfo = privilegeEntranceInfo != null ? privilegeEntranceInfo.getLightInfo() : null;
        PrivilegeEntranceInfo privilegeEntranceInfo2 = this.o;
        if ((privilegeEntranceInfo2 != null ? privilegeEntranceInfo2.getAwardTips() : null) != null) {
            TextView textView2 = this.d;
            if (textView2 == null) {
                kotlin.jvm.internal.l.c("mAwardDetailBtn");
            }
            if (textView2.getVisibility() == 0) {
                TextView textView3 = this.c;
                if (textView3 == null) {
                    kotlin.jvm.internal.l.c("mDetailBtn");
                }
                textView3.setAlpha(0.0f);
                this.k.add(Single.timer(1700L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite")));
                return;
            }
        }
        if (lightInfo == null || !lightInfo.getIsOn() || lightInfo.getImage() == null || !lightInfo.a()) {
            return;
        }
        this.k.add(Single.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new n(lightInfo), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, int i2, long j2) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ImageView imageView = this.g;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mBtnSweepImg");
        }
        imageView.setVisibility(0);
        ImageView imageView2 = this.g;
        if (imageView2 == null) {
            kotlin.jvm.internal.l.c("mBtnSweepImg");
        }
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        layoutParams.width = textView.getMeasuredWidth();
        ImageView imageView3 = this.g;
        if (imageView3 == null) {
            kotlin.jvm.internal.l.c("mBtnSweepImg");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView3, "translationX", com.bytedance.android.uicomponent.b_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -52.0f), com.bytedance.android.uicomponent.b_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 52.0f));
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new k(j2, z, i2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        ofFloat.setRepeatCount(i2);
        ofFloat.start();
        List<Animator> list = this.m;
        kotlin.jvm.internal.l.b(ofFloat, "animation");
        list.add(ofFloat);
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$showSweepAnim$animation$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends AnimatorListenerAdapter {
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ int d;

        k(long j, boolean z, int i) {
            this.b = j;
            this.c = z;
            this.d = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveGiftTopDetailWidget.d(LiveGiftTopDetailWidget.this).setVisibility(8);
            if (this.c) {
                LiveGiftTopDetailWidget.this.e();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            LiveGiftTopDetailWidget.d(LiveGiftTopDetailWidget.this).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ImageModel imageModel) {
        String str;
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        HSImageView hSImageView = this.h;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mBtnSweepWebp");
        }
        hSImageView.setVisibility(0);
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 == null) {
            kotlin.jvm.internal.l.c("mBtnSweepWebp");
        }
        ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        layoutParams.width = textView.getMeasuredWidth();
        com.facebook.drawee.backends.pipeline.e a2 = com.facebook.drawee.backends.pipeline.c.a();
        List urls = imageModel.getUrls();
        if (urls == null || (str = (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(a2.a(Uri.parse(str)).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView3 = this.h;
        if (hSImageView3 == null) {
            kotlin.jvm.internal.l.c("mBtnSweepWebp");
        }
        hSImageView3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        int measuredWidth = textView.getMeasuredWidth();
        CardView cardView = this.b;
        if (cardView == null) {
            kotlin.jvm.internal.l.c("mContainer");
        }
        int measuredWidth2 = cardView.getMeasuredWidth();
        CardView cardView2 = this.b;
        if (cardView2 == null) {
            kotlin.jvm.internal.l.c("mContainer");
        }
        ViewGroup.LayoutParams layoutParams = cardView2.getLayoutParams();
        TextView textView2 = this.d;
        if (textView2 == null) {
            kotlin.jvm.internal.l.c("mAwardDetailBtn");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(ofFloat, this, layoutParams, measuredWidth2, measuredWidth), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(layoutParams, measuredWidth2, measuredWidth), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        ofFloat.start();
        TextView textView3 = this.c;
        if (textView3 == null) {
            kotlin.jvm.internal.l.c("mDetailBtn");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, "alpha", 0.0f, 1.0f);
        ofFloat2.setDuration(50L);
        ofFloat2.setStartDelay(150L);
        ofFloat2.start();
        List<Animator> list = this.m;
        kotlin.jvm.internal.l.b(ofFloat, "awardTextDisAnim");
        list.add(ofFloat);
        List<Animator> list2 = this.m;
        kotlin.jvm.internal.l.b(ofFloat2, "textShowAnim");
        list2.add(ofFloat2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$dismissAwardBtn$awardTextDisAnim$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ObjectAnimator a;
        final /* synthetic */ LiveGiftTopDetailWidget b;
        final /* synthetic */ ViewGroup.LayoutParams c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        b(ObjectAnimator objectAnimator, LiveGiftTopDetailWidget liveGiftTopDetailWidget, ViewGroup.LayoutParams layoutParams, int i, int i2) {
            this.a = objectAnimator;
            this.b = liveGiftTopDetailWidget;
            this.c = layoutParams;
            this.d = i;
            this.e = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            ViewGroup.LayoutParams layoutParams = this.c;
            int i = this.d;
            layoutParams.width = (int) ((floatValue * (i - r2)) + this.e);
            LiveGiftTopDetailWidget.f(this.b).setLayoutParams(this.c);
        }
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$dismissAwardBtn$awardTextDisAnim$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup.LayoutParams b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        c(ViewGroup.LayoutParams layoutParams, int i, int i2) {
            this.b = layoutParams;
            this.c = i;
            this.d = i2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveGiftTopDetailWidget.g(LiveGiftTopDetailWidget.this).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Text text) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_gift_honor_level_popup_layout, "layout", "ttlive_gift_honor_level_popup_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.detail_popup_tv, "id", "detail_popup_tv"));
        kotlin.jvm.internal.l.b(findViewById, "popupView.findViewById<T…ew>(R.id.detail_popup_tv)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        aj a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, (e.a) null);
        kotlin.jvm.internal.l.b(a2, "TextPieceHelper.parsePat…tResult(bubbleText, null)");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.popup.b c2 = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).a((c.a) ZeusTransformUtils.preCheckCast(new j(), c.a.class, "com.byted.broadcast.lite")).c();
        com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(c2, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(cVar, "it");
        PopupWindow h2 = cVar.h();
        kotlin.jvm.internal.l.b(h2, "it.popupWindow");
        h2.setAnimationStyle(ZeusTransformUtils.mapRes(R.style.ttlive_view_popup_left_style, "style", "ttlive_view_popup_left_style"));
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout == null) {
            kotlin.jvm.internal.l.c("mDetailBtnContainer");
        }
        cVar.a((View) ZeusTransformUtils.preCheckCast(constraintLayout, View.class, "com.byted.broadcast.lite"), 0, 1, 0, 0);
        a("show");
        this.i = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(c2, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "initViews"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements c.a {
        j() {
        }

        public final void initViews(View view, com.bytedance.android.livesdk.popup.c cVar) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftTopDetailWidget.j.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LiveGiftTopDetailWidget.this.a(1);
                    LiveGiftTopDetailWidget.this.a("click");
                    com.bytedance.android.livesdk.popup.c cVar2 = LiveGiftTopDetailWidget.this.i;
                    if (cVar2 != null) {
                        cVar2.j();
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    private final void b(Text text) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_gift_honor_level_bg_popup_layout, "layout", "ttlive_gift_honor_level_bg_popup_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.detail_popup_tv, "id", "detail_popup_tv"));
        kotlin.jvm.internal.l.b(findViewById, "popupView.findViewById<T…ew>(R.id.detail_popup_tv)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        aj a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, (e.a) null);
        kotlin.jvm.internal.l.b(a2, "TextPieceHelper.parsePat…tResult(bubbleText, null)");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
        PrivilegeEntranceInfo privilegeEntranceInfo = this.o;
        com.bytedance.android.livesdk.chatroom.utils.l.a(inflate, (ImageModel) ZeusTransformUtils.preCheckCast(privilegeEntranceInfo != null ? privilegeEntranceInfo.getBubbleBackgroundImage() : null, ImageModel.class, "com.byted.broadcast.lite"), com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), (l.a) ZeusTransformUtils.preCheckCast(new i(text, inflate), l.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$showBgPopup$1", "Lcom/bytedance/android/livesdk/chatroom/utils/LiveImageUtils$LoadNinePatchCallBack;", "onFail", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onNewResult", "bitmap", "Landroid/graphics/Bitmap;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements l.a {
        final /* synthetic */ Text b;
        final /* synthetic */ View c;

        i(Text text, View view) {
            this.b = text;
            this.c = view;
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Exception exc) {
            if (!LiveGiftTopDetailWidget.this.isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftTopDetailWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            LiveGiftTopDetailWidget.this.a(this.b);
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Bitmap bitmap) {
            DisplayMetrics displayMetrics;
            if (!LiveGiftTopDetailWidget.this.isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftTopDetailWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (bitmap == null) {
                LiveGiftTopDetailWidget.this.a(this.b);
                return;
            }
            Resources resources = an.getResources();
            NinePatchDrawable a2 = com.bytedance.android.livesdk.chatroom.utils.l.a(bitmap, (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density / 3.0f);
            if (a2 == null) {
                LiveGiftTopDetailWidget.this.a(this.b);
                return;
            }
            an.a(this.c, (Drawable) ZeusTransformUtils.preCheckCast(a2, Drawable.class, "com.byted.broadcast.lite"));
            LiveGiftTopDetailWidget liveGiftTopDetailWidget = LiveGiftTopDetailWidget.this;
            com.bytedance.android.livesdk.popup.b c = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveGiftTopDetailWidget.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(this.c), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).a((c.a) ZeusTransformUtils.preCheckCast(new a(), c.a.class, "com.byted.broadcast.lite")).c();
            com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(c, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(cVar, "it");
            PopupWindow h = cVar.h();
            kotlin.jvm.internal.l.b(h, "it.popupWindow");
            h.setAnimationStyle(ZeusTransformUtils.mapRes(R.style.ttlive_view_popup_left_style, "style", "ttlive_view_popup_left_style"));
            cVar.a((View) ZeusTransformUtils.preCheckCast(LiveGiftTopDetailWidget.h(LiveGiftTopDetailWidget.this), View.class, "com.byted.broadcast.lite"), 0, 1, 0, 0);
            LiveGiftTopDetailWidget.this.a("show");
            liveGiftTopDetailWidget.i = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(c, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        }

        /* compiled from: LiveGiftTopDetailWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "initViews"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements c.a {
            a() {
            }

            public final void initViews(View view, com.bytedance.android.livesdk.popup.c cVar) {
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftTopDetailWidget.i.a.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LiveGiftTopDetailWidget.this.a(1);
                        LiveGiftTopDetailWidget.this.a("click");
                        com.bytedance.android.livesdk.popup.c cVar2 = LiveGiftTopDetailWidget.this.i;
                        if (cVar2 != null) {
                            cVar2.j();
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", user.b().toString());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", str);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.user.h a2 = user.a();
        kotlin.jvm.internal.l.b(a2, "user.currentUser");
        com.bytedance.android.live.base.model.user.a_.b userHonor = a2.getUserHonor();
        map.put("privilege_level", String.valueOf(userHonor != null ? userHonor.f() : 0));
        PrivilegeEntranceInfo privilegeEntranceInfo = this.o;
        if (privilegeEntranceInfo != null) {
            if (privilegeEntranceInfo.getEntranceType() == 3) {
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String bubbleInfo = privilegeEntranceInfo.getBubbleInfo();
                if (bubbleInfo == null) {
                    bubbleInfo = "privilege";
                }
                map2.put("bubble_info", bubbleInfo);
            } else if (privilegeEntranceInfo.getEntranceType() == 7) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("bubble", "mystery_shop");
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("privilege_from", String.valueOf(privilegeEntranceInfo.getEntranceType()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("content", String.valueOf(privilegeEntranceInfo.getTaskId()));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_top_bubble", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    private final void b(int i2) {
        com.bytedance.android.live.base.model.user.a_.b userHonor;
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        String str = i2 == 2 ? "livesdk_limitedprivilege_entrance_click" : "livesdk_limitedprivilege_entrance_show";
        kotlin.n[] nVarArr = new kotlin.n[3];
        nVarArr[0] = t.a("privilege_level", String.valueOf((a2 == null || (userHonor = a2.getUserHonor()) == null) ? 0 : userHonor.f()));
        PrivilegeEntranceInfo privilegeEntranceInfo = this.o;
        nVarArr[1] = t.a("privilege_from", String.valueOf(privilegeEntranceInfo != null ? Integer.valueOf(privilegeEntranceInfo.getEntranceType()) : null));
        PrivilegeEntranceInfo privilegeEntranceInfo2 = this.o;
        nVarArr[2] = t.a("mission_id", String.valueOf(privilegeEntranceInfo2 != null ? Integer.valueOf(privilegeEntranceInfo2.getTaskId()) : null));
        com.bytedance.android.livesdk.log.h.a().a(str, ak.a(nVarArr), new Object[]{Room.class, s.class});
    }

    /* compiled from: LiveGiftTopDetailWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftTopDetailWidget$downLoadIcon$1", "Lcom/bytedance/android/live/core/utils/ImageDownloader$ImageDownloadedCallback;", "onAllImageDownloaded", "", "onImageDownloadFailed", "onImageDownloadTimeout", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements w.a {
        d() {
        }

        public void b() {
            LiveGiftTopDetailWidget.this.d();
        }

        public void a() {
            LiveGiftTopDetailWidget.this.d();
        }

        public void c() {
            LiveGiftTopDetailWidget.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Text text) {
        new w().a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(text), (w.a) ZeusTransformUtils.preCheckCast(new d(), w.a.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        x<PrivilegeEntranceInfo> j2;
        Disposable disposable;
        if (!this.k.isDisposed()) {
            this.k.dispose();
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.l) != null) {
            disposable.dispose();
        }
        this.o = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast((Object) null, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null && (j2 = a2.j()) != null) {
            j2.a((Object) null);
        }
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_top_deatil_widget, "layout", "ttlive_dialog_top_deatil_widget");
    }
}
