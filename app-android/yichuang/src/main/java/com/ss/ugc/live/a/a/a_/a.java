package com.ss.ugc.live.a.a.a_;

import android.content.Context;
import com.ss.ugc.live.a.a.c_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: DefaultFileCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements b {
    private Context a;
    private String b;

    public a(Context context) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = wrapperContext;
        this.b = wrapperContext.getDir("gift_resource", 0).getAbsolutePath();
    }

    @Override // com.ss.ugc.live.a.a.a_.b
    public String a(c cVar) {
        return this.b + File.separator + cVar.a() + File.separator + cVar.e() + File.separator;
    }
}
