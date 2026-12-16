package com.bytedance.geckox.policy.meta;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.model.PackageCleanModel;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTask;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.PiecemealSerialExecutor;
import com.bytedance.geckox.utils.ThreadPool;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: MetaDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\fH\u0002J*\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006J\u0006\u0010&\u001a\u00020'JD\u0010(\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\f2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140*2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\fH\u0002J\u001c\u0010-\u001a\u00020'2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\u001f2\u0006\u0010/\u001a\u00020\u001aJ\u0010\u00100\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\fJ\u0010\u00101\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\fJ\u001c\u00102\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\fJ\u0006\u00103\u001a\u00020'J\u001c\u00104\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010!\u001a\u00020\fH\u0002J\u001a\u00105\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\f2\b\u00106\u001a\u0004\u0018\u00010\fJ\u0016\u00107\u001a\u00020'2\u0006\u0010!\u001a\u00020\f2\u0006\u00106\u001a\u00020\fJ6\u00108\u001a\u00020'2\u0006\u0010!\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0004J\b\u0010<\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140\u00130\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00180\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/geckox/policy/meta/MetaDataManager;", "", "()V", "DELAY_TIME", "", "INITIATIVE_CLEAN_TYPE", "", "INTERVAL_TIME", "LOW_STORAGE_CLEAN_TYPE", "PASSIVE_CLEAN_TYPE", "blockListPackages", "", "", "Lcom/bytedance/geckox/model/UpdatePackage;", "cleanedWhenLowStorage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "handlerTimerTask", "Lcom/bytedance/geckox/task/HandlerTimerTask;", "metaDataMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/geckox/policy/meta/MetaDataItem;", "getMetaDataMap", "()Ljava/util/Map;", "metaFileMap", "Ljava/io/File;", "metaTagMap", "", "pollingGroup", "", "[Ljava/lang/String;", "regularDownloadPackages", "", "checkMetaFileExists", "accessKey", "cleanGeckoResource", "needClean", "expireAge", "cleanType", "cleanResWhenLowStorage", "", "cleanWithChannelMetaData", "channelMetaData", "", "timeStamp", "createMetaFile", "filterMetaDataUpdate", "packages", "innerRequestByUser", "getBlockChannelStr", "getBlockListCount", "getStoredMetaData", "initMetaData", "initMetaDataWithCleanChannels", "isBlocklistChannel", Api.KEY_CHANNEL, "removeChannelFromMetaData", "resourceAccessUpdateMetaData", "version", "type", "hit_local", "writeToMetaData", "geckox_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MetaDataManager {
    private static final long DELAY_TIME = 2000;
    public static final int INITIATIVE_CLEAN_TYPE = 5;
    private static final long INTERVAL_TIME = 300000;
    public static final int LOW_STORAGE_CLEAN_TYPE = 6;
    public static final int PASSIVE_CLEAN_TYPE = 4;
    public static final MetaDataManager INSTANCE = new MetaDataManager();
    private static final Map<String, ConcurrentHashMap<String, MetaDataItem>> metaDataMap = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Map<String, File> metaFileMap = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Map<String, Boolean> metaTagMap = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final HandlerTimerTask handlerTimerTask = new HandlerTimerTask("meta-timer-task", 3);
    private static final Map<String, UpdatePackage> blockListPackages = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final List<String> regularDownloadPackages = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static AtomicBoolean cleanedWhenLowStorage = new AtomicBoolean(false);
    private static final String[] pollingGroup = {"lv_1", "lv_2", "lv_3"};

    private MetaDataManager() {
    }

    public final Map<String, ConcurrentHashMap<String, MetaDataItem>> getMetaDataMap() {
        return metaDataMap;
    }

    public final String getBlockChannelStr(String accessKey) {
        ConcurrentHashMap<String, MetaDataItem> storedMetaData;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(accessKey, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((charSequence == null || charSequence.length() == 0) || (storedMetaData = getStoredMetaData(accessKey)) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(storedMetaData, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!((MetaDataItem) ZeusTransformUtils.preCheckCast(entry.getValue(), MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAllowUpdate()) {
                sb.append(",");
                sb.append(str);
            }
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
            sb.append(",");
        }
        String sb2 = sb.toString();
        l.b(sb2, "sb.toString()");
        return sb2;
    }

    public final int getBlockListCount(String accessKey) {
        ConcurrentHashMap<String, MetaDataItem> storedMetaData;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(accessKey, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((charSequence == null || charSequence.length() == 0) || (storedMetaData = getStoredMetaData(accessKey)) == null) {
            return 0;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(storedMetaData, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!((MetaDataItem) ZeusTransformUtils.preCheckCast(entry.getValue(), MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAllowUpdate()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
    }

    public final boolean isBlocklistChannel(String accessKey, String channel) {
        ConcurrentHashMap<String, MetaDataItem> storedMetaData;
        MetaDataItem metaDataItem;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(accessKey, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0)) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(channel, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return ((charSequence2 == null || charSequence2.length() == 0) || (storedMetaData = getStoredMetaData(accessKey)) == null || (metaDataItem = (MetaDataItem) ZeusTransformUtils.preCheckCast(storedMetaData.get(channel), MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || metaDataItem.getAllowUpdate()) ? false : true;
        }
        return false;
    }

    public final void filterMetaDataUpdate(List<UpdatePackage> packages, boolean innerRequestByUser) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(packages, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list, "packages");
        long currentTimeMillis = System.currentTimeMillis();
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(listIterator.next(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String accessKey = updatePackage.getAccessKey();
            AppSettingsManager inst = AppSettingsManager.inst();
            l.b(inst, "AppSettingsManager.inst()");
            Map<String, String> cleanGroupMap = inst.getCleanGroupMap();
            String str = cleanGroupMap != null ? (String) ZeusTransformUtils.preCheckCast(cleanGroupMap.get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (str != null) {
                MetaDataManager metaDataManager = INSTANCE;
                l.b(accessKey, "accessKey");
                ConcurrentHashMap<String, MetaDataItem> storedMetaData = metaDataManager.getStoredMetaData(accessKey);
                if (storedMetaData != null) {
                    String channel = updatePackage.getChannel();
                    if (l.a(str, updatePackage.getGroupName())) {
                        if (storedMetaData.get(channel) == null) {
                            MetaDataItem metaDataItem = new MetaDataItem(currentTimeMillis, false, 2, null);
                            Map map = (Map) ZeusTransformUtils.preCheckCast(storedMetaData, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            l.b(channel, Api.KEY_CHANNEL);
                            map.put(channel, metaDataItem);
                            regularDownloadPackages.add(accessKey + '-' + channel);
                            metaTagMap.put(accessKey, true);
                        } else {
                            MetaDataItem metaDataItem2 = storedMetaData.get(channel);
                            if (metaDataItem2 == null) {
                                l.a();
                            }
                            if (((MetaDataItem) ZeusTransformUtils.preCheckCast(metaDataItem2, MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAllowUpdate()) {
                                regularDownloadPackages.add(accessKey + '-' + channel);
                            } else {
                                if (innerRequestByUser) {
                                    UploadStatistic.uploadEvent(4, 48, accessKey, channel, 0L);
                                }
                                blockListPackages.put(accessKey + '-' + channel, updatePackage);
                                listIterator.remove();
                            }
                        }
                    } else if (storedMetaData.get(channel) != null) {
                        if (j.a(pollingGroup, updatePackage.getGroupName())) {
                            MetaDataItem metaDataItem3 = storedMetaData.get(channel);
                            if (metaDataItem3 == null) {
                                l.a();
                            }
                            if (!((MetaDataItem) ZeusTransformUtils.preCheckCast(metaDataItem3, MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAllowUpdate()) {
                                blockListPackages.put(accessKey + '-' + channel, updatePackage);
                                listIterator.remove();
                            }
                        }
                        if (!regularDownloadPackages.contains(accessKey + '-' + channel)) {
                            storedMetaData.remove(channel);
                            metaTagMap.put(accessKey, true);
                        }
                    }
                }
            }
        }
    }

    public final void initMetaData() {
        AppSettingsManager inst = AppSettingsManager.inst();
        l.b(inst, "AppSettingsManager.inst()");
        final Map<String, String> cleanGroupMap = inst.getCleanGroupMap();
        if (cleanGroupMap != null) {
            handlerTimerTask.schedule((HandlerTask) ZeusTransformUtils.preCheckCast(new HandlerTask<Void>(cleanGroupMap) { // from class: com.bytedance.geckox.policy.meta.MetaDataManager$initMetaData$task$1
                final /* synthetic */ Map $cleanGroupMap;

                @Override // com.bytedance.geckox.task.HandlerTask
                public int taskType() {
                    return 5;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$cleanGroupMap = (Map) ZeusTransformUtils.wrapperContextForParams(cleanGroupMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // com.bytedance.geckox.task.HandlerTask
                public void execute() {
                    Iterator it = this.$cleanGroupMap.keySet().iterator();
                    while (it.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        MetaDataManager metaDataManager = MetaDataManager.INSTANCE;
                        l.b(str, "accessKey");
                        ConcurrentHashMap<String, MetaDataItem> storedMetaData = metaDataManager.getStoredMetaData(str);
                        if (storedMetaData != null) {
                            MetaDataManager.INSTANCE.getMetaDataMap().put(str, storedMetaData);
                        }
                    }
                }
            }, HandlerTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0L);
        }
        writeToMetaData();
    }

    public final void resourceAccessUpdateMetaData(String accessKey, String channel, String version, String type, String hit_local, long timeStamp) {
        l.d(accessKey, "accessKey");
        l.d(channel, Api.KEY_CHANNEL);
        l.d(version, "version");
        l.d(type, "type");
        l.d(hit_local, "hit_local");
        final UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(blockListPackages.get(accessKey + '-' + channel), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (updatePackage != null) {
            ThreadPool inst = ThreadPool.inst();
            l.b(inst, "ThreadPool.inst()");
            inst.getDefaultCheckUpdateExecutor().execute((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.geckox.policy.meta.MetaDataManager$resourceAccessUpdateMetaData$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        GeckoGlobalManager inst2 = GeckoGlobalManager.inst();
                        l.b(inst2, "GeckoGlobalManager.inst()");
                        GeckoPipeline.newDownloadPipeline(inst2.getDefaultGeckoConfig(), null).proceed(s.a(UpdatePackage.this));
                    } catch (Exception e) {
                        GeckoLogger.w(GeckoClient.TAG, "black list update failed:", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            }, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(metaDataMap.get(accessKey), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap == null || concurrentHashMap.get(channel) == null) {
            UploadStatistic.uploadResourceAccess(accessKey, channel, version, type, hit_local, "false");
            return;
        }
        Object obj = concurrentHashMap.get(channel);
        if (obj == null) {
            l.a();
        }
        l.b(obj, "channelMetaData[channel]!!");
        MetaDataItem metaDataItem = (MetaDataItem) ZeusTransformUtils.preCheckCast(obj, MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UploadStatistic.uploadResourceAccess(accessKey, channel, version, type, hit_local, String.valueOf(!metaDataItem.getAllowUpdate()));
        if (!metaDataItem.getAllowUpdate()) {
            metaDataItem.setAllowUpdate(true);
        }
        metaDataItem.setLastReadTimeStamp(timeStamp);
        metaTagMap.put(accessKey, true);
    }

    public final ConcurrentHashMap<String, MetaDataItem> getStoredMetaData(String accessKey) {
        Set<String> keySet;
        Throwable th;
        ObjectInputStream objectInputStream;
        l.d(accessKey, "accessKey");
        AppSettingsManager inst = AppSettingsManager.inst();
        l.b(inst, "AppSettingsManager.inst()");
        Map<String, String> cleanGroupMap = inst.getCleanGroupMap();
        if (cleanGroupMap == null || (keySet = cleanGroupMap.keySet()) == null || !keySet.contains(accessKey)) {
            return null;
        }
        Map<String, ConcurrentHashMap<String, MetaDataItem>> map = metaDataMap;
        ConcurrentHashMap<String, MetaDataItem> concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(map.get(accessKey), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        if (!checkMetaFileExists(accessKey)) {
            return initMetaDataWithCleanChannels(accessKey);
        }
        ObjectInputStream objectInputStream2 = (ObjectInputStream) ZeusTransformUtils.preCheckCast((Object) null, ObjectInputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            try {
                File file = metaFileMap.get(accessKey);
                if (file == null) {
                    l.a();
                }
                objectInputStream = new ObjectInputStream((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream((File) ZeusTransformUtils.preCheckCast(file, File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            Object readObject = objectInputStream.readObject();
            if (!ZeusTransformUtils.instanceOf(readObject, ConcurrentHashMap.class)) {
                readObject = null;
            }
            ConcurrentHashMap<String, MetaDataItem> concurrentHashMap2 = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(readObject, ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (concurrentHashMap2 == null) {
                try {
                    objectInputStream.close();
                } catch (IOException e2) {
                    GeckoLogger.d(GeckoClient.TAG, "getStoredMetaData close occurs exception:", e2);
                }
                return null;
            }
            map.put(accessKey, concurrentHashMap2);
            try {
                objectInputStream.close();
            } catch (IOException e3) {
                GeckoLogger.d(GeckoClient.TAG, "getStoredMetaData close occurs exception:", e3);
            }
            return concurrentHashMap2;
        } catch (Exception e4) {
            e = e4;
            objectInputStream2 = objectInputStream;
            File file2 = (File) ZeusTransformUtils.preCheckCast(metaFileMap.get(accessKey), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (file2 != null) {
                file2.delete();
            }
            UploadStatistic.uploadEvent(4, 49, e.getMessage(), "", 0L);
            ConcurrentHashMap<String, MetaDataItem> initMetaDataWithCleanChannels = initMetaDataWithCleanChannels(accessKey);
            if (objectInputStream2 != null) {
                try {
                    objectInputStream2.close();
                } catch (IOException e5) {
                    GeckoLogger.d(GeckoClient.TAG, "getStoredMetaData close occurs exception:", e5);
                }
            }
            return initMetaDataWithCleanChannels;
        } catch (Throwable th3) {
            th = th3;
            objectInputStream2 = objectInputStream;
            if (objectInputStream2 == null) {
                throw th;
            }
            try {
                objectInputStream2.close();
                throw th;
            } catch (IOException e6) {
                GeckoLogger.d(GeckoClient.TAG, "getStoredMetaData close occurs exception:", e6);
                throw th;
            }
        }
    }

    private final ConcurrentHashMap<String, MetaDataItem> initMetaDataWithCleanChannels(String accessKey) {
        AppSettingsManager inst = AppSettingsManager.inst();
        l.b(inst, "AppSettingsManager.inst()");
        Map<String, ArrayList<String>> cleanChannels = inst.getCleanChannels();
        ConcurrentHashMap<String, MetaDataItem> concurrentHashMap = new ConcurrentHashMap<>();
        metaDataMap.put(accessKey, concurrentHashMap);
        if (cleanChannels != null && cleanChannels.get(accessKey) != null) {
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList<String> arrayList = cleanChannels.get(accessKey);
            if (arrayList == null) {
                l.a();
            }
            Iterator it = ((ArrayList) ZeusTransformUtils.preCheckCast(arrayList, ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                MetaDataItem metaDataItem = new MetaDataItem(currentTimeMillis, false, 2, null);
                Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(str, Api.KEY_CHANNEL);
                map.put(str, metaDataItem);
            }
            metaTagMap.put(accessKey, true);
        }
        return concurrentHashMap;
    }

    private final void writeToMetaData() {
        handlerTimerTask.schedule((HandlerTask) ZeusTransformUtils.preCheckCast(new HandlerTask<Void>() { // from class: com.bytedance.geckox.policy.meta.MetaDataManager$writeToMetaData$task$1
            @Override // com.bytedance.geckox.task.HandlerTask
            public int taskType() {
                return 5;
            }

            @Override // com.bytedance.geckox.task.HandlerTask
            public void execute() {
                Map map;
                Map map2;
                boolean checkMetaFileExists;
                ObjectOutputStream objectOutputStream;
                Map map3;
                MetaDataManager metaDataManager = MetaDataManager.INSTANCE;
                map = MetaDataManager.metaTagMap;
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (((Boolean) ZeusTransformUtils.preCheckCast(entry.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() && MetaDataManager.INSTANCE.getMetaDataMap().get(str) != null) {
                        MetaDataManager metaDataManager2 = MetaDataManager.INSTANCE;
                        map2 = MetaDataManager.metaTagMap;
                        map2.put(str, false);
                        ObjectOutputStream objectOutputStream2 = (ObjectOutputStream) ZeusTransformUtils.preCheckCast((Object) null, ObjectOutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        try {
                            try {
                                checkMetaFileExists = MetaDataManager.INSTANCE.checkMetaFileExists(str);
                                if (!checkMetaFileExists) {
                                    MetaDataManager.INSTANCE.createMetaFile(str);
                                }
                                MetaDataManager metaDataManager3 = MetaDataManager.INSTANCE;
                                map3 = MetaDataManager.metaFileMap;
                                objectOutputStream = new ObjectOutputStream((OutputStream) ZeusTransformUtils.preCheckCast(new FileOutputStream((File) ZeusTransformUtils.preCheckCast(map3.get(str), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            objectOutputStream.writeObject(MetaDataManager.INSTANCE.getMetaDataMap().get(str));
                            try {
                                objectOutputStream.close();
                            } catch (IOException e2) {
                                GeckoLogger.d(GeckoClient.TAG, "writeToMetaData close occurs exception", e2);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            objectOutputStream2 = objectOutputStream;
                            GeckoLogger.d(GeckoClient.TAG, "writeToMetaData occurs exception", e);
                            if (objectOutputStream2 != null) {
                                try {
                                    objectOutputStream2.close();
                                } catch (IOException e4) {
                                    GeckoLogger.d(GeckoClient.TAG, "writeToMetaData close occurs exception", e4);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            objectOutputStream2 = objectOutputStream;
                            if (objectOutputStream2 != null) {
                                try {
                                    objectOutputStream2.close();
                                } catch (IOException e5) {
                                    GeckoLogger.d(GeckoClient.TAG, "writeToMetaData close occurs exception", e5);
                                }
                            }
                            throw th;
                        }
                    }
                }
            }
        }, HandlerTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), DELAY_TIME, INTERVAL_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkMetaFileExists(String accessKey) {
        Map<String, File> map = metaFileMap;
        if (((File) ZeusTransformUtils.preCheckCast(map.get(accessKey), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        GeckoGlobalManager inst = GeckoGlobalManager.inst();
        l.b(inst, "GeckoGlobalManager.inst()");
        sb.append((String) ZeusTransformUtils.preCheckCast(inst.getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        sb.append(File.separator);
        sb.append(accessKey);
        sb.append(File.separator);
        sb.append("metaData.json");
        File file = new File(sb.toString());
        if (!file.exists()) {
            return false;
        }
        map.put(accessKey, file);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File createMetaFile(String accessKey) {
        StringBuilder sb = new StringBuilder();
        GeckoGlobalManager inst = GeckoGlobalManager.inst();
        l.b(inst, "GeckoGlobalManager.inst()");
        sb.append((String) ZeusTransformUtils.preCheckCast(inst.getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        sb.append(File.separator);
        sb.append(accessKey);
        sb.append(File.separator);
        sb.append("metaData.json");
        File file = new File(sb.toString());
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        file.createNewFile();
        metaFileMap.put(accessKey, file);
        return file;
    }

    public final void cleanResWhenLowStorage() {
        if (cleanedWhenLowStorage.getAndSet(true)) {
            return;
        }
        PiecemealSerialExecutor.getInstance().execute((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.geckox.policy.meta.MetaDataManager$cleanResWhenLowStorage$1
            @Override // java.lang.Runnable
            public final void run() {
                MetaDataManager.INSTANCE.cleanGeckoResource(null, true, 2, 6);
            }
        }, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static /* synthetic */ long cleanGeckoResource$default(MetaDataManager metaDataManager, String str, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        return metaDataManager.cleanGeckoResource(str, z, i, i2);
    }

    public final long cleanGeckoResource(String accessKey, boolean needClean, int expireAge, int cleanType) {
        long currentTimeMillis = System.currentTimeMillis();
        if (accessKey == null) {
            Iterator<Map.Entry<String, ConcurrentHashMap<String, MetaDataItem>>> it = metaDataMap.entrySet().iterator();
            long j = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                j += cleanWithChannelMetaData((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map) ZeusTransformUtils.preCheckCast((ConcurrentHashMap) ZeusTransformUtils.preCheckCast(entry.getValue(), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), currentTimeMillis, needClean, expireAge, cleanType);
            }
            return j;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(metaDataMap.get(accessKey), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap != null) {
            return cleanWithChannelMetaData(accessKey, (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), currentTimeMillis, needClean, expireAge, cleanType);
        }
        return 0L;
    }

    private final long cleanWithChannelMetaData(String accessKey, Map<String, MetaDataItem> channelMetaData, long timeStamp, boolean needClean, int expireAge, int cleanType) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(channelMetaData, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = expireAge * 24 * 60 * 60 * 1000;
        StringBuilder sb = new StringBuilder();
        GeckoGlobalManager inst = GeckoGlobalManager.inst();
        l.b(inst, "GeckoGlobalManager.inst()");
        sb.append((String) ZeusTransformUtils.preCheckCast(inst.getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        sb.append(File.separator);
        sb.append(accessKey);
        String sb2 = sb.toString();
        Iterator it = map.entrySet().iterator();
        long j = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            MetaDataItem metaDataItem = (MetaDataItem) ZeusTransformUtils.preCheckCast(entry.getValue(), MetaDataItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (timeStamp - metaDataItem.getLastReadTimeStamp() >= i) {
                File file = new File(sb2, str);
                if (file.exists()) {
                    long totalSizeOfFiles = j + FileUtils.getTotalSizeOfFiles(file);
                    if (needClean) {
                        metaDataItem.setAllowUpdate(false);
                        metaTagMap.put(accessKey, true);
                        long currentTimeMillis = System.currentTimeMillis();
                        boolean cleanAllVersion = ChannelCleanHelper.cleanAllVersion(file.getAbsolutePath());
                        long currentTimeMillis2 = System.currentTimeMillis();
                        int i2 = cleanAllVersion ? 202 : 203;
                        long j2 = currentTimeMillis2 - currentTimeMillis;
                        AppSettingsManager inst2 = AppSettingsManager.inst();
                        l.b(inst2, "AppSettingsManager.inst()");
                        UploadStatistic.uploadCleanChannel(new PackageCleanModel(accessKey, str, j2, i2, expireAge, cleanType, (String) ZeusTransformUtils.preCheckCast(inst2.getCleanGroupMap().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    }
                    j = totalSizeOfFiles;
                }
            }
        }
        return j;
    }

    public final void removeChannelFromMetaData(String accessKey, String channel) {
        l.d(accessKey, "accessKey");
        l.d(channel, Api.KEY_CHANNEL);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(metaDataMap.get(accessKey), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(channel);
            metaTagMap.put(accessKey, true);
        }
    }
}
