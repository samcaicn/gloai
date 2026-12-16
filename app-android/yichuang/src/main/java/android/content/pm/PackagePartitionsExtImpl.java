package android.content.pm;

import android.content.pm.PackagePartitions;
import android.os.OplusPropertyList;
import android.os.OplusSystemProperties;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.os.OplusEnvironment;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PackagePartitionsExtImpl implements IPackagePartitionsExt {
    private static final String ACTION_COTA_MOUNTED = "cotaMounted";
    private static final String ACTION_REGION_SWITCH = "regionSwitch";
    private static final String ACTION_SIM_SWITCH_CURRENT = "simSwitchCurrent";
    private static final String ACTION_SIM_SWITCH_FIRST = "simSwitchFirst";
    private static final String ACTION_SIM_SWITCH_SSV = "operatorSwitch";
    private static final String CUST = "cust";
    private static final int CUSTOM_IMAGES_NOTOVERLAID = 0;
    private static final int CUSTOM_IMAGES_OVERLAID = 1;
    private static final int CUSTOM_IMAGES_UNINITIATED = 2;
    private static final List<String> DIRS_NON_OVERLAIED_APPS_IN_CUSTOM_PARTITIONS;
    private static final List<String> DIRS_SYSTEM_APK_WHEN_SIM_SWITCH;
    private static final String NON_OVERLAIED_APPS_FOLDER_NAME = "/non_overlay";
    private static final String PARTITION_NAME_MY_BIGBALL = "my_bigball";
    private static final String PARTITION_NAME_MY_CARRIER = "my_carrier";
    private static final String PARTITION_NAME_MY_COMPANY = "my_company";
    private static final String PARTITION_NAME_MY_ENGINEERING = "my_engineering";
    private static final String PARTITION_NAME_MY_PRELOAD = "my_preload";
    private static final String PARTITION_NAME_MY_PRODUCT = "my_product";
    private static final String PARTITION_NAME_MY_REGION = "my_region";
    private static final String PARTITION_NAME_MY_STOCK = "my_stock";
    private static final String PARTITION_NAME_OPEX = "opex";
    private static final String PARTITION_PATH_OPEX = "/mnt/opex";
    private static ArrayList<PackagePartitions.SystemPartition> sNotOverlaidPartitionList;
    private static int sProductOverlaid;
    private static final String SKU_PROPERTY = "ro.oplus.pipeline.region";
    private static final String SKU = SystemProperties.get(SKU_PROPERTY, "");
    private static final ArrayList<PackagePartitions.SystemPartition> CUSTOM_PARTITIONS = new ArrayList<>();
    private static final HashMap<String, File> MAP_FOR_CUSTOM_IMAGES = new LinkedHashMap();

    static {
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyCompanyDirectory(), 4, PARTITION_NAME_MY_COMPANY, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyCarrierDirectory(), 4, PARTITION_NAME_MY_CARRIER, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(new File(OplusEnvironment.getMyProductDirectory().getAbsolutePath() + File.separator + CUST + File.separator + SKU), 4, PARTITION_NAME_MY_PRODUCT + File.separator + CUST + File.separator + SKU, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyRegionDirectory(), 4, PARTITION_NAME_MY_REGION, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyPreloadDirectory(), 4, PARTITION_NAME_MY_PRELOAD, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyBigballDirectory(), 4, PARTITION_NAME_MY_BIGBALL, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyProductDirectory(), 4, PARTITION_NAME_MY_PRODUCT, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyStockDirectory(), 4, PARTITION_NAME_MY_STOCK, true, true));
        CUSTOM_PARTITIONS.add(PackagePartitions.getWrapper().newSystemPartitionInstance(OplusEnvironment.getMyEngineeringDirectory(), 4, PARTITION_NAME_MY_ENGINEERING, true, true));
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_COMPANY, OplusEnvironment.getMyCompanyDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_CARRIER, OplusEnvironment.getMyCarrierDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_BIGBALL, OplusEnvironment.getMyBigballDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_PRODUCT + File.separator + CUST + File.separator + SKU, new File(OplusEnvironment.getMyProductDirectory().getAbsolutePath() + File.separator + CUST + File.separator + SKU));
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_REGION, OplusEnvironment.getMyRegionDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_PRELOAD, OplusEnvironment.getMyPreloadDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_PRODUCT, OplusEnvironment.getMyProductDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_STOCK, OplusEnvironment.getMyStockDirectory());
        MAP_FOR_CUSTOM_IMAGES.put(PARTITION_NAME_MY_ENGINEERING, OplusEnvironment.getMyEngineeringDirectory());
        DIRS_SYSTEM_APK_WHEN_SIM_SWITCH = new ArrayList(Arrays.asList(OplusEnvironment.getMyCompanyDirectory().getAbsolutePath(), OplusEnvironment.getMyCarrierDirectory().getAbsolutePath(), OplusEnvironment.getMyBigballDirectory().getAbsolutePath(), OplusEnvironment.getMyRegionDirectory().getAbsolutePath(), OplusEnvironment.getMyPreloadDirectory().getAbsolutePath(), OplusEnvironment.getMyProductDirectory().getAbsolutePath(), OplusEnvironment.getMyStockDirectory().getAbsolutePath(), OplusEnvironment.getMyEngineeringDirectory().getAbsolutePath()));
        DIRS_NON_OVERLAIED_APPS_IN_CUSTOM_PARTITIONS = new ArrayList(Arrays.asList(OplusEnvironment.getMyCompanyDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyCarrierDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyBigballDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyRegionDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyPreloadDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyProductDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyStockDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME, OplusEnvironment.getMyEngineeringDirectory().getAbsolutePath() + NON_OVERLAIED_APPS_FOLDER_NAME));
        sProductOverlaid = 2;
        sNotOverlaidPartitionList = new ArrayList<>();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final PackagePartitionsExtImpl INSTANCE = new PackagePartitionsExtImpl();

        private LazyHolder() {
        }
    }

    private PackagePartitionsExtImpl() {
    }

    public static PackagePartitionsExtImpl getInstance(Object obj) {
        return LazyHolder.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        r13 = android.content.pm.PackagePartitionsExtImpl.MAP_FOR_CUSTOM_IMAGES.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r13.hasNext() == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r14 = r13.next();
        r15 = r14.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r12.contains(r15) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        r22 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        android.util.Log.i("PackagePartitionsExtImpl", r15 + " is not overlaid and scan as before");
        r17 = r14.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        r2 = android.content.pm.PackagePartitions.getWrapper().newSystemPartitionInstance(r17, 4, r15, true, true);
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
    
        r24.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        r3 = r16;
        r0 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fb, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ff, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0101, code lost:
    
        r5.addSuppressed(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0104, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        r16 = r3;
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ad, code lost:
    
        r22 = r0;
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ba, code lost:
    
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c4, code lost:
    
        r16 = r3;
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cd, code lost:
    
        r16 = 1;
        r5 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int productOverlaid(java.util.ArrayList<android.content.pm.PackagePartitions.SystemPartition> r24) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.pm.PackagePartitionsExtImpl.productOverlaid(java.util.ArrayList):int");
    }

    public <T> void adjustGetOrderedPartitions(Function<PackagePartitions.SystemPartition, T> producer, ArrayList<T> originList) {
        ArrayList<PackagePartitions.SystemPartition> simSwitchExtensionPartition = getExtensionSimSwitchPartiton();
        int n = simSwitchExtensionPartition.size();
        for (int i = 0; i < n; i++) {
            T v = producer.apply(simSwitchExtensionPartition.get(i));
            if (v != null) {
                originList.add(v);
            }
        }
        ArrayList<PackagePartitions.SystemPartition> nonOverlaidAppPartitions = getNonOverlaidAppsPartitons();
        int n2 = nonOverlaidAppPartitions.size();
        for (int i2 = 0; i2 < n2; i2++) {
            T v2 = producer.apply(nonOverlaidAppPartitions.get(i2));
            if (v2 != null) {
                originList.add(v2);
            }
        }
        if (!TextUtils.isEmpty(PARTITION_PATH_OPEX)) {
            File opexParentDir = new File(PARTITION_PATH_OPEX);
            File[] opexModuleDirs = opexParentDir.listFiles(new FilenameFilter() { // from class: android.content.pm.PackagePartitionsExtImpl$$ExternalSyntheticLambda0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    boolean isDirectory;
                    isDirectory = file.isDirectory();
                    return isDirectory;
                }
            });
            if (opexModuleDirs != null) {
                for (File perModule : opexModuleDirs) {
                    T v3 = producer.apply(PackagePartitions.getWrapper().newSystemPartitionInstance(perModule, 5, PARTITION_NAME_OPEX, true, true));
                    if (v3 != null) {
                        originList.add(v3);
                    }
                }
            }
        }
        if (sProductOverlaid == 2) {
            sProductOverlaid = productOverlaid(sNotOverlaidPartitionList);
        }
        if (sProductOverlaid == 1) {
            Log.i("PackagePartitionsExtImpl", "custom partititions are overlaid;skip parse custom images");
            int n3 = sNotOverlaidPartitionList.size();
            for (int i3 = 0; i3 < n3; i3++) {
                T v4 = producer.apply(sNotOverlaidPartitionList.get(i3));
                if (v4 != null) {
                    originList.add(v4);
                }
            }
            return;
        }
        int n4 = CUSTOM_PARTITIONS.size();
        for (int i4 = 0; i4 < n4; i4++) {
            T v5 = producer.apply(CUSTOM_PARTITIONS.get(i4));
            if (v5 != null) {
                originList.add(v5);
            }
        }
    }

    private static ArrayList<PackagePartitions.SystemPartition> getExtensionSimSwitchPartiton() {
        PackagePartitions.SystemPartition systemPartition;
        String cotaMountStatus;
        String apkScanSystem;
        String simSwitchFirstPublicName;
        String apkDir;
        String partitionName;
        String regionSwitchName;
        String simSwitchSsv;
        String simSwitchFirstPublicName2;
        String apkScanSystem2;
        String simSwitchFirstName;
        String simSwitchFirstName2;
        String simSwitchOptb;
        String simSwitchSsv2;
        ArrayList<PackagePartitions.SystemPartition> simSwitchPartiton = new ArrayList<>();
        PackagePartitions.SystemPartition systemPartition2 = null;
        String cotaMountStatus2 = OplusSystemProperties.get(OplusPropertyList.PROPETY_COTA_MOUNTED_STATE, "0");
        String simSwitchOpta = OplusSystemProperties.get(OplusPropertyList.PROPETY_SIM_SWITCH_APK_SCAN_SYSTEM, "false");
        int partitionScan = 4;
        if (simSwitchOpta.equals("true")) {
            partitionScan = 0;
            Log.d("PackagePartitionsExtImpl", " apkScanSystem is true ");
        }
        if (cotaMountStatus2.equals("1")) {
            File folder = new File(OplusEnvironment.getMyCarrierDirectory().getAbsolutePath());
            if (folder.exists() && folder.isDirectory() && folder.canRead()) {
                systemPartition2 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder, 4, PARTITION_NAME_MY_CARRIER, true, true);
                simSwitchPartiton.add(systemPartition2);
            }
        }
        String simSwitchFirstPublicName3 = OplusSystemProperties.get(OplusPropertyList.PROPETY_SIM_SWITCH_FIRST_PUBLIC, "");
        String simSwitchFirstName3 = OplusSystemProperties.get(OplusPropertyList.PROPETY_SIM_SWITCH_FIRST, "");
        String simSwitchCurrentName = OplusSystemProperties.get(OplusPropertyList.PROPETY_SIM_SWITCH_CURRENT, "");
        String simSwitchOpta2 = OplusSystemProperties.get(OplusPropertyList.PROPERTY_OPERATOR_SERVICE_OPTA, "default");
        String simSwitchOptb2 = OplusSystemProperties.get(OplusPropertyList.PROPERTY_OPERATOR_SERVICE_OPTB, "default");
        String simSwitchSsv3 = OplusSystemProperties.get(OplusPropertyList.PROPETY_SIM_SWITCH_SSV, "default");
        String regionSwitchName2 = OplusSystemProperties.get(OplusPropertyList.PROPETY_REGION_SWITCH_TARGET_COUNTRY, "");
        for (String apkDir2 : DIRS_SYSTEM_APK_WHEN_SIM_SWITCH) {
            String partitionName2 = getPartitionName(apkDir2);
            String simSwitchOpta3 = simSwitchOpta2;
            String simSwitchOptb3 = simSwitchOptb2;
            if (TextUtils.isEmpty(simSwitchFirstPublicName3)) {
                systemPartition = systemPartition2;
                cotaMountStatus = cotaMountStatus2;
                apkScanSystem = simSwitchOpta;
                simSwitchFirstPublicName = simSwitchFirstPublicName3;
                apkDir = apkDir2;
                partitionName = partitionName2;
                regionSwitchName = regionSwitchName2;
                simSwitchSsv = simSwitchSsv3;
                simSwitchFirstPublicName2 = "/apps_extension/";
                apkScanSystem2 = "SimSwitchFirstTime";
            } else {
                systemPartition = systemPartition2;
                cotaMountStatus = cotaMountStatus2;
                StringBuilder append = new StringBuilder().append(apkDir2).append("/apps_extension/").append(simSwitchFirstPublicName3);
                apkScanSystem = simSwitchOpta;
                String apkScanSystem3 = File.separator;
                File folder2 = new File(append.append(apkScanSystem3).append("SimSwitchFirstTime").toString());
                partitionName = partitionName2;
                if (!folder2.exists() || !folder2.isDirectory() || !folder2.canRead()) {
                    simSwitchFirstPublicName = simSwitchFirstPublicName3;
                    apkDir = apkDir2;
                    regionSwitchName = regionSwitchName2;
                    simSwitchSsv = simSwitchSsv3;
                    simSwitchFirstPublicName2 = "/apps_extension/";
                    apkScanSystem2 = "SimSwitchFirstTime";
                } else {
                    apkDir = apkDir2;
                    regionSwitchName = regionSwitchName2;
                    simSwitchSsv = simSwitchSsv3;
                    simSwitchFirstPublicName = simSwitchFirstPublicName3;
                    simSwitchFirstPublicName2 = "/apps_extension/";
                    apkScanSystem2 = "SimSwitchFirstTime";
                    PackagePartitions.SystemPartition systemPartition3 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder2, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition3);
                    Log.i("PackagePartitionsExtImpl", " SimSwitch first public dir " + folder2.getAbsolutePath());
                    systemPartition = systemPartition3;
                }
            }
            if (TextUtils.isEmpty(simSwitchFirstName3)) {
                simSwitchFirstName = simSwitchFirstName3;
                simSwitchFirstName2 = apkDir;
            } else {
                String apkDir3 = apkDir;
                File folder3 = new File(apkDir3 + simSwitchFirstPublicName2 + simSwitchFirstName3 + File.separator + apkScanSystem2);
                if (!folder3.exists() || !folder3.isDirectory() || !folder3.canRead()) {
                    simSwitchFirstName = simSwitchFirstName3;
                    simSwitchFirstName2 = apkDir3;
                } else {
                    simSwitchFirstName = simSwitchFirstName3;
                    simSwitchFirstName2 = apkDir3;
                    PackagePartitions.SystemPartition systemPartition4 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder3, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition4);
                    Log.i("PackagePartitionsExtImpl", " SimSwitch first dir " + folder3.getAbsolutePath());
                    systemPartition = systemPartition4;
                }
            }
            if (!TextUtils.isEmpty(simSwitchCurrentName)) {
                File folder4 = new File(simSwitchFirstName2 + simSwitchFirstPublicName2 + simSwitchCurrentName + File.separator + "SimSwitchCurrentTime");
                if (folder4.exists() && folder4.isDirectory() && folder4.canRead()) {
                    PackagePartitions.SystemPartition systemPartition5 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder4, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition5);
                    Log.i("PackagePartitionsExtImpl", " SimSwitch current dir " + folder4.getAbsolutePath());
                    systemPartition = systemPartition5;
                }
            }
            if (!TextUtils.isEmpty(regionSwitchName)) {
                File folder5 = new File(simSwitchFirstName2 + simSwitchFirstPublicName2 + regionSwitchName + File.separator + ACTION_REGION_SWITCH);
                if (folder5.exists() && folder5.isDirectory() && folder5.canRead()) {
                    PackagePartitions.SystemPartition systemPartition6 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder5, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition6);
                    Log.i("PackagePartitionsExtImpl", " regionSwitch dir " + folder5.getAbsolutePath());
                    systemPartition = systemPartition6;
                }
            } else {
                Log.i("PackagePartitionsExtImpl", "no regionSwitch dir in " + partitionName);
            }
            if ("default".equals(simSwitchOpta3)) {
                simSwitchOptb = simSwitchOptb3;
            } else if (!"default".equals(simSwitchOptb3)) {
                String simSwitchCarrier = simSwitchOpta3 + "_" + simSwitchOptb3;
                File folder6 = new File(simSwitchFirstName2 + simSwitchFirstPublicName2 + simSwitchCarrier);
                if (folder6.exists() && folder6.isDirectory() && folder6.canRead()) {
                    simSwitchOptb = simSwitchOptb3;
                    PackagePartitions.SystemPartition systemPartition7 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder6, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition7);
                    Log.i("PackagePartitionsExtImpl", " old ssv dir " + folder6.getAbsolutePath());
                    systemPartition = systemPartition7;
                } else {
                    simSwitchOptb = simSwitchOptb3;
                }
                simSwitchSsv2 = simSwitchSsv;
                regionSwitchName2 = regionSwitchName;
                simSwitchOpta2 = simSwitchOpta3;
                systemPartition2 = systemPartition;
                simSwitchSsv3 = simSwitchSsv2;
                cotaMountStatus2 = cotaMountStatus;
                simSwitchOpta = apkScanSystem;
                simSwitchFirstName3 = simSwitchFirstName;
                simSwitchOptb2 = simSwitchOptb;
                simSwitchFirstPublicName3 = simSwitchFirstPublicName;
            } else {
                simSwitchOptb = simSwitchOptb3;
            }
            String simSwitchSsv4 = simSwitchSsv;
            if ("default".equals(simSwitchSsv4)) {
                simSwitchSsv2 = simSwitchSsv4;
            } else {
                File folder7 = new File(simSwitchFirstName2 + simSwitchFirstPublicName2 + simSwitchSsv4);
                if (!folder7.exists() || !folder7.isDirectory() || !folder7.canRead()) {
                    simSwitchSsv2 = simSwitchSsv4;
                } else {
                    simSwitchSsv2 = simSwitchSsv4;
                    PackagePartitions.SystemPartition systemPartition8 = PackagePartitions.getWrapper().newSystemPartitionInstance(folder7, partitionScan, partitionName, true, true);
                    simSwitchPartiton.add(systemPartition8);
                    Log.i("PackagePartitionsExtImpl", " ssv dir " + folder7.getAbsolutePath());
                    systemPartition = systemPartition8;
                }
            }
            regionSwitchName2 = regionSwitchName;
            simSwitchOpta2 = simSwitchOpta3;
            systemPartition2 = systemPartition;
            simSwitchSsv3 = simSwitchSsv2;
            cotaMountStatus2 = cotaMountStatus;
            simSwitchOpta = apkScanSystem;
            simSwitchFirstName3 = simSwitchFirstName;
            simSwitchOptb2 = simSwitchOptb;
            simSwitchFirstPublicName3 = simSwitchFirstPublicName;
        }
        return simSwitchPartiton;
    }

    public static List<String> getExtensionSimSwitchDirs(String action, String carrierName) {
        List<String> outApkPath = new ArrayList<>();
        if (action.equals(ACTION_COTA_MOUNTED)) {
            String cotaMountStatus = OplusSystemProperties.get(OplusPropertyList.PROPETY_COTA_MOUNTED_STATE, "0");
            if (cotaMountStatus.equals("1")) {
                outApkPath.add(OplusEnvironment.getMyCarrierDirectory().getAbsolutePath());
            }
        } else if (action.equals(ACTION_SIM_SWITCH_FIRST)) {
            for (String apkDir : DIRS_SYSTEM_APK_WHEN_SIM_SWITCH) {
                String simSwitchDir = apkDir + "/apps_extension/" + carrierName + File.separator + "SimSwitchFirstTime";
                File folder = new File(simSwitchDir);
                if (folder.exists() && folder.isDirectory() && folder.canRead()) {
                    outApkPath.add(simSwitchDir);
                    Log.i("PackagePartitionsExtImpl", " getExtensionSimSwitchDirs first dir " + folder.getAbsolutePath());
                }
            }
        } else if (action.equals(ACTION_SIM_SWITCH_CURRENT)) {
            for (String apkDir2 : DIRS_SYSTEM_APK_WHEN_SIM_SWITCH) {
                String simSwitchDir2 = apkDir2 + "/apps_extension/" + carrierName + File.separator + "SimSwitchCurrentTime";
                File folder2 = new File(simSwitchDir2);
                if (folder2.exists() && folder2.isDirectory() && folder2.canRead()) {
                    outApkPath.add(simSwitchDir2);
                    Log.i("PackagePartitionsExtImpl", " getExtensionSimSwitchDirs current dir " + folder2.getAbsolutePath());
                }
            }
        } else if (action.equals(ACTION_SIM_SWITCH_SSV)) {
            for (String apkDir3 : DIRS_SYSTEM_APK_WHEN_SIM_SWITCH) {
                String simSwitchDir3 = apkDir3 + "/apps_extension/" + carrierName;
                File folder3 = new File(simSwitchDir3);
                if (folder3.exists() && folder3.isDirectory() && folder3.canRead()) {
                    outApkPath.add(simSwitchDir3);
                    Log.i("PackagePartitionsExtImpl", " getExtensionSimSwitchDirs ssv dir " + folder3.getAbsolutePath());
                }
            }
        } else if (action.equals(ACTION_REGION_SWITCH)) {
            for (String apkDir4 : DIRS_SYSTEM_APK_WHEN_SIM_SWITCH) {
                String regionSwitchDir = apkDir4 + "/apps_extension/" + carrierName + File.separator + ACTION_REGION_SWITCH;
                File folder4 = new File(regionSwitchDir);
                if (folder4.exists() && folder4.isDirectory() && folder4.canRead()) {
                    outApkPath.add(regionSwitchDir);
                    Log.i("PackagePartitionsExtImpl", " getExtensionSimSwitchDirs regionSwitch dir " + folder4.getAbsolutePath());
                }
            }
        }
        return outApkPath;
    }

    private static ArrayList<PackagePartitions.SystemPartition> getNonOverlaidAppsPartitons() {
        ArrayList<PackagePartitions.SystemPartition> nonOverlaidAppsPartitons = new ArrayList<>();
        for (String apkDir : DIRS_NON_OVERLAIED_APPS_IN_CUSTOM_PARTITIONS) {
            File folder = new File(apkDir);
            if (folder.exists() && folder.isDirectory() && folder.canRead()) {
                String partitionName = getPartitionName(apkDir);
                PackagePartitions.SystemPartition systemPartition = PackagePartitions.getWrapper().newSystemPartitionInstance(folder, 4, partitionName, true, true);
                nonOverlaidAppsPartitons.add(systemPartition);
                Log.i("PackagePartitionsExtImpl", " non overlaied app dir " + folder.getAbsolutePath() + ", partitionName " + partitionName);
            }
        }
        return nonOverlaidAppsPartitons;
    }

    private static String getPartitionName(String apkDir) {
        String partitionName = "default";
        for (Map.Entry<String, File> entry : MAP_FOR_CUSTOM_IMAGES.entrySet()) {
            String partitionName2 = entry.getKey();
            partitionName = partitionName2;
            if (apkDir.contains(partitionName)) {
                break;
            }
        }
        return partitionName;
    }
}
