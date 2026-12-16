package com.android.i18n.timezone;

import android.system.ErrnoException;
import com.android.i18n.timezone.internal.BasicLruCache;
import com.android.i18n.timezone.internal.BufferIterator;
import com.android.i18n.timezone.internal.MemoryMappedFile;
import dalvik.annotation.optimization.ReachabilitySensitive;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ZoneInfoDb {
    private static final int CACHE_SIZE = 1;
    public static final int SIZEOF_INDEX_ENTRY = 52;
    private static final int SIZEOF_TZINT = 4;
    private static final int SIZEOF_TZNAME = 40;
    private int[] byteOffsets;
    private final BasicLruCache<String, ZoneInfoData> cache = new BasicLruCache<String, ZoneInfoData>(1) { // from class: com.android.i18n.timezone.ZoneInfoDb.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.i18n.timezone.internal.BasicLruCache
        public ZoneInfoData create(String id) {
            try {
                return ZoneInfoDb.this.makeZoneInfoDataUncached(id);
            } catch (IOException e) {
                throw new IllegalStateException("Unable to load timezone for ID=" + id, e);
            }
        }
    };
    private boolean closed;
    private String[] ids;

    @ReachabilitySensitive
    private MemoryMappedFile mappedFile;
    private int[] rawUtcOffsetsCache;
    private String version;
    public static final String TZDATA_FILE_NAME = "tzdata";
    private static final ZoneInfoDb DATA = loadTzDataWithFallback(TimeZoneDataFiles.getTimeZoneFilePaths(TZDATA_FILE_NAME));

    public static ZoneInfoDb getInstance() {
        return DATA;
    }

    public static ZoneInfoDb loadTzDataWithFallback(String... paths) {
        for (String path : paths) {
            ZoneInfoDb tzData = new ZoneInfoDb();
            if (tzData.loadData(path)) {
                return tzData;
            }
        }
        return createFallback();
    }

    public static ZoneInfoDb loadTzData(String path) {
        ZoneInfoDb tzData = new ZoneInfoDb();
        if (tzData.loadData(path)) {
            return tzData;
        }
        return null;
    }

    private static ZoneInfoDb createFallback() {
        ZoneInfoDb tzData = new ZoneInfoDb();
        tzData.populateFallback();
        return tzData;
    }

    private ZoneInfoDb() {
    }

    public BufferIterator getBufferIterator(String id) {
        checkNotClosed();
        int index = Arrays.binarySearch(this.ids, id);
        if (index < 0) {
            return null;
        }
        int byteOffset = this.byteOffsets[index];
        BufferIterator it = this.mappedFile.bigEndianIterator();
        it.skip(byteOffset);
        return it;
    }

    private void populateFallback() {
        this.version = "missing";
        this.ids = new String[]{"GMT"};
        int[] iArr = new int[1];
        this.rawUtcOffsetsCache = iArr;
        this.byteOffsets = iArr;
    }

    private boolean loadData(String path) {
        try {
            this.mappedFile = MemoryMappedFile.mmapRO(path);
            try {
                readHeader();
                return true;
            } catch (Exception e) {
                close();
                return false;
            }
        } catch (ErrnoException e2) {
            return false;
        }
    }

    private void readHeader() throws IOException {
        BufferIterator it = this.mappedFile.bigEndianIterator();
        try {
            byte[] tzdata_version = new byte[12];
            it.readByteArray(tzdata_version, 0, tzdata_version.length);
            String magic = new String(tzdata_version, 0, 6, StandardCharsets.US_ASCII);
            if (!magic.equals(TZDATA_FILE_NAME) || tzdata_version[11] != 0) {
                throw new IOException("bad tzdata magic: " + Arrays.toString(tzdata_version));
            }
            this.version = new String(tzdata_version, 6, 5, StandardCharsets.US_ASCII);
            int fileSize = this.mappedFile.size();
            int index_offset = it.readInt();
            int data_offset = it.readInt();
            int final_offset = it.readInt();
            if (index_offset >= data_offset || data_offset >= final_offset || final_offset > fileSize) {
                throw new IOException("Invalid offset: index_offset=" + index_offset + ", data_offset=" + data_offset + ", final_offset=" + final_offset + ", fileSize=" + fileSize);
            }
            readIndex(it, index_offset, data_offset);
        } catch (IndexOutOfBoundsException e) {
            throw new IOException("Invalid read from data file", e);
        }
    }

    private void readIndex(BufferIterator it, int indexOffset, int dataOffset) throws IOException {
        it.seek(indexOffset);
        byte[] idBytes = new byte[40];
        int indexSize = dataOffset - indexOffset;
        if (indexSize % 52 != 0) {
            throw new IOException("Index size is not divisible by 52, indexSize=" + indexSize);
        }
        int entryCount = indexSize / 52;
        this.byteOffsets = new int[entryCount];
        this.ids = new String[entryCount];
        for (int i = 0; i < entryCount; i++) {
            it.readByteArray(idBytes, 0, idBytes.length);
            this.byteOffsets[i] = it.readInt();
            int[] iArr = this.byteOffsets;
            iArr[i] = iArr[i] + dataOffset;
            int length = it.readInt();
            if (length < 44) {
                throw new IOException("length in index file < sizeof(tzhead)");
            }
            it.skip(4);
            int len = 0;
            while (len < idBytes.length && idBytes[len] != 0) {
                len++;
            }
            if (len == 0) {
                throw new IOException("Invalid ID at index=" + i);
            }
            String zoneId = new String(idBytes, 0, len, StandardCharsets.US_ASCII);
            this.ids[i] = zoneId.intern();
            if (i > 0 && this.ids[i].compareTo(this.ids[i - 1]) <= 0) {
                throw new IOException("Index not sorted or contains multiple entries with the same ID, index=" + i + ", ids[i]=" + this.ids[i] + ", ids[i - 1]=" + this.ids[i - 1]);
            }
        }
    }

    public static void validateTzData(String path) throws IOException {
        ZoneInfoDb tzData = loadTzData(path);
        if (tzData == null) {
            throw new IOException("failed to read tzData at " + path);
        }
        try {
            tzData.validate();
        } finally {
            tzData.close();
        }
    }

    private void validate() throws IOException {
        checkNotClosed();
        for (String id : getAvailableIDs()) {
            ZoneInfoData zoneInfoData = makeZoneInfoDataUncached(id);
            if (zoneInfoData == null) {
                throw new IOException("Unable to find data for ID=" + id);
            }
        }
    }

    ZoneInfoData makeZoneInfoDataUncached(String id) throws IOException {
        BufferIterator it = getBufferIterator(id);
        if (it == null) {
            return null;
        }
        return ZoneInfoData.readTimeZone(id, it);
    }

    public String[] getAvailableIDs() {
        checkNotClosed();
        return (String[]) this.ids.clone();
    }

    public String[] getAvailableIDs(int rawUtcOffset) {
        checkNotClosed();
        List<String> matches = new ArrayList<>();
        int[] rawUtcOffsets = getRawUtcOffsets();
        for (int i = 0; i < rawUtcOffsets.length; i++) {
            if (rawUtcOffsets[i] == rawUtcOffset) {
                matches.add(this.ids[i]);
            }
        }
        int i2 = matches.size();
        return (String[]) matches.toArray(new String[i2]);
    }

    private synchronized int[] getRawUtcOffsets() {
        if (this.rawUtcOffsetsCache != null) {
            return this.rawUtcOffsetsCache;
        }
        this.rawUtcOffsetsCache = new int[this.ids.length];
        for (int i = 0; i < this.ids.length; i++) {
            this.rawUtcOffsetsCache[i] = this.cache.get(this.ids[i]).getRawOffset();
        }
        return this.rawUtcOffsetsCache;
    }

    public String getVersion() {
        checkNotClosed();
        return this.version;
    }

    public ZoneInfoData makeZoneInfoData(String id) {
        checkNotClosed();
        ZoneInfoData zoneInfoData = this.cache.get(id);
        return zoneInfoData;
    }

    public boolean hasTimeZone(String id) {
        checkNotClosed();
        return Arrays.binarySearch(this.ids, id) >= 0;
    }

    public void close() {
        if (!this.closed) {
            this.closed = true;
            this.ids = null;
            this.byteOffsets = null;
            this.rawUtcOffsetsCache = null;
            this.cache.evictAll();
            if (this.mappedFile != null) {
                try {
                    this.mappedFile.close();
                } catch (ErrnoException e) {
                }
                this.mappedFile = null;
            }
        }
    }

    private void checkNotClosed() throws IllegalStateException {
        if (this.closed) {
            throw new IllegalStateException("ZoneInfoDB instance is closed");
        }
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
