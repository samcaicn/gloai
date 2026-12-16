package com.bytedance.android.livesdk.gift.platform.core.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class SendGiftAnimationView extends RelativeLayout implements WeakHandler.IHandler {
    private Context a;
    private TextView b;
    private HSImageView c;
    private TextView d;
    private TextView e;
    private Handler f;

    public void handleMsg(Message message) {
    }

    public SendGiftAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SendGiftAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.a = r3
            com.bytedance.common.utility.collection.WeakHandler r3 = new com.bytedance.common.utility.collection.WeakHandler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4, r2)
            r2.f = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.ui.SendGiftAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a() {
        ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.ttlive_item_gift_animation, "layout", "ttlive_item_gift_animation"), this, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cover, "id", "cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.donate, "id", "donate")), TextView.class, "com.byted.broadcast.lite");
    }
}
