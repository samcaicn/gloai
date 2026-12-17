package com.bytedance.android.livesdk.chatroom.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: FansRankListAnimationWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\u0018\u0000 12\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u00011B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020\u001eH\u0002J\u0012\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0016J\u001f\u0010%\u001a\u00020\u001e2\u0010\u0010&\u001a\f\u0012\u0006\b\u0001\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0002\u0010)J\u001f\u0010*\u001a\u00020\u001e2\u0010\u0010&\u001a\f\u0012\u0006\b\u0001\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0002\u0010)J\b\u0010+\u001a\u00020\u001eH\u0016J\b\u0010,\u001a\u00020\u001eH\u0002J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u000fH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020\u001eH\u0002R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/FansRankListAnimationWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/fans/IFansRankList;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mAnimatorList", "Ljava/util/ArrayList;", "Landroid/animation/Animator;", "Lkotlin/collections/ArrayList;", "mAwardText", "", "mAwardTextView", "Landroid/widget/TextView;", "mAwardType", "", "mDiAnim", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "mFansRankListLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "mIsAnchor", "", "mIsPortrait", "mLightAnim", "mRankListAwardAnimationContainer", "Landroid/widget/RelativeLayout;", "mRankListAwardAnimationDi", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mRankListAwardAnimationLight", "clearAwardAnim", "", "getLayoutId", "hideFansRankLottie", "loadAwardAnimation", "loadLightAnimation", "onChanged", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "playRankListAwardAnim", "setAwardText", "rank", "showFansRankLottie", "showTopTextAnimation", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FansRankListAnimationWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private HSImageView b;
    private HSImageView c;
    private RelativeLayout d;
    private TextView e;
    private LottieAnimationView f;
    private boolean g;
    private ArrayList<Animator> i;
    private int k;
    private com.facebook.fresco.animation.b.a l;
    private com.facebook.fresco.animation.b.a m;
    private boolean h = true;
    private String j = "";

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FansRankListAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/FansRankListAnimationWidget$Companion;", "", "()V", "FANS_RANK_TIP_LOTTIE_IMAGE_PATH", "", "FANS_RANK_TIP_LOTTIE_PATH", "HIDE_ANIMATION_DELAY_TIME", "", "HIDE_ANIMATION_TIME", "RANK_LIST_AWARD_DURATION", "SHOW_ANIMATION_DELAY_TIME", "SHOW_ANIMATION_DELAY_TIME_DOUYIN", "SHOW_ANIMATION_TIME", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_fans_rank_list, "layout", "ttlive_module_live_room_fans_rank_list");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rank_list_award_webp_container, "id", "rank_list_award_webp_container"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById…ist_award_webp_container)");
        this.d = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rank_list_award_webp_di, "id", "rank_list_award_webp_di"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById….rank_list_award_webp_di)");
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rank_list_award_webp_light, "id", "rank_list_award_webp_light"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById…nk_list_award_webp_light)");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById3, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rank_list_award_webp_text, "id", "rank_list_award_webp_text"));
        kotlin.jvm.internal.l.b(findViewById4, "contentView.findViewById…ank_list_award_webp_text)");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        View findViewById5 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_rank_list_tip_lottie, "id", "fans_rank_list_tip_lottie"));
        kotlin.jvm.internal.l.b(findViewById5, "contentView.findViewById…ans_rank_list_tip_lottie)");
        this.f = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById5, LottieAnimationView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        this.g = com.bytedance.android.live.core.utils.l.a(aVar).c();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar2, "dataCenter");
        this.h = com.bytedance.android.live.core.utils.l.a(aVar2).b();
        this.dataCenter.a("fans_rank_list_award_anim", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("fans_rank_list_lottie", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        if (LiveRoomFollowMoveDownUtils.a.a()) {
            this.isViewValid = false;
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (this.context != null && this.isViewValid) {
            if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "fans_rank_list_award_anim")) {
                Object b2 = this.dataCenter.b("fans_rank_list_award_anim", new RankListAwardMessage());
                kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…, RankListAwardMessage())");
                RankListAwardMessage rankListAwardMessage = (RankListAwardMessage) ZeusTransformUtils.preCheckCast(b2, RankListAwardMessage.class, "com.byted.broadcast.lite");
                if (this.h) {
                    a(rankListAwardMessage.rank);
                    b();
                    return;
                }
                return;
            }
            if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "fans_rank_list_lottie")) {
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("fans_rank_list_lottie", false), Boolean.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(bool, "isShowLottie");
                if (bool.booleanValue()) {
                    j();
                } else {
                    k();
                }
            }
        }
    }

    private final void a(int i) {
        if (i == 1) {
            this.k = i;
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_rank_list_award_top, "string", "ttlive_live_fans_rank_list_award_top"));
            kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.stri…fans_rank_list_award_top)");
            this.j = a2;
            return;
        }
        this.k = i;
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_rank_list_award_normal, "string", "ttlive_live_fans_rank_list_award_normal"), new Object[]{Integer.valueOf(this.k)});
        kotlin.jvm.internal.l.b(a3, "ResUtil.getString(R.stri…award_normal, mAwardType)");
        this.j = a3;
    }

    public void b() {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 0);
        TextView textView = this.e;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 4);
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationContainer");
        }
        relativeLayout2.setAlpha(1.0f);
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new b(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveConfigSettingKeys.RANK_LIST_AWARD_WEBP_DI;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.RANK_LIST_AWARD_WEBP_DI");
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(eVar.a(Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"))).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.b;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationDi");
        }
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FansRankListAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/FansRankListAnimationWidget$loadAwardAnimation$diListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "diAnim", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        b() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 == null || !ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                return;
            }
            FansRankListAnimationWidget.this.l = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
            FansRankListAnimationWidget.this.c();
        }

        public void onFailure(String id, Throwable throwable) {
            FansRankListAnimationWidget.this.f();
        }
    }

    /* compiled from: FansRankListAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/FansRankListAnimationWidget$loadLightAnimation$lightListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "lightAnim", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        c() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 != null && ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                FansRankListAnimationWidget.this.m = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
            if (FansRankListAnimationWidget.this.m == null || FansRankListAnimationWidget.this.l == null) {
                FansRankListAnimationWidget.this.f();
            } else {
                FansRankListAnimationWidget.this.d();
            }
        }

        /* compiled from: FansRankListAnimationWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/FansRankListAnimationWidget$loadLightAnimation$lightListener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "onAnimationStart", "", "drawable", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            a() {
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                FansRankListAnimationWidget.this.e();
                com.bytedance.android.livesdk.log.h.a().a("livesdk_fansranklist_endanimation_show", new Object[0]);
            }
        }

        public void onFailure(String id, Throwable throwable) {
            FansRankListAnimationWidget.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new c(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveConfigSettingKeys.RANK_LIST_AWARD_WEBP_LIGHT;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.RANK_LIST_AWARD_WEBP_LIGHT");
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(eVar.a(Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"))).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.c;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationLight");
        }
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        com.facebook.fresco.animation.b.a aVar = this.l;
        if (aVar != null) {
            aVar.start();
        }
        com.facebook.fresco.animation.b.a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.start();
        }
        this.contentView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, "com.byted.broadcast.lite"), 4000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FansRankListAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FansRankListAnimationWidget.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        TextView textView = this.e;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 0);
        this.i = new ArrayList<>();
        TextView textView2 = this.e;
        if (textView2 == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.j, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = this.e;
        if (textView3 == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        textView3.setAlpha(0.0f);
        TextView textView4 = this.e;
        if (textView4 == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView4, "alpha", 0.0f, 1.0f);
        if (ofFloat != null) {
            ofFloat.setStartDelay(1300L);
            ofFloat.setDuration(200L);
        }
        TextView textView5 = this.e;
        if (textView5 == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView5, "alpha", 1.0f, 0.0f);
        if (ofFloat2 != null) {
            ofFloat2.setStartDelay(3300L);
            ofFloat2.setDuration(700L);
        }
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationContainer");
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(relativeLayout, "alpha", 1.0f, 0.0f);
        if (ofFloat3 != null) {
            ofFloat3.setStartDelay(3300L);
            ofFloat3.setDuration(700L);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        ArrayList<Animator> arrayList = this.i;
        if (arrayList != null) {
            arrayList.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        com.facebook.fresco.animation.b.a aVar = this.l;
        if (aVar != null) {
            aVar.stop();
        }
        com.facebook.fresco.animation.b.a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.stop();
        }
        this.l = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
        this.m = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
        this.j = "";
        TextView textView = this.e;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mAwardTextView");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.j, CharSequence.class, "com.byted.broadcast.lite"));
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mRankListAwardAnimationContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
    }

    private final void j() {
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        LottieAnimationView lottieAnimationView2 = this.f;
        if (lottieAnimationView2 == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(lottieAnimationView2, View.class, "com.byted.broadcast.lite"), 0);
        lottieAnimationView.setAnimation("ttlive_fans_rank_tip_lottie.json");
        lottieAnimationView.setImageAssetsFolder("images/");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    private final void k() {
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView2 = this.f;
        if (lottieAnimationView2 == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(lottieAnimationView2, View.class, "com.byted.broadcast.lite"), 8);
    }

    public void a_() {
        ArrayList<Animator> arrayList = this.i;
        if (arrayList != null) {
            Iterator<Animator> it = arrayList.iterator();
            while (it.hasNext()) {
                Animator animator = (Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, "com.byted.broadcast.lite");
                animator.cancel();
                animator.removeAllListeners();
            }
            arrayList.clear();
        }
        f();
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView2 = this.f;
        if (lottieAnimationView2 == null) {
            kotlin.jvm.internal.l.c("mFansRankListLottie");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(lottieAnimationView2, View.class, "com.byted.broadcast.lite"), 8);
    }
}
