package android.net.http;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ConnectionMigrationOptions {
    public static final int MIGRATION_OPTION_DISABLED = 2;
    public static final int MIGRATION_OPTION_ENABLED = 1;
    public static final int MIGRATION_OPTION_UNSPECIFIED = 0;
    private final int mAllowNonDefaultNetworkUsage;
    private final Boolean mAllowServerMigration;
    private final int mEnableDefaultNetworkMigration;
    private final int mEnablePathDegradationMigration;
    private final Duration mIdleMigrationPeriod;
    private final Integer mMaxPathDegradingNonDefaultMigrationsCount;
    private final Duration mMaxTimeOnNonDefaultNetwork;
    private final Integer mMaxWriteErrorNonDefaultNetworkMigrationsCount;
    private final Boolean mMigrateIdleConnections;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface Experimental {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface MigrationOptionState {
    }

    public int getDefaultNetworkMigration() {
        return this.mEnableDefaultNetworkMigration;
    }

    public int getPathDegradationMigration() {
        return this.mEnablePathDegradationMigration;
    }

    public int getAllowNonDefaultNetworkUsage() {
        return this.mAllowNonDefaultNetworkUsage;
    }

    ConnectionMigrationOptions(Builder builder) {
        this.mEnableDefaultNetworkMigration = builder.mEnableDefaultNetworkMigration;
        this.mEnablePathDegradationMigration = builder.mEnablePathDegradationMigration;
        this.mAllowServerMigration = builder.mAllowServerMigration;
        this.mMigrateIdleConnections = builder.mMigrateIdleConnections;
        this.mIdleMigrationPeriod = builder.mIdleConnectionMigrationPeriod;
        this.mAllowNonDefaultNetworkUsage = builder.mAllowNonDefaultNetworkUsage;
        this.mMaxTimeOnNonDefaultNetwork = builder.mMaxTimeOnNonDefaultNetwork;
        this.mMaxWriteErrorNonDefaultNetworkMigrationsCount = builder.mMaxWriteErrorNonDefaultNetworkMigrationsCount;
        this.mMaxPathDegradingNonDefaultMigrationsCount = builder.mMaxPathDegradingNonDefaultMigrationsCount;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private int mAllowNonDefaultNetworkUsage;
        private Boolean mAllowServerMigration;
        private int mEnableDefaultNetworkMigration;
        private int mEnablePathDegradationMigration;
        private Duration mIdleConnectionMigrationPeriod;
        private Integer mMaxPathDegradingNonDefaultMigrationsCount;
        private Duration mMaxTimeOnNonDefaultNetwork;
        private Integer mMaxWriteErrorNonDefaultNetworkMigrationsCount;
        private Boolean mMigrateIdleConnections;

        public Builder setDefaultNetworkMigration(int state) {
            this.mEnableDefaultNetworkMigration = state;
            return this;
        }

        public Builder setPathDegradationMigration(int state) {
            this.mEnablePathDegradationMigration = state;
            return this;
        }

        public Builder setAllowNonDefaultNetworkUsage(int state) {
            this.mAllowNonDefaultNetworkUsage = state;
            return this;
        }

        public ConnectionMigrationOptions build() {
            return new ConnectionMigrationOptions(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
