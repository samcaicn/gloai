package com.android.internal.os;

import android.os.BatteryConsumer;
import android.os.BatteryStats;
import android.os.Bundle;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.util.IndentingPrintWriter;
import android.util.Slog;
import android.util.SparseArray;
import com.android.internal.os.BatteryStatsHistory;
import com.android.modules.utils.TypedXmlSerializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class PowerStats {
    private static final byte PARCEL_FORMAT_VERSION = 2;
    private static final int PARCEL_FORMAT_VERSION_MASK = 255;
    private static final String TAG = "PowerStats";
    public final Descriptor descriptor;
    public long durationMs;
    public long[] stats;
    private static final BatteryStatsHistory.VarintParceler VARINT_PARCELER = new BatteryStatsHistory.VarintParceler();
    private static final int PARCEL_FORMAT_VERSION_SHIFT = Integer.numberOfTrailingZeros(255);
    private static final int STATS_ARRAY_LENGTH_MASK = 65280;
    private static final int STATS_ARRAY_LENGTH_SHIFT = Integer.numberOfTrailingZeros(STATS_ARRAY_LENGTH_MASK);
    public static final int MAX_STATS_ARRAY_LENGTH = (1 << Integer.bitCount(STATS_ARRAY_LENGTH_MASK)) - 1;
    private static final int STATE_STATS_ARRAY_LENGTH_MASK = 16711680;
    private static final int STATE_STATS_ARRAY_LENGTH_SHIFT = Integer.numberOfTrailingZeros(STATE_STATS_ARRAY_LENGTH_MASK);
    public static final int MAX_STATE_STATS_ARRAY_LENGTH = (1 << Integer.bitCount(STATE_STATS_ARRAY_LENGTH_MASK)) - 1;
    private static final int UID_STATS_ARRAY_LENGTH_MASK = -16777216;
    private static final int UID_STATS_ARRAY_LENGTH_SHIFT = Integer.numberOfTrailingZeros(UID_STATS_ARRAY_LENGTH_MASK);
    public static final int MAX_UID_STATS_ARRAY_LENGTH = (1 << Integer.bitCount(UID_STATS_ARRAY_LENGTH_MASK)) - 1;
    public final SparseArray<long[]> stateStats = new SparseArray<>();
    public final SparseArray<long[]> uidStats = new SparseArray<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Descriptor {
        public static final String EXTRA_DEVICE_STATS_FORMAT = "format-device";
        public static final String EXTRA_STATE_STATS_FORMAT = "format-state";
        public static final String EXTRA_UID_STATS_FORMAT = "format-uid";
        private static final String XML_ATTR_ID = "id";
        private static final String XML_ATTR_NAME = "name";
        private static final String XML_ATTR_STATE_KEY = "key";
        private static final String XML_ATTR_STATE_LABEL = "label";
        private static final String XML_ATTR_STATE_STATS_ARRAY_LENGTH = "state-stats-array-length";
        private static final String XML_ATTR_STATS_ARRAY_LENGTH = "stats-array-length";
        private static final String XML_ATTR_UID_STATS_ARRAY_LENGTH = "uid-stats-array-length";
        public static final String XML_TAG_DESCRIPTOR = "descriptor";
        private static final String XML_TAG_EXTRAS = "extras";
        private static final String XML_TAG_STATE = "state";
        public final PersistableBundle extras;
        private PowerStatsFormatter mDeviceStatsFormatter;
        private PowerStatsFormatter mStateStatsFormatter;
        private PowerStatsFormatter mUidStatsFormatter;
        public final String name;
        public final int powerComponentId;
        public final SparseArray<String> stateLabels;
        public final int stateStatsArrayLength;
        public final int statsArrayLength;
        public final int uidStatsArrayLength;

        public Descriptor(int powerComponentId, int statsArrayLength, SparseArray<String> stateLabels, int stateStatsArrayLength, int uidStatsArrayLength, PersistableBundle extras) {
            this(powerComponentId, BatteryConsumer.powerComponentIdToString(powerComponentId), statsArrayLength, stateLabels, stateStatsArrayLength, uidStatsArrayLength, extras);
        }

        public Descriptor(int customPowerComponentId, String name, int statsArrayLength, SparseArray<String> stateLabels, int stateStatsArrayLength, int uidStatsArrayLength, PersistableBundle extras) {
            if (statsArrayLength > PowerStats.MAX_STATS_ARRAY_LENGTH) {
                throw new IllegalArgumentException("statsArrayLength is too high. Max = " + PowerStats.MAX_STATS_ARRAY_LENGTH);
            }
            if (stateStatsArrayLength > PowerStats.MAX_STATE_STATS_ARRAY_LENGTH) {
                throw new IllegalArgumentException("stateStatsArrayLength is too high. Max = " + PowerStats.MAX_STATE_STATS_ARRAY_LENGTH);
            }
            if (uidStatsArrayLength > PowerStats.MAX_UID_STATS_ARRAY_LENGTH) {
                throw new IllegalArgumentException("uidStatsArrayLength is too high. Max = " + PowerStats.MAX_UID_STATS_ARRAY_LENGTH);
            }
            this.powerComponentId = customPowerComponentId;
            this.name = name;
            this.statsArrayLength = statsArrayLength;
            this.stateLabels = stateLabels != null ? stateLabels : new SparseArray<>();
            this.stateStatsArrayLength = stateStatsArrayLength;
            this.uidStatsArrayLength = uidStatsArrayLength;
            this.extras = extras;
        }

        public PowerStatsFormatter getDeviceStatsFormatter() {
            if (this.mDeviceStatsFormatter == null) {
                this.mDeviceStatsFormatter = new PowerStatsFormatter(this.extras.getString(EXTRA_DEVICE_STATS_FORMAT));
            }
            return this.mDeviceStatsFormatter;
        }

        public PowerStatsFormatter getStateStatsFormatter() {
            if (this.mStateStatsFormatter == null) {
                this.mStateStatsFormatter = new PowerStatsFormatter(this.extras.getString(EXTRA_STATE_STATS_FORMAT));
            }
            return this.mStateStatsFormatter;
        }

        public PowerStatsFormatter getUidStatsFormatter() {
            if (this.mUidStatsFormatter == null) {
                this.mUidStatsFormatter = new PowerStatsFormatter(this.extras.getString(EXTRA_UID_STATS_FORMAT));
            }
            return this.mUidStatsFormatter;
        }

        public String getStateLabel(int key) {
            String label = this.stateLabels.get(key);
            if (label != null) {
                return label;
            }
            return this.name + "-" + Integer.toHexString(key);
        }

        public void writeSummaryToParcel(Parcel parcel) {
            int firstWord = ((2 << PowerStats.PARCEL_FORMAT_VERSION_SHIFT) & 255) | ((this.statsArrayLength << PowerStats.STATS_ARRAY_LENGTH_SHIFT) & PowerStats.STATS_ARRAY_LENGTH_MASK) | ((this.stateStatsArrayLength << PowerStats.STATE_STATS_ARRAY_LENGTH_SHIFT) & PowerStats.STATE_STATS_ARRAY_LENGTH_MASK) | ((this.uidStatsArrayLength << PowerStats.UID_STATS_ARRAY_LENGTH_SHIFT) & PowerStats.UID_STATS_ARRAY_LENGTH_MASK);
            parcel.writeInt(firstWord);
            parcel.writeInt(this.powerComponentId);
            parcel.writeString(this.name);
            parcel.writeInt(this.stateLabels.size());
            int size = this.stateLabels.size();
            for (int i = 0; i < size; i++) {
                parcel.writeInt(this.stateLabels.keyAt(i));
                parcel.writeString(this.stateLabels.valueAt(i));
            }
            this.extras.writeToParcel(parcel, 0);
        }

        public static Descriptor readSummaryFromParcel(Parcel parcel) {
            int firstWord = parcel.readInt();
            int version = (firstWord & 255) >>> PowerStats.PARCEL_FORMAT_VERSION_SHIFT;
            if (version != 2) {
                Slog.w(PowerStats.TAG, "Cannot read PowerStats from Parcel - the parcel format version has changed from " + version + " to 2");
                return null;
            }
            int statsArrayLength = (PowerStats.STATS_ARRAY_LENGTH_MASK & firstWord) >>> PowerStats.STATS_ARRAY_LENGTH_SHIFT;
            int stateStatsArrayLength = (PowerStats.STATE_STATS_ARRAY_LENGTH_MASK & firstWord) >>> PowerStats.STATE_STATS_ARRAY_LENGTH_SHIFT;
            int uidStatsArrayLength = (PowerStats.UID_STATS_ARRAY_LENGTH_MASK & firstWord) >>> PowerStats.UID_STATS_ARRAY_LENGTH_SHIFT;
            int powerComponentId = parcel.readInt();
            String name = parcel.readString();
            int stateLabelCount = parcel.readInt();
            SparseArray<String> stateLabels = new SparseArray<>(stateLabelCount);
            for (int i = stateLabelCount; i > 0; i--) {
                int key = parcel.readInt();
                String label = parcel.readString();
                stateLabels.put(key, label);
            }
            PersistableBundle extras = parcel.readPersistableBundle();
            return new Descriptor(powerComponentId, name, statsArrayLength, stateLabels, stateStatsArrayLength, uidStatsArrayLength, extras);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Descriptor)) {
                return false;
            }
            Descriptor that = (Descriptor) o;
            return this.powerComponentId == that.powerComponentId && this.statsArrayLength == that.statsArrayLength && this.stateLabels.contentEquals(that.stateLabels) && this.stateStatsArrayLength == that.stateStatsArrayLength && this.uidStatsArrayLength == that.uidStatsArrayLength && Objects.equals(this.name, that.name) && this.extras.size() == that.extras.size() && Bundle.kindofEquals(this.extras, that.extras);
        }

        public void writeXml(TypedXmlSerializer serializer) throws IOException {
            serializer.startTag(null, XML_TAG_DESCRIPTOR);
            serializer.attributeInt(null, XML_ATTR_ID, this.powerComponentId);
            serializer.attribute(null, "name", this.name);
            serializer.attributeInt(null, XML_ATTR_STATS_ARRAY_LENGTH, this.statsArrayLength);
            serializer.attributeInt(null, XML_ATTR_STATE_STATS_ARRAY_LENGTH, this.stateStatsArrayLength);
            serializer.attributeInt(null, XML_ATTR_UID_STATS_ARRAY_LENGTH, this.uidStatsArrayLength);
            for (int i = this.stateLabels.size() - 1; i >= 0; i--) {
                serializer.startTag(null, "state");
                serializer.attributeInt(null, XML_ATTR_STATE_KEY, this.stateLabels.keyAt(i));
                serializer.attribute(null, "label", this.stateLabels.valueAt(i));
                serializer.endTag(null, "state");
            }
            try {
                serializer.startTag(null, XML_TAG_EXTRAS);
                this.extras.saveToXml(serializer);
                serializer.endTag(null, XML_TAG_EXTRAS);
                serializer.endTag(null, XML_TAG_DESCRIPTOR);
            } catch (XmlPullParserException e) {
                throw new IOException(e);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0054, code lost:
        
            switch(r5) {
                case 0: goto L27;
                case 1: goto L26;
                case 2: goto L25;
                default: goto L47;
            };
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0058, code lost:
        
            r15 = android.os.PersistableBundle.restoreFromXml(r18);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x005e, code lost:
        
            r5 = r18.getAttributeInt(null, com.android.internal.os.PowerStats.Descriptor.XML_ATTR_STATE_KEY);
            r6 = r18.getAttributeValue(null, "label");
            r4.put(r5, r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
        
            r1 = r18.getAttributeInt(null, com.android.internal.os.PowerStats.Descriptor.XML_ATTR_ID);
            r2 = r18.getAttributeValue(null, "name");
            r3 = r18.getAttributeInt(null, com.android.internal.os.PowerStats.Descriptor.XML_ATTR_STATS_ARRAY_LENGTH);
            r5 = r18.getAttributeInt(null, com.android.internal.os.PowerStats.Descriptor.XML_ATTR_STATE_STATS_ARRAY_LENGTH);
            r6 = r18.getAttributeInt(null, com.android.internal.os.PowerStats.Descriptor.XML_ATTR_UID_STATS_ARRAY_LENGTH);
            r13 = r5;
            r14 = r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.android.internal.os.PowerStats.Descriptor createFromXml(com.android.modules.utils.TypedXmlPullParser r18) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            /*
                Method dump skipped, instructions count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.os.PowerStats.Descriptor.createFromXml(com.android.modules.utils.TypedXmlPullParser):com.android.internal.os.PowerStats$Descriptor");
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.powerComponentId));
        }

        public String toString() {
            if (this.extras != null) {
                this.extras.size();
            }
            return "PowerStats.Descriptor{powerComponentId=" + this.powerComponentId + ", name='" + this.name + "', statsArrayLength=" + this.statsArrayLength + ", stateStatsArrayLength=" + this.stateStatsArrayLength + ", stateLabels=" + this.stateLabels + ", uidStatsArrayLength=" + this.uidStatsArrayLength + ", extras=" + this.extras + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class DescriptorRegistry {
        private final SparseArray<Descriptor> mDescriptors = new SparseArray<>();

        public void register(Descriptor descriptor) {
            this.mDescriptors.put(descriptor.powerComponentId, descriptor);
        }

        public Descriptor get(int powerComponentId) {
            return this.mDescriptors.get(powerComponentId);
        }
    }

    public PowerStats(Descriptor descriptor) {
        this.descriptor = descriptor;
        this.stats = new long[descriptor.statsArrayLength];
    }

    public void writeToParcel(Parcel parcel) {
        int lengthPos = parcel.dataPosition();
        parcel.writeInt(0);
        int startPos = parcel.dataPosition();
        parcel.writeInt(this.descriptor.powerComponentId);
        parcel.writeLong(this.durationMs);
        VARINT_PARCELER.writeLongArray(parcel, this.stats);
        if (this.descriptor.stateStatsArrayLength != 0) {
            parcel.writeInt(this.stateStats.size());
            for (int i = 0; i < this.stateStats.size(); i++) {
                parcel.writeInt(this.stateStats.keyAt(i));
                VARINT_PARCELER.writeLongArray(parcel, this.stateStats.valueAt(i));
            }
        }
        parcel.writeInt(this.uidStats.size());
        for (int i2 = 0; i2 < this.uidStats.size(); i2++) {
            parcel.writeInt(this.uidStats.keyAt(i2));
            VARINT_PARCELER.writeLongArray(parcel, this.uidStats.valueAt(i2));
        }
        int endPos = parcel.dataPosition();
        parcel.setDataPosition(lengthPos);
        parcel.writeInt(endPos - startPos);
        parcel.setDataPosition(endPos);
    }

    public static PowerStats readFromParcel(Parcel parcel, DescriptorRegistry registry) {
        int length = parcel.readInt();
        int startPos = parcel.dataPosition();
        int endPos = startPos + length;
        try {
            int powerComponentId = parcel.readInt();
            try {
                Descriptor descriptor = registry.get(powerComponentId);
                if (descriptor == null) {
                    Slog.e(TAG, "Unsupported PowerStats for power component ID: " + powerComponentId);
                    if (endPos > parcel.dataPosition()) {
                        if (endPos >= parcel.dataSize()) {
                            throw new IndexOutOfBoundsException("PowerStats end position: " + endPos + " is outside the parcel bounds: " + parcel.dataSize());
                        }
                        parcel.setDataPosition(endPos);
                    }
                    return null;
                }
                PowerStats stats = new PowerStats(descriptor);
                stats.durationMs = parcel.readLong();
                stats.stats = new long[descriptor.statsArrayLength];
                VARINT_PARCELER.readLongArray(parcel, stats.stats);
                if (descriptor.stateStatsArrayLength != 0) {
                    int count = parcel.readInt();
                    for (int i = 0; i < count; i++) {
                        int state = parcel.readInt();
                        long[] stateStats = new long[descriptor.stateStatsArrayLength];
                        VARINT_PARCELER.readLongArray(parcel, stateStats);
                        stats.stateStats.put(state, stateStats);
                    }
                }
                int uidCount = parcel.readInt();
                for (int i2 = 0; i2 < uidCount; i2++) {
                    int uid = parcel.readInt();
                    long[] uidStats = new long[descriptor.uidStatsArrayLength];
                    VARINT_PARCELER.readLongArray(parcel, uidStats);
                    stats.uidStats.put(uid, uidStats);
                }
                int i3 = parcel.dataPosition();
                if (i3 == endPos) {
                    if (endPos > parcel.dataPosition()) {
                        if (endPos >= parcel.dataSize()) {
                            throw new IndexOutOfBoundsException("PowerStats end position: " + endPos + " is outside the parcel bounds: " + parcel.dataSize());
                        }
                        parcel.setDataPosition(endPos);
                    }
                    return stats;
                }
                Slog.e(TAG, "Corrupted PowerStats parcel. Expected length: " + length + ", actual length: " + (parcel.dataPosition() - startPos));
                if (endPos <= parcel.dataPosition()) {
                    return null;
                }
                if (endPos >= parcel.dataSize()) {
                    throw new IndexOutOfBoundsException("PowerStats end position: " + endPos + " is outside the parcel bounds: " + parcel.dataSize());
                }
                parcel.setDataPosition(endPos);
                return null;
            } catch (Throwable th) {
                th = th;
                if (endPos > parcel.dataPosition()) {
                    if (endPos >= parcel.dataSize()) {
                        throw new IndexOutOfBoundsException("PowerStats end position: " + endPos + " is outside the parcel bounds: " + parcel.dataSize());
                    }
                    parcel.setDataPosition(endPos);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String formatForBatteryHistory(String uidPrefix) {
        StringBuilder sb = new StringBuilder();
        sb.append("duration=").append(this.durationMs).append(" ").append(this.descriptor.name);
        if (this.stats.length > 0) {
            sb.append("=").append(this.descriptor.getDeviceStatsFormatter().format(this.stats));
        }
        if (this.descriptor.stateStatsArrayLength != 0) {
            PowerStatsFormatter formatter = this.descriptor.getStateStatsFormatter();
            for (int i = 0; i < this.stateStats.size(); i++) {
                sb.append(" (");
                sb.append(this.descriptor.getStateLabel(this.stateStats.keyAt(i)));
                sb.append(") ");
                sb.append(formatter.format(this.stateStats.valueAt(i)));
            }
        }
        PowerStatsFormatter uidStatsFormatter = this.descriptor.getUidStatsFormatter();
        for (int i2 = 0; i2 < this.uidStats.size(); i2++) {
            sb.append(uidPrefix).append(UserHandle.formatUid(this.uidStats.keyAt(i2))).append(": ").append(uidStatsFormatter.format(this.uidStats.valueAt(i2)));
        }
        return sb.toString();
    }

    public void dump(IndentingPrintWriter pw) {
        pw.println(this.descriptor.name + " (" + this.descriptor.powerComponentId + ')');
        pw.increaseIndent();
        pw.print("duration", Long.valueOf(this.durationMs)).println();
        if (this.descriptor.statsArrayLength != 0) {
            pw.println(this.descriptor.getDeviceStatsFormatter().format(this.stats));
        }
        if (this.descriptor.stateStatsArrayLength != 0) {
            PowerStatsFormatter formatter = this.descriptor.getStateStatsFormatter();
            for (int i = 0; i < this.stateStats.size(); i++) {
                pw.print(" (");
                pw.print(this.descriptor.getStateLabel(this.stateStats.keyAt(i)));
                pw.print(") ");
                pw.print(formatter.format(this.stateStats.valueAt(i)));
                pw.println();
            }
        }
        PowerStatsFormatter uidStatsFormatter = this.descriptor.getUidStatsFormatter();
        for (int i2 = 0; i2 < this.uidStats.size(); i2++) {
            pw.print("UID ");
            pw.print(UserHandle.formatUid(this.uidStats.keyAt(i2)));
            pw.print(": ");
            pw.print(uidStatsFormatter.format(this.uidStats.valueAt(i2)));
            pw.println();
        }
        pw.decreaseIndent();
    }

    public String toString() {
        return "PowerStats: " + formatForBatteryHistory(" UID ");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class PowerStatsFormatter {
        private static final double NANO_TO_MILLI_MULTIPLIER = 1.0E-6d;
        private static final Pattern SECTION_PATTERN = Pattern.compile("([^:]+):(\\d+)(\\[(?<L>\\d+)])?(?<F>\\S*)\\s*");
        private final List<Section> mSections;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        public static class Section {
            public String label;
            public int length;
            public boolean optional;
            public int position;
            public boolean typePower;

            private Section() {
            }
        }

        public PowerStatsFormatter(String format) {
            this.mSections = parseFormat(format);
        }

        public String format(long[] stats) {
            return format(this.mSections, stats);
        }

        private List<Section> parseFormat(String format) {
            if (format == null || format.isBlank()) {
                return null;
            }
            ArrayList<Section> sections = new ArrayList<>();
            Matcher matcher = SECTION_PATTERN.matcher(format);
            for (int position = 0; position < format.length(); position = matcher.end()) {
                if (!matcher.find() || matcher.start() != position) {
                    Slog.wtf(PowerStats.TAG, "Bad power stats format '" + format + "'");
                    return null;
                }
                Section section = new Section();
                section.label = matcher.group(1);
                section.position = Integer.parseUnsignedInt(matcher.group(2));
                String length = matcher.group("L");
                if (length != null) {
                    section.length = Integer.parseUnsignedInt(length);
                } else {
                    section.length = 1;
                }
                String flags = matcher.group("F");
                if (flags != null) {
                    for (int i = 0; i < flags.length(); i++) {
                        char flag = flags.charAt(i);
                        switch (flag) {
                            case '?':
                                section.optional = true;
                                break;
                            case 'p':
                                section.typePower = true;
                                break;
                            default:
                                Slog.e(PowerStats.TAG, "Unsupported format option '" + flag + "' in " + format);
                                break;
                        }
                    }
                }
                sections.add(section);
            }
            return sections;
        }

        private String format(List<Section> sections, long[] stats) {
            if (sections == null) {
                return Arrays.toString(stats);
            }
            StringBuilder sb = new StringBuilder();
            int count = sections.size();
            for (int i = 0; i < count; i++) {
                Section section = sections.get(i);
                if (section.length != 0) {
                    if (section.optional) {
                        boolean nonZero = false;
                        int offset = 0;
                        while (true) {
                            if (offset >= section.length) {
                                break;
                            }
                            if (stats[section.position + offset] == 0) {
                                offset++;
                            } else {
                                nonZero = true;
                                break;
                            }
                        }
                        if (!nonZero) {
                        }
                    }
                    boolean nonZero2 = sb.isEmpty();
                    if (!nonZero2) {
                        sb.append(' ');
                    }
                    sb.append(section.label).append(": ");
                    if (section.length != 1) {
                        sb.append('[');
                    }
                    for (int offset2 = 0; offset2 < section.length; offset2++) {
                        if (offset2 != 0) {
                            sb.append(", ");
                        }
                        if (section.typePower) {
                            sb.append(BatteryStats.formatCharge(stats[section.position + offset2] * NANO_TO_MILLI_MULTIPLIER));
                        } else {
                            sb.append(stats[section.position + offset2]);
                        }
                    }
                    int offset3 = section.length;
                    if (offset3 != 1) {
                        sb.append(']');
                    }
                }
            }
            return sb.toString();
        }
    }
}
