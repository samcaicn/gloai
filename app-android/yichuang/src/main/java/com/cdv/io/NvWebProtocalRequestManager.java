package com.cdv.io;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvWebProtocalRequestManager {
    private static final int ERROR_ABORTED = 4;
    private static final int ERROR_NETWORK = 2;
    private static final int ERROR_OK = 0;
    private static final int ERROR_TIMEOUT = 3;
    private static final int ERROR_UNKNOWN = 1;
    private static final String TAG = "Http Request Manager";
    private static final int m_bodyReadRealTimeoutMs = 10000;
    private static final int m_bodyReadTimeoutMs = 30;
    private static final int m_connectionReadTimeoutMs = 10000;
    private static final int m_connectionTimeoutMs = 30000;
    private long m_managerId;
    private int m_maxWorkerNum;
    private Handler m_handler = new Handler(Looper.getMainLooper());
    private Timer m_timer = null;
    private AtomicBoolean m_exiting = new AtomicBoolean(false);
    private ArrayList<Request> m_requestQueue = new ArrayList<>();
    private Map<Long, Request> m_requestMap = new HashMap();
    private ArrayList<Worker> m_workers = new ArrayList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class Request {
        public long m_id;
        public byte[] m_requestBody;
        public Map<String, String> m_requestHeaderMap;
        public String m_requestMethod;
        public String m_urlStr;
        public int m_responseCode = 0;
        public byte[] m_responseData = null;
        public int m_responseDataSizeInBytes = 0;
        public TimerTask m_timerTask = null;
        public AtomicBoolean m_aborted = new AtomicBoolean(false);
        public AtomicBoolean m_expired = new AtomicBoolean(false);

        public Request() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class Worker extends Thread {
        public AtomicBoolean m_working = new AtomicBoolean(false);

        public Worker() {
        }

        /* JADX WARN: Removed duplicated region for block: B:117:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private int ProcessRequest(final com.cdv.io.NvWebProtocalRequestManager.Request r15) {
            /*
                Method dump skipped, instructions count: 495
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvWebProtocalRequestManager.Worker.ProcessRequest(com.cdv.io.NvWebProtocalRequestManager$Request):int");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                final Request request = null;
                synchronized (NvWebProtocalRequestManager.this) {
                    if (NvWebProtocalRequestManager.this.m_exiting.get()) {
                        break;
                    }
                    if (NvWebProtocalRequestManager.this.m_requestQueue.isEmpty()) {
                        try {
                            NvWebProtocalRequestManager.this.wait();
                        } catch (InterruptedException e2) {
                            Log.w(NvWebProtocalRequestManager.TAG, BuildConfig.FLAVOR + e2.getMessage());
                        }
                    } else {
                        request = (Request) NvWebProtocalRequestManager.this.m_requestQueue.remove(0);
                    }
                }
                if (request != null) {
                    this.m_working.set(true);
                    final int ProcessRequest = ProcessRequest(request);
                    this.m_working.set(false);
                    if (ProcessRequest != 4) {
                        NvWebProtocalRequestManager.this.m_handler.post(new Runnable() { // from class: com.cdv.io.NvWebProtocalRequestManager.Worker.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (NvWebProtocalRequestManager.this.m_requestMap.remove(Long.valueOf(request.m_id)) == null) {
                                    Log.e(NvWebProtocalRequestManager.TAG, "Remove a non-exist request! id=" + request.m_id);
                                }
                                TimerTask timerTask = request.m_timerTask;
                                if (timerTask != null) {
                                    timerTask.cancel();
                                    request.m_timerTask = null;
                                }
                                NvWebProtocalRequestManager nvWebProtocalRequestManager = NvWebProtocalRequestManager.this;
                                long j = nvWebProtocalRequestManager.m_managerId;
                                Request request2 = request;
                                nvWebProtocalRequestManager.nativeRequestFinished(j, request2.m_id, ProcessRequest, request2.m_responseData, request2.m_responseDataSizeInBytes);
                            }
                        });
                    }
                }
            }
        }
    }

    public NvWebProtocalRequestManager(long j, int i) {
        this.m_managerId = j;
        this.m_maxWorkerNum = Math.max(i, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendResponseData(Request request, byte[] bArr, int i) {
        byte[] bArr2 = request.m_responseData;
        if (bArr2 == null) {
            request.m_responseData = bArr;
            request.m_responseDataSizeInBytes = i;
            return;
        }
        int i2 = request.m_responseDataSizeInBytes;
        int i3 = i2 + i;
        byte[] bArr3 = new byte[i3];
        request.m_responseData = bArr3;
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        System.arraycopy(bArr, 0, request.m_responseData, i2, i);
        request.m_responseDataSizeInBytes = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAbortRequest(long j, boolean z) {
        Request request = this.m_requestMap.get(Long.valueOf(j));
        if (request == null) {
            if (z) {
                Log.e(TAG, "Failed to find request! id=" + j);
                return;
            }
            return;
        }
        request.m_aborted.set(true);
        TimerTask timerTask = request.m_timerTask;
        if (timerTask != null) {
            timerTask.cancel();
            request.m_timerTask = null;
        }
        synchronized (this) {
            this.m_requestQueue.remove(request);
        }
        this.m_requestMap.remove(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeHeaderReady(long j, long j2, int i, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeRequestFinished(long j, long j2, int i, byte[] bArr, int i2);

    public void abortRequest(long j) {
        doAbortRequest(j, true);
    }

    public void release() {
        while (!this.m_requestMap.isEmpty()) {
            abortRequest(this.m_requestMap.entrySet().iterator().next().getKey().longValue());
        }
        synchronized (this) {
            this.m_exiting.set(true);
            this.m_requestQueue.clear();
            notifyAll();
        }
        this.m_workers.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startRequest(long r2, java.lang.String r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, byte[] r7, long r8) {
        /*
            r1 = this;
            com.cdv.io.NvWebProtocalRequestManager$Request r0 = new com.cdv.io.NvWebProtocalRequestManager$Request
            r0.<init>()
            r0.m_id = r2
            r0.m_urlStr = r4
            r0.m_requestMethod = r5
            r0.m_requestHeaderMap = r6
            r0.m_requestBody = r7
            java.util.Map<java.lang.Long, com.cdv.io.NvWebProtocalRequestManager$Request> r4 = r1.m_requestMap
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            java.lang.Object r4 = r4.put(r5, r0)
            r5 = 0
            if (r4 == 0) goto L33
            java.lang.String r4 = "Http Request Manager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Request already exists! id="
            r6.append(r7)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            android.util.Log.e(r4, r2)
            return r5
        L33:
            monitor-enter(r1)
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Request> r2 = r1.m_requestQueue     // Catch: java.lang.Throwable -> Lb5
            r2.add(r0)     // Catch: java.lang.Throwable -> Lb5
            r1.notifyAll()     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb5
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Worker> r2 = r1.m_workers
            boolean r2 = r2.isEmpty()
            r3 = 1
            if (r2 != 0) goto L6b
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Worker> r2 = r1.m_workers
            int r2 = r2.size()
            int r4 = r1.m_maxWorkerNum
            if (r2 >= r4) goto L6c
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Worker> r2 = r1.m_workers
            java.util.Iterator r2 = r2.iterator()
        L56:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L6b
            java.lang.Object r4 = r2.next()
            com.cdv.io.NvWebProtocalRequestManager$Worker r4 = (com.cdv.io.NvWebProtocalRequestManager.Worker) r4
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.m_working
            boolean r4 = r4.get()
            if (r4 != 0) goto L56
            goto L6c
        L6b:
            r5 = 1
        L6c:
            if (r5 == 0) goto L97
            com.cdv.io.NvWebProtocalRequestManager$Worker r2 = new com.cdv.io.NvWebProtocalRequestManager$Worker
            r2.<init>()
            r2.start()
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Worker> r4 = r1.m_workers
            r4.add(r2)
            java.lang.String r2 = "Http Request Manager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Worker number grows to "
            r4.append(r5)
            java.util.ArrayList<com.cdv.io.NvWebProtocalRequestManager$Worker> r5 = r1.m_workers
            int r5 = r5.size()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r2, r4)
        L97:
            r4 = 0
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 == 0) goto Lb4
            java.util.Timer r2 = r1.m_timer
            if (r2 != 0) goto La8
            java.util.Timer r2 = new java.util.Timer
            r2.<init>()
            r1.m_timer = r2
        La8:
            com.cdv.io.NvWebProtocalRequestManager$1 r2 = new com.cdv.io.NvWebProtocalRequestManager$1
            r2.<init>()
            r0.m_timerTask = r2
            java.util.Timer r4 = r1.m_timer
            r4.schedule(r2, r8)
        Lb4:
            return r3
        Lb5:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb5
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvWebProtocalRequestManager.startRequest(long, java.lang.String, java.lang.String, java.util.Map, byte[], long):boolean");
    }
}
