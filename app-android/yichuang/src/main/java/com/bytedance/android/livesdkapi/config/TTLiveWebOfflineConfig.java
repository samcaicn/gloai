package com.bytedance.android.livesdkapi.config;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTLiveWebOfflineConfig {
    public static final String CHANNEL_LYNX_DOUYIN = "webcast_lynx_douyin";
    private static final String CHANNEL_LYNX_HUOSHAN = "webcast_lynx_huoshan";
    private static final String CHANNEL_NATIVE_LYNX_DOUYIN = "webcast_native_lynx_douyin";
    private static final String CHANNEL_NATIVE_LYNX_HUOSHAN = "webcast_native_lynx_huoshan";
    private static final String CHANNEL_NATIVE_LYNX_TOUTIAO = "webcast_native_lynx_toutiao";
    private static final String CHANNEL_NATIVE_LYNX_XIGUA = "webcast_native_lynx_xigua";
    private static final String CHANNEL_NATIVE_XIGUA = "webcast_lynx_xigua";
    private static final String GECKO_OPEN_PATTERN_CONFIG = "live_gecko_open_pattern_config";
    private static final String TAG = "TTLiveWebOfflineConfig";
    public static final List<String> DOUYIN_CHANNEL_LIST = getDouyinChannelList();
    public static final List<Pattern> DOUYIN_PATTERN_LIST = getDouyinPatternList();
    public static final List<String> PPX_CHANNEL_LIST = getPpxChannelList();
    public static final List<Pattern> PPX_PATTERN_LIST = getPpxPatternList();
    public static final List<String> HOTSOON_CHANNEL_LIST = getHotsoonChannelList();
    public static final List<Pattern> HOTSOON_PATTERN_LIST = getHotsoonPatternList();
    public static final List<String> XIGUA_CHANNEL_LIST = getXiguaChannelList();
    public static final List<Pattern> XIGUA_PATTERN_LIST = getXiguaPatternList();
    public static final List<String> TOUTIAO_CHANNEL_LIST = getToutiaoChannelList();

    private static List<String> getDouyinChannelList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CHANNEL_NATIVE_LYNX_DOUYIN);
        arrayList.add("webcast_douyin");
        arrayList.add("fe_lynx_doupay_promotion");
        arrayList.add("ecom_mix_h5");
        arrayList.add(CHANNEL_LYNX_DOUYIN);
        arrayList.addAll(getWebcastChannels());
        return arrayList;
    }

    private static List<Pattern> getDouyinPatternList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pattern.compile(".snssdk.com/falcon/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/aweme/resource/falcon/"));
        arrayList.add(Pattern.compile("s3a.bytecdn.cn/aweme/resource/falcon/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile(".amemv.com/falcon/"));
        arrayList.add(Pattern.compile(".bytedance.net/falcon/"));
        arrayList.add(Pattern.compile(".bytecdn.cn/ies/live/"));
        return arrayList;
    }

    private static List<String> getPpxChannelList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("webcast_pipixia");
        arrayList.addAll(getWebcastChannels());
        return arrayList;
    }

    private static List<Pattern> getPpxPatternList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pattern.compile("api.ribaoapi.com/falcon/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile("/*.snssdk.com/falcon/"));
        arrayList.add(Pattern.compile("webcast-ppx.snssdk.com/falcon/"));
        arrayList.add(Pattern.compile(".bytedance.net/falcon/"));
        return arrayList;
    }

    private static List<String> getHotsoonChannelList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CHANNEL_NATIVE_LYNX_HUOSHAN);
        arrayList.add(CHANNEL_LYNX_HUOSHAN);
        arrayList.add("webcast_huoshan");
        arrayList.add("ecom_mix_h5");
        arrayList.addAll(getWebcastChannels());
        return arrayList;
    }

    private static List<Pattern> getHotsoonPatternList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pattern.compile(".snssdk.com/falcon/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile(".amemv.com/falcon/"));
        arrayList.add(Pattern.compile(".bytedance.net/falcon/"));
        arrayList.add(Pattern.compile(".huoshan.com/falcon/"));
        return arrayList;
    }

    private static List<String> getXiguaChannelList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CHANNEL_NATIVE_LYNX_XIGUA);
        arrayList.add(CHANNEL_NATIVE_XIGUA);
        arrayList.add("webcast_xigua");
        arrayList.addAll(getWebcastChannels());
        return arrayList;
    }

    private static List<String> getToutiaoChannelList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CHANNEL_NATIVE_LYNX_TOUTIAO);
        arrayList.add("webcast_xigua");
        arrayList.addAll(getWebcastChannels());
        return arrayList;
    }

    private static List<Pattern> getXiguaPatternList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pattern.compile(".snssdk.com/falcon/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList.add(Pattern.compile(".bytedance.net/falcon/"));
        arrayList.add(Pattern.compile(".ixigua.com/falcon/"));
        arrayList.add(Pattern.compile("snssdk.com/feoffline/"));
        arrayList.add(Pattern.compile("s3.bytecdn.cn/ies/elegant/"));
        return arrayList;
    }

    private static List<String> getWebcastChannels() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("webcast_activity");
        arrayList.add("webcast_lynx_mini");
        return arrayList;
    }

    public static List<Pattern> getOfflinePatterns() {
        return new ArrayList();
    }
}
