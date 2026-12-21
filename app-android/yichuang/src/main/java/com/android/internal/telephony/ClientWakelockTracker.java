package com.android.internal.telephony;

import android.os.SystemClock;
import android.telephony.ClientRequestStats;
import com.android.internal.annotations.VisibleForTesting;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ClientWakelockTracker {
    public static final String LOG_TAG = "ClientWakelockTracker";

    @VisibleForTesting
    public HashMap<String, ClientWakelockAccountant> mClients = new HashMap<>();

    @VisibleForTesting
    public ArrayList<ClientWakelockAccountant> mActiveClients = new ArrayList<>();

    @VisibleForTesting
    public void startTracking(String str, int i, int i2, int i3) {
        ClientWakelockAccountant clientWakelockAccountant = getClientWakelockAccountant(str);
        long uptimeMillis = SystemClock.uptimeMillis();
        clientWakelockAccountant.startAttributingWakelock(i, i2, i3, uptimeMillis);
        updateConcurrentRequests(i3, uptimeMillis);
        synchronized (this.mActiveClients) {
            try {
                if (!this.mActiveClients.contains(clientWakelockAccountant)) {
                    this.mActiveClients.add(clientWakelockAccountant);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public void stopTracking(String str, int i, int i2, int i3) {
        ClientWakelockAccountant clientWakelockAccountant = getClientWakelockAccountant(str);
        long uptimeMillis = SystemClock.uptimeMillis();
        clientWakelockAccountant.stopAttributingWakelock(i, i2, uptimeMillis);
        if (clientWakelockAccountant.getPendingRequestCount() == 0) {
            synchronized (this.mActiveClients) {
                this.mActiveClients.remove(clientWakelockAccountant);
            }
        }
        updateConcurrentRequests(i3, uptimeMillis);
    }

    @VisibleForTesting
    public void stopTrackingAll() {
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this.mActiveClients) {
            try {
                Iterator<ClientWakelockAccountant> it = this.mActiveClients.iterator();
                while (it.hasNext()) {
                    it.next().stopAllPendingRequests(uptimeMillis);
                }
                this.mActiveClients.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<ClientRequestStats> getClientRequestStats() {
        ArrayList arrayList;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this.mClients) {
            try {
                arrayList = new ArrayList(this.mClients.size());
                Iterator<String> it = this.mClients.keySet().iterator();
                while (it.hasNext()) {
                    ClientWakelockAccountant clientWakelockAccountant = this.mClients.get(it.next());
                    clientWakelockAccountant.updatePendingRequestWakelockTime(uptimeMillis);
                    arrayList.add(new ClientRequestStats(clientWakelockAccountant.mRequestStats));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private ClientWakelockAccountant getClientWakelockAccountant(String str) {
        ClientWakelockAccountant clientWakelockAccountant;
        synchronized (this.mClients) {
            try {
                if (this.mClients.containsKey(str)) {
                    clientWakelockAccountant = this.mClients.get(str);
                } else {
                    ClientWakelockAccountant clientWakelockAccountant2 = new ClientWakelockAccountant(str);
                    this.mClients.put(str, clientWakelockAccountant2);
                    clientWakelockAccountant = clientWakelockAccountant2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return clientWakelockAccountant;
    }

    private void updateConcurrentRequests(int i, long j) {
        if (i != 0) {
            synchronized (this.mActiveClients) {
                try {
                    Iterator<ClientWakelockAccountant> it = this.mActiveClients.iterator();
                    while (it.hasNext()) {
                        it.next().changeConcurrentRequests(i, j);
                    }
                } finally {
                }
            }
        }
    }

    public boolean isClientActive(String str) {
        ClientWakelockAccountant clientWakelockAccountant = getClientWakelockAccountant(str);
        synchronized (this.mActiveClients) {
            try {
                return this.mActiveClients.contains(clientWakelockAccountant);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dumpClientRequestTracker(PrintWriter printWriter) {
        printWriter.println("-------mClients---------------");
        synchronized (this.mClients) {
            try {
                for (String str : this.mClients.keySet()) {
                    printWriter.println("Client : " + str);
                    printWriter.println(this.mClients.get(str).toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
