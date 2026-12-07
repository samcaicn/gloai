package com.yunke.aivoicerecorder.data.recording;
public final class RecordingService extends android.app.Service implements e4.b {
    public static final synthetic int P;
    public volatile long A;
    public volatile long B;
    public volatile boolean C;
    public J4.o0 D;
    public J4.o0 E;
    public J4.o0 F;
    public volatile long G;
    public volatile long H;
    public volatile long I;
    public volatile int J;
    public volatile long K;
    public volatile long L;
    public volatile int M;
    public volatile boolean N;
    public volatile long O;
    public volatile c4.h d;
    public final Object e;
    public boolean f;
    public t3.e g;
    public v3.b h;
    public r3.d i;
    public u3.g j;
    public u3.J0 k;
    public u3.N l;
    public O3.a m;
    public final java.util.concurrent.ExecutorService n;
    public final O4.c o;
    public J4.o0 p;
    public J4.o0 q;
    public t3.a r;
    public String s;
    public String t;
    public volatile boolean u;
    public J4.o0 v;
    public t3.t w;
    public final Object x;
    public String y;
    public volatile boolean z;

    public RecordingService()
    {
        this.e = new Object();
        this.f = 0;
        long v0_1 = java.util.concurrent.Executors.newSingleThreadExecutor(new W3.C(3));
        this.n = v0_1;
        J4.p0 v1_0 = J4.x.b();
        z4.j.e("controlExecutor", v0_1);
        this.o = J4.x.a(m1.a.s(v1_0, new J4.T(v0_1)));
        this.x = new Object();
        this.y = "phone";
        this.L = -1;
        return;
    }

    public final void a(String p17)
    {
        this.A = 0;
        this.B = android.os.SystemClock.elapsedRealtime();
        this.C = 0;
        this.N = 0;
        this.d();
        this.g();
        this.e();
        this.H = 0;
        this.J = 0;
        this.I = 0;
        this.e();
        M4.a0 v4_1 = this.j().a;
        do {
            boolean v5_0 = v4_1.getValue();
            Boolean v6_1 = ((z3.c) v5_0);
            z4.j.f("it", v6_1);
            Boolean v6_2 = this.h;
            if (v6_2 == null) {
                z4.j.j("settings");
                throw 0;
            } else {
            }
        } while(!v4_1.i(v5_0, new z3.c(p17, z3.b.RECORDING, v6_1.c, ((Boolean) v6_2.b.getValue()).booleanValue(), 0, v6_1.n, 8048)));
        this.l(this.b(0, 0));
        boolean v1_2 = this.p;
        if (v1_2) {
            v1_2.d(0);
        }
        this.p = J4.x.r(this.o, 0, new t3.Y(this, 0), 3);
        boolean v1_5 = this.q;
        if (v1_5) {
            v1_5.d(0);
        }
        this.q = J4.x.r(this.o, 0, new t3.T(this, 0), 3);
        if (((z3.c) this.j().b.d.getValue()).h) {
            this.q();
        }
        return;
    }

