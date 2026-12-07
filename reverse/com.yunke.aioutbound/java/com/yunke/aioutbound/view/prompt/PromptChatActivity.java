package com.yunke.aioutbound.view.prompt;
public final class PromptChatActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements i33 {
    public static final uf3 Companion = None;
    private static final int SAMPLE_RATE_UP = 16000;
    private static final String TAG = "PromptChatActivity";
    private android.media.AudioRecord audioRecord;
    public int callType;
    private com.yunke.aioutbound.view.prompt.PromptChatAdapter chatAdapter;
    public long id;
    private boolean isCapturing;
    private boolean isOnThePhone;
    private final android.os.Handler mainHandler;
    private int micBufferSize;
    private final vf3 micOwner;
    private final String micOwnerId;
    private String promptForTest;
    private Thread recordThread;
    private boolean sessionReady;
    private long startTime;

    static PromptChatActivity()
    {
        com.yunke.aioutbound.view.prompt.PromptChatActivity.Companion = new uf3();
        return;
    }

    public PromptChatActivity()
    {
        this.promptForTest = "";
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.micOwnerId = ee.h("PromptChatActivity@", Integer.toHexString(System.identityHashCode(this)));
        this.micOwner = new vf3(this);
        this.startTime = System.currentTimeMillis();
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic android.os.Handler access$getMainHandler$p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return p0.mainHandler;
    }

