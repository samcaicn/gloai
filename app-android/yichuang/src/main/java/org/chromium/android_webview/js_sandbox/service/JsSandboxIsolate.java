package org.chromium.android_webview.js_sandbox.service;

import J.N;
import WV.AbstractC2187xX;
import WV.C0642Yt;
import WV.C0668Zt;
import WV.C0734au;
import WV.C0799bu;
import android.content.res.AssetFileDescriptor;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JsSandboxIsolate extends Binder implements IInterface {
    public static final /* synthetic */ int e = 0;
    public final Object a;
    public final AtomicReference b;
    public long c;
    public final C0734au d;

    public JsSandboxIsolate(long j, C0734au c0734au) {
        attachInterface(this, "org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate");
        this.a = new Object();
        this.b = new AtomicReference();
        this.d = c0734au;
        this.c = N.JJO(2, j, this);
    }

    public static String checkStreamingErrorAndClosePfd(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            if (parcelFileDescriptor.canDetectErrors()) {
                try {
                    parcelFileDescriptor.checkError();
                } catch (IOException e2) {
                    String obj = e2.toString();
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException e3) {
                        Log.e("cr_JsSandboxIsolate", "could not close Pfd", e3);
                    }
                    return obj;
                }
            }
            try {
                parcelFileDescriptor.close();
                return null;
            } catch (IOException e4) {
                Log.e("cr_JsSandboxIsolate", "could not close Pfd", e4);
                return null;
            }
        } catch (Throwable th) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e5) {
                Log.e("cr_JsSandboxIsolate", "could not close Pfd", e5);
            }
            throw th;
        }
    }

    public static String t(int i, String str) {
        if (str != null && str.length() > i) {
            if (Character.isHighSurrogate(str.charAt(i - 1))) {
                i--;
            }
            return str.substring(0, i);
        }
        return str;
    }

    public final void consoleClear(int i) {
        C0642Yt c0642Yt = (C0642Yt) this.b.get();
        if (c0642Yt != null) {
            try {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.chromium.android_webview.js_sandbox.common.IJsSandboxConsoleCallback");
                    obtain.writeInt(i);
                    c0642Yt.a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            } catch (RemoteException e2) {
                Log.e("cr_JsSandboxIsolate", "consoleClear notification failed", e2);
            }
        }
    }

    public final void consoleMessage(int i, int i2, String str, String str2, int i3, int i4, String str3) {
        C0642Yt c0642Yt = (C0642Yt) this.b.get();
        if (c0642Yt != null) {
            try {
                c0642Yt.n(i, i2, t(32768, str), t(4096, str2), i3, i4, t(16384, str3));
            } catch (RemoteException e2) {
                Log.e("cr_JsSandboxIsolate", "consoleMessage notification failed", e2);
            }
        }
    }

    public final void n(String str, C0668Zt c0668Zt) {
        synchronized (this.a) {
            try {
                long j = this.c;
                if (j != 0) {
                    N.ZJOOO(0, j, this, str, new JsSandboxIsolateCallback(c0668Zt));
                } else {
                    throw new IllegalStateException("evaluateJavascript() called after close()");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v18, types: [WV.bu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, WV.Yt] */
    /* JADX WARN: Type inference failed for: r2v5, types: [WV.Zt, java.lang.Object] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean ZIIJOO;
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate");
            return true;
        }
        C0668Zt c0668Zt = null;
        C0642Yt c0642Yt = null;
        C0799bu c0799bu = null;
        Object obj2 = null;
        if (i != 1) {
            if (i != 2) {
                boolean z = false;
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        IBinder readStrongBinder = parcel.readStrongBinder();
                        if (readStrongBinder != null) {
                            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("org.chromium.android_webview.js_sandbox.common.IJsSandboxConsoleCallback");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof C0642Yt)) {
                                c0642Yt = (C0642Yt) queryLocalInterface;
                            } else {
                                ?? obj3 = new Object();
                                obj3.a = readStrongBinder;
                                c0642Yt = obj3;
                            }
                        }
                        synchronized (this.a) {
                            if (this.c != 0) {
                                this.b.set(c0642Yt);
                                long j = this.c;
                                if (c0642Yt != null) {
                                    z = true;
                                }
                                N.VJOZ(4, j, this, z);
                            } else {
                                throw new IllegalStateException("setConsoleCallback() called after close()");
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    if (parcel.readInt() != 0) {
                        obj = AssetFileDescriptor.CREATOR.createFromParcel(parcel);
                    } else {
                        obj = null;
                    }
                    AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateSyncCallback");
                        if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof C0799bu)) {
                            c0799bu = (C0799bu) queryLocalInterface2;
                        } else {
                            ?? obj4 = new Object();
                            obj4.a = readStrongBinder2;
                            c0799bu = obj4;
                        }
                    }
                    synchronized (this.a) {
                        if (this.c != 0) {
                            AbstractC2187xX.a(assetFileDescriptor, true);
                            if (assetFileDescriptor.getLength() <= 2147483647L) {
                                N.ZIJJJOOO(0, assetFileDescriptor.getParcelFileDescriptor().getFd(), this.c, assetFileDescriptor.getLength(), assetFileDescriptor.getStartOffset(), this, new JsSandboxIsolateFdCallback(c0799bu), assetFileDescriptor.getParcelFileDescriptor());
                            } else {
                                throw new IllegalArgumentException("Evaluation code larger than 2147483647 bytes not supported");
                            }
                        } else {
                            throw new IllegalStateException("evaluateJavascript() called after close()");
                        }
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    obj2 = AssetFileDescriptor.CREATOR.createFromParcel(parcel);
                }
                AssetFileDescriptor assetFileDescriptor2 = (AssetFileDescriptor) obj2;
                synchronized (this.a) {
                    if (this.c != 0) {
                        AbstractC2187xX.a(assetFileDescriptor2, false);
                        if (assetFileDescriptor2.getLength() <= 2147483647L) {
                            ZIIJOO = N.ZIIJOO(0, assetFileDescriptor2.getParcelFileDescriptor().detachFd(), (int) assetFileDescriptor2.getLength(), this.c, this, readString);
                        } else {
                            throw new IllegalArgumentException("Named data larger than 2147483647 bytes not supported");
                        }
                    } else {
                        throw new IllegalStateException("provideNamedData(String, AssetFileDescriptor) called after close()");
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(ZIIJOO ? 1 : 0);
                return true;
            }
            synchronized (this.a) {
                try {
                    long j2 = this.c;
                    if (j2 != 0) {
                        N.VJO(34, j2, this);
                        this.c = 0L;
                    }
                } finally {
                }
            }
            parcel2.writeNoException();
            return true;
        }
        String readString2 = parcel.readString();
        IBinder readStrongBinder3 = parcel.readStrongBinder();
        if (readStrongBinder3 != null) {
            IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateCallback");
            if (queryLocalInterface3 != null && (queryLocalInterface3 instanceof C0668Zt)) {
                c0668Zt = (C0668Zt) queryLocalInterface3;
            } else {
                ?? obj5 = new Object();
                obj5.a = readStrongBinder3;
                c0668Zt = obj5;
            }
        }
        n(readString2, c0668Zt);
        parcel2.writeNoException();
        return true;
    }

    public final boolean sendTermination(int i, String str) {
        C0734au c0734au = this.d;
        if (c0734au == null) {
            return false;
        }
        try {
            String t = t(32768, str);
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateClient");
                obtain.writeInt(i);
                obtain.writeString(t);
                c0734au.a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                obtain2.recycle();
                obtain.recycle();
                return true;
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
