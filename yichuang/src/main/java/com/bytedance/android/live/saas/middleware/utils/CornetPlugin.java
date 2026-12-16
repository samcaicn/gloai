package com.bytedance.android.live.saas.middleware.utils;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.network.ISoDownload;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: CornetPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utils/CornetPlugin;", "", "()V", "CORNET_SO_NAME", "", "CORNET_SO_URL", "downloadCornetSo", "", "context", "Landroid/content/Context;", "callback", "Lcom/bytedance/android/live/saas/middleware/network/ISoDownload;", "getCornetSoPath", "isCornetSoExists", "", "isCornetSoInstalled", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CornetPlugin {
    private static final String CORNET_SO_NAME = "libsscronet.so.zip";
    private static final String CORNET_SO_URL = "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/libsscronet.so.zip";
    public static final CornetPlugin INSTANCE = new CornetPlugin();

    private CornetPlugin() {
    }

    public final void downloadCornetSo(Context context, ISoDownload callback) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ISoDownload iSoDownload = (ISoDownload) ZeusTransformUtils.wrapperContextForParams(callback, ISoDownload.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (isCornetSoExists(context2)) {
            if (iSoDownload != null) {
                iSoDownload.onCornetSoDownloadSuccess();
            }
        } else {
            DownloadTask name = Downloader.with(context2).url(CORNET_SO_URL).name(CORNET_SO_NAME);
            File cacheDir = context2.getCacheDir();
            l.b(cacheDir, "context.cacheDir");
            name.savePath(cacheDir.getAbsolutePath()).subThreadListener((IDownloadListener) ZeusTransformUtils.preCheckCast(new AbsDownloadListener(context2, iSoDownload) { // from class: com.bytedance.android.live.saas.middleware.utils.CornetPlugin$downloadCornetSo$1
                final /* synthetic */ ISoDownload $callback;
                final /* synthetic */ Context $context;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                    ISoDownload iSoDownload2 = (ISoDownload) ZeusTransformUtils.wrapperContextForParams(iSoDownload, ISoDownload.class, "com.byted.broadcast.lite");
                    this.$context = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                    this.$callback = iSoDownload2;
                }

                public void onFailed(DownloadInfo entity, BaseException e) {
                    if (e != null) {
                        e.printStackTrace();
                    }
                }

                public void onSuccessed(DownloadInfo entity) {
                    if (entity != null) {
                        String targetFilePath = entity.getTargetFilePath();
                        File cacheDir2 = this.$context.getCacheDir();
                        l.b(cacheDir2, "context.cacheDir");
                        ZipFileUtil.unZipFolder(targetFilePath, cacheDir2.getAbsolutePath());
                        ISoDownload iSoDownload2 = this.$callback;
                        if (iSoDownload2 != null) {
                            iSoDownload2.onCornetSoDownloadSuccess();
                        }
                    }
                }
            }, IDownloadListener.class, "com.byted.broadcast.lite")).download();
        }
    }

    private final boolean isCornetSoExists(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        File cacheDir = context2.getCacheDir();
        l.b(cacheDir, "context.cacheDir");
        sb.append(cacheDir.getAbsolutePath());
        sb.append(File.separator);
        sb.append("libsscronet.so");
        File file = new File(sb.toString());
        if (file.exists()) {
            return true;
        }
        String absolutePath = file.getAbsolutePath();
        l.b(absolutePath, "soFile.absolutePath");
        return n.c((CharSequence) ZeusTransformUtils.preCheckCast(absolutePath, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("h_", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null);
    }

    public final boolean isCornetSoInstalled(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        try {
            System.loadLibrary("sscronet");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String getCornetSoPath(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        File cacheDir = context2.getCacheDir();
        l.b(cacheDir, "context.cacheDir");
        String absolutePath = cacheDir.getAbsolutePath();
        l.b(absolutePath, "context.cacheDir.absolutePath");
        return absolutePath;
    }
}
