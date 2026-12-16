package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: LocalExifThumbnailProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class y implements ba<com.facebook.imagepipeline.g.e> {
    private final Executor a;
    private final com.facebook.common.f.i b;
    private final ContentResolver c;

    static /* synthetic */ com.facebook.imagepipeline.g.e a(y yVar, com.facebook.common.f.h hVar, ExifInterface exifInterface) {
        return yVar.a((com.facebook.common.f.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.facebook.common.f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), exifInterface);
    }

    public y(Executor executor, com.facebook.common.f.i iVar, ContentResolver contentResolver) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = executor2;
        this.b = iVar2;
        this.c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.ba
    public boolean a(com.facebook.imagepipeline.common.d dVar) {
        return bb.a(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, dVar);
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final au<com.facebook.imagepipeline.g.e> auVar = new au<com.facebook.imagepipeline.g.e>(this, consumer2, akVar2.c(), "LocalExifThumbnailProducer", akVar2.b(), akVar2.a()) { // from class: com.facebook.imagepipeline.producers.y.1
            final /* synthetic */ com.facebook.imagepipeline.k.b b;
            final /* synthetic */ y c;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                    java.lang.Class<com.facebook.imagepipeline.producers.am> r0 = com.facebook.imagepipeline.producers.am.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                    com.facebook.imagepipeline.producers.am r5 = (com.facebook.imagepipeline.producers.am) r5
                    r2.c = r3
                    r2.b = r8
                    r2.<init>(r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.y.AnonymousClass1.<init>(com.facebook.imagepipeline.producers.y, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, java.lang.String, com.facebook.imagepipeline.k.b):void");
            }

            @Override // com.facebook.common.b.h
            public /* synthetic */ void b(Object obj) {
                a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.imagepipeline.producers.au
            public /* synthetic */ Map c(com.facebook.imagepipeline.g.e eVar) {
                return b((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(eVar, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.common.b.h
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public com.facebook.imagepipeline.g.e c() throws Exception {
                ExifInterface a = this.c.a(this.b.b());
                if (a == null || !a.hasThumbnail()) {
                    return null;
                }
                return y.a(this.c, this.c.b.a(a.getThumbnail()), a);
            }

            public void a(com.facebook.imagepipeline.g.e eVar) {
                com.facebook.imagepipeline.g.e.d(eVar);
            }

            public Map<String, String> b(com.facebook.imagepipeline.g.e eVar) {
                return com.facebook.common.internal.e.a("createdThumbnail", Boolean.toString(eVar != null));
            }
        };
        akVar2.a(new e() { // from class: com.facebook.imagepipeline.producers.y.2
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                auVar.a();
            }
        });
        this.a.execute(auVar);
    }

    @Nullable
    ExifInterface a(Uri uri) {
        String a = com.facebook.common.j.f.a(this.c, uri);
        try {
            if (a(a)) {
                return new ExifInterface(a);
            }
            return null;
        } catch (IOException unused) {
            return null;
        } catch (StackOverflowError unused2) {
            com.facebook.common.d.a.c((Class<?>) y.class, "StackOverflowError in ExifInterface constructor");
            return null;
        }
    }

    private com.facebook.imagepipeline.g.e a(com.facebook.common.f.h hVar, ExifInterface exifInterface) {
        com.facebook.common.f.h hVar2 = (com.facebook.common.f.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.facebook.common.f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Pair<Integer, Integer> a = com.facebook.imageutils.a.a(new com.facebook.common.f.j(hVar2));
        int a2 = a(exifInterface);
        int intValue = a != null ? ((Integer) ZeusTransformUtils.preCheckCast(a.first, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() : -1;
        int intValue2 = a != null ? ((Integer) ZeusTransformUtils.preCheckCast(a.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() : -1;
        com.facebook.common.g.a a3 = com.facebook.common.g.a.a(hVar2);
        try {
            com.facebook.imagepipeline.g.e eVar = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a3);
            com.facebook.common.g.a.c(a3);
            eVar.a(com.facebook.d.b.a);
            eVar.c(a2);
            eVar.b(intValue);
            eVar.a(intValue2);
            return eVar;
        } catch (Throwable th) {
            com.facebook.common.g.a.c(a3);
            throw th;
        }
    }

    private int a(ExifInterface exifInterface) {
        return com.facebook.imageutils.e.a(Integer.parseInt(exifInterface.getAttribute("Orientation")));
    }

    boolean a(String str) throws IOException {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }
}
