package com.facebook.drawee.b;

import android.graphics.drawable.Animatable;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: ForwardingControllerListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g<INFO> extends c<INFO> {
    private final List<e<? super INFO>> a = new ArrayList(2);

    public synchronized void a(e<? super INFO> eVar) {
        this.a.add((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public synchronized void b(e<? super INFO> eVar) {
        int indexOf = this.a.indexOf((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (indexOf != -1) {
            this.a.set(indexOf, null);
        }
    }

    public synchronized void a() {
        this.a.clear();
    }

    private synchronized void a(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public synchronized void onSubmit(String str, Object obj) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onSubmit(str, obj);
                }
            } catch (Exception e) {
                a("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public synchronized void onFinalImageSet(String str, @Nullable INFO info, @Nullable Animatable animatable) {
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onFinalImageSet(str, info, animatable2);
                }
            } catch (Exception e) {
                a("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c
    public void onFinalImageSet(String str, @Nullable INFO info, @Nullable Animatable animatable, com.facebook.imagepipeline.k.b bVar, Map map) {
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null && ZeusTransformUtils.instanceOf(eVar, d.class)) {
                    ((d) ZeusTransformUtils.preCheckCast(eVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onFinalImageSet(str, info, animatable2, bVar, map2);
                }
            } catch (Exception e) {
                a("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c
    public void onControllerStart(com.facebook.imagepipeline.k.b bVar, long j) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(eVar, d.class)) {
                    ((d) ZeusTransformUtils.preCheckCast(eVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onControllerStart(bVar, j);
                }
            } catch (Exception e) {
                a("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onIntermediateImageSet(String str, @Nullable INFO info) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onIntermediateImageSet(str, info);
                }
            } catch (Exception e) {
                a("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onIntermediateImageFailed(String str, Throwable th) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e) {
                a("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public synchronized void onFailure(String str, Throwable th) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onFailure(str, th);
                }
            } catch (Exception e) {
                a("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public synchronized void onRelease(String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    eVar.onRelease(str);
                }
            } catch (Exception e) {
                a("InternalListener exception in onRelease", e);
            }
        }
    }
}
