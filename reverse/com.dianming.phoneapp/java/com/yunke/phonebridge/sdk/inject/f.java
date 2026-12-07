package com.yunke.phonebridge.sdk.inject;
public class f {
    private static final String h = "InjectSdk";
    private static volatile com.yunke.phonebridge.sdk.inject.f i;
    private final android.content.Context a;
    private final String b;
    private final android.os.Handler c;
    private final java.util.Map d;
    private com.yunke.phonebridge.sdk.inject.f$a e;
    private boolean f;
    private com.yunke.phonebridge.sdk.g g;

    private f(android.content.Context p3)
    {
        this.c = new android.os.Handler(android.os.Looper.getMainLooper());
        this.d = new java.util.concurrent.ConcurrentHashMap();
        this.f = 0;
        String v3_1 = p3.getApplicationContext();
        this.a = v3_1;
        this.b = v3_1.getPackageName();
        this.B();
        return;
    }

    private void B()
    {
        if (!this.f) {
            try {
                this.e = new com.yunke.phonebridge.sdk.inject.f$a(this, this.c);
                this.a.getContentResolver().registerContentObserver(com.yunke.phonebridge.sdk.inject.b.a(), 1, this.e);
                this.f = 1;
                String v0_2 = new StringBuilder();
                v0_2.append("ContentObserver registered for package: ");
                v0_2.append(this.b);
                this.y(v0_2.toString());
                return;
            } catch (Exception) {
                this.y("Failed to register ContentObserver");
            }
        }
        return;
    }

    private void D(String p2, com.yunke.phonebridge.sdk.inject.d p3)
    {
        if (p3 != null) {
            this.d.put(p2, p3);
        }
        return;
    }

    public static synthetic void a(com.yunke.phonebridge.sdk.inject.d p0, String p1, com.yunke.phonebridge.sdk.inject.c p2)
    {
        p0.a(p1, p2);
        return;
    }

    static synthetic void b(com.yunke.phonebridge.sdk.inject.f p0, String p1)
    {
        p0.y(p1);
        return;
    }

    static synthetic void c(com.yunke.phonebridge.sdk.inject.f p0, String p1)
    {
        p0.z(p1);
        return;
    }

    private boolean d(String p7, android.os.Bundle p8)
    {
        p8.putString("package_name", this.b);
        android.os.Bundle v3_0 = this.a.getContentResolver().call(com.yunke.phonebridge.sdk.inject.b.c(p7), p7, 0, p8);
        if (v3_0 == null) {
            String v8_2 = new StringBuilder();
            v8_2.append("callProvider method: ");
            v8_2.append(p7);
            v8_2.append(" failed: result is null");
            this.y(v8_2.toString());
            return 0;
        } else {
            boolean v4_2 = v3_0.getBoolean("enqueued_success", 0);
            String v5_2 = v3_0.getString("message", "");
            String v8_5 = v3_0.getString("task_id", p8.getString("task_id", ""));
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("callProvider Task ");
            v0_4.append(v8_5);
            v0_4.append(" enqueued: ");
            v0_4.append(v4_2);
            v0_4.append(", packageName=");
            v0_4.append(this.b);
            v0_4.append(", message=");
            v0_4.append(v5_2);
            this.y(v0_4.toString());
            return v4_2;
        }
    }