    public final android.app.Notification b(long p21, boolean p23)
    {
        android.app.Notification$Builder v4_0;
        String v1_33 = android.app.PendingIntent.getActivity(this, 0, new android.content.Intent(this, com.yunke.aivoicerecorder.MainActivity), 201326592);
        if (p23 == 0) {
            v4_0 = "暂停";
        } else {
            v4_0 = "继续";
        }
        boolean v5_1;
        if (p23 == 0) {
            v5_1 = "com.yunke.aivoicerecorder.recording.PAUSE";
        } else {
            v5_1 = "com.yunke.aivoicerecorder.recording.RESUME";
        }
        int v12_2;
        android.content.res.ColorStateList v6_1 = new java.util.ArrayList();
        android.os.Bundle v7_1 = new java.util.ArrayList();
        int v8_1 = new java.util.ArrayList();
        android.app.Notification v9_1 = new android.app.Notification();
        v9_1.when = System.currentTimeMillis();
        v9_1.audioStreamType = -1;
        android.os.Bundle v11_3 = new java.util.ArrayList();
        v9_1.icon = 2131165345;
        if (p23 == 0) {
            v12_2 = "正在录音";
        } else {
            v12_2 = "录音已暂停";
        }
        if (v12_2.length() > 5120) {
            v12_2 = v12_2.subSequence(0, 5120);
        }
        String v13_4 = m.d.j(p21);
        if (v13_4.length() > 5120) {
            v13_4 = v13_4.subSequence(0, 5120);
        }
        int v2_3;
        v9_1.flags = (v9_1.flags | 10);
        boolean v5_11 = android.app.PendingIntent.getService(this, 1, new android.content.Intent(this, com.yunke.aivoicerecorder.data.recording.RecordingService).setAction(v5_1), 201326592);
        z4.j.e("getService(...)", v5_11);
        v6_1.add(new l1.b(v4_0, v5_11));
        int v3_3 = android.app.PendingIntent.getService(this, 2, new android.content.Intent(this, com.yunke.aivoicerecorder.data.recording.RecordingService).setAction("com.yunke.aivoicerecorder.recording.STOP"), 201326592);
        z4.j.e("getService(...)", v3_3);
        v6_1.add(new l1.b("结束", v3_3));
        new java.util.ArrayList();
        int v3_6 = new android.os.Bundle();
        String v10_5 = "recording_service";
        android.app.Notification$Builder v4_7 = new android.app.Notification$Builder(this, "recording_service");
        String v22_0 = 2;
        android.app.Notification$Builder vtmp19 = v4_7.setWhen(v9_1.when).setSmallIcon(v9_1.icon, v9_1.iconLevel).setContent(v9_1.contentView).setTicker(v9_1.tickerText, 0).setVibrate(v9_1.vibrate).setLights(v9_1.ledARGB, v9_1.ledOnMS, v9_1.ledOffMS);
        if ((v9_1.flags & 2) == 0) {
            v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        int v2_6;
        android.app.Notification v0_2 = vtmp19.setOngoing(v2_3);
        if ((v9_1.flags & 8) == 0) {
            v2_6 = 0;
        } else {
            v2_6 = 1;
        }
        int v2_9;
        android.app.Notification v0_3 = v0_2.setOnlyAlertOnce(v2_6);
        if ((v9_1.flags & 16) == 0) {
            v2_9 = 0;
        } else {
            v2_9 = 1;
        }
        String v1_4;
        android.app.Notification$Builder vtmp28 = v0_3.setAutoCancel(v2_9).setDefaults(v9_1.defaults).setContentTitle(v12_2).setContentText(v13_4).setContentInfo(0).setContentIntent(v1_33).setDeleteIntent(v9_1.deleteIntent);
        if ((v9_1.flags & 128) == 0) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        vtmp28.setFullScreenIntent(0, v1_4).setNumber(0).setProgress(0, 0, 0);
        v4_7.setLargeIcon(0);
        v4_7.setSubText(0).setUsesChronometer(0).setPriority(0);
        android.app.Notification v0_15 = v6_1.size();
        String v1_6 = 0;
        while (v1_6 < v0_15) {
            android.content.res.ColorStateList v19;
            int v18_3;
            android.app.Notification v0_32;
            String v1_16 = (v1_6 + 1);
            boolean v5_8 = ((l1.b) v6_1.get(v1_6));
            String v13_2 = v5_8.b;
            l1.b v14_3 = v5_8.c;
            android.os.Bundle v15_2 = v5_8.a;
            int v23_1 = v0_15;
            if (v13_2 == null) {
                v18_3 = v1_16;
                v19 = v6_1;
                v0_32 = 0;
            } else {
                android.app.Notification v0_33 = v13_2.a;
                switch (v0_33) {
                    case -1:
                        v18_3 = v1_16;
                        v19 = v6_1;
                        v0_32 = ((android.graphics.drawable.Icon) v13_2.b);
                        break;
                    case 0:
                    default:
                        throw new IllegalArgumentException("Unknown type");
                        break;
                    case 1:
                        v18_3 = v1_16;
                        v19 = v6_1;
                        v0_32 = android.graphics.drawable.Icon.createWithBitmap(((android.graphics.Bitmap) v13_2.b));
                        break;
                    case 2:
                        android.app.Notification v0_51;
                        v18_3 = v1_16;
                        v19 = v6_1;
                        if (v0_33 != -1) {
                            if (v0_33 != v22_0) {
                                String v1_27 = new StringBuilder("called getResPackage() on ");
                                v1_27.append(v13_2);
                                throw new IllegalStateException(v1_27.toString());
                            } else {
                                android.app.Notification v0_49 = v13_2.j;
                                if ((v0_49 != null) && (!android.text.TextUtils.isEmpty(v0_49))) {
                                    v0_51 = v13_2.j;
                                } else {
                                    v0_51 = ((String) v13_2.b).split(":", -1)[0];
                                }
                            }
                        } else {
                            v0_51 = ((android.graphics.drawable.Icon) v13_2.b).getResPackage();
                        }
                        v0_32 = android.graphics.drawable.Icon.createWithResource(v0_51, v13_2.e);
                        break;
                    case 3:
                        v18_3 = v1_16;
                        v19 = v6_1;
                        v0_32 = android.graphics.drawable.Icon.createWithData(((byte[]) v13_2.b), v13_2.e, v13_2.f);
                        break;
                    case 4:
                        v18_3 = v1_16;
                        v0_32 = android.graphics.drawable.Icon.createWithContentUri(((String) v13_2.b));
                        v19 = v6_1;
                        break;
                    case 5:
                        v18_3 = v1_16;
                        v0_32 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(((android.graphics.Bitmap) v13_2.b));
                        break;
                    case 6:
                        android.app.Notification v0_38;
                        v18_3 = v1_16;
                        if (v0_33 != -1) {
                            if ((v0_33 != 4) && (v0_33 != 6)) {
                                String v1_21 = new StringBuilder("called getUri() on ");
                                v1_21.append(v13_2);
                                throw new IllegalStateException(v1_21.toString());
                            } else {
                                v0_38 = android.net.Uri.parse(((String) v13_2.b));
                            }
                        } else {
                            v0_38 = ((android.graphics.drawable.Icon) v13_2.b).getUri();
                        }
                        v0_32 = android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(v0_38);
                        break;
                }
                android.content.res.ColorStateList v6_8 = v13_2.g;
                if (v6_8 != null) {
                    v0_32.setTintList(v6_8);
                }
                android.content.res.ColorStateList v6_9 = v13_2.h;
                if (v6_9 != androidx.core.graphics.drawable.IconCompat.k) {
                    v0_32.setTintMode(v6_9);
                }
            }
            android.app.Notification v0_61;
            String v1_31 = new android.app.Notification$Action$Builder(v0_32, v5_8.e, v5_8.f);
            if (v15_2 == null) {
                v0_61 = new android.os.Bundle();
            } else {
                v0_61 = new android.os.Bundle(v15_2);
            }
            v0_61.putBoolean("android.support.allowGeneratedReplies", v14_3);
            v1_31.setAllowGeneratedReplies(v14_3);
            v0_61.putInt("android.support.action.semanticAction", 0);
            v1_31.setSemanticAction(0);
            v1_31.setContextual(0);
            if (android.os.Build$VERSION.SDK_INT >= 31) {
                l1.c.a(v1_31);
            }
            v0_61.putBoolean("android.support.action.showsUserInterface", v5_8.d);
            v1_31.addExtras(v0_61);
            v4_7.addAction(v1_31.build());
            v0_15 = v23_1;
            v1_6 = v18_3;
            v6_1 = v19;
            v22_0 = 2;
        }
        v4_7.setShowWhen(1);
        v4_7.setLocalOnly(0);
        v4_7.setGroup(0);
        v4_7.setSortKey(0);
        v4_7.setGroupSummary(0);
        v4_7.setCategory("service");
        v4_7.setColor(0);
        v4_7.setVisibility(0);
        v4_7.setPublicVersion(0);
        v4_7.setSound(v9_1.sound, v9_1.audioAttributes);
        if (!v11_3.isEmpty()) {
            android.app.Notification v0_20 = v11_3.size();
            String v1_9 = 0;
            while (v1_9 < v0_20) {
                boolean v5_5 = v11_3.get(v1_9);
                v1_9++;
                v4_7.addPerson(((String) v5_5));
            }
        }
        android.os.Bundle v16_0;
        android.app.Notification v0_22;
        String v22_1;
        if (v8_1.size() <= 0) {
            v16_0 = v7_1;
            v22_1 = "recording_service";
            v0_22 = 0;
        } else {
            v0_22 = new android.os.Bundle();
            boolean v5_3 = v0_22.getBundle("android.car.EXTENSIONS");
            if (!v5_3) {
                v5_3 = new android.os.Bundle();
            }
            android.content.res.ColorStateList v6_3 = new android.os.Bundle(v5_3);
            android.os.Bundle v11_1 = new android.os.Bundle();
            int v12_0 = 0;
            while (v12_0 < v8_1.size()) {
                int v8_2;
                int v18_1;
                String v13_1 = Integer.toString(v12_0);
                l1.b v14_2 = ((l1.b) v8_1.get(v12_0));
                android.os.Bundle v15_1 = new android.os.Bundle();
                android.os.Bundle v16_1 = v7_1;
                int v18_0 = v14_2.b;
                android.os.Bundle v7_3 = v14_2.a;
                if (v18_0 == 0) {
                    v18_1 = v8_1;
                    v8_2 = 0;
                } else {
                    v18_1 = v8_1;
                    v8_2 = v18_0.b();
                }
                int v8_6;
                String v22_3 = v10_5;
                v15_1.putInt("icon", v8_2);
                v15_1.putCharSequence("title", v14_2.e);
                v15_1.putParcelable("actionIntent", v14_2.f);
                if (v7_3 == null) {
                    v8_6 = new android.os.Bundle();
                } else {
                    v8_6 = new android.os.Bundle(v7_3);
                }
                v8_6.putBoolean("android.support.allowGeneratedReplies", v14_2.c);
                v15_1.putBundle("extras", v8_6);
                v15_1.putParcelableArray("remoteInputs", 0);
                v15_1.putBoolean("showsUserInterface", v14_2.d);
                v15_1.putInt("semanticAction", 0);
                v11_1.putBundle(v13_1, v15_1);
                v12_0++;
                v10_5 = v22_3;
                v7_1 = v16_1;
                v8_1 = v18_1;
            }
            v16_0 = v7_1;
            v22_1 = v10_5;
            v5_3.putBundle("invisible_actions", v11_1);
            v6_3.putBundle("invisible_actions", v11_1);
            v0_22.putBundle("android.car.EXTENSIONS", v5_3);
            v3_6.putBundle("android.car.EXTENSIONS", v6_3);
        }
        v4_7.setExtras(v0_22);
        v4_7.setRemoteInputHistory(0);
        v4_7.setBadgeIconType(0);
        v4_7.setSettingsText(0);
        v4_7.setShortcutId(0);
        v4_7.setTimeoutAfter(0);
        v4_7.setGroupAlertBehavior(0);
        if (!android.text.TextUtils.isEmpty(v22_1)) {
            v4_7.setSound(0).setDefaults(0).setLights(0, 0, 0).setVibrate(0);
        }
        int v2_19 = v16_0.iterator();
        if (v2_19.hasNext()) {
            v2_19.next().getClass();
            throw new ClassCastException();
        } else {
            v4_7.setAllowSystemGeneratedContextualActions(1);
            v4_7.setBubbleMetadata(0);
            if (android.os.Build$VERSION.SDK_INT >= 36) {
                l1.d.e(v4_7);
            }
            v4_7.setVibrate(0);
            v4_7.setSound(0);
            String v1_13 = (v9_1.defaults & -4);
            v9_1.defaults = v1_13;
            v4_7.setDefaults(v1_13);
            if (android.text.TextUtils.isEmpty(0)) {
                v4_7.setGroup("silent");
            }
            v4_7.setGroupAlertBehavior(1);
            android.app.Notification v0_31 = v4_7.build();
            z4.j.e("build(...)", v0_31);
            return v0_31;
        }
    }

    public final Object c()
    {
        if (this.d == null) {
            if (this.d == null) {
                this.d = new c4.h(this);
            }
        }
        return this.d.c();
    }

    public final void d()
    {
        J4.o0 v0 = this.D;
        if (v0 != null) {
            v0.d(0);
        }
        this.D = 0;
        return;
    }

    public final void e()
    {
        J4.o0 v0 = this.F;
        if (v0 != null) {
            v0.d(0);
        }
        this.F = 0;
        return;
    }

    public final void f()
    {
        O4.c v0_0 = this.v;
        if (v0_0 != null) {
            v0_0.d(0);
        }
        this.v = 0;
        O4.c v0_2 = this.w;
        if (v0_2 != null) {
            Object v2_3 = v0_2.k;
            if (v2_3 != null) {
                v2_3.d(0);
            }
            v0_2.k = 0;
            Object v2_0 = v0_2.j;
            if (v2_0 != null) {
                v2_0.d(0);
            }
            v0_2.j = 0;
            try {
                v0_2.e.n();
                try {
                    Throwable v3_0 = v0_2.h;
                } catch (Throwable v3_1) {
                    L4.m.r(v3_1);
                    v0_2.h = 0;
                    try {
                        v0_2.a.delete();
                    } catch (Throwable v3_3) {
                        L4.m.r(v3_3);
                    }
                    J4.x.d(v0_2.f, 0);
                } catch (Throwable v4_1) {
                    throw v4_1;
                }
                if (v3_0 == null) {
                } else {
                    v3_0.close();
                }
            } catch (Object v2_2) {
                L4.m.r(v2_2);
            }
        }
        this.w = 0;
        return;
    }

    public final void g()
    {
        J4.o0 v0 = this.E;
        if (v0 != null) {
            v0.d(0);
        }
        this.E = 0;
        return;
    }

    public final long h()
    {
        long v0_0 = this.A;
        long v4_0 = 0;
        if (this.B > 0) {
            v4_0 = (android.os.SystemClock.elapsedRealtime() - this.B);
        }
        return (v0_0 + v4_0);
    }

    public final Object i(q4.c p66)
    {
        Integer v2_1;
        com.yunke.aivoicerecorder.data.recording.RecordingService v1_0 = this;
        if (!(p66 instanceof t3.K)) {
            v2_1 = new t3.K(this, p66);
        } else {
            v2_1 = ((t3.K) p66);
            int v3_20 = ((t3.K) p66).t;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((t3.K) p66).t = (v3_20 - -2147483648);
            }
        }
        int v13_8;
        int v3_14;
        java.util.List v9_2;
        java.util.List v9_3;
        Object v0_1;
        String v59;
        String v4_8;
        java.util.List v14_2;
        java.util.List v9_6;
        int v5_2;
        java.util.List v14_3;
        long v12_6;
        long v8_1;
        int v3_21;
        String v4_12;
        Object v0_42;
        long v8_3;
        long v10_31;
        int v6_1;
        long v8_4;
        int v15_2;
        Integer v2_27;
        Integer v2_46;
        Object v0_47;
        long v7_11;
        int v15_5;
        int v6_23;
        int v5_11;
        long v7_12;
        long v8_9;
        int v3_10;
        int v13_5;
        int v43_0;
        boolean v17_1;
        String v4_2;
        int v13_6;
        int v5_14;
        Integer v60;
        int v11_0 = v2_1;
        Object v0_9 = v11_0.r;
        long v12_1 = p4.a.d;
        Integer v2_11 = v11_0.t;
        if (v2_11 == null) {
            L4.m.K(v0_9);
            this.u = 1;
            Object v0_29 = this.v;
            if ((v0_29 == null) || (v0_29.b() != 1)) {
                v4_2 = 0;
            } else {
                v4_2 = 1;
            }
            if (v4_2 != null) {
                this.f();
            }
            if (v4_2 == null) {
                this.s();
                this.C = 0;
                this.d();
                this.g();
                this.e();
                this.H = 0;
                this.J = 0;
                this.I = 0;
                this.e();
                if (this.B > 0) {
                    this.A = this.h();
                }
                this.B = 0;
                Integer v2_36 = this.A;
                v6_1 = this.s;
                v5_2 = this.t;
                Object v0_49 = this.j().a;
                while(true) {
                    long v7_14 = v0_49.getValue();
                    long v8_8 = ((z3.c) v7_14);
                    z4.j.f("it", v8_8);
                    int v24_1 = v2_36;
                    v8_1 = v24_1;
                    if (v0_49.i(v7_14, z3.c.a(v8_8, z3.b.SAVING, v24_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16373))) {
                        break;
                    }
                    v2_36 = v8_1;
                }
                if (((z3.c) this.j().b.d.getValue()).k != z3.a.LIVE) {
                    v0_1 = 0;
                } else {
                    v0_1 = 1;
                }
                this.r();
                if (v0_1 == null) {
                    Integer v18_0;
                    int v13_2;
                    Object v0_17;
                    long v8_2 = v4_2;
                    int v3_6 = v8_1;
                    long v7_1 = v0_1;
                    int v15_0 = v5_2;
                    java.util.List v9_1 = v6_1;
                    int v5_3 = ((z3.c) this.j().b.d.getValue()).l;
                    Object v0_16 = this.r;
                    if (v0_16 == null) {
                        v13_2 = 0;
                        v18_0 = 5000;
                        v0_17 = 0;
                    } else {
                        v18_0 = 5000;
                        try {
                            Object v0_19 = new Long(v0_16.stop());
                        } catch (Object v0_20) {
                            v0_19 = L4.m.r(v0_20);
                        }
                        int v6_3 = new Long(0);
                        if ((v0_19 instanceof k4.j)) {
                            v0_19 = v6_3;
                        }
                        Object v0_22;
                        long v21_0 = ((Number) v0_19).longValue();
                        this.r = 0;
                        if (v15_0 == 0) {
                            v0_22 = 0;
                        } else {
                            v0_22 = new java.io.File(v15_0);
                        }
                        if ((v21_0 < 5000) || ((v0_22 == null) || ((!v0_22.exists()) || (v0_22.length() <= 44)))) {
                            int v6_7 = 0;
                        } else {
                            v6_7 = 1;
                        }
                        if ((v6_7 == 0) && (v0_22 != null)) {
                            if (!v0_22.exists()) {
                                v0_22 = 0;
                            }
                            if (v0_22 != null) {
                                v0_22.delete();
                            }
                        }
                        v0_17 = v6_7;
                        v13_2 = v21_0;
                    }
                    if ((v9_1 == null) || (v15_0 == 0)) {
                        v43_0 = 1;
                    } else {
                        if (v0_17 == null) {
                            Object v0_28;
                            int v57_0 = v3_6;
                            long v25_1 = v13_2;
                            v43_0 = 1;
                            this.k().h(v9_1);
                            if ((v57_0 >= v18_0) && ((1 > v25_1) || (v25_1 >= v18_0))) {
                                v0_28 = "录音保存失败，请重试";
                            } else {
                                v0_28 = "录音时长过短，未保存";
                            }
                            this.j().a(new t3.b(v0_28));
                        } else {
                            int v6_13 = ((z3.c) this.j().b.d.getValue()).e;
                            Integer v2_23 = ((z3.c) this.j().b.d.getValue()).f;
                            long v10_7 = ((z3.c) this.j().b.d.getValue()).g;
                            Integer v18_1 = ((z3.c) this.j().b.d.getValue()).n;
                            com.yunke.aivoicerecorder.data.recording.RecordingService v1_8 = new java.io.File(v15_0);
                            v11_0.j = v9_1;
                            v11_0.k = v15_0;
                            v11_0.l = v5_3;
                            v11_0.m = v6_13;
                            v11_0.n = v2_23;
                            v11_0.g = v8_2;
                            v11_0.h = v3_6;
                            v11_0.p = v7_1;
                            v11_0.q = v0_17;
                            v11_0.i = v13_2;
                            int v24_0 = v7_1;
                            v11_0.t = 2;
                            int v19_2 = v0_17;
                            long v25_2 = v13_2;
                            long v20_0 = v15_0;
                            int v15_1 = 1;
                            v17_1 = 0;
                            v13_5 = v2_23;
                            Integer v2_24 = v5_3;
                            java.util.List v14_1 = v6_13;
                            v1_0 = this;
                            this.k().j(v9_1, new t3.I(this, v2_24, v3_6, v1_8, v18_1));
                            Object v0_38 = ((Iterable) this.k().n.d.getValue()).iterator();
                            while (v0_38.hasNext()) {
                                int v5_6 = v0_38.next();
                                if (z4.j.a(((com.yunke.aivoicerecorder.domain.model.Recording) v5_6).a, v9_1)) {
                                }
                                Integer v18_2;
                                int v57_1;
                                com.yunke.aivoicerecorder.domain.model.Recording v28_1 = ((com.yunke.aivoicerecorder.domain.model.Recording) v5_6);
                                if (v28_1 == null) {
                                    v18_2 = v2_24;
                                    v57_1 = v3_6;
                                    v43_0 = 1;
                                } else {
                                    Object v0_39 = this.k();
                                    java.util.List v32_0 = l4.m.f0(l4.m.a0(l4.m.a0(v14_1, v10_7), v13_5), new B3.s0(18));
                                    int v5_10 = new java.util.ArrayList(l4.o.D(v2_24, 10));
                                    int v6_22 = v2_24.iterator();
                                    long v10_8 = 0;
                                    while (v6_22.hasNext()) {
                                        long v7_8 = v6_22.next();
                                        int v43_1 = v15_1;
                                        int v15_3 = (v10_8 + 1);
                                        if (v10_8 < 0) {
                                            l4.n.A();
                                            throw 0;
                                        } else {
                                            Integer v2_28;
                                            Integer v18_5;
                                            long v7_9 = ((z3.i) v7_8);
                                            v7_9.getClass();
                                            Integer v18_4 = H4.o.U("0");
                                            if (v18_4 == null) {
                                                v18_5 = v2_24;
                                                v2_28 = 0;
                                            } else {
                                                v18_5 = v2_24;
                                                v2_28 = Integer.valueOf((v18_4.intValue() + 1));
                                            }
                                            Integer v2_29;
                                            int v57_2 = v3_6;
                                            int v3_11 = java.util.UUID.randomUUID();
                                            int v27_2 = v6_22;
                                            String v4_4 = new StringBuilder("seg_");
                                            v4_4.append(v3_11);
                                            String v45 = v4_4.toString();
                                            if (v2_28 == null) {
                                                v2_29 = R.Z.l("说话人 ", v15_3);
                                            } else {
                                                int v3_13 = new StringBuilder("说话人 ");
                                                v3_13.append(v2_28);
                                                v2_29 = v3_13.toString();
                                            }
                                            v5_10.add(new com.yunke.aivoicerecorder.domain.model.TranscriptSegment(v45, v2_29, v7_9.b, v7_9.c, v7_9.a, 0, 0, 0, 224, 0));
                                            v10_8 = v15_3;
                                            v2_24 = v18_5;
                                            v6_22 = v27_2;
                                            v15_1 = v43_1;
                                            v3_6 = v57_2;
                                        }
                                    }
                                    v18_2 = v2_24;
                                    v57_1 = v3_6;
                                    v43_0 = v15_1;
                                    v0_39.f(new com.yunke.aivoicerecorder.domain.model.RecordingDetail(v28_1, 0, 0, v5_10, v32_0, 0, 0, 0, 0, 0, 0, 0, 0, 8166, 0));
                                }
                                if (k4.p.a != v12_1) {
                                    v5_11 = v8_2;
                                    v8_3 = v9_1;
                                    v15_2 = v14_1;
                                    v14_2 = v18_2;
                                    v2_27 = v19_2;
                                    v9_2 = v20_0;
                                    v0_42 = v24_0;
                                    v3_10 = v25_2;
                                    v6_23 = v57_1;
                                    long v10_11 = v1_0.h;
                                    if (v10_11 == 0) {
                                        long v12_2 = v17_1;
                                        z4.j.j("settings");
                                        throw v12_2;
                                    } else {
                                        if ((!((Boolean) v10_11.c.getValue()).booleanValue()) || (v14_2.isEmpty())) {
                                            v3_14 = v8_3;
                                            v5_14 = v6_23;
                                            v4_8 = v9_2;
                                            v8_4 = v13_5;
                                            v7_11 = v15_2;
                                            v1_0.j().a(new t3.c(v3_14, v4_8, v5_14, v7_11, v8_4));
                                            Object v0_63 = v1_0.k;
                                            if (v0_63 == null) {
                                                z4.j.j("voiceUploadManager");
                                                throw 0;
                                            } else {
                                                if (v0_63.g.add(v3_14)) {
                                                    J4.x.r(v0_63.f, 0, new u3.D0(v0_63, v3_14, 0), 3);
                                                }
                                            }
                                        } else {
                                            long v10_22 = ((Iterable) v1_0.k().n.d.getValue()).iterator();
                                            while (v10_22.hasNext()) {
                                                Integer v18_10 = v10_22.next();
                                                if (!z4.j.a(((com.yunke.aivoicerecorder.domain.model.Recording) v18_10).a, v8_3)) {
                                                }
                                                long v10_28 = ((com.yunke.aivoicerecorder.domain.model.Recording) v18_10);
                                                long v20_1 = v12_1;
                                                long v12_4 = v1_0.j;
                                                if (v12_4 == 0) {
                                                    z4.j.j("aiUploader");
                                                    throw v17_1;
                                                } else {
                                                    long v12_5;
                                                    Integer v18_11 = v12_4;
                                                    if (v10_28 == 0) {
                                                        v12_5 = v17_1;
                                                    } else {
                                                        v12_5 = v10_28.b;
                                                    }
                                                    if (v12_5 == 0) {
                                                        v12_5 = "";
                                                    }
                                                    int v3_15;
                                                    long v23_1 = v3_10;
                                                    if (v10_28 == 0) {
                                                        v3_15 = 0;
                                                    } else {
                                                        v3_15 = v10_28.e;
                                                    }
                                                    v11_0.j = v8_3;
                                                    v11_0.k = v9_2;
                                                    v11_0.l = v14_2;
                                                    v11_0.m = v15_2;
                                                    v11_0.n = v13_5;
                                                    v11_0.o = v10_28;
                                                    v11_0.g = v5_11;
                                                    v11_0.h = v6_23;
                                                    v11_0.p = v0_42;
                                                    v11_0.q = v2_27;
                                                    int v19_5 = v2_27;
                                                    long v21_1 = v3_15;
                                                    v11_0.i = v23_1;
                                                    v11_0.t = 3;
                                                    String v4_10 = v10_28;
                                                    long v10_30 = new java.util.ArrayList(l4.o.D(v14_2, 10));
                                                    Integer v2_38 = v14_2.iterator();
                                                    while (v2_38.hasNext()) {
                                                        v10_30.add(u3.g.j(((z3.i) v2_38.next())));
                                                    }
                                                    String v16 = v5_11;
                                                    Integer v18_12 = v4_10;
                                                    String v4_11 = v8_3;
                                                    v12_6 = v9_2;
                                                    int v3_19 = v18_11.i(v4_11, v12_5, v6_23, v21_1, v10_30, v11_0);
                                                    v10_31 = v20_1;
                                                    if (v3_19 != v10_31) {
                                                        v14_3 = v4_11;
                                                        v4_12 = v14_2;
                                                        v5_14 = v6_23;
                                                        v9_3 = v15_2;
                                                        v59 = v16;
                                                        v60 = v18_12;
                                                        v7_12 = v23_1;
                                                        v15_5 = v13_5;
                                                        v13_8 = v0_42;
                                                        v0_47 = v3_19;
                                                        v3_21 = v19_5;
                                                        long v20_2;
                                                        Object v0_51 = ((String) v0_47);
                                                        if (v0_51 == null) {
                                                            v20_2 = v10_31;
                                                        } else {
                                                            v20_2 = v10_31;
                                                            android.util.Log.w("RecordingService", "AI 总结自动提交失败（详情页可重试）: ".concat(v0_51));
                                                            v1_0.k().j(v14_3, new r3.v(3));
                                                        }
                                                        if (v4_12.size() < 2) {
                                                            v7_11 = v9_3;
                                                            v4_8 = v12_6;
                                                            v3_14 = v14_3;
                                                            v8_4 = v15_5;
                                                        } else {
                                                            Object v0_55 = v1_0.j;
                                                            if (v0_55 == null) {
                                                                z4.j.j("aiUploader");
                                                                throw 0;
                                                            } else {
                                                                Integer v2_45;
                                                                Integer v2_44 = v60;
                                                                if (v2_44 == null) {
                                                                    v2_45 = v17_1;
                                                                } else {
                                                                    v2_45 = v2_44.b;
                                                                }
                                                                if (v2_45 == null) {
                                                                    v2_45 = "";
                                                                }
                                                                v11_0.j = v14_3;
                                                                v11_0.k = v12_6;
                                                                long v10_34 = v17_1;
                                                                v11_0.l = v10_34;
                                                                v11_0.m = v9_3;
                                                                v11_0.n = v15_5;
                                                                v11_0.o = v10_34;
                                                                v11_0.g = v59;
                                                                v11_0.h = v5_14;
                                                                v11_0.p = v13_8;
                                                                v11_0.q = v3_21;
                                                                v11_0.i = v7_12;
                                                                v11_0.t = 4;
                                                                int v3_27 = new java.util.ArrayList(l4.o.D(v4_12, 10));
                                                                String v4_14 = v4_12.iterator();
                                                                while (v4_14.hasNext()) {
                                                                    v3_27.add(u3.g.j(((z3.i) v4_14.next())));
                                                                }
                                                                v0_9 = v0_55.h(v14_3, v2_45, v3_27, v11_0);
                                                                v13_6 = v20_2;
                                                                if (v0_9 != v13_6) {
                                                                    v7_11 = v9_3;
                                                                    v8_9 = v12_6;
                                                                    v9_6 = v14_3;
                                                                    v2_46 = v15_5;
                                                                    Object v0_59 = ((String) v0_9);
                                                                    if (v0_59 != null) {
                                                                        android.util.Log.w("RecordingService", "章节自动提交失败（详情页可重试）: ".concat(v0_59));
                                                                        v1_0.k().j(v9_6, new r3.v(4));
                                                                    }
                                                                    v4_8 = v8_9;
                                                                    v3_14 = v9_6;
                                                                    v8_4 = v2_46;
                                                                } else {
                                                                    return v13_6;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v13_6 = v10_31;
                                                        return v13_6;
                                                    }
                                                }
                                            }
                                            v18_10 = v17_1;
                                        }
                                    }
                                } else {
                                    v13_6 = v12_1;
                                    return v13_6;
                                }
                            }
                            v5_6 = 0;
                        }
                    }
                } else {
                    v11_0.j = v6_1;
                    v11_0.k = v5_2;
                    v11_0.g = v4_2;
                    v11_0.h = v8_1;
                    v11_0.p = v0_1;
                    v11_0.t = 1;
                    if (J4.x.f(1200, v11_0) != v12_1) {
                    }
                }
            } else {
                Object v0_2 = this.s;
                Integer v2_3 = this.t;
                if (v0_2 != null) {
                    this.k().h(v0_2);
                }
                if (v2_3 != null) {
                    try {
                        String v4_0;
                        Object v0_4 = new java.io.File(v2_3);
                    } catch (Object v0_5) {
                        L4.m.r(v0_5);
                    }
                    if (!v0_4.exists()) {
                        v4_0 = 0;
                    } else {
                        v4_0 = v0_4;
                    }
                    if (v4_0 != null) {
                        v4_0.delete();
                    }
                }
                this.j().a(new t3.b("已取消本次录音"));
                Object v0_8 = this.j().a;
                do {
                    Integer v2_7 = v0_8.getValue();
                    z4.j.f("it", ((z3.c) v2_7));
                } while(!v0_8.i(v2_7, new z3.c(0, 0, 0, 0, 0, 0, 16383)));
                this.stopForeground(1);
                this.stopSelf();
                return k4.p.a;
            }
        } else {
            if (v2_11 == 1) {
                v0_1 = v11_0.p;
                Integer v2_10 = v11_0.h;
                v4_2 = v11_0.g;
                v5_2 = v11_0.k;
                v6_1 = v11_0.j;
                L4.m.K(v0_9);
                v8_1 = v2_10;
            } else {
                if (v2_11 == 2) {
                    Integer v2_34 = v11_0.i;
                    Object v0_43 = v11_0.q;
                    String v4_6 = v11_0.p;
                    int v5_12 = v11_0.h;
                    long v7_10 = v11_0.g;
                    long v10_10 = v11_0.n;
                    int v13_7 = v11_0.m;
                    v14_2 = v11_0.l;
                    int v15_4 = v11_0.k;
                    v8_3 = v11_0.j;
                    L4.m.K(v0_9);
                    v2_27 = v0_43;
                    v0_42 = v4_6;
                    v3_10 = v2_34;
                    v5_11 = v7_10;
                    v6_23 = v5_12;
                    v9_2 = v15_4;
                    v17_1 = 0;
                    v43_0 = 1;
                    v15_2 = v13_7;
                    v13_5 = v10_10;
                } else {
                    if (v2_11 == 3) {
                        int v5_18 = v11_0.i;
                        Integer v2_39 = v11_0.q;
                        long v8_6 = v11_0.p;
                        java.util.List v9_4 = v11_0.h;
                        int v13_9 = v11_0.g;
                        java.util.List v14_4 = v11_0.o;
                        v15_5 = v11_0.n;
                        long v7_13 = v11_0.m;
                        v4_12 = v11_0.l;
                        int v3_25 = v11_0.k;
                        int v19_6 = v0_9;
                        Object v0_50 = v11_0.j;
                        L4.m.K(v19_6);
                        v59 = v13_9;
                        v60 = v14_4;
                        v17_1 = 0;
                        v43_0 = 1;
                        v14_3 = v0_50;
                        v13_8 = v8_6;
                        v0_47 = v19_6;
                        v3_21 = v2_39;
                        v12_6 = v3_25;
                        v9_3 = v7_13;
                        v7_12 = v5_18;
                        v5_14 = v9_4;
                        v10_31 = v12_1;
                    } else {
                        if (v2_11 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v5_14 = v11_0.h;
                            v2_46 = v11_0.n;
                            v7_11 = v11_0.m;
                            v8_9 = v11_0.k;
                            v9_6 = v11_0.j;
                            L4.m.K(v0_9);
                            v43_0 = 1;
                        }
                    }
                }
            }
        }
        int v3_31 = v1_0.j().a;
        do {
            Object v0_66 = v3_31.getValue();
            z4.j.f("it", ((z3.c) v0_66));
        } while(!v3_31.i(v0_66, new z3.c(0, 0, 0, 0, 0, 0, 16383)));
        v1_0.stopForeground(v43_0);
        v1_0.stopSelf();
        return k4.p.a;
    }

    public final t3.e j()
    {
        int v0_1 = this.g;
        if (v0_1 == 0) {
            z4.j.j("holder");
            throw 0;
        } else {
            return v0_1;
        }
    }

    public final r3.d k()
    {
        int v0_1 = this.i;
        if (v0_1 == 0) {
            z4.j.j("store");
            throw 0;
        } else {
            return v0_1;
        }
    }

    public final void l(android.app.Notification p2)
    {
        try {
            ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager)).notify(1001, p2);
            return;
        } catch (Throwable v1_3) {
            L4.m.r(v1_3);
            return;
        }
    }

    public final void m()
    {
        if (!this.f) {
            this.f = 1;
            O3.a v0_8 = ((j3.e) ((t3.d0) this.c())).a;
            this.g = ((t3.e) v0_8.J.get());
            this.h = ((v3.b) v0_8.H.get());
            this.i = ((r3.d) v0_8.g.get());
            this.j = ((u3.g) v0_8.l.get());
            this.k = ((u3.J0) v0_8.z.get());
            this.l = ((u3.N) v0_8.O.get());
            this.m = ((O3.a) v0_8.f.get());
        }
        super.onCreate();
        return;
    }

    public final void n()
    {
        if ((this.B != 0) && (this.r != null)) {
            this.A = this.h();
            this.B = 0;
            try {
                android.app.Notification v0_0 = this.r;
            } catch (android.app.Notification v0_1) {
                L4.m.r(v0_1);
                this.s();
                this.C = 0;
                this.d();
                this.g();
                this.e();
                if ((((z3.c) this.j().b.d.getValue()).h) && (((z3.c) this.j().b.d.getValue()).k != z3.a.IDLE)) {
                    this.r();
                    android.app.Notification v0_17 = this.j().a;
                    do {
                        boolean v3_1 = v0_17.getValue();
                        z3.c v4_2 = ((z3.c) v3_1);
                        z4.j.f("it", v4_2);
                    } while(!v0_17.i(v3_1, z3.c.a(v4_2, 0, 0, 0, 0, 0, 0, 0, 0, z3.a.IDLE, 0, 0, 0, 15359)));
                }
                android.app.Notification v0_20 = this.j().a;
                do {
                    boolean v3_3 = v0_20.getValue();
                    z3.c v4_5 = ((z3.c) v3_3);
                    z4.j.f("it", v4_5);
                } while(!v0_20.i(v3_3, z3.c.a(v4_5, z3.b.PAUSED, this.A, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16373)));
                this.l(this.b(this.A, 1));
            }
            if (v0_0 == null) {
            } else {
                v0_0.e();
            }
        }
        return;
    }

    public final void o()
    {
        String v0_7 = ((z3.c) this.j().b.d.getValue());
        if ((v0_7.h) && (!this.N)) {
            String v0_1 = v0_7.k;
            if ((v0_1 != z3.a.LIVE) && (v0_1 != z3.a.CONNECTING)) {
                String v1_3 = new StringBuilder("ASR 重启恢复（status=");
                v1_3.append(v0_1);
                v1_3.append("）");
                android.util.Log.i("RecordingService", v1_3.toString());
                this.r();
                this.q();
            }
        }
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public final void onCreate()
    {
        this.m();
        S3.w v0_3 = new android.app.NotificationChannel("recording_service", "录音服务", 2);
        v0_3.setDescription("现场录音进行中的常驻通知");
        v0_3.setShowBadge(0);
        ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager)).createNotificationChannel(v0_3);
        B3.W v1_3 = this.getApplicationContext();
        z4.j.e("getApplicationContext(...)", v1_3);
        S3.w v0_2 = S3.w.E.d(v1_3);
        v0_2.g.b = new t3.H(this, 0);
        v0_2.g.c = new B3.W(8, this);
        return;
    }

