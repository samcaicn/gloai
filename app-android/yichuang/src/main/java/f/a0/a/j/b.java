package f.a0.a.j;

import android.content.Context;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.download.IDownloader;
import com.volcengine.zeus.download.IZeusDownloadInterceptor;
import com.volcengine.zeus.download.IZeusDownloadListener;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b implements IDownloader {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends AbsDownloadListener {
        public final /* synthetic */ IZeusDownloadListener a;

        public a(b bVar, IZeusDownloadListener iZeusDownloadListener) {
            this.a = iZeusDownloadListener;
        }

        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            this.a.onFailed(baseException, baseException.getErrorCode(), baseException.getErrorMessage());
        }

        public final void onProgress(DownloadInfo downloadInfo) {
            this.a.onProgress(downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        }

        public final void onStart(DownloadInfo downloadInfo) {
            this.a.onStart();
        }

        public final void onSuccessed(DownloadInfo downloadInfo) {
            this.a.onSuccess(downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getDownloadTime());
        }
    }

    /* renamed from: f.a0.a.j.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0011b implements IDownloadInterceptor {
        public final /* synthetic */ IZeusDownloadInterceptor a;

        public C0011b(b bVar, IZeusDownloadInterceptor iZeusDownloadInterceptor) {
            this.a = iZeusDownloadInterceptor;
        }

        public final boolean intercepte() {
            return this.a.intercept();
        }
    }

    @Override // com.volcengine.zeus.download.IDownloader
    public final void downloader(Context context, String str, String str2, boolean z, String str3, int i2, String str4, List<String> list, IZeusDownloadListener iZeusDownloadListener, IZeusDownloadInterceptor iZeusDownloadInterceptor) {
        a aVar = new a(this, iZeusDownloadListener);
        BaseDownloader.with(context).url(str).name(str2).onlyWifi(z).savePath(str3).retryCount(i2).mimeType(str4).backUpUrls(list).subThreadListener(aVar).interceptor(new C0011b(this, iZeusDownloadInterceptor)).download();
    }
}
