package com.bytedance.android.livesdk.gift.platform.business.toolbar;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.drawee.b.e;
import com.facebook.imagepipeline.g.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarGiftBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000*\u0001\u0001\u001a2\u0010\u0003\u001a\f\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u00050\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\r"}, d2 = {"frescoNoPlayControllerListener", "com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$frescoNoPlayControllerListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$frescoNoPlayControllerListener$1;", "createFrescoPlayOnceControllerListener", "Lcom/facebook/drawee/controller/ControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onStart", "Lkotlin/Function0;", "", "onEnd", "isImageModelEffective", "", "Lcom/bytedance/android/live/base/model/ImageModel;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c {
    private static final b a = new b();

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$createFrescoPlayOnceControllerListener$3", "Lcom/facebook/drawee/controller/BaseControllerListener;", "", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.facebook.drawee.b.c<Object> {
        final /* synthetic */ Function0 a;
        final /* synthetic */ Function0 b;

        a(Function0 function0, Function0 function02) {
            Function0 function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            Function0 function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
            this.a = function03;
            this.b = function04;
        }

        /* compiled from: ToolbarGiftBehavior.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$createFrescoPlayOnceControllerListener$3$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "lastFrame", "", "onAnimationFrame", "", "drawable2", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "onAnimationStart", "onAnimationStop", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0115a extends com.facebook.fresco.animation.b.c {
            final /* synthetic */ a a;
            final /* synthetic */ Animatable b;
            private int c;

            C0115a(a aVar, Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                this.a = aVar;
                this.b = animatable2;
                this.c = -1;
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                this.a.a.invoke();
            }

            public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                this.a.b.invoke();
            }

            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
                if (i < this.c) {
                    this.b.stop();
                }
                this.c = i;
            }
        }

        public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new C0115a(this, animatable2), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
            if (animatable2 != null) {
                animatable2.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e<? super f> b(Function0<ab> function0, Function0<ab> function02) {
        return (e) ZeusTransformUtils.preCheckCast(new a((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$frescoNoPlayControllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.facebook.drawee.b.c<Object> {
        b() {
        }

        /* compiled from: ToolbarGiftBehavior.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehaviorKt$frescoNoPlayControllerListener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "onAnimationStart", "", "drawable2", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            final /* synthetic */ Animatable a;

            a(Animatable animatable) {
                this.a = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                this.a.stop();
            }
        }

        public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(animatable2), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
            if (animatable2 != null) {
                animatable2.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(ImageModel imageModel) {
        boolean z;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(imageModel.getUri(), CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || imageModel.getUrls().isEmpty()) {
            return false;
        }
        List urls = imageModel.getUrls();
        l.b(urls, "this.urls");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(urls, Iterable.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                l.b(str, IHostAction.BUNDLE_URL);
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        return !z;
    }
}
