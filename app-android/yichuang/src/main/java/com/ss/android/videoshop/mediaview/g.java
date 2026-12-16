package com.ss.android.videoshop.mediaview;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoViewFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private int a = 0;

    public IVideoViewContainer a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.a == 0) {
            return new TextureContainerLayout(context2);
        }
        return new e(context2);
    }

    public int getType() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }
}
