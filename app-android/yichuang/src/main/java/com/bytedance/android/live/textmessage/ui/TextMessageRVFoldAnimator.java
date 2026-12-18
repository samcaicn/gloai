package com.bytedance.android.live.textmessage.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.textmessage.viewholder.f;
import com.bytedance.android.live.textmessage.viewholder.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TextMessageRVFoldAnimator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0016J<\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001bH\u0016J2\u0010&\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001bH\u0016J\u0012\u0010'\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J\u001e\u0010(\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0016J\u0006\u0010,\u001a\u00020-J\u001a\u0010.\u001a\u00020-2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010/\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J\b\u00100\u001a\u00020-H\u0016J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000202H\u0002J\b\u00104\u001a\u000202H\u0002J\b\u00105\u001a\u00020\u0007H\u0016J\b\u00106\u001a\u00020\u0007H\u0016J\u0010\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u000fH\u0002J\u0010\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020\u0007H\u0016J\b\u0010;\u001a\u00020-H\u0002J\b\u0010<\u001a\u00020-H\u0016J\u0010\u0010=\u001a\u00020-2\u0006\u0010>\u001a\u00020\u0019H\u0016J\b\u0010?\u001a\u00020\u001bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/bytedance/android/live/textmessage/ui/TextMessageRVFoldAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "Lcom/bytedance/android/live/textmessage/foldstrategy/v2/IFoldUIState;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "(Landroid/support/v7/widget/RecyclerView;)V", "foldAnimationRunning", "", "foldAnimatorSet", "Landroid/animation/AnimatorSet;", "newContent", "Landroid/widget/TextView;", "newInAnimator", "Landroid/animation/ObjectAnimator;", "newVH", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "nextNoAnim", "getNextNoAnim", "()Z", "setNextNoAnim", "(Z)V", "oldContent", "oldOutAnimator", "oldVH", "outterListner", "Landroid/animation/Animator$AnimatorListener;", "totalFoldTimeMS", "", "valid", "animateAdd", "viewHolder", "animateChange", "oldViewHolder", "newViewHolder", "i", "i1", "i2", "i3", "animateMove", "animateRemove", "canReuseUpdatedViewHolder", "payloads", "", "", "destroy", "", "dispatchChangeFinish", "endAnimation", "endAnimations", "getHoldAnimDuration", "", "getInAnimDuration", "getOutAnimDuration", "isRunning", "isRunningAnimation", "properVH", "vh", "recordNextNoAnim", "need", "resetVH", "runPendingAnimations", "setOnAnimListener", "listener", "validToPlayAnim", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.ui.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextMessageRVFoldAnimator extends SimpleItemAnimator implements com.bytedance.android.live.textmessage.foldstrategy.a.a {
    private final int a;
    private AnimatorSet b;
    private ObjectAnimator c;
    private ObjectAnimator d;
    private TextView e;
    private TextView f;
    private RecyclerView.ViewHolder g;
    private RecyclerView.ViewHolder h;
    private boolean i;
    private Animator.AnimatorListener j;
    private boolean k;
    private boolean l;
    private final RecyclerView m;

    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder) {
        l.d(viewHolder, "viewHolder");
        return false;
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<Object> payloads) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(payloads, List.class, "com.byted.broadcast.lite");
        l.d(viewHolder, "viewHolder");
        l.d(list, "payloads");
        return false;
    }

    public final void d() {
        this.k = false;
        this.j = (Animator.AnimatorListener) ZeusTransformUtils.preCheckCast((Object) null, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.invalidate();
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setTranslationY(0.0f);
        }
        TextView textView5 = this.f;
        if (textView5 != null) {
            textView5.invalidate();
        }
        this.h = (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        this.g = (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
        this.c = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
        this.d = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
        this.b = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final boolean a(RecyclerView.ViewHolder viewHolder) {
        return ZeusTransformUtils.instanceOf(viewHolder, glide.class) || ZeusTransformUtils.instanceOf(viewHolder, g.class);
    }

    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null) {
            return false;
        }
        dispatchRemoveFinished(viewHolder);
        return false;
    }

    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null) {
            return false;
        }
        dispatchAddFinished(viewHolder);
        return false;
    }

    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i1, int i2, int i3) {
        if (viewHolder == null) {
            return false;
        }
        dispatchMoveFinished(viewHolder);
        return false;
    }

    public final void a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder != null) {
            dispatchChangeFinished(viewHolder, true);
        }
        if (viewHolder2 == null || !(!l.a(viewHolder2, viewHolder))) {
            return;
        }
        dispatchChangeFinished(viewHolder2, false);
    }

    private final long f() {
        return (long) (this.a * 0.3d);
    }

    private final long g() {
        return (long) (this.a * 0.4d);
    }

    private final long h() {
        return (long) (this.a * 0.3d);
    }

    public boolean animateChange(RecyclerView.ViewHolder oldViewHolder, RecyclerView.ViewHolder newViewHolder, int i, int i1, int i2, int i3) {
        if (oldViewHolder == null || newViewHolder == null) {
            a(oldViewHolder, newViewHolder);
            return false;
        }
        if (this.i || !a(oldViewHolder) || !a(newViewHolder)) {
            a(oldViewHolder, newViewHolder);
            return false;
        }
        int mapRes = ZeusTransformUtils.instanceOf(oldViewHolder, g.class) ? ZeusTransformUtils.mapRes(R.id.pre_layout_text_view, "id", "pre_layout_text_view") : ZeusTransformUtils.mapRes(R.id.text, "id", "text");
        int mapRes2 = ZeusTransformUtils.instanceOf(newViewHolder, g.class) ? ZeusTransformUtils.mapRes(R.id.pre_layout_text_view, "id", "pre_layout_text_view") : ZeusTransformUtils.mapRes(R.id.text, "id", "text");
        this.g = oldViewHolder;
        this.h = newViewHolder;
        this.e = (TextView) ZeusTransformUtils.preCheckCast(oldViewHolder.itemView.findViewById(mapRes), TextView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(newViewHolder.itemView.findViewById(mapRes2), TextView.class, "com.byted.broadcast.lite");
        this.f = textView;
        if (this.e == null || textView == null) {
            this.c = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
            this.d = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
            a(oldViewHolder, newViewHolder);
            return false;
        }
        if (textView == null) {
            l.a();
        }
        int size = View.MeasureSpec.getSize(textView.getMeasuredHeight());
        if (this.l) {
            this.l = false;
            a(this.g, this.h);
            e();
            Animator.AnimatorListener animatorListener = this.j;
            if (animatorListener != null) {
                animatorListener.onAnimationEnd(null);
            }
            return false;
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setTranslationY(size);
        }
        TextView textView4 = this.e;
        if (textView4 == null) {
            l.a();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(textView4, "alpha", 1.0f, 0.0f).setDuration(f());
        this.c = duration;
        if (duration != null) {
            duration.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView5 = this.f;
        if (textView5 == null) {
            l.a();
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(textView5, "translationY", size, 0.0f).setDuration(g());
        this.d = duration2;
        if (duration2 != null) {
            duration2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(size), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        this.i = true;
        return true;
    }

    /* compiled from: TextMessageRVFoldAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/textmessage/ui/TextMessageRVFoldAnimator$animateChange$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.ui.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.e;
            if (textView != null) {
                textView.setAlpha(0.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.e;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.e;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
        }
    }

    /* compiled from: TextMessageRVFoldAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/textmessage/ui/TextMessageRVFoldAnimator$animateChange$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.ui.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ int b;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        b(int i) {
            this.b = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.f;
            if (textView != null) {
                textView.setTranslationY(0.0f);
            }
            TextView textView2 = TextMessageRVFoldAnimator.this.f;
            if (textView2 != null) {
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.f;
            if (textView != null) {
                textView.setTranslationY(0.0f);
            }
            TextView textView2 = TextMessageRVFoldAnimator.this.f;
            if (textView2 != null) {
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            TextView textView = TextMessageRVFoldAnimator.this.f;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            TextView textView2 = TextMessageRVFoldAnimator.this.f;
            if (textView2 != null) {
                textView2.setTranslationY(this.b);
            }
        }
    }

    public void runPendingAnimations() {
        if (this.c == null || this.d == null) {
            this.i = false;
            a(this.g, this.h);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator == null) {
            l.a();
        }
        arrayList.add(objectAnimator);
        ObjectAnimator objectAnimator2 = this.d;
        if (objectAnimator2 == null) {
            l.a();
        }
        arrayList.add(objectAnimator2);
        TextView textView = this.f;
        if (textView != null) {
            if (textView == null) {
                l.a();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 1.0f);
            l.b(ofFloat, "ObjectAnimator.ofFloat(n…t!!, \"alpha\", 1.0f, 1.0f)");
            ofFloat.setDuration(h());
            arrayList.add(ofFloat);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        if (animatorSet != null) {
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null) {
            animatorSet2.playSequentially((List<Animator>) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        RecyclerView.ViewHolder viewHolder = this.g;
        if (viewHolder != null) {
            dispatchChangeStarting(viewHolder, true);
            if (this.h == null || !(!l.a(this.g, r0))) {
                return;
            }
            dispatchChangeStarting(this.h, false);
        }
    }

    /* compiled from: TextMessageRVFoldAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/textmessage/ui/TextMessageRVFoldAnimator$runPendingAnimations$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.ui.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            l.d(animation, "animation");
            Animator.AnimatorListener animatorListener = TextMessageRVFoldAnimator.this.j;
            if (animatorListener != null) {
                animatorListener.onAnimationStart(animation);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            if (TextMessageRVFoldAnimator.this.k) {
                TextMessageRVFoldAnimator textMessageRVFoldAnimator = TextMessageRVFoldAnimator.this;
                textMessageRVFoldAnimator.a(textMessageRVFoldAnimator.g, TextMessageRVFoldAnimator.this.h);
                TextMessageRVFoldAnimator.this.i = false;
                Animator.AnimatorListener animatorListener = TextMessageRVFoldAnimator.this.j;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animation);
                }
                TextMessageRVFoldAnimator.this.e();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            l.d(animation, "animation");
            if (TextMessageRVFoldAnimator.this.k) {
                TextMessageRVFoldAnimator textMessageRVFoldAnimator = TextMessageRVFoldAnimator.this;
                textMessageRVFoldAnimator.a(textMessageRVFoldAnimator.g, TextMessageRVFoldAnimator.this.h);
                TextMessageRVFoldAnimator.this.i = false;
                Animator.AnimatorListener animatorListener = TextMessageRVFoldAnimator.this.j;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animation);
                }
                TextMessageRVFoldAnimator.this.e();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Animator.AnimatorListener animatorListener;
            l.d(animation, "animation");
            if (TextMessageRVFoldAnimator.this.k && (animatorListener = TextMessageRVFoldAnimator.this.j) != null) {
                animatorListener.onAnimationRepeat(animation);
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
    /* renamed from: a, reason: from getter */
    public boolean getI() {
        return this.i;
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
    public void a(boolean z) {
        this.l = !z;
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
    public int b() {
        if (!ZeusTransformUtils.instanceOf(this.m.getLayoutManager(), LinearLayoutManager.class) || this.m.getAdapter() == null) {
            return 0;
        }
        RecyclerView.LayoutManager layoutManager = this.m.getLayoutManager();
        if (layoutManager == null) {
            throw new u("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
        }
        int findLastVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
        RecyclerView.Adapter adapter = this.m.getAdapter();
        if (adapter == null) {
            l.a();
        }
        l.b(adapter, "parent.adapter!!");
        return findLastVisibleItemPosition == adapter.getItemCount() + (-1) ? 0 : -1;
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
    public void a(Animator.AnimatorListener animatorListener) {
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        l.d(animatorListener2, "listener");
        this.j = animatorListener2;
    }

    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        AnimatorSet animatorSet;
        l.d(viewHolder, "viewHolder");
        if (l.a(viewHolder, this.h) || l.a(viewHolder, this.g)) {
            if (this.i && (animatorSet = this.b) != null) {
                animatorSet.cancel();
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
            }
            this.i = false;
        }
    }

    public void endAnimations() {
        AnimatorSet animatorSet;
        if (this.i && (animatorSet = this.b) != null) {
            animatorSet.cancel();
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
        }
        this.i = false;
    }

    public boolean isRunning() {
        return this.i;
    }
}
