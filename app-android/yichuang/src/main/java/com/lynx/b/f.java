package com.lynx.b;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class f {
    private volatile boolean mDestroyed;

    public abstract void onDestroy();

    public abstract void onLoad(j jVar, Uri uri, b bVar, e eVar);

    public abstract void onPause();

    public abstract void onRelease();

    public abstract void onResume();

    public final void load(j jVar, Uri uri, b bVar, e eVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mDestroyed) {
            LLog.e("LynxImageLoader", "load after destroyed");
        } else {
            if (jVar2 == null || uri == null) {
                return;
            }
            sequenceLoad(jVar2, uri, bVar, eVar);
        }
    }

    private void sequenceLoad(j jVar, final Uri uri, b bVar, final e eVar) {
        onLoad((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, bVar, new e() { // from class: com.lynx.b.f.1
            @Override // com.lynx.b.e
            public void b(Uri uri2, com.lynx.d.b<Bitmap> bVar2) {
                e eVar2;
                if (glide.this.mDestroyed || (eVar2 = eVar) == null) {
                    return;
                }
                eVar2.a(uri, bVar2);
            }

            @Override // com.lynx.b.e
            public void c(Uri uri2, com.lynx.d.b<Bitmap> bVar2) {
                e eVar2;
                if (glide.this.mDestroyed || (eVar2 = eVar) == null) {
                    return;
                }
                eVar2.update(uri, bVar2);
            }

            @Override // com.lynx.b.e
            public void c(Uri uri2, Throwable th) {
                e eVar2;
                if (glide.this.mDestroyed || (eVar2 = eVar) == null) {
                    return;
                }
                eVar2.a(uri, th);
            }

            @Override // com.lynx.b.e
            public void d(Uri uri2, Throwable th) {
                e eVar2;
                if (glide.this.mDestroyed || (eVar2 = eVar) == null) {
                    return;
                }
                eVar2.d(uri, th);
            }
        });
    }

    public final void release() {
        if (this.mDestroyed) {
            return;
        }
        onRelease();
    }

    public final void destroy() {
        if (this.mDestroyed) {
            return;
        }
        this.mDestroyed = true;
        onDestroy();
    }

    public final void pause() {
        if (this.mDestroyed) {
            return;
        }
        onPause();
    }

    public final void resume() {
        if (this.mDestroyed) {
            return;
        }
        onResume();
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }
}
