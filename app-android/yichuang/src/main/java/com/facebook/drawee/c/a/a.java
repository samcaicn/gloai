package com.facebook.drawee.c.a;

import android.graphics.drawable.Animatable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.b.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ImageLoadingTimeControllerListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends c {
    private long a;
    private long b;

    @Nullable
    private b c;

    public a(@Nullable b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = -1L;
        this.b = -1L;
        this.c = bVar2;
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onSubmit(String str, Object obj) {
        this.a = System.currentTimeMillis();
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable) {
        long currentTimeMillis = System.currentTimeMillis();
        this.b = currentTimeMillis;
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(currentTimeMillis - this.a);
        }
    }
}
