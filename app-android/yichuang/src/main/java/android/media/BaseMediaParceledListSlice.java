package android.media;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
abstract class BaseMediaParceledListSlice<T> implements Parcelable {
    private static final boolean DEBUG = false;
    private static final int MAX_IPC_SIZE = 65536;
    private static String TAG = "BaseMediaParceledListSlice";
    private int mInlineCountLimit = Integer.MAX_VALUE;
    private final List<T> mList;

    abstract Parcelable.Creator<?> readParcelableCreator(Parcel parcel, ClassLoader classLoader);

    abstract void writeElement(T t, Parcel parcel, int i);

    abstract void writeParcelableCreator(T t, Parcel parcel);

    public BaseMediaParceledListSlice(List<T> list) {
        this.mList = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseMediaParceledListSlice(Parcel parcel, ClassLoader classLoader) {
        int readInt = parcel.readInt();
        this.mList = new ArrayList(readInt);
        if (readInt <= 0) {
            return;
        }
        Parcelable.Creator<?> readParcelableCreator = readParcelableCreator(parcel, classLoader);
        Class<?> cls = null;
        int i = 0;
        while (i < readInt && parcel.readInt() != 0) {
            T readCreator = readCreator(readParcelableCreator, parcel, classLoader);
            if (cls == null) {
                cls = readCreator.getClass();
            } else {
                verifySameType(cls, readCreator.getClass());
            }
            this.mList.add(readCreator);
            i++;
        }
        if (i >= readInt) {
            return;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        while (i < readInt) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            obtain.writeInt(i);
            try {
                readStrongBinder.transact(1, obtain, obtain2, 0);
                while (i < readInt && obtain2.readInt() != 0) {
                    T readCreator2 = readCreator(readParcelableCreator, obtain2, classLoader);
                    if (cls == null) {
                        cls = readCreator2.getClass();
                    } else {
                        verifySameType(cls, readCreator2.getClass());
                    }
                    this.mList.add(readCreator2);
                    i++;
                }
                obtain2.recycle();
                obtain.recycle();
            } catch (RemoteException e) {
                Log.w(TAG, "Failure retrieving array; only received " + i + " of " + readInt, e);
                return;
            }
        }
    }

    private T readCreator(Parcelable.Creator<?> creator, Parcel parcel, ClassLoader classLoader) {
        if (creator instanceof Parcelable.ClassLoaderCreator) {
            return (T) ((Parcelable.ClassLoaderCreator) creator).createFromParcel(parcel, classLoader);
        }
        return (T) creator.createFromParcel(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void verifySameType(Class<?> cls, Class<?> cls2) {
        if (cls2.equals(cls)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't unparcel type ");
        sb.append(cls2.getName());
        sb.append(" in list of type ");
        sb.append(cls == null ? null : cls.getName());
        throw new IllegalArgumentException(sb.toString());
    }

    public List<T> getList() {
        return this.mList;
    }

    public void setInlineCountLimit(int i) {
        this.mInlineCountLimit = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
    
        r7.writeInt(0);
        r7.writeStrongBinder(new android.media.BaseMediaParceledListSlice.AnonymousClass1(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        return;
     */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeToParcel(android.os.Parcel r7, final int r8) {
        /*
            r6 = this;
            java.util.List<T> r0 = r6.mList
            int r0 = r0.size()
            r7.writeInt(r0)
            if (r0 <= 0) goto L52
            java.util.List<T> r1 = r6.mList
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.lang.Class r1 = r1.getClass()
            java.util.List<T> r3 = r6.mList
            java.lang.Object r3 = r3.get(r2)
            r6.writeParcelableCreator(r3, r7)
            r3 = r2
        L20:
            if (r3 >= r0) goto L45
            int r4 = r6.mInlineCountLimit
            if (r3 >= r4) goto L45
            int r4 = r7.dataSize()
            r5 = 65536(0x10000, float:9.18355E-41)
            if (r4 >= r5) goto L45
            r4 = 1
            r7.writeInt(r4)
            java.util.List<T> r4 = r6.mList
            java.lang.Object r4 = r4.get(r3)
            java.lang.Class r5 = r4.getClass()
            verifySameType(r1, r5)
            r6.writeElement(r4, r7, r8)
            int r3 = r3 + 1
            goto L20
        L45:
            if (r3 >= r0) goto L52
            r7.writeInt(r2)
            android.media.BaseMediaParceledListSlice$1 r2 = new android.media.BaseMediaParceledListSlice$1
            r2.<init>()
            r7.writeStrongBinder(r2)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.media.BaseMediaParceledListSlice.writeToParcel(android.os.Parcel, int):void");
    }
}
