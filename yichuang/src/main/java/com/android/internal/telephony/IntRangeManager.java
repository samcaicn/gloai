package com.android.internal.telephony;

import android.compat.annotation.UnsupportedAppUsage;
import com.android.internal.telephony.IntRangeManager;
import com.android.internal.telephony.util.NetworkStackConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public abstract class IntRangeManager {

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ArrayList<IntRange> mRanges = new ArrayList<>();

    protected abstract void addRange(int i, int i2, boolean z);

    protected abstract boolean finishUpdate();

    protected abstract void startUpdate();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class IntRange {
        final ArrayList<ClientRange> mClients;
        int mEndId;
        int mStartId;

        IntRange(int i, int i2, String str) {
            this.mStartId = i;
            this.mEndId = i2;
            ArrayList<ClientRange> arrayList = new ArrayList<>(4);
            this.mClients = arrayList;
            arrayList.add(new ClientRange(i, i2, str));
        }

        IntRange(ClientRange clientRange) {
            this.mStartId = clientRange.mStartId;
            this.mEndId = clientRange.mEndId;
            ArrayList<ClientRange> arrayList = new ArrayList<>(4);
            this.mClients = arrayList;
            arrayList.add(clientRange);
        }

        IntRange(IntRange intRange, int i) {
            this.mStartId = intRange.mStartId;
            this.mEndId = intRange.mEndId;
            this.mClients = new ArrayList<>(intRange.mClients.size());
            for (int i2 = 0; i2 < i; i2++) {
                this.mClients.add(intRange.mClients.get(i2));
            }
        }

        void insert(ClientRange clientRange) {
            int size = this.mClients.size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                ClientRange clientRange2 = this.mClients.get(i2);
                if (clientRange.mStartId <= clientRange2.mStartId) {
                    if (clientRange.equals(clientRange2)) {
                        return;
                    }
                    if (clientRange.mStartId != clientRange2.mStartId || clientRange.mEndId <= clientRange2.mEndId) {
                        this.mClients.add(i2, clientRange);
                        return;
                    } else {
                        i = i2 + 1;
                        if (i >= size) {
                            break;
                        }
                    }
                }
            }
            if (i != -1 && i < size) {
                this.mClients.add(i, clientRange);
            } else {
                this.mClients.add(clientRange);
            }
        }

        public String toString() {
            return "[" + this.mStartId + "-" + this.mEndId + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class ClientRange {
        final String mClient;
        final int mEndId;
        final int mStartId;

        ClientRange(int i, int i2, String str) {
            this.mStartId = i;
            this.mEndId = i2;
            this.mClient = str;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof ClientRange)) {
                return false;
            }
            ClientRange clientRange = (ClientRange) obj;
            return this.mStartId == clientRange.mStartId && this.mEndId == clientRange.mEndId && this.mClient.equals(clientRange.mClient);
        }

        public int hashCode() {
            return (((this.mStartId * 31) + this.mEndId) * 31) + this.mClient.hashCode();
        }
    }

    public synchronized void clearRanges() {
        this.mRanges.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0067 A[Catch: all -> 0x001d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:15:0x0025, B:17:0x0031, B:20:0x0035, B:24:0x0041, B:133:0x0045, B:135:0x0049, B:137:0x0057, B:139:0x005b, B:141:0x0061, B:143:0x0067, B:145:0x0073, B:147:0x0079, B:148:0x007b, B:73:0x0091, B:75:0x0097, B:82:0x00a8, B:84:0x00ae, B:91:0x00c2, B:109:0x00ce, B:111:0x00d4, B:113:0x00e5, B:93:0x0100, B:97:0x0104, B:99:0x010b, B:101:0x011e, B:121:0x013c, B:123:0x0142, B:125:0x0153, B:32:0x0174, B:37:0x0184, B:39:0x0193, B:43:0x019b, B:45:0x01a4, B:50:0x01b2, B:52:0x01be, B:53:0x01c3, B:55:0x01cc, B:58:0x01d2, B:60:0x01df, B:156:0x01fe, B:158:0x0204), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0089 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean enableRange(int r12, int r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.IntRangeManager.enableRange(int, int, java.lang.String):boolean");
    }

    public synchronized boolean disableRange(int i, int i2, String str) {
        boolean z;
        int size = this.mRanges.size();
        for (int i3 = 0; i3 < size; i3++) {
            IntRange intRange = this.mRanges.get(i3);
            if (i < intRange.mStartId) {
                return false;
            }
            if (i2 <= intRange.mEndId) {
                ArrayList<ClientRange> arrayList = intRange.mClients;
                int size2 = arrayList.size();
                if (size2 == 1) {
                    ClientRange clientRange = arrayList.get(0);
                    if (clientRange.mStartId != i || clientRange.mEndId != i2 || !clientRange.mClient.equals(str)) {
                        return false;
                    }
                    this.mRanges.remove(i3);
                    if (updateRanges()) {
                        return true;
                    }
                    this.mRanges.add(i3, intRange);
                    return false;
                }
                int i4 = NetworkStackConstants.NEIGHBOR_ADVERTISEMENT_FLAG_ROUTER;
                for (int i5 = 0; i5 < size2; i5++) {
                    ClientRange clientRange2 = arrayList.get(i5);
                    if (clientRange2.mStartId == i && clientRange2.mEndId == i2 && clientRange2.mClient.equals(str)) {
                        if (i5 == size2 - 1) {
                            if (intRange.mEndId == i4) {
                                arrayList.remove(i5);
                                return true;
                            }
                            arrayList.remove(i5);
                            intRange.mEndId = i4;
                            if (updateRanges()) {
                                return true;
                            }
                            arrayList.add(i5, clientRange2);
                            intRange.mEndId = clientRange2.mEndId;
                            return false;
                        }
                        IntRange intRange2 = new IntRange(intRange, i5);
                        if (i5 == 0) {
                            int i6 = arrayList.get(1).mStartId;
                            if (i6 != intRange.mStartId) {
                                intRange2.mStartId = i6;
                                z = true;
                            } else {
                                z = false;
                            }
                            i4 = arrayList.get(1).mEndId;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i7 = i5 + 1; i7 < size2; i7++) {
                            ClientRange clientRange3 = arrayList.get(i7);
                            if (clientRange3.mStartId > i4 + 1) {
                                intRange2.mEndId = i4;
                                arrayList2.add(intRange2);
                                intRange2 = new IntRange(clientRange3);
                                z = true;
                            } else {
                                int i8 = intRange2.mEndId;
                                int i9 = clientRange3.mEndId;
                                if (i8 < i9) {
                                    intRange2.mEndId = i9;
                                }
                                intRange2.mClients.add(clientRange3);
                            }
                            int i10 = clientRange3.mEndId;
                            if (i10 > i4) {
                                i4 = i10;
                            }
                        }
                        if (i4 < i2) {
                            intRange2.mEndId = i4;
                            z = true;
                        }
                        arrayList2.add(intRange2);
                        this.mRanges.remove(i3);
                        this.mRanges.addAll(i3, arrayList2);
                        if (!z || updateRanges()) {
                            return true;
                        }
                        this.mRanges.removeAll(arrayList2);
                        this.mRanges.add(i3, intRange);
                        return false;
                    }
                    int i11 = clientRange2.mEndId;
                    if (i11 > i4) {
                        i4 = i11;
                    }
                }
            }
        }
        return false;
    }

    public boolean updateRanges() {
        startUpdate();
        populateAllRanges();
        return finishUpdate();
    }

    protected boolean tryAddRanges(int i, int i2, boolean z) {
        startUpdate();
        populateAllRanges();
        addRange(i, i2, z);
        return finishUpdate();
    }

    public boolean isEmpty() {
        return this.mRanges.isEmpty();
    }

    private void populateAllRanges() {
        Iterator<IntRange> it = this.mRanges.iterator();
        while (it.hasNext()) {
            IntRange next = it.next();
            addRange(next.mStartId, next.mEndId, true);
        }
    }

    public String toString() {
        return (String) this.mRanges.stream().map(new Function() { // from class: com.android.internal.telephony.IntRangeManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((IntRangeManager.IntRange) obj).toString();
            }
        }).collect(Collectors.joining(","));
    }
}
