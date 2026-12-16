package com.bytedance.bdinstall.h.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.a.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IOAIDService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface f extends IInterface {
    void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    void a(e eVar) throws RemoteException;

    void b(e eVar) throws RemoteException;

    /* compiled from: IOAIDService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a extends Binder implements f {
        public static f a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, f.class)) {
                return (f) ZeusTransformUtils.preCheckCast(queryLocalInterface, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return new C0047a(iBinder2);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                a(e.a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString("com.hihonor.cloudservice.oaid.IOAIDService");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
            b(e.a.a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IOAIDService.java */
        /* renamed from: com.bytedance.bdinstall.h.a.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class C0047a implements f {
            public static f a;
            private IBinder b;

            C0047a(IBinder iBinder) {
                this.b = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.b;
            }

            @Override // com.bytedance.bdinstall.h.a.f
            public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeFloat(f);
                    obtain.writeDouble(d);
                    obtain.writeString(str);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.b.transact(1, obtain, obtain2, 0) && a.a() != null) {
                        a.a().a(i, j, z, f, d, str);
                        obtain2.recycle();
                        obtain.recycle();
                    } else {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.bdinstall.h.a.f
            public void a(e eVar) throws RemoteException {
                e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeStrongBinder(eVar2 != null ? eVar2.asBinder() : null);
                    if (!this.b.transact(2, obtain, obtain2, 0) && a.a() != null) {
                        a.a().a(eVar2);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.bdinstall.h.a.f
            public void b(e eVar) throws RemoteException {
                e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeStrongBinder(eVar2 != null ? eVar2.asBinder() : null);
                    if (!this.b.transact(3, obtain, obtain2, 0) && a.a() != null) {
                        a.a().b(eVar2);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static f a() {
            return C0047a.a;
        }
    }
}
