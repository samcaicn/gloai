package com.yunke.phonebridge.inject.component;
public class InjectProvider extends android.content.ContentProvider {
    public static final String[] i;
    public static final android.content.UriMatcher j;
    public c2.b h;

    static InjectProvider()
    {
        com.yunke.phonebridge.inject.component.InjectProvider.i = new String[] {"task_id", "success", "message", "action_type", "package_name"});
        android.content.UriMatcher v0_1 = new android.content.UriMatcher(-1);
        com.yunke.phonebridge.inject.component.InjectProvider.j = v0_1;
        String v1_1 = f2.a.a;
        v0_1.addURI(v1_1, "click", 1);
        v0_1.addURI(v1_1, "long_click", 2);
        v0_1.addURI(v1_1, "swipe", 3);
        v0_1.addURI(v1_1, "swipe_path", 4);
        v0_1.addURI(v1_1, "input_text", 5);
        v0_1.addURI(v1_1, "clear_input_text", 6);
        v0_1.addURI(v1_1, "press_key", 7);
        v0_1.addURI(v1_1, "press_key_combo", 8);
        v0_1.addURI(v1_1, "double_click", 9);
        v0_1.addURI(v1_1, "pinch", 10);
        v0_1.addURI(v1_1, "get_screen_size", 11);
        v0_1.addURI(v1_1, "has_permission", 12);
        v0_1.addURI(v1_1, "input_text_at", 13);
        v0_1.addURI(v1_1, "delete_text", 14);
        v0_1.addURI(v1_1, "delete_and_input_text", 15);
        v0_1.addURI(v1_1, "result", 100);
        v0_1.addURI(v1_1, "result/*", 101);
        return;
    }

    public InjectProvider()
    {
        return;
    }

    public final android.os.Bundle call(String p19, String p20, android.os.Bundle p21)
    {
        int v4_0;
        int v4_8 = new StringBuilder("call method: ");
        v4_8.append(p19);
        q0.j.m("InjectProvider", v4_8.toString());
        if (p21 != null) {
            v4_0 = p21;
        } else {
            v4_0 = new android.os.Bundle();
        }
        android.os.Bundle v6_1 = new android.os.Bundle();
        String v9 = v4_0.getString("task_id", "");
        String v11_0 = v4_0.getString("package_name", "");
        String v12_1 = new StringBuilder("Received request from package: ");
        v12_1.append(v11_0);
        v12_1.append(", taskId: ");
        v12_1.append(v9);
        q0.j.m("InjectProvider", v12_1.toString());
        if (!"get_screen_size".equals(p19)) {
            if (!"has_permission".equals(p19)) {
                boolean v17_0;
                String v7_1;
                String v12_6 = v4_0.getString("task_id", "");
                String v10_2 = v4_0.getString("package_name", "");
                f2.b v13_4 = new f2.b();
                p19.getClass();
                String v21_1 = v11_0;
                long v16 = -1;
                switch (p19.hashCode()) {
                    case -1706748238:
                        v17_0 = "task_id";
                        if (p19.equals("press_key_combo")) {
                            v16 = 0;
                        } else {
                        }
                        break;
                    case -1597992524:
                        v17_0 = "task_id";
                        if (p19.equals("clear_input_text")) {
                            v16 = 1;
                        } else {
                        }
                        break;
                    case -1121825983:
                        v17_0 = "task_id";
                        if (p19.equals("delete_text")) {
                            v7_1 = 2;
                            v16 = v7_1;
                        } else {
                        }
                        break;
                    case -909469597:
                        v17_0 = "task_id";
                        if (p19.equals("press_key")) {
                            v7_1 = 3;
                        } else {
                        }
                        break;
                    case -338877947:
                        v17_0 = "task_id";
                        if (p19.equals("long_click")) {
                            v7_1 = 4;
                        } else {
                        }
                        break;
                    case 94750088:
                        v17_0 = "task_id";
                        if (p19.equals("click")) {
                            v7_1 = 5;
                        } else {
                        }
                        break;
                    case 106671290:
                        v17_0 = "task_id";
                        if (p19.equals("pinch")) {
                            v7_1 = 6;
                        } else {
                        }
                        break;
                    case 109854522:
                        v17_0 = "task_id";
                        if (p19.equals("swipe")) {
                            v7_1 = 7;
                        } else {
                        }
                        break;
                    case 447435274:
                        v17_0 = "task_id";
                        if (p19.equals("swipe_path")) {
                            v7_1 = 8;
                        } else {
                        }
                        break;
                    case 708481278:
                        v17_0 = "task_id";
                        if (p19.equals("delete_and_input_text")) {
                            v7_1 = 9;
                        } else {
                        }
                        break;
                    case 1374143386:
                        v17_0 = "task_id";
                        if (p19.equals("double_click")) {
                            v7_1 = 10;
                        } else {
                        }
                        break;
                    case 1386673282:
                        v17_0 = "task_id";
                        if (p19.equals("input_text")) {
                            v7_1 = 11;
                        } else {
                        }
                        break;
                    case 1388385552:
                        v17_0 = "task_id";
                        if (p19.equals("input_text_at")) {
                            v7_1 = 12;
                        } else {
                        }
                        break;
                    default:
                        v17_0 = "task_id";
                }
                String v0_5;
                switch (v16) {
                    case 0:
                        v13_4.m = v4_0.getIntArray("key_codes");
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 1:
                    case 11:
                        v13_4.j = v4_0.getString("text", "");
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 2:
                        v13_4.k = v4_0.getInt("delete_count", 0);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 3:
                        v13_4.l = v4_0.getInt("key_code", 0);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 4:
                        v13_4.a = v4_0.getInt("x", 0);
                        v13_4.b = v4_0.getInt("y", 0);
                        v13_4.g = v4_0.getLong("duration", 500);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 5:
                        v13_4.a = v4_0.getInt("x", 0);
                        v13_4.b = v4_0.getInt("y", 0);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 6:
                        v13_4.e = v4_0.getInt("center_x", 0);
                        v13_4.f = v4_0.getInt("center_y", 0);
                        v13_4.n = v4_0.getFloat("start_scale", 1065353216);
                        v13_4.o = v4_0.getFloat("end_scale", 1065353216);
                        v13_4.g = v4_0.getLong("duration", 300);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 7:
                        v13_4.a = v4_0.getInt("x", 0);
                        v13_4.b = v4_0.getInt("y", 0);
                        v13_4.c = v4_0.getInt("end_x", 0);
                        v13_4.d = v4_0.getInt("end_y", 0);
                        v13_4.g = v4_0.getLong("duration", 300);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 8:
                        v13_4.h = v4_0.getIntArray("x_points");
                        v13_4.i = v4_0.getIntArray("y_points");
                        v13_4.g = v4_0.getLong("duration", 300);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 9:
                        v13_4.k = v4_0.getInt("delete_count", 0);
                        v13_4.j = v4_0.getString("text", "");
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 10:
                        v13_4.a = v4_0.getInt("x", 0);
                        v13_4.b = v4_0.getInt("y", 0);
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    case 12:
                        v13_4.a = v4_0.getInt("x", 0);
                        v13_4.b = v4_0.getInt("y", 0);
                        v13_4.j = v4_0.getString("text", "");
                        v0_5 = new f2.c(v12_6, v10_2, p19, v13_4);
                        break;
                    default:
                        v0_5 = 0;
                }
                if (v0_5 != null) {
                    String v1_1 = v17_0;
                    int v4_2 = this.h;
                    String v8_1 = v0_5.a;
                    if (!((java.util.concurrent.atomic.AtomicBoolean) v4_2.i).get()) {
                        String v7_23 = new StringBuilder("Executor not running, task ");
                        v7_23.append(v8_1);
                        v7_23.append(" will be queued");
                        q0.j.o("InjectExecutor", v7_23.toString());
                    }
                    int v4_4 = ((java.util.concurrent.LinkedBlockingQueue) v4_2.h);
                    v4_4.offer(v0_5);
                    String v0_50 = new StringBuilder("Task ");
                    v0_50.append(v8_1);
                    v0_50.append(" enqueued, queue size: ");
                    v0_50.append(v4_4.size());
                    q0.j.m("InjectExecutor", v0_50.toString());
                    v6_1.putBoolean("enqueued_success", 1);
                    String v0_54 = new StringBuilder("Task enqueued: ");
                    v0_54.append(v9);
                    v6_1.putString("message", v0_54.toString());
                    v6_1.putString(v1_1, v9);
                    String v0_57 = new StringBuilder("Task ");
                    v0_57.append(v9);
                    v0_57.append(" enqueued successfully, packageName: ");
                    v0_57.append(v21_1);
                    q0.j.m("InjectProvider", v0_57.toString());
                    return v6_1;
                } else {
                    q0.j.g("InjectProvider", "Invalid task params for method ".concat(p19));
                    v6_1.putBoolean("enqueued_success", 0);
                    v6_1.putString("message", "Invalid task params");
                    v6_1.putString(v17_0, v9);
                    return v6_1;
                }
            } else {
                v6_1.putBoolean("has_permission", this.h.l());
                v6_1.putBoolean("success", 1);
                return v6_1;
            }
        } else {
            String v1_9 = ((H.e) this.h.j);
            if (v1_9 == null) {
                v6_1.putBoolean("success", 0);
                v6_1.putString("message", "InjectHelper not initialized");
                return v6_1;
            } else {
                String v1_12 = ((e2.a) v1_9.b);
                v6_1.putInt("screen_width", v1_12.a);
                v6_1.putInt("screen_height", v1_12.b);
                v6_1.putBoolean("success", 1);
                return v6_1;
            }
        }
    }

    public final int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public final String getType(android.net.Uri p2)
    {
        String v2_1 = com.yunke.phonebridge.inject.component.InjectProvider.j.match(p2);
        if ((v2_1 != 100) && (v2_1 != 101)) {
            return "vnd.android.cursor.item/vnd.com.yunke.enterprisep.service.inject.inject";
        } else {
            return "vnd.android.cursor.dir/vnd.com.yunke.enterprisep.service.inject.result";
        }
    }

    public final android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public final boolean onCreate()
    {
        q0.j.m("InjectProvider", "InjectProvider onCreate");
        this.h = c2.b.k(this.getContext());
        return 1;
    }

    public final android.database.Cursor query(android.net.Uri p2, String[] p3, String p4, String[] p5, String p6)
    {
        java.util.concurrent.ConcurrentHashMap v3_0 = this.getCallingPackage();
        if ((v3_0 == null) && (this.getContext() != null)) {
            v3_0 = this.getContext().getPackageName();
        }
        android.database.MatrixCursor$RowBuilder v4_1 = com.yunke.phonebridge.inject.component.InjectProvider.j.match(p2);
        if ((v4_1 == 100) || (v4_1 == 101)) {
            android.database.MatrixCursor v6_2 = new android.database.MatrixCursor(com.yunke.phonebridge.inject.component.InjectProvider.i);
            Integer v0_1 = d2.b.x();
            if (v4_1 != 100) {
                int v2_2 = p2.getLastPathSegment();
                android.database.MatrixCursor$RowBuilder v4_5 = ((d2.a) ((java.util.concurrent.ConcurrentHashMap) v0_1.i).get(v2_2));
                if (v4_5 != null) {
                    android.database.MatrixCursor$RowBuilder v4_6 = v4_5.b;
                    if (android.text.TextUtils.equals(v3_0, ((String) v4_6.e))) {
                        v6_2.newRow().add(v2_2).add(Integer.valueOf(v4_6.c)).add(((String) v4_6.d)).add(Integer.valueOf(v4_6.b)).add(((String) v4_6.e));
                        ((java.util.concurrent.ConcurrentHashMap) v0_1.i).remove(v2_2);
                        return v6_2;
                    }
                }
            } else {
                int v2_6 = ((java.util.concurrent.ConcurrentHashMap) v0_1.i).values().iterator();
                while (v2_6.hasNext()) {
                    android.database.MatrixCursor$RowBuilder v4_12 = ((d2.a) v2_6.next());
                    String v5_11 = v4_12.b;
                    if (android.text.TextUtils.equals(v3_0, ((String) v5_11.e))) {
                        v6_2.newRow().add(v4_12.a).add(Integer.valueOf(v5_11.c)).add(((String) v5_11.d)).add(Integer.valueOf(v5_11.b)).add(((String) v5_11.e));
                    }
                }
                return v6_2;
            }
        }
        return 0;
    }

    public final int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
