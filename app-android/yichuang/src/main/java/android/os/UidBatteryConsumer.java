package android.os;

import android.net.netstats.NetworkStatsDataMigrationUtils;
import android.os.BatteryConsumer;
import android.os.BatteryStats;
import android.os.BatteryUsageStats;
import android.text.TextUtils;
import com.android.modules.utils.TypedXmlPullParser;
import com.android.modules.utils.TypedXmlSerializer;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class UidBatteryConsumer extends BatteryConsumer {
    static final int COLUMN_COUNT = 6;
    static final int COLUMN_INDEX_PACKAGE_WITH_HIGHEST_DRAIN = 2;
    static final int COLUMN_INDEX_TIME_IN_BACKGROUND = 4;
    static final int COLUMN_INDEX_TIME_IN_FOREGROUND = 3;
    static final int COLUMN_INDEX_TIME_IN_FOREGROUND_SERVICE = 5;
    static final int COLUMN_INDEX_UID = 1;
    static final int CONSUMER_TYPE_UID = 1;
    public static final int STATE_BACKGROUND = 1;
    public static final int STATE_FOREGROUND = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public @interface State {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UidBatteryConsumer(BatteryConsumer.BatteryConsumerData data) {
        super(data);
    }

    private UidBatteryConsumer(Builder builder) {
        super(builder.mData, builder.mPowerComponentsBuilder.build());
    }

    public int getUid() {
        return this.mData.getInt(1);
    }

    public String getPackageWithHighestDrain() {
        return this.mData.getString(2);
    }

    @Deprecated
    public long getTimeInStateMs(int state) {
        switch (state) {
            case 0:
                return this.mData.getInt(3);
            case 1:
                return this.mData.getInt(4) + this.mData.getInt(5);
            default:
                return 0L;
        }
    }

    public long getTimeInProcessStateMs(int state) {
        switch (state) {
            case 1:
                return this.mData.getInt(3);
            case 2:
                return this.mData.getInt(4);
            case 3:
                return this.mData.getInt(5);
            default:
                return 0L;
        }
    }

    @Override // android.os.BatteryConsumer
    public void dump(PrintWriter pw, boolean skipEmptyComponents) {
        pw.print("UID ");
        UserHandle.formatUid(pw, getUid());
        pw.print(": ");
        pw.print(BatteryStats.formatCharge(getConsumedPower()));
        if (this.mData.layout.processStateDataIncluded) {
            StringBuilder sb = new StringBuilder();
            appendProcessStateData(sb, 1, skipEmptyComponents);
            appendProcessStateData(sb, 2, skipEmptyComponents);
            appendProcessStateData(sb, 3, skipEmptyComponents);
            appendProcessStateData(sb, 4, skipEmptyComponents);
            pw.print(sb);
        }
        pw.print(" ( ");
        this.mPowerComponents.dump(pw, skipEmptyComponents);
        pw.print(" ) ");
    }

    private void appendProcessStateData(StringBuilder sb, int processState, boolean skipEmptyComponents) {
        BatteryConsumer.Dimensions dimensions = new BatteryConsumer.Dimensions(-1, processState);
        double power = this.mPowerComponents.getConsumedPower(dimensions);
        if (power == 0.0d && skipEmptyComponents) {
            return;
        }
        sb.append(" ").append(processStateToString(processState)).append(": ").append(BatteryStats.formatCharge(power));
    }

    static UidBatteryConsumer create(BatteryConsumer.BatteryConsumerData data) {
        return new UidBatteryConsumer(data);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeToXml(TypedXmlSerializer serializer) throws IOException {
        if (getConsumedPower() == 0.0d) {
            return;
        }
        serializer.startTag((String) null, NetworkStatsDataMigrationUtils.PREFIX_UID);
        serializer.attributeInt((String) null, NetworkStatsDataMigrationUtils.PREFIX_UID, getUid());
        String packageWithHighestDrain = getPackageWithHighestDrain();
        if (!TextUtils.isEmpty(packageWithHighestDrain)) {
            serializer.attribute((String) null, "highest_drain_package", packageWithHighestDrain);
        }
        serializer.attributeLong((String) null, "time_in_foreground", getTimeInProcessStateMs(1));
        serializer.attributeLong((String) null, "time_in_background", getTimeInProcessStateMs(2));
        serializer.attributeLong((String) null, "time_in_foreground_service", getTimeInProcessStateMs(3));
        this.mPowerComponents.writeToXml(serializer);
        serializer.endTag((String) null, NetworkStatsDataMigrationUtils.PREFIX_UID);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void createFromXml(TypedXmlPullParser parser, BatteryUsageStats.Builder builder) throws XmlPullParserException, IOException {
        int uid = parser.getAttributeInt((String) null, NetworkStatsDataMigrationUtils.PREFIX_UID);
        Builder consumerBuilder = builder.getOrCreateUidBatteryConsumerBuilder(uid);
        int eventType = parser.getEventType();
        if (eventType != 2 || !parser.getName().equals(NetworkStatsDataMigrationUtils.PREFIX_UID)) {
            throw new XmlPullParserException("Invalid XML parser state");
        }
        consumerBuilder.setPackageWithHighestDrain(parser.getAttributeValue((String) null, "highest_drain_package"));
        consumerBuilder.setTimeInProcessStateMs(1, parser.getAttributeLong((String) null, "time_in_foreground"));
        consumerBuilder.setTimeInProcessStateMs(2, parser.getAttributeLong((String) null, "time_in_background"));
        consumerBuilder.setTimeInProcessStateMs(3, parser.getAttributeLong((String) null, "time_in_foreground_service"));
        while (true) {
            if ((eventType != 3 || !parser.getName().equals(NetworkStatsDataMigrationUtils.PREFIX_UID)) && eventType != 1) {
                if (eventType == 2 && parser.getName().equals("power_components")) {
                    PowerComponents.parseXml(parser, consumerBuilder.mPowerComponentsBuilder);
                }
                eventType = parser.next();
            } else {
                return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static final class Builder extends BatteryConsumer.BaseBuilder<Builder> {
        private static final String PACKAGE_NAME_UNINITIALIZED = "";
        private final BatteryStats.Uid mBatteryStatsUid;
        private boolean mExcludeFromBatteryUsageStats;
        private final boolean mIsVirtualUid;
        private String mPackageWithHighestDrain;
        private final int mUid;

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder addConsumedPower(int i, double d, int i2) {
            return super.addConsumedPower(i, d, i2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder addConsumedPower(BatteryConsumer.Key key, double d, int i) {
            return super.addConsumedPower(key, d, i);
        }

        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ BatteryConsumer.Key getKey(int i, int i2) {
            return super.getKey(i, i2);
        }

        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ BatteryConsumer.Key[] getKeys(int i) {
            return super.getKeys(i);
        }

        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ double getTotalPower() {
            return super.getTotalPower();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setConsumedPower(int i, double d) {
            return super.setConsumedPower(i, d);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setConsumedPower(int i, double d, int i2) {
            return super.setConsumedPower(i, d, i2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setConsumedPower(BatteryConsumer.Key key, double d, int i) {
            return super.setConsumedPower(key, d, i);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setConsumedPowerForCustomComponent(int i, double d) {
            return super.setConsumedPowerForCustomComponent(i, d);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setUsageDurationForCustomComponentMillis(int i, long j) {
            return super.setUsageDurationForCustomComponentMillis(i, j);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setUsageDurationMillis(int i, long j) {
            return super.setUsageDurationMillis(i, j);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.os.UidBatteryConsumer$Builder, android.os.BatteryConsumer$BaseBuilder] */
        @Override // android.os.BatteryConsumer.BaseBuilder
        public /* bridge */ /* synthetic */ Builder setUsageDurationMillis(BatteryConsumer.Key key, long j) {
            return super.setUsageDurationMillis(key, j);
        }

        public Builder(BatteryConsumer.BatteryConsumerData data, BatteryStats.Uid batteryStatsUid, double minConsumedPowerThreshold) {
            this(data, batteryStatsUid, batteryStatsUid.getUid(), minConsumedPowerThreshold);
        }

        public Builder(BatteryConsumer.BatteryConsumerData data, int uid, double minConsumedPowerThreshold) {
            this(data, null, uid, minConsumedPowerThreshold);
        }

        private Builder(BatteryConsumer.BatteryConsumerData data, BatteryStats.Uid batteryStatsUid, int uid, double minConsumedPowerThreshold) {
            super(data, 1, minConsumedPowerThreshold);
            this.mPackageWithHighestDrain = PACKAGE_NAME_UNINITIALIZED;
            this.mBatteryStatsUid = batteryStatsUid;
            this.mUid = uid;
            this.mIsVirtualUid = this.mUid == 1090;
            data.putLong(1, this.mUid);
        }

        public BatteryStats.Uid getBatteryStatsUid() {
            if (this.mBatteryStatsUid == null) {
                throw new IllegalStateException("UidBatteryConsumer.Builder was initialized without a BatteryStats.Uid");
            }
            return this.mBatteryStatsUid;
        }

        public int getUid() {
            return this.mUid;
        }

        public boolean isVirtualUid() {
            return this.mIsVirtualUid;
        }

        public Builder setPackageWithHighestDrain(String packageName) {
            this.mPackageWithHighestDrain = TextUtils.nullIfEmpty(packageName);
            return this;
        }

        @Deprecated
        public Builder setTimeInStateMs(int state, long timeInStateMs) {
            switch (state) {
                case 0:
                    this.mData.putLong(3, timeInStateMs);
                    return this;
                case 1:
                    this.mData.putLong(4, timeInStateMs);
                    return this;
                default:
                    throw new IllegalArgumentException("Unsupported state: " + state);
            }
        }

        public Builder setTimeInProcessStateMs(int state, long timeInProcessStateMs) {
            switch (state) {
                case 1:
                    this.mData.putLong(3, timeInProcessStateMs);
                    return this;
                case 2:
                    this.mData.putLong(4, timeInProcessStateMs);
                    return this;
                case 3:
                    this.mData.putLong(5, timeInProcessStateMs);
                    return this;
                default:
                    throw new IllegalArgumentException("Unsupported process state: " + state);
            }
        }

        public Builder excludeFromBatteryUsageStats() {
            this.mExcludeFromBatteryUsageStats = true;
            return this;
        }

        public Builder add(UidBatteryConsumer consumer) {
            this.mPowerComponentsBuilder.addPowerAndDuration(consumer.mPowerComponents);
            setTimeInProcessStateMs(1, this.mData.getLong(3) + consumer.getTimeInProcessStateMs(1));
            setTimeInProcessStateMs(2, this.mData.getLong(4) + consumer.getTimeInProcessStateMs(2));
            setTimeInProcessStateMs(3, this.mData.getLong(5) + consumer.getTimeInProcessStateMs(3));
            if (this.mPackageWithHighestDrain == PACKAGE_NAME_UNINITIALIZED) {
                this.mPackageWithHighestDrain = consumer.getPackageWithHighestDrain();
            } else if (!TextUtils.equals(this.mPackageWithHighestDrain, consumer.getPackageWithHighestDrain())) {
                this.mPackageWithHighestDrain = null;
            }
            return this;
        }

        public boolean isExcludedFromBatteryUsageStats() {
            return this.mExcludeFromBatteryUsageStats;
        }

        public UidBatteryConsumer build() {
            if (this.mPackageWithHighestDrain == PACKAGE_NAME_UNINITIALIZED) {
                this.mPackageWithHighestDrain = null;
            }
            if (this.mPackageWithHighestDrain != null) {
                this.mData.putString(2, this.mPackageWithHighestDrain);
            }
            return new UidBatteryConsumer(this);
        }
    }
}
