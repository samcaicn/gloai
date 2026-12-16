package com.bytedance.android.livesdk.feed.drawercategory.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ViewSwitcher;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: NoticeViewSwitcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/ui/NoticeViewSwitcher;", "Landroid/widget/ViewSwitcher;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "addView", "", "child", "Landroid/view/View;", "index", "", "params", "Landroid/view/ViewGroup$LayoutParams;", "setCurrentText", "text", "", "setText", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NoticeViewSwitcher extends ViewSwitcher {
    public NoticeViewSwitcher(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        setFactory((ViewSwitcher.ViewFactory) ZeusTransformUtils.preCheckCast(new ViewSwitcher.ViewFactory() { // from class: com.bytedance.android.livesdk.feed.drawercategory.ui.NoticeViewSwitcher.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public /* synthetic */ View makeView() {
                return (View) ZeusTransformUtils.preCheckCast(a(), View.class, "com.byted.broadcast.lite");
            }

            public final NoticeView a() {
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NoticeViewSwitcher.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context2, "getContext()");
                return new NoticeView(context2, null, 0, 6, null);
            }
        }, ViewSwitcher.ViewFactory.class, "com.byted.broadcast.lite"));
        setInAnimation(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.anim_text_in, "anim", "anim_text_in")));
        setOutAnimation(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.anim_text_out, "anim", "anim_text_out")));
    }

    @Override // android.widget.ViewSwitcher, android.widget.ViewAnimator, android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (!ZeusTransformUtils.instanceOf(child, NoticeView.class)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("NoticeViewSwitcher children must be instances of NoticeView".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        super.addView(child, index, params);
    }

    public final void setText(CharSequence text) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(text, CharSequence.class, "com.byted.broadcast.lite");
        View nextView = getNextView();
        if (nextView == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.drawercategory.ui.NoticeView");
        }
        ((NoticeView) ZeusTransformUtils.preCheckCast(nextView, NoticeView.class, "com.byted.broadcast.lite")).setText(charSequence);
        showNext();
    }

    public final void setCurrentText(CharSequence text) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(text, CharSequence.class, "com.byted.broadcast.lite");
        View currentView = getCurrentView();
        if (currentView == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.drawercategory.ui.NoticeView");
        }
        ((NoticeView) ZeusTransformUtils.preCheckCast(currentView, NoticeView.class, "com.byted.broadcast.lite")).setText(charSequence);
    }
}
