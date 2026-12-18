package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: AssetsFileCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.ss.ugc.live.a.a.a_.b {
    private Context a;
    private String b;

    public a(Context context) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = wrapperContext;
        this.b = wrapperContext.getDir("assets", 0).getAbsolutePath();
    }

    public String a(com.ss.ugc.live.a.a.c cVar) {
        return this.b + File.separator + cVar.e() + File.separator;
    }
}