    public final void onDestroy()
    {
        this.s();
        this.d();
        this.g();
        this.e();
        try {
            java.util.concurrent.ExecutorService v0_1 = this.r;
        } catch (java.util.concurrent.ExecutorService v0_2) {
            L4.m.r(v0_2);
            this.r = 0;
            try {
                this.f();
                this.r();
                try {
                    T3.j v2_0 = this.getApplicationContext();
                    z4.j.e("getApplicationContext(...)", v2_0);
                    O4.c v1_1 = S3.w.E.d(v2_0);
                    v1_1.g.b = 0;
                    v1_1.g.c = 0;
                } catch (O4.c v1_3) {
                    L4.m.r(v1_3);
                }
                J4.x.d(this.o, 0);
                this.n.shutdownNow();
                super.onDestroy();
                return;
            } catch (Throwable v4_1) {
                throw v4_1;
            }
        }
        if (v0_1 == null) {
        } else {
            v0_1.stop();
        }
    }

    public final int onStartCommand(android.content.Intent p3, int p4, int p5)
    {
        if (p3 == 0) {
            p5 = 0;
        } else {
            p5 = p3.getAction();
        }
        if (p5 != 0) {
            J4.x.r(this.o, 0, new t3.Q(this, p5, p3, 0), 3);
            return 2;
        } else {
            this.stopSelf();
            return 2;
        }
    }

