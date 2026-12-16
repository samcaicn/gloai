package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DrawGameIndicatorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u0016\u001a\u00020\u00142\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00142\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001c\u001a\u00020\u0014H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/DrawGameIndicatorWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "countDownView", "Landroid/widget/TextView;", "getCountDownView", "()Landroid/widget/TextView;", "setCountDownView", "(Landroid/widget/TextView;)V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "getLayoutId", "", "onChanged", "", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawGameIndicatorWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private ImageView a;
    private TextView b;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_draw_game_indicator_layout, "layout", "ttlive_draw_game_indicator_layout");
    }

    public void a(Object[] objArr) {
        this.a = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.indicator_image, "id", "indicator_image")), ImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.countdown_text, "id", "countdown_text")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_broadcast_draw_game_tick", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a("cmd_finish_draw_dialog", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        if (aVar3 != null) {
            aVar3.a("cmd_show_draw_indicator", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        View view = this.contentView;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DrawGameIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.ies.sdk.widgets.a aVar = DrawGameIndicatorWidget.this.dataCenter;
            if (aVar != null) {
                aVar.a("cmd_broadcast_draw_and_guess_click", 0);
            }
        }
    }

    public void a_() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_broadcast_draw_game_tick")) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite");
            if (num != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                boolean z = intValue > 0;
                if (!z) {
                    if (z) {
                        return;
                    }
                    UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), 0);
                    UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 8);
                    return;
                }
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), 8);
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
                TextView textView = this.b;
                if (textView != null) {
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(intValue), CharSequence.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "cmd_finish_draw_dialog")) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 8);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
        } else if (kotlin.jvm.internal.l.a(dVar.a(), "cmd_show_draw_indicator")) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 0);
        }
    }
}
