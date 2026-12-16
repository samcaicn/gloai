package com.oplus.grid;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusGridHelper {
    private static final int COLUMN_COUNT_COMPACT = 4;
    private static final int COLUMN_COUNT_EXPANDED = 12;
    private static final int COLUMN_COUNT_MEDIUM = 8;
    private static final int COLUMN_GAP_COMPACT = 8;
    private static final int COLUMN_GAP_EXPANDED = 12;
    private static final int COLUMN_GAP_MEDIUM = 8;
    private static final int COLUMN_MARGIN_COMPACT = 16;
    private static final int COLUMN_MARGIN_EXPANDED = 40;
    private static final int COLUMN_MARGIN_MEDIUM = 16;
    private static final int COLUMN_USE_COMPACT = 4;
    private static final int COLUMN_USE_EXPANDED = 6;
    private static final int COLUMN_USE_MEDIUM = 6;
    private static final int EXPANDED_WINDOW_WIDTH = 840;
    private static final int MEDIUM_WINDOW_WIDTH = 600;
    private static final float NUM_0_5 = 0.5f;
    private static final int PADDING_COUNT = 2;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum WindowWidthSize {
        COMPACT(4, 4, 16, 8),
        MEDIUM(8, 6, 16, 8),
        EXPANDED(12, 6, 40, 12);

        final int columnCount;
        final int columnGapDp;
        final int columnMarginDp;
        final int useColumn;

        WindowWidthSize(int columnCount, int useColumn, int columnMarginDp, int columnGapDp) {
            this.columnCount = columnCount;
            this.useColumn = useColumn;
            this.columnMarginDp = columnMarginDp;
            this.columnGapDp = columnGapDp;
        }
    }

    public static float calculateColumnWidth(Context context, float screenWidth, int useColumn, boolean forceUseColumn) {
        WindowWidthSize size = getWindowWidthSize(px2dp(context, screenWidth));
        int totalColumn = size.columnCount;
        if (!forceUseColumn) {
            useColumn = size.useColumn;
        }
        float gridColumnDefaultMargin = dp2px(context, size.columnMarginDp);
        float gridColumnDefaultGap = dp2px(context, size.columnGapDp);
        float gridSize = ((screenWidth - (2.0f * gridColumnDefaultMargin)) - ((totalColumn - 1) * gridColumnDefaultGap)) / totalColumn;
        float afterWidthSize = (useColumn * gridSize) + (Math.max(useColumn - 1, 0) * gridColumnDefaultGap);
        return afterWidthSize;
    }

    private static WindowWidthSize getWindowWidthSize(int screenWidth) {
        if (screenWidth < 600) {
            return WindowWidthSize.COMPACT;
        }
        if (screenWidth < EXPANDED_WINDOW_WIDTH) {
            return WindowWidthSize.MEDIUM;
        }
        return WindowWidthSize.EXPANDED;
    }

    private static int dp2px(Context context, int dp) {
        return (int) ((context.getResources().getDisplayMetrics().density * dp) + 0.5f);
    }

    private static int px2dp(Context context, float px) {
        float density = context.getResources().getDisplayMetrics().density;
        if (density != 0.0f) {
            return (int) ((px / density) + 0.5f);
        }
        return (int) px;
    }
}
