package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveProgressView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends FrameLayout {
    private HSImageView a;
    private HSImageView b;

    public g(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        a();
    }

    private void a() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_progress, "layout", "ttlive_view_progress"), this, true, "com.byted.broadcast.lite");
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anim_center, "id", "anim_center")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anim_point, "id", "anim_point")), HSImageView.class, "com.byted.broadcast.lite");
        this.a.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a("asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_center.webp").c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        this.b.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a("asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_point.webp").c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }
}