    public final void p()
    {
        if (this.B == 0) {
            int v0_10 = this.r;
            if (v0_10 != 0) {
                try {
                    v0_10.c();
                } catch (int v0_11) {
                    L4.m.r(v0_11);
                }
                int v0_9;
                this.B = android.os.SystemClock.elapsedRealtime();
                if (!z4.j.a(this.y, "earphone")) {
                    v0_9 = 0;
                } else {
                    android.app.Notification v3_0 = this.getApplicationContext();
                    z4.j.e("getApplicationContext(...)", v3_0);
                    if (((S3.n) S3.w.E.d(v3_0).i.getValue()).b()) {
                    } else {
                        v0_9 = 1;
                    }
                }
                android.app.Notification v3_2 = this.j().a;
                do {
                    int v16;
                    int v6_1 = v3_2.getValue();
                    z3.c v7_1 = ((z3.c) v6_1);
                    z4.j.f("it", v7_1);
                    if (v0_9 == 0) {
                        v16 = 0;
                    } else {
                        v16 = "AI耳机尚未重连成功，当前可能没有声音录入";
                    }
                } while(!v3_2.i(v6_1, z3.c.a(v7_1, z3.b.RECORDING, 0, 0, 0, 0, 0, 0, v16, 0, 0, 0, 0, 15869)));
                android.app.Notification v3_3 = this.p;
                if (v3_3 != null) {
                    v3_3.d(0);
                }
                this.p = J4.x.r(this.o, 0, new t3.Y(this, 0), 3);
                android.app.Notification v3_6 = this.q;
                if (v3_6 != null) {
                    v3_6.d(0);
                }
                this.q = J4.x.r(this.o, 0, new t3.T(this, 0), 3);
                this.l(this.b(this.h(), 0));
                this.C = 0;
                this.d();
                this.g();
                this.e();
                this.H = 0;
                this.J = 0;
                this.I = 0;
                this.e();
                this.o();
                if (v0_9 != 0) {
                    this.t();
                }
            }
        }
        return;
    }

