package android.adservices.adselection;

import android.view.InputEvent;
import com.android.internal.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class ReportEventRequest {
    private static final String EVENT_DATA_SIZE_MAX_EXCEEDED = "Event data should not exceed 65536 bytes";
    public static final int FLAG_REPORTING_DESTINATION_BUYER = 2;
    public static final int FLAG_REPORTING_DESTINATION_SELLER = 1;
    private static final String INVALID_REPORTING_DESTINATIONS_MESSAGE = "Invalid reporting destinations bitfield!";
    public static final long REPORT_EVENT_MAX_INTERACTION_DATA_SIZE_B = 65536;
    private static final int UNSET_REPORTING_DESTINATIONS = 0;
    private static final String UNSET_REPORTING_DESTINATIONS_MESSAGE = "Reporting destinations bitfield not set.";
    private final long mAdSelectionId;
    private final String mEventData;
    private final String mEventKey;
    private final InputEvent mInputEvent;
    private final int mReportingDestinations;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface ReportingDestination {
    }

    private ReportEventRequest(Builder builder) {
        Objects.requireNonNull(builder);
        Preconditions.checkArgument(builder.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
        Preconditions.checkArgument(builder.mReportingDestinations != 0, UNSET_REPORTING_DESTINATIONS_MESSAGE);
        Preconditions.checkArgument(isValidDestination(builder.mReportingDestinations), INVALID_REPORTING_DESTINATIONS_MESSAGE);
        Preconditions.checkArgument(((long) builder.mEventData.getBytes(StandardCharsets.UTF_8).length) <= REPORT_EVENT_MAX_INTERACTION_DATA_SIZE_B, EVENT_DATA_SIZE_MAX_EXCEEDED);
        this.mAdSelectionId = builder.mAdSelectionId;
        this.mEventKey = builder.mEventKey;
        this.mInputEvent = builder.mInputEvent;
        this.mEventData = builder.mEventData;
        this.mReportingDestinations = builder.mReportingDestinations;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public String getKey() {
        return this.mEventKey;
    }

    public InputEvent getInputEvent() {
        return this.mInputEvent;
    }

    public String getData() {
        return this.mEventData;
    }

    public int getReportingDestinations() {
        return this.mReportingDestinations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidDestination(int reportingDestinations) {
        return reportingDestinations > 0 && reportingDestinations <= 3;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mAdSelectionId;
        private String mEventData;
        private String mEventKey;
        private InputEvent mInputEvent;
        private int mReportingDestinations;

        public Builder(long adSelectionId, String eventKey, String eventData, int reportingDestinations) {
            Objects.requireNonNull(eventKey);
            Objects.requireNonNull(eventData);
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            Preconditions.checkArgument(reportingDestinations != 0, ReportEventRequest.UNSET_REPORTING_DESTINATIONS_MESSAGE);
            Preconditions.checkArgument(ReportEventRequest.isValidDestination(reportingDestinations), ReportEventRequest.INVALID_REPORTING_DESTINATIONS_MESSAGE);
            Preconditions.checkArgument(((long) eventData.getBytes(StandardCharsets.UTF_8).length) <= ReportEventRequest.REPORT_EVENT_MAX_INTERACTION_DATA_SIZE_B, ReportEventRequest.EVENT_DATA_SIZE_MAX_EXCEEDED);
            this.mAdSelectionId = adSelectionId;
            this.mEventKey = eventKey;
            this.mEventData = eventData;
            this.mReportingDestinations = reportingDestinations;
        }

        public Builder setAdSelectionId(long adSelectionId) {
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setKey(String eventKey) {
            Objects.requireNonNull(eventKey);
            this.mEventKey = eventKey;
            return this;
        }

        public Builder setInputEvent(InputEvent inputEvent) {
            this.mInputEvent = inputEvent;
            return this;
        }

        public Builder setData(String eventData) {
            Objects.requireNonNull(eventData);
            this.mEventData = eventData;
            return this;
        }

        public Builder setReportingDestinations(int reportingDestinations) {
            Preconditions.checkArgument(ReportEventRequest.isValidDestination(reportingDestinations), ReportEventRequest.INVALID_REPORTING_DESTINATIONS_MESSAGE);
            this.mReportingDestinations = reportingDestinations;
            return this;
        }

        public ReportEventRequest build() {
            return new ReportEventRequest(this);
        }
    }
}
