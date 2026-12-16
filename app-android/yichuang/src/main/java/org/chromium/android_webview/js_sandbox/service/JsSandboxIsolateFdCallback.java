package org.chromium.android_webview.js_sandbox.service;

import WV.C0799bu;
import android.content.res.AssetFileDescriptor;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JsSandboxIsolateFdCallback {
    public final C0799bu a;

    public JsSandboxIsolateFdCallback(C0799bu c0799bu) {
        this.a = c0799bu;
    }

    public final void onError(int i, int i2, int i3) {
        try {
            ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(i2);
            try {
                this.a.n(i, new AssetFileDescriptor(adoptFd, 0L, i3));
                if (adoptFd != null) {
                    adoptFd.close();
                }
            } finally {
            }
        } catch (RemoteException | IOException e) {
            Log.e("cr_JsSandboxIsolateFdCallback", "reporting error failed", e);
        }
    }

    public final void onResult(int i, int i2) {
        try {
            ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(i);
            try {
                AssetFileDescriptor assetFileDescriptor = new AssetFileDescriptor(adoptFd, 0L, i2);
                C0799bu c0799bu = this.a;
                c0799bu.getClass();
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateSyncCallback");
                    obtain.writeInt(1);
                    assetFileDescriptor.writeToParcel(obtain, 0);
                    c0799bu.a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                    if (adoptFd != null) {
                        adoptFd.close();
                    }
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            } finally {
            }
        } catch (RemoteException | IOException e) {
            Log.e("cr_JsSandboxIsolateFdCallback", "reporting result failed", e);
        }
    }
}
