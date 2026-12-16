package com.oplus.wrapper.provider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SearchIndexablesContract {
    public static final int COLUMN_INDEX_RAW_RANK = getColumnIndexRawRank();
    public static final int COLUMN_INDEX_RAW_TITLE = getColumnIndexRawTitle();
    public static final int COLUMN_INDEX_RAW_SUMMARY_ON = getColumnIndexRawSummaryOn();
    public static final int COLUMN_INDEX_RAW_SUMMARY_OFF = getColumnIndexRawSummaryOff();
    public static final int COLUMN_INDEX_RAW_ENTRIES = getColumnIndexRawEntries();
    public static final int COLUMN_INDEX_RAW_KEYWORDS = getColumnIndexRawKeywords();
    public static final int COLUMN_INDEX_RAW_SCREEN_TITLE = getColumnIndexRawScreenTitle();
    public static final int COLUMN_INDEX_RAW_CLASS_NAME = getColumnIndexRawClassName();
    public static final int COLUMN_INDEX_RAW_ICON_RESID = getColumnIndexRawIconResid();
    public static final int COLUMN_INDEX_RAW_INTENT_ACTION = getColumnIndexRawIntentAction();
    public static final int COLUMN_INDEX_RAW_INTENT_TARGET_PACKAGE = getColumnIndexRawIntentTargetPackage();
    public static final int COLUMN_INDEX_RAW_INTENT_TARGET_CLASS = getColumnIndexRawIntentTargetClass();
    public static final int COLUMN_INDEX_RAW_KEY = getColumnIndexRawKey();
    public static final int COLUMN_INDEX_RAW_USER_ID = getColumnIndexRawUserId();
    public static final String[] INDEXABLES_XML_RES_COLUMNS = getIndexblesXmlResColumns();
    public static final String[] INDEXABLES_RAW_COLUMNS = getIndexblesRawColums();
    public static final String[] NON_INDEXABLES_KEYS_COLUMNS = getNonIndexblesKeysColumns();
    public static final String COLUMN_KEY_VALUE = getColumnKeyValue();
    public static final int COLUMN_INDEX_NON_INDEXABLE_KEYS_KEY_VALUE = getColumnIndexNonIndexableKeysKeyValue();

    private SearchIndexablesContract() {
    }

    private static String[] getIndexblesXmlResColumns() {
        return android.provider.SearchIndexablesContract.INDEXABLES_XML_RES_COLUMNS;
    }

    private static String[] getIndexblesRawColums() {
        return android.provider.SearchIndexablesContract.INDEXABLES_RAW_COLUMNS;
    }

    private static String[] getNonIndexblesKeysColumns() {
        return android.provider.SearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS;
    }

    private static int getColumnIndexRawRank() {
        return 0;
    }

    private static int getColumnIndexRawTitle() {
        return 1;
    }

    private static int getColumnIndexRawSummaryOn() {
        return 2;
    }

    private static int getColumnIndexRawSummaryOff() {
        return 3;
    }

    private static int getColumnIndexRawEntries() {
        return 4;
    }

    private static int getColumnIndexRawKeywords() {
        return 5;
    }

    private static int getColumnIndexRawScreenTitle() {
        return 6;
    }

    private static int getColumnIndexRawClassName() {
        return 7;
    }

    private static int getColumnIndexRawIconResid() {
        return 8;
    }

    private static int getColumnIndexRawIntentAction() {
        return 9;
    }

    private static int getColumnIndexRawIntentTargetPackage() {
        return 10;
    }

    private static int getColumnIndexRawIntentTargetClass() {
        return 11;
    }

    private static int getColumnIndexRawKey() {
        return 12;
    }

    private static int getColumnIndexRawUserId() {
        return 13;
    }

    private static String getColumnKeyValue() {
        return "key";
    }

    private static int getColumnIndexNonIndexableKeysKeyValue() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class XmlResource extends BaseColumns {
        public static final String MIME_TYPE = getMimeType();
        public static final String COLUMN_XML_RESID = getColumnXmlResid();

        private XmlResource() {
            super();
        }

        private static String getMimeType() {
            return "vnd.android.cursor.dir/indexables_xml_res";
        }

        private static String getColumnXmlResid() {
            return "xmlResId";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class BaseColumns {
        public static final String COLUMN_RANK = getColumnRank();
        public static final String COLUMN_CLASS_NAME = getColumnClassName();
        public static final String COLUMN_ICON_RESID = getColumnIconResid();
        public static final String COLUMN_INTENT_ACTION = getColumnIntentAction();
        public static final String COLUMN_INTENT_TARGET_PACKAGE = getColumnIntentTargetPackage();
        public static final String COLUMN_INTENT_TARGET_CLASS = getColumnIntentTargetClass();

        private BaseColumns() {
        }

        private static String getColumnRank() {
            return "rank";
        }

        private static String getColumnClassName() {
            return "className";
        }

        private static String getColumnIconResid() {
            return "iconResId";
        }

        private static String getColumnIntentAction() {
            return "intentAction";
        }

        private static String getColumnIntentTargetPackage() {
            return "intentTargetPackage";
        }

        private static String getColumnIntentTargetClass() {
            return "intentTargetClass";
        }
    }
}
