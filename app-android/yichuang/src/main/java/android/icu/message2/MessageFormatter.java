package android.icu.message2;

import android.icu.message2.MFDataModel;
import java.util.Locale;
import java.util.Map;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MessageFormatter {
    private final MFDataModel.Message dataModel;
    private final MFFunctionRegistry functionRegistry;
    private final Locale locale;
    private final MFDataModelFormatter modelFormatter;
    private final String pattern;

    private MessageFormatter(Builder builder) {
        this.locale = builder.locale;
        this.functionRegistry = builder.functionRegistry;
        if ((builder.pattern == null && builder.dataModel == null) || (builder.pattern != null && builder.dataModel != null)) {
            throw new IllegalArgumentException("You need to set either a pattern, or a dataModel, but not both.");
        }
        if (builder.dataModel != null) {
            this.dataModel = builder.dataModel;
            this.pattern = MFSerializer.dataModelToString(this.dataModel);
        } else {
            this.pattern = builder.pattern;
            try {
                this.dataModel = MFParser.parse(this.pattern);
            } catch (MFParseException pe) {
                throw new IllegalArgumentException("Parse error:\nMessage: <<" + this.pattern + ">>\nError: " + pe.getMessage() + "\n");
            }
        }
        this.modelFormatter = new MFDataModelFormatter(this.dataModel, this.locale, this.functionRegistry);
    }

    @Deprecated
    public static Builder builder() {
        return new Builder();
    }

    @Deprecated
    public Locale getLocale() {
        return this.locale;
    }

    @Deprecated
    public String getPattern() {
        return this.pattern;
    }

    @Deprecated
    public MFDataModel.Message getDataModel() {
        return this.dataModel;
    }

    @Deprecated
    public String formatToString(Map<String, Object> arguments) {
        return this.modelFormatter.format(arguments);
    }

    @Deprecated
    public FormattedMessage format(Map<String, Object> arguments) {
        throw new RuntimeException("Not yet implemented.");
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Builder {
        private MFDataModel.Message dataModel;
        private MFFunctionRegistry functionRegistry;
        private Locale locale;
        private String pattern;

        private Builder() {
            this.locale = Locale.getDefault(Locale.Category.FORMAT);
            this.pattern = null;
            this.functionRegistry = MFFunctionRegistry.builder().build();
            this.dataModel = null;
        }

        @Deprecated
        public Builder setLocale(Locale locale) {
            this.locale = locale;
            return this;
        }

        @Deprecated
        public Builder setPattern(String pattern) {
            this.pattern = pattern;
            this.dataModel = null;
            return this;
        }

        @Deprecated
        public Builder setFunctionRegistry(MFFunctionRegistry functionRegistry) {
            this.functionRegistry = functionRegistry;
            return this;
        }

        @Deprecated
        public Builder setDataModel(MFDataModel.Message dataModel) {
            this.dataModel = dataModel;
            this.pattern = null;
            return this;
        }

        @Deprecated
        public MessageFormatter build() {
            return new MessageFormatter(this);
        }
    }
}
