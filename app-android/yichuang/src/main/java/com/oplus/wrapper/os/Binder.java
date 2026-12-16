package com.oplus.wrapper.os;

import android.os.Binder;
import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Binder {
    private Binder() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ProxyTransactListener {
        void onTransactEnded(Object obj);

        Object onTransactStarted(IBinder iBinder, int i);

        default Object onTransactStarted(IBinder binder, int transactionCode, int flags) {
            return onTransactStarted(binder, transactionCode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    static class ProxyTransactListenerImpl implements Binder.ProxyTransactListener {
        private final ProxyTransactListener mProxyTransactListener;

        public ProxyTransactListenerImpl(ProxyTransactListener listener) {
            this.mProxyTransactListener = listener;
        }

        public Object onTransactStarted(IBinder binder, int transactionCode, int flags) {
            return this.mProxyTransactListener.onTransactStarted(binder, transactionCode, flags);
        }

        public Object onTransactStarted(IBinder binder, int transactionCode) {
            return this.mProxyTransactListener.onTransactStarted(binder, transactionCode);
        }

        public void onTransactEnded(Object session) {
            this.mProxyTransactListener.onTransactEnded(session);
        }
    }

    public static void setProxyTransactListener(ProxyTransactListener listener) {
        android.os.Binder.setProxyTransactListener(new ProxyTransactListenerImpl(listener));
    }
}
