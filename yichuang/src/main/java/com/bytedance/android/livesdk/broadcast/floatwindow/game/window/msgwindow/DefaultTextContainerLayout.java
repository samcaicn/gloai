package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DefaultTextContainerLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/DefaultTextContainerLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "msgCtx", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "getMsgCtx", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "setMsgCtx", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;)V", "onMeasure", "", "widthSpec", "heightSpec", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultTextContainerLayout extends FrameLayout {
    private LiveGameMsgContext a;

    public DefaultTextContainerLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 0, 12, null);
    }

    public /* synthetic */ DefaultTextContainerLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultTextContainerLayout(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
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
            r2.<init>(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.DefaultTextContainerLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* renamed from: getMsgCtx, reason: from getter */
    public final LiveGameMsgContext getA() {
        return this.a;
    }

    public final void setMsgCtx(LiveGameMsgContext liveGameMsgContext) {
        this.a = liveGameMsgContext;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        w<Integer> d;
        Integer num;
        LiveGameMsgContext liveGameMsgContext = this.a;
        int intValue = (liveGameMsgContext == null || (d = liveGameMsgContext.d()) == null || (num = (Integer) ZeusTransformUtils.preCheckCast(d.a(), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue();
        if (intValue > 0) {
            int size = View.MeasureSpec.getSize(heightSpec);
            if (size <= intValue * 1.2d) {
                heightSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            }
        }
        super.onMeasure(widthSpec, heightSpec);
    }
}
