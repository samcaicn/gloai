package com.ss.avframework.utils;

import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.util.AndroidRuntimeException;
import java.lang.Thread;
import org.json.JSONObject;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeHandlerThread extends HandlerThread implements Runnable {
    protected final boolean a;
    private final String b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private Looper f902d;

    /* renamed from: e, reason: collision with root package name */
    private int f903e;

    /* renamed from: f, reason: collision with root package name */
    private volatile Thread.State f904f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f905g;

    private static native int nativeCreatePThread(String str, Runnable runnable);

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeHandlerThread(String str) {
        super(str);
        this.f903e = 1;
        this.c = -1;
        this.b = str;
        this.f904f = Thread.State.NEW;
        this.f905g = false;
        this.a = g.b();
        AVLog.f("NativeHandlerThread", "Create a NativeHandlerThread " + str);
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (this.a) {
            int nativeCreatePThread = nativeCreatePThread(this.b, this);
            if (nativeCreatePThread != 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("event", "create_thread_fail");
                    jSONObject.put("thread_name", this.b);
                    jSONObject.put("ret", nativeCreatePThread);
                    jSONObject.put("current_thread", Monitor.d());
                    jSONObject.put("current_vss", Monitor.c());
                    jSONObject.put("current_rss", Monitor.e());
                    AVLog.b(6, "NativeHandlerThread", jSONObject.toString(), null);
                    Thread.sleep(100L);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw new AndroidRuntimeException("OOM!", new Exception(jSONObject.toString()));
            }
        } else {
            super.start();
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.a) {
            this.f905g = true;
            this.c = Process.myTid();
            Looper.prepare();
            synchronized (this) {
                this.f902d = Looper.myLooper();
                notifyAll();
            }
            Process.setThreadPriority(this.f903e);
            onLooperPrepared();
            this.f904f = Thread.State.RUNNABLE;
            Looper.loop();
            this.c = -1;
            this.f905g = false;
            return;
        }
        super.run();
    }

    public void a(String str) {
        if (this.a) {
            throw new AndroidRuntimeException("NativeThread not support setThreadName");
        }
        super.setName(str);
    }

    @Override // java.lang.Thread
    public Thread.State getState() {
        if (this.a) {
            return this.f904f;
        }
        return super.getState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        if (this.a) {
            return this.f905g;
        }
        return super.isAlive();
    }

    @Override // android.os.HandlerThread
    public Looper getLooper() {
        Looper looper;
        if (this.a) {
            synchronized (this) {
                while (true) {
                    looper = this.f902d;
                    if (looper == null) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
            return looper;
        }
        return super.getLooper();
    }

    public void b() {
        AVLog.e("NativeHandlerThread", "Release Native thread:" + getName());
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                getLooper().quitSafely();
                return;
            } catch (Throwable unused) {
                getLooper().quit();
                return;
            }
        }
        getLooper().quit();
    }

    @Override // android.os.HandlerThread
    public int getThreadId() {
        return this.c;
    }
}