    public final void q()
    {
        this.z = 0;
        this.M = 0;
        this.L = -1;
        this.O = android.os.SystemClock.elapsedRealtime();
        O4.c v1_2 = this.j().a;
        do {
            t3.U v2_0 = v1_2.getValue();
            int v3_1 = ((z3.c) v2_0);
            z4.j.f("it", v3_1);
        } while(!v1_2.i(v2_0, z3.c.a(v3_1, 0, 0, 0, 0, 0, 0, 0, 0, z3.a.CONNECTING, 0, 0, 0, 15359)));
        J4.x.r(this.o, 0, new t3.U(this, 0), 3);
        return;
    }

    public final void r()
    {
        this.z = 0;
        try {
            Throwable v2_3 = this.getApplicationContext();
            z4.j.e("getApplicationContext(...)", v2_3);
            Throwable v2_4 = S3.w.E.d(v2_3);
            v2_4.o();
            v2_4.g.a = 0;
            return;
        } catch (Throwable v2_2) {
            L4.m.r(v2_2);
            return;
        }
    }

    public final void s()
    {
        J4.o0 v0_0 = this.p;
        if (v0_0 != null) {
            v0_0.d(0);
        }
        this.p = 0;
        J4.o0 v0_1 = this.q;
        if (v0_1 != null) {
            v0_1.d(0);
        }
        this.q = 0;
        return;
    }

    public final void t()
    {
        this.d();
        this.D = J4.x.r(this.o, 0, new t3.Z(this, 0), 3);
        return;
    }
}
