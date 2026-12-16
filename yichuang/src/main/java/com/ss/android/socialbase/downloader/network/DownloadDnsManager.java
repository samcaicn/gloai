package com.ss.android.socialbase.downloader.network;

import android.os.Handler;
import com.ss.android.socialbase.downloader.network.connectionpool.DownloadPreconnecter;
import com.ss.android.socialbase.downloader.thread.DownloadWatchDog;
import com.ss.android.socialbase.downloader.utils.LruCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.InetAddress;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadDnsManager {
    private final LruCache<String, DnsRecord> cache;
    private final Handler cpuHandler;
    private final Handler networkHandler;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface Callback {
        void onDnsResolved(String str, List<InetAddress> list);
    }

    static /* synthetic */ void access$200(DownloadDnsManager downloadDnsManager, String str, Callback callback, long j) {
        downloadDnsManager.resolveDns(str, (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"), j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Holder {
        private static final DownloadDnsManager INSTANCE = new DownloadDnsManager();

        private Holder() {
        }
    }

    private DownloadDnsManager() {
        this.cache = new LruCache<>(4, 16, false);
        this.networkHandler = new Handler(DownloadPreconnecter.getLooper());
        this.cpuHandler = new Handler(DownloadWatchDog.getThreadLooper());
    }

    public static DownloadDnsManager getInstance() {
        return Holder.INSTANCE;
    }

    public void resolveDnsAsync(String str, Callback callback, long j) {
        this.networkHandler.post(new Runnable(this, str, (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"), j) { // from class: com.ss.android.socialbase.downloader.network.DownloadDnsManager.1
            final /* synthetic */ DownloadDnsManager this$0;
            final /* synthetic */ Callback val$cb;
            final /* synthetic */ long val$timeout;
            final /* synthetic */ String val$url;

            {
                Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(r5, Callback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$cb = callback2;
                this.val$timeout = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                DownloadDnsManager.access$200(this.this$0, this.val$url, this.val$cb, this.val$timeout);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        r10 = r2.value;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #2 {all -> 0x00a7, blocks: (B:3:0x000a, B:4:0x0014, B:9:0x0028, B:12:0x0046, B:16:0x004c, B:18:0x0064, B:24:0x0070, B:26:0x0075, B:29:0x008a, B:32:0x0091, B:33:0x0099, B:35:0x00a0, B:39:0x0097, B:40:0x007b, B:45:0x0085, B:49:0x00a6, B:42:0x007f, B:6:0x0015, B:7:0x0025, B:21:0x006a), top: B:2:0x000a, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void resolveDns(java.lang.String r8, com.ss.android.socialbase.downloader.network.DownloadDnsManager.Callback r9, long r10) {
        /*
            r7 = this;
            java.lang.Class<com.ss.android.socialbase.downloader.network.DownloadDnsManager$Callback> r0 = com.ss.android.socialbase.downloader.network.DownloadDnsManager.Callback.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            com.ss.android.socialbase.downloader.network.DownloadDnsManager$Callback r9 = (com.ss.android.socialbase.downloader.network.DownloadDnsManager.Callback) r9
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = r0.getHost()     // Catch: java.lang.Throwable -> La7
            com.ss.android.socialbase.downloader.utils.LruCache<java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord> r1 = r7.cache     // Catch: java.lang.Throwable -> La7
            monitor-enter(r1)     // Catch: java.lang.Throwable -> La7
            com.ss.android.socialbase.downloader.utils.LruCache<java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord> r2 = r7.cache     // Catch: java.lang.Throwable -> La4
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> La4
            java.lang.Class<com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord> r3 = com.ss.android.socialbase.downloader.network.DownloadDnsManager.DnsRecord.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)     // Catch: java.lang.Throwable -> La4
            com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord r2 = (com.ss.android.socialbase.downloader.network.DownloadDnsManager.DnsRecord) r2     // Catch: java.lang.Throwable -> La4
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La4
            if (r2 == 0) goto L4c
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()     // Catch: java.lang.Throwable -> La7
            java.lang.String r3 = "dns_expire_min"
            r4 = 10
            int r1 = r1.optInt(r3, r4)     // Catch: java.lang.Throwable -> La7
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La7
            long r5 = r2.timestamp     // Catch: java.lang.Throwable -> La7
            long r3 = r3 - r5
            int r1 = r1 * 60
            int r1 = r1 * 1000
            long r5 = (long) r1     // Catch: java.lang.Throwable -> La7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L4c
            if (r9 == 0) goto L4b
            java.util.List<java.net.InetAddress> r10 = r2.value     // Catch: java.lang.Throwable -> La7
            r9.onDnsResolved(r8, r10)     // Catch: java.lang.Throwable -> La7
        L4b:
            return
        L4c:
            com.ss.android.socialbase.downloader.network.DownloadDnsManager$2 r1 = new com.ss.android.socialbase.downloader.network.DownloadDnsManager$2     // Catch: java.lang.Throwable -> La7
            r1.<init>(r7, r9, r8, r2)     // Catch: java.lang.Throwable -> La7
            android.os.Handler r3 = r7.cpuHandler     // Catch: java.lang.Throwable -> La7
            r3.postDelayed(r1, r10)     // Catch: java.lang.Throwable -> La7
            r10 = 0
            com.ss.android.socialbase.downloader.setting.DownloadSetting r11 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()     // Catch: java.lang.Throwable -> La7
            java.lang.String r3 = "use_host_dns"
            r4 = 1
            int r11 = r11.optInt(r3, r4)     // Catch: java.lang.Throwable -> La7
            if (r11 != r4) goto L73
            com.ss.android.socialbase.downloader.network.IDownloadDns r11 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDownloadDns()     // Catch: java.lang.Throwable -> La7
            if (r11 == 0) goto L73
            java.util.List r10 = r11.lookup(r0)     // Catch: java.lang.Throwable -> L6f
            goto L73
        L6f:
            r11 = move-exception
            r11.printStackTrace()     // Catch: java.lang.Throwable -> La7
        L73:
            if (r10 == 0) goto L7b
            boolean r11 = r10.isEmpty()     // Catch: java.lang.Throwable -> La7
            if (r11 == 0) goto L88
        L7b:
            com.ss.android.socialbase.downloader.network.IDownloadDns r11 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDefaultDownloadDns()     // Catch: java.lang.Throwable -> La7
            java.util.List r10 = r11.lookup(r0)     // Catch: java.lang.Throwable -> L84
            goto L88
        L84:
            r11 = move-exception
            r11.printStackTrace()     // Catch: java.lang.Throwable -> La7
        L88:
            if (r10 == 0) goto L95
            boolean r11 = r10.isEmpty()     // Catch: java.lang.Throwable -> La7
            if (r11 == 0) goto L91
            goto L95
        L91:
            r7.updateIpAddressToCache(r0, r10)     // Catch: java.lang.Throwable -> La7
            goto L99
        L95:
            if (r2 == 0) goto L99
            java.util.List<java.net.InetAddress> r10 = r2.value     // Catch: java.lang.Throwable -> La7
        L99:
            android.os.Handler r11 = r7.cpuHandler     // Catch: java.lang.Throwable -> La7
            r11.removeCallbacks(r1)     // Catch: java.lang.Throwable -> La7
            if (r9 == 0) goto Lab
            r9.onDnsResolved(r8, r10)     // Catch: java.lang.Throwable -> La7
            goto Lab
        La4:
            r8 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La4
            throw r8     // Catch: java.lang.Throwable -> La7
        La7:
            r8 = move-exception
            r8.printStackTrace()
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.network.DownloadDnsManager.resolveDns(java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$Callback, long):void");
    }

    private void updateIpAddressToCache(String str, List<InetAddress> list) {
        List<InetAddress> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        synchronized (this.cache) {
            DnsRecord dnsRecord = (DnsRecord) ZeusTransformUtils.preCheckCast(this.cache.get(str), DnsRecord.class, "com.byted.broadcast.lite");
            if (dnsRecord == null) {
                dnsRecord = new DnsRecord();
                this.cache.put(str, dnsRecord);
            }
            dnsRecord.value = list2;
            dnsRecord.timestamp = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class DnsRecord {
        long timestamp;
        List<InetAddress> value;

        private DnsRecord() {
        }
    }
}
