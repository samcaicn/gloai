package com.lynx.component.svg;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.lynx.component.svg.a.f;
import com.lynx.component.svg.a.h;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.provider.d;
import com.lynx.tasm.provider.e;
import com.lynx.tasm.utils.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SvgResourceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private j a;
    private List<Bitmap> b;
    private IXResourceLoader<XResourceLoadInfo> c;

    /* compiled from: SvgResourceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();

        void a(Bitmap bitmap);
    }

    /* compiled from: SvgResourceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a();

        void a(f fVar);

        void a(String str);
    }

    public c(j jVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = null;
        this.a = jVar2;
        this.b = new ArrayList();
    }

    public void a() {
        Iterator<Bitmap> it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((Bitmap) ZeusTransformUtils.preCheckCast(it.next(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).recycle();
            } catch (Throwable th) {
                th.printStackTrace();
                Log.e("lynx_SvgResourceManager", th.toString());
            }
        }
    }

    public void a(String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a2 = com.facebook.drawee.backends.pipeline.c.c().a(com.lynx.tasm.ui.image.b.b.a(com.facebook.imagepipeline.k.c.a(Uri.parse(com.lynx.tasm.behavior.ui.image.a.a((Context) this.a, str)))).s(), "lynx_SvgResourceManager");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        a2.a(new com.facebook.imagepipeline.d.b(this, a2, aVar2, countDownLatch) { // from class: com.lynx.component.svg.c.1
            final /* synthetic */ com.facebook.b.c a;
            final /* synthetic */ a b;
            final /* synthetic */ CountDownLatch c;
            final /* synthetic */ c d;

            {
                com.facebook.b.c cVar = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(a2, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.a = cVar;
                this.b = aVar3;
                this.c = countDownLatch;
            }

            @Override // com.facebook.imagepipeline.d.b
            public void onNewResultImpl(Bitmap bitmap) {
                if (!this.a.b() || bitmap == null) {
                    return;
                }
                Log.d("Bitmap", "has come");
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                this.d.b.add(createBitmap);
                this.b.a(createBitmap);
                this.a.h();
                this.c.countDown();
            }

            @Override // com.facebook.b.b
            public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
                com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b.a();
                if (cVar2 != null) {
                    cVar2.h();
                }
                this.c.countDown();
            }
        }, com.facebook.common.b.a.a());
        try {
            countDownLatch.await(3L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            aVar2.a();
        }
    }

    public void a(String str, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (b(str, bVar2)) {
            return;
        }
        String a2 = com.lynx.tasm.behavior.ui.image.a.a((Context) this.a, str);
        if (TextUtils.isEmpty(a2)) {
            bVar2.a("url is empty!");
        } else {
            if (TextUtils.isEmpty(Uri.parse(a2).getScheme())) {
                bVar2.a("scheme is Empty!");
                return;
            }
            bVar2.a();
            com.lynx.tasm.core.b.a().a(new d(a2), new com.lynx.tasm.provider.c(this, a2, bVar2) { // from class: com.lynx.component.svg.c.2
                final /* synthetic */ String a;
                final /* synthetic */ b b;
                final /* synthetic */ c c;

                {
                    b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.c = this;
                    this.b = bVar3;
                }

                public void a(e eVar) {
                    String a3;
                    f a4;
                    try {
                        a3 = i.a(eVar.d());
                    } catch (h e) {
                        eVar.a(e.toString());
                        LLog.a(new RuntimeException(e));
                    }
                    if (TextUtils.isEmpty(a3)) {
                        eVar.a("data is empty!");
                        b(eVar);
                    } else {
                        if (this.a.startsWith("res:///")) {
                            a4 = f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Integer.parseInt(a3));
                        } else {
                            a4 = f.a(a3);
                        }
                        this.b.a(a4);
                    }
                }

                public void b(e eVar) {
                    this.b.a(eVar.b());
                }
            });
        }
    }

    public boolean b(String str, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c == null || str == null) {
            return false;
        }
        bVar2.a();
        this.c.a(str, new Function1<XResourceLoadInfo, ab>(this, bVar2) { // from class: com.lynx.component.svg.c.3
            final /* synthetic */ b a;
            final /* synthetic */ c b;

            {
                b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = bVar3;
            }

            public /* synthetic */ Object invoke(Object obj) {
                return a((XResourceLoadInfo) ZeusTransformUtils.preCheckCast(obj, XResourceLoadInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public ab a(XResourceLoadInfo xResourceLoadInfo) {
                InputStream fileInputStream;
                String a2;
                boolean z = xResourceLoadInfo.getResourceType() == XResourceType.ASSET;
                String resourcePath = xResourceLoadInfo.getResourcePath();
                try {
                    if (z) {
                        fileInputStream = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets().open(resourcePath);
                    } else {
                        File file = new File(resourcePath);
                        if (!file.exists()) {
                            this.a.a("loaded file not exist:" + resourcePath);
                            return ab.a;
                        }
                        fileInputStream = new FileInputStream(file);
                    }
                    a2 = i.a(fileInputStream);
                } catch (Exception e) {
                    this.a.a("load res failed with e:" + e.getMessage());
                }
                if (TextUtils.isEmpty(a2)) {
                    this.a.a("loaded file's data is empty");
                    return ab.a;
                }
                this.a.a(f.a(a2));
                return ab.a;
            }
        }, new Function2<Throwable, Boolean, ab>(this, bVar2) { // from class: com.lynx.component.svg.c.4
            final /* synthetic */ b a;
            final /* synthetic */ c b;

            {
                b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = bVar3;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public ab a(Throwable th, Boolean bool) {
                this.a.a(th.getMessage());
                return ab.a;
            }
        });
        return true;
    }
}
