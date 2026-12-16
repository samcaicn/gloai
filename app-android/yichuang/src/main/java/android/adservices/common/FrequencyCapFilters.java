package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class FrequencyCapFilters implements Parcelable {
    public static final int AD_EVENT_TYPE_CLICK = 3;
    public static final int AD_EVENT_TYPE_IMPRESSION = 1;
    public static final int AD_EVENT_TYPE_INVALID = -1;
    public static final int AD_EVENT_TYPE_MAX = 3;
    public static final int AD_EVENT_TYPE_MIN = 0;
    public static final int AD_EVENT_TYPE_VIEW = 2;
    public static final int AD_EVENT_TYPE_WIN = 0;
    public static final String CLICK_EVENTS_FIELD_NAME = "click";
    public static final Parcelable.Creator<FrequencyCapFilters> CREATOR = new Parcelable.Creator<FrequencyCapFilters>() { // from class: android.adservices.common.FrequencyCapFilters.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FrequencyCapFilters createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new FrequencyCapFilters(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FrequencyCapFilters[] newArray(int size) {
            return new FrequencyCapFilters[size];
        }
    };
    public static final String FREQUENCY_CAP_FILTERS_NULL_ELEMENT_ERROR_MESSAGE = "FrequencyCapFilters should not contain null KeyedFrequencyCaps";
    public static final String FREQUENCY_CAP_FILTERS_NULL_LIST_ERROR_MESSAGE = "FrequencyCapFilters should not set null list of KeyedFrequencyCaps";
    public static final String IMPRESSION_EVENTS_FIELD_NAME = "impression";
    public static final int MAX_NUM_FREQUENCY_CAP_FILTERS = 20;
    public static final String NUM_FREQUENCY_CAP_FILTERS_EXCEEDED_FORMAT = "FrequencyCapFilters should have no more than %d filters";
    public static final String VIEW_EVENTS_FIELD_NAME = "view";
    public static final String WIN_EVENTS_FIELD_NAME = "win";
    private final List<KeyedFrequencyCap> mKeyedFrequencyCapsForClickEvents;
    private final List<KeyedFrequencyCap> mKeyedFrequencyCapsForImpressionEvents;
    private final List<KeyedFrequencyCap> mKeyedFrequencyCapsForViewEvents;
    private final List<KeyedFrequencyCap> mKeyedFrequencyCapsForWinEvents;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface AdEventType {
    }

    private FrequencyCapFilters(Builder builder) {
        Objects.requireNonNull(builder);
        this.mKeyedFrequencyCapsForWinEvents = builder.mKeyedFrequencyCapsForWinEvents;
        this.mKeyedFrequencyCapsForImpressionEvents = builder.mKeyedFrequencyCapsForImpressionEvents;
        this.mKeyedFrequencyCapsForViewEvents = builder.mKeyedFrequencyCapsForViewEvents;
        this.mKeyedFrequencyCapsForClickEvents = builder.mKeyedFrequencyCapsForClickEvents;
    }

    private FrequencyCapFilters(Parcel in) {
        Objects.requireNonNull(in);
        this.mKeyedFrequencyCapsForWinEvents = new ArrayList();
        this.mKeyedFrequencyCapsForImpressionEvents = new ArrayList();
        this.mKeyedFrequencyCapsForViewEvents = new ArrayList();
        this.mKeyedFrequencyCapsForClickEvents = new ArrayList();
        in.readTypedList(this.mKeyedFrequencyCapsForWinEvents, KeyedFrequencyCap.CREATOR);
        in.readTypedList(this.mKeyedFrequencyCapsForImpressionEvents, KeyedFrequencyCap.CREATOR);
        in.readTypedList(this.mKeyedFrequencyCapsForViewEvents, KeyedFrequencyCap.CREATOR);
        in.readTypedList(this.mKeyedFrequencyCapsForClickEvents, KeyedFrequencyCap.CREATOR);
    }

    public List<KeyedFrequencyCap> getKeyedFrequencyCapsForWinEvents() {
        return this.mKeyedFrequencyCapsForWinEvents;
    }

    public List<KeyedFrequencyCap> getKeyedFrequencyCapsForImpressionEvents() {
        return this.mKeyedFrequencyCapsForImpressionEvents;
    }

    public List<KeyedFrequencyCap> getKeyedFrequencyCapsForViewEvents() {
        return this.mKeyedFrequencyCapsForViewEvents;
    }

    public List<KeyedFrequencyCap> getKeyedFrequencyCapsForClickEvents() {
        return this.mKeyedFrequencyCapsForClickEvents;
    }

    public int getSizeInBytes() {
        return getSizeInBytesOfFcapList(this.mKeyedFrequencyCapsForWinEvents) + getSizeInBytesOfFcapList(this.mKeyedFrequencyCapsForImpressionEvents) + getSizeInBytesOfFcapList(this.mKeyedFrequencyCapsForViewEvents) + getSizeInBytesOfFcapList(this.mKeyedFrequencyCapsForClickEvents);
    }

    private int getSizeInBytesOfFcapList(List<KeyedFrequencyCap> fcaps) {
        int toReturn = 0;
        for (KeyedFrequencyCap fcap : fcaps) {
            toReturn += fcap.getSizeInBytes();
        }
        return toReturn;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject toReturn = new JSONObject();
        toReturn.put(WIN_EVENTS_FIELD_NAME, fcapSetToJsonArray(this.mKeyedFrequencyCapsForWinEvents));
        toReturn.put(IMPRESSION_EVENTS_FIELD_NAME, fcapSetToJsonArray(this.mKeyedFrequencyCapsForImpressionEvents));
        toReturn.put(VIEW_EVENTS_FIELD_NAME, fcapSetToJsonArray(this.mKeyedFrequencyCapsForViewEvents));
        toReturn.put(CLICK_EVENTS_FIELD_NAME, fcapSetToJsonArray(this.mKeyedFrequencyCapsForClickEvents));
        return toReturn;
    }

    private static JSONArray fcapSetToJsonArray(List<KeyedFrequencyCap> fcapSet) throws JSONException {
        JSONArray toReturn = new JSONArray();
        for (KeyedFrequencyCap fcap : fcapSet) {
            toReturn.put(fcap.toJson());
        }
        return toReturn;
    }

    public static FrequencyCapFilters fromJson(JSONObject json) throws JSONException {
        Builder builder = new Builder();
        if (json.has(WIN_EVENTS_FIELD_NAME)) {
            builder.setKeyedFrequencyCapsForWinEvents(jsonArrayToFcapList(json.getJSONArray(WIN_EVENTS_FIELD_NAME)));
        }
        if (json.has(IMPRESSION_EVENTS_FIELD_NAME)) {
            builder.setKeyedFrequencyCapsForImpressionEvents(jsonArrayToFcapList(json.getJSONArray(IMPRESSION_EVENTS_FIELD_NAME)));
        }
        if (json.has(VIEW_EVENTS_FIELD_NAME)) {
            builder.setKeyedFrequencyCapsForViewEvents(jsonArrayToFcapList(json.getJSONArray(VIEW_EVENTS_FIELD_NAME)));
        }
        if (json.has(CLICK_EVENTS_FIELD_NAME)) {
            builder.setKeyedFrequencyCapsForClickEvents(jsonArrayToFcapList(json.getJSONArray(CLICK_EVENTS_FIELD_NAME)));
        }
        return builder.build();
    }

    private static List<KeyedFrequencyCap> jsonArrayToFcapList(JSONArray json) throws JSONException {
        List<KeyedFrequencyCap> toReturn = new ArrayList<>();
        for (int i = 0; i < json.length(); i++) {
            toReturn.add(KeyedFrequencyCap.fromJson(json.getJSONObject(i)));
        }
        return toReturn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeTypedList(this.mKeyedFrequencyCapsForWinEvents);
        dest.writeTypedList(this.mKeyedFrequencyCapsForImpressionEvents);
        dest.writeTypedList(this.mKeyedFrequencyCapsForViewEvents);
        dest.writeTypedList(this.mKeyedFrequencyCapsForClickEvents);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FrequencyCapFilters)) {
            return false;
        }
        FrequencyCapFilters that = (FrequencyCapFilters) o;
        return this.mKeyedFrequencyCapsForWinEvents.equals(that.mKeyedFrequencyCapsForWinEvents) && this.mKeyedFrequencyCapsForImpressionEvents.equals(that.mKeyedFrequencyCapsForImpressionEvents) && this.mKeyedFrequencyCapsForViewEvents.equals(that.mKeyedFrequencyCapsForViewEvents) && this.mKeyedFrequencyCapsForClickEvents.equals(that.mKeyedFrequencyCapsForClickEvents);
    }

    public int hashCode() {
        return Objects.hash(this.mKeyedFrequencyCapsForWinEvents, this.mKeyedFrequencyCapsForImpressionEvents, this.mKeyedFrequencyCapsForViewEvents, this.mKeyedFrequencyCapsForClickEvents);
    }

    public String toString() {
        return "FrequencyCapFilters{mKeyedFrequencyCapsForWinEvents=" + this.mKeyedFrequencyCapsForWinEvents + ", mKeyedFrequencyCapsForImpressionEvents=" + this.mKeyedFrequencyCapsForImpressionEvents + ", mKeyedFrequencyCapsForViewEvents=" + this.mKeyedFrequencyCapsForViewEvents + ", mKeyedFrequencyCapsForClickEvents=" + this.mKeyedFrequencyCapsForClickEvents + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<KeyedFrequencyCap> mKeyedFrequencyCapsForWinEvents = new ArrayList();
        private List<KeyedFrequencyCap> mKeyedFrequencyCapsForImpressionEvents = new ArrayList();
        private List<KeyedFrequencyCap> mKeyedFrequencyCapsForViewEvents = new ArrayList();
        private List<KeyedFrequencyCap> mKeyedFrequencyCapsForClickEvents = new ArrayList();

        public Builder setKeyedFrequencyCapsForWinEvents(List<KeyedFrequencyCap> keyedFrequencyCapsForWinEvents) {
            Objects.requireNonNull(keyedFrequencyCapsForWinEvents, FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_LIST_ERROR_MESSAGE);
            Preconditions.checkArgument(!keyedFrequencyCapsForWinEvents.contains(null), FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_ELEMENT_ERROR_MESSAGE);
            this.mKeyedFrequencyCapsForWinEvents = keyedFrequencyCapsForWinEvents;
            return this;
        }

        public Builder setKeyedFrequencyCapsForImpressionEvents(List<KeyedFrequencyCap> keyedFrequencyCapsForImpressionEvents) {
            Objects.requireNonNull(keyedFrequencyCapsForImpressionEvents, FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_LIST_ERROR_MESSAGE);
            Preconditions.checkArgument(!keyedFrequencyCapsForImpressionEvents.contains(null), FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_ELEMENT_ERROR_MESSAGE);
            this.mKeyedFrequencyCapsForImpressionEvents = keyedFrequencyCapsForImpressionEvents;
            return this;
        }

        public Builder setKeyedFrequencyCapsForViewEvents(List<KeyedFrequencyCap> keyedFrequencyCapsForViewEvents) {
            Objects.requireNonNull(keyedFrequencyCapsForViewEvents, FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_LIST_ERROR_MESSAGE);
            Preconditions.checkArgument(!keyedFrequencyCapsForViewEvents.contains(null), FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_ELEMENT_ERROR_MESSAGE);
            this.mKeyedFrequencyCapsForViewEvents = keyedFrequencyCapsForViewEvents;
            return this;
        }

        public Builder setKeyedFrequencyCapsForClickEvents(List<KeyedFrequencyCap> keyedFrequencyCapsForClickEvents) {
            Objects.requireNonNull(keyedFrequencyCapsForClickEvents, FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_LIST_ERROR_MESSAGE);
            Preconditions.checkArgument(!keyedFrequencyCapsForClickEvents.contains(null), FrequencyCapFilters.FREQUENCY_CAP_FILTERS_NULL_ELEMENT_ERROR_MESSAGE);
            this.mKeyedFrequencyCapsForClickEvents = keyedFrequencyCapsForClickEvents;
            return this;
        }

        public FrequencyCapFilters build() {
            int numFrequencyCapFilters = 0 + this.mKeyedFrequencyCapsForWinEvents.size();
            Preconditions.checkArgument(((numFrequencyCapFilters + this.mKeyedFrequencyCapsForImpressionEvents.size()) + this.mKeyedFrequencyCapsForViewEvents.size()) + this.mKeyedFrequencyCapsForClickEvents.size() <= 20, FrequencyCapFilters.NUM_FREQUENCY_CAP_FILTERS_EXCEEDED_FORMAT, new Object[]{20});
            return new FrequencyCapFilters(this);
        }
    }
}
