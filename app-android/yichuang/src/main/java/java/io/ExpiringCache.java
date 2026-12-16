package java.io;

import java.net.HttpURLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class ExpiringCache {
    private int MAX_ENTRIES;
    private Map<String, Entry> map;
    private long millisUntilExpiration;
    private int queryCount;
    private int queryOverflow;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Entry {
        private long timestamp;
        private String val;

        Entry(long timestamp, String val) {
            this.timestamp = timestamp;
            this.val = val;
        }

        long timestamp() {
            return this.timestamp;
        }

        void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }

        String val() {
            return this.val;
        }

        void setVal(String val) {
            this.val = val;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExpiringCache() {
        this(30000L);
    }

    ExpiringCache(long millisUntilExpiration) {
        this.queryOverflow = HttpURLConnection.HTTP_MULT_CHOICE;
        this.MAX_ENTRIES = HttpURLConnection.HTTP_OK;
        this.millisUntilExpiration = millisUntilExpiration;
        this.map = new LinkedHashMap<String, Entry>() { // from class: java.io.ExpiringCache.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, Entry> eldest) {
                return size() > ExpiringCache.this.MAX_ENTRIES;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String get(String key) {
        int i = this.queryCount + 1;
        this.queryCount = i;
        if (i >= this.queryOverflow) {
            cleanup();
        }
        Entry entry = entryFor(key);
        if (entry == null) {
            return null;
        }
        return entry.val();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void put(String key, String val) {
        int i = this.queryCount + 1;
        this.queryCount = i;
        if (i >= this.queryOverflow) {
            cleanup();
        }
        Entry entry = entryFor(key);
        if (entry != null) {
            entry.setTimestamp(System.currentTimeMillis());
            entry.setVal(val);
        } else {
            this.map.put(key, new Entry(System.currentTimeMillis(), val));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void clear() {
        this.map.clear();
    }

    private Entry entryFor(String key) {
        Entry entry = this.map.get(key);
        if (entry != null) {
            long delta = System.currentTimeMillis() - entry.timestamp();
            if (delta < 0 || delta >= this.millisUntilExpiration) {
                this.map.remove(key);
                return null;
            }
            return entry;
        }
        return entry;
    }

    private void cleanup() {
        Set<String> keySet = this.map.keySet();
        String[] keys = new String[keySet.size()];
        int i = 0;
        for (String key : keySet) {
            keys[i] = key;
            i++;
        }
        for (String str : keys) {
            entryFor(str);
        }
        this.queryCount = 0;
    }
}
