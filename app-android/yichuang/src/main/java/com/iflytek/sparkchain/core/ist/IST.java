package com.iflytek.sparkchain.core.ist;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class IST {
    private static final String TAG = "IST";
    private ISTCallbacks cbs;
    public int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class ISTError {
        private int code;
        private String errMsg;
        private String key;
        private String sid;

        public ISTError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getKey() {
            return this.key;
        }

        public String getSid() {
            return this.sid;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class ISTResult {
        private int code;
        private String key;
        private String rawResult;
        private String result;
        private String sid;
        private String taskId;
        private String taskStatus;
        private String taskType;
        private String url;

        public ISTResult() {
        }

        public int getCode() {
            return this.code;
        }

        public String getKey() {
            return this.key;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getResult() {
            return this.result;
        }

        public String getSid() {
            return this.sid;
        }

        public String getTaskId() {
            return this.taskId;
        }

        public String getTaskStatus() {
            return this.taskStatus;
        }

        public String getTaskType() {
            return this.taskType;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setResult(String str) {
            this.result = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setTaskId(String str) {
            this.taskId = str;
        }

        public void setTaskStatus(String str) {
            this.taskStatus = str;
        }

        public void setTaskType(String str) {
            this.taskType = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(IST.TAG, "raasrDestroy:index:" + this.a);
            IST.this.istDestroy(this.a);
        }
    }

    public IST() {
        this.sid = 0;
        this.sid = create();
    }

    private native int istCreate();

    private native int istCreateTask(int i, String str, String str2, String str3, String str4, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void istDestroy(int i);

    private native int istMpUpload(int i, String str, String str2, int i2, int i3);

    private native int istQueryTask(int i, String str, int i2);

    private native int istStop(int i);

    private native int istUpload(int i, String str, String str2, int i2);

    private native void setISTAccent(int i, String str);

    private native void setISTCallbackUrl(int i, String str);

    private native void setISTColloqproc(int i, boolean z);

    private native void setISTDhw(int i, String str);

    private native void setISTDomain(int i, String str);

    private native void setISTDuration(int i, int i2);

    private native void setISTEnableSubtitle(int i, int i2);

    private native void setISTLanguage(int i, String str);

    private native void setISTLanguageType(int i, int i2);

    private native void setISTOutputType(int i, int i2);

    private native void setISTPd(int i, String str);

    private native void setISTPostprocON(int i, int i2);

    private native void setISTRequestId(int i, String str);

    private native void setISTSmoothproc(int i, boolean z);

    private native void setISTSpeakerNum(int i, int i2);

    private native void setISTVsppOn(int i, int i2);

    private native void setISTVto(int i, int i2);

    public void accent(String str) {
        setISTAccent(this.sid, str);
    }

    public void callbackUrl(String str) {
        setISTCallbackUrl(this.sid, str);
    }

    public void colloqproc(boolean z) {
        setISTColloqproc(this.sid, z);
    }

    public int create() {
        return istCreate();
    }

    public int createTask(String str, String str2, String str3, String str4, Object obj) {
        int incrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(incrementAndGet), obj);
        return istCreateTask(this.sid, str, str2, str3, str4, incrementAndGet);
    }

    public void dhw(String str) {
        setISTDhw(this.sid, str);
    }

    public void domain(String str) {
        setISTDomain(this.sid, str);
    }

    public void duration(int i) {
        setISTDuration(this.sid, i);
    }

    public void enableSubtitle(int i) {
        setISTEnableSubtitle(this.sid, i);
    }

    public void finalize() {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new a(this.sid), 1000L);
    }

    public void istErrorCallback(ISTError iSTError, int i) {
        Log.i(TAG, "Java istErrorCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onError(iSTError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void istProcessCallback(String str, int i) {
        Log.i(TAG, "Java istProcessCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onProcess(str, this.contextMap.get(Integer.valueOf(i)));
        }
    }

    public void istResultCallback(ISTResult iSTResult, int i) {
        Log.i(TAG, "Java itsResultCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onResult(iSTResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (iSTResult.getKey().equals("initUpload") || iSTResult.getKey().equals("uploadChunk")) {
            return;
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void language(String str) {
        setISTLanguage(this.sid, str);
    }

    public void languageType(int i) {
        setISTLanguageType(this.sid, i);
    }

    public int mpUpload(String str, String str2, int i, Object obj) {
        int incrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(incrementAndGet), obj);
        return istMpUpload(this.sid, str, str2, i, incrementAndGet);
    }

    public void outputType(int i) {
        setISTOutputType(this.sid, i);
    }

    public void pd(String str) {
        setISTPd(this.sid, str);
    }

    public void postprocON(int i) {
        setISTPostprocON(this.sid, i);
    }

    public int queryTask(String str, Object obj) {
        int incrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(incrementAndGet), obj);
        return istQueryTask(this.sid, str, incrementAndGet);
    }

    public void registerCallbacks(ISTCallbacks iSTCallbacks) {
        this.cbs = iSTCallbacks;
    }

    public void requestId(String str) {
        setISTRequestId(this.sid, str);
    }

    public void smoothproc(boolean z) {
        setISTSmoothproc(this.sid, z);
    }

    public void speakerNum(int i) {
        setISTSpeakerNum(this.sid, i);
    }

    public int stop() {
        return istStop(this.sid);
    }

    public int upload(String str, String str2, Object obj) {
        int incrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(incrementAndGet), obj);
        return istUpload(this.sid, str, str2, incrementAndGet);
    }

    public void vsppOn(int i) {
        setISTVsppOn(this.sid, i);
    }

    public void vto(int i) {
        setISTVto(this.sid, i);
    }
}
