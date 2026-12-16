package com.bytedance.android.livesdk.chatroom.backtrack;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.core.utils.an;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AnchorBacktrackDownloader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private boolean a;
    private DownloadTask b;
    private List<Pair<String, String>> c;
    private int d;
    private InterfaceC0053a e;
    private final AbsDownloadListener f;

    /* compiled from: AnchorBacktrackDownloader.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.backtrack.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0053a {
        void a(int i);

        void a(List<Pair<String, String>> list);

        void a(List<Pair<String, String>> list, BaseException baseException);
    }

    public a(List<Pair<String, String>> list, InterfaceC0053a interfaceC0053a) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        InterfaceC0053a interfaceC0053a2 = (InterfaceC0053a) ZeusTransformUtils.wrapperContextForParams(interfaceC0053a, InterfaceC0053a.class, "com.byted.broadcast.lite");
        this.c = new ArrayList(list2);
        this.e = interfaceC0053a2;
        this.d = -1;
        this.a = false;
        this.f = new AbsDownloadListener(this, interfaceC0053a2) { // from class: com.bytedance.android.livesdk.chatroom.backtrack.a.1
            final /* synthetic */ InterfaceC0053a a;
            final /* synthetic */ a b;

            {
                InterfaceC0053a interfaceC0053a3 = (InterfaceC0053a) ZeusTransformUtils.wrapperContextForParams(interfaceC0053a2, InterfaceC0053a.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = interfaceC0053a3;
            }

            public void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    int size = this.b.c.size();
                    this.a.a(((this.b.d * 100) / size) + (downloadInfo.getDownloadProcess() / size));
                }
            }

            public void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                if (this.b.c()) {
                    this.b.e.a(this.b.c);
                } else {
                    this.b.b();
                }
            }

            public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                this.b.e.a(this.b.c, baseException);
            }
        };
    }

    public a a() {
        if (this.a) {
            return this;
        }
        this.a = true;
        b();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.d++;
        DownloadTask savePath = Downloader.with((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).url((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.c.get(this.d), Pair.class, "com.byted.broadcast.lite")).first, String.class, "com.byted.broadcast.lite")).name(a((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.c.get(this.d), Pair.class, "com.byted.broadcast.lite")).second, String.class, "com.byted.broadcast.lite"))).savePath(b((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.c.get(this.d), Pair.class, "com.byted.broadcast.lite")).second, String.class, "com.byted.broadcast.lite")));
        this.b = savePath;
        savePath.mainThreadListener(this.f);
        this.b.download();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        return this.d == this.c.size() - 1;
    }

    private String a(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf != -1) {
            return str.substring(lastIndexOf + 1);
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
}
