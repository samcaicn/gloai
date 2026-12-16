package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewStub;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveSendGiftAnimationViewWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u001f\u001a\u00020 2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\fJ*\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010#\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fJ\u0018\u0010%\u001a\u00020 2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\fJ\b\u0010&\u001a\u0004\u0018\u00010'J\u0006\u0010(\u001a\u00020\u0006J\u0016\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fJ\u0012\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u001aH\u0007J\u000e\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0016J\u0010\u0010/\u001a\u00020 2\b\u0010\u001e\u001a\u0004\u0018\u00010\bJ\u000e\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\u0006J\u0006\u00102\u001a\u00020 J\u0006\u00103\u001a\u00020 J\u000e\u00104\u001a\u00020 2\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u00020 2\u0006\u00105\u001a\u0002062\u0006\u0010,\u001a\u000208J\u0006\u00109\u001a\u00020 R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationViewWrapper;", "", "viewStub", "Landroid/view/ViewStub;", "(Landroid/view/ViewStub;)V", "colorRes", "", "diamond", "", "diyDefaultIcon", "Lcom/bytedance/android/live/base/model/ImageModel;", "diyIsL2R", "", "diyNeedAnim", "diyTargetBitmap", "Landroid/graphics/Bitmap;", "image", "inflated", "isGroup", "isL2R", "isLock", "mPanelDrawable", "Landroid/graphics/drawable/Drawable;", "needShowChangeIconAnim", "needShowDiy", "onTouchListener", "Landroid/view/View$OnTouchListener;", "send", "sendGiftView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationView;", "sendText", "bindData", "", "changeDIYIconAnim", "defaultIcon", "targetBitmap", "needAnim", "changeGiftImageAnim", "getGiftImage", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getVisibility", "setGroup", "group", "setOnTouchListener", "listener", "setPanelBgDrawable", "drawable", "setSendText", "setVisibility", "visibility", "startDefaultSelectAnimation", "startLocateAnimation", "startNormalSelectAnimation", "scaleParam", "", "startNormalSelectAnimatorWithListener", "Landroid/animation/Animator$AnimatorListener;", "stopAnimation", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSendGiftAnimationViewWrapper {
    private boolean a;
    private LiveSendGiftAnimationView b;
    private String c;
    private ImageModel d;
    private String e = "";
    private int f = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond"));
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private View.OnTouchListener l;
    private boolean m;
    private ImageModel n;
    private Bitmap o;
    private boolean p;
    private boolean q;
    private final ViewStub r;

    public LiveSendGiftAnimationViewWrapper(ViewStub viewStub) {
        this.r = viewStub;
        String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
        kotlin.jvm.internal.l.b(a, "ResUtil.getString(R.string.ttlive_giving)");
        this.g = a;
    }

    public final void a(int i) {
        if (this.a) {
            LiveSendGiftAnimationView liveSendGiftAnimationView = this.b;
            if (liveSendGiftAnimationView != null) {
                liveSendGiftAnimationView.setVisibility(i);
                return;
            }
            return;
        }
        if (i == 0) {
            ViewStub viewStub = this.r;
            View inflate = viewStub != null ? viewStub.inflate() : null;
            if (ZeusTransformUtils.instanceOf(inflate, LiveSendGiftAnimationView.class)) {
                this.b = (LiveSendGiftAnimationView) ZeusTransformUtils.preCheckCast(inflate, LiveSendGiftAnimationView.class, "com.byted.broadcast.lite");
            }
            this.a = true;
            LiveSendGiftAnimationView liveSendGiftAnimationView2 = this.b;
            if (liveSendGiftAnimationView2 != null) {
                liveSendGiftAnimationView2.setOnTouchListener(this.l);
                liveSendGiftAnimationView2.setSendText(this.c);
                liveSendGiftAnimationView2.a(liveSendGiftAnimationView2.b(), this.h);
                liveSendGiftAnimationView2.a(this.d, this.e, this.f, this.g, this.h);
                if (this.j) {
                    liveSendGiftAnimationView2.a(this.d, this.k);
                }
                if (this.m) {
                    liveSendGiftAnimationView2.a(this.n, this.o, this.p, this.q);
                }
            }
        }
    }

    public final int a() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return 8;
        }
        return liveSendGiftAnimationView.getVisibility();
    }

    public final void a(ImageModel imageModel, String str, int i, String str2, boolean z) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        kotlin.jvm.internal.l.d(str, "diamond");
        kotlin.jvm.internal.l.d(str2, "send");
        if (this.a && (liveSendGiftAnimationView = this.b) != null) {
            liveSendGiftAnimationView.a(imageModel, str, i, str2, z);
        }
        this.d = imageModel;
        this.e = str;
        this.f = i;
        this.g = str2;
        this.h = z;
    }

    public final void b() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return;
        }
        liveSendGiftAnimationView.c();
    }

    public final void c() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return;
        }
        liveSendGiftAnimationView.a();
    }

    public final void a(float f) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return;
        }
        liveSendGiftAnimationView.a(f);
    }

    public final HSImageView d() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return null;
        }
        return liveSendGiftAnimationView.getGiftImage();
    }

    public final void a(float f, Animator.AnimatorListener animatorListener) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(animatorListener2, "listener");
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return;
        }
        liveSendGiftAnimationView.a(f, animatorListener2);
    }

    public final void a(boolean z, boolean z2) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (this.a && (liveSendGiftAnimationView = this.b) != null) {
            liveSendGiftAnimationView.a(z, z2);
        }
        this.i = z;
        this.h = z2;
    }

    public final void a(ImageModel imageModel, boolean z) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.a || (liveSendGiftAnimationView = this.b) == null) {
            return;
        }
        liveSendGiftAnimationView.a(imageModel, z);
    }
}
