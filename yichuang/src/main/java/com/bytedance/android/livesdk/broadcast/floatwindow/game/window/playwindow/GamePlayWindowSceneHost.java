package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.view.View;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.FrameLayoutSceneHost;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: GamePlayWindowSceneHost.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/GamePlayWindowSceneHost;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/FrameLayoutSceneHost;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "maxHeight", "", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GamePlayWindowSceneHost extends FrameLayoutSceneHost {
    private final int a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GamePlayWindowSceneHost(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            r1 = r8
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r8 = "context"
            kotlin.jvm.internal.l.d(r1, r8)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 14
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8 = 382(0x17e, float:5.35E-43)
            int r8 = com.bytedance.android.live.core.utils.ay.b(r8)
            r7.a = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.GamePlayWindowSceneHost.<init>(android.content.Context):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int makeMeasureSpec;
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode == 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a, Integer.MIN_VALUE);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(heightMeasureSpec), this.a), mode);
        }
        super.onMeasure(widthMeasureSpec, makeMeasureSpec);
    }
}