    private android.os.Bundle e(String p4, android.os.Bundle p5)
    {
        try {
            p5.putString("package_name", this.b);
            String v4_1 = this.a.getContentResolver().call(com.yunke.phonebridge.sdk.inject.b.c(p4), p4, 0, p5);
            return v4_1;
        } catch (Exception v5_1) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("callProviderForResult failed: ");
            v1_2.append(v4_1);
            v1_2.append(", error: ");
            v1_2.append(v5_1.getMessage());
            this.y(v1_2.toString());
            return 0;
        }
    }

    private void f(String p4, com.yunke.phonebridge.sdk.inject.c p5)
    {
        com.yunke.phonebridge.sdk.inject.d v0_2 = ((com.yunke.phonebridge.sdk.inject.d) this.d.remove(p4));
        if (v0_2 != null) {
            this.c.post(new com.yunke.phonebridge.sdk.inject.e(v0_2, p4, p5));
        }
        return;
    }

    public static com.yunke.phonebridge.sdk.inject.f l(android.content.Context p2)
    {
        if (com.yunke.phonebridge.sdk.inject.f.i == null) {
            if (com.yunke.phonebridge.sdk.inject.f.i == null) {
                com.yunke.phonebridge.sdk.inject.f.i = new com.yunke.phonebridge.sdk.inject.f(p2);
            }
        }
        return com.yunke.phonebridge.sdk.inject.f.i;
    }

    private android.os.Bundle n()
    {
        int v0_3 = this.e("get_screen_size", new android.os.Bundle());
        if ((v0_3 == 0) || (!v0_3.getBoolean("success", 0))) {
            return 0;
        } else {
            return v0_3;
        }
    }

    private void y(String p2)
    {
        com.yunke.phonebridge.sdk.g v0 = this.g;
        if (v0 != null) {
            v0.a(p2);
        }
        return;
    }

    private void z(String p10)
    {
        try {
            StringBuilder v1_1 = this.a.getContentResolver().query(com.yunke.phonebridge.sdk.inject.b.b(p10), 0, 0, 0, 0);
        } catch (String v0_12) {
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("queryAndCallback failed for task ");
            v1_3.append(p10);
            v1_3.append(", error: ");
            v1_3.append(v0_12.getMessage());
            this.y(v1_3.toString());
            return;
        }
        if (v1_1 == null) {
            return;
        } else {
            if (v1_1.moveToFirst()) {
                String v0_2 = v1_1.getColumnIndex("task_id");
                String v2_1 = v1_1.getColumnIndex("success");
                String v3_1 = v1_1.getColumnIndex("message");
                String v4_1 = v1_1.getColumnIndex("action_type");
                com.yunke.phonebridge.sdk.inject.c v5_1 = v1_1.getColumnIndex("package_name");
                String v0_4 = v1_1.getString(v0_2);
                int v6 = 1;
                if (v1_1.getInt(v2_1) != 1) {
                    v6 = 0;
                } else {
                }
                String v4_2;
                String v2_3 = v1_1.getString(v3_1);
                String v3_2 = v1_1.getInt(v4_1);
                if (v5_1 < null) {
                    v4_2 = "";
                } else {
                    v4_2 = v1_1.getString(v5_1);
                }
                if (this.b.equals(v4_2)) {
                    com.yunke.phonebridge.sdk.inject.c v5_5 = new com.yunke.phonebridge.sdk.inject.c(v3_2, v6, v2_3, v4_2);
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("queryAndCallback Task ");
                    v8_1.append(v0_4);
                    v8_1.append(" [");
                    v8_1.append(v4_2);
                    v8_1.append("] executed: success=");
                    v8_1.append(v6);
                    v8_1.append(", actionType=");
                    v8_1.append(v3_2);
                    v8_1.append(", message=");
                    v8_1.append(v2_3);
                    this.y(v8_1.toString());
                    this.f(v0_4, v5_5);
                } else {
                    String v2_7 = new StringBuilder();
                    v2_7.append("queryAndCallback Task ");
                    v2_7.append(v0_4);
                    v2_7.append(" result ignored: package mismatch (expected=");
                    v2_7.append(this.b);
                    v2_7.append(", actual=");
                    v2_7.append(v4_2);
                    v2_7.append(")");
                    this.y(v2_7.toString());
                }
            }
            v1_1.close();
            return;
        }
    }

    public void A()
    {
        this.B();
        return;
    }

    public void C(com.yunke.phonebridge.sdk.g p1)
    {
        this.g = p1;
        return;
    }

    public boolean E(String p10, com.yunke.phonebridge.sdk.inject.d p11, int p12, int p13, int p14, int p15)
    {
        return this.F(p10, p11, p12, p13, p14, p15, 300);
    }

    public boolean F(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5, int p6, int p7, long p8)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("x", p4);
        v3_2.putInt("y", p5);
        v3_2.putInt("end_x", p6);
        v3_2.putInt("end_y", p7);
        v3_2.putLong("duration", p8);
        return this.d("swipe", v3_2);
    }

    public boolean G(String p2, com.yunke.phonebridge.sdk.inject.d p3, int[] p4, int[] p5, long p6)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putIntArray("x_points", p4);
        v3_2.putIntArray("y_points", p5);
        v3_2.putLong("duration", p6);
        return this.d("swipe_path", v3_2);
    }

    public void H()
    {
        if ((this.f) && (this.e != null)) {
            this.a.getContentResolver().unregisterContentObserver(this.e);
            this.f = 0;
        }
        return;
    }

    public boolean g(String p2, com.yunke.phonebridge.sdk.inject.d p3, String p4)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putString("text", p4);
        return this.d("clear_input_text", v3_2);
    }

    public boolean h(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("x", p4);
        v3_2.putInt("y", p5);
        return this.d("click", v3_2);
    }

    public boolean i(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, String p5)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("delete_count", p4);
        v3_2.putString("text", p5);
        return this.d("delete_and_input_text", v3_2);
    }

    public boolean j(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("delete_count", p4);
        return this.d("delete_text", v3_2);
    }

    public boolean k(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("x", p4);
        v3_2.putInt("y", p5);
        return this.d("double_click", v3_2);
    }

    public int m()
    {
        int v0_0 = this.n();
        if (v0_0 == 0) {
            return -1;
        } else {
            return v0_0.getInt("screen_height", -1);
        }
    }

    public int o()
    {
        int v0_0 = this.n();
        if (v0_0 == 0) {
            return -1;
        } else {
            return v0_0.getInt("screen_width", -1);
        }
    }

    public boolean p()
    {
        boolean v0_2 = this.e("has_permission", new android.os.Bundle());
        if (!v0_2) {
            return 0;
        } else {
            return v0_2.getBoolean("has_permission", 0);
        }
    }

    public boolean q(String p2, com.yunke.phonebridge.sdk.inject.d p3, String p4)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putString("text", p4);
        return this.d("input_text", v3_2);
    }

    public boolean r(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5, String p6)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("x", p4);
        v3_2.putInt("y", p5);
        v3_2.putString("text", p6);
        return this.d("input_text_at", v3_2);
    }

    public boolean s(String p8, com.yunke.phonebridge.sdk.inject.d p9, int p10, int p11)
    {
        return this.t(p8, p9, p10, p11, 500);
    }

    public boolean t(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5, long p6)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("x", p4);
        v3_2.putInt("y", p5);
        v3_2.putLong("duration", p6);
        return this.d("long_click", v3_2);
    }

    public boolean u(String p10, com.yunke.phonebridge.sdk.inject.d p11, int p12, int p13, float p14, float p15)
    {
        return this.v(p10, p11, p12, p13, p14, p15, 300);
    }

    public boolean v(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4, int p5, float p6, float p7, long p8)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("center_x", p4);
        v3_2.putInt("center_y", p5);
        v3_2.putFloat("start_scale", p6);
        v3_2.putFloat("end_scale", p7);
        v3_2.putLong("duration", p8);
        return this.d("pinch", v3_2);
    }

    public boolean w(String p2, com.yunke.phonebridge.sdk.inject.d p3, int p4)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putInt("key_code", p4);
        return this.d("press_key", v3_2);
    }

    public boolean x(String p2, com.yunke.phonebridge.sdk.inject.d p3, int[] p4)
    {
        this.D(p2, p3);
        android.os.Bundle v3_2 = new android.os.Bundle();
        v3_2.putString("task_id", p2);
        v3_2.putIntArray("key_codes", p4);
        return this.d("press_key_combo", v3_2);
    }
}
