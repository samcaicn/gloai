package com.ttnet.org.chromium.net.impl;

import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.net.urlconnection.MessageLoop;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DnsQuery {
    static final String LOG_TAG = "DnsQuery";
    private String mHostName;
    private String[] mQueryResult;
    private int mStatus = 0;
    private MessageLoop mMessageLoop = new MessageLoop();

    public DnsQuery(String str) {
        this.mHostName = str;
    }

    public void done() {
        this.mMessageLoop.quit();
    }

    public String getHostName() {
        return this.mHostName;
    }

    public List<InetAddress> getResult() throws IOException {
        String[] strArr;
        if (this.mStatus != 0 || (strArr = this.mQueryResult) == null || strArr.length == 0) {
            throw new UnknownHostException(this.mHostName);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.mQueryResult) {
            byte[] address = InetAddress.getByName(str).getAddress();
            if (address != null) {
                arrayList.add(InetAddress.getByAddress(this.mHostName, address));
            }
        }
        if (arrayList.isEmpty()) {
            throw new UnknownHostException(this.mHostName);
        }
        return arrayList;
    }

    public void resume(Runnable runnable) {
        try {
            this.mMessageLoop.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
        } catch (RejectedExecutionException e2) {
            Log.e(LOG_TAG, "Exception DnsQuery resume ", e2);
        }
    }

    public void setResult(int i, String[] strArr) {
        this.mStatus = i;
        this.mQueryResult = strArr;
    }

    public void waitResult() throws IOException {
        this.mMessageLoop.loop();
    }
}
