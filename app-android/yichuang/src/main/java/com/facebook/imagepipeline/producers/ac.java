package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: LocalVideoThumbnailProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ac implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final Executor a;
    private final ContentResolver b;

    public ac(Executor executor, ContentResolver contentResolver) {
        this.a = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = contentResolver;
    }

    public Bitmap a(com.facebook.imagepipeline.k.b bVar) {
        com.facebook.cache.a.d c;
        File c2;
        try {
            if (bVar.s()) {
                c = com.facebook.imagepipeline.c.j.a().d(bVar, null);
            } else {
                c = com.facebook.imagepipeline.c.j.a().c(bVar, null);
            }
            com.facebook.a.a a = com.facebook.imagepipeline.core.l.a().i().a(c);
            if (a == null) {
                a = com.facebook.imagepipeline.core.l.a().n().a(c);
            }
            if (ZeusTransformUtils.instanceOf(a, com.facebook.a.b.class) && (c2 = ((com.facebook.a.b) ZeusTransformUtils.preCheckCast(a, com.facebook.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) != null && c2.exists()) {
                return BitmapFactory.decodeFile(c2.getAbsolutePath());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void a(com.facebook.imagepipeline.k.b bVar, final Bitmap bitmap) {
        com.facebook.cache.a.d c;
        try {
            final boolean s = bVar.s();
            if (s) {
                c = com.facebook.imagepipeline.c.j.a().d(bVar, null);
            } else {
                c = com.facebook.imagepipeline.c.j.a().c(bVar, null);
            }
            com.facebook.imagepipeline.core.l.a().i().insert(c, new com.facebook.cache.a.j() { // from class: com.facebook.imagepipeline.producers.ac.1
                @Override // com.facebook.cache.a.j
                public void a(OutputStream outputStream) throws IOException {
                    bitmap.compress(s ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, s ? 85 : 100, outputStream);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am c = akVar2.c();
        String b = akVar2.b();
        final au<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> auVar = new au<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>(this, consumer2, c, "VideoThumbnailProducer", b, c, b, akVar2.a()) { // from class: com.facebook.imagepipeline.producers.ac.2
            final /* synthetic */ am b;
            final /* synthetic */ String c;
            final /* synthetic */ com.facebook.imagepipeline.k.b d;
            final /* synthetic */ ac e;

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
                    java.lang.Class<com.facebook.imagepipeline.producers.am> r0 = com.facebook.imagepipeline.producers.am.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                    com.facebook.imagepipeline.producers.am r8 = (com.facebook.imagepipeline.producers.am) r8
                    r2.e = r3
                    r2.b = r8
                    r2.c = r9
                    r2.d = r10
                    r2.<init>(r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.ac.AnonymousClass2.<init>(com.facebook.imagepipeline.producers.ac, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, java.lang.String, com.facebook.imagepipeline.producers.am, java.lang.String, com.facebook.imagepipeline.k.b):void");
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public /* synthetic */ void a(Object obj) {
                a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.common.b.h
            public /* synthetic */ void b(Object obj) {
                c2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.imagepipeline.producers.au
            public /* synthetic */ Map c(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
                return b((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
                super.a((AnonymousClass2) aVar);
                this.b.a(this.c, "VideoThumbnailProducer", aVar != null);
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public void a(Exception exc) {
                super.a(exc);
                this.b.a(this.c, "VideoThumbnailProducer", false);
            }

            @Override // com.facebook.common.b.h
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> c() throws Exception {
                String d = this.e.d(this.d);
                if (d == null) {
                    return null;
                }
                Bitmap a = this.e.a(this.d);
                if (a == null) {
                    Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(d, ac.c(this.d));
                    if (createVideoThumbnail == null) {
                        return null;
                    }
                    if (this.d.s() && createVideoThumbnail.getHeight() != 0 && this.d.g().b != 0) {
                        float width = createVideoThumbnail.getWidth() / createVideoThumbnail.getHeight();
                        int i = this.d.g().a;
                        int i2 = this.d.g().b;
                        float f = i;
                        float f2 = i2;
                        if (f / f2 > width) {
                            i2 = (int) (f / width);
                        } else {
                            i = (int) (f2 * width);
                        }
                        createVideoThumbnail = Bitmap.createScaledBitmap(createVideoThumbnail, i, i2, true);
                    }
                    a = createVideoThumbnail;
                    this.e.a(this.d, a);
                }
                return com.facebook.common.g.a.a(new com.facebook.imagepipeline.g.d(a, com.facebook.imagepipeline.b.g.a(), com.facebook.imagepipeline.g.g.a, 0));
            }

            public Map<String, String> b(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
                return com.facebook.common.internal.e.a("createdThumbnail", String.valueOf(aVar != null));
            }

            /* renamed from: c, reason: avoid collision after fix types in other method */
            public void c2(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
                com.facebook.common.g.a.c(aVar);
            }
        };
        akVar2.a(new e() { // from class: com.facebook.imagepipeline.producers.ac.3
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                auVar.a();
            }
        });
        this.a.execute(auVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(com.facebook.imagepipeline.k.b bVar) {
        return (bVar.e() > 96 || bVar.f() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(com.facebook.imagepipeline.k.b bVar) {
        Uri uri;
        String str;
        String[] strArr;
        Uri b = bVar.b();
        if (com.facebook.common.j.f.c(b)) {
            return bVar.t().getPath();
        }
        if (com.facebook.common.j.f.d(b)) {
            if (Build.VERSION.SDK_INT < 19 || !"com.android.providers.media.documents".equals(b.getAuthority())) {
                uri = b;
                str = null;
                strArr = null;
            } else {
                String documentId = DocumentsContract.getDocumentId(b);
                str = "_id=?";
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                strArr = new String[]{documentId.split(":")[1]};
            }
            Cursor query = ZeusProviderTransform.query(this.b, uri, new String[]{"_data"}, str, strArr, (String) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        return query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    if (query != null) {
                        query.close();
                    }
                }
            }
            if (query != null) {
                query.close();
            }
        }
        return null;
    }
}
