package com.bytedance.forest.pollyfill;

import android.app.Application;
import android.content.Context;
import com.bytedance.forest.model.Response;
import java.io.File;
import kotlin.Metadata;

/* compiled from: DownloadDepender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000bH&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/forest/pollyfill/IDownloadDepender;", "", "cancel", "", "url", "", "downloadFile", "context", "Landroid/content/Context;", "sourceUrl", "destination", "Ljava/io/File;", "response", "Lcom/bytedance/forest/model/Response;", "downloadListener", "Lcom/bytedance/forest/pollyfill/DownloadListener;", "init", "application", "Landroid/app/Application;", "provideDownloadInfo", "Lcom/bytedance/forest/pollyfill/DownloadInfo;", "file", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IDownloadDepender {
    DownloadInfo a(String str, File file);

    void a(Application application);

    void a(Context context, String str, File file, Response response, DownloadListener downloadListener);

    void a(String str);
}
