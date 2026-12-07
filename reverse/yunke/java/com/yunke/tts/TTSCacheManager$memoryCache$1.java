package com.yunke.tts;
public final class TTSCacheManager$memoryCache$1 extends java.util.LinkedHashMap {

    public TTSCacheManager$memoryCache$1()
    {
        super(50, 1061158912, 1);
        return;
    }

    public final bridge boolean containsKey(Object p2)
    {
        if ((p2 instanceof String)) {
            return this.containsKey(((String) p2));
        } else {
            return 0;
        }
    }

    public bridge boolean containsKey(String p1)
    {
        return super.containsKey(p1);
    }

    public bridge boolean containsValue(com.yunke.tts.db.table.TTSCacheEntity p1)
    {
        return super.containsValue(p1);
    }

    public final bridge boolean containsValue(Object p2)
    {
        if ((p2 instanceof com.yunke.tts.db.table.TTSCacheEntity)) {
            return this.containsValue(((com.yunke.tts.db.table.TTSCacheEntity) p2));
        } else {
            return 0;
        }
    }

    public final bridge java.util.Set entrySet()
    {
        return this.getEntries();
    }

    public final bridge com.yunke.tts.db.table.TTSCacheEntity get(Object p2)
    {
        if ((p2 instanceof String)) {
            return this.get(((String) p2));
        } else {
            return 0;
        }
    }

    public bridge com.yunke.tts.db.table.TTSCacheEntity get(String p1)
    {
        return ((com.yunke.tts.db.table.TTSCacheEntity) super.get(p1));
    }

    public final bridge synthetic Object get(Object p2)
    {
        if ((p2 instanceof String)) {
            return this.get(((String) p2));
        } else {
            return 0;
        }
    }

    public bridge java.util.Set getEntries()
    {
        return super.entrySet();
    }

    public bridge java.util.Set getKeys()
    {
        return super.keySet();
    }

    public final bridge com.yunke.tts.db.table.TTSCacheEntity getOrDefault(Object p2, com.yunke.tts.db.table.TTSCacheEntity p3)
    {
        if ((p2 instanceof String)) {
            return this.getOrDefault(((String) p2), p3);
        } else {
            return p3;
        }
    }

    public bridge com.yunke.tts.db.table.TTSCacheEntity getOrDefault(String p1, com.yunke.tts.db.table.TTSCacheEntity p2)
    {
        return ((com.yunke.tts.db.table.TTSCacheEntity) super.getOrDefault(p1, p2));
    }

    public final bridge synthetic Object getOrDefault(Object p2, Object p3)
    {
        if ((p2 instanceof String)) {
            return this.getOrDefault(((String) p2), ((com.yunke.tts.db.table.TTSCacheEntity) p3));
        } else {
            return p3;
        }
    }

    public bridge int getSize()
    {
        return super.size();
    }

    public bridge java.util.Collection getValues()
    {
        return super.values();
    }

    public final bridge java.util.Set keySet()
    {
        return this.getKeys();
    }

    public final bridge com.yunke.tts.db.table.TTSCacheEntity remove(Object p2)
    {
        if ((p2 instanceof String)) {
            return this.remove(((String) p2));
        } else {
            return 0;
        }
    }

    public bridge com.yunke.tts.db.table.TTSCacheEntity remove(String p1)
    {
        return ((com.yunke.tts.db.table.TTSCacheEntity) super.remove(p1));
    }

    public final bridge synthetic Object remove(Object p2)
    {
        if ((p2 instanceof String)) {
            return this.remove(((String) p2));
        } else {
            return 0;
        }
    }

    public final bridge boolean remove(Object p3, Object p4)
    {
        if ((p3 instanceof String)) {
            if ((p4 instanceof com.yunke.tts.db.table.TTSCacheEntity)) {
                return this.remove(((String) p3), ((com.yunke.tts.db.table.TTSCacheEntity) p4));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public bridge boolean remove(String p1, com.yunke.tts.db.table.TTSCacheEntity p2)
    {
        return super.remove(p1, p2);
    }

    public boolean removeEldestEntry(java.util.Map$Entry p1)
    {
        if (this.size() <= 50) {
            return 0;
        } else {
            return 1;
        }
    }

    public final bridge int size()
    {
        return this.getSize();
    }

    public final bridge java.util.Collection values()
    {
        return this.getValues();
    }
}
