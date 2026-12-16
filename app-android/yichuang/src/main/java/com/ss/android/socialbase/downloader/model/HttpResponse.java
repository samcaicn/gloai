package com.ss.android.socialbase.downloader.model;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class HttpResponse {
    public final IDownloadHeadHttpConnection connection;
    private long contentLength;
    public final int responseCode;
    private long totalLength;
    public final String url;

    public HttpResponse(String str, IDownloadHeadHttpConnection iDownloadHeadHttpConnection) throws IOException {
        IDownloadHeadHttpConnection iDownloadHeadHttpConnection2 = (IDownloadHeadHttpConnection) ZeusTransformUtils.wrapperContextForParams(iDownloadHeadHttpConnection, IDownloadHeadHttpConnection.class, "com.byted.broadcast.lite");
        this.url = str;
        this.responseCode = iDownloadHeadHttpConnection2.getResponseCode();
        this.connection = iDownloadHeadHttpConnection2;
    }

    public boolean isResponseDataFromBegin() {
        return DownloadUtils.isResponseDataFromBegin(this.responseCode);
    }

    public boolean acceptPartial() {
        return DownloadUtils.canAcceptPartial(this.responseCode, this.connection.getResponseHeaderField(DownloadUtils.ACCEPT_RANGES));
    }

    public String getEtag() {
        return this.connection.getResponseHeaderField(DownloadUtils.ETAG);
    }

    public String getContentType() {
        return this.connection.getResponseHeaderField(DownloadUtils.CONTENT_TYPE);
    }

    public String getContentRange() {
        return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, DownloadUtils.CONTENT_RANGE);
    }

    public String getLastModified() {
        String respHeadFieldIgnoreCase = DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "last-modified");
        return TextUtils.isEmpty(respHeadFieldIgnoreCase) ? DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Last-Modified") : respHeadFieldIgnoreCase;
    }

    public String getCacheControl() {
        return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Cache-Control");
    }

    public long getContentLength() {
        if (this.contentLength <= 0) {
            this.contentLength = DownloadUtils.getContentLength(this.connection);
        }
        return this.contentLength;
    }

    public boolean isChunked() {
        if (DownloadExpSwitchCode.isSwitchEnable(8)) {
            return DownloadUtils.isChunkedTask(this.connection);
        }
        return DownloadUtils.isChunkedTask(getContentLength());
    }

    public long getXContentLength() {
        String respHeadFieldIgnoreCase = DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, DownloadUtils.X_CONTENT_LENGTH);
        if (!TextUtils.isEmpty(respHeadFieldIgnoreCase)) {
            try {
                return Long.parseLong(respHeadFieldIgnoreCase);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public long getTotalLength() {
        if (this.totalLength <= 0) {
            if (!isChunked()) {
                String contentRange = getContentRange();
                if (!TextUtils.isEmpty(contentRange)) {
                    this.totalLength = DownloadUtils.parseContentRangeOfInstanceLength(contentRange);
                }
            } else {
                this.totalLength = -1L;
            }
        }
        return this.totalLength;
    }

    public long getMaxAge() {
        return DownloadUtils.parserMaxAge(getCacheControl());
    }
}
