package com.bytedance.android.livesdk.gift.platform.core.a;

import android.content.Context;
import com.bytedance.android.live.core.utils.an;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.ugc.live.a.a.c.e;
import com.ss.ugc.live.a.a.d.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: TTDownloadProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements d<String> {
    private com.ss.ugc.live.a.a.a.b a;
    private com.ss.ugc.live.a.a.a<String> b;

    public b(com.ss.ugc.live.a.a.a.b bVar) {
        this.a = (com.ss.ugc.live.a.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.a.a.a.b.class, "com.byted.broadcast.lite");
    }

    public void a(final com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.a<String> aVar) {
        com.ss.ugc.live.a.a.a<String> aVar2 = (com.ss.ugc.live.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.a.a.a.class, "com.byted.broadcast.lite");
        if (cVar == null) {
            com.bytedance.android.live.core.b.a.b("TTDownloadProducer", "GetResourceRequest is null.");
            return;
        }
        this.b = aVar2;
        try {
            final String a = a(cVar);
            Downloader.with((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).url(cVar.c()).name(a(a)).savePath(b(a)).subThreadListener(new AbsDownloadListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.a.b.1
                public void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    b.this.b.a(cVar, a);
                }

                public void onProgress(DownloadInfo downloadInfo) {
                    super.onProgress(downloadInfo);
                }

                public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                    b.this.b.a(cVar, new a(baseException.getErrorMessage(), baseException, cVar, baseException.getErrorCode(), new com.ss.ugc.live.a.a.b.a(downloadInfo.getUrl())));
                }
            }).download();
        } catch (Exception e) {
            this.b.a(cVar, new e("write storage failed.", e, cVar));
        }
    }

    private String a(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf != -1) {
            return str.substring(lastIndexOf);
        }
        return null;
    }

    private String b(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf != -1) {
            return str.substring(0, lastIndexOf);
        }
        return null;
    }

    private String a(com.ss.ugc.live.a.a.c cVar) throws Exception {
        String a = com.ss.ugc.live.a.a.e.b.a(this.a.a(cVar));
        File file = new File(a);
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("mkdirs return false, dir=" + file);
        }
        return a + com.ss.ugc.live.a.a.e.a.a(cVar.b());
    }
}
