package com.ss.android.socialbase.downloader.impls;

import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpService;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.e_;
import glide.x_;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DefaultDownloadHeadHttpService implements IDownloadHeadHttpService {
    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpService
    public IDownloadHeadHttpConnection downloadWithConnection(String str, List<HttpHeader> list) throws IOException {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        x downloadClient = DownloadComponentManager.getDownloadClient();
        if (downloadClient == null) {
            throw new IOException("can't get httpClient");
        }
        aa.a b = new aa.a().a(str).b();
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                HttpHeader httpHeader = (HttpHeader) ZeusTransformUtils.preCheckCast(it.next(), HttpHeader.class, "com.byted.broadcast.lite");
                b.b(httpHeader.getName(), DownloadUtils.getEncodedStr(httpHeader.getValue()));
            }
        }
        e a = downloadClient.a(b.c());
        ac b2 = a.b();
        if (b2 == null) {
            throw new IOException("can't get response");
        }
        if (DownloadExpSwitchCode.isSwitchEnable(DownloadExpSwitchCode.FIX_CLOSED_HEAD_REQUEST)) {
            b2.close();
        }
        return new IDownloadHeadHttpConnection(this, b2, a) { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadHeadHttpService.1
            final /* synthetic */ DefaultDownloadHeadHttpService this$0;
            final /* synthetic */ e val$requestCall;
            final /* synthetic */ ac val$response;

            {
                e eVar = (e) ZeusTransformUtils.wrapperContextForParams(a, e.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$requestCall = eVar;
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public String getResponseHeaderField(String str2) {
                return this.val$response.a(str2);
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public int getResponseCode() throws IOException {
                return this.val$response.c();
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public void cancel() {
                e eVar = this.val$requestCall;
                if (eVar == null || eVar.e()) {
                    return;
                }
                this.val$requestCall.c();
            }
        };
    }
}
