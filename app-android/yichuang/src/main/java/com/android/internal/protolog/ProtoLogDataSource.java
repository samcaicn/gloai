package com.android.internal.protolog;

import android.tracing.perfetto.CreateIncrementalStateArgs;
import android.tracing.perfetto.CreateTlsStateArgs;
import android.tracing.perfetto.DataSource;
import android.tracing.perfetto.DataSourceInstance;
import android.tracing.perfetto.FlushCallbackArguments;
import android.tracing.perfetto.StartCallbackArguments;
import android.tracing.perfetto.StopCallbackArguments;
import android.util.proto.ProtoInputStream;
import android.util.proto.WireTypeMismatchException;
import com.android.internal.protolog.common.LogLevel;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ProtoLogDataSource extends DataSource<Instance, TlsState, IncrementalState> {
    private final Runnable mOnFlush;
    private final Consumer<ProtoLogConfig> mOnStart;
    private final Consumer<ProtoLogConfig> mOnStop;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class IncrementalState {
        public final Map<String, Integer> argumentInterningMap = new HashMap();
        public final Map<String, Integer> stacktraceInterningMap = new HashMap();
        public boolean clearReported = false;
    }

    /* renamed from: createIncrementalState, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m222createIncrementalState(CreateIncrementalStateArgs createIncrementalStateArgs) {
        return createIncrementalState((CreateIncrementalStateArgs<Instance>) createIncrementalStateArgs);
    }

    /* renamed from: createTlsState, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m224createTlsState(CreateTlsStateArgs createTlsStateArgs) {
        return createTlsState((CreateTlsStateArgs<Instance>) createTlsStateArgs);
    }

    public ProtoLogDataSource(Consumer<ProtoLogConfig> onStart, Runnable onFlush, Consumer<ProtoLogConfig> onStop) {
        super("android.protolog");
        this.mOnStart = onStart;
        this.mOnFlush = onFlush;
        this.mOnStop = onStop;
    }

    public Instance createInstance(ProtoInputStream configStream, int instanceIndex) {
        ProtoLogConfig config = null;
        while (configStream.nextField() != -1) {
            try {
                try {
                    if (configStream.getFieldNumber() == 126) {
                        if (config != null) {
                            throw new RuntimeException("ProtoLog config already set in loop");
                        }
                        config = readProtoLogConfig(configStream);
                    }
                } catch (WireTypeMismatchException e) {
                    throw new RuntimeException("Failed to parse ProtoLog DataSource config", e);
                }
            } catch (IOException e2) {
                throw new RuntimeException("Failed to read ProtoLog DataSource config", e2);
            }
        }
        if (config == null) {
            config = ProtoLogConfig.DEFAULT;
        }
        return new Instance(this, instanceIndex, config, this.mOnStart, this.mOnFlush, this.mOnStop);
    }

    public TlsState createTlsState(CreateTlsStateArgs<Instance> args) {
        Instance dsInstance = (Instance) args.getDataSourceInstanceLocked();
        try {
            if (dsInstance == null) {
                TlsState tlsState = new TlsState(ProtoLogConfig.DEFAULT);
                if (dsInstance != null) {
                    dsInstance.close();
                }
                return tlsState;
            }
            TlsState tlsState2 = new TlsState(dsInstance.mConfig);
            if (dsInstance != null) {
                dsInstance.close();
            }
            return tlsState2;
        } catch (Throwable th) {
            if (dsInstance != null) {
                try {
                    dsInstance.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public IncrementalState createIncrementalState(CreateIncrementalStateArgs<Instance> args) {
        return new IncrementalState();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class TlsState {
        private final ProtoLogConfig mConfig;

        private TlsState(ProtoLogConfig config) {
            this.mConfig = config;
        }

        public LogLevel getLogFromLevel(String groupTag) {
            return getConfigFor(groupTag).logFrom;
        }

        public boolean getShouldCollectStacktrace(String groupTag) {
            return getConfigFor(groupTag).collectStackTrace;
        }

        private GroupConfig getConfigFor(String groupTag) {
            return this.mConfig.getConfigFor(groupTag);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class ProtoLogConfig {
        private static final ProtoLogConfig DEFAULT = new ProtoLogConfig(LogLevel.WTF, new HashMap());
        private final LogLevel mDefaultLogFromLevel;
        private final Map<String, GroupConfig> mGroupConfigs;

        private ProtoLogConfig(LogLevel defaultLogFromLevel, Map<String, GroupConfig> groupConfigs) {
            this.mDefaultLogFromLevel = defaultLogFromLevel;
            this.mGroupConfigs = groupConfigs;
        }

        public GroupConfig getConfigFor(String groupTag) {
            return this.mGroupConfigs.getOrDefault(groupTag, getDefaultGroupConfig());
        }

        public GroupConfig getDefaultGroupConfig() {
            return new GroupConfig(this.mDefaultLogFromLevel, false);
        }

        public Set<String> getGroupTagsWithOverriddenConfigs() {
            return this.mGroupConfigs.keySet();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class GroupConfig {
        public final boolean collectStackTrace;
        public final LogLevel logFrom;

        public GroupConfig(LogLevel logFromLevel, boolean collectStackTrace) {
            this.logFrom = logFromLevel;
            this.collectStackTrace = collectStackTrace;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0012 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.internal.protolog.ProtoLogDataSource.ProtoLogConfig readProtoLogConfig(android.util.proto.ProtoInputStream r19) throws java.io.IOException {
        /*
            r18 = this;
            r0 = r19
            r1 = 1146756268158(0x10b0000007e, double:5.6657287625E-312)
            long r1 = r0.start(r1)
            com.android.internal.protolog.common.LogLevel r3 = com.android.internal.protolog.common.LogLevel.WTF
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L12:
            int r5 = r19.nextField()
            r6 = -1
            if (r5 == r6) goto Lc4
            int r5 = r19.getFieldNumber()
            r7 = 1159641169922(0x10e00000002, double:5.729388635616E-312)
            r9 = 2
            if (r5 != r9) goto L38
            int r5 = r0.readInt(r7)
            switch(r5) {
                case 0: goto L37;
                case 1: goto L34;
                default: goto L2c;
            }
        L2c:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Unhandled ProtoLog tracing mode type"
            r6.<init>(r7)
            throw r6
        L34:
            com.android.internal.protolog.common.LogLevel r3 = com.android.internal.protolog.common.LogLevel.DEBUG
            goto L38
        L37:
        L38:
            int r5 = r19.getFieldNumber()
            r10 = 1
            if (r5 != r10) goto L12
            r11 = 2246267895809(0x20b00000001, double:1.1098037986753E-311)
            long r11 = r0.start(r11)
            r5 = 0
            r13 = r3
            r14 = 0
        L4b:
            int r15 = r19.nextField()
            if (r15 == r6) goto La9
            int r15 = r19.getFieldNumber()
            if (r15 != r10) goto L63
            r16 = r11
            r10 = 1138166333441(0x10900000001, double:5.623288846063E-312)
            java.lang.String r5 = r0.readString(r10)
            goto L65
        L63:
            r16 = r11
        L65:
            int r10 = r19.getFieldNumber()
            if (r10 != r9) goto L91
            int r10 = r0.readInt(r7)
            switch(r10) {
                case 1: goto L8e;
                case 2: goto L8a;
                case 3: goto L86;
                case 4: goto L82;
                case 5: goto L7e;
                case 6: goto L7a;
                default: goto L72;
            }
        L72:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Unhandled log level"
            r6.<init>(r7)
            throw r6
        L7a:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.WTF
            r13 = r11
            goto L91
        L7e:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.ERROR
            r13 = r11
            goto L91
        L82:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.WARN
            r13 = r11
            goto L91
        L86:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.INFO
            r13 = r11
            goto L91
        L8a:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.VERBOSE
            r13 = r11
            goto L91
        L8e:
            com.android.internal.protolog.common.LogLevel r11 = com.android.internal.protolog.common.LogLevel.DEBUG
            r13 = r11
        L91:
            int r10 = r19.getFieldNumber()
            r11 = 3
            if (r10 != r11) goto La5
            r10 = 1133871366147(0x10800000003, double:5.602068888163E-312)
            boolean r14 = r0.readBoolean(r10)
            r11 = r16
            r10 = 1
            goto L4b
        La5:
            r11 = r16
            r10 = 1
            goto L4b
        La9:
            r16 = r11
            if (r5 == 0) goto Lbc
            com.android.internal.protolog.ProtoLogDataSource$GroupConfig r6 = new com.android.internal.protolog.ProtoLogDataSource$GroupConfig
            r6.<init>(r13, r14)
            r4.put(r5, r6)
            r6 = r16
            r0.end(r6)
            goto L12
        Lbc:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r9 = "Failed to decode proto config. Got a group override without a group tag."
            r8.<init>(r9)
            throw r8
        Lc4:
            r0.end(r1)
            com.android.internal.protolog.ProtoLogDataSource$ProtoLogConfig r5 = new com.android.internal.protolog.ProtoLogDataSource$ProtoLogConfig
            r6 = 0
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.protolog.ProtoLogDataSource.readProtoLogConfig(android.util.proto.ProtoInputStream):com.android.internal.protolog.ProtoLogDataSource$ProtoLogConfig");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Instance extends DataSourceInstance {
        private final ProtoLogConfig mConfig;
        private final Runnable mOnFlush;
        private final Consumer<ProtoLogConfig> mOnStart;
        private final Consumer<ProtoLogConfig> mOnStop;

        public Instance(DataSource<Instance, TlsState, IncrementalState> dataSource, int instanceIdx, ProtoLogConfig config, Consumer<ProtoLogConfig> onStart, Runnable onFlush, Consumer<ProtoLogConfig> onStop) {
            super(dataSource, instanceIdx);
            this.mOnStart = onStart;
            this.mOnFlush = onFlush;
            this.mOnStop = onStop;
            this.mConfig = config;
        }

        public void onStart(StartCallbackArguments args) {
            this.mOnStart.accept(this.mConfig);
        }

        public void onFlush(FlushCallbackArguments args) {
            this.mOnFlush.run();
        }

        public void onStop(StopCallbackArguments args) {
            this.mOnStop.accept(this.mConfig);
        }
    }
}
