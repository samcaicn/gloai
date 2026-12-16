package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.h;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CommonIconEntryView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconEntryView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setLayers", "", "bgImageUrl", "", "imageLayers", "Lcom/bytedance/android/live/base/model/ShortTouchInfo$ShortTouchImageLayers;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonIconEntryView extends FrameLayout {
    public static final a a = new a(null);

    public /* synthetic */ CommonIconEntryView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommonIconEntryView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.<init>(r3, r4, r5)
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r4 = 80
            int r4 = com.bytedance.android.live.core.utils.ay.b(r4)
            r5 = 96
            int r5 = com.bytedance.android.live.core.utils.ay.b(r5)
            r3.<init>(r4, r5)
            r2.setLayoutParams(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconEntryView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(String str, h.a aVar) {
        l.d(str, "bgImageUrl");
        HSImageView hSImageView = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        hSImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hSImageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(str).a(ImageView.ScaleType.FIT_XY).a((ImageView) ZeusTransformUtils.preCheckCast(hSImageView, ImageView.class, "com.byted.broadcast.lite"));
        addView((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
        if (aVar != null) {
            if (aVar.b > 0 && aVar.c > 0) {
                UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), ay.b(aVar.b), ay.b(aVar.c));
            }
            List list = aVar.a;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    h.a.a aVar2 = (h.a.a) ZeusTransformUtils.preCheckCast(it.next(), h.a.a.class, "com.byted.broadcast.lite");
                    HSImageView hSImageView2 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ay.b(aVar2.d), ay.b(aVar2.e));
                    layoutParams.leftMargin = ay.b(aVar2.b);
                    layoutParams.topMargin = ay.b(aVar2.c);
                    hSImageView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hSImageView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(aVar2.a).c(ay.b(aVar2.f)).a(ImageView.ScaleType.FIT_XY).a((ImageView) ZeusTransformUtils.preCheckCast(hSImageView2, ImageView.class, "com.byted.broadcast.lite"));
                    addView((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: CommonIconEntryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconEntryView$Companion;", "", "()V", "DEFAULT_HEIGHT", "", "DEFAULT_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