    public static final synthetic String access$getMicOwnerId$p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return p0.micOwnerId;
    }

    public static final synthetic String access$getPromptForTest$p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return p0.promptForTest;
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic boolean access$isOnThePhone$p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return p0.isOnThePhone;
    }

    public static final synthetic void access$setSessionReady$p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, boolean p1)
    {
        p0.sessionReady = p1;
        return;
    }

    public static final synthetic void access$stopConversation(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, boolean p1)
    {
        p0.stopConversation(p1);
        return;
    }

    public static final synthetic void access$stopMicCaptureInternal(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, boolean p1)
    {
        p0.stopMicCaptureInternal(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityPromptChatBinding access$viewBinding(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.prompt.PromptChatViewModel access$viewModel(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) p0.viewModel());
    }

    private final boolean ensureRecordPermission()
    {
        if (af2.m(this, "android.permission.RECORD_AUDIO") != 0) {
            af2.e0(this, new String[] {"android.permission.RECORD_AUDIO"}), 1001);
            return 0;
        } else {
            return 1;
        }
    }

    private final void initMic()
    {
        this.micBufferSize = android.media.AudioRecord.getMinBufferSize(16000, 16, 2);
        return;
    }

    private final void initRecycler()
    {
        this.chatAdapter = new com.yunke.aioutbound.view.prompt.PromptChatAdapter();
        jf0 v0_12 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v0_12 != null) {
            jf0 v0_13 = v0_12.rvChat;
            if (v0_13 != null) {
                int v1_0 = new androidx.recyclerview.widget.LinearLayoutManager(this.getContext());
                v1_0.setStackFromEnd(1);
                v0_13.setLayoutManager(v1_0);
            }
        }
        jf0 v0_3 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        com.yunke.aioutbound.view.prompt.PromptChatAdapter v2_2 = 0;
        if (v0_3 != null) {
            jf0 v0_4 = v0_3.rvChat;
            if (v0_4 != null) {
                int v3_0 = this.chatAdapter;
                if (v3_0 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
                    v3_0 = 0;
                }
                v0_4.setAdapter(v3_0);
            }
        }
        jf0 v0_6 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v0_6 != null) {
            jf0 v0_7 = v0_6.rvChat;
            if (v0_7 != null) {
                v0_7.setAnimation(0);
            }
        }
        jf0 v0_8 = this.chatAdapter;
        if (v0_8 != null) {
            v2_2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
        }
        v2_2.getClass();
        v2_2.addData(new jf0("系统提示词已应用，用于本轮测试（不展示全文）", 2, 0));
        this.scrollToBottom();
        return;
    }

    private final void initSocketObserve()
    {
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        com.yunke.aioutbound.view.prompt.PromptChatActivity.startMicCapture$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptChatActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptChatActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic boolean o(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.aioutbound.view.prompt.PromptChatActivity.setListener$lambda$1(p0, p1, p2);
    }

    private static final void onChatMessage$lambda$0(boolean p5, com.yunke.aioutbound.view.prompt.PromptChatActivity p6, int p7, String p8)
    {
        jf0 v0_0 = 0;
        int v1_0 = 1;
        com.yunke.aioutbound.view.prompt.PromptChatAdapter v2 = 0;
        if (p5 == null) {
            if0 v5_3 = p6.chatAdapter;
            if (v5_3 != null) {
                v2 = v5_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
            }
            int v7_1;
            if0 v5_10 = if0.a;
            if (p7 != v5_10.a()) {
                v7_1 = if0.b;
            } else {
                v7_1 = v5_10;
            }
            jf0 v3_2;
            v2.getClass();
            p8.getClass();
            jf0 v3_1 = v7_1.ordinal();
            if (v3_1 == null) {
                v3_2 = v2.a;
            } else {
                if (v3_1 == 1) {
                    v3_2 = v2.b;
                } else {
                    v3_2 = v2.c;
                }
            }
            if ((v3_2 < null) || ((v3_2 >= v2.getMList().size()) || (!((jf0) v2.getMList().get(v3_2)).c))) {
                jf0 v3_5 = v2.getMList().size();
                if (v7_1 == v5_10) {
                    v0_0 = 1;
                }
                v2.addData(new jf0(p8, v0_0, 1));
                if (v7_1 != v5_10) {
                    if (v7_1 != if0.b) {
                        v2.c = v3_5;
                    } else {
                        v2.b = v3_5;
                    }
                } else {
                    v2.a = v3_5;
                }
            } else {
                v2.setData(v3_2, jf0.a(((jf0) v2.getMList().get(v3_2)), p8, 6));
            }
        } else {
            if0 v5_8 = p6.chatAdapter;
            if (v5_8 != null) {
                v2 = v5_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
            }
            int v7_3;
            if0 v5_9 = if0.a;
            if (p7 != v5_9.a()) {
                v7_3 = if0.b;
            } else {
                v7_3 = v5_9;
            }
            jf0 v3_8;
            v2.getClass();
            p8.getClass();
            jf0 v3_7 = v7_3.ordinal();
            if (v3_7 == null) {
                v3_8 = v2.a;
            } else {
                if (v3_7 == 1) {
                    v3_8 = v2.b;
                } else {
                    v3_8 = v2.c;
                }
            }
            if ((v3_8 < null) || ((v3_8 >= v2.getMList().size()) || (!((jf0) v2.getMList().get(v3_8)).c))) {
                if (v7_3 != v5_9) {
                    v1_0 = 0;
                }
                v2.addData(new jf0(p8, v1_0, 0));
            } else {
                v2.setData(v3_8, jf0.a(((jf0) v2.getMList().get(v3_8)), p8, 2));
            }
            if (v7_3 != v5_9) {
                if (v7_3 != if0.b) {
                    v2.c = -1;
                } else {
                    v2.b = -1;
                }
            } else {
                v2.a = -1;
            }
        }
        p6.scrollToBottom();
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        com.yunke.aioutbound.view.prompt.PromptChatActivity.startConversation$lambda$0(p0);
        return;
    }

    public static synthetic void q(boolean p0, com.yunke.aioutbound.view.prompt.PromptChatActivity p1, int p2, String p3)
    {
        com.yunke.aioutbound.view.prompt.PromptChatActivity.onChatMessage$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptChatActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void s(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        com.yunke.aioutbound.view.prompt.PromptChatActivity.scrollToBottom$lambda$0(p0);
        return;
    }

    private final void scrollToBottom()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvChat;
            if (v0_2 != null) {
                v0_2.post(new rf3(this, 0));
            }
        }
        return;
    }

    private static final void scrollToBottom$lambda$0(com.yunke.aioutbound.view.prompt.PromptChatActivity p2)
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) p2.viewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvChat;
            if (v0_2 != null) {
                int v2_3;
                int v2_6 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) p2.viewBinding());
                if (v2_6 == 0) {
                    v2_3 = 1;
                } else {
                    int v2_1 = v2_6.rvChat;
                    if (v2_1 == 0) {
                    } else {
                        int v2_2 = v2_1.getAdapter();
                        if (v2_2 == 0) {
                        } else {
                            v2_3 = v2_2.getItemCount();
                        }
                    }
                }
                v0_2.scrollToPosition((v2_3 - 1));
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptChatActivity p1)
    {
        if (!p1.isOnThePhone) {
            p1.startConversation();
        } else {
            p1.stopConversation(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptChatActivity p3, android.view.View p4, android.view.MotionEvent p5)
    {
        int v5_1;
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = Integer.valueOf(p5.getAction());
        }
        if ((v5_1 == 0) || (v5_1.intValue() != 0)) {
            if (((v5_1 == 0) || (v5_1.intValue() != 1)) && ((v5_1 == 0) || (v5_1.intValue() != 3))) {
                return 0;
            } else {
                if (p3.isCapturing) {
                    if (p4 != null) {
                        p4.setPressed(0);
                    }
                    p3.stopMicCapture();
                    o71.k = 0;
                }
                return 1;
            }
        } else {
            if ((p3.isOnThePhone) && ((p3.sessionReady) && (!p3.isCapturing))) {
                if (p4 != null) {
                    p4.setPressed(1);
                }
                o71.k = 1;
                p3.startMicCapture();
            }
            return 1;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        p0.promptForTest = p1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptChatActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.onBackPressed();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.prompt.PromptChatActivity p1, Boolean p2)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_save_prompt").postLiveData(Boolean.TRUE);
        p1.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final void startConversation()
    {
        if (this.ensureRecordPermission()) {
            if (this.promptForTest.length() != 0) {
                this.isOnThePhone = 1;
                String v0_1 = this.promptForTest;
                String v2_2 = new com.yunke.aioutbound.view.prompt.PromptChatActivity$startConversation$2(this);
                jf0 v3_6 = "";
                if (v0_1 == null) {
                    v0_1 = "";
                }
                String v6_7;
                o71.i = v0_1;
                o71.g = this;
                o71.h = v2_2;
                this.startTime = System.currentTimeMillis();
                String v0_18 = this.callType;
                o71.c();
                int v4_2 = java.util.UUID.randomUUID().toString();
                v4_2.getClass();
                o71.o = v4_2;
                o71.m = m71.a;
                o71.l = 0;
                o71.k = 0;
                n71 v5_3 = new du1();
                v5_3.c = new java.util.concurrent.ArrayBlockingQueue(128);
                o71.f = v5_3;
                java.util.concurrent.TimeUnit v8 = java.util.concurrent.TimeUnit.SECONDS;
                o71.b = new okhttp3.OkHttpClient$Builder().connectTimeout(5, v8).pingInterval(15, v8).build();
                n71 v5_11 = new okhttp3.Request$Builder().url("wss://openspeech.bytedance.com/api/v3/realtime/dialogue");
                String v6_6 = i61.h();
                if (v6_6 == null) {
                    v6_7 = "";
                } else {
                    v6_7 = v6_6.getAPP_ID();
                    if (v6_7 == null) {
                    }
                }
                if (v6_7.length() <= 0) {
                    v6_7 = "9200510272";
                }
                n71 v5_12 = v5_11.addHeader("X-Api-App-ID", v6_7);
                String v6_8 = i61.h();
                if (v6_8 != null) {
                    String v6_9 = v6_8.getACCESS_TOKEN();
                    if (v6_9 != null) {
                        v3_6 = v6_9;
                    }
                }
                if (v3_6.length() <= 0) {
                    v3_6 = "MlKQ95jQnXQ08hKKuDAWcUkrfzfnaAb1";
                }
                String v0_3;
                jf0 v3_13 = v5_12.addHeader("X-Api-Access-Key", v3_6).addHeader("X-Api-Resource-Id", "volc.speech.dialog").addHeader("X-Api-App-Key", "PlgvMymc7f3tQnJ6");
                n71 v5_0 = java.util.UUID.randomUUID().toString();
                v5_0.getClass();
                o71.d = v3_13.addHeader("X-Api-Connect-Id", v5_0).build();
                o71.e = new n71(o71.n, v0_18);
                String v0_2 = o71.b;
                String v2_0 = 0;
                if (v0_2 == null) {
                    v0_3 = 0;
                } else {
                    jf0 v3_4 = o71.d;
                    v3_4.getClass();
                    n71 v5_1 = o71.e;
                    v5_1.getClass();
                    v0_3 = v0_2.newWebSocket(v3_4, v5_1);
                }
                o71.c = v0_3;
                String v0_5 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
                if (v0_5 != null) {
                    String v0_6 = v0_5.btnToggle;
                    if (v0_6 != null) {
                        v0_6.setText("结束对话");
                    }
                }
                String v0_8 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
                if (v0_8 != null) {
                    String v0_9 = v0_8.btnPushToTalk;
                    if (v0_9 != null) {
                        v0_9.setEnabled(0);
                    }
                }
                String v0_11 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
                if (v0_11 != null) {
                    String v0_12 = v0_11.btnPushToTalk;
                    if (v0_12 != null) {
                        v0_12.setAlpha(1056964608);
                    }
                }
                String v0_13 = this.chatAdapter;
                if (v0_13 != null) {
                    v2_0 = v0_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
                }
                String v0_16 = this.getString(com.yunke.lib_common.R$string.start_dialogue);
                v0_16.getClass();
                v2_0.getClass();
                v2_0.addData(new jf0(v0_16, 2, 0));
                this.scrollToBottom();
                return;
            } else {
                this.mainHandler.postDelayed(new rf3(this, 2), 200);
                return;
            }
        } else {
            return;
        }
    }

    private static final void startConversation$lambda$0(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        p0.startConversation();
        return;
    }

    private final void startMicCapture()
    {
        Thread v0_4 = com.yunke.lib_common.audio.MicLockManager.acquire(this.micOwner, 1);
        rf3 v2_2 = this.getTAG();
        v2_2.getClass();
        android.media.AudioRecord v3_3 = new StringBuilder("MicLockManager.acquire result=");
        v3_3.append(v0_4);
        com.yunke.lib_common.util.LogUtil.w(v2_2, v3_3.toString());
        try {
            android.media.AudioRecord v3_1 = new android.media.AudioRecord(1, 16000, 16, 2, this.micBufferSize);
            this.audioRecord = v3_1;
        } catch (Thread v0_7) {
            String v1_2 = this.getTAG();
            v1_2.getClass();
            ec4.w("startMicCapture error: ", v0_7.getMessage(), v1_2);
            com.yunke.lib_common.audio.MicLockManager.release(this.micOwnerId);
            return;
        }
        if (v3_1.getState() != 1) {
            Thread v0_3 = this.getTAG();
            v0_3.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_3, "AudioRecord init failed");
            com.yunke.lib_common.audio.MicLockManager.release(this.micOwnerId);
            return;
        } else {
            Thread v0_6 = this.audioRecord;
            if (v0_6 != null) {
                v0_6.startRecording();
            }
            this.isCapturing = 1;
            Thread v0_10 = new Thread(new rf3(this, 1));
            v0_10.start();
            this.recordThread = v0_10;
            return;
        }
    }

    private static final void startMicCapture$lambda$0(com.yunke.aioutbound.view.prompt.PromptChatActivity p6)
    {
        String v0_0 = p6.micBufferSize;
        String v1_0 = new byte[v0_0];
        while ((p6.isOnThePhone) && ((p6.audioRecord != null) && (!Thread.currentThread().isInterrupted()))) {
            long v2_0 = -1;
            try {
                int v3_0 = p6.audioRecord;
            } catch (int v3_1) {
                i71 v4_0 = p6.getTAG();
                v4_0.getClass();
                ec4.w("audioRecord.read error: ", v3_1.getMessage(), v4_0);
                if (v2_0 <= 0) {
                    if ((v2_0 != -3) && (v2_0 != -6)) {
                        if (v2_0 < 0) {
                            Thread.sleep(10);
                        }
                    } else {
                        String v6_1 = p6.getTAG();
                        v6_1.getClass();
                        String v0_2 = new StringBuilder("audioRecord read invalid/dead, break loop: ");
                        v0_2.append(v2_0);
                        com.yunke.lib_common.util.LogUtil.w(v6_1, v0_2.toString());
                        break;
                    }
                } else {
                    o71.u.submit(new i71(v1_0, v2_0, 1));
                }
            }
            if (v3_0 == 0) {
            } else {
                v2_0 = v3_0.read(v1_0, 0, v0_0);
            }
        }
        return;
    }

    private final void stopConversation(boolean p15)
    {
        this.isOnThePhone = 0;
        this.stopMicCapture();
        o71.c();
        wf3 v1_12 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v1_12 != null) {
            wf3 v1_14 = v1_12.btnToggle;
            if (v1_14 != null) {
                v1_14.setText(this.getString(com.yunke.lib_common.R$string.start_dialogue));
            }
        }
        this.sessionReady = 0;
        wf3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v1_1 != null) {
            wf3 v1_2 = v1_1.btnPushToTalk;
            if (v1_2 != null) {
                v1_2.setEnabled(0);
            }
        }
        wf3 v1_4 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v1_4 != null) {
            wf3 v1_5 = v1_4.btnPushToTalk;
            if (v1_5 != null) {
                v1_5.setAlpha(1056964608);
            }
        }
        o71.k = 0;
        wf3 v1_6 = this.chatAdapter;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
            v1_6 = 0;
        }
        v1_6.getClass();
        v1_6.addData(new jf0("结束对话", 2, 0));
        this.scrollToBottom();
        com.yunke.aioutbound.view.prompt.PromptChatViewModel v3_2 = ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) this.viewModel());
        if (v3_2 != null) {
            long v4_1 = this.startTime;
            long v6 = System.currentTimeMillis();
            kotlinx.coroutines.CoroutineScope v14_1 = v3_2.getTAG();
            v14_1.getClass();
            String v0_3 = new StringBuilder("测试对话: startTime=");
            v0_3.append(v4_1);
            v0_3.append(" endTime=");
            v0_3.append(v6);
            com.yunke.lib_common.util.LogUtil.w(v14_1, v0_3.toString());
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new wf3(p15, v3_2, v4_1, v6, 0), 2, 0);
        }
        return;
    }

    private final void stopMicCapture()
    {
        this.stopMicCaptureInternal(1);
        return;
    }

    private final declared_synchronized void stopMicCaptureInternal(boolean p5)
    {
        int v0_0 = this.recordThread;
        if (v0_0 != 0) {
            v0_0.interrupt();
        }
        int v1_1 = this.audioRecord;
        if (v1_1 == 0) {
            int v1_2 = this.audioRecord;
            if (v1_2 == 0) {
                this.audioRecord = 0;
                if (v0_0 != 0) {
                    if (v0_0.isAlive()) {
                        v0_0.join(200);
                    }
                }
                this.recordThread = 0;
                this.isCapturing = 0;
                if (p5 != null) {
                    com.yunke.lib_common.audio.MicLockManager.release(this.micOwnerId);
                }
                return;
            } else {
                v1_2.release();
            }
        } else {
            v1_1.stop();
        }
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.prompt.PromptChatActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptChatActivity.setListener$lambda$0(p0);
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.test_dialogue);
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2 = this.getToolBarView();
        if (v2 != null) {
            kotlinx.coroutines.CoroutineScope v3_0 = this.getString(com.yunke.lib_common.R$string.save);
            v3_0.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, v3_0, 0, 0, 6, 0);
        }
        int v0_3 = ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) this.viewModel());
        if (v0_3 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new xf3(this.id, v0_3, 0), 2, 0);
        }
        this.initRecycler();
        this.initMic();
        this.initSocketObserve();
        int v0_5 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v0_5 != 0) {
            int v0_6 = v0_5.btnPushToTalk;
            if (v0_6 != 0) {
                v0_6.setEnabled(0);
            }
        }
        android.widget.TextView v9_2 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v9_2 != null) {
            android.widget.TextView v9_3 = v9_2.btnPushToTalk;
            if (v9_3 != null) {
                v9_3.setAlpha(1056964608);
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        if (!this.isOnThePhone) {
            super.onBackPressed();
            return;
        } else {
            this.stopConversation(1);
            return;
        }
    }

    public void onChatMessage(String p1, int p2, boolean p3, String p4)
    {
        p1.getClass();
        this.runOnUiThread(new sf3(p3, this, p2, p1));
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onDestroy()
    {
        this.stopMicCapture();
        try {
            o71.c();
        } catch (Exception) {
        }
        super.onDestroy();
        return;
    }

    public bridge void onExitIntentCancelled(boolean p1)
    {
        return;
    }

    public bridge void onExitIntentDetected(long p1, boolean p3)
    {
        return;
    }

    public void onIntercept(boolean p1)
    {
        return;
    }

    public void onPlayCompleted()
    {
        return;
    }

    public void onPlayError(String p1)
    {
        p1.getClass();
        return;
    }

    public void onPlayProgress(byte[] p1)
    {
        p1.getClass();
        return;
    }

    public void onPlayStarted(String p1)
    {
        p1.getClass();
        return;
    }

    public bridge void onReplaceLastAiHistory(String p1, String p2)
    {
        super.onReplaceLastAiHistory(p1, p2);
        return;
    }

    public bridge void onReplaceLastAiHistory(java.util.List p1, String p2)
    {
        super.onReplaceLastAiHistory(p1, p2);
        return;
    }

    public void onStopAudio()
    {
        return;
    }

    public void onTransferHumanDetected(String p1)
    {
        p1.getClass();
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 16));
        }
        c1 v1_1;
        c1 v1_0 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.btnToggle;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_1, new ef2(this, 9));
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptChatBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnPushToTalk;
            if (v0_3 != null) {
                v0_3.setOnTouchListener(new c1(this, 3));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new l32(19, new tf3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(19, new tf3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.prompt.PromptChatViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(19, new tf3(this, 2)));
            }
        }
        return;
    }

    public void updateNetState(double p1, boolean p3)
    {
        return;
    }
}
