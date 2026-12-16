package com.bytedance.geckox.clean;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CleanPolicyModel;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.model.PackageCleanModel;
import com.bytedance.geckox.utils.ChannelState;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.IOSerialExecutor;
import com.bytedance.geckox.utils.ResVersionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbandonChannelClenUtils {
    static final String CLEAN_CHANNEL = "clean-channel";

    static /* synthetic */ void access$000(int i, List list, GeckoUpdateListener geckoUpdateListener) {
        innerClean(i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), geckoUpdateListener);
    }

    public static void clean(int i, Map<String, CleanPolicyModel> map, File file, GeckoUpdateListener geckoUpdateListener) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        List<Channel> list = null;
        try {
            list = getPendingDeleteDirs((Map<String, CleanPolicyModel>) map2, file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (list == null) {
            return;
        }
        IOSerialExecutor.getInstance().execute(new Runnable(i, list, geckoUpdateListener) { // from class: com.bytedance.geckox.clean.AbandonChannelClenUtils.1
            final /* synthetic */ GeckoUpdateListener val$listener;
            final /* synthetic */ int val$reqType;
            final /* synthetic */ List val$tmp;

            {
                this.val$tmp = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.val$listener = geckoUpdateListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbandonChannelClenUtils.access$000(this.val$reqType, this.val$tmp, this.val$listener);
                } catch (Exception e2) {
                    GeckoLogger.w(AbandonChannelClenUtils.CLEAN_CHANNEL, "", e2);
                }
            }
        });
    }

    private static void innerClean(int i, List<Channel> list, GeckoUpdateListener geckoUpdateListener) {
        int i2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Channel channel = (Channel) ZeusTransformUtils.preCheckCast(it.next(), Channel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            File file = channel.channelDir;
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean delete = FileUtils.delete(file);
            long uptimeMillis2 = SystemClock.uptimeMillis();
            if (delete) {
                if (geckoUpdateListener != null) {
                    geckoUpdateListener.onClean(channel.channel);
                }
                i2 = 200;
            } else {
                i2 = 201;
            }
            UploadStatistic.uploadCleanChannel(new PackageCleanModel(channel.accessKey, channel.channel, channel.cleanType, i2, channel.version, uptimeMillis2 - uptimeMillis, 1, i));
        }
    }

    private static List<Channel> getPendingDeleteDirs(Map<String, CleanPolicyModel> map, File file) {
        CleanPolicyModel cleanPolicyModel;
        Iterator it;
        Iterator<CleanPolicyModel.ChannelCleanPolicy> it2;
        File file2;
        List<Long> allVersion;
        Iterator<Long> it3;
        File file3;
        List<Long> allVersion2;
        Iterator it4;
        Iterator<CleanPolicyModel.ChannelCleanPolicy> it5;
        String str;
        File file4;
        List<Long> list;
        File file5;
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator it6 = map2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            File file6 = new File(file, str3);
            if (file6.isDirectory() && (cleanPolicyModel = (CleanPolicyModel) ZeusTransformUtils.preCheckCast(entry.getValue(), CleanPolicyModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && cleanPolicyModel.specifiedClean != null && !cleanPolicyModel.specifiedClean.isEmpty()) {
                Iterator<CleanPolicyModel.ChannelCleanPolicy> it7 = cleanPolicyModel.specifiedClean.iterator();
                while (it7.hasNext()) {
                    CleanPolicyModel.ChannelCleanPolicy channelCleanPolicy = (CleanPolicyModel.ChannelCleanPolicy) ZeusTransformUtils.preCheckCast(it7.next(), CleanPolicyModel.ChannelCleanPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str4 = channelCleanPolicy.channel;
                    int i = channelCleanPolicy.cleanType;
                    List<Long> list2 = channelCleanPolicy.versions;
                    File file7 = new File(file6, str4);
                    String str5 = "";
                    String str6 = ChannelState.PENDING_DELETE;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                File file8 = new File(file6, str4);
                                File file9 = new File(file6, str4 + ChannelState.PENDING_DELETE);
                                file8.renameTo(file9);
                                arrayList.add(new Channel(str3, str4, i, 0L, file9));
                                MetaDataManager.INSTANCE.removeChannelFromMetaData(str3, str4);
                            }
                        } else if (list2 != null && (allVersion2 = ResVersionUtils.getAllVersion(file7)) != null && !allVersion2.isEmpty()) {
                            Iterator<Long> it8 = allVersion2.iterator();
                            while (it8.hasNext()) {
                                Long l = (Long) ZeusTransformUtils.preCheckCast(it8.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (((Long) ZeusTransformUtils.preCheckCast(list2.get(0), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > l.longValue()) {
                                    File file10 = new File(file7, l + str6);
                                    it4 = it6;
                                    new File(file7, l + str5).renameTo(file10);
                                    it5 = it7;
                                    str = str6;
                                    file4 = file7;
                                    file5 = file6;
                                    str2 = str5;
                                    list = list2;
                                    arrayList.add(new Channel(str3, str4, i, l.longValue(), file10));
                                } else {
                                    it4 = it6;
                                    it5 = it7;
                                    str = str6;
                                    file4 = file7;
                                    list = list2;
                                    file5 = file6;
                                    str2 = str5;
                                }
                                it6 = it4;
                                str6 = str;
                                str5 = str2;
                                list2 = list;
                                it7 = it5;
                                file7 = file4;
                                file6 = file5;
                            }
                        }
                        it = it6;
                        it2 = it7;
                        file2 = file6;
                    } else {
                        it = it6;
                        it2 = it7;
                        File file11 = file7;
                        file2 = file6;
                        if (list2 != null && (allVersion = ResVersionUtils.getAllVersion(file11)) != null && !allVersion.isEmpty()) {
                            Iterator<Long> it9 = allVersion.iterator();
                            while (it9.hasNext()) {
                                Long l2 = (Long) ZeusTransformUtils.preCheckCast(it9.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (list2.contains(l2)) {
                                    File file12 = file11;
                                    File file13 = new File(file12, l2 + ChannelState.PENDING_DELETE);
                                    new File(file12, l2 + "").renameTo(file13);
                                    it3 = it9;
                                    file3 = file12;
                                    arrayList.add(new Channel(str3, str4, i, l2.longValue(), file13));
                                } else {
                                    it3 = it9;
                                    file3 = file11;
                                }
                                file11 = file3;
                                it9 = it3;
                            }
                        }
                    }
                    it6 = it;
                    it7 = it2;
                    file6 = file2;
                }
            }
        }
        return arrayList;
    }

    public static void clean(int i, Map<String, CleanPolicyModel> map, Map<String, String> map2, GeckoUpdateListener geckoUpdateListener) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map3 == null || map3.isEmpty()) {
            return;
        }
        List<Channel> list = null;
        try {
            list = getPendingDeleteDirs((Map<String, CleanPolicyModel>) map3, (Map<String, String>) map4);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (list == null) {
            return;
        }
        IOSerialExecutor.getInstance().execute(new Runnable(i, list, geckoUpdateListener) { // from class: com.bytedance.geckox.clean.AbandonChannelClenUtils.2
            final /* synthetic */ GeckoUpdateListener val$listener;
            final /* synthetic */ int val$reqType;
            final /* synthetic */ List val$tmp;

            {
                this.val$tmp = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.val$listener = geckoUpdateListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbandonChannelClenUtils.access$000(this.val$reqType, this.val$tmp, this.val$listener);
                } catch (Exception e2) {
                    GeckoLogger.w(AbandonChannelClenUtils.CLEAN_CHANNEL, "", e2);
                }
            }
        });
    }

    private static List<Channel> getPendingDeleteDirs(Map<String, CleanPolicyModel> map, Map<String, String> map2) {
        CleanPolicyModel cleanPolicyModel;
        Iterator it;
        Map map3;
        Iterator<CleanPolicyModel.ChannelCleanPolicy> it2;
        File file;
        List<Long> allVersion;
        File file2;
        Iterator<Long> it3;
        List<Long> allVersion2;
        Iterator it4;
        Map map4;
        Iterator<CleanPolicyModel.ChannelCleanPolicy> it5;
        String str;
        File file3;
        String str2;
        File file4;
        List<Long> list;
        Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator it6 = map5.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str4 = (String) ZeusTransformUtils.preCheckCast(map6.get(str3), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str4)) {
                File file5 = new File(str4, str3);
                if (file5.isDirectory() && (cleanPolicyModel = (CleanPolicyModel) ZeusTransformUtils.preCheckCast(entry.getValue(), CleanPolicyModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && cleanPolicyModel.specifiedClean != null && !cleanPolicyModel.specifiedClean.isEmpty()) {
                    Iterator<CleanPolicyModel.ChannelCleanPolicy> it7 = cleanPolicyModel.specifiedClean.iterator();
                    while (it7.hasNext()) {
                        CleanPolicyModel.ChannelCleanPolicy channelCleanPolicy = (CleanPolicyModel.ChannelCleanPolicy) ZeusTransformUtils.preCheckCast(it7.next(), CleanPolicyModel.ChannelCleanPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str5 = channelCleanPolicy.channel;
                        int i = channelCleanPolicy.cleanType;
                        List<Long> list2 = channelCleanPolicy.versions;
                        File file6 = new File(file5, str5);
                        String str6 = "";
                        String str7 = ChannelState.PENDING_DELETE;
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    File file7 = new File(file5, str5);
                                    File file8 = new File(file5, str5 + ChannelState.PENDING_DELETE);
                                    file7.renameTo(file8);
                                    arrayList.add(new Channel(str3, str5, i, 0L, file8));
                                    MetaDataManager.INSTANCE.removeChannelFromMetaData(str3, str5);
                                }
                            } else if (list2 != null && (allVersion2 = ResVersionUtils.getAllVersion(file6)) != null && !allVersion2.isEmpty()) {
                                Iterator<Long> it8 = allVersion2.iterator();
                                while (it8.hasNext()) {
                                    Long l = (Long) ZeusTransformUtils.preCheckCast(it8.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    if (((Long) ZeusTransformUtils.preCheckCast(list2.get(0), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > l.longValue()) {
                                        File file9 = new File(file6, l + str7);
                                        it4 = it6;
                                        new File(file6, l + str6).renameTo(file9);
                                        map4 = map6;
                                        str = str7;
                                        it5 = it7;
                                        file3 = file6;
                                        str2 = str6;
                                        file4 = file5;
                                        list = list2;
                                        arrayList.add(new Channel(str3, str5, i, l.longValue(), file9));
                                    } else {
                                        it4 = it6;
                                        map4 = map6;
                                        it5 = it7;
                                        str = str7;
                                        file3 = file6;
                                        str2 = str6;
                                        file4 = file5;
                                        list = list2;
                                    }
                                    it6 = it4;
                                    str7 = str;
                                    str6 = str2;
                                    list2 = list;
                                    file5 = file4;
                                    file6 = file3;
                                    it7 = it5;
                                    map6 = map4;
                                }
                            }
                            it = it6;
                            map3 = map6;
                            it2 = it7;
                            file = file5;
                        } else {
                            it = it6;
                            map3 = map6;
                            it2 = it7;
                            File file10 = file6;
                            file = file5;
                            if (list2 != null && (allVersion = ResVersionUtils.getAllVersion(file10)) != null && !allVersion.isEmpty()) {
                                Iterator<Long> it9 = allVersion.iterator();
                                while (it9.hasNext()) {
                                    Long l2 = (Long) ZeusTransformUtils.preCheckCast(it9.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    if (list2.contains(l2)) {
                                        File file11 = file10;
                                        File file12 = new File(file11, l2 + ChannelState.PENDING_DELETE);
                                        new File(file11, l2 + "").renameTo(file12);
                                        it3 = it9;
                                        file2 = file11;
                                        arrayList.add(new Channel(str3, str5, i, l2.longValue(), file12));
                                    } else {
                                        file2 = file10;
                                        it3 = it9;
                                    }
                                    it9 = it3;
                                    file10 = file2;
                                }
                            }
                        }
                        it6 = it;
                        map6 = map3;
                        file5 = file;
                        it7 = it2;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Channel {
        String accessKey;
        String channel;
        File channelDir;
        int cleanType;
        long version;

        Channel(String str, String str2, int i, long j, File file) {
            this.accessKey = str;
            this.channel = str2;
            this.cleanType = i;
            this.version = j;
            this.channelDir = file;
        }
    }
}
