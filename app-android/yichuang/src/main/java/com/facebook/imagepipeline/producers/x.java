package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: LocalContentUriThumbnailFetchProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x extends z implements ba<com.facebook.imagepipeline.g.e> {
    private static final Class<?> a = x.class;
    private static final String[] b = {"_id", "_data"};
    private static final String[] c = {"_data"};
    private static final Rect d = new Rect(0, 0, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, 384);
    private static final Rect e = new Rect(0, 0, 96, 96);
    private final ContentResolver f;

    @Override // com.facebook.imagepipeline.producers.z
    public String a() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public x(Executor executor, com.facebook.common.f.i iVar, ContentResolver contentResolver) {
        super((Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.ba
    public boolean a(com.facebook.imagepipeline.common.d dVar) {
        Rect rect = d;
        return bb.a(rect.width(), rect.height(), dVar);
    }

    @Override // com.facebook.imagepipeline.producers.z
    public com.facebook.imagepipeline.g.e a(com.facebook.imagepipeline.k.b bVar) throws IOException {
        com.facebook.imagepipeline.g.e a2;
        Uri b2 = bVar.b();
        if (!com.facebook.common.j.f.f(b2) || (a2 = a(b2, bVar.g())) == null) {
            return null;
        }
        return a2;
    }

    @Nullable
    private com.facebook.imagepipeline.g.e a(Uri uri, com.facebook.imagepipeline.common.d dVar) throws IOException {
        com.facebook.imagepipeline.g.e a2;
        Cursor query = ZeusProviderTransform.query(this.f, uri, b, (String) null, (String[]) null, (String) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (query == null) {
            return null;
        }
        try {
            if (query.getCount() == 0) {
                return null;
            }
            query.moveToFirst();
            String string = query.getString(query.getColumnIndex("_data"));
            if (dVar == null || (a2 = a(dVar, query.getInt(query.getColumnIndex("_id")))) == null) {
                return null;
            }
            a2.c(b(string));
            return a2;
        } finally {
            query.close();
        }
    }

    private com.facebook.imagepipeline.g.e a(com.facebook.imagepipeline.common.d dVar, int i) throws IOException {
        int b2 = b(dVar);
        Cursor cursor = null;
        if (b2 == 0) {
            return null;
        }
        try {
            Cursor queryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f, i, b2, c);
            if (queryMiniThumbnail == null) {
                if (queryMiniThumbnail != null) {
                    queryMiniThumbnail.close();
                }
                return null;
            }
            try {
                queryMiniThumbnail.moveToFirst();
                if (queryMiniThumbnail.getCount() > 0) {
                    String string = queryMiniThumbnail.getString(queryMiniThumbnail.getColumnIndex("_data"));
                    if (new File(string).exists()) {
                        com.facebook.imagepipeline.g.e b3 = b(new FileInputStream(string), a(string));
                        if (queryMiniThumbnail != null) {
                            queryMiniThumbnail.close();
                        }
                        return b3;
                    }
                }
                if (queryMiniThumbnail != null) {
                    queryMiniThumbnail.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                cursor = queryMiniThumbnail;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static int b(com.facebook.imagepipeline.common.d dVar) {
        Rect rect = e;
        if (bb.a(rect.width(), rect.height(), dVar)) {
            return 3;
        }
        Rect rect2 = d;
        return bb.a(rect2.width(), rect2.height(), dVar) ? 1 : 0;
    }

    private static int a(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    private static int b(String str) {
        if (str != null) {
            try {
                return com.facebook.imageutils.e.a(new ExifInterface(str).getAttributeInt("Orientation", 1));
            } catch (IOException e2) {
                com.facebook.common.d.a.b(a, e2, "Unable to retrieve thumbnail rotation for %s", str);
            }
        }
        return 0;
    }
}
