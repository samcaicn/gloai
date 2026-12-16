package android.os;

import android.content.pm.ApplicationInfo;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import android.provider.DeviceConfig;
import android.telecom.TelecomManager;
import android.telephony.SmsManager;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.util.TimingsTraceLog;
import com.android.internal.os.IZygoteConfigSocExt;
import com.android.internal.os.Zygote;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class ZygoteProcess {
    private static final int APPLICATION_ZYGOTE_PRELOAD_TIMEOUT_MS = 20000;
    private static final String LOG_TAG = "ZygoteProcess";
    private static final String PROPERTY_TANGO_START = "persist.sys.tango_zygote32.start";
    private static final int ZYGOTE_CONNECT_RETRY_DELAY_MS = 50;
    private static final int ZYGOTE_CONNECT_TIMEOUT_MS = 60000;
    private static final String ZYGOTE_OCOMP_SUPPORT_ABI = "arm64-v8a";
    static final int ZYGOTE_RETRY_MILLIS = 500;
    private List<String> mApiDenylistExemptions;
    private int mHiddenApiAccessLogSampleRate;
    private int mHiddenApiAccessStatslogSampleRate;
    private boolean mIsFirstPropCheck;
    private long mLastPropCheckTimestamp;
    private final Object mLock;
    private boolean mUsapPoolEnabled;
    private final LocalSocketAddress mUsapPoolOcompSocketAddress;
    private final LocalSocketAddress mUsapPoolSecondarySocketAddress;
    private final LocalSocketAddress mUsapPoolSocketAddress;
    private final boolean mUsapPoolSupported;
    private final LocalSocketAddress mUsapPoolTertiarySocketAddress;
    private final LocalSocketAddress mZygoteOcompSocketAddress;
    private final IZygoteProcessExt mZygoteProcessExt;
    private final LocalSocketAddress mZygoteSecondarySocketAddress;
    private final LocalSocketAddress mZygoteSocketAddress;
    private final LocalSocketAddress mZygoteTertiarySocketAddress;
    private ZygoteState ocompZygoteState;
    private ZygoteState primaryZygoteState;
    private ZygoteState secondaryZygoteState;
    private ZygoteState tertiaryZygoteState;
    private static final String PROP_OCOMPILER_DEBUG = "persist.oplus.ocompiler.debug";
    private static final boolean DEBUG_OCOMPILER = SystemProperties.getBoolean(PROP_OCOMPILER_DEBUG, false);
    private static final String[] INVALID_USAP_FLAGS = {"--query-abi-list", "--get-pid", "--preload-default", "--preload-package", "--preload-app", "--start-child-zygote", "--set-api-denylist-exemptions", "--hidden-api-log-sampling-rate", "--hidden-api-statslog-sampling-rate", "--invoke-with"};

    public ZygoteProcess() {
        this.mZygoteProcessExt = (IZygoteProcessExt) ZygoteProcessExtPlugin.constructor.newInstance();
        this.mLock = new Object();
        this.mApiDenylistExemptions = Collections.emptyList();
        this.mUsapPoolEnabled = false;
        this.mIsFirstPropCheck = true;
        this.mLastPropCheckTimestamp = 0L;
        this.mZygoteSocketAddress = new LocalSocketAddress("zygote", LocalSocketAddress.Namespace.RESERVED);
        this.mZygoteSecondarySocketAddress = new LocalSocketAddress("zygote_secondary", LocalSocketAddress.Namespace.RESERVED);
        this.mUsapPoolSocketAddress = new LocalSocketAddress("usap_pool_primary", LocalSocketAddress.Namespace.RESERVED);
        this.mUsapPoolSecondarySocketAddress = new LocalSocketAddress("usap_pool_secondary", LocalSocketAddress.Namespace.RESERVED);
        this.mZygoteProcessExt.setBase(this);
        if (this.mZygoteProcessExt.isZygoteOcompEnable()) {
            this.mZygoteOcompSocketAddress = new LocalSocketAddress("zygote_ocomp", LocalSocketAddress.Namespace.RESERVED);
            this.mUsapPoolOcompSocketAddress = new LocalSocketAddress("usap_pool_ocomp", LocalSocketAddress.Namespace.RESERVED);
        } else {
            this.mZygoteOcompSocketAddress = null;
            this.mUsapPoolOcompSocketAddress = null;
        }
        if (SystemProperties.getInt("ro.vendor.mtk.app32_boost_support", 0) > 0) {
            this.mZygoteTertiarySocketAddress = new LocalSocketAddress("zygote_tertiary", LocalSocketAddress.Namespace.RESERVED);
            this.mUsapPoolTertiarySocketAddress = new LocalSocketAddress("usap_pool_tertiary", LocalSocketAddress.Namespace.RESERVED);
        } else {
            this.mZygoteTertiarySocketAddress = null;
            this.mUsapPoolTertiarySocketAddress = null;
        }
        this.mUsapPoolSupported = true;
    }

    public ZygoteProcess(LocalSocketAddress primarySocketAddress, LocalSocketAddress secondarySocketAddress) {
        this.mZygoteProcessExt = (IZygoteProcessExt) ZygoteProcessExtPlugin.constructor.newInstance();
        this.mLock = new Object();
        this.mApiDenylistExemptions = Collections.emptyList();
        this.mUsapPoolEnabled = false;
        this.mIsFirstPropCheck = true;
        this.mLastPropCheckTimestamp = 0L;
        this.mZygoteSocketAddress = primarySocketAddress;
        this.mZygoteSecondarySocketAddress = secondarySocketAddress;
        this.mUsapPoolSocketAddress = null;
        this.mUsapPoolSecondarySocketAddress = null;
        this.mUsapPoolSupported = false;
        this.mZygoteOcompSocketAddress = null;
        this.mUsapPoolOcompSocketAddress = null;
        this.mZygoteTertiarySocketAddress = null;
        this.mUsapPoolTertiarySocketAddress = null;
    }

    public LocalSocketAddress getPrimarySocketAddress() {
        return this.mZygoteSocketAddress;
    }

    public IZygoteProcessExt getZygoteProcessExt() {
        return this.mZygoteProcessExt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static class ZygoteState implements AutoCloseable {
        private final List<String> mAbiList;
        private boolean mClosed;
        final LocalSocketAddress mUsapSocketAddress;
        final DataInputStream mZygoteInputStream;
        final BufferedWriter mZygoteOutputWriter;
        private final LocalSocket mZygoteSessionSocket;
        final LocalSocketAddress mZygoteSocketAddress;

        private ZygoteState(LocalSocketAddress zygoteSocketAddress, LocalSocketAddress usapSocketAddress, LocalSocket zygoteSessionSocket, DataInputStream zygoteInputStream, BufferedWriter zygoteOutputWriter, List<String> abiList) {
            this.mZygoteSocketAddress = zygoteSocketAddress;
            this.mUsapSocketAddress = usapSocketAddress;
            this.mZygoteSessionSocket = zygoteSessionSocket;
            this.mZygoteInputStream = zygoteInputStream;
            this.mZygoteOutputWriter = zygoteOutputWriter;
            this.mAbiList = abiList;
        }

        static ZygoteState connect(LocalSocketAddress zygoteSocketAddress, LocalSocketAddress usapSocketAddress) throws IOException {
            LocalSocket zygoteSessionSocket = new LocalSocket();
            if (zygoteSocketAddress == null) {
                throw new IllegalArgumentException("zygoteSocketAddress can't be null");
            }
            try {
                zygoteSessionSocket.connect(zygoteSocketAddress);
                DataInputStream zygoteInputStream = new DataInputStream(zygoteSessionSocket.getInputStream());
                BufferedWriter zygoteOutputWriter = new BufferedWriter(new OutputStreamWriter(zygoteSessionSocket.getOutputStream()), 256);
                return new ZygoteState(zygoteSocketAddress, usapSocketAddress, zygoteSessionSocket, zygoteInputStream, zygoteOutputWriter, ZygoteProcess.getAbiList(zygoteOutputWriter, zygoteInputStream));
            } catch (IOException ex) {
                try {
                    zygoteSessionSocket.close();
                } catch (IOException e) {
                }
                throw ex;
            }
        }

        LocalSocket getUsapSessionSocket() throws IOException {
            LocalSocket usapSessionSocket = new LocalSocket();
            usapSessionSocket.connect(this.mUsapSocketAddress);
            return usapSessionSocket;
        }

        boolean matches(String abi) {
            return this.mAbiList.contains(abi);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            try {
                this.mZygoteSessionSocket.close();
            } catch (IOException ex) {
                Log.e(ZygoteProcess.LOG_TAG, "I/O exception on routine close", ex);
            }
            this.mClosed = true;
        }

        boolean isClosed() {
            return this.mClosed;
        }
    }

    public final Process.ProcessStartResult start(String processClass, String niceName, int uid, int gid, int[] gids, int runtimeFlags, int mountExternal, int targetSdkVersion, String seInfo, String abi, String instructionSet, String appDataDir, String invokeWith, String packageName, int zygotePolicyFlags, boolean isTopApp, long[] disabledCompatChanges, Map<String, Pair<String, Long>> pkgDataInfoMap, Map<String, Pair<String, Long>> allowlistedDataInfoList, boolean bindMountAppsData, boolean bindMountAppStorageDirs, boolean bindOverrideSysprops, String[] zygoteArgs) {
        if (fetchUsapPoolEnabledPropWithMinInterval()) {
            informZygotesOfUsapPoolStatus();
        }
        try {
            return startViaZygote(processClass, niceName, uid, gid, gids, runtimeFlags, mountExternal, targetSdkVersion, seInfo, abi, instructionSet, appDataDir, invokeWith, false, packageName, zygotePolicyFlags, isTopApp, disabledCompatChanges, pkgDataInfoMap, allowlistedDataInfoList, bindMountAppsData, bindMountAppStorageDirs, bindOverrideSysprops, zygoteArgs);
        } catch (ZygoteStartFailedEx ex) {
            Log.e(LOG_TAG, "Starting VM process through Zygote failed");
            throw new RuntimeException("Starting VM process through Zygote failed", ex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> getAbiList(BufferedWriter writer, DataInputStream inputStream) throws IOException {
        writer.write("1");
        writer.newLine();
        writer.write("--query-abi-list");
        writer.newLine();
        writer.flush();
        int numBytes = inputStream.readInt();
        byte[] bytes = new byte[numBytes];
        inputStream.readFully(bytes);
        String rawList = new String(bytes, StandardCharsets.US_ASCII);
        return Arrays.asList(rawList.split(SmsManager.REGEX_PREFIX_DELIMITER));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (r1 == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Process.ProcessStartResult zygoteSendArgsAndGetResult(android.os.ZygoteProcess.ZygoteState r6, int r7, java.util.ArrayList<java.lang.String> r8) throws android.os.ZygoteStartFailedEx {
        /*
            r5 = this;
            java.util.Iterator r0 = r8.iterator()
        L4:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L40
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r3 = 10
            int r3 = r1.indexOf(r3)
            if (r3 >= 0) goto L38
            r3 = 13
            int r3 = r1.indexOf(r3)
            if (r3 >= 0) goto L30
            int r2 = r1.indexOf(r2)
            if (r2 >= 0) goto L28
            goto L4
        L28:
            android.os.ZygoteStartFailedEx r0 = new android.os.ZygoteStartFailedEx
            java.lang.String r2 = "Embedded nulls not allowed"
            r0.<init>(r2)
            throw r0
        L30:
            android.os.ZygoteStartFailedEx r0 = new android.os.ZygoteStartFailedEx
            java.lang.String r2 = "Embedded carriage returns not allowed"
            r0.<init>(r2)
            throw r0
        L38:
            android.os.ZygoteStartFailedEx r0 = new android.os.ZygoteStartFailedEx
            java.lang.String r2 = "Embedded newlines not allowed"
            r0.<init>(r2)
            throw r0
        L40:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r8.size()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\n"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r3 = java.lang.String.join(r1, r8)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r1 = r5.shouldAttemptUsapLaunch(r7, r8)
            if (r1 == 0) goto Lc1
            android.net.LocalSocketAddress r1 = r5.mZygoteTertiarySocketAddress
            r3 = 1
            if (r1 != 0) goto L76
            android.net.LocalSocketAddress r1 = r6.mZygoteSocketAddress
            android.net.LocalSocketAddress r4 = r5.mZygoteSecondarySocketAddress
            if (r1 != r4) goto L7d
            r2 = r3
            goto L7d
        L76:
            android.net.LocalSocketAddress r1 = r6.mZygoteSocketAddress
            android.net.LocalSocketAddress r4 = r5.mZygoteTertiarySocketAddress
            if (r1 != r4) goto L7d
            r2 = r3
        L7d:
            r1 = r2
            int r2 = android.os.Build.MTK_64BIT_ONLY_HBT_SUPPORT
            if (r2 <= 0) goto L95
            java.lang.Class<com.android.internal.os.IZygoteConfigSocExt> r2 = com.android.internal.os.IZygoteConfigSocExt.class
            system.ext.loader.core.ExtLoader$ExtBuilder r2 = system.ext.loader.core.ExtLoader.type(r2)
            java.lang.Object r2 = r2.create()
            com.android.internal.os.IZygoteConfigSocExt r2 = (com.android.internal.os.IZygoteConfigSocExt) r2
            boolean r2 = r2.shouldAllowUSAP()
            if (r2 == 0) goto L9d
            goto L9f
        L95:
            android.os.IZygoteProcessExt r2 = r5.mZygoteProcessExt
            boolean r2 = r2.shouldAllowUSAP()
            if (r2 != 0) goto L9f
        L9d:
            if (r1 != 0) goto Lc1
        L9f:
            android.os.Process$ProcessStartResult r2 = r5.attemptUsapSendArgsAndGetResult(r6, r0)     // Catch: java.io.IOException -> La4
            return r2
        La4:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "IO Exception while communicating with USAP pool - "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r2.getMessage()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ZygoteProcess"
            android.util.Log.e(r4, r3)
        Lc1:
            android.os.Process$ProcessStartResult r1 = r5.attemptZygoteSendArgsAndGetResult(r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.ZygoteProcess.zygoteSendArgsAndGetResult(android.os.ZygoteProcess$ZygoteState, int, java.util.ArrayList):android.os.Process$ProcessStartResult");
    }

    private Process.ProcessStartResult attemptZygoteSendArgsAndGetResult(ZygoteState zygoteState, String msgStr) throws ZygoteStartFailedEx {
        try {
            BufferedWriter zygoteWriter = zygoteState.mZygoteOutputWriter;
            DataInputStream zygoteInputStream = zygoteState.mZygoteInputStream;
            zygoteWriter.write(msgStr);
            zygoteWriter.flush();
            Process.ProcessStartResult result = new Process.ProcessStartResult();
            result.pid = zygoteInputStream.readInt();
            result.usingWrapper = zygoteInputStream.readBoolean();
            if (result.pid < 0) {
                throw new ZygoteStartFailedEx("fork() failed");
            }
            return result;
        } catch (IOException ex) {
            zygoteState.close();
            Log.e(LOG_TAG, "IO Exception while communicating with Zygote - " + ex.toString());
            throw new ZygoteStartFailedEx(ex);
        }
    }

    private Process.ProcessStartResult attemptUsapSendArgsAndGetResult(ZygoteState zygoteState, String msgStr) throws ZygoteStartFailedEx, IOException {
        LocalSocket usapSessionSocket = zygoteState.getUsapSessionSocket();
        try {
            BufferedWriter usapWriter = new BufferedWriter(new OutputStreamWriter(usapSessionSocket.getOutputStream()), 256);
            DataInputStream usapReader = new DataInputStream(usapSessionSocket.getInputStream());
            usapWriter.write(msgStr);
            usapWriter.flush();
            Process.ProcessStartResult result = new Process.ProcessStartResult();
            result.pid = usapReader.readInt();
            result.usingWrapper = false;
            if (result.pid < 0) {
                throw new ZygoteStartFailedEx("USAP specialization failed");
            }
            if (usapSessionSocket != null) {
                usapSessionSocket.close();
            }
            return result;
        } catch (Throwable th) {
            if (usapSessionSocket != null) {
                try {
                    usapSessionSocket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private boolean shouldAttemptUsapLaunch(int zygotePolicyFlags, ArrayList<String> args) {
        return this.mUsapPoolSupported && this.mUsapPoolEnabled && policySpecifiesUsapPoolLaunch(zygotePolicyFlags) && commandSupportedByUsap(args);
    }

    private static boolean policySpecifiesUsapPoolLaunch(int zygotePolicyFlags) {
        return (zygotePolicyFlags & 5) == 1;
    }

    private static boolean commandSupportedByUsap(ArrayList<String> args) {
        Iterator<String> it = args.iterator();
        while (it.hasNext()) {
            String flag = it.next();
            for (String badFlag : INVALID_USAP_FLAGS) {
                if (flag.startsWith(badFlag)) {
                    return false;
                }
            }
            if (flag.startsWith("--nice-name=") && Zygote.getWrapProperty(flag.substring(12)) != null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x031a, code lost:
    
        if (r18.mZygoteProcessExt.shouldAttemptApp32Boost(r34, r24) != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Process.ProcessStartResult startViaZygote(java.lang.String r19, java.lang.String r20, int r21, int r22, int[] r23, int r24, int r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, boolean r32, java.lang.String r33, int r34, boolean r35, long[] r36, java.util.Map<java.lang.String, android.util.Pair<java.lang.String, java.lang.Long>> r37, java.util.Map<java.lang.String, android.util.Pair<java.lang.String, java.lang.Long>> r38, boolean r39, boolean r40, boolean r41, java.lang.String[] r42) throws android.os.ZygoteStartFailedEx {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.ZygoteProcess.startViaZygote(java.lang.String, java.lang.String, int, int, int[], int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, boolean, long[], java.util.Map, java.util.Map, boolean, boolean, boolean, java.lang.String[]):android.os.Process$ProcessStartResult");
    }

    private boolean fetchUsapPoolEnabledProp() {
        boolean origVal = this.mUsapPoolEnabled;
        this.mUsapPoolEnabled = SystemProperties.getBoolean("sys.usap.enable", false);
        boolean valueChanged = origVal != this.mUsapPoolEnabled;
        if (valueChanged) {
            Log.i(LOG_TAG, "usapPoolEnabled = " + this.mUsapPoolEnabled);
        }
        return valueChanged;
    }

    private boolean fetchUsapPoolEnabledPropWithMinInterval() {
        if (!this.mUsapPoolSupported) {
            return false;
        }
        long currentTimestamp = SystemClock.elapsedRealtime();
        if (!this.mIsFirstPropCheck && currentTimestamp - this.mLastPropCheckTimestamp < TelecomManager.SHORT_CALL_TIME_MS) {
            return false;
        }
        this.mIsFirstPropCheck = false;
        this.mLastPropCheckTimestamp = currentTimestamp;
        return fetchUsapPoolEnabledProp();
    }

    public void close() {
        if (this.primaryZygoteState != null) {
            this.primaryZygoteState.close();
        }
        if (this.secondaryZygoteState != null) {
            this.secondaryZygoteState.close();
        }
        if (this.tertiaryZygoteState != null) {
            this.tertiaryZygoteState.close();
        }
    }

    public void establishZygoteConnectionForAbi(String abi) {
        try {
            synchronized (this.mLock) {
                openZygoteSocketIfNeeded(abi);
            }
        } catch (ZygoteStartFailedEx ex) {
            throw new RuntimeException("Unable to connect to zygote for abi: " + abi, ex);
        }
    }

    public int getZygotePid(String abi) {
        int parseInt;
        try {
            synchronized (this.mLock) {
                ZygoteState state = openZygoteSocketIfNeeded(abi);
                state.mZygoteOutputWriter.write("1");
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.write("--get-pid");
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.flush();
                int numBytes = state.mZygoteInputStream.readInt();
                byte[] bytes = new byte[numBytes];
                state.mZygoteInputStream.readFully(bytes);
                parseInt = Integer.parseInt(new String(bytes, StandardCharsets.US_ASCII));
            }
            return parseInt;
        } catch (Exception ex) {
            throw new RuntimeException("Failure retrieving pid", ex);
        }
    }

    public void bootCompleted() {
        if (((IZygoteConfigSocExt) ExtLoader.type(IZygoteConfigSocExt.class).create()).isApp32BoostEnabled()) {
            bootCompletedForTertiaryZygote();
        }
        if (Build.SUPPORTED_32_BIT_ABIS.length > 0 && !Build.MTK_HBT_ON_64BIT_ONLY_CHIP && !Build.QCOM_TANGO_ON_64BIT_ONLY_CHIP && !Build.OPLUS_OTRANSLATOR_64BIT_ONLY_CHIP) {
            bootCompleted(Build.SUPPORTED_32_BIT_ABIS[0]);
        }
        if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
            bootCompleted(Build.SUPPORTED_64_BIT_ABIS[0]);
        }
    }

    private void bootCompleted(String abi) {
        try {
            synchronized (this.mLock) {
                ZygoteState state = openZygoteSocketIfNeeded(abi);
                state.mZygoteOutputWriter.write("1\n--boot-completed\n");
                state.mZygoteOutputWriter.flush();
                state.mZygoteInputStream.readInt();
            }
        } catch (Exception ex) {
            throw new RuntimeException("Failed to inform zygote of boot_completed", ex);
        }
    }

    private void bootCompletedForTertiaryZygote() {
        try {
            synchronized (this.mLock) {
                attemptConnectionToTertiaryZygote();
                this.tertiaryZygoteState.mZygoteOutputWriter.write("1\n--boot-completed\n");
                this.tertiaryZygoteState.mZygoteOutputWriter.flush();
                this.tertiaryZygoteState.mZygoteInputStream.readInt();
            }
        } catch (Exception e) {
            Log.w(LOG_TAG, "Failed to inform zygote_tertiary of boot_completed");
        }
    }

    public boolean setApiDenylistExemptions(List<String> exemptions) {
        boolean ok;
        synchronized (this.mLock) {
            this.mApiDenylistExemptions = exemptions;
            ok = maybeSetApiDenylistExemptions(this.primaryZygoteState, true);
            if (ok) {
                ok = maybeSetApiDenylistExemptions(this.secondaryZygoteState, true);
            }
        }
        return ok;
    }

    public void setHiddenApiAccessLogSampleRate(int rate) {
        synchronized (this.mLock) {
            this.mHiddenApiAccessLogSampleRate = rate;
            maybeSetHiddenApiAccessLogSampleRate(this.primaryZygoteState);
            maybeSetHiddenApiAccessLogSampleRate(this.secondaryZygoteState);
        }
    }

    public void setHiddenApiAccessStatslogSampleRate(int rate) {
        synchronized (this.mLock) {
            this.mHiddenApiAccessStatslogSampleRate = rate;
            maybeSetHiddenApiAccessStatslogSampleRate(this.primaryZygoteState);
            maybeSetHiddenApiAccessStatslogSampleRate(this.secondaryZygoteState);
        }
    }

    private boolean maybeSetApiDenylistExemptions(ZygoteState state, boolean sendIfEmpty) {
        if (state == null || state.isClosed()) {
            Slog.e(LOG_TAG, "Can't set API denylist exemptions: no zygote connection");
            return false;
        }
        if (!sendIfEmpty && this.mApiDenylistExemptions.isEmpty()) {
            return true;
        }
        for (String s : this.mApiDenylistExemptions) {
            if (s.indexOf(10) >= 0 || s.indexOf(13) >= 0 || s.indexOf(0) >= 0) {
                Slog.e(LOG_TAG, "Failed to set API denylist exemptions: Bad character");
                this.mApiDenylistExemptions = Collections.emptyList();
                return false;
            }
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(this.mApiDenylistExemptions.size() + 1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--set-api-denylist-exemptions");
            state.mZygoteOutputWriter.newLine();
            for (int i = 0; i < this.mApiDenylistExemptions.size(); i++) {
                state.mZygoteOutputWriter.write(this.mApiDenylistExemptions.get(i));
                state.mZygoteOutputWriter.newLine();
            }
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set API denylist exemptions; status " + status);
            }
            return true;
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set API denylist exemptions", ioe);
            this.mApiDenylistExemptions = Collections.emptyList();
            return false;
        }
    }

    private void maybeSetHiddenApiAccessLogSampleRate(ZygoteState state) {
        if (state == null || state.isClosed() || this.mHiddenApiAccessLogSampleRate == -1) {
            return;
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--hidden-api-log-sampling-rate=" + this.mHiddenApiAccessLogSampleRate);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set hidden API log sampling rate; status " + status);
            }
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set hidden API log sampling rate", ioe);
        }
    }

    private void maybeSetHiddenApiAccessStatslogSampleRate(ZygoteState state) {
        if (state == null || state.isClosed() || this.mHiddenApiAccessStatslogSampleRate == -1) {
            return;
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--hidden-api-statslog-sampling-rate=" + this.mHiddenApiAccessStatslogSampleRate);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set hidden API statslog sampling rate; status " + status);
            }
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set hidden API statslog sampling rate", ioe);
        }
    }

    private void attemptConnectionToPrimaryZygote() throws IOException {
        if (this.primaryZygoteState == null || this.primaryZygoteState.isClosed()) {
            this.primaryZygoteState = ZygoteState.connect(this.mZygoteSocketAddress, this.mUsapPoolSocketAddress);
            maybeSetApiDenylistExemptions(this.primaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.primaryZygoteState);
        }
    }

    private void attemptConnectionToSecondaryZygote() throws IOException {
        if (this.secondaryZygoteState == null || this.secondaryZygoteState.isClosed()) {
            this.secondaryZygoteState = ZygoteState.connect(this.mZygoteSecondarySocketAddress, this.mUsapPoolSecondarySocketAddress);
            maybeSetApiDenylistExemptions(this.secondaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.secondaryZygoteState);
        }
    }

    private void attemptConnectionToOcompZygote() throws IOException {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, 64L);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("AttemptConnectionToOcompZygote");
            Log.d(LOG_TAG, "AttemptConnectionToOcompZygote");
        }
        if (this.ocompZygoteState == null || this.ocompZygoteState.isClosed()) {
            this.ocompZygoteState = ZygoteState.connect(this.mZygoteOcompSocketAddress, this.mUsapPoolOcompSocketAddress);
            maybeSetApiDenylistExemptions(this.ocompZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.ocompZygoteState);
        }
        if (DEBUG_OCOMPILER) {
            t.traceEnd();
        }
    }

    private void attemptConnectionToTertiaryZygote() throws IOException {
        if (this.tertiaryZygoteState == null || this.tertiaryZygoteState.isClosed()) {
            this.tertiaryZygoteState = ZygoteState.connect(this.mZygoteTertiarySocketAddress, this.mUsapPoolTertiarySocketAddress);
            maybeSetApiDenylistExemptions(this.tertiaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.tertiaryZygoteState);
        }
    }

    private ZygoteState openZygoteSocketIfNeeded(String abi) throws ZygoteStartFailedEx {
        try {
            attemptConnectionToPrimaryZygote();
            if (this.primaryZygoteState.matches(abi)) {
                return this.primaryZygoteState;
            }
            if (this.mZygoteSecondarySocketAddress != null) {
                attemptConnectionToSecondaryZygote();
                if (this.secondaryZygoteState.matches(abi)) {
                    return this.secondaryZygoteState;
                }
            }
            throw new ZygoteStartFailedEx("Unsupported zygote ABI: " + abi);
        } catch (IOException ioe) {
            throw new ZygoteStartFailedEx("Error connecting to zygote", ioe);
        }
    }

    private ZygoteState openZygoteOcompSocketIfNeeded(String abi) throws ZygoteStartFailedEx {
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, 64L);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("OpenZygoteOcompSocketIfNeeded: abi=" + abi);
            Log.d(LOG_TAG, "OpenZygoteOcompSocketIfNeeded: abi=" + abi);
        }
        try {
            try {
                if (this.mZygoteOcompSocketAddress != null) {
                    try {
                        attemptConnectionToOcompZygote();
                    } catch (IOException ioe) {
                        Log.w(LOG_TAG, "Attempt to connect zygote_ocomp error: " + ioe.getMessage());
                        this.ocompZygoteState = null;
                    }
                    if (this.ocompZygoteState != null && this.ocompZygoteState.matches(abi)) {
                        return this.ocompZygoteState;
                    }
                }
                attemptConnectionToPrimaryZygote();
                if (this.primaryZygoteState.matches(abi)) {
                    ZygoteState zygoteState = this.primaryZygoteState;
                    if (DEBUG_OCOMPILER) {
                        t.traceEnd();
                    }
                    return zygoteState;
                }
                if (this.mZygoteSecondarySocketAddress != null) {
                    attemptConnectionToSecondaryZygote();
                    if (this.secondaryZygoteState.matches(abi)) {
                        ZygoteState zygoteState2 = this.secondaryZygoteState;
                        if (DEBUG_OCOMPILER) {
                            t.traceEnd();
                        }
                        return zygoteState2;
                    }
                }
                if (DEBUG_OCOMPILER) {
                    t.traceEnd();
                }
                throw new ZygoteStartFailedEx("Unsupported zygote_ocomp ABI: " + abi);
            } catch (IOException ioe2) {
                throw new ZygoteStartFailedEx("Error connecting to zygote_ocomp", ioe2);
            }
        } finally {
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.os.ZygoteProcess$ZygoteState] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.os.ZygoteProcess$ZygoteState] */
    private ZygoteState openZygoteSocketIfNeeded(String abi, String packageName) throws ZygoteStartFailedEx {
        String str = "Error connecting to zygote";
        try {
            attemptConnectionToPrimaryZygote();
            if (this.primaryZygoteState.matches(abi)) {
                return this.primaryZygoteState;
            }
            boolean shouldLaunchZygoteHBT = !DeviceConfig.getBoolean("vendor_system_native", "no_hbt_dyn_off", false);
            try {
                if (Build.MTK_64BIT_ONLY_HBT_SUPPORT > 0 && ((IZygoteConfigSocExt) ExtLoader.type(IZygoteConfigSocExt.class).create()).checkPolicy(packageName)) {
                    if (this.tertiaryZygoteState != null) {
                        this.tertiaryZygoteState.close();
                    }
                    if (Build.MTK_HBT_ON_64BIT_ONLY_CHIP && !shouldLaunchZygoteHBT) {
                        waitForConnectionToZygote(this.mZygoteTertiarySocketAddress);
                    }
                    attemptConnectionToTertiaryZygote();
                    if (this.tertiaryZygoteState.matches(abi)) {
                        str = this.tertiaryZygoteState;
                        return str;
                    }
                }
            } catch (IOException e) {
                if (!shouldLaunchZygoteHBT) {
                    attemptConnectionToSecondaryZygote();
                    if (this.secondaryZygoteState.matches(abi)) {
                        return this.secondaryZygoteState;
                    }
                }
                if (DeviceConfig.getBoolean("vendor_system_native", "zygote_HBT_dyn", false)) {
                    DeviceConfig.setProperty("vendor_system_native", "zygote_HBT_dyn", "0", false);
                }
                DeviceConfig.setProperty("vendor_system_native", "zygote_HBT_dyn", "1", false);
                Log.i(LOG_TAG, "[BEGIN] Connecting zygote_HBT zygote_tertiary");
                waitForConnectionToZygote(this.mZygoteTertiarySocketAddress);
                Log.i(LOG_TAG, "[END] Connected to zygote_HBT zygote_tertiary");
                try {
                    try {
                        attemptConnectionToTertiaryZygote();
                        DeviceConfig.deleteProperty("vendor_system_native", "zygote_HBT_dyn");
                        if (this.tertiaryZygoteState.matches(abi)) {
                            return this.tertiaryZygoteState;
                        }
                        Log.w(LOG_TAG, "Error connecting to zygote_tertiary");
                    } catch (IOException ioex) {
                        throw new ZygoteStartFailedEx("Error connecting to zygote", ioex);
                    }
                } catch (Throwable th) {
                    DeviceConfig.deleteProperty("vendor_system_native", "zygote_HBT_dyn");
                    throw th;
                }
            }
            boolean isApp32BoostSupport = SystemProperties.getBoolean("ro.vendor.oplus.app32_boost_support", false);
            try {
                if ((Build.QCOM_TANGO_ON_64BIT_ONLY_CHIP && isApp32BoostSupport) || Build.OPLUS_OTRANSLATOR_64BIT_ONLY_CHIP) {
                    boolean isTangoRunning = "running".equals(SystemProperties.get("init.svc.zygote_tango", ""));
                    if (this.secondaryZygoteState != null) {
                        this.secondaryZygoteState.close();
                    }
                    if (!isTangoRunning) {
                        startTangoZygoteAndWait(packageName);
                    }
                }
                attemptConnectionToSecondaryZygote();
                if (this.secondaryZygoteState.matches(abi)) {
                    str = this.secondaryZygoteState;
                    return str;
                }
            } catch (IOException ioe) {
                if (!Build.QCOM_TANGO_ON_64BIT_ONLY_CHIP || !isApp32BoostSupport) {
                    throw ioe;
                }
                startTangoZygoteAndWait(packageName);
                attemptConnectionToSecondaryZygote();
                if (this.secondaryZygoteState.matches(abi)) {
                    return this.secondaryZygoteState;
                }
            }
            throw new ZygoteStartFailedEx("Unsupported zygote ABI: " + abi);
        } catch (IOException ioe2) {
            throw new ZygoteStartFailedEx(str, ioe2);
        }
    }

    private void startTangoZygoteAndWait(String packageName) {
        if (SystemProperties.getBoolean(PROPERTY_TANGO_START, false)) {
            SystemProperties.set(PROPERTY_TANGO_START, "0");
        }
        SystemProperties.set(PROPERTY_TANGO_START, "1");
        Log.i(LOG_TAG, "[BEGIN] Connecting zygote_tango for " + packageName);
        waitForConnectionToZygote(this.mZygoteSecondarySocketAddress);
        Log.i(LOG_TAG, "[END] Connecting zygote_tango for " + packageName);
    }

    public boolean preloadApp(ApplicationInfo applicationInfo, String str) throws ZygoteStartFailedEx, IOException {
        synchronized (this.mLock) {
            ZygoteState openZygoteSocketIfNeeded = openZygoteSocketIfNeeded(str);
            openZygoteSocketIfNeeded.mZygoteOutputWriter.write("2");
            openZygoteSocketIfNeeded.mZygoteOutputWriter.newLine();
            openZygoteSocketIfNeeded.mZygoteOutputWriter.write("--preload-app");
            openZygoteSocketIfNeeded.mZygoteOutputWriter.newLine();
            Parcel obtain = Parcel.obtain();
            int i = 0;
            applicationInfo.writeToParcel(obtain, 0);
            String encodeToString = Base64.getEncoder().encodeToString(obtain.marshall());
            obtain.recycle();
            openZygoteSocketIfNeeded.mZygoteOutputWriter.write(encodeToString);
            openZygoteSocketIfNeeded.mZygoteOutputWriter.newLine();
            openZygoteSocketIfNeeded.mZygoteOutputWriter.flush();
            if (SystemProperties.getBoolean("persist.sys.permission.enable", false)) {
                openZygoteSocketIfNeeded.mZygoteSessionSocket.setSoTimeout(20000);
                try {
                    return openZygoteSocketIfNeeded.mZygoteInputStream.readInt() == 0;
                } finally {
                    openZygoteSocketIfNeeded.mZygoteSessionSocket.setSoTimeout(0);
                }
            }
            return openZygoteSocketIfNeeded.mZygoteInputStream.readInt() == 0;
        }
    }

    public boolean preloadPackageForAbi(String packagePath, String libsPath, String libFileName, String cacheKey, String abi) throws ZygoteStartFailedEx, IOException {
        boolean z;
        synchronized (this.mLock) {
            ZygoteState state = openZygoteSocketIfNeeded(abi);
            state.mZygoteOutputWriter.write("5");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--preload-package");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(packagePath);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(libsPath);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(libFileName);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(cacheKey);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            z = state.mZygoteInputStream.readInt() == 0;
        }
        return z;
    }

    public boolean preloadDefault(String abi) throws ZygoteStartFailedEx, IOException {
        boolean z;
        synchronized (this.mLock) {
            ZygoteState state = openZygoteSocketIfNeeded(abi);
            state.mZygoteOutputWriter.write("1");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--preload-default");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            z = state.mZygoteInputStream.readInt() == 0;
        }
        return z;
    }

    public boolean preloadDefaultOcomp() throws ZygoteStartFailedEx, IOException {
        boolean z;
        TimingsTraceLog t = new TimingsTraceLog(LOG_TAG, 524288L);
        if (DEBUG_OCOMPILER) {
            t.traceBegin("PreloadDefaultOcomp");
            Log.d(LOG_TAG, "PreloadDefaultOcomp");
        }
        try {
            synchronized (this.mLock) {
                ZygoteState state = openZygoteOcompSocketIfNeeded(ZYGOTE_OCOMP_SUPPORT_ABI);
                state.mZygoteOutputWriter.write("1");
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.write("--preload-default");
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.flush();
                z = state.mZygoteInputStream.readInt() == 0;
            }
            return z;
        } finally {
            if (DEBUG_OCOMPILER) {
                t.traceEnd();
            }
        }
    }

    public static void waitForConnectionToZygote(String zygoteSocketName) {
        LocalSocketAddress zygoteSocketAddress = new LocalSocketAddress(zygoteSocketName, LocalSocketAddress.Namespace.RESERVED);
        waitForConnectionToZygote(zygoteSocketAddress);
    }

    public static void waitForConnectionToZygote(LocalSocketAddress zygoteSocketAddress) {
        for (int n = 1200; n >= 0; n--) {
            try {
                ZygoteState zs = ZygoteState.connect(zygoteSocketAddress, null);
                zs.close();
                return;
            } catch (IOException ioe) {
                Log.w(LOG_TAG, "Got error connecting to zygote, retrying. msg= " + ioe.getMessage());
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                }
            }
        }
        Slog.wtf(LOG_TAG, "Failed to connect to Zygote through socket " + zygoteSocketAddress.getName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0134, code lost:
    
        if (r8.mZygoteProcessExt.shouldAllowUSAP() != false) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void informZygotesOfUsapPoolStatus() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.ZygoteProcess.informZygotesOfUsapPoolStatus():void");
    }

    public ChildZygoteProcess startChildZygote(String processClass, String niceName, int uid, int gid, int[] gids, int runtimeFlags, String seInfo, String abi, String acceptedAbiList, String instructionSet, int uidRangeStart, int uidRangeEnd) {
        LocalSocketAddress serverAddress = new LocalSocketAddress(processClass + "/" + UUID.randomUUID().toString());
        String[] extraArgs = {"--zygote-socket=" + serverAddress.getName(), "--abi-list=" + acceptedAbiList, "--uid-range-start=" + uidRangeStart, "--uid-range-end=" + uidRangeEnd};
        try {
            Process.ProcessStartResult result = startViaZygote(processClass, niceName, uid, gid, gids, runtimeFlags, 0, 0, seInfo, abi, instructionSet, null, null, true, null, 4, false, null, null, null, true, false, false, extraArgs);
            return new ChildZygoteProcess(serverAddress, result.pid);
        } catch (ZygoteStartFailedEx ex) {
            throw new RuntimeException("Starting child-zygote through Zygote failed", ex);
        }
    }
}
