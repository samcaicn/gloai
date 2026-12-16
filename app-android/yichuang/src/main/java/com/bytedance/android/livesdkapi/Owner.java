package com.bytedance.android.livesdkapi;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PublicApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdkapi/Owner;", "", "(Ljava/lang/String;I)V", "BIXIAOPENG", "FUZHENGCHAO", "LIJIANXIN", "LIUSHILIN", "XIANGQILAI", "ZHAOGUOLIANG", "ZHENGJIALI", "ZHUZIRAN", "TANGQIHAO", "YAOXIANGYU", "ZHUYIFAN", "LONGTENG", "CHAORUITAO", "YUJUNYU", "SUIXIN", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum Owner {
    BIXIAOPENG,
    FUZHENGCHAO,
    LIJIANXIN,
    LIUSHILIN,
    XIANGQILAI,
    ZHAOGUOLIANG,
    ZHENGJIALI,
    ZHUZIRAN,
    TANGQIHAO,
    YAOXIANGYU,
    ZHUYIFAN,
    LONGTENG,
    CHAORUITAO,
    YUJUNYU,
    SUIXIN;

    public static Owner valueOf(String str) {
        return (Owner) ZeusTransformUtils.preCheckCast(Enum.valueOf(Owner.class, str), Owner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
