package com.ss.mediakit.fetcher;

import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVMDLURLFetcherBridge implements AVMDLURLFetcherListener {
    private static final String TAG = "AVMDLURLFetcherBridge";
    private static AVMDLFetcherMakerInterface fetcherMaker = null;
    private static AVMDLNewFetcherMakerInterface newFetcherMaker = null;
    private static int sJniVersion = 2;
    private AVMDLURLFetcherInterface fetcherInstance;
    public String rawKey = null;
    public String fileKey = null;
    public String oldURL = null;
    String newURL = null;
    public String engineId = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3);

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3, int i);

    public static void setFetcherMaker(AVMDLFetcherMakerInterface aVMDLFetcherMakerInterface) {
        AVMDLFetcherMakerInterface aVMDLFetcherMakerInterface2 = (AVMDLFetcherMakerInterface) ZeusTransformUtils.wrapperContextForParams(aVMDLFetcherMakerInterface, AVMDLFetcherMakerInterface.class, "com.byted.broadcast.lite");
        if (aVMDLFetcherMakerInterface2 != null) {
            fetcherMaker = aVMDLFetcherMakerInterface2;
        }
    }

    public static void setNewFetcherMaker(AVMDLNewFetcherMakerInterface aVMDLNewFetcherMakerInterface) {
        AVMDLNewFetcherMakerInterface aVMDLNewFetcherMakerInterface2 = (AVMDLNewFetcherMakerInterface) ZeusTransformUtils.wrapperContextForParams(aVMDLNewFetcherMakerInterface, AVMDLNewFetcherMakerInterface.class, "com.byted.broadcast.lite");
        if (aVMDLNewFetcherMakerInterface2 != null) {
            newFetcherMaker = aVMDLNewFetcherMakerInterface2;
        }
    }

    public int start(long j, String str, String str2, String str3) {
        int i;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----old api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        if (fetcherMaker == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl is null");
            return -1;
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        this.lock.lock();
        this.handle = j;
        try {
            try {
                fetcher = fetcherMaker.getFetcher(str, str2, str3);
                this.fetcherInstance = fetcher;
            } catch (Exception e2) {
                AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "****call start failed, get exception: %s", e2.toString()));
                i = -999;
            }
            if (fetcher == null) {
                AVMDLLog.d(TAG, "****fail, get fetcher is null");
                return -1;
            }
            i = getNewUrl(fetcher, str, str2, str3);
            AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "****call start end, result:%d", Integer.valueOf(i)));
            return i;
        } finally {
            this.lock.unlock();
        }
    }

    public int start(long j, String str, String str2, String str3, String str4) {
        int i;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----new api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        AVMDLLog.d(TAG, "----start fetch engineID is:" + str4);
        if (newFetcherMaker != null) {
            AVMDLLog.d(TAG, "----new api fallback retry engine");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl or engineId is null");
                return -1;
            }
            this.lock.lock();
            this.handle = j;
            try {
                try {
                    this.engineId = str4;
                    fetcher = newFetcherMaker.getFetcher(str, str2, str3, str4);
                    this.fetcherInstance = fetcher;
                } catch (Exception e2) {
                    AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "****call start failed, get exception: %s", e2.toString()));
                    i = -999;
                }
                if (fetcher == null) {
                    AVMDLLog.d(TAG, "****fail, get fetcher is null");
                    return -1;
                }
                i = getNewUrl(fetcher, str, str2, str3);
                AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "****call start end, result:%d", Integer.valueOf(i)));
                return i;
            } finally {
                this.lock.unlock();
            }
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        return start(j, str, str2, str3);
    }

    int getNewUrl(AVMDLURLFetcherInterface aVMDLURLFetcherInterface, String str, String str2, String str3) {
        AVMDLURLFetcherInterface aVMDLURLFetcherInterface2 = (AVMDLURLFetcherInterface) ZeusTransformUtils.wrapperContextForParams(aVMDLURLFetcherInterface, AVMDLURLFetcherInterface.class, "com.byted.broadcast.lite");
        this.rawKey = str;
        this.fileKey = str2;
        this.oldURL = str3;
        int start = aVMDLURLFetcherInterface2.start(str, str2, str3, this);
        if (start <= 0) {
            return 0;
        }
        String[] uRLs = aVMDLURLFetcherInterface2.getURLs();
        if (uRLs == null || uRLs.length == 0) {
            AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "****end fail start ret:%d, but getURLs null", Integer.valueOf(start)));
            return -2;
        }
        if (this.handle == 0) {
            return 0;
        }
        this.newURL = uRLs[0];
        AVMDLLog.d(TAG, "start notify result");
        if (sJniVersion == 2) {
            try {
                _notifyFetcherResult(this.handle, str, str2, uRLs[0], 1);
            } catch (UnsatisfiedLinkError unused) {
                sJniVersion = 1;
            }
        }
        if (sJniVersion == 1) {
            _notifyFetcherResult(this.handle, str, str2, uRLs[0]);
        }
        AVMDLLog.d(TAG, "end notify result");
        return 1;
    }

    boolean isFinish() {
        return this.isFinish;
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.newURL;
            this.lock.unlock();
            AVMDLLog.d(TAG, "****get result:" + str);
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void release() {
        AVMDLLog.d(TAG, String.format("----start release fetcher:%s", this));
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d(TAG, String.format("remove fetcher rawkey:%s, fileKey:%s", this.rawKey, this.fileKey));
            AVMDLLog.d(TAG, String.format("****end call release:%s", this));
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherListener
    public void onCompletion(int i, String str, String str2, String[] strArr) {
        this.lock.lock();
        try {
            if (this.isFinish) {
                AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "has fetch finished not need cur completion code:%d result:%s", Integer.valueOf(i), this.newURL));
            } else {
                if (strArr != null && strArr.length > 0) {
                    this.newURL = strArr[0];
                }
                AVMDLLog.d(TAG, String.format(Locale.ENGLISH, "receive completion code:%d result:%s", Integer.valueOf(i), this.newURL));
                this.isFinish = true;
                if (this.handle != 0) {
                    AVMDLLog.d(TAG, "start notify result");
                    if (sJniVersion == 2) {
                        try {
                            _notifyFetcherResult(this.handle, str, str2, this.newURL, i);
                        } catch (UnsatisfiedLinkError unused) {
                            sJniVersion = 1;
                        }
                    }
                    if (sJniVersion == 1) {
                        _notifyFetcherResult(this.handle, str, str2, this.newURL);
                    }
                    AVMDLLog.d(TAG, "end notify result");
                }
            }
        } finally {
            this.lock.unlock();
        }
    }
}
