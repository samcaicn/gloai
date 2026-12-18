package com.ss.android.socialbase.downloader.impls;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDefaultDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.ad;
import glide.e_;
import glide.o_;
import glide.x_;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DefaultDownloadHttpService implements IDownloadHttpService {
    private final LruCache<String, x> hostIpClientCache = new LruCache<>(4, 8);

    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
    public IDownloadHttpConnection downloadWithConnection(int i, String str, List<HttpHeader> list) throws IOException {
        String str2;
        x downloadClient;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        aa.a a = new aa.a().a(str);
        if (list2 == null || list2.size() <= 0) {
            str2 = null;
        } else {
            Iterator it = list2.iterator();
            str2 = null;
            while (it.hasNext()) {
                HttpHeader httpHeader = (HttpHeader) ZeusTransformUtils.preCheckCast(it.next(), HttpHeader.class, "com.byted.broadcast.lite");
                String name = httpHeader.getName();
                if (str2 == null && DownloadConstants.EXTRA_REQUEST_HOST_IP.equals(name)) {
                    str2 = httpHeader.getValue();
                } else {
                    a.b(name, DownloadUtils.getEncodedStr(httpHeader.getValue()));
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            downloadClient = createSpecialHostIpClient(str, str2);
        } else {
            downloadClient = DownloadComponentManager.getDownloadClient();
        }
        if (downloadClient == null) {
            throw new IOException("can't get httpClient");
        }
        e a2 = downloadClient.a(a.c());
        ac b = a2.b();
        if (b == null) {
            throw new IOException("can't get response");
        }
        ad h = b.h();
        if (h == null) {
            return null;
        }
        InputStream d2 = h.d();
        String a3 = b.a("Content-Encoding");
        return new IDefaultDownloadHttpConnection(this, (a3 == null || !"gzip".equalsIgnoreCase(a3) || ZeusTransformUtils.instanceOf(d2, GZIPInputStream.class)) ? d2 : new GZIPInputStream(d2), b, a2, h) { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService.1
            final /* synthetic */ DefaultDownloadHttpService this$0;
            final /* synthetic */ InputStream val$inputStream;
            final /* synthetic */ e val$requestCall;
            final /* synthetic */ ac val$response;
            final /* synthetic */ ad val$responseBody;

            @Override // com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection
            public String getHostIp() {
                return "";
            }

            {
                e eVar = (e) ZeusTransformUtils.wrapperContextForParams(a2, e.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$requestCall = eVar;
                this.val$responseBody = h;
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
            public InputStream getInputStream() throws IOException {
                return this.val$inputStream;
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public String getResponseHeaderField(String str3) {
                return this.val$response.a(str3);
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

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
            public void end() {
                try {
                    ad adVar = this.val$responseBody;
                    if (adVar != null) {
                        adVar.close();
                    }
                    e eVar = this.val$requestCall;
                    if (eVar == null || eVar.e()) {
                        return;
                    }
                    this.val$requestCall.c();
                } catch (Throwable unused) {
                }
            }
        };
    }

    private x createSpecialHostIpClient(String str, final String str2) {
        try {
            final String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(str2)) {
                String str3 = host + "_" + str2;
                synchronized (this.hostIpClientCache) {
                    x xVar = (x) ZeusTransformUtils.preCheckCast(this.hostIpClientCache.get(str3), x.class, "com.byted.broadcast.lite");
                    if (xVar != null) {
                        return xVar;
                    }
                    x.a createDownloadClientBuilder = DownloadComponentManager.createDownloadClientBuilder();
                    createDownloadClientBuilder.a(new o() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService.2
                        @Override // glide.o
                        public List<InetAddress> lookup(String str4) throws UnknownHostException {
                            if (TextUtils.equals(host, str4)) {
                                return Collections.singletonList(InetAddress.getByName(str2));
                            }
                            return o.a.lookup(str4);
                        }
                    });
                    x a = createDownloadClientBuilder.a();
                    synchronized (this.hostIpClientCache) {
                        this.hostIpClientCache.put(str3, a);
                    }
                    return a;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return DownloadComponentManager.getDownloadClient();
    }
}
