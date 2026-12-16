package com.bytedance.android.livesdk.gift.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftPage {
    public static final int PAGE_TYPE_AIRDROP = 100;
    public static final int PAGE_TYPE_DEFAULT = 0;
    public static final int PAGE_TYPE_FANSCLUB = 2;
    public static final int PAGE_TYPE_GIFT = 1;
    public static final int PAGE_TYPE_HONOR_LEVEL = 3;
    public static final int PAGE_TYPE_NOBLE = 4;
    public static final int PAGE_TYPE_PROPERTY = 5;
    public static final int PAGE_TYPE_VIP = 6;
    private static Map<Integer, String> pageNameMap = new HashMap();

    @SerializedName("display")
    public boolean display;

    @SerializedName("event_name")
    public String eventName;

    @SerializedName("gifts")
    public List<c> gifts;

    @SerializedName("page_operation")
    public GiftOperation operation;

    @SerializedName("page_name")
    public String pageName;

    @SerializedName("page_type")
    public int pageType;

    public GiftPage() {
    }

    public GiftPage(GiftPage giftPage) {
        if (giftPage == null) {
            return;
        }
        this.pageType = giftPage.pageType;
        this.pageName = giftPage.pageName;
        this.gifts = giftPage.gifts != null ? new ArrayList(giftPage.gifts) : new ArrayList();
        this.display = giftPage.display;
        this.operation = giftPage.operation;
        this.eventName = giftPage.eventName;
        pageNameMap.put(Integer.valueOf(this.pageType), this.pageName);
    }

    public static int convertPageTypeFromString(String str) {
        return TextUtils.equals(str, "prop") ? 5 : 1;
    }

    public static void updatePageNameMap(List<GiftPage> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            pageNameMap.put(Integer.valueOf(giftPage.pageType), giftPage.pageName);
        }
    }

    public static String convertPageTypeToChinese(int i) {
        String str = (String) ZeusTransformUtils.preCheckCast(pageNameMap.get(Integer.valueOf(i)), String.class, "com.byted.broadcast.lite");
        return str == null ? "礼物" : str;
    }
}
