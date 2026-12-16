package com.google.common.util.concurrent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
final class g extends a {
    @Override // com.google.common.util.concurrent.a
    public final boolean a(m mVar, e eVar, e eVar2) {
        e eVar3;
        synchronized (mVar) {
            try {
                eVar3 = mVar.listeners;
                if (eVar3 == eVar) {
                    mVar.listeners = eVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean b(m mVar, Object obj, Object obj2) {
        Object obj3;
        synchronized (mVar) {
            try {
                obj3 = mVar.value;
                if (obj3 == obj) {
                    mVar.value = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean c(m mVar, l lVar, l lVar2) {
        l lVar3;
        synchronized (mVar) {
            try {
                lVar3 = mVar.waiters;
                if (lVar3 == lVar) {
                    mVar.waiters = lVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.a
    public final e d(m mVar, e eVar) {
        e eVar2;
        synchronized (mVar) {
            try {
                eVar2 = mVar.listeners;
                if (eVar2 != eVar) {
                    mVar.listeners = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar2;
    }

    @Override // com.google.common.util.concurrent.a
    public final l e(m mVar, l lVar) {
        l lVar2;
        synchronized (mVar) {
            try {
                lVar2 = mVar.waiters;
                if (lVar2 != lVar) {
                    mVar.waiters = lVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar2;
    }

    @Override // com.google.common.util.concurrent.a
    public final void f(l lVar, l lVar2) {
        lVar.next = lVar2;
    }

    @Override // com.google.common.util.concurrent.a
    public final void g(l lVar, Thread thread) {
        lVar.thread = thread;
    }
}
