package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ScreenChatTabResponse {

    @SerializedName("item")
    public List<TabItem> item;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class TabItem {
        public static final int STATUS_GREY = 2;
        public static final int STATUS_LOCK = 1;
        public static final int STATUS_NORMAL = 0;
        public static final int STYLE_ADMIN = 0;
        public static final int STYLE_ADVANCED = 2;
        public static final int STYLE_BASE = 1;
        public static final int STYLE_SEPARATOR = 20;
        public static final int STYLE_SUPREME = 3;

        @SerializedName("comment_toast")
        public String commentToast;

        @SerializedName("diamond_count")
        public long diamondCount;

        @SerializedName("img")
        public ImageModel img;

        @SerializedName("landscape_img")
        public ImageModel landscapeImg;

        @SerializedName("status")
        public int status;

        @SerializedName("style")
        public int style;

        @SerializedName("toast")
        public String toast;

        public static String getTabStyleName(int i) {
            return i == 2 ? "高级弹幕" : i == 3 ? "至尊弹幕" : "基础弹幕";
        }
    }
}
