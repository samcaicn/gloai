package com.bytedance.android.livesdk.activityk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.chatroom.widget.AnimationLayer;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* compiled from: ActivityKTaskAnimHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private ObjectAnimator a;
    private AnimatorSet b;
    private boolean c = false;
    private AnimationLayer d;
    private Disposable e;
    private Rect f;

    /* compiled from: ActivityKTaskAnimHelper.java */
    /* renamed from: com.bytedance.android.livesdk.activityk.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0037a {
        void a();
    }

    public a(AnimationLayer animationLayer) {
        this.d = animationLayer;
    }

    public void a(ShortTermIcon shortTermIcon, IShortTermIndicatorManager iShortTermIndicatorManager, InterfaceC0037a interfaceC0037a) {
        IShortTermIndicatorManager iShortTermIndicatorManager2 = (IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        InterfaceC0037a interfaceC0037a2 = (InterfaceC0037a) ZeusTransformUtils.wrapperContextForParams(interfaceC0037a, InterfaceC0037a.class, "com.byted.broadcast.lite");
        final View a = this.d.a(ZeusTransformUtils.mapRes(R.layout.ttlive_view_activityk_task, "layout", "ttlive_view_activityk_task"));
        a.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_count_down, "id", "layout_activityk_count_down")).setVisibility(8);
        a.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_go, "id", "layout_activityk_go")).setVisibility(8);
        a.findViewById(ZeusTransformUtils.mapRes(R.id.bg_activityk_preview, "id", "bg_activityk_preview")).setVisibility(0);
        int[] iArr = new int[2];
        this.d.getLocationOnScreen(iArr);
        this.c = true;
        a(this.a);
        a(this.b);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(a.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.topMargin = an.a(160.0f);
        marginLayoutParams.leftMargin = an.a(30.0f);
        marginLayoutParams.width = an.a(28.0f);
        marginLayoutParams.width = an.a(36.0f);
        a.setLayoutParams(marginLayoutParams);
        a.setScaleX(2.7142856f);
        a.setScaleY(2.5555556f);
        a.setTranslationY(0.0f);
        a.setTranslationX(0.0f);
        Single<Rect> a2 = a(shortTermIcon, iShortTermIndicatorManager2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a, "translationX", -137.0f, a.getTranslationX());
        this.a = ofFloat;
        ofFloat.setDuration(330L);
        this.a.addListener(new AnimatorListenerAdapter(this, iArr, a, interfaceC0037a2) { // from class: com.bytedance.android.livesdk.activityk.a.1
            final /* synthetic */ int[] a;
            final /* synthetic */ View b;
            final /* synthetic */ InterfaceC0037a c;
            final /* synthetic */ a d;

            {
                InterfaceC0037a interfaceC0037a3 = (InterfaceC0037a) ZeusTransformUtils.wrapperContextForParams(interfaceC0037a2, InterfaceC0037a.class, "com.byted.broadcast.lite");
                this.d = this;
                this.c = interfaceC0037a3;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.d.a.removeAllListeners();
                int a3 = an.a(30.0f) + this.a[0];
                int a4 = an.a(160.0f) + this.a[1];
                int a5 = an.a(2.0f) + this.d.f.left;
                int a6 = an.a(4.0f) + this.d.f.top;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.b, "translationX", 0.0f, a5 - a3);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.b, "translationY", 0.0f, a6 - a4);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.b, "scaleX", 2.7142856f, 1.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.b, "scaleY", 2.5555556f, 1.0f);
                ofFloat2.setDuration(330L);
                ofFloat3.setDuration(330L);
                ofFloat4.setDuration(330L);
                ofFloat5.setDuration(330L);
                a aVar = this.d;
                aVar.a(aVar.b);
                this.d.b = new AnimatorSet();
                this.d.b.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.d.b.setStartDelay(1330L);
                this.d.b.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.activityk.a.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        AnonymousClass1.this.d.c = false;
                        AnonymousClass1.this.d.d.removeView(AnonymousClass1.this.b);
                        if (AnonymousClass1.this.c != null) {
                            AnonymousClass1.this.c.a();
                        }
                    }
                });
                this.d.b.start();
            }
        });
        this.e = a2.subscribe(new Consumer<Rect>() { // from class: com.bytedance.android.livesdk.activityk.a.2
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Rect) ZeusTransformUtils.preCheckCast(obj, Rect.class, "com.byted.broadcast.lite"));
            }

            public void a(Rect rect) throws Exception {
                a.this.f = rect;
                a.setVisibility(0);
                a.this.a.start();
            }
        });
    }

    public void a(Rect rect, InterfaceC0037a interfaceC0037a) {
        InterfaceC0037a interfaceC0037a2 = (InterfaceC0037a) ZeusTransformUtils.wrapperContextForParams(interfaceC0037a, InterfaceC0037a.class, "com.byted.broadcast.lite");
        View a = this.d.a(ZeusTransformUtils.mapRes(R.layout.ttlive_view_activityk_task, "layout", "ttlive_view_activityk_task"));
        a.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_count_down, "id", "layout_activityk_count_down")).setVisibility(8);
        a.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_go, "id", "layout_activityk_go")).setVisibility(8);
        a.findViewById(ZeusTransformUtils.mapRes(R.id.bg_activityk_preview, "id", "bg_activityk_preview")).setVisibility(0);
        int[] iArr = new int[2];
        this.d.getLocationOnScreen(iArr);
        this.c = true;
        a(this.a);
        a(this.b);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(a.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.topMargin = an.a(160.0f);
        marginLayoutParams.leftMargin = an.a(30.0f);
        marginLayoutParams.width = an.a(28.0f);
        marginLayoutParams.width = an.a(36.0f);
        a.setLayoutParams(marginLayoutParams);
        a.setScaleX(2.7142856f);
        a.setScaleY(2.5555556f);
        a.setTranslationY(0.0f);
        a.setTranslationX(0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a, "translationX", -137.0f, a.getTranslationX());
        this.a = ofFloat;
        ofFloat.setDuration(330L);
        this.a.addListener(new AnimatorListenerAdapter(this, iArr, rect, a, interfaceC0037a2) { // from class: com.bytedance.android.livesdk.activityk.a.3
            final /* synthetic */ int[] a;
            final /* synthetic */ Rect b;
            final /* synthetic */ View c;
            final /* synthetic */ InterfaceC0037a d;
            final /* synthetic */ a e;

            {
                InterfaceC0037a interfaceC0037a3 = (InterfaceC0037a) ZeusTransformUtils.wrapperContextForParams(interfaceC0037a2, InterfaceC0037a.class, "com.byted.broadcast.lite");
                this.e = this;
                this.d = interfaceC0037a3;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.e.a.removeAllListeners();
                int a2 = an.a(30.0f) + this.a[0];
                int a3 = an.a(160.0f) + this.a[1];
                int a4 = an.a(2.0f) + this.b.left;
                int a5 = an.a(2.0f) + this.b.top;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.c, "translationX", 0.0f, a4 - a2);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.c, "translationY", 0.0f, a5 - a3);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.c, "scaleX", 2.7142856f, 1.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.c, "scaleY", 2.5555556f, 1.0f);
                ofFloat2.setDuration(330L);
                ofFloat3.setDuration(330L);
                ofFloat4.setDuration(330L);
                ofFloat5.setDuration(330L);
                a aVar = this.e;
                aVar.a(aVar.b);
                this.e.b = new AnimatorSet();
                this.e.b.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.e.b.setStartDelay(1330L);
                this.e.b.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.activityk.a.3.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        AnonymousClass3.this.e.c = false;
                        AnonymousClass3.this.e.d.removeView(AnonymousClass3.this.c);
                        if (AnonymousClass3.this.d != null) {
                            AnonymousClass3.this.d.a();
                        }
                    }
                });
                this.e.b.start();
            }
        });
        this.a.start();
        a.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
            animator.end();
        }
    }

    private Single<Rect> a(ShortTermIcon shortTermIcon, IShortTermIndicatorManager iShortTermIndicatorManager) {
        return ShortTermIndicatorUtils.a((IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite"), shortTermIcon);
    }

    public void a() {
        a(this.a);
        a(this.b);
    }
}
