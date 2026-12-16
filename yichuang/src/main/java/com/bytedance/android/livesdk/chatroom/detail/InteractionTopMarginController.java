package com.bytedance.android.livesdk.chatroom.detail;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: InteractionTopMarginController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/detail/InteractionTopMarginController;", "", "()V", "_marginView", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "value", "", "isRoomRunning", "()Z", "setRoomRunning", "(Z)V", "marginView", "getMarginView", "()Landroid/view/View;", "setMarginView", "(Landroid/view/View;)V", "", "orientation", "getOrientation", "()I", "setOrientation", "(I)V", "viewHeight", "getViewHeight", "setViewHeight", "update", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.detail.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractionTopMarginController {
    private int b;
    private boolean c;
    private WeakReference<View> a = new WeakReference<>(null);
    private int d = 1;

    public final View a() {
        return (View) ZeusTransformUtils.preCheckCast(this.a.get(), View.class, "com.byted.broadcast.lite");
    }

    public final void a(View view) {
        this.a.clear();
        this.a = new WeakReference<>(view);
        update();
    }

    public final void a(int i) {
        this.b = i;
        update();
    }

    public final void a(boolean z) {
        this.c = z;
        update();
    }

    public final void b(int i) {
        this.d = i;
        update();
    }

    private final void update() {
        View a = a();
        if (a != null) {
            a.setVisibility((this.c && this.d == 1) ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = a.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.b;
            }
        }
    }
}
