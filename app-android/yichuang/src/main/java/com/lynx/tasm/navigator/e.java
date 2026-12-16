package com.lynx.tasm.navigator;

import android.util.LruCache;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxRouteLruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e extends LruCache<d, LynxView> {
    private a a;

    /* compiled from: LynxRouteLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(LynxView lynxView);
    }

    public LynxView a(d dVar) {
        return null;
    }

    @Override // android.util.LruCache
    public /* synthetic */ LynxView create(d dVar) {
        return a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    @Override // android.util.LruCache
    public /* synthetic */ void entryRemoved(boolean z, d dVar, LynxView lynxView, LynxView lynxView2) {
        a(z, (d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"), (LynxView) ZeusTransformUtils.preCheckCast(lynxView, LynxView.class, "com.byted.broadcast.lite"), (LynxView) ZeusTransformUtils.preCheckCast(lynxView2, LynxView.class, "com.byted.broadcast.lite"));
    }

    public void a(boolean z, d dVar, LynxView lynxView, LynxView lynxView2) {
        a aVar;
        if (!z || (aVar = this.a) == null) {
            return;
        }
        aVar.a(lynxView);
    }
}
