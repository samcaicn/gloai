package com.yunke.helper.rpa;
public final class PeerRpaMutex {
    public static final com.yunke.helper.rpa.PeerRpaMutex a = None;
    private static final String b = "PeerRpaMutex";
    public static final String c = "com.android.tback";
    private static final String d = "yunke.peer.rpa.v1";
    public static final String e = "com.yunke.peer.rpa.PING";
    public static final String f = "com.yunke.peer.rpa.PONG";
    private static final String g = "from";
    private static final String h = "nonce";
    private static final String i = "secret";
    private static final String j = "busy";
    private static final String k = "label";
    private static final String l = "claimTs";
    private static final String m = "run";
    private static final String n = "claim";
    private static final long o = 60000;
    private static final long p = 3000;
    private static volatile long q;
    private static final java.util.concurrent.ConcurrentHashMap r;
    public static final int s;

    static PeerRpaMutex()
    {
        com.yunke.helper.rpa.PeerRpaMutex.a = new com.yunke.helper.rpa.PeerRpaMutex();
        com.yunke.helper.rpa.PeerRpaMutex.r = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.rpa.PeerRpaMutex.s = 8;
        return;
    }

    private PeerRpaMutex()
    {
        return;
    }

    private final android.content.Intent e(android.content.Context p8)
    {
        java.util.concurrent.ConcurrentHashMap v0_5 = new android.content.Intent("com.yunke.peer.rpa.PING").setPackage("com.android.tback");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "Intent(ACTION_PING).setPackage(PEER_PKG)");
        String v1_1 = p8.getPackageManager().queryBroadcastReceivers(v0_5, 0);
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            String v1_4 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "randomUUID().toString()");
            java.util.concurrent.CompletableFuture v3_2 = new java.util.concurrent.CompletableFuture();
            java.util.concurrent.ConcurrentHashMap v4 = com.yunke.helper.rpa.PeerRpaMutex.r;
            v4.put(v1_4, v3_2);
            try {
                p8.sendBroadcast(v0_5.putExtra("from", p8.getPackageName()).putExtra("nonce", v1_4).putExtra("secret", "yunke.peer.rpa.v1"));
                Throwable v8_3 = ((android.content.Intent) v3_2.get(3000, java.util.concurrent.TimeUnit.MILLISECONDS));
                v4.remove(v1_4);
                return v8_3;
            } catch (Exception) {
                com.yunke.helper.rpa.PeerRpaMutex.r.remove(v1_4);
                return 0;
            } catch (Throwable v8_5) {
                com.yunke.helper.rpa.PeerRpaMutex.r.remove(v1_4);
                throw v8_5;
            }
        } else {
            com.yunke.util.j.a("PeerRpaMutex", "对端无协议receiver(未装/老版本)，按空闲放行");
            return 0;
        }
    }

    public final android.content.Intent a(android.content.Context p10, android.content.Intent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "ctx");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "ping");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getStringExtra("secret"), "yunke.peer.rpa.v1")) {
            String v4 = p11.getStringExtra("nonce");
            if (v4 != null) {
                android.content.Intent v11_1 = p11.getStringExtra("from");
                if (v11_1 != null) {
                    String v3_1 = this.c();
                    return new android.content.Intent("com.yunke.peer.rpa.PONG").setPackage(v11_1).putExtra("nonce", v4).putExtra("secret", "yunke.peer.rpa.v1").putExtra("busy", ((Boolean) v3_1.component1()).booleanValue()).putExtra("label", ((String) v3_1.component2())).putExtra("claimTs", com.yunke.helper.rpa.PeerRpaMutex.q).putExtra("from", p10.getPackageName());
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void b(android.content.Intent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pong");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p3.getStringExtra("secret"), "yunke.peer.rpa.v1")) {
            java.util.concurrent.CompletableFuture v0_1 = p3.getStringExtra("nonce");
            if (v0_1 != null) {
                java.util.concurrent.CompletableFuture v0_3 = ((java.util.concurrent.CompletableFuture) com.yunke.helper.rpa.PeerRpaMutex.r.get(v0_1));
                if (v0_3 != null) {
                    v0_3.complete(p3);
                }
            }
        }
        return;
    }

    public final kotlin.Pair c()
    {
        if ((!com.yunke.helper.script.Script.a.o()) && ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) && (!com.yunke.util.TaskAutoManager.a.k()))) {
            if ((com.yunke.helper.rpa.PeerRpaMutex.q <= 0) || ((System.currentTimeMillis() - com.yunke.helper.rpa.PeerRpaMutex.q) >= 60000)) {
                return kotlin.TuplesKt.to(Boolean.FALSE, "idle");
            } else {
                return kotlin.TuplesKt.to(Boolean.TRUE, "claim");
            }
        } else {
            return kotlin.TuplesKt.to(Boolean.TRUE, "run");
        }
    }

    public final com.yunke.helper.rpa.PeerRpaMutex$State d(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "ctx");
        com.yunke.helper.rpa.PeerRpaMutex.q = System.currentTimeMillis();
        long v2_4 = this.e(p8);
        if (v2_4 != 0) {
            if (v2_4.getBooleanExtra("busy", 0)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getStringExtra("label"), "claim")) {
                    this.f();
                    String v0_1 = v2_4.getStringExtra("label");
                    if (v0_1 == null) {
                        v0_1 = "run";
                    }
                    return new com.yunke.helper.rpa.PeerRpaMutex$State$Busy(v0_1);
                } else {
                    long v3_5 = v2_4.getLongExtra("claimTs", 0);
                    String v1_3 = v2_4.getStringExtra("from");
                    if (v1_3 == null) {
                        v1_3 = "com.android.tback";
                    }
                    if (com.yunke.helper.rpa.PeerRpaMutex.q >= v3_5) {
                        if ((com.yunke.helper.rpa.PeerRpaMutex.q != v3_5) || (p8.getPackageName().compareTo(v1_3) >= 0)) {
                            this.f();
                            return new com.yunke.helper.rpa.PeerRpaMutex$State$Busy("claim");
                        } else {
                        }
                    }
                    return com.yunke.helper.rpa.PeerRpaMutex$State$Free.a;
                }
            } else {
            }
        }
        return com.yunke.helper.rpa.PeerRpaMutex$State$Free.a;
    }

    public final void f()
    {
        com.yunke.helper.rpa.PeerRpaMutex.q = 0;
        return;
    }
}
