package com.android.okhttp;

import com.android.okhttp.internal.Platform;
import dalvik.system.PathClassLoader;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public class TcmIdleTimerMonitor implements InvocationHandler {
    private static Object dpmTcmIface;
    private ConnectionPool connectionPool;
    Object result;
    private static Object tcmClient = null;
    private static Method mTcmRegisterMethod = null;
    private static Object lockObj = new Object();

    public TcmIdleTimerMonitor(ConnectionPool connPool) {
        this.result = null;
        synchronized (lockObj) {
            this.connectionPool = connPool;
            try {
                if (mTcmRegisterMethod == null || tcmClient == null) {
                    PathClassLoader tcmClassLoader = new PathClassLoader("/system/framework/tcmclient.jar", ClassLoader.getSystemClassLoader());
                    PathClassLoader tcmIfaceClassLoader = new PathClassLoader("/system/framework/tcmiface.jar", ClassLoader.getSystemClassLoader());
                    Class tcmClass = tcmClassLoader.loadClass("com.qti.tcmclient.DpmTcmClient");
                    Class tcmIfaceClass = tcmIfaceClassLoader.loadClass("com.quicinc.tcmiface.DpmTcmIface");
                    dpmTcmIface = Proxy.newProxyInstance(tcmIfaceClassLoader, new Class[]{tcmIfaceClass}, this);
                    Method mGetTcmMethod = tcmClass.getDeclaredMethod("getInstance", new Class[0]);
                    tcmClient = mGetTcmMethod.invoke(null, new Object[0]);
                    mTcmRegisterMethod = tcmClass.getDeclaredMethod("registerTcmMonitor", Object.class);
                }
                if (mTcmRegisterMethod != null && tcmClient != null) {
                    this.result = mTcmRegisterMethod.invoke(tcmClient, dpmTcmIface);
                }
            } catch (ClassNotFoundException e) {
            } catch (Exception e2) {
                Platform.get().logW("tcmclient load failed: " + e2);
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        OnCloseIdleConn();
        return null;
    }

    public void OnCloseIdleConn() {
        if (this.connectionPool != null) {
            this.connectionPool.closeIdleConnections();
        }
    }
}
