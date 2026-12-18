package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.telephony.Rlog;
import com.android.internal.annotations.VisibleForTesting;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class WapPushCache {
    private static final long CACHE_EXPIRY_TIME = TimeUnit.DAYS.toMillis(14);
    private static final HashMap<String, CacheEntry> sMessageSizes = new LinkedHashMap<String, CacheEntry>() { // from class: com.android.internal.telephony.WapPushCache.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, CacheEntry> entry) {
            return size() > 500;
        }
    };

    @VisibleForTesting
    public static TelephonyFacade sTelephonyFacade = new TelephonyFacade();

    public static void putWapMessageSize(@NonNull byte[] bArr, @NonNull byte[] bArr2, long j) {
        long elapsedSinceBootMillis = sTelephonyFacade.getElapsedSinceBootMillis() + CACHE_EXPIRY_TIME;
        if (j <= 0) {
            Rlog.e("WAP PUSH CACHE", "Invalid message size of " + j + ". Not inserting.");
            return;
        }
        HashMap<String, CacheEntry> hashMap = sMessageSizes;
        synchronized (hashMap) {
            hashMap.put(Arrays.toString(bArr), new CacheEntry(j, elapsedSinceBootMillis));
            hashMap.put(Arrays.toString(ByteBuffer.allocate(bArr.length + bArr2.length).put(bArr).put(bArr2).array()), new CacheEntry(j, elapsedSinceBootMillis));
            invalidateOldEntries();
        }
    }

    private static void invalidateOldEntries() {
        long elapsedSinceBootMillis = sTelephonyFacade.getElapsedSinceBootMillis();
        Iterator<CacheEntry> it = sMessageSizes.values().iterator();
        while (it.hasNext() && it.next().mExpiry < elapsedSinceBootMillis) {
            it.remove();
        }
    }

    public static long getWapMessageSize(@NonNull byte[] bArr) {
        if (bArr.length == 0) {
            throw new IllegalArgumentException("Found empty locationUrl");
        }
        CacheEntry cacheEntry = sMessageSizes.get(Arrays.toString(bArr));
        if (cacheEntry == null) {
            throw new NoSuchElementException("No cached WAP size for locationUrl " + Arrays.toString(bArr));
        }
        return cacheEntry.mSize;
    }

    @VisibleForTesting
    public static void clear() {
        sMessageSizes.clear();
    }

    @VisibleForTesting
    public static int size() {
        return sMessageSizes.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class CacheEntry {
        private final long mExpiry;
        private final long mSize;

        CacheEntry(long j, long j2) {
            this.mSize = j;
            this.mExpiry = j2;
        }
    }
}
