package com.android.i18n.timezone;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class DebugInfo {
    private final List<DebugEntry> entries = new ArrayList();

    public DebugInfo addStringEntry(String key, String value) {
        this.entries.add(new DebugEntry(key, value));
        return this;
    }

    public DebugInfo addStringEntry(String key, int value) {
        addStringEntry(key, Integer.toString(value));
        return this;
    }

    public List<DebugEntry> getDebugEntries() {
        return this.entries;
    }

    public DebugEntry getDebugEntry(String key) {
        for (DebugEntry entry : getDebugEntries()) {
            if (key.equals(entry.getKey())) {
                return entry;
            }
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class DebugEntry {
        private final String key;
        private final String stringValue;

        public DebugEntry(String key, String stringValue) {
            this.key = key;
            this.stringValue = stringValue;
        }

        public String getKey() {
            return this.key;
        }

        public String getStringValue() {
            return this.stringValue;
        }
    }
}
